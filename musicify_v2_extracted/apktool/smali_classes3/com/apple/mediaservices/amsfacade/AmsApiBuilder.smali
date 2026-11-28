.class public final Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001f\u00a2\u0006\u0004\u0008 \u0010!J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010\'\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020&\u00a2\u0006\u0004\u0008\'\u0010(J\u0015\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)\u00a2\u0006\u0004\u0008+\u0010,J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020-\u00a2\u0006\u0004\u0008.\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u000200\u00a2\u0006\u0004\u00082\u00103J\u0017\u00105\u001a\u00020\u00002\u0008\u0010\u000b\u001a\u0004\u0018\u000104\u00a2\u0006\u0004\u00085\u00106J\u001b\u00109\u001a\u00020\u00002\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020807\u00a2\u0006\u0004\u00089\u0010:J\'\u0010>\u001a\u00020\u00002\u0018\u0010=\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020<07\u0012\u0004\u0012\u00020<0;\u00a2\u0006\u0004\u0008>\u0010?J\r\u0010A\u001a\u00020@\u00a2\u0006\u0004\u0008A\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010CR\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010DR\u0018\u0010\u000c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010ER\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010FR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010GR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010HR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010IR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010JR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010KR\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010LR\u0018\u0010\'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010MR\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010NR\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010OR\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u0010PR\u001e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010QR\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u0010RR(\u0010>\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020<07\u0012\u0004\u0012\u00020<0;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010S\u00a8\u0006T"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "info",
        "bundleInfo",
        "(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "provider",
        "networkProvider",
        "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
        "handler",
        "dialogHandler",
        "(Lcom/apple/mediaservices/amsfacade/DialogHandler;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;",
        "mode",
        "metricsMode",
        "(Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;",
        "databaseMode",
        "(Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
        "mescalProvider",
        "(Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
        "fairPlayDeviceIdentityProvider",
        "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;",
        "fairPlayCoreProvider",
        "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;",
        "option",
        "anisetteProvider",
        "(Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;",
        "nativeAnisetteProvider",
        "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/AccountProviderOverride;",
        "override",
        "accountProvider",
        "(Lcom/apple/mediaservices/amskit/AccountProviderOverride;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;",
        "deviceInfo",
        "(Lcom/apple/mediaservices/amskit/device/IDeviceInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amsfacade/ICloudConfig;",
        "config",
        "iCloudConfig",
        "(Lcom/apple/mediaservices/amsfacade/ICloudConfig;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;",
        "externalAppIntegrityProvider",
        "(Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lkotlin/Function0;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "environmentProvider",
        "(Loi/a;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lkotlin/Function1;",
        "",
        "wrapper",
        "pageViewWrapper",
        "(Loi/q;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;",
        "Lcom/apple/mediaservices/amsfacade/AmsApi;",
        "build",
        "()Lcom/apple/mediaservices/amsfacade/AmsApi;",
        "Landroid/content/Context;",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;",
        "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;",
        "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;",
        "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
        "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;",
        "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;",
        "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;",
        "Lcom/apple/mediaservices/amskit/AccountProviderOverride;",
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;",
        "Lcom/apple/mediaservices/amsfacade/ICloudConfig;",
        "Loi/a;",
        "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;",
        "Loi/q;",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8


# instance fields
.field private accountProvider:Lcom/apple/mediaservices/amskit/AccountProviderOverride;

.field private anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;

.field private bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

.field private final context:Landroid/content/Context;

.field private databaseMode:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

.field private deviceInfo:Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

.field private dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

.field private environmentProvider:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;"
        }
    .end annotation
.end field

.field private externalAppIntegrityProvider:Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

.field private fairPlayCoreProvider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;

.field private fairPlayDeviceIdentityProvider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

.field private iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

.field private mescalProvider:Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

.field private metricsMode:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

.field private nativeAnisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

.field private networkProvider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

.field private pageViewWrapper:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "-",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "getApplicationContext(...)"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->context:Landroid/content/Context;

    .line 19
    .line 20
    sget-object p1, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Async:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->metricsMode:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 23
    .line 24
    sget-object p1, Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;->FileSystem:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->databaseMode:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 27
    .line 28
    sget-object p1, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt;->INSTANCE:Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt;->getLambda-1$app_fuseRelease()Loi/q;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->pageViewWrapper:Loi/q;

    .line 35
    .line 36
    return-void
.end method

.method public static synthetic a()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->build$lambda$18()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final build$lambda$18()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final accountProvider(Lcom/apple/mediaservices/amskit/AccountProviderOverride;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "override"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->accountProvider:Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 7
    .line 8
    return-object p0
.end method

.method public final anisetteProvider(Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "option"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;

    .line 7
    .line 8
    return-object p0
.end method

.method public final build()Lcom/apple/mediaservices/amsfacade/AmsApi;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 4
    .line 5
    if-eqz v2, :cond_4

    .line 6
    .line 7
    iget-object v1, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    move-object v3, v1

    .line 12
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 13
    .line 14
    move-object v4, v3

    .line 15
    move-object v3, v2

    .line 16
    iget-object v2, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->context:Landroid/content/Context;

    .line 17
    .line 18
    move-object v5, v4

    .line 19
    sget-object v4, Lcom/apple/mediaservices/amskit/ageassurance/NoExternalAgeSignalsProvider;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/NoExternalAgeSignalsProvider;

    .line 20
    .line 21
    iget-object v6, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->networkProvider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

    .line 22
    .line 23
    if-nez v6, :cond_0

    .line 24
    .line 25
    new-instance v6, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;

    .line 26
    .line 27
    const/4 v7, 0x2

    .line 28
    const/4 v8, 0x0

    .line 29
    invoke-direct {v6, v2, v8, v7, v8}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;-><init>(Landroid/content/Context;Ljk/y;ILkotlin/jvm/internal/g;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v7, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->metricsMode:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 33
    .line 34
    move-object v8, v5

    .line 35
    move-object v5, v6

    .line 36
    move-object v6, v7

    .line 37
    iget-object v7, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->databaseMode:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 38
    .line 39
    move-object v9, v8

    .line 40
    iget-object v8, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->mescalProvider:Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

    .line 41
    .line 42
    move-object v10, v9

    .line 43
    iget-object v9, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->fairPlayDeviceIdentityProvider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

    .line 44
    .line 45
    move-object v11, v10

    .line 46
    iget-object v10, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->fairPlayCoreProvider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;

    .line 47
    .line 48
    move-object v12, v11

    .line 49
    iget-object v11, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->externalAppIntegrityProvider:Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

    .line 50
    .line 51
    move-object v13, v12

    .line 52
    iget-object v12, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->accountProvider:Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 53
    .line 54
    move-object v14, v13

    .line 55
    iget-object v13, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->anisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;

    .line 56
    .line 57
    move-object v15, v14

    .line 58
    iget-object v14, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->nativeAnisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 59
    .line 60
    move-object/from16 v16, v1

    .line 61
    .line 62
    iget-object v1, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->deviceInfo:Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 63
    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    new-instance v17, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 67
    .line 68
    iget-object v1, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->context:Landroid/content/Context;

    .line 69
    .line 70
    const/16 v31, 0x1ffe

    .line 71
    .line 72
    const/16 v32, 0x0

    .line 73
    .line 74
    const/16 v19, 0x0

    .line 75
    .line 76
    const/16 v20, 0x0

    .line 77
    .line 78
    const/16 v21, 0x0

    .line 79
    .line 80
    const/16 v22, 0x0

    .line 81
    .line 82
    const/16 v23, 0x0

    .line 83
    .line 84
    const/16 v24, 0x0

    .line 85
    .line 86
    const/16 v25, 0x0

    .line 87
    .line 88
    const/16 v26, 0x0

    .line 89
    .line 90
    const/16 v27, 0x0

    .line 91
    .line 92
    const/16 v28, 0x0

    .line 93
    .line 94
    const/16 v29, 0x0

    .line 95
    .line 96
    const/16 v30, 0x0

    .line 97
    .line 98
    move-object/from16 v18, v1

    .line 99
    .line 100
    invoke-direct/range {v17 .. v32}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 101
    .line 102
    .line 103
    move-object/from16 v1, v17

    .line 104
    .line 105
    :cond_1
    const v18, 0xc000

    .line 106
    .line 107
    .line 108
    const/16 v19, 0x0

    .line 109
    .line 110
    move-object/from16 v17, v15

    .line 111
    .line 112
    move-object v15, v1

    .line 113
    move-object/from16 v1, v16

    .line 114
    .line 115
    const/16 v16, 0x0

    .line 116
    .line 117
    move-object/from16 v20, v17

    .line 118
    .line 119
    const/16 v17, 0x0

    .line 120
    .line 121
    invoke-direct/range {v1 .. v19}, Lcom/apple/mediaservices/amskit/AMSKit;-><init>(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;ILkotlin/jvm/internal/g;)V

    .line 122
    .line 123
    .line 124
    new-instance v2, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 125
    .line 126
    iget-object v4, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

    .line 127
    .line 128
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->context:Landroid/content/Context;

    .line 129
    .line 130
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    const-string v6, "getPackageName(...)"

    .line 135
    .line 136
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v6, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->environmentProvider:Loi/a;

    .line 140
    .line 141
    if-nez v6, :cond_2

    .line 142
    .line 143
    new-instance v6, LL0/p;

    .line 144
    .line 145
    const/4 v7, 0x3

    .line 146
    invoke-direct {v6, v7}, LL0/p;-><init>(I)V

    .line 147
    .line 148
    .line 149
    :cond_2
    iget-object v7, v0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->pageViewWrapper:Loi/q;

    .line 150
    .line 151
    move-object v0, v2

    .line 152
    move-object v2, v3

    .line 153
    move-object/from16 v3, v20

    .line 154
    .line 155
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/AmsApiKt;->setAmsApiInstance(Lcom/apple/mediaservices/amsfacade/AmsApi;)V

    .line 159
    .line 160
    .line 161
    return-object v0

    .line 162
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 163
    .line 164
    const-string v1, "dialogHandler is required"

    .line 165
    .line 166
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v0

    .line 170
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 171
    .line 172
    const-string v1, "bundleInfo is required"

    .line 173
    .line 174
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v0
.end method

.method public final bundleInfo(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "info"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 7
    .line 8
    return-object p0
.end method

.method public final databaseMode(Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->databaseMode:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 7
    .line 8
    return-object p0
.end method

.method public final deviceInfo(Lcom/apple/mediaservices/amskit/device/IDeviceInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "info"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->deviceInfo:Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 7
    .line 8
    return-object p0
.end method

.method public final dialogHandler(Lcom/apple/mediaservices/amsfacade/DialogHandler;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "handler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 7
    .line 8
    return-object p0
.end method

.method public final environmentProvider(Loi/a;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;)",
            "Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;"
        }
    .end annotation

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->environmentProvider:Loi/a;

    .line 7
    .line 8
    return-object p0
.end method

.method public final externalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->externalAppIntegrityProvider:Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final fairPlayCoreProvider(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->fairPlayCoreProvider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;

    .line 7
    .line 8
    return-object p0
.end method

.method public final fairPlayDeviceIdentityProvider(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->fairPlayDeviceIdentityProvider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

    .line 7
    .line 8
    return-object p0
.end method

.method public final iCloudConfig(Lcom/apple/mediaservices/amsfacade/ICloudConfig;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

    .line 7
    .line 8
    return-object p0
.end method

.method public final mescalProvider(Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->mescalProvider:Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

    .line 7
    .line 8
    return-object p0
.end method

.method public final metricsMode(Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->metricsMode:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 7
    .line 8
    return-object p0
.end method

.method public final nativeAnisetteProvider(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->nativeAnisetteProvider:Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;

    .line 7
    .line 8
    return-object p0
.end method

.method public final networkProvider(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->networkProvider:Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

    .line 7
    .line 8
    return-object p0
.end method

.method public final pageViewWrapper(Loi/q;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/q<",
            "-",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;"
        }
    .end annotation

    .line 1
    const-string v0, "wrapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->pageViewWrapper:Loi/q;

    .line 7
    .line 8
    return-object p0
.end method
