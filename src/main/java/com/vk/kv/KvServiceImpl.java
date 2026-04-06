package com.vk.kv;

import com.google.protobuf.ByteString;
import com.vk.kv.tarantool.TarantoolKvRepository;
import com.vk.kv.tarantool.TarantoolKvRepository.GetResult;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import io.tarantool.driver.api.tuple.TarantoolTuple;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * gRPC service implementation backed by Tarantool KV space.
 */
public class KvServiceImpl extends KvServiceGrpc.KvServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(KvServiceImpl.class);

    private final TarantoolKvRepository repo;

    public KvServiceImpl(TarantoolKvRepository repo) {
        this.repo = repo;
    }

    // -------------------------------------------------------------------------
    // put(key, value)
    // -------------------------------------------------------------------------
    @Override
    public void put(PutRequest request, StreamObserver<PutResponse> responseObserver) {
        try {
            byte[] value = request.hasValue() ? request.getValue().toByteArray() : null;
            repo.put(request.getKey(), value);

            responseObserver.onNext(PutResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("put failed for key={}", request.getKey(), e);
            responseObserver.onError(
                    Status.INTERNAL.withDescription(e.getMessage()).withCause(e).asRuntimeException());
        }
    }

    // -------------------------------------------------------------------------
    // get(key)
    // -------------------------------------------------------------------------
    @Override
    public void get(GetRequest request, StreamObserver<GetResponse> responseObserver) {
        try {
            GetResult result = repo.get(request.getKey());

            GetResponse.Builder builder = GetResponse.newBuilder().setFound(result.found);
            if (result.found && result.value != null) {
                builder.setValue(ByteString.copyFrom(result.value));
            }

            responseObserver.onNext(builder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("get failed for key={}", request.getKey(), e);
            responseObserver.onError(
                    Status.INTERNAL.withDescription(e.getMessage()).withCause(e).asRuntimeException());
        }
    }

    // -------------------------------------------------------------------------
    // delete(key)
    // -------------------------------------------------------------------------
    @Override
    public void delete(DeleteRequest request, StreamObserver<DeleteResponse> responseObserver) {
        try {
            repo.delete(request.getKey());

            responseObserver.onNext(DeleteResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("delete failed for key={}", request.getKey(), e);
            responseObserver.onError(
                    Status.INTERNAL.withDescription(e.getMessage()).withCause(e).asRuntimeException());
        }
    }

    // -------------------------------------------------------------------------
    // range(key_since, key_to) → server-streaming
    // -------------------------------------------------------------------------
    @Override
    public void range(RangeRequest request, StreamObserver<RangeResponse> responseObserver) {
        try {
            List<TarantoolTuple> tuples = repo.range(request.getKeySince(), request.getKeyTo());

            for (TarantoolTuple tuple : tuples) {
                String key = tuple.getString(0);
                byte[] rawValue = tuple.getByteArray(1);

                RangeResponse.Builder builder = RangeResponse.newBuilder().setKey(key);
                if (rawValue != null) {
                    builder.setValue(ByteString.copyFrom(rawValue));
                }
                responseObserver.onNext(builder.build());
            }

            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("range failed [{}, {})", request.getKeySince(), request.getKeyTo(), e);
            responseObserver.onError(
                    Status.INTERNAL.withDescription(e.getMessage()).withCause(e).asRuntimeException());
        }
    }

    // -------------------------------------------------------------------------
    // count()
    // -------------------------------------------------------------------------
    @Override
    public void count(CountRequest request, StreamObserver<CountResponse> responseObserver) {
        try {
            long n = repo.count();

            responseObserver.onNext(CountResponse.newBuilder().setCount(n).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            log.error("count failed", e);
            responseObserver.onError(
                    Status.INTERNAL.withDescription(e.getMessage()).withCause(e).asRuntimeException());
        }
    }
}
