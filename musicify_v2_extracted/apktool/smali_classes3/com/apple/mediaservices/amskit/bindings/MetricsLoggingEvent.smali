.class public Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public static native SentryTopic()Ljava/lang/String;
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
.method public native withBreadcrumbs(Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCategory(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withClientApp(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCurrentProcess(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEngagementEventType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withError(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withErrorCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorDomain(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withErrorMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withErrorTitle(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withErrorUserInfoCryptoCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoCryptoCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoCryptoCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoEngagementPresented(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoEngagementPresented([Z)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoServerErrorCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoServerErrorCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoServerErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoStatusCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoStatusCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withErrorUserInfoStatusCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withEventDestinations(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventInlineInterruption(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withEventInlineInterruption([Z)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withEventParamEventType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventParamItemId(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventParamProductType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventParamSource(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventParamSuccess(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventPlacement(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventServiceType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEventStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withJSVersionMap(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withJSVersions(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withLogLevel(B)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::MetricsLogLevel"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withOriginatingURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withOriginatingURLParamBagProfile(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withOriginatingURLParamBagProfileVersion(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withReleaseVersion(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withSubsystem(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withURLParamBagProfile(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withURLParamBagProfileVersion(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUnderlyingErrorCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorDomain(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUnderlyingErrorMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUnderlyingErrorTitle(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUnderlyingErrorUserInfoCryptoCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoCryptoCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoCryptoCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoEngagementPresented(Lorg/bytedeco/javacpp/BoolPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoEngagementPresented([Z)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoServerErrorCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoServerErrorCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoServerErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoStatusCode(Ljava/nio/LongBuffer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoStatusCode(Lorg/bytedeco/javacpp/LongPointer;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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

.method public native withUnderlyingErrorUserInfoStatusCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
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
