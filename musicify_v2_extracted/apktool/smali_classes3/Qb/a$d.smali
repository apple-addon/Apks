.class public final LQb/a$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQb/a;->g(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOffers$2"
    f = "SubscriptionCoordinator.kt"
    l = {
        0x2b2,
        0x2bf,
        0x2c0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

.field public b:I

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQb/a$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LQb/a$d;->c:Z

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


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
    new-instance p1, LQb/a$d;

    .line 2
    .line 3
    iget-boolean p0, p0, LQb/a$d;->c:Z

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LQb/a$d;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
    invoke-virtual {p0, p1, p2}, LQb/a$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQb/a$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQb/a$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LQb/a$d;->b:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    if-eq v2, v5, :cond_2

    .line 13
    .line 14
    if-eq v2, v4, :cond_1

    .line 15
    .line 16
    if-ne v2, v3, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, LQb/a$d;->a:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 19
    .line 20
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_1
    iget-object v2, v0, LQb/a$d;->a:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 33
    .line 34
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    move-object/from16 v2, p1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object v2, LQb/a;->a:LQb/a;

    .line 48
    .line 49
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lja/a1;->g()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iget-boolean v6, v0, LQb/a$d;->c:Z

    .line 59
    .line 60
    if-nez v6, :cond_4

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-lez v6, :cond_4

    .line 67
    .line 68
    invoke-static {v2}, Lcom/apple/android/music/utils/N0;->a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :cond_4
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 74
    .line 75
    .line 76
    iput v5, v0, LQb/a$d;->b:I

    .line 77
    .line 78
    invoke-static {v0}, LNb/h;->a(Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-ne v2, v1, :cond_5

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    :goto_0
    check-cast v2, Lcom/apple/android/music/storeapi/modelprivate/Response;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 86
    .line 87
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->Companion:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;

    .line 88
    .line 89
    invoke-virtual {v5, v2}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;->toSubscriptionoffers(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    sget-object v6, Lja/a1;->a:Lja/a1;

    .line 98
    .line 99
    iput-object v5, v0, LQb/a$d;->a:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 100
    .line 101
    iput v4, v0, LQb/a$d;->b:I

    .line 102
    .line 103
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    sget-object v6, Lja/a1;->y:LO2/e$a;

    .line 111
    .line 112
    invoke-virtual {v4, v6, v2, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-ne v2, v1, :cond_6

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    :goto_1
    if-ne v2, v1, :cond_7

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_7
    move-object v2, v5

    .line 125
    :goto_2
    sget-object v4, Lja/a1;->a:Lja/a1;

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial()Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    iput-object v2, v0, LQb/a$d;->a:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 132
    .line 133
    iput v3, v0, LQb/a$d;->b:I

    .line 134
    .line 135
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    sget-object v5, Lja/a1;->u:LO2/e$a;

    .line 147
    .line 148
    invoke-virtual {v3, v5, v4, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-ne v0, v1, :cond_8

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    :goto_3
    if-ne v0, v1, :cond_9

    .line 158
    .line 159
    :goto_4
    return-object v1

    .line 160
    :cond_9
    return-object v2

    .line 161
    :catch_0
    sget-object v0, LQb/a;->a:LQb/a;

    .line 162
    .line 163
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 164
    .line 165
    const/4 v13, 0x0

    .line 166
    const/4 v14, 0x0

    .line 167
    const/4 v2, 0x0

    .line 168
    const/4 v3, 0x0

    .line 169
    const/4 v4, 0x0

    .line 170
    const/4 v5, 0x0

    .line 171
    const/4 v6, 0x0

    .line 172
    const/4 v7, 0x0

    .line 173
    const/4 v8, 0x0

    .line 174
    const/4 v9, 0x0

    .line 175
    const/4 v10, 0x0

    .line 176
    const/4 v11, 0x0

    .line 177
    const/4 v12, 0x0

    .line 178
    const/16 v15, 0x1fff

    .line 179
    .line 180
    const/16 v16, 0x0

    .line 181
    .line 182
    invoke-direct/range {v1 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/g;)V

    .line 183
    .line 184
    .line 185
    return-object v1

    .line 186
    :catch_1
    move-exception v0

    .line 187
    throw v0
.end method
