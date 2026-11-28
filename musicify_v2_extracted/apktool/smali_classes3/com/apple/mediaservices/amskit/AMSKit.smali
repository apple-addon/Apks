.class public final Lcom/apple/mediaservices/amskit/AMSKit;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/AMSKit$Companion;,
        Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;,
        Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;,
        Lcom/apple/mediaservices/amskit/AMSKit$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 r2\u00060\u0001j\u0002`\u0002:\u0003strB\u00a1\u0001\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0008\u0008\u0002\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008%\u0010&B\u00b1\u0001\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\'\u001a\u0004\u0018\u00010\u0013\u0012\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d\u0012\u0008\u0008\u0002\u0010 \u001a\u00020\u001f\u0012\u0008\u0008\u0002\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008%\u0010(B)\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008%\u0010)B!\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008%\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008/\u00100J\r\u00102\u001a\u000201\u00a2\u0006\u0004\u00082\u00103J)\u00107\u001a\u00028\u0000\"\u0004\u0008\u0000\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00028\u000005H\u0002\u00a2\u0006\u0004\u00087\u00108R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u00109\u001a\u0004\u0008:\u0010;R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010<\u001a\u0004\u0008=\u0010>R\u001a\u0010\"\u001a\u00020!8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u0010?\u001a\u0004\u0008@\u0010AR\u001a\u0010$\u001a\u00020#8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010B\u001a\u0004\u0008C\u0010DR\u0018\u0010E\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0016\u0010G\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u0011\u0010L\u001a\u00020I8F\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010KR\u0011\u0010\u0008\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010NR\u001c\u0010S\u001a\n P*\u0004\u0018\u00010O0O8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010RR\u001c\u0010W\u001a\n P*\u0004\u0018\u00010T0T8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010VR\u001c\u0010\u0018\u001a\n P*\u0004\u0018\u00010X0X8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010ZR\u001c\u0010\u0010\u001a\n P*\u0004\u0018\u00010[0[8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]R\u001c\u0010\'\u001a\n P*\u0004\u0018\u00010^0^8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010`R\u001c\u0010\u0012\u001a\n P*\u0004\u0018\u00010a0a8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010cR\u001c\u0010\u0016\u001a\n P*\u0004\u0018\u00010d0d8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010fR\u001c\u0010\u001a\u001a\n P*\u0004\u0018\u00010g0g8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010iR\u001c\u0010m\u001a\n P*\u0004\u0018\u00010j0j8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010lR\u001c\u0010q\u001a\n P*\u0004\u0018\u00010n0n8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010p\u00a8\u0006u"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Ljava/lang/AutoCloseable;",
        "Lkotlin/AutoCloseable;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;",
        "externalAgeSignalsProvider",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "networkProvider",
        "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;",
        "metricsMode",
        "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;",
        "databaseMode",
        "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
        "mescalProvider",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
        "fairPlayDeviceIdentityProvider",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;",
        "clientFairPlayCoreProvider",
        "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;",
        "externalAppIntegrityProvider",
        "Lcom/apple/mediaservices/amskit/AccountProviderOverride;",
        "accountProvider",
        "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;",
        "anisetteProvider",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;",
        "anisetteV3Provider",
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;",
        "deviceInfo",
        "Lcom/apple/mediaservices/amskit/logging/Logger$Level;",
        "logLevel",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/AndroidOptions;",
        "androidOptions",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;)V",
        "fairPlayCoreProvider",
        "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;)V",
        "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V",
        "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V",
        "provider",
        "",
        "overrideExternalAgeSignalsProvider",
        "(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V",
        "close",
        "()V",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "getSessionOrThrow",
        "()Lcom/apple/mediaservices/amskit/bindings/Session;",
        "T",
        "Lkotlin/Function1;",
        "cb",
        "withShutdownCheck",
        "(Loi/l;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "getBundleInfo",
        "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;",
        "getDeviceInfo",
        "()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;",
        "LNj/G;",
        "getScope$AMSKit_fullRelease",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/AndroidOptions;",
        "getAndroidOptions$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/AndroidOptions;",
        "session",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "_externalAgeSignalsProvider",
        "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;",
        "Lcom/apple/mediaservices/amskit/BillingMode;",
        "getBillingMode",
        "()Lcom/apple/mediaservices/amskit/BillingMode;",
        "billingMode",
        "getExternalAgeSignalsProvider",
        "()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;",
        "kotlin.jvm.PlatformType",
        "getNativeMetricsProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;",
        "nativeMetricsProvider",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;",
        "getSamplingProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;",
        "samplingProvider",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;",
        "getAccountProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;",
        "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;",
        "getMescalProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;",
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;",
        "getFairPlayCoreProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;",
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;",
        "getFairPlayDeviceIdentityProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;",
        "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;",
        "getExternalAppIntegrityProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;",
        "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;",
        "getAnisetteProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;",
        "Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;",
        "getItfeProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;",
        "itfeProvider",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;",
        "getMetricsIdentifierProvider$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;",
        "metricsIdentifierProvider",
        "Companion",
        "MetricsMode",
        "DatabaseMode",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/AMSKit$Companion;

.field private static final TAG:Ljava/lang/String; = "AMSKit"

.field private static final libToLoad:[Ljava/lang/String;


# instance fields
.field private volatile _externalAgeSignalsProvider:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;

.field private final androidOptions:Lcom/apple/mediaservices/amskit/AndroidOptions;

.field private final bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

.field private final deviceInfo:Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

.field private final scope:LNj/G;

.field private session:Lcom/apple/mediaservices/amskit/bindings/Session;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSKit$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/AMSKit$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSKit;->Companion:Lcom/apple/mediaservices/amskit/AMSKit$Companion;

    .line 8
    .line 9
    const-string v0, "c++_shared"

    .line 10
    .line 11
    const-string v1, "AMSKit"

    .line 12
    .line 13
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSKit;->libToLoad:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V
    .locals 20

    const-string v0, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "externalAgeSignalsProvider"

    move-object/from16 v4, p3

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Disabled:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 97
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;->InMemory:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 98
    new-instance v0, Lcom/apple/mediaservices/amskit/AndroidOptions;

    sget-object v1, Lcom/apple/mediaservices/amskit/BillingMode;->None:Lcom/apple/mediaservices/amskit/BillingMode;

    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/AndroidOptions;-><init>(Lcom/apple/mediaservices/amskit/BillingMode;)V

    const/16 v18, 0x7fc8

    const/16 v19, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v1, p0

    move-object/from16 v17, v0

    .line 99
    invoke-direct/range {v1 .. v19}, Lcom/apple/mediaservices/amskit/AMSKit;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;)V
    .locals 32

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v12, p14

    move-object/from16 v13, p15

    move-object/from16 v14, p16

    move-object/from16 v15, p17

    const-string v11, "context"

    invoke-static {v1, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "bundleInfo"

    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "externalAgeSignalsProvider"

    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "networkProvider"

    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "metricsMode"

    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "databaseMode"

    move-object/from16 v10, p6

    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "deviceInfo"

    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "logLevel"

    invoke-static {v13, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "scope"

    invoke-static {v14, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "androidOptions"

    invoke-static {v15, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/AMSKit;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 3
    iput-object v12, v0, Lcom/apple/mediaservices/amskit/AMSKit;->deviceInfo:Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 4
    iput-object v14, v0, Lcom/apple/mediaservices/amskit/AMSKit;->scope:LNj/G;

    .line 5
    iput-object v15, v0, Lcom/apple/mediaservices/amskit/AMSKit;->androidOptions:Lcom/apple/mediaservices/amskit/AndroidOptions;

    .line 6
    iput-object v3, v0, Lcom/apple/mediaservices/amskit/AMSKit;->_externalAgeSignalsProvider:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;

    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSKit$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    aget v3, v3, v10

    const/4 v10, 0x1

    if-eq v3, v10, :cond_1

    const/4 v11, 0x2

    if-ne v3, v11, :cond_0

    .line 8
    const-string v3, "structured_data.db"

    invoke-virtual {v1, v3}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    move-result-object v3

    .line 9
    invoke-static {v3}, Lcom/apple/mediaservices/amskit/AMSKit;->_init_$lambda$1(Ljava/io/File;)Lkotlin/Unit;

    .line 10
    const-string v11, "data.db"

    invoke-virtual {v1, v11}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    move-result-object v1

    .line 11
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/AMSKit;->_init_$lambda$1(Ljava/io/File;)Lkotlin/Unit;

    .line 12
    new-instance v11, Lkotlin/Pair;

    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v11, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Lai/n;

    .line 14
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 15
    throw v0

    .line 16
    :cond_1
    new-instance v11, Lkotlin/Pair;

    const-string v1, ""

    invoke-direct {v11, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    :goto_0
    invoke-virtual {v11}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v27, v1

    check-cast v27, Ljava/lang/String;

    invoke-virtual {v11}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v28, v1

    check-cast v28, Ljava/lang/String;

    .line 18
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit;->Companion:Lcom/apple/mediaservices/amskit/AMSKit$Companion;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/AMSKit$Companion;->init()V

    .line 19
    sget-object v1, Lcom/apple/mediaservices/amskit/logging/Logger;->Companion:Lcom/apple/mediaservices/amskit/logging/Logger$Companion;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Companion;->get()Lcom/apple/mediaservices/amskit/logging/Logger;

    move-result-object v1

    invoke-virtual {v1, v13}, Lcom/apple/mediaservices/amskit/logging/Logger;->setLoggingLevel(Lcom/apple/mediaservices/amskit/logging/Logger$Level;)V

    .line 20
    new-instance v15, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;

    invoke-direct {v15}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;-><init>()V

    .line 21
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;

    invoke-direct {v1, v4, v14}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;-><init>(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;LNj/G;)V

    :try_start_0
    invoke-virtual {v15, v1}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->setHTTPProvider(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;)V

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_c

    .line 22
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    if-eqz v6, :cond_2

    .line 23
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;

    invoke-direct {v1, v14, v6}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)V

    .line 24
    :try_start_1
    invoke-virtual {v15, v1}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->setMescalProvider(Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v2, v0

    .line 26
    :try_start_2
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {v1, v2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    :goto_1
    if-eqz v8, :cond_3

    .line 27
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;

    invoke-direct {v1, v8}, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;-><init>(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)V

    .line 28
    :try_start_3
    invoke-virtual {v15, v1}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->setFairPlayCoreProvider(Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_2

    :catchall_2
    move-exception v0

    move-object v2, v0

    .line 30
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :catchall_3
    move-exception v0

    invoke-static {v1, v2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_3
    :goto_2
    if-eqz v7, :cond_4

    .line 31
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;

    invoke-direct {v1, v14, v7}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)V

    .line 32
    :try_start_5
    invoke-virtual {v15, v1}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->setFairPlayDeviceIdentityProvider(Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 33
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_3

    :catchall_4
    move-exception v0

    move-object v2, v0

    .line 34
    :try_start_6
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    :catchall_5
    move-exception v0

    invoke-static {v1, v2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_4
    :goto_3
    if-eqz v9, :cond_5

    .line 35
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;

    invoke-direct {v1, v14, v9}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)V

    .line 36
    :try_start_7
    invoke-virtual {v15, v1}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->setExternalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 37
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_4

    :catchall_6
    move-exception v0

    move-object v2, v0

    .line 38
    :try_start_8
    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    :catchall_7
    move-exception v0

    invoke-static {v1, v2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_5
    :goto_4
    if-eqz p11, :cond_6

    .line 39
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 40
    invoke-virtual/range {p11 .. p11}, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->getAccountProvider()Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    move-result-object v3

    .line 41
    invoke-virtual/range {p11 .. p11}, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->getAccountChangedSubject()Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    move-result-object v4

    .line 42
    invoke-direct {v1, v14, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V

    .line 43
    invoke-virtual {v15, v1}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->setAccountProvider(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;)V

    .line 44
    :cond_6
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getDeviceId()Ljava/lang/String;

    move-result-object v16

    .line 45
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getBuildVersion()Ljava/lang/String;

    move-result-object v17

    .line 46
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getHardwareType()Ljava/lang/String;

    move-result-object v18

    .line 47
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getPlatformName()Ljava/lang/String;

    move-result-object v19

    .line 48
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getMachineName()Ljava/lang/String;

    move-result-object v20

    .line 49
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getPlatformVersion()Ljava/lang/String;

    move-result-object v21

    .line 50
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getManufacturer()Ljava/lang/String;

    move-result-object v22

    .line 51
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getModel()Ljava/lang/String;

    move-result-object v23

    .line 52
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getStableIdentifier()Ljava/lang/String;

    move-result-object v24

    .line 53
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getApplicationId()Ljava/lang/String;

    move-result-object v25

    .line 54
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->make(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object v26

    .line 55
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Disabled:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    if-ne v5, v1, :cond_7

    :goto_5
    move/from16 v29, v10

    goto :goto_6

    :cond_7
    const/4 v10, 0x0

    goto :goto_5

    .line 56
    :goto_6
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getBuildType()Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;->getType()I

    move-result v1

    int-to-byte v1, v1

    .line 57
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->isDiagnosticsSubmissionAllowed()Z

    move-result v31

    move/from16 v30, v1

    .line 58
    invoke-virtual/range {v15 .. v31}, Lcom/apple/mediaservices/amskit/bindings/SessionBuilder;->make(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Ljava/lang/String;Ljava/lang/String;ZBZ)Lcom/apple/mediaservices/amskit/bindings/ExpectedSession;

    move-result-object v1

    .line 59
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object v1

    .line 60
    invoke-interface {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Session;

    move-object/from16 v10, p12

    .line 61
    instance-of v2, v10, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;

    if-eqz v2, :cond_8

    .line 62
    new-instance v2, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;

    move-object v3, v10

    check-cast v3, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;

    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;->getAnisetteProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;

    move-result-object v3

    invoke-direct {v2, v3, v14}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;-><init>(Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;LNj/G;)V

    .line 63
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Session;->setAnisetteProvider(Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;)V

    goto :goto_7

    .line 64
    :cond_8
    instance-of v2, v10, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;

    if-eqz v2, :cond_9

    .line 65
    new-instance v2, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;

    move-object v3, v10

    check-cast v3, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;

    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$BuiltInAnisetteProvider;->getNativeAnisette$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;-><init>(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V

    .line 66
    :try_start_9
    new-instance v3, Lcom/apple/mediaservices/amskit/bindings/BuiltInAnisetteProvider;

    invoke-direct {v3, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/BuiltInAnisetteProvider;-><init>(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;)V

    invoke-virtual {v1, v3}, Lcom/apple/mediaservices/amskit/bindings/Session;->setAnisetteProvider(Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 67
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_7

    :catchall_8
    move-exception v0

    move-object v1, v0

    .line 68
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    :catchall_9
    move-exception v0

    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_9
    if-nez v10, :cond_b

    :goto_7
    if-eqz p13, :cond_a

    .line 69
    new-instance v2, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;

    move-object/from16 v11, p13

    invoke-direct {v2, v11}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;-><init>(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V

    .line 70
    :try_start_b
    invoke-static {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->makeAnisetteV3Provider(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    .line 71
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_8

    :catchall_a
    move-exception v0

    move-object v1, v0

    .line 72
    :try_start_c
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_b

    :catchall_b
    move-exception v0

    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    .line 73
    :cond_a
    :goto_8
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/AMSKit;->session:Lcom/apple/mediaservices/amskit/bindings/Session;

    return-void

    .line 74
    :cond_b
    new-instance v0, Lai/n;

    .line 75
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 76
    throw v0

    :catchall_c
    move-exception v0

    move-object v2, v0

    .line 77
    :try_start_d
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    :catchall_d
    move-exception v0

    invoke-static {v1, v2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;ILkotlin/jvm/internal/g;)V
    .locals 19

    move/from16 v0, p18

    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_0

    .line 78
    sget-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Info:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    move-object/from16 v16, v0

    :goto_0
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    goto :goto_1

    :cond_0
    move-object/from16 v16, p15

    goto :goto_0

    .line 79
    :goto_1
    invoke-direct/range {v1 .. v18}, Lcom/apple/mediaservices/amskit/AMSKit;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;)V
    .locals 19

    const-string v0, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "externalAgeSignalsProvider"

    move-object/from16 v4, p3

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkProvider"

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metricsMode"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "databaseMode"

    move-object/from16 v7, p6

    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceInfo"

    move-object/from16 v15, p14

    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logLevel"

    move-object/from16 v1, p15

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "androidOptions"

    move-object/from16 v8, p16

    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    invoke-static {}, LGj/p;->c()LNj/L0;

    move-result-object v0

    sget-object v9, LNj/Y;->a:LXj/c;

    .line 88
    sget-object v9, LXj/b;->b:LXj/b;

    .line 89
    invoke-static {v0, v9}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    move-result-object v0

    .line 90
    new-instance v9, LNj/F;

    const-string v10, "AMSKit"

    invoke-direct {v9, v10}, LNj/F;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v9}, Lei/e;->plus(Lei/e;)Lei/e;

    move-result-object v0

    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object v17

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v16, v1

    move-object/from16 v18, v8

    move-object/from16 v1, p0

    move-object/from16 v8, p7

    .line 91
    invoke-direct/range {v1 .. v18}, Lcom/apple/mediaservices/amskit/AMSKit;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;ILkotlin/jvm/internal/g;)V
    .locals 27

    move/from16 v0, p17

    and-int/lit8 v1, v0, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 80
    new-instance v1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;

    const/4 v3, 0x2

    move-object/from16 v5, p1

    invoke-direct {v1, v5, v2, v3, v2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;-><init>(Landroid/content/Context;Ljk/y;ILkotlin/jvm/internal/g;)V

    goto :goto_0

    :cond_0
    move-object/from16 v5, p1

    move-object/from16 v1, p4

    :goto_0
    and-int/lit8 v3, v0, 0x10

    if-eqz v3, :cond_1

    .line 81
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Disabled:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p5

    :goto_1
    and-int/lit8 v4, v0, 0x20

    if-eqz v4, :cond_2

    .line 82
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;->InMemory:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    move-object/from16 v20, v4

    goto :goto_2

    :cond_2
    move-object/from16 v20, p6

    :goto_2
    and-int/lit8 v4, v0, 0x40

    if-eqz v4, :cond_3

    move-object/from16 v21, v2

    goto :goto_3

    :cond_3
    move-object/from16 v21, p7

    :goto_3
    and-int/lit16 v4, v0, 0x80

    if-eqz v4, :cond_4

    move-object/from16 v22, v2

    goto :goto_4

    :cond_4
    move-object/from16 v22, p8

    :goto_4
    and-int/lit16 v4, v0, 0x100

    if-eqz v4, :cond_5

    move-object/from16 v23, v2

    goto :goto_5

    :cond_5
    move-object/from16 v23, p9

    :goto_5
    and-int/lit16 v4, v0, 0x200

    if-eqz v4, :cond_6

    move-object/from16 v24, v2

    goto :goto_6

    :cond_6
    move-object/from16 v24, p10

    :goto_6
    and-int/lit16 v4, v0, 0x400

    if-eqz v4, :cond_7

    move-object/from16 v25, v2

    goto :goto_7

    :cond_7
    move-object/from16 v25, p11

    :goto_7
    and-int/lit16 v4, v0, 0x800

    if-eqz v4, :cond_8

    move-object/from16 v26, v2

    goto :goto_8

    :cond_8
    move-object/from16 v26, p12

    :goto_8
    and-int/lit16 v4, v0, 0x1000

    if-eqz v4, :cond_9

    goto :goto_9

    :cond_9
    move-object/from16 v2, p13

    :goto_9
    and-int/lit16 v4, v0, 0x2000

    if-eqz v4, :cond_a

    .line 83
    new-instance v4, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    const/16 v18, 0x1ffe

    const/16 v19, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v4 .. v19}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;ILkotlin/jvm/internal/g;)V

    move-object/from16 v18, v4

    goto :goto_a

    :cond_a
    move-object/from16 v18, p14

    :goto_a
    and-int/lit16 v4, v0, 0x4000

    if-eqz v4, :cond_b

    .line 84
    sget-object v4, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Info:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    move-object/from16 v19, v4

    goto :goto_b

    :cond_b
    move-object/from16 v19, p15

    :goto_b
    const v4, 0x8000

    and-int/2addr v0, v4

    if-eqz v0, :cond_c

    .line 85
    sget-object v0, Lcom/apple/mediaservices/amskit/AndroidOptions;->Companion:Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;->getDefault$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AndroidOptions;

    move-result-object v0

    move-object/from16 v10, v20

    move-object/from16 v20, v0

    :goto_c
    move-object/from16 v4, p0

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    move-object v8, v1

    move-object/from16 v17, v2

    move-object v9, v3

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    move-object/from16 v13, v23

    move-object/from16 v14, v24

    move-object/from16 v15, v25

    move-object/from16 v16, v26

    goto :goto_d

    :cond_c
    move-object/from16 v10, v20

    move-object/from16 v20, p16

    goto :goto_c

    .line 86
    :goto_d
    invoke-direct/range {v4 .. v20}, Lcom/apple/mediaservices/amskit/AMSKit;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V
    .locals 20

    const-string v0, "context"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkProvider"

    move-object/from16 v5, p2

    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    move-object/from16 v3, p3

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "externalAgeSignalsProvider"

    move-object/from16 v4, p4

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Disabled:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 93
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;->InMemory:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 94
    new-instance v0, Lcom/apple/mediaservices/amskit/AndroidOptions;

    sget-object v1, Lcom/apple/mediaservices/amskit/BillingMode;->None:Lcom/apple/mediaservices/amskit/BillingMode;

    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/AndroidOptions;-><init>(Lcom/apple/mediaservices/amskit/BillingMode;)V

    const/16 v18, 0x7fc0

    const/16 v19, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v1, p0

    move-object/from16 v17, v0

    .line 95
    invoke-direct/range {v1 .. v19}, Lcom/apple/mediaservices/amskit/AMSKit;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method private static final _get_accountProvider_$lambda$13(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getAccountProvider()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_anisetteProvider_$lambda$18(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getAnisetteProvider()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_externalAppIntegrityProvider_$lambda$17(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getExternalAppIntegrityProvider()Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_fairPlayCoreProvider_$lambda$15(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getFairPlayCoreProvider()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_fairPlayDeviceIdentityProvider_$lambda$16(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getFairPlayDeviceIdentityProvider()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_itfeProvider_$lambda$19(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getITFEProvider()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_mescalProvider_$lambda$14(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getMescalProvider()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_metricsIdentifierProvider_$lambda$20(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getMetricsIdentifierProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_nativeMetricsProvider_$lambda$11(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _get_samplingProvider_$lambda$12(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Session;->getMetricsSamplingProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _init_$lambda$1(Ljava/io/File;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "file"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/io/File;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_fairPlayCoreProvider_$lambda$15(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getLibToLoad$cp()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSKit;->libToLoad:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_accountProvider_$lambda$13(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/Session;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow$lambda$10(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getSessionOrThrow$lambda$10(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/Session;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_externalAppIntegrityProvider_$lambda$17(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_nativeMetricsProvider_$lambda$11(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_anisetteProvider_$lambda$18(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_samplingProvider_$lambda$12(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_metricsIdentifierProvider_$lambda$20(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_itfeProvider_$lambda$19(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_fairPlayDeviceIdentityProvider_$lambda$16(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->_get_mescalProvider_$lambda$14(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final declared-synchronized withShutdownCheck(Loi/l;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Session;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->session:Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-object p1

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    move-object p1, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_1
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->Cancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 16
    .line 17
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 18
    .line 19
    const-string v2, "attempted to use session after shutdown"

    .line 20
    .line 21
    const-string v3, ""

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw p1
.end method


# virtual methods
.method public declared-synchronized close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->scope:LNj/G;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->session:Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Session;->_close()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/AMSKit;->session:Lcom/apple/mediaservices/amskit/bindings/Session;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

.method public final getAccountProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
    .locals 2

    .line 1
    new-instance v0, LQ9/k;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LQ9/k;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getAndroidOptions$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AndroidOptions;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->androidOptions:Lcom/apple/mediaservices/amskit/AndroidOptions;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAnisetteProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
    .locals 2

    .line 1
    new-instance v0, LS/k;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LS/k;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getBillingMode()Lcom/apple/mediaservices/amskit/BillingMode;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->androidOptions:Lcom/apple/mediaservices/amskit/AndroidOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AndroidOptions;->getBillingMode()Lcom/apple/mediaservices/amskit/BillingMode;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDeviceInfo()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->deviceInfo:Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExternalAgeSignalsProvider()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->_externalAgeSignalsProvider:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExternalAppIntegrityProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/N0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getFairPlayCoreProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;
    .locals 2

    .line 1
    new-instance v0, LSa/z;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LSa/z;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getFairPlayDeviceIdentityProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .locals 2

    .line 1
    new-instance v0, LPb/c;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, LPb/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getItfeProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;
    .locals 2

    .line 1
    new-instance v0, LBc/b;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LBc/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getMescalProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
    .locals 2

    .line 1
    new-instance v0, LBc/d;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LBc/d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getMetricsIdentifierProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;
    .locals 2

    .line 1
    new-instance v0, Lb0/x1;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lb0/x1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getNativeMetricsProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;
    .locals 2

    .line 1
    new-instance v0, LSa/y;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LSa/y;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getSamplingProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;
    .locals 2

    .line 1
    new-instance v0, LBc/c;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LBc/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getScope$AMSKit_fullRelease()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSKit;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amskit/AMSException;
        }
    .end annotation

    .line 1
    new-instance v0, LO/u;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LO/u;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AMSKit;->withShutdownCheck(Loi/l;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 12
    .line 13
    return-object p0
.end method

.method public final overrideExternalAgeSignalsProvider(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V
    .locals 1
    .annotation build Lcom/apple/mediaservices/amskit/ageassurance/TestingOnlyAgeSignalsApi;
    .end annotation

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/AMSKit;->_externalAgeSignalsProvider:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;

    .line 7
    .line 8
    return-void
.end method
