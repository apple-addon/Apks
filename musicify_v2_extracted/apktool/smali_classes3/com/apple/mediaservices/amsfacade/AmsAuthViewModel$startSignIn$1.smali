.class final Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->startSignIn(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1"
    f = "AmsAuthViewModel.kt"
    l = {
        0x23,
        0x2a,
        0x2f
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $signInBundle:Landroid/os/Bundle;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Landroid/content/Context;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;",
            "Landroid/content/Context;",
            "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
            "Landroid/os/Bundle;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$signInBundle:Landroid/os/Bundle;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->invokeSuspend$lambda$0(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$0(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->access$get_pageViewState$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$context:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$signInBundle:Landroid/os/Bundle;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;-><init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Landroid/content/Context;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    if-eq v0, v4, :cond_2

    .line 11
    .line 12
    if-eq v0, v3, :cond_1

    .line 13
    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :catch_0
    move-exception v0

    .line 35
    move-object p1, v0

    .line 36
    move-object v11, p0

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    move-object v11, p0

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v7, p1

    .line 49
    check-cast v7, LNj/G;

    .line 50
    .line 51
    :try_start_1
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->access$getAmsApi$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    iget-object v6, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$context:Landroid/content/Context;

    .line 58
    .line 59
    iget-object v8, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 60
    .line 61
    iget-object v9, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->$signInBundle:Landroid/os/Bundle;

    .line 62
    .line 63
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 64
    .line 65
    new-instance v10, Lcom/apple/mediaservices/amsfacade/a;

    .line 66
    .line 67
    invoke-direct {v10, p1}, Lcom/apple/mediaservices/amsfacade/a;-><init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)V

    .line 68
    .line 69
    .line 70
    iput v4, p0, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->label:I
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 71
    .line 72
    move-object v11, p0

    .line 73
    :try_start_2
    invoke-virtual/range {v5 .. v11}, Lcom/apple/mediaservices/amsfacade/AmsApi;->performUISignIn$app_fuseRelease(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v1, :cond_4

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 81
    .line 82
    iget-object p0, v11, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 83
    .line 84
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->access$get_authResult$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)LQj/i0;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    iput v3, v11, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->label:I

    .line 89
    .line 90
    invoke-interface {p0, p1, v11}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 94
    if-ne p0, v1, :cond_5

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :catch_1
    move-exception v0

    .line 98
    :goto_1
    move-object p1, v0

    .line 99
    goto :goto_2

    .line 100
    :catch_2
    move-exception v0

    .line 101
    move-object v11, p0

    .line 102
    goto :goto_1

    .line 103
    :goto_2
    iget-object p0, v11, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 104
    .line 105
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->access$getTAG$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    iget-object p0, v11, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->this$0:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 109
    .line 110
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->access$get_authResult$p(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;)LQj/i0;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    new-instance v3, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 115
    .line 116
    sget-object v4, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    const/4 v8, 0x0

    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v7, 0x4

    .line 125
    invoke-direct/range {v3 .. v8}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 126
    .line 127
    .line 128
    iput v2, v11, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel$startSignIn$1;->label:I

    .line 129
    .line 130
    invoke-interface {p0, v3, v11}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, v1, :cond_5

    .line 135
    .line 136
    :goto_3
    return-object v1

    .line 137
    :cond_5
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :catch_3
    move-exception v0

    .line 141
    move-object p0, v0

    .line 142
    throw p0
.end method
