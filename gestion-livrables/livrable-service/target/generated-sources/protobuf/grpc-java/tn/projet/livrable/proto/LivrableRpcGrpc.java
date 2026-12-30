package tn.projet.livrable.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.63.0)",
    comments = "Source: livrable.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LivrableRpcGrpc {

  private LivrableRpcGrpc() {}

  public static final java.lang.String SERVICE_NAME = "LivrableRpc";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.CreerRequest,
      tn.projet.livrable.proto.LivrableReply> getCreerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Creer",
      requestType = tn.projet.livrable.proto.CreerRequest.class,
      responseType = tn.projet.livrable.proto.LivrableReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.CreerRequest,
      tn.projet.livrable.proto.LivrableReply> getCreerMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.CreerRequest, tn.projet.livrable.proto.LivrableReply> getCreerMethod;
    if ((getCreerMethod = LivrableRpcGrpc.getCreerMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getCreerMethod = LivrableRpcGrpc.getCreerMethod) == null) {
          LivrableRpcGrpc.getCreerMethod = getCreerMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.CreerRequest, tn.projet.livrable.proto.LivrableReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Creer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.CreerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.LivrableReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("Creer"))
              .build();
        }
      }
    }
    return getCreerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.IdRequest,
      tn.projet.livrable.proto.LivrableReply> getTrouverMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Trouver",
      requestType = tn.projet.livrable.proto.IdRequest.class,
      responseType = tn.projet.livrable.proto.LivrableReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.IdRequest,
      tn.projet.livrable.proto.LivrableReply> getTrouverMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.IdRequest, tn.projet.livrable.proto.LivrableReply> getTrouverMethod;
    if ((getTrouverMethod = LivrableRpcGrpc.getTrouverMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getTrouverMethod = LivrableRpcGrpc.getTrouverMethod) == null) {
          LivrableRpcGrpc.getTrouverMethod = getTrouverMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.IdRequest, tn.projet.livrable.proto.LivrableReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Trouver"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.IdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.LivrableReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("Trouver"))
              .build();
        }
      }
    }
    return getTrouverMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.TacheRequest,
      tn.projet.livrable.proto.LivrableReply> getTrouverParTacheMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TrouverParTache",
      requestType = tn.projet.livrable.proto.TacheRequest.class,
      responseType = tn.projet.livrable.proto.LivrableReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.TacheRequest,
      tn.projet.livrable.proto.LivrableReply> getTrouverParTacheMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.TacheRequest, tn.projet.livrable.proto.LivrableReply> getTrouverParTacheMethod;
    if ((getTrouverParTacheMethod = LivrableRpcGrpc.getTrouverParTacheMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getTrouverParTacheMethod = LivrableRpcGrpc.getTrouverParTacheMethod) == null) {
          LivrableRpcGrpc.getTrouverParTacheMethod = getTrouverParTacheMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.TacheRequest, tn.projet.livrable.proto.LivrableReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TrouverParTache"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.TacheRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.LivrableReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("TrouverParTache"))
              .build();
        }
      }
    }
    return getTrouverParTacheMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.Vide,
      tn.projet.livrable.proto.ListeReply> getListerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Lister",
      requestType = tn.projet.livrable.proto.Vide.class,
      responseType = tn.projet.livrable.proto.ListeReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.Vide,
      tn.projet.livrable.proto.ListeReply> getListerMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.Vide, tn.projet.livrable.proto.ListeReply> getListerMethod;
    if ((getListerMethod = LivrableRpcGrpc.getListerMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getListerMethod = LivrableRpcGrpc.getListerMethod) == null) {
          LivrableRpcGrpc.getListerMethod = getListerMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.Vide, tn.projet.livrable.proto.ListeReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Lister"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.Vide.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.ListeReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("Lister"))
              .build();
        }
      }
    }
    return getListerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.CompleterRequest,
      tn.projet.livrable.proto.LivrableReply> getCompleterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Completer",
      requestType = tn.projet.livrable.proto.CompleterRequest.class,
      responseType = tn.projet.livrable.proto.LivrableReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.CompleterRequest,
      tn.projet.livrable.proto.LivrableReply> getCompleterMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.CompleterRequest, tn.projet.livrable.proto.LivrableReply> getCompleterMethod;
    if ((getCompleterMethod = LivrableRpcGrpc.getCompleterMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getCompleterMethod = LivrableRpcGrpc.getCompleterMethod) == null) {
          LivrableRpcGrpc.getCompleterMethod = getCompleterMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.CompleterRequest, tn.projet.livrable.proto.LivrableReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Completer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.CompleterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.LivrableReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("Completer"))
              .build();
        }
      }
    }
    return getCompleterMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.VersionRequest,
      tn.projet.livrable.proto.LivrableReply> getAjouterVersionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AjouterVersion",
      requestType = tn.projet.livrable.proto.VersionRequest.class,
      responseType = tn.projet.livrable.proto.LivrableReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.VersionRequest,
      tn.projet.livrable.proto.LivrableReply> getAjouterVersionMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.VersionRequest, tn.projet.livrable.proto.LivrableReply> getAjouterVersionMethod;
    if ((getAjouterVersionMethod = LivrableRpcGrpc.getAjouterVersionMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getAjouterVersionMethod = LivrableRpcGrpc.getAjouterVersionMethod) == null) {
          LivrableRpcGrpc.getAjouterVersionMethod = getAjouterVersionMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.VersionRequest, tn.projet.livrable.proto.LivrableReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AjouterVersion"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.VersionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.LivrableReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("AjouterVersion"))
              .build();
        }
      }
    }
    return getAjouterVersionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<tn.projet.livrable.proto.IdRequest,
      tn.projet.livrable.proto.LivrableReply> getTerminerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Terminer",
      requestType = tn.projet.livrable.proto.IdRequest.class,
      responseType = tn.projet.livrable.proto.LivrableReply.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<tn.projet.livrable.proto.IdRequest,
      tn.projet.livrable.proto.LivrableReply> getTerminerMethod() {
    io.grpc.MethodDescriptor<tn.projet.livrable.proto.IdRequest, tn.projet.livrable.proto.LivrableReply> getTerminerMethod;
    if ((getTerminerMethod = LivrableRpcGrpc.getTerminerMethod) == null) {
      synchronized (LivrableRpcGrpc.class) {
        if ((getTerminerMethod = LivrableRpcGrpc.getTerminerMethod) == null) {
          LivrableRpcGrpc.getTerminerMethod = getTerminerMethod =
              io.grpc.MethodDescriptor.<tn.projet.livrable.proto.IdRequest, tn.projet.livrable.proto.LivrableReply>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Terminer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.IdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  tn.projet.livrable.proto.LivrableReply.getDefaultInstance()))
              .setSchemaDescriptor(new LivrableRpcMethodDescriptorSupplier("Terminer"))
              .build();
        }
      }
    }
    return getTerminerMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LivrableRpcStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LivrableRpcStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LivrableRpcStub>() {
        @java.lang.Override
        public LivrableRpcStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LivrableRpcStub(channel, callOptions);
        }
      };
    return LivrableRpcStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LivrableRpcBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LivrableRpcBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LivrableRpcBlockingStub>() {
        @java.lang.Override
        public LivrableRpcBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LivrableRpcBlockingStub(channel, callOptions);
        }
      };
    return LivrableRpcBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LivrableRpcFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LivrableRpcFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LivrableRpcFutureStub>() {
        @java.lang.Override
        public LivrableRpcFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LivrableRpcFutureStub(channel, callOptions);
        }
      };
    return LivrableRpcFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void creer(tn.projet.livrable.proto.CreerRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreerMethod(), responseObserver);
    }

    /**
     */
    default void trouver(tn.projet.livrable.proto.IdRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTrouverMethod(), responseObserver);
    }

    /**
     */
    default void trouverParTache(tn.projet.livrable.proto.TacheRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTrouverParTacheMethod(), responseObserver);
    }

    /**
     */
    default void lister(tn.projet.livrable.proto.Vide request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.ListeReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListerMethod(), responseObserver);
    }

    /**
     */
    default void completer(tn.projet.livrable.proto.CompleterRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleterMethod(), responseObserver);
    }

    /**
     */
    default void ajouterVersion(tn.projet.livrable.proto.VersionRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAjouterVersionMethod(), responseObserver);
    }

    /**
     */
    default void terminer(tn.projet.livrable.proto.IdRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTerminerMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LivrableRpc.
   */
  public static abstract class LivrableRpcImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LivrableRpcGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LivrableRpc.
   */
  public static final class LivrableRpcStub
      extends io.grpc.stub.AbstractAsyncStub<LivrableRpcStub> {
    private LivrableRpcStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LivrableRpcStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LivrableRpcStub(channel, callOptions);
    }

    /**
     */
    public void creer(tn.projet.livrable.proto.CreerRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void trouver(tn.projet.livrable.proto.IdRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTrouverMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void trouverParTache(tn.projet.livrable.proto.TacheRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTrouverParTacheMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void lister(tn.projet.livrable.proto.Vide request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.ListeReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void completer(tn.projet.livrable.proto.CompleterRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompleterMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ajouterVersion(tn.projet.livrable.proto.VersionRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAjouterVersionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void terminer(tn.projet.livrable.proto.IdRequest request,
        io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTerminerMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LivrableRpc.
   */
  public static final class LivrableRpcBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LivrableRpcBlockingStub> {
    private LivrableRpcBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LivrableRpcBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LivrableRpcBlockingStub(channel, callOptions);
    }

    /**
     */
    public tn.projet.livrable.proto.LivrableReply creer(tn.projet.livrable.proto.CreerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreerMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.projet.livrable.proto.LivrableReply trouver(tn.projet.livrable.proto.IdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTrouverMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.projet.livrable.proto.LivrableReply trouverParTache(tn.projet.livrable.proto.TacheRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTrouverParTacheMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.projet.livrable.proto.ListeReply lister(tn.projet.livrable.proto.Vide request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListerMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.projet.livrable.proto.LivrableReply completer(tn.projet.livrable.proto.CompleterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompleterMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.projet.livrable.proto.LivrableReply ajouterVersion(tn.projet.livrable.proto.VersionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAjouterVersionMethod(), getCallOptions(), request);
    }

    /**
     */
    public tn.projet.livrable.proto.LivrableReply terminer(tn.projet.livrable.proto.IdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTerminerMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LivrableRpc.
   */
  public static final class LivrableRpcFutureStub
      extends io.grpc.stub.AbstractFutureStub<LivrableRpcFutureStub> {
    private LivrableRpcFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LivrableRpcFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LivrableRpcFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.LivrableReply> creer(
        tn.projet.livrable.proto.CreerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.LivrableReply> trouver(
        tn.projet.livrable.proto.IdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTrouverMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.LivrableReply> trouverParTache(
        tn.projet.livrable.proto.TacheRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTrouverParTacheMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.ListeReply> lister(
        tn.projet.livrable.proto.Vide request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.LivrableReply> completer(
        tn.projet.livrable.proto.CompleterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompleterMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.LivrableReply> ajouterVersion(
        tn.projet.livrable.proto.VersionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAjouterVersionMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<tn.projet.livrable.proto.LivrableReply> terminer(
        tn.projet.livrable.proto.IdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTerminerMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREER = 0;
  private static final int METHODID_TROUVER = 1;
  private static final int METHODID_TROUVER_PAR_TACHE = 2;
  private static final int METHODID_LISTER = 3;
  private static final int METHODID_COMPLETER = 4;
  private static final int METHODID_AJOUTER_VERSION = 5;
  private static final int METHODID_TERMINER = 6;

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
        case METHODID_CREER:
          serviceImpl.creer((tn.projet.livrable.proto.CreerRequest) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply>) responseObserver);
          break;
        case METHODID_TROUVER:
          serviceImpl.trouver((tn.projet.livrable.proto.IdRequest) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply>) responseObserver);
          break;
        case METHODID_TROUVER_PAR_TACHE:
          serviceImpl.trouverParTache((tn.projet.livrable.proto.TacheRequest) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply>) responseObserver);
          break;
        case METHODID_LISTER:
          serviceImpl.lister((tn.projet.livrable.proto.Vide) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.ListeReply>) responseObserver);
          break;
        case METHODID_COMPLETER:
          serviceImpl.completer((tn.projet.livrable.proto.CompleterRequest) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply>) responseObserver);
          break;
        case METHODID_AJOUTER_VERSION:
          serviceImpl.ajouterVersion((tn.projet.livrable.proto.VersionRequest) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply>) responseObserver);
          break;
        case METHODID_TERMINER:
          serviceImpl.terminer((tn.projet.livrable.proto.IdRequest) request,
              (io.grpc.stub.StreamObserver<tn.projet.livrable.proto.LivrableReply>) responseObserver);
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
          getCreerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.CreerRequest,
              tn.projet.livrable.proto.LivrableReply>(
                service, METHODID_CREER)))
        .addMethod(
          getTrouverMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.IdRequest,
              tn.projet.livrable.proto.LivrableReply>(
                service, METHODID_TROUVER)))
        .addMethod(
          getTrouverParTacheMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.TacheRequest,
              tn.projet.livrable.proto.LivrableReply>(
                service, METHODID_TROUVER_PAR_TACHE)))
        .addMethod(
          getListerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.Vide,
              tn.projet.livrable.proto.ListeReply>(
                service, METHODID_LISTER)))
        .addMethod(
          getCompleterMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.CompleterRequest,
              tn.projet.livrable.proto.LivrableReply>(
                service, METHODID_COMPLETER)))
        .addMethod(
          getAjouterVersionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.VersionRequest,
              tn.projet.livrable.proto.LivrableReply>(
                service, METHODID_AJOUTER_VERSION)))
        .addMethod(
          getTerminerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              tn.projet.livrable.proto.IdRequest,
              tn.projet.livrable.proto.LivrableReply>(
                service, METHODID_TERMINER)))
        .build();
  }

  private static abstract class LivrableRpcBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LivrableRpcBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return tn.projet.livrable.proto.Livrable.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LivrableRpc");
    }
  }

  private static final class LivrableRpcFileDescriptorSupplier
      extends LivrableRpcBaseDescriptorSupplier {
    LivrableRpcFileDescriptorSupplier() {}
  }

  private static final class LivrableRpcMethodDescriptorSupplier
      extends LivrableRpcBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    LivrableRpcMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (LivrableRpcGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LivrableRpcFileDescriptorSupplier())
              .addMethod(getCreerMethod())
              .addMethod(getTrouverMethod())
              .addMethod(getTrouverParTacheMethod())
              .addMethod(getListerMethod())
              .addMethod(getCompleterMethod())
              .addMethod(getAjouterVersionMethod())
              .addMethod(getTerminerMethod())
              .build();
        }
      }
    }
    return result;
  }
}
