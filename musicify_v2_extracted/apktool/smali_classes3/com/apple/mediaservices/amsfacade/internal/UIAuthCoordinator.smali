.class public final Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013JJ\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0086@\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010#R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010$R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*\u00a8\u0006,"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;",
        "",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
        "accountManager",
        "Lkotlin/Function0;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "getEnvironment",
        "",
        "appPackageName",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Loi/a;Ljava/lang/String;)V",
        "Landroid/os/Bundle;",
        "signInBundle",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "authContextFrom",
        "(Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "Landroid/content/Context;",
        "context",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
        "authType",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "",
        "onPageViewState",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        "performUIAuth",
        "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
        "Loi/a;",
        "Ljava/lang/String;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "idMSBagService$delegate",
        "Lai/k;",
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
.field private final accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final appPackageName:Ljava/lang/String;

.field private final bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

.field private final getEnvironment:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;"
        }
    .end annotation
.end field

.field private final idMSBagService$delegate:Lai/k;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Loi/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
            "Loi/a<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bundleInfo"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "accountManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "getEnvironment"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "appPackageName"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 32
    .line 33
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 34
    .line 35
    iput-object p4, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->getEnvironment:Loi/a;

    .line 36
    .line 37
    iput-object p5, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->appPackageName:Ljava/lang/String;

    .line 38
    .line 39
    new-instance p1, LSa/t;

    .line 40
    .line 41
    const/4 p2, 0x5

    .line 42
    invoke-direct {p1, p0, p2}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->idMSBagService$delegate:Lai/k;

    .line 50
    .line 51
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->idMSBagService_delegate$lambda$0(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$authContextFrom(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->authContextFrom(Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getAccountManager$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getGetEnvironment$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Loi/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->getEnvironment:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getIdMSBagService(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final authContextFrom(Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, p0

    .line 10
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const-string v0, "intent_key_auth_context"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move-object v0, p0

    .line 23
    :goto_1
    const-string v1, "cipCarrier"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    sget-object p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->organic()Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_2
    const-string v0, "url"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    const-string p0, "token"

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    :cond_3
    sget-object p1, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->cip(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method private final getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->idMSBagService$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final idMSBagService_delegate$lambda$0(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->getEnvironment:Loi/a;

    .line 6
    .line 7
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 12
    .line 13
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static synthetic performUIAuth$default(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    and-int/lit8 p7, p7, 0x8

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p6

    .line 13
    invoke-virtual/range {v0 .. v6}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->performUIAuth(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final performUIAuth(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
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
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;

    .line 2
    .line 3
    const/4 v7, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v5, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;Landroid/content/Context;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;LNj/G;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, p6}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->apiExceptionToErrorCode(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
