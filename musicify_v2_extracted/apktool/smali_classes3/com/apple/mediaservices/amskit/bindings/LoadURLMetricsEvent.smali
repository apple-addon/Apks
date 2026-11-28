.class public Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
.super Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native DefaultTopic()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method


# virtual methods
.method public native withAppleTimingApp(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCellularDataBearerTechnology(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCompressedResponseMessageSize(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/LongBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCompressedResponseMessageSize(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/LongPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCompressedResponseMessageSize([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withConfig(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withConnectionEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withConnectionStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withConnectionType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCorrelationKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withDNSServers(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withDNSServers(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withDataCenterEnvironment(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withDomainLookupEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withDomainLookupStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEdgeNodeCacheStatus(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withError(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withFetchStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withHTTPTransactionMetrics(Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native withIsCachedResponse(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/BoolPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withIsCachedResponse([Z)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withIsReusedConnection(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/BoolPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withIsReusedConnection([Z)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withNetworkProtocolName(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withOriginatingBundleIdentifier(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRedirectCount(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/LongBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRedirectCount(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/LongPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRedirectCount([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestMessageSize(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/LongBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestMessageSize(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/LongPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestMessageSize([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestMethod(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withRequestURL(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withResolvedIPAddress(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withResponseEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withResponseStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withResponseTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withResponseTimePoint(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withSecureConnectionEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withSecureConnectionStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withStatusCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/LongBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withStatusCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/LongPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withStatusCode([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withTCPFastOpenEnabled(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/BoolPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withTCPFastOpenEnabled([Z)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUncompressedResponseMessageSize(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/LongBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUncompressedResponseMessageSize(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/LongPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUncompressedResponseMessageSize([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withWTResponseHeader(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSamplingPercentageCachedResponse(Ljava/nio/DoubleBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/DoubleBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSamplingPercentageCachedResponse(Lorg/bytedeco/javacpp/DoublePointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/DoublePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSamplingPercentageCachedResponse([D)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [D
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSamplingPercentageUsers(Ljava/nio/DoubleBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/DoubleBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSamplingPercentageUsers(Lorg/bytedeco/javacpp/DoublePointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/DoublePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSamplingPercentageUsers([D)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [D
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSessionDuration(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/nio/LongBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSessionDuration(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Lorg/bytedeco/javacpp/LongPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXPSessionDuration([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # [J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withXXDCResponseHeader(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method
