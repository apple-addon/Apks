.class final Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask;->perform(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/mediaservices/amskit/bindings/Expected<",
        "Lkotlin/Unit;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2"
    f = "CheckAgeMismatchTask.kt"
    l = {
        0x29,
        0x48
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

.field final synthetic $activity:Landroid/app/Activity;

.field final synthetic $amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field final synthetic $bag:Lcom/apple/mediaservices/amskit/bag/BagService;

.field final synthetic $handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Landroid/app/Activity;",
            "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$activity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$bag:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$activity:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$bag:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$0:Ljava/lang/Object;

    .line 18
    .line 19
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
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$1:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Ljava/lang/AutoCloseable;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$0:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Ljava/lang/AutoCloseable;

    .line 22
    .line 23
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :catchall_0
    move-exception v0

    .line 29
    move-object p1, v0

    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, LNj/G;

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v1, p1

    .line 54
    check-cast v1, LNj/G;

    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getExternalAgeSignalsProvider()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$activity:Landroid/app/Activity;

    .line 63
    .line 64
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    iput v3, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->label:I

    .line 67
    .line 68
    invoke-interface {p1, v5, p0}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;->getAgeSignals(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 76
    .line 77
    instance-of v3, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 78
    .line 79
    if-eqz v3, :cond_8

    .line 80
    .line 81
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;

    .line 88
    .line 89
    instance-of v3, p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;

    .line 90
    .line 91
    if-eqz v3, :cond_5

    .line 92
    .line 93
    check-cast p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;->getSignals()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 100
    .line 101
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 102
    .line 103
    sget-object v6, LNj/Y;->a:LXj/c;

    .line 104
    .line 105
    sget-object v6, LXj/b;->b:LXj/b;

    .line 106
    .line 107
    invoke-interface {v1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-interface {v1, v6}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    new-instance v6, LNj/F;

    .line 116
    .line 117
    const-string v7, "CheckAgeMismatchTask"

    .line 118
    .line 119
    invoke-direct {v6, v7}, LNj/F;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    new-instance v7, LUj/d;

    .line 123
    .line 124
    invoke-interface {v1, v6}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-direct {v7, v1}, LUj/d;-><init>(Lei/e;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v3, v5, v7}, Lcom/apple/mediaservices/amskit/network/IHandlerAdaptorKt;->wrap(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 136
    .line 137
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 138
    .line 139
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->$bag:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 140
    .line 141
    :try_start_1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsNativeKt;->toNativeExternalSignals(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    .line 142
    .line 143
    .line 144
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 145
    :try_start_2
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    const-string v7, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"

    .line 154
    .line 155
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    check-cast v6, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 159
    .line 160
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-static {v3, v5, v6, v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->performCheckAgeMismatchTask(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$0:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->L$1:Ljava/lang/Object;

    .line 171
    .line 172
    iput v2, p0, Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask$perform$2;->label:I

    .line 173
    .line 174
    invoke-virtual {v3, v4, p0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 178
    if-ne p0, v0, :cond_4

    .line 179
    .line 180
    :goto_1
    return-object v0

    .line 181
    :cond_4
    move-object v8, p1

    .line 182
    move-object p1, p0

    .line 183
    move-object p0, v1

    .line 184
    move-object v1, v8

    .line 185
    :goto_2
    :try_start_3
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 186
    .line 187
    :try_start_4
    invoke-static {v1, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 188
    .line 189
    .line 190
    invoke-static {p0, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    return-object p1

    .line 194
    :catchall_1
    move-exception v0

    .line 195
    move-object p1, v0

    .line 196
    move-object v1, p0

    .line 197
    goto :goto_4

    .line 198
    :catchall_2
    move-exception v0

    .line 199
    move-object p0, v0

    .line 200
    move-object v8, p1

    .line 201
    move-object p1, p0

    .line 202
    move-object p0, v1

    .line 203
    move-object v1, v8

    .line 204
    :goto_3
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 205
    :catchall_3
    move-exception v0

    .line 206
    :try_start_6
    invoke-static {v1, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 207
    .line 208
    .line 209
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 210
    :catchall_4
    move-exception v0

    .line 211
    move-object p1, v0

    .line 212
    :goto_4
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 213
    :catchall_5
    move-exception v0

    .line 214
    move-object p0, v0

    .line 215
    invoke-static {v1, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    throw p0

    .line 219
    :cond_5
    sget-object p0, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;

    .line 220
    .line 221
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result p0

    .line 225
    if-nez p0, :cond_7

    .line 226
    .line 227
    sget-object p0, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;

    .line 228
    .line 229
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    if-nez p0, :cond_7

    .line 234
    .line 235
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;

    .line 236
    .line 237
    if-eqz p0, :cond_6

    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_6
    new-instance p0, Lai/n;

    .line 241
    .line 242
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_7
    :goto_5
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 247
    .line 248
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 249
    .line 250
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    return-object p0

    .line 255
    :cond_8
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 256
    .line 257
    if-eqz p0, :cond_9

    .line 258
    .line 259
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 260
    .line 261
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 266
    .line 267
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;->ExternalAgeSignalsProviderFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;

    .line 268
    .line 269
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 270
    .line 271
    const/4 v5, 0x0

    .line 272
    const-string v2, "Getting external age signals failed"

    .line 273
    .line 274
    const-string v3, ""

    .line 275
    .line 276
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    return-object p0

    .line 284
    :cond_9
    new-instance p0, Lai/n;

    .line 285
    .line 286
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 287
    .line 288
    .line 289
    throw p0
.end method
