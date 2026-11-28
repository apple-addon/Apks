.class public final Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u0000 !2\u00020\u0001:\u0001!BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u0012\u001e\u0010\u000e\u001a\u001a\u0008\u0001\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0004\u0008\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u001eR\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u001fR,\u0010\u000e\u001a\u001a\u0008\u0001\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;",
        "",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
        "accountManager",
        "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
        "dialogHandler",
        "Lkotlin/Function0;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "getIdmsEnvironment",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "getICloudBagUrl",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Lcom/apple/mediaservices/amsfacade/DialogHandler;Loi/a;Loi/l;)V",
        "",
        "isRetry",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "performICloudAuth",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handlePETTokenRetry",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "e",
        "isMissingPETToken",
        "(Lcom/apple/mediaservices/amskit/AMSException;)Z",
        "loginToICloud",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
        "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
        "Loi/a;",
        "Loi/l;",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$Companion;

.field private static final IDMS_MISSING_PET_TOKEN:I


# instance fields
.field private final accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

.field private final getICloudBagUrl:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final getIdmsEnvironment:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->Companion:Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->$stable:I

    .line 12
    .line 13
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$IdMSErrorCode;->missingPETToken:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$IdMSErrorCode;

    .line 14
    .line 15
    iget v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$IdMSErrorCode;->value:I

    .line 16
    .line 17
    sput v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->IDMS_MISSING_PET_TOKEN:I

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Lcom/apple/mediaservices/amsfacade/DialogHandler;Loi/a;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;",
            "Lcom/apple/mediaservices/amsfacade/DialogHandler;",
            "Loi/a<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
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
    const-string v0, "accountManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialogHandler"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "getIdmsEnvironment"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "getICloudBagUrl"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 32
    .line 33
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 34
    .line 35
    iput-object p4, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->getIdmsEnvironment:Loi/a;

    .line 36
    .line 37
    iput-object p5, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->getICloudBagUrl:Loi/l;

    .line 38
    .line 39
    return-void
.end method

.method public static final synthetic access$handlePETTokenRetry(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->handlePETTokenRetry(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$performICloudAuth(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->performICloudAuth(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final handlePETTokenRetry(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;-><init>(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-object p2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    return-object v4

    .line 66
    :cond_4
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 67
    .line 68
    sget-object p2, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->SilentPreferred:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 69
    .line 70
    iput-object p0, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    iput v5, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->label:I

    .line 73
    .line 74
    invoke-interface {p1, p2, v0}, Lcom/apple/mediaservices/amsfacade/DialogHandler;->presentAuthDialog(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_5

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_6

    .line 88
    .line 89
    return-object v4

    .line 90
    :cond_6
    iput-object v4, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    iput v3, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$handlePETTokenRetry$1;->label:I

    .line 93
    .line 94
    invoke-direct {p0, v5, v0}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->performICloudAuth(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    if-ne p0, v1, :cond_7

    .line 99
    .line 100
    :goto_2
    return-object v1

    .line 101
    :cond_7
    return-object p0
.end method

.method private final isMissingPETToken(Lcom/apple/mediaservices/amskit/AMSException;)Z
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinatorKt;->access$amsErrorsSequence(Ljava/lang/Throwable;)LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 20
    .line 21
    iget-wide v0, p1, Lcom/apple/mediaservices/amskit/AMSException;->errorCode:J

    .line 22
    .line 23
    long-to-int p1, v0

    .line 24
    sget v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->IDMS_MISSING_PET_TOKEN:I

    .line 25
    .line 26
    if-ne p1, v0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_1
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public static synthetic loginToICloud$default(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->loginToICloud(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final performICloudAuth(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;-><init>(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    packed-switch v0, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :pswitch_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_b

    .line 49
    .line 50
    :pswitch_1
    iget-boolean p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 51
    .line 52
    iget-object p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 55
    .line 56
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 57
    .line 58
    .line 59
    goto/16 :goto_8

    .line 60
    .line 61
    :catch_0
    move-exception v0

    .line 62
    move-object p2, v0

    .line 63
    goto/16 :goto_9

    .line 64
    .line 65
    :pswitch_2
    iget-boolean p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 66
    .line 67
    iget-object p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$2:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 70
    .line 71
    iget-object v0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$1:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Ljava/lang/String;

    .line 74
    .line 75
    iget-object v1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v1, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 78
    .line 79
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    move-object v3, p1

    .line 83
    move-object p1, v1

    .line 84
    :goto_2
    move-object v5, v0

    .line 85
    goto/16 :goto_7

    .line 86
    .line 87
    :pswitch_3
    iget-boolean p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 88
    .line 89
    iget-object p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p1, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 92
    .line 93
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto :goto_5

    .line 97
    :pswitch_4
    iget-boolean p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 98
    .line 99
    iget-object p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p1, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 102
    .line 103
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    goto :goto_4

    .line 107
    :pswitch_5
    iget-boolean p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 108
    .line 109
    iget-object p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 112
    .line 113
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :pswitch_6
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iget-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 121
    .line 122
    iput-object p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 123
    .line 124
    iput-boolean p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 125
    .line 126
    const/4 v0, 0x1

    .line 127
    iput v0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 128
    .line 129
    invoke-virtual {p2, v6}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    if-ne p2, v7, :cond_1

    .line 134
    .line 135
    goto/16 :goto_a

    .line 136
    .line 137
    :cond_1
    :goto_3
    check-cast p2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 138
    .line 139
    if-nez p2, :cond_6

    .line 140
    .line 141
    iget-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 142
    .line 143
    sget-object v0, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->Interactive:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 144
    .line 145
    iput-object p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 146
    .line 147
    iput-boolean p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 148
    .line 149
    const/4 v1, 0x2

    .line 150
    iput v1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 151
    .line 152
    invoke-interface {p2, v0, v6}, Lcom/apple/mediaservices/amsfacade/DialogHandler;->presentAuthDialog(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    if-ne p2, v7, :cond_2

    .line 157
    .line 158
    goto/16 :goto_a

    .line 159
    .line 160
    :cond_2
    move v9, p1

    .line 161
    move-object p1, p0

    .line 162
    move p0, v9

    .line 163
    :goto_4
    check-cast p2, Ljava/lang/Boolean;

    .line 164
    .line 165
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    if-eqz p2, :cond_5

    .line 170
    .line 171
    iget-object v0, p1, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->accountManager:Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 172
    .line 173
    iput-object p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 174
    .line 175
    iput-boolean p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 176
    .line 177
    iput-boolean p2, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$1:Z

    .line 178
    .line 179
    const/4 p2, 0x3

    .line 180
    iput p2, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 181
    .line 182
    invoke-virtual {v0, v6}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    if-ne p2, v7, :cond_3

    .line 187
    .line 188
    goto/16 :goto_a

    .line 189
    .line 190
    :cond_3
    :goto_5
    check-cast p2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 191
    .line 192
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    if-nez p2, :cond_4

    .line 196
    .line 197
    return-object v8

    .line 198
    :cond_4
    move-object v9, p1

    .line 199
    move p1, p0

    .line 200
    move-object p0, v9

    .line 201
    goto :goto_6

    .line 202
    :cond_5
    return-object v8

    .line 203
    :cond_6
    :goto_6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getUsername()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    iget-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->getIdmsEnvironment:Loi/a;

    .line 212
    .line 213
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    check-cast p2, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 218
    .line 219
    new-instance v1, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 220
    .line 221
    iget-object v2, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 222
    .line 223
    invoke-direct {v1, v2, p2}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;)V

    .line 224
    .line 225
    .line 226
    iget-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->getICloudBagUrl:Loi/l;

    .line 227
    .line 228
    iput-object p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 229
    .line 230
    iput-object v0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$1:Ljava/lang/Object;

    .line 231
    .line 232
    iput-object v1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$2:Ljava/lang/Object;

    .line 233
    .line 234
    iput-boolean p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 235
    .line 236
    const/4 v2, 0x4

    .line 237
    iput v2, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 238
    .line 239
    invoke-interface {p2, v6}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    if-ne p2, v7, :cond_7

    .line 244
    .line 245
    goto :goto_a

    .line 246
    :cond_7
    move v3, p1

    .line 247
    move-object p1, p0

    .line 248
    move p0, v3

    .line 249
    move-object v3, v1

    .line 250
    goto/16 :goto_2

    .line 251
    .line 252
    :goto_7
    check-cast p2, Ljava/lang/String;

    .line 253
    .line 254
    if-nez p2, :cond_8

    .line 255
    .line 256
    return-object v8

    .line 257
    :cond_8
    :try_start_1
    sget-object v1, Lcom/apple/mediaservices/amskit/icloud/ICloudAuthenticateTask;->INSTANCE:Lcom/apple/mediaservices/amskit/icloud/ICloudAuthenticateTask;

    .line 258
    .line 259
    iget-object v2, p1, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 260
    .line 261
    new-instance v4, Ljava/net/URL;

    .line 262
    .line 263
    invoke-direct {v4, p2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    iput-object p1, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 267
    .line 268
    iput-object v8, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$1:Ljava/lang/Object;

    .line 269
    .line 270
    iput-object v8, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$2:Ljava/lang/Object;

    .line 271
    .line 272
    iput-boolean p0, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->Z$0:Z

    .line 273
    .line 274
    const/4 p2, 0x5

    .line 275
    iput p2, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 276
    .line 277
    invoke-virtual/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/icloud/ICloudAuthenticateTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Ljava/net/URL;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    if-ne p2, v7, :cond_9

    .line 282
    .line 283
    goto :goto_a

    .line 284
    :cond_9
    :goto_8
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 285
    .line 286
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    check-cast p2, Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 291
    .line 292
    return-object p2

    .line 293
    :catch_1
    move-exception v0

    .line 294
    move-object p0, v0

    .line 295
    throw p0

    .line 296
    :goto_9
    invoke-direct {p1, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->isMissingPETToken(Lcom/apple/mediaservices/amskit/AMSException;)Z

    .line 297
    .line 298
    .line 299
    move-result p2

    .line 300
    if-eqz p2, :cond_b

    .line 301
    .line 302
    iput-object v8, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$0:Ljava/lang/Object;

    .line 303
    .line 304
    iput-object v8, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$1:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v8, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->L$2:Ljava/lang/Object;

    .line 307
    .line 308
    const/4 p2, 0x6

    .line 309
    iput p2, v6, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$performICloudAuth$1;->label:I

    .line 310
    .line 311
    invoke-direct {p1, p0, v6}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->handlePETTokenRetry(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    if-ne p2, v7, :cond_a

    .line 316
    .line 317
    :goto_a
    return-object v7

    .line 318
    :cond_a
    :goto_b
    move-object v8, p2

    .line 319
    check-cast v8, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 320
    .line 321
    :catch_2
    :cond_b
    return-object v8

    .line 322
    nop

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic performICloudAuth$default(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->performICloudAuth(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final loginToICloud(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;-><init>(Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v5, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p2

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 58
    .line 59
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    iget-boolean p1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->Z$0:Z

    .line 64
    .line 65
    iget-object p0, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 68
    .line 69
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object p0, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    iput-boolean p1, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->Z$0:Z

    .line 79
    .line 80
    iput v5, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->label:I

    .line 81
    .line 82
    invoke-direct {p0, p1, v0}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->performICloudAuth(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-ne p2, v1, :cond_5

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_5
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 90
    .line 91
    if-nez p2, :cond_6

    .line 92
    .line 93
    return-object v6

    .line 94
    :cond_6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful()Z

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_b

    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    const/16 v7, 0x191

    .line 111
    .line 112
    if-eq v2, v7, :cond_7

    .line 113
    .line 114
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    const/16 v2, 0x1a6

    .line 119
    .line 120
    if-ne p2, v2, :cond_a

    .line 121
    .line 122
    :cond_7
    if-nez p1, :cond_a

    .line 123
    .line 124
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->dialogHandler:Lcom/apple/mediaservices/amsfacade/DialogHandler;

    .line 125
    .line 126
    sget-object p2, Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;->SilentPreferred:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 127
    .line 128
    iput-object p0, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->L$0:Ljava/lang/Object;

    .line 129
    .line 130
    iput v4, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->label:I

    .line 131
    .line 132
    invoke-interface {p1, p2, v0}, Lcom/apple/mediaservices/amsfacade/DialogHandler;->presentAuthDialog(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    if-ne p2, v1, :cond_8

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_8
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_a

    .line 146
    .line 147
    iput-object v6, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->L$0:Ljava/lang/Object;

    .line 148
    .line 149
    iput v3, v0, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$loginToICloud$1;->label:I

    .line 150
    .line 151
    invoke-virtual {p0, v5, v0}, Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;->loginToICloud(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-ne p0, v1, :cond_9

    .line 156
    .line 157
    :goto_3
    return-object v1

    .line 158
    :cond_9
    return-object p0

    .line 159
    :cond_a
    return-object v6

    .line 160
    :cond_b
    :try_start_0
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    if-nez p0, :cond_c

    .line 165
    .line 166
    return-object v6

    .line 167
    :cond_c
    new-instance p1, Ljava/lang/String;

    .line 168
    .line 169
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 170
    .line 171
    invoke-direct {p1, p0, p2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 172
    .line 173
    .line 174
    new-instance p0, Lcom/google/gson/Gson;

    .line 175
    .line 176
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 177
    .line 178
    .line 179
    const-class p2, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse;

    .line 180
    .line 181
    invoke-virtual {p0, p1, p2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse;

    .line 186
    .line 187
    if-eqz p0, :cond_d

    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudLoginResponse;->getTokens()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    if-eqz p0, :cond_d

    .line 194
    .line 195
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudToken;->getFamilyAuthAndroidToken()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 199
    return-object p0

    .line 200
    :catch_0
    :cond_d
    return-object v6
.end method
