package com.vk.kv.tarantool;

import io.tarantool.driver.api.TarantoolClient;
import io.tarantool.driver.api.TarantoolClientFactory;
import io.tarantool.driver.api.TarantoolResult;
import io.tarantool.driver.api.conditions.Conditions;
import io.tarantool.driver.api.space.TarantoolSpaceOperations;
import io.tarantool.driver.api.tuple.DefaultTarantoolTupleFactory;
import io.tarantool.driver.api.tuple.TarantoolTuple;
import io.tarantool.driver.api.tuple.TarantoolTupleFactory;
import io.tarantool.driver.mappers.factories.DefaultMessagePackMapperFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

/**
 * Manages Tarantool connection and all KV space operations.
 * Space schema:
 *   { name = 'key',   type = 'string'   }
 *   { name = 'value', type = 'varbinary', is_nullable = true }
 *
 * Uses cartridge-driver 0.14.x (the Maven artifact for the tarantool-java-sdk library).
 */
public class TarantoolKvRepository implements AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(TarantoolKvRepository.class);

    public static final String SPACE_NAME = "kv";

    private final TarantoolClient<TarantoolTuple, TarantoolResult<TarantoolTuple>> client;
    private final TarantoolTupleFactory tupleFactory;

    public TarantoolKvRepository(String host, int port, String user, String password) {
        var mapper = DefaultMessagePackMapperFactory.getInstance().defaultComplexTypesMapper();

        this.client = TarantoolClientFactory.createClient()
                .withAddress(host, port)
                .withCredentials(user, password)
                .withConnections(4)
                .withRequestTimeout(5_000)
                .withConnectTimeout(5_000)
                .withMessagePackMapper(mapper)
                .build();

        this.tupleFactory = new DefaultTarantoolTupleFactory(mapper);
        log.info("Connected to Tarantool at {}:{}", host, port);
    }

    // -------------------------------------------------------------------------
    // put(key, value) — replace works as an upsert
    // -------------------------------------------------------------------------
    public void put(String key, byte[] value) throws Exception {
        TarantoolTuple tuple = tupleFactory.create(Arrays.asList(key, value));
        space().replace(tuple).get();
    }

    // -------------------------------------------------------------------------
    // get(key) — distinguishes "key not found" from "found with null value"
    // -------------------------------------------------------------------------
    public GetResult get(String key) throws Exception {
        TarantoolResult<TarantoolTuple> result =
                space().select(Conditions.indexEquals("primary", List.of(key))).get();

        if (result.isEmpty()) {
            return GetResult.notFound();
        }
        TarantoolTuple tuple = result.get(0);
        // getByteArray returns null when the field is NULL in Tarantool
        byte[] value = tuple.getByteArray(1);
        return GetResult.found(value);
    }

    // -------------------------------------------------------------------------
    // delete(key)
    // -------------------------------------------------------------------------
    public void delete(String key) throws Exception {
        space().delete(Conditions.indexEquals("primary", List.of(key))).get();
    }

    // -------------------------------------------------------------------------
    // range(keySince, keyTo) — uses the TREE index for ordered range scan
    // -------------------------------------------------------------------------
    public List<TarantoolTuple> range(String keySince, String keyTo) throws Exception {
        // Fetch from keySince onwards, then filter keyTo in Java
        Conditions conditions = Conditions
                .indexGreaterOrEquals("primary", List.of(keySince));
        List<TarantoolTuple> all = space().select(conditions).get();

        // Filter out keys >= keyTo in Java
        return all.stream()
                .filter(t -> t.getString(0).compareTo(keyTo) < 0)
                .collect(java.util.stream.Collectors.toList());
    }

    // -------------------------------------------------------------------------
    // count() — calls box.space.kv:count() for O(1) performance at 5M records
    // -------------------------------------------------------------------------
    public long count() throws Exception {
        List<?> result = client.call("box.space." + SPACE_NAME + ":count").get();
        if (result != null && !result.isEmpty()) {
            Object first = result.get(0);
            if (first instanceof List<?> inner && !inner.isEmpty()) {
                return ((Number) inner.get(0)).longValue();
            }
            if (first instanceof Number n) {
                return n.longValue();
            }
        }
        return 0L;
    }

    // -------------------------------------------------------------------------
    private TarantoolSpaceOperations<TarantoolTuple, TarantoolResult<TarantoolTuple>> space() {
        return client.space(SPACE_NAME);
    }

    @Override
    public void close() throws Exception {
        client.close();
    }

    // -------------------------------------------------------------------------
    // Result holder that distinguishes "not found" from "found with null value"
    // -------------------------------------------------------------------------
    public static class GetResult {
        public final boolean found;
        public final byte[] value;   // may be null even when found == true

        private GetResult(boolean found, byte[] value) {
            this.found = found;
            this.value = value;
        }

        public static GetResult found(byte[] value) { return new GetResult(true, value); }
        public static GetResult notFound()          { return new GetResult(false, null); }
    }
}
