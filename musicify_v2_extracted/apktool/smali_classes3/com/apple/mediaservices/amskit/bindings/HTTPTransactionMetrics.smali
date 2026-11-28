.class public Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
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

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->allocateArray(J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public native cellularDataBearerTechnology(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native cellularDataBearerTechnology()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native compressedResponseMessageSize(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native compressedResponseMessageSize()Lorg/bytedeco/javacpp/LongPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::uint64_t*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native connectionEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native connectionEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native connectionReused(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native connectionReused()Lorg/bytedeco/javacpp/BoolPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native connectionStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native connectionStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native domainLookupEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native domainLookupEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native domainLookupStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native domainLookupStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native fetchStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native fetchStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native formattedDNSAddresses(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native formattedDNSAddresses()Lcom/apple/mediaservices/amskit/bindings/StringVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public getPointer(J)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->getPointer(J)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    move-result-object p0

    return-object p0
.end method

.method public native isConstrained(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native isConstrained()Lorg/bytedeco/javacpp/BoolPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native isTCPFastOpenEnabled(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native isTCPFastOpenEnabled()Lorg/bytedeco/javacpp/BoolPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native networkProtocolName(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native networkProtocolName()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public position(J)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->position(J)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    move-result-object p0

    return-object p0
.end method

.method public native redirectCount(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native redirectCount()Lorg/bytedeco/javacpp/LongPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::uint64_t*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native requestEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native requestEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native requestMessageSize(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native requestMessageSize()Lorg/bytedeco/javacpp/LongPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::uint64_t*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native requestStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native requestStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native resolvedIPAddress(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native resolvedIPAddress()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native responseEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native responseEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native responseLoadedFromCache(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native responseLoadedFromCache()Lorg/bytedeco/javacpp/BoolPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native responseStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native responseStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native secureConnectionEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native secureConnectionEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native secureConnectionStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native secureConnectionStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native uncompressedResponseMessageSize(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;
.end method

.method public native uncompressedResponseMessageSize()Lorg/bytedeco/javacpp/LongPointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::uint64_t*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method
