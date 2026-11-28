.class public final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;
.super Lcom/apple/mediaservices/amsfacade/AmsApi;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\u0008\u0002\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0012\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000c\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018JH\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00100\u000fH\u0090@\u00a2\u0006\u0004\u0008!\u0010\"J\u0010\u0010$\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0004\u0008$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0004\u0008&\u0010%J\u0010\u0010\'\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0004\u0008\'\u0010%J\u0010\u0010)\u001a\u00020(H\u0096@\u00a2\u0006\u0004\u0008)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0004\u0008*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0004\u0008+\u0010%J\u0010\u0010,\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0004\u0008,\u0010%J\u0010\u0010-\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0004\u0008-\u0010%J\u000f\u0010.\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00080\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00105R\u001a\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u00106R,\u0010\u0011\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\u000c\u0012\u0004\u0012\u00020\u00100\u000f8\u0010X\u0090\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u00107\u001a\u0004\u00088\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008F\u0010A\u001a\u0004\u0008G\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008K\u0010A\u001a\u0004\u0008L\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008P\u0010A\u001a\u0004\u0008Q\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008U\u0010A\u001a\u0004\u0008V\u0010WR\u0014\u0010[\u001a\u00020<8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010Z\u00a8\u0006\\"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;",
        "Lcom/apple/mediaservices/amsfacade/AmsApi;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
        "dialogHandler",
        "Lcom/apple/mediaservices/amsfacade/ICloudConfig;",
        "iCloudConfig",
        "",
        "appPackageName",
        "Lkotlin/Function0;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "getEnvironment",
        "Lkotlin/Function1;",
        "",
        "pageViewWrapper",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V",
        "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
        "authType",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        "signIn",
        "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "context",
        "LNj/G;",
        "scope",
        "Landroid/os/Bundle;",
        "signInBundle",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "onPageViewState",
        "performUISignIn$app_fuseRelease",
        "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "performUISignIn",
        "signOut",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loginToICloud",
        "acceptPrivacy",
        "",
        "needsPrivacyAcceptance",
        "getMetricsClientId",
        "getMediaToken",
        "performHeartBeat",
        "performBootstrapAuthenticateTask",
        "reset",
        "()V",
        "close",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
        "Lcom/apple/mediaservices/amsfacade/ICloudConfig;",
        "Ljava/lang/String;",
        "Loi/a;",
        "Loi/q;",
        "getPageViewWrapper$app_fuseRelease",
        "()Loi/q;",
        "cachedIDMSEnv",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "_idMSBagService",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
        "accountManager$delegate",
        "Lai/k;",
        "getAccountManager",
        "()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
        "accountManager",
        "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;",
        "uiAuthCoordinator$delegate",
        "getUiAuthCoordinator",
        "()Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;",
        "uiAuthCoordinator",
        "Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;",
        "iCloudCoordinator$delegate",
        "getICloudCoordinator",
        "()Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;",
        "iCloudCoordinator",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;",
        "mediaTokenProvider$delegate",
        "getMediaTokenProvider",
        "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;",
        "mediaTokenProvider",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;",
        "metricsIdentifierProvider$delegate",
        "getMetricsIdentifierProvider",
        "()Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;",
        "metricsIdentifierProvider",
        "getIdMSBagService",
        "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "idMSBagService",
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
.field private _idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

.field private final accountManager$delegate:Lai/k;

.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final appPackageName:Ljava/lang/String;

.field private final bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

.field private cachedIDMSEnv:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

.field private final dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

.field private final getEnvironment:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;"
        }
    .end annotation
.end field

.field private final iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

.field private final iCloudCoordinator$delegate:Lai/k;

.field private final mediaTokenProvider$delegate:Lai/k;

.field private final metricsIdentifierProvider$delegate:Lai/k;

.field private final pageViewWrapper:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final uiAuthCoordinator$delegate:Lai/k;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
            "Lcom/apple/mediaservices/amsfacade/ICloudConfig;",
            "Ljava/lang/String;",
            "Loi/a<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;",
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
            ">;)V"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dialogHandler"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appPackageName"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getEnvironment"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pageViewWrapper"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/AmsApi;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 7
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 8
    iput-object p4, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->appPackageName:Ljava/lang/String;

    .line 10
    iput-object p6, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getEnvironment:Loi/a;

    .line 11
    iput-object p7, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->pageViewWrapper:Loi/q;

    .line 12
    new-instance p1, LSa/p;

    const/4 p2, 0x7

    invoke-direct {p1, p0, p2}, LSa/p;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->accountManager$delegate:Lai/k;

    .line 13
    new-instance p1, LCk/V;

    const/4 p2, 0x5

    invoke-direct {p1, p0, p2}, LCk/V;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->uiAuthCoordinator$delegate:Lai/k;

    .line 14
    new-instance p1, LSa/r;

    invoke-direct {p1, p0, p2}, LSa/r;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudCoordinator$delegate:Lai/k;

    .line 15
    new-instance p1, LSa/s;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LSa/s;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->mediaTokenProvider$delegate:Lai/k;

    .line 16
    new-instance p1, LN5/B;

    const/16 p2, 0x8

    invoke-direct {p1, p0, p2}, LN5/B;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->metricsIdentifierProvider$delegate:Lai/k;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;ILkotlin/jvm/internal/g;)V
    .locals 8

    and-int/lit8 v0, p8, 0x10

    if-eqz v0, :cond_0

    .line 1
    const-string p5, ""

    :cond_0
    move-object v5, p5

    and-int/lit8 p5, p8, 0x20

    if-eqz p5, :cond_1

    .line 2
    new-instance p6, LV/b0;

    const/4 p5, 0x3

    invoke-direct {p6, p5}, LV/b0;-><init>(I)V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p6

    move-object v7, p7

    .line 3
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V

    return-void
.end method

.method private static final _init_$lambda$0()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudCoordinator_delegate$lambda$5(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getAccountManager(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getAccountManager()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getICloudConfig$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/ICloudConfig;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getIdMSBagService(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaTokenProvider(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getMediaTokenProvider()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMetricsIdentifierProvider(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getMetricsIdentifierProvider()Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final accountManager_delegate$lambda$2(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static synthetic b()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->_init_$lambda$0()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->mediaTokenProvider_delegate$lambda$6(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getAccountManager()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->accountManager$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getICloudCoordinator()Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudCoordinator$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getEnvironment:Loi/a;

    .line 3
    .line 4
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->_idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->cachedIDMSEnv:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 15
    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    new-instance v1, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 24
    .line 25
    invoke-direct {v1, v2, v0}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->_idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->cachedIDMSEnv:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->_idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-object v0

    .line 39
    :goto_1
    monitor-exit p0

    .line 40
    throw v0
.end method

.method private final getMediaTokenProvider()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->mediaTokenProvider$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMetricsIdentifierProvider()Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->metricsIdentifierProvider$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getUiAuthCoordinator()Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->uiAuthCoordinator$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->uiAuthCoordinator_delegate$lambda$3(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->metricsIdentifierProvider_delegate$lambda$7(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final iCloudCoordinator_delegate$lambda$5(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getAccountManager()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 10
    .line 11
    new-instance v4, LE5/a;

    .line 12
    .line 13
    const/4 v5, 0x7

    .line 14
    invoke-direct {v4, p0, v5}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    new-instance v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$iCloudCoordinator$2$2;

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    invoke-direct {v5, p0, v6}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$iCloudCoordinator$2$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Lcom/apple/mediaservices/amsfacade/DialogHandler;Loi/a;Loi/l;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method private static final iCloudCoordinator_delegate$lambda$5$lambda$4(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudConfig:Lcom/apple/mediaservices/amsfacade/ICloudConfig;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/mediaservices/amsfacade/ICloudConfig;->getIdmsEnvironment()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 14
    .line 15
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->iCloudCoordinator_delegate$lambda$5$lambda$4(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->accountManager_delegate$lambda$2(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final mediaTokenProvider_delegate$lambda$6(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method private static final metricsIdentifierProvider_delegate$lambda$7(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method private static final uiAuthCoordinator_delegate$lambda$3(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getAccountManager()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getEnvironment:Loi/a;

    .line 12
    .line 13
    iget-object v5, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->appPackageName:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Loi/a;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method


# virtual methods
.method public acceptPrivacy(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToErrorCode(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getMediaToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMediaToken$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToOptional(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getMetricsClientId(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToOptional(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getPageViewWrapper$app_fuseRelease()Loi/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/q<",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->pageViewWrapper:Loi/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public loginToICloud(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getICloudCoordinator()Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p0, v2, p1, v0, v1}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->loginToICloud$default(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public needsPrivacyAcceptance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getAccountManager()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iput v3, v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$needsPrivacyAcceptance$1;->label:I

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 65
    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_4
    sget-object p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;->INSTANCE:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;

    .line 72
    .line 73
    sget-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;->INSTANCE:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;

    .line 74
    .line 75
    new-instance v1, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;

    .line 76
    .line 77
    new-instance v2, Lai/z;

    .line 78
    .line 79
    const-wide/16 v3, 0x1

    .line 80
    .line 81
    invoke-direct {v2, v3, v4}, Lai/z;-><init>(J)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Lkotlin/Pair;

    .line 85
    .line 86
    invoke-direct {v3, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-direct {v1, v2}, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;-><init>(Ljava/util/Map;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v0, p1, v1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;->getNeedsAcceptance(Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
.end method

.method public performBootstrapAuthenticateTask(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToErrorCode(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public performHeartBeat(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToErrorCode(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public performUISignIn$app_fuseRelease(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LNj/G;",
            "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
            "Landroid/os/Bundle;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getUiAuthCoordinator()Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual/range {p0 .. p6}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->performUIAuth(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public reset()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->_idMSBagService:Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->cachedIDMSEnv:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 6
    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    monitor-exit p0

    .line 13
    throw v0
.end method

.method public signIn(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "Use AuthenticationDialogAms composable for UI-based auth"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public signOut(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToErrorCode(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
