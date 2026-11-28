.class public final LQb/e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.subscription.SubscriptionCoordinator$refreshFairplaySubscriptionStatus$2"
    f = "SubscriptionCoordinator.kt"
    l = {
        0x236,
        0x23e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p0, LQb/e;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LQb/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQb/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQb/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LQb/e;->a:I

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    sget-object p1, LQb/a;->a:LQb/a;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lja/a1;->i()Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object v1, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 43
    .line 44
    if-ne p1, v1, :cond_6

    .line 45
    .line 46
    :try_start_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput v3, p0, LQb/e;->a:I

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v3, 0x3

    .line 54
    invoke-static {p1, v1, p0, v3}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-ne p1, v0, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 62
    .line 63
    const-string v1, "subscription-status-refresh-interval-in-seconds"

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    invoke-virtual {p1, v1, v3}, Lcom/apple/android/music/storeapi/model/Bag;->intFromKey(Ljava/lang/String;I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    int-to-long v3, p1

    .line 71
    const-wide/16 v5, 0x3e8

    .line 72
    .line 73
    mul-long/2addr v3, v5

    .line 74
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object p1, Lja/a1;->H:LQj/y0;

    .line 80
    .line 81
    invoke-virtual {p1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, LO2/e;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    sget-object v1, Lja/a1;->B:LO2/e$a;

    .line 90
    .line 91
    invoke-virtual {p1, v1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Ljava/lang/Long;

    .line 96
    .line 97
    if-eqz p1, :cond_4

    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 100
    .line 101
    .line 102
    move-result-wide v5

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    const-wide/16 v5, 0x0

    .line 105
    .line 106
    :goto_1
    sget-object p1, LQb/a;->a:LQb/a;

    .line 107
    .line 108
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 109
    .line 110
    .line 111
    move-result-wide v7

    .line 112
    sub-long/2addr v7, v5

    .line 113
    cmp-long p1, v7, v3

    .line 114
    .line 115
    if-ltz p1, :cond_6

    .line 116
    .line 117
    new-instance p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;

    .line 118
    .line 119
    invoke-direct {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;-><init>()V

    .line 120
    .line 121
    .line 122
    iput v2, p0, LQb/e;->a:I

    .line 123
    .line 124
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;->getSubscriptionStatus(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-ne p0, v0, :cond_5

    .line 129
    .line 130
    :goto_2
    return-object v0

    .line 131
    :cond_5
    :goto_3
    sget-object p0, Lja/a1;->a:Lja/a1;

    .line 132
    .line 133
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 134
    .line 135
    .line 136
    move-result-wide v0

    .line 137
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    sget-object v0, Lja/a1;->B:LO2/e$a;

    .line 149
    .line 150
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :catch_0
    move-exception p0

    .line 155
    sget-object p1, LQb/a;->b:Ljava/lang/String;

    .line 156
    .line 157
    const-string v0, "refreshSubscription failed"

    .line 158
    .line 159
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    invoke-static {p0}, LNj/K;->c(I)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :catch_1
    move-exception p0

    .line 168
    throw p0

    .line 169
    :cond_6
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    return-object p0
.end method
