# gRPC KV Service (Tarantool 3.2.x backend)

A production-ready gRPC key-value service backed by Tarantool 3.2.x.

## API

| RPC | Type | Description |
|-----|------|-------------|
| `Put(key, value?)` | Unary | Insert or overwrite. `value` may be omitted (stored as NULL). |
| `Get(key)` | Unary | Returns `found=false` when key absent; `value` absent when stored as NULL. |
| `Delete(key)` | Unary | Deletes the key (no-op if absent). |
| `Range(key_since, key_to)` | Server stream | Streams all key-value pairs in `[key_since, key_to)` order. |
| `Count()` | Unary | Returns total number of records. |

## Requirements

- Java 17+
- Maven 3.8+
- Docker & Docker Compose (for the easy path)
- **OR** Tarantool 3.2.x installed locally

## Quick Start (Docker)

```bash
# 1. Build & start everything
docker compose up --build

# 2. The gRPC server is now on :50051
# 3. Run the smoke-test client (in another terminal)
docker exec grpc-kv-service java -cp app.jar com.vk.kv.KvServiceClient
```

## Local Development

### 1. Start Tarantool

```bash
mkdir -p tarantool-data
tarantool tarantool/init.lua
```

### 2. Build the service

```bash
mvn clean package -DskipTests
```

### 3. Run the service

```bash
export TARANTOOL_USER=kv_user
export TARANTOOL_PASS=kv_pass
java -jar target/grpc-tarantool-kv-1.0.0-jar-with-dependencies.jar
```

### 4. Smoke test

```bash
java -cp target/grpc-tarantool-kv-1.0.0-jar-with-dependencies.jar com.vk.kv.KvServiceClient
```

## Configuration

All settings are via environment variables:

| Variable | Default | Description |
|----------|---------|-------------|
| `TARANTOOL_HOST` | `localhost` | Tarantool host |
| `TARANTOOL_PORT` | `3301` | Tarantool port |
| `TARANTOOL_USER` | `guest` | Tarantool user |
| `TARANTOOL_PASS` | *(empty)* | Tarantool password |
| `GRPC_PORT` | `50051` | gRPC listen port |

## Tarantool Space Schema

```lua
box.schema.space.create('kv')
kv:format({
    { name = 'key',   type = 'string' },
    { name = 'value', type = 'varbinary', is_nullable = true },
})
kv:create_index('primary', { type = 'TREE', parts = { 'key' }, unique = true })
```

## Design Notes

- **NULL value support** — proto3 `optional bytes value` maps cleanly to Tarantool `varbinary is_nullable=true`. Both `Put` and `Get` handle the absent/present distinction correctly.
- **Range streaming** — Uses Tarantool's sorted `TREE` primary index with `GE` + `LT` iterator conditions; safe for 5M+ records.
- **Count at scale** — Calls `box.space.kv:count()` directly via Tarantool RPC instead of `SELECT *`, O(1) for memtx.
- **Connection pooling** — Driver configured with 4 connections to maximise throughput.
- **Replace semantics** — `put` uses `space:replace()` which atomically upserts regardless of whether the key exists.

## Project Structure

```
.
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── tarantool/
│   └── init.lua                  ← space bootstrap + user setup
└── src/main/
    ├── proto/
    │   └── kv_service.proto
    ├── java/com/vk/kv/
    │   ├── KvServiceServer.java   ← main entry point
    │   ├── KvServiceImpl.java     ← gRPC handler
    │   ├── KvServiceClient.java   ← smoke-test client
    │   └── tarantool/
    │       └── TarantoolKvRepository.java
    └── resources/
        └── logback.xml
```
