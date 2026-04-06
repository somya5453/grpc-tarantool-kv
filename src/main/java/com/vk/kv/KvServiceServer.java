package com.vk.kv;

import com.vk.kv.tarantool.TarantoolKvRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Starts the gRPC server on port 50051 (configurable via env vars).
 *
 * Environment variables (with defaults):
 *   TARANTOOL_HOST   = localhost
 *   TARANTOOL_PORT   = 3301
 *   TARANTOOL_USER   = guest
 *   TARANTOOL_PASS   = (empty)
 *   GRPC_PORT        = 50051
 */
public class KvServiceServer {

    private static final Logger log = LoggerFactory.getLogger(KvServiceServer.class);

    public static void main(String[] args) throws Exception {
        String tarantoolHost = env("TARANTOOL_HOST", "localhost");
        int    tarantoolPort = Integer.parseInt(env("TARANTOOL_PORT", "3301"));
        String tarantoolUser = env("TARANTOOL_USER", "guest");
        String tarantoolPass = env("TARANTOOL_PASS", "");
        int    grpcPort      = Integer.parseInt(env("GRPC_PORT", "50051"));

        TarantoolKvRepository repo =
                new TarantoolKvRepository(tarantoolHost, tarantoolPort, tarantoolUser, tarantoolPass);

        Server server = ServerBuilder.forPort(grpcPort)
                .addService(new KvServiceImpl(repo))
                .build()
                .start();

        log.info("gRPC KV service started on port {}", grpcPort);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            log.info("Shutting down...");
            server.shutdown();
            try { repo.close(); } catch (Exception ignored) {}
        }));

        server.awaitTermination();
    }

    private static String env(String key, String defaultVal) {
        String val = System.getenv(key);
        return (val != null && !val.isBlank()) ? val : defaultVal;
    }
}
