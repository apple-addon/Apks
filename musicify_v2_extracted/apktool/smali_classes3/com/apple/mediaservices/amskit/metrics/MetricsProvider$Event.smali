.class public Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Event"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;,
        Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;,
        Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;,
        Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\n\n\u0002\u00080\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0016\u0018\u0000 \u0087\u00012\u00020\u0001:\u0006\u0088\u0001\u0089\u0001\u0087\u0001B\u0017\u0008\u0000\u0012\u000c\u0010\u0003\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B7\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0008\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0004\u0008\u0004\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0017\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u0014H\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J1\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020%\u00a2\u0006\u0004\u0008#\u0010&J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\'\u00a2\u0006\u0004\u0008#\u0010(J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008#\u0010)J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020*\u00a2\u0006\u0004\u0008#\u0010+J\u001d\u0010-\u001a\n ,*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0018\u001a\u00020\u0008\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u00102\u001a\u00020/H\u0000\u00a2\u0006\u0004\u00080\u00101R\u001c\u0010\u0003\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00103R\u0011\u0010\t\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u00084\u00105R(\u0010:\u001a\u0004\u0018\u00010\u00082\u0008\u00106\u001a\u0004\u0018\u00010\u00088F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00087\u00105\"\u0004\u00088\u00109R$\u0010@\u001a\u00020;2\u0006\u00106\u001a\u00020;8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R$\u0010A\u001a\u00020!2\u0006\u00106\u001a\u00020!8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR$\u0010G\u001a\u00020!2\u0006\u00106\u001a\u00020!8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010B\"\u0004\u0008F\u0010DR(\u0010M\u001a\u0004\u0018\u00010H2\u0008\u00106\u001a\u0004\u0018\u00010H8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR$\u0010T\u001a\u00020N2\u0006\u0010O\u001a\u00020N8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010SR$\u0010W\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u00105\"\u0004\u0008V\u00109R$\u0010Z\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008X\u00105\"\u0004\u0008Y\u00109R$\u0010]\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008[\u00105\"\u0004\u0008\\\u00109R$\u0010`\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u00105\"\u0004\u0008_\u00109R$\u0010d\u001a\u00020/2\u0006\u00106\u001a\u00020/8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008a\u00101\"\u0004\u0008b\u0010cR$\u0010g\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008e\u00105\"\u0004\u0008f\u00109R$\u0010j\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008h\u00105\"\u0004\u0008i\u00109R$\u0010m\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008k\u00105\"\u0004\u0008l\u00109R$\u0010p\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008n\u00105\"\u0004\u0008o\u00109R$\u0010s\u001a\u00020/2\u0006\u00106\u001a\u00020/8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008q\u00101\"\u0004\u0008r\u0010cR$\u0010v\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u00105\"\u0004\u0008u\u00109R$\u0010y\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u00105\"\u0004\u0008x\u00109R$\u0010~\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010}R)\u0010\u0084\u0001\u001a\u00020\u007f2\u0006\u00106\u001a\u00020\u007f8G@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0080\u0001\u0010\u0081\u0001\"\u0006\u0008\u0082\u0001\u0010\u0083\u0001R&\u0010O\u001a\u00020N2\u0006\u00106\u001a\u00020N8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0085\u0001\u0010Q\"\u0005\u0008\u0086\u0001\u0010S\u00a8\u0006\u008a\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;",
        "event",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "",
        "topic",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "Lkotlin/Function1;",
        "",
        "block",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)V",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        "get$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        "get",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "takeValue$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "takeValue",
        "key",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "time",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;",
        "format",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;",
        "clampOption",
        "withTimePoint",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;)V",
        "",
        "obj",
        "withValue",
        "(Ljava/lang/String;Z)V",
        "",
        "(Ljava/lang/String;D)V",
        "",
        "(Ljava/lang/String;J)V",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V",
        "kotlin.jvm.PlatformType",
        "withoutValue",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getProperties$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getProperties",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;",
        "getTopic",
        "()Ljava/lang/String;",
        "value",
        "getType",
        "setType",
        "(Ljava/lang/String;)V",
        "type",
        "Ljava/util/UUID;",
        "getIdentifier",
        "()Ljava/util/UUID;",
        "setIdentifier",
        "(Ljava/util/UUID;)V",
        "identifier",
        "isAnonymous",
        "()Z",
        "setAnonymous",
        "(Z)V",
        "getPreventSampling",
        "setPreventSampling",
        "preventSampling",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "getAccountIdentity",
        "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "setAccountIdentity",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V",
        "accountIdentity",
        "",
        "version",
        "getBaseVersion",
        "()S",
        "setBaseVersion",
        "(S)V",
        "baseVersion",
        "getBundleIdentifier",
        "setBundleIdentifier",
        "bundleIdentifier",
        "getBundleVersion",
        "setBundleVersion",
        "bundleVersion",
        "getOperatingSystemBuildNumber",
        "setOperatingSystemBuildNumber",
        "operatingSystemBuildNumber",
        "getOperatingSystemName",
        "setOperatingSystemName",
        "operatingSystemName",
        "getPageDetails",
        "setPageDetails",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "pageDetails",
        "getPageIdentifier",
        "setPageIdentifier",
        "pageIdentifier",
        "getPageType",
        "setPageType",
        "pageType",
        "getCanaryIdentifier",
        "setCanaryIdentifier",
        "canaryIdentifier",
        "getClientIdentifier",
        "setClientIdentifier",
        "clientIdentifier",
        "getEngagementMetrics",
        "setEngagementMetrics",
        "engagementMetrics",
        "getPlatform",
        "setPlatform",
        "platform",
        "getPlatformVersion",
        "setPlatformVersion",
        "platformVersion",
        "getTimePoint",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "setTimePoint",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V",
        "timePoint",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;",
        "getTimezoneOffset",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;",
        "setTimezoneOffset",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;)V",
        "timezoneOffset",
        "getVersion",
        "setVersion",
        "Companion",
        "MetricsTimeFormat",
        "ClampOption",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;


# instance fields
.field private event:Lcom/apple/mediaservices/amskit/bindings/EventUPtr;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amskit/bindings/EventUPtr<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->Companion:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "topic"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;->Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr$Companion;

    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v1, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p3

    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr$Companion;->make$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V

    .line 5
    invoke-interface {p4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 2
    new-instance p4, LE1/K;

    const/4 p5, 0x7

    invoke-direct {p4, p5}, LE1/K;-><init>(I)V

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/EventUPtr<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->event:Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    return-void
.end method

.method private static final _init_$lambda$0(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;)Lkotlin/Unit;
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

.method public static synthetic a(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->_init_$lambda$0(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic withTimePoint$default(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p6, :cond_2

    .line 2
    .line 3
    and-int/lit8 p6, p5, 0x4

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    sget-object p3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;->EpochMilliseconds:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;

    .line 8
    .line 9
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 10
    .line 11
    if-eqz p5, :cond_1

    .line 12
    .line 13
    sget-object p4, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;->DontClamp:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;

    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->withTimePoint(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    .line 21
    const-string p1, "Super calls with default arguments not supported in this target, function: withTimePoint"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method


# virtual methods
.method public final get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->event:Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;->get()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final getAccountIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->getAccountIdentity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v2, "getAccountIdentity(...)"

    .line 14
    .line 15
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final getBaseVersion()S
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

.method public final getBundleIdentifier()Ljava/lang/String;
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

.method public final getBundleVersion()Ljava/lang/String;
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

.method public final getCanaryIdentifier()Ljava/lang/String;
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

.method public final getClientIdentifier()Ljava/lang/String;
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

.method public final getEngagementMetrics()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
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

.method public final getIdentifier()Ljava/util/UUID;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->getIdentifier()Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "let(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final getOperatingSystemBuildNumber()Ljava/lang/String;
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

.method public final getOperatingSystemName()Ljava/lang/String;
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

.method public final getPageDetails()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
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

.method public final getPageIdentifier()Ljava/lang/String;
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

.method public final getPageType()Ljava/lang/String;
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

.method public final getPlatform()Ljava/lang/String;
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

.method public final getPlatformVersion()Ljava/lang/String;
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

.method public final getPreventSampling()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->getPreventSampling()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getProperties$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->getProperties()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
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

.method public final getTimezoneOffset()Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;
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

.method public final getTopic()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->getTopic()Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getType()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->getType()Lorg/bytedeco/javacpp/BytePointer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getVersion()S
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

.method public final isAnonymous()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->isAnonymous()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final setAccountIdentity(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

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
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withAccountIdentity(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setAnonymous(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withIsAnonymous(Z)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setBaseVersion(S)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withBaseVersion(S)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setBundleIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withBundleIdentifier(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setBundleVersion(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withBundleVersion(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setCanaryIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withCanaryIdentifier(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setClientIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withClientIdentifier(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setEngagementMetrics(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withEngagementMetrics(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final setIdentifier(Ljava/util/UUID;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/UUID;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/UUID;-><init>(Ljava/util/UUID;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withIdentifier(Lcom/apple/mediaservices/amskit/bindings/UUID;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final setOperatingSystemBuildNumber(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withOperatingSystemBuildNumber(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setOperatingSystemName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withOperatingSystemName(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setPageDetails(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withPageDetails(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final setPageIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withPageIdentifier(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setPageType(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withPageType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setPlatform(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withPlatform(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setPlatformVersion(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withPlatformVersion(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setPreventSampling(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withPreventSampling(Z)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setTimezoneOffset(Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withTimezoneOffset(Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setVersion(S)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withVersion(S)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public takeValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bindings/EventUPtr<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->event:Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 6
    .line 7
    new-instance v0, Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricAlreadyUsedException;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->event:Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    .line 19
    .line 20
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final withTimePoint(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;)V
    .locals 5

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "time"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "format"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "clampOption"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 22
    .line 23
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    aget p3, v0, p3

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    const/4 v1, 0x2

    .line 31
    const/4 v2, 0x1

    .line 32
    if-eq p3, v2, :cond_3

    .line 33
    .line 34
    if-eq p3, v1, :cond_2

    .line 35
    .line 36
    const/4 v3, 0x3

    .line 37
    if-eq p3, v3, :cond_1

    .line 38
    .line 39
    const/4 v4, 0x4

    .line 40
    if-eq p3, v4, :cond_4

    .line 41
    .line 42
    const/4 v3, 0x5

    .line 43
    if-ne p3, v3, :cond_0

    .line 44
    .line 45
    move v3, v4

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    new-instance p0, Lai/n;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_1
    move v3, v1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move v3, v2

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    move v3, v0

    .line 58
    :cond_4
    :goto_0
    sget-object p3, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$WhenMappings;->$EnumSwitchMapping$1:[I

    .line 59
    .line 60
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    aget p3, p3, p4

    .line 65
    .line 66
    if-eq p3, v2, :cond_6

    .line 67
    .line 68
    if-ne p3, v1, :cond_5

    .line 69
    .line 70
    move v0, v2

    .line 71
    goto :goto_1

    .line 72
    :cond_5
    new-instance p0, Lai/n;

    .line 73
    .line 74
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_6
    :goto_1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0, p1, p2, v3, v0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withTimePoint(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;BB)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final withValue(Ljava/lang/String;D)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    move-result-object p0

    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;D)V

    return-void
.end method

.method public final withValue(Ljava/lang/String;J)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    move-result-object p0

    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;J)V

    return-void
.end method

.method public final withValue(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "obj"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    move-result-object p0

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    move-result-object p2

    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V

    return-void
.end method

.method public final withValue(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "obj"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final withValue(Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->withValue(Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;Ljava/lang/String;Z)V

    return-void
.end method

.method public final withoutValue(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;->withoutValue(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
