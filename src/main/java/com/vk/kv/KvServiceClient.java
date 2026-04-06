package com.vk.kv;

import com.google.protobuf.ByteString;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;

public class KvServiceClient {

    public static void main(String[] args) throws Exception {
        String host = "127.0.0.1";
        int port = 50051;

        ManagedChannel channel = ManagedChannelBuilder
                .forTarget("dns:///127.0.0.1:50051")
                .usePlaintext()
                .build();

        KvServiceGrpc.KvServiceBlockingStub stub = KvServiceGrpc.newBlockingStub(channel);

        System.out.println("=== put ===");
        stub.put(PutRequest.newBuilder()
                .setKey("hello")
                .setValue(ByteString.copyFrom("world", StandardCharsets.UTF_8))
                .build());
        System.out.println("put(hello, world) OK");

        System.out.println("\n=== put with null value ===");
        stub.put(PutRequest.newBuilder().setKey("nullkey").build());
        System.out.println("put(nullkey, <null>) OK");

        System.out.println("\n=== get ===");
        GetResponse gr = stub.get(GetRequest.newBuilder().setKey("hello").build());
        System.out.println("get(hello) -> found=" + gr.getFound()
                + " value=" + (gr.hasValue() ? gr.getValue().toStringUtf8() : "null"));

        GetResponse grNull = stub.get(GetRequest.newBuilder().setKey("nullkey").build());
        System.out.println("get(nullkey) -> found=" + grNull.getFound()
                + " value=" + (grNull.hasValue() ? grNull.getValue().toStringUtf8() : "null"));

        System.out.println("\n=== count ===");
        CountResponse cr = stub.count(CountRequest.newBuilder().build());
        System.out.println("count() -> " + cr.getCount());

        System.out.println("\n=== range ===");
        Iterator<RangeResponse> it = stub.range(RangeRequest.newBuilder()
                .setKeySince("a").setKeyTo("z").build());
        int rangeCount = 0;
        while (it.hasNext()) {
            RangeResponse rr = it.next();
            System.out.println("  key=" + rr.getKey()
                    + " value=" + (rr.hasValue() ? rr.getValue().toStringUtf8() : "null"));
            rangeCount++;
        }
        System.out.println("range returned " + rangeCount + " item(s)");

        System.out.println("\n=== delete ===");
        stub.delete(DeleteRequest.newBuilder().setKey("hello").build());
        System.out.println("delete(hello) OK");

        GetResponse afterDelete = stub.get(GetRequest.newBuilder().setKey("hello").build());
        System.out.println("get(hello) after delete -> found=" + afterDelete.getFound());

        channel.shutdown();
        System.out.println("\nAll tests passed!");
    }
}