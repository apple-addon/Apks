.class public final Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;
.super Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;,
        Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\t\n\u0002\u0008\u0011\n\u0002\u0010\u000b\n\u0002\u00081\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008%\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0004\u00a3\u0001\u00a4\u0001B\u0011\u0008\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B?\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0014\u0008\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0004\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018RH\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\u00192\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\u00198G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 R(\u0010\u000c\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R(\u0010(\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008&\u0010#\"\u0004\u0008\'\u0010%R(\u0010+\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010#\"\u0004\u0008*\u0010%R(\u0010.\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010#\"\u0004\u0008-\u0010%R(\u00104\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R(\u00107\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010#\"\u0004\u00086\u0010%R(\u0010:\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u0010#\"\u0004\u00089\u0010%R(\u0010=\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010#\"\u0004\u0008<\u0010%R(\u0010@\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u00101\"\u0004\u0008?\u00103R(\u0010F\u001a\u0004\u0018\u00010A2\u0008\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER(\u0010I\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008G\u00101\"\u0004\u0008H\u00103R(\u0010L\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u00101\"\u0004\u0008K\u00103R4\u0010O\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010\u001e\"\u0004\u0008N\u0010 R(\u0010T\u001a\u0004\u0018\u00010\u001b2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010SR(\u0010W\u001a\u0004\u0018\u00010A2\u0008\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u0010C\"\u0004\u0008V\u0010ER(\u0010Z\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008X\u0010#\"\u0004\u0008Y\u0010%R(\u0010]\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008[\u0010#\"\u0004\u0008\\\u0010%R(\u0010`\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u0010#\"\u0004\u0008_\u0010%R(\u0010c\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008a\u0010#\"\u0004\u0008b\u0010%R(\u0010f\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010#\"\u0004\u0008e\u0010%R(\u0010i\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010#\"\u0004\u0008h\u0010%R(\u0010l\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008j\u0010#\"\u0004\u0008k\u0010%R(\u0010o\u001a\u0004\u0018\u00010\u001b2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008m\u0010Q\"\u0004\u0008n\u0010SR4\u0010r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010\u001e\"\u0004\u0008q\u0010 R(\u0010x\u001a\u0004\u0018\u00010s2\u0008\u0010\u001c\u001a\u0004\u0018\u00010s8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u0010u\"\u0004\u0008v\u0010wR(\u0010~\u001a\u0004\u0018\u00010y2\u0008\u0010\u001c\u001a\u0004\u0018\u00010y8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010}R*\u0010\u0081\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\r\u001a\u0004\u0008\u007f\u0010#\"\u0005\u0008\u0080\u0001\u0010%R*\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0082\u0001\u0010#\"\u0005\u0008\u0083\u0001\u0010%R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0084\u0001\u00101\"\u0005\u0008\u0085\u0001\u00103R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0087\u0001\u0010#\"\u0005\u0008\u0088\u0001\u0010%R+\u0010\u008c\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008a\u0001\u0010#\"\u0005\u0008\u008b\u0001\u0010%R+\u0010\u008f\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008d\u0001\u0010#\"\u0005\u0008\u008e\u0001\u0010%R+\u0010\u0092\u0001\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0090\u0001\u00101\"\u0005\u0008\u0091\u0001\u00103R+\u0010\u0095\u0001\u001a\u0004\u0018\u00010A2\u0008\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0093\u0001\u0010C\"\u0005\u0008\u0094\u0001\u0010ER+\u0010\u0098\u0001\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0096\u0001\u00101\"\u0005\u0008\u0097\u0001\u00103R+\u0010\u009b\u0001\u001a\u0004\u0018\u00010/2\u0008\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0099\u0001\u00101\"\u0005\u0008\u009a\u0001\u00103R+\u0010\u009e\u0001\u001a\u0004\u0018\u00010y2\u0008\u0010\u001c\u001a\u0004\u0018\u00010y8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009c\u0001\u0010{\"\u0005\u0008\u009d\u0001\u0010}R\u0018\u0010\u00a2\u0001\u001a\u00030\u009f\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\u00a8\u0006\u00a5\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;",
        "ptr",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;)V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "",
        "subsystem",
        "category",
        "Lkotlin/Function1;",
        "",
        "block",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;Loi/l;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "jsVersions",
        "withJSVersions",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "",
        "throwable",
        "withError",
        "(Ljava/lang/Throwable;)V",
        "",
        "Lkotlin/Pair;",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "value",
        "getBreadcrumbs",
        "()Ljava/util/List;",
        "setBreadcrumbs",
        "(Ljava/util/List;)V",
        "breadcrumbs",
        "getCategory",
        "()Ljava/lang/String;",
        "setCategory",
        "(Ljava/lang/String;)V",
        "getClientApp",
        "setClientApp",
        "clientApp",
        "getCurrentProcess",
        "setCurrentProcess",
        "currentProcess",
        "getEngagementEventType",
        "setEngagementEventType",
        "engagementEventType",
        "",
        "getErrorCode",
        "()Ljava/lang/Long;",
        "setErrorCode",
        "(Ljava/lang/Long;)V",
        "errorCode",
        "getErrorDomain",
        "setErrorDomain",
        "errorDomain",
        "getErrorMessage",
        "setErrorMessage",
        "errorMessage",
        "getErrorTitle",
        "setErrorTitle",
        "errorTitle",
        "getErrorUserInfoCryptoCode",
        "setErrorUserInfoCryptoCode",
        "errorUserInfoCryptoCode",
        "",
        "getErrorUserInfoEngagementPresented",
        "()Ljava/lang/Boolean;",
        "setErrorUserInfoEngagementPresented",
        "(Ljava/lang/Boolean;)V",
        "errorUserInfoEngagementPresented",
        "getErrorUserInfoServerErrorCode",
        "setErrorUserInfoServerErrorCode",
        "errorUserInfoServerErrorCode",
        "getErrorUserInfoStatusCode",
        "setErrorUserInfoStatusCode",
        "errorUserInfoStatusCode",
        "getEventDestinations",
        "setEventDestinations",
        "eventDestinations",
        "getEventEndTime",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "setEventEndTime",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V",
        "eventEndTime",
        "getEventInlineInterruption",
        "setEventInlineInterruption",
        "eventInlineInterruption",
        "getEventParamEventType",
        "setEventParamEventType",
        "eventParamEventType",
        "getEventParamItemId",
        "setEventParamItemId",
        "eventParamItemId",
        "getEventParamProductType",
        "setEventParamProductType",
        "eventParamProductType",
        "getEventParamSource",
        "setEventParamSource",
        "eventParamSource",
        "getEventParamSuccess",
        "setEventParamSuccess",
        "eventParamSuccess",
        "getEventPlacement",
        "setEventPlacement",
        "eventPlacement",
        "getEventServiceType",
        "setEventServiceType",
        "eventServiceType",
        "getEventStartTime",
        "setEventStartTime",
        "eventStartTime",
        "getJsVersionMap",
        "setJsVersionMap",
        "jsVersionMap",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;",
        "getLogLevel",
        "()Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;",
        "setLogLevel",
        "(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;)V",
        "logLevel",
        "Ljava/net/URL;",
        "getOriginatingURL",
        "()Ljava/net/URL;",
        "setOriginatingURL",
        "(Ljava/net/URL;)V",
        "originatingURL",
        "getReleaseVersion",
        "setReleaseVersion",
        "releaseVersion",
        "getSubsystem",
        "setSubsystem",
        "getUnderlyingErrorCode",
        "setUnderlyingErrorCode",
        "underlyingErrorCode",
        "getUnderlyingErrorDomain",
        "setUnderlyingErrorDomain",
        "underlyingErrorDomain",
        "getUnderlyingErrorMessage",
        "setUnderlyingErrorMessage",
        "underlyingErrorMessage",
        "getUnderlyingErrorTitle",
        "setUnderlyingErrorTitle",
        "underlyingErrorTitle",
        "getUnderlyingErrorUserInfoCryptoCode",
        "setUnderlyingErrorUserInfoCryptoCode",
        "underlyingErrorUserInfoCryptoCode",
        "getUnderlyingErrorUserInfoEngagementPresented",
        "setUnderlyingErrorUserInfoEngagementPresented",
        "underlyingErrorUserInfoEngagementPresented",
        "getUnderlyingErrorUserInfoServerErrorCode",
        "setUnderlyingErrorUserInfoServerErrorCode",
        "underlyingErrorUserInfoServerErrorCode",
        "getUnderlyingErrorUserInfoStatusCode",
        "setUnderlyingErrorUserInfoStatusCode",
        "underlyingErrorUserInfoStatusCode",
        "getUrl",
        "setUrl",
        "url",
        "Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;",
        "getLoggingEvent",
        "()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;",
        "loggingEvent",
        "MetricsLogLevel",
        "Subsystems",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subsystem"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "category"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;->Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr$Companion;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr$Companion;->make(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;)V

    .line 5
    invoke-interface {p5, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;Loi/l;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    .line 2
    new-instance p5, LI/c1;

    const/4 p6, 0x6

    invoke-direct {p5, p6}, LI/c1;-><init>(I)V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.EventUPtr<*>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V

    return-void
.end method

.method private static final _init_$lambda$0(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->_init_$lambda$0(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final getBreadcrumbs()Ljava/util/List;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getCategory()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getClientApp()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getCurrentProcess()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEngagementEventType()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorDomain()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorMessage()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorTitle()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorUserInfoCryptoCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorUserInfoEngagementPresented()Ljava/lang/Boolean;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorUserInfoServerErrorCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getErrorUserInfoStatusCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventDestinations()Ljava/util/List;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventInlineInterruption()Ljava/lang/Boolean;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventParamEventType()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventParamItemId()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventParamProductType()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventParamSource()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventParamSuccess()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventPlacement()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventServiceType()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEventStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getJsVersionMap()Ljava/util/List;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getLogLevel()Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getOriginatingURL()Ljava/net/URL;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getReleaseVersion()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getSubsystem()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorDomain()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorMessage()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorTitle()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorUserInfoCryptoCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorUserInfoEngagementPresented()Ljava/lang/Boolean;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorUserInfoServerErrorCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUnderlyingErrorUserInfoStatusCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUrl()Ljava/net/URL;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final setBreadcrumbs(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withBreadcrumbs(Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    int-to-long v1, v1

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;->reserve(J)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Lkotlin/Pair;

    .line 48
    .line 49
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;

    .line 50
    .line 51
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 56
    .line 57
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v2, v3, v1}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;->pushBack(Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withBreadcrumbs(Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final setCategory(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withCategory(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setClientApp(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withClientApp(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setCurrentProcess(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withCurrentProcess(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEngagementEventType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEngagementEventType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setErrorCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setErrorDomain(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorDomain(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setErrorMessage(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setErrorTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorTitle(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setErrorUserInfoCryptoCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorUserInfoCryptoCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setErrorUserInfoEngagementPresented(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    new-array v0, v0, [Z

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-boolean p1, v0, v1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorUserInfoEngagementPresented([Z)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setErrorUserInfoServerErrorCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorUserInfoServerErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setErrorUserInfoStatusCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withErrorUserInfoStatusCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setEventDestinations(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->push_back(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :cond_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventDestinations(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final setEventEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventEndTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setEventInlineInterruption(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    new-array v0, v0, [Z

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-boolean p1, v0, v1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventInlineInterruption([Z)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setEventParamEventType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventParamEventType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventParamItemId(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventParamItemId(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventParamProductType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventParamProductType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventParamSource(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventParamSource(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventParamSuccess(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventParamSuccess(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventPlacement(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventPlacement(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventServiceType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventServiceType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setEventStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withEventStartTime(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setJsVersionMap(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->push_back(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :cond_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withJSVersionMap(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final setLogLevel(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;->getNativeValue$AMSKit_fullRelease()B

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withLogLevel(B)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setOriginatingURL(Ljava/net/URL;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withOriginatingURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setReleaseVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withReleaseVersion(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setSubsystem(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withSubsystem(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setUnderlyingErrorCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setUnderlyingErrorDomain(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorDomain(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setUnderlyingErrorMessage(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorMessage(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setUnderlyingErrorTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorTitle(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setUnderlyingErrorUserInfoCryptoCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorUserInfoCryptoCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setUnderlyingErrorUserInfoEngagementPresented(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    new-array v0, v0, [Z

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-boolean p1, v0, v1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorUserInfoEngagementPresented([Z)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setUnderlyingErrorUserInfoServerErrorCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorUserInfoServerErrorCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setUnderlyingErrorUserInfoStatusCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withUnderlyingErrorUserInfoStatusCode([J)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setUrl(Ljava/net/URL;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final withError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "throwable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withError(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final withJSVersions(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    .line 1
    const-string v0, "jsVersions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->getLoggingEvent()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;->withJSVersions(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;

    .line 15
    .line 16
    .line 17
    return-void
.end method
