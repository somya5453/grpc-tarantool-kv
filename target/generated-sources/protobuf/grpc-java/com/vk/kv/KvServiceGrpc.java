package com.vk.kv;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.1)",
    comments = "Source: kv_service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KvServiceGrpc {

  private KvServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "kv.KvService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.vk.kv.PutRequest,
      com.vk.kv.PutResponse> getPutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Put",
      requestType = com.vk.kv.PutRequest.class,
      responseType = com.vk.kv.PutResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.vk.kv.PutRequest,
      com.vk.kv.PutResponse> getPutMethod() {
    io.grpc.MethodDescriptor<com.vk.kv.PutRequest, com.vk.kv.PutResponse> getPutMethod;
    if ((getPutMethod = KvServiceGrpc.getPutMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getPutMethod = KvServiceGrpc.getPutMethod) == null) {
          KvServiceGrpc.getPutMethod = getPutMethod =
              io.grpc.MethodDescriptor.<com.vk.kv.PutRequest, com.vk.kv.PutResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Put"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.PutRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.PutResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Put"))
              .build();
        }
      }
    }
    return getPutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.vk.kv.GetRequest,
      com.vk.kv.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = com.vk.kv.GetRequest.class,
      responseType = com.vk.kv.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.vk.kv.GetRequest,
      com.vk.kv.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<com.vk.kv.GetRequest, com.vk.kv.GetResponse> getGetMethod;
    if ((getGetMethod = KvServiceGrpc.getGetMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getGetMethod = KvServiceGrpc.getGetMethod) == null) {
          KvServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<com.vk.kv.GetRequest, com.vk.kv.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.vk.kv.DeleteRequest,
      com.vk.kv.DeleteResponse> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = com.vk.kv.DeleteRequest.class,
      responseType = com.vk.kv.DeleteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.vk.kv.DeleteRequest,
      com.vk.kv.DeleteResponse> getDeleteMethod() {
    io.grpc.MethodDescriptor<com.vk.kv.DeleteRequest, com.vk.kv.DeleteResponse> getDeleteMethod;
    if ((getDeleteMethod = KvServiceGrpc.getDeleteMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getDeleteMethod = KvServiceGrpc.getDeleteMethod) == null) {
          KvServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<com.vk.kv.DeleteRequest, com.vk.kv.DeleteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.DeleteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.vk.kv.RangeRequest,
      com.vk.kv.RangeResponse> getRangeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Range",
      requestType = com.vk.kv.RangeRequest.class,
      responseType = com.vk.kv.RangeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.vk.kv.RangeRequest,
      com.vk.kv.RangeResponse> getRangeMethod() {
    io.grpc.MethodDescriptor<com.vk.kv.RangeRequest, com.vk.kv.RangeResponse> getRangeMethod;
    if ((getRangeMethod = KvServiceGrpc.getRangeMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getRangeMethod = KvServiceGrpc.getRangeMethod) == null) {
          KvServiceGrpc.getRangeMethod = getRangeMethod =
              io.grpc.MethodDescriptor.<com.vk.kv.RangeRequest, com.vk.kv.RangeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Range"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.RangeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.RangeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Range"))
              .build();
        }
      }
    }
    return getRangeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.vk.kv.CountRequest,
      com.vk.kv.CountResponse> getCountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Count",
      requestType = com.vk.kv.CountRequest.class,
      responseType = com.vk.kv.CountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.vk.kv.CountRequest,
      com.vk.kv.CountResponse> getCountMethod() {
    io.grpc.MethodDescriptor<com.vk.kv.CountRequest, com.vk.kv.CountResponse> getCountMethod;
    if ((getCountMethod = KvServiceGrpc.getCountMethod) == null) {
      synchronized (KvServiceGrpc.class) {
        if ((getCountMethod = KvServiceGrpc.getCountMethod) == null) {
          KvServiceGrpc.getCountMethod = getCountMethod =
              io.grpc.MethodDescriptor.<com.vk.kv.CountRequest, com.vk.kv.CountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Count"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.CountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.vk.kv.CountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KvServiceMethodDescriptorSupplier("Count"))
              .build();
        }
      }
    }
    return getCountMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KvServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KvServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KvServiceStub>() {
        @java.lang.Override
        public KvServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KvServiceStub(channel, callOptions);
        }
      };
    return KvServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KvServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KvServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KvServiceBlockingStub>() {
        @java.lang.Override
        public KvServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KvServiceBlockingStub(channel, callOptions);
        }
      };
    return KvServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KvServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KvServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KvServiceFutureStub>() {
        @java.lang.Override
        public KvServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KvServiceFutureStub(channel, callOptions);
        }
      };
    return KvServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void put(com.vk.kv.PutRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.PutResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutMethod(), responseObserver);
    }

    /**
     */
    default void get(com.vk.kv.GetRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     */
    default void delete(com.vk.kv.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.DeleteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     */
    default void range(com.vk.kv.RangeRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.RangeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRangeMethod(), responseObserver);
    }

    /**
     */
    default void count(com.vk.kv.CountRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.CountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCountMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KvService.
   */
  public static abstract class KvServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KvServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KvService.
   */
  public static final class KvServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KvServiceStub> {
    private KvServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KvServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KvServiceStub(channel, callOptions);
    }

    /**
     */
    public void put(com.vk.kv.PutRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.PutResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void get(com.vk.kv.GetRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void delete(com.vk.kv.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.DeleteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void range(com.vk.kv.RangeRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.RangeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getRangeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void count(com.vk.kv.CountRequest request,
        io.grpc.stub.StreamObserver<com.vk.kv.CountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCountMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KvService.
   */
  public static final class KvServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KvServiceBlockingStub> {
    private KvServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KvServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KvServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.vk.kv.PutResponse put(com.vk.kv.PutRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.vk.kv.GetResponse get(com.vk.kv.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.vk.kv.DeleteResponse delete(com.vk.kv.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.vk.kv.RangeResponse> range(
        com.vk.kv.RangeRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getRangeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.vk.kv.CountResponse count(com.vk.kv.CountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCountMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KvService.
   */
  public static final class KvServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KvServiceFutureStub> {
    private KvServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KvServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KvServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.vk.kv.PutResponse> put(
        com.vk.kv.PutRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.vk.kv.GetResponse> get(
        com.vk.kv.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.vk.kv.DeleteResponse> delete(
        com.vk.kv.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.vk.kv.CountResponse> count(
        com.vk.kv.CountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCountMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PUT = 0;
  private static final int METHODID_GET = 1;
  private static final int METHODID_DELETE = 2;
  private static final int METHODID_RANGE = 3;
  private static final int METHODID_COUNT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PUT:
          serviceImpl.put((com.vk.kv.PutRequest) request,
              (io.grpc.stub.StreamObserver<com.vk.kv.PutResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((com.vk.kv.GetRequest) request,
              (io.grpc.stub.StreamObserver<com.vk.kv.GetResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((com.vk.kv.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.vk.kv.DeleteResponse>) responseObserver);
          break;
        case METHODID_RANGE:
          serviceImpl.range((com.vk.kv.RangeRequest) request,
              (io.grpc.stub.StreamObserver<com.vk.kv.RangeResponse>) responseObserver);
          break;
        case METHODID_COUNT:
          serviceImpl.count((com.vk.kv.CountRequest) request,
              (io.grpc.stub.StreamObserver<com.vk.kv.CountResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getPutMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.vk.kv.PutRequest,
              com.vk.kv.PutResponse>(
                service, METHODID_PUT)))
        .addMethod(
          getGetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.vk.kv.GetRequest,
              com.vk.kv.GetResponse>(
                service, METHODID_GET)))
        .addMethod(
          getDeleteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.vk.kv.DeleteRequest,
              com.vk.kv.DeleteResponse>(
                service, METHODID_DELETE)))
        .addMethod(
          getRangeMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.vk.kv.RangeRequest,
              com.vk.kv.RangeResponse>(
                service, METHODID_RANGE)))
        .addMethod(
          getCountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.vk.kv.CountRequest,
              com.vk.kv.CountResponse>(
                service, METHODID_COUNT)))
        .build();
  }

  private static abstract class KvServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KvServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.vk.kv.KvServiceProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KvService");
    }
  }

  private static final class KvServiceFileDescriptorSupplier
      extends KvServiceBaseDescriptorSupplier {
    KvServiceFileDescriptorSupplier() {}
  }

  private static final class KvServiceMethodDescriptorSupplier
      extends KvServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KvServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (KvServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KvServiceFileDescriptorSupplier())
              .addMethod(getPutMethod())
              .addMethod(getGetMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getRangeMethod())
              .addMethod(getCountMethod())
              .build();
        }
      }
    }
    return result;
  }
}
