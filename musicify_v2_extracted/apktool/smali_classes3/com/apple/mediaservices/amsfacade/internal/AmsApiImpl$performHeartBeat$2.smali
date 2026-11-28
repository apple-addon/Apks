.class final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->performHeartBeat(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2"
    f = "AmsApiImpl.kt"
    l = {
        0xd5,
        0xd8
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAccountManager(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput v3, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->label:I

    .line 39
    .line 40
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 48
    .line 49
    if-nez p1, :cond_4

    .line 50
    .line 51
    new-instance v3, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 52
    .line 53
    sget-object v4, Lcom/apple/mediaservices/amsfacade/Error;->AuthFailed:Lcom/apple/mediaservices/amsfacade/Error;

    .line 54
    .line 55
    const/4 v7, 0x4

    .line 56
    const/4 v8, 0x0

    .line 57
    const-string v5, "No active account"

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    invoke-direct/range {v3 .. v8}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 61
    .line 62
    .line 63
    return-object v3

    .line 64
    :cond_4
    sget-object v1, Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;->INSTANCE:Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;

    .line 65
    .line 66
    iget-object v3, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 67
    .line 68
    invoke-static {v3}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-object v4, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 73
    .line 74
    invoke-static {v4}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getIdMSBagService(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iput v2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performHeartBeat$2;->label:I

    .line 79
    .line 80
    invoke-virtual {v1, v3, v4, p1, p0}, Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v0, :cond_5

    .line 85
    .line 86
    :goto_1
    return-object v0

    .line 87
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 88
    .line 89
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 94
    .line 95
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    new-instance v0, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 99
    .line 100
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 101
    .line 102
    const/4 v4, 0x6

    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v2, 0x0

    .line 105
    const/4 v3, 0x0

    .line 106
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 107
    .line 108
    .line 109
    return-object v0
.end method
