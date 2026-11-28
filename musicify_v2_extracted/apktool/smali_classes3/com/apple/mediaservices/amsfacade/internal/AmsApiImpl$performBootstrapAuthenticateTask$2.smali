.class final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->performBootstrapAuthenticateTask(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2"
    f = "AmsApiImpl.kt"
    l = {
        0xe0,
        0xe4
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
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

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
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->label:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    move-object v0, p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object v0, p1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAccountManager(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput v2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->label:I

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-ne v0, v6, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    move-object v4, v0

    .line 50
    check-cast v4, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 51
    .line 52
    if-nez v4, :cond_4

    .line 53
    .line 54
    new-instance v7, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 55
    .line 56
    sget-object v8, Lcom/apple/mediaservices/amsfacade/Error;->AuthFailed:Lcom/apple/mediaservices/amsfacade/Error;

    .line 57
    .line 58
    const/4 v11, 0x4

    .line 59
    const/4 v12, 0x0

    .line 60
    const-string v9, "No active account"

    .line 61
    .line 62
    const/4 v10, 0x0

    .line 63
    invoke-direct/range {v7 .. v12}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 64
    .line 65
    .line 66
    return-object v7

    .line 67
    :cond_4
    sget-object v8, Lcom/apple/mediaservices/amskit/bag/BagService;->Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    const/4 v12, 0x4

    .line 82
    const/4 v13, 0x0

    .line 83
    const/4 v11, 0x0

    .line 84
    invoke-static/range {v8 .. v13}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;->INSTANCE:Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;

    .line 89
    .line 90
    iget-object v3, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 91
    .line 92
    invoke-static {v3}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iget-object v7, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 97
    .line 98
    invoke-static {v7}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getIdMSBagService(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    iput v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$performBootstrapAuthenticateTask$2;->label:I

    .line 103
    .line 104
    move-object v5, p0

    .line 105
    move-object v1, v3

    .line 106
    move-object v3, v7

    .line 107
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    if-ne v0, v6, :cond_5

    .line 112
    .line 113
    :goto_1
    return-object v6

    .line 114
    :cond_5
    :goto_2
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 115
    .line 116
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 121
    .line 122
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    new-instance v1, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 126
    .line 127
    sget-object v2, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 128
    .line 129
    const/4 v5, 0x6

    .line 130
    const/4 v6, 0x0

    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x0

    .line 133
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 134
    .line 135
    .line 136
    return-object v1
.end method
