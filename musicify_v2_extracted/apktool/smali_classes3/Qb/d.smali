.class public final LQb/d;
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
        "LQb/g;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.subscription.SubscriptionCoordinator$initiateSubscriptionPurchase$2"
    f = "SubscriptionCoordinator.kt"
    l = {
        0xde,
        0x108
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQb/a;

.field public b:I

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQb/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQb/d;->c:Ljava/lang/String;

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
    new-instance p1, LQb/d;

    .line 2
    .line 3
    iget-object p0, p0, LQb/d;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LQb/d;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LQb/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQb/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQb/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LQb/d;->b:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    const/4 v5, 0x1

    .line 9
    const/4 v6, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LQb/d;->a:LQb/a;

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ltb/g; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lwb/t; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto/16 :goto_5

    .line 22
    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto/16 :goto_9

    .line 25
    .line 26
    :catch_0
    move-exception p0

    .line 27
    goto/16 :goto_8

    .line 28
    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ltb/g; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lwb/t; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sput-boolean v5, LQb/a;->c:Z

    .line 45
    .line 46
    sget-object p1, LQb/a;->a:LQb/a;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sput-wide v3, LQb/a;->g:J

    .line 52
    .line 53
    sput v6, LQb/a;->f:I

    .line 54
    .line 55
    :try_start_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, LQb/d;->c:Ljava/lang/String;

    .line 59
    .line 60
    iput v5, p0, LQb/d;->b:I

    .line 61
    .line 62
    invoke-static {p1}, LHb/v;->a(Ljava/lang/String;)[B

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1, p0}, LHb/v;->c([BLgi/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_3

    .line 71
    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;

    .line 75
    .line 76
    sget-object v1, LQb/a;->a:LQb/a;

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getStatus()Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getFailureType()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCancelPurchaseBatch()Ljava/lang/Boolean;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCustomerMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getErrorCode()Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getTriggerDownload()Ljava/lang/Boolean;

    .line 94
    .line 95
    .line 96
    sget-object v1, LQb/a;->a:LQb/a;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getFailureType()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    if-eqz v7, :cond_4

    .line 103
    .line 104
    invoke-static {v7}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    if-eqz v7, :cond_4

    .line 109
    .line 110
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 111
    .line 112
    .line 113
    move-result-wide v7

    .line 114
    goto :goto_1

    .line 115
    :cond_4
    move-wide v7, v3

    .line 116
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sput-wide v7, LQb/a;->g:J

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCustomerMessage()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCancelPurchaseBatch()Ljava/lang/Boolean;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 129
    .line 130
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-eqz v7, :cond_5

    .line 135
    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCustomerMessage()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    sget-object p0, LQb/g;->CANCELLED:LQb/g;
    :try_end_2
    .catch Ltb/g; {:try_start_2 .. :try_end_2} :catch_0
    .catch Lwb/t; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 140
    .line 141
    sput-boolean v6, LQb/a;->c:Z

    .line 142
    .line 143
    return-object p0

    .line 144
    :cond_5
    :try_start_3
    sget-wide v7, LQb/a;->g:J

    .line 145
    .line 146
    cmp-long v3, v7, v3

    .line 147
    .line 148
    if-eqz v3, :cond_6

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCustomerMessage()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    sget-object p0, LQb/g;->FAILED:LQb/g;
    :try_end_3
    .catch Ltb/g; {:try_start_3 .. :try_end_3} :catch_0
    .catch Lwb/t; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    .line 155
    sput-boolean v6, LQb/a;->c:Z

    .line 156
    .line 157
    return-object p0

    .line 158
    :cond_6
    :try_start_4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getStatus()Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    if-eqz v3, :cond_7

    .line 163
    .line 164
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-eqz v3, :cond_7

    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getCustomerMessage()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    sget-object p0, LQb/g;->FAILED:LQb/g;
    :try_end_4
    .catch Ltb/g; {:try_start_4 .. :try_end_4} :catch_0
    .catch Lwb/t; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 174
    .line 175
    sput-boolean v6, LQb/a;->c:Z

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_7
    :try_start_5
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/PurchaseStatus;->getMetrics()Ljava/util/Map;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    if-eqz p1, :cond_9

    .line 183
    .line 184
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-eqz v3, :cond_8

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_8
    new-instance v3, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;

    .line 192
    .line 193
    sget-object v4, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;->SUBSCRIPTION_PURCHASE:Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;

    .line 194
    .line 195
    invoke-direct {v3, v4, p1}, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;-><init>(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;Ljava/util/Map;)V

    .line 196
    .line 197
    .line 198
    invoke-static {v3}, Lcom/apple/android/music/metrics/b;->s(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;)V

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_9
    :goto_2
    new-instance p1, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;

    .line 203
    .line 204
    sget-object v3, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;->SUBSCRIPTION_PURCHASE:Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;

    .line 205
    .line 206
    invoke-direct {p1, v3, v6}, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;-><init>(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;I)V

    .line 207
    .line 208
    .line 209
    invoke-static {p1}, Lcom/apple/android/music/metrics/b;->s(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;)V

    .line 210
    .line 211
    .line 212
    :goto_3
    iput-object v1, p0, LQb/d;->a:LQb/a;

    .line 213
    .line 214
    iput v2, p0, LQb/d;->b:I

    .line 215
    .line 216
    invoke-static {v5, v5, p0}, LQb/a;->c(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    if-ne p1, v0, :cond_a

    .line 221
    .line 222
    :goto_4
    return-object v0

    .line 223
    :cond_a
    move-object p0, v1

    .line 224
    :goto_5
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 225
    .line 226
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    .line 228
    .line 229
    sput-object p1, LQb/a;->h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 230
    .line 231
    sget-object p0, LQb/a;->a:LQb/a;

    .line 232
    .line 233
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    sget-object p0, LQb/a;->h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 237
    .line 238
    if-eqz p0, :cond_b

    .line 239
    .line 240
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-eqz p0, :cond_b

    .line 245
    .line 246
    invoke-static {p0}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    goto :goto_6

    .line 251
    :cond_b
    const/4 p0, 0x0

    .line 252
    :goto_6
    sget-object p1, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 253
    .line 254
    if-ne p0, p1, :cond_c

    .line 255
    .line 256
    sget-object p0, LQb/g;->SUCCESS:LQb/g;

    .line 257
    .line 258
    goto :goto_7

    .line 259
    :cond_c
    sget-object p0, LQb/g;->FAILED:LQb/g;
    :try_end_5
    .catch Ltb/g; {:try_start_5 .. :try_end_5} :catch_0
    .catch Lwb/t; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 260
    .line 261
    :goto_7
    sput-boolean v6, LQb/a;->c:Z

    .line 262
    .line 263
    return-object p0

    .line 264
    :catch_1
    :try_start_6
    sget-object p0, LQb/a;->a:LQb/a;

    .line 265
    .line 266
    sget-object p0, LQb/g;->FAILED:LQb/g;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 267
    .line 268
    sput-boolean v6, LQb/a;->c:Z

    .line 269
    .line 270
    return-object p0

    .line 271
    :catch_2
    :try_start_7
    sget-object p0, LQb/a;->a:LQb/a;

    .line 272
    .line 273
    sget-object p0, LQb/g;->CANCELLED:LQb/g;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 274
    .line 275
    sput-boolean v6, LQb/a;->c:Z

    .line 276
    .line 277
    return-object p0

    .line 278
    :goto_8
    :try_start_8
    sget-object p1, LQb/a;->a:LQb/a;

    .line 279
    .line 280
    iget p1, p0, Ltb/g;->a:I

    .line 281
    .line 282
    new-instance v0, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;

    .line 283
    .line 284
    sget-object v1, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;->SUBSCRIPTION_PURCHASE:Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;

    .line 285
    .line 286
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;-><init>(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;I)V

    .line 287
    .line 288
    .line 289
    invoke-static {v0}, Lcom/apple/android/music/metrics/b;->s(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;)V

    .line 290
    .line 291
    .line 292
    sget-object p1, LQb/a;->a:LQb/a;

    .line 293
    .line 294
    iget p0, p0, Ltb/g;->a:I

    .line 295
    .line 296
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    sput p0, LQb/a;->f:I

    .line 300
    .line 301
    sget-object p0, LQb/g;->FAILED:LQb/g;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 302
    .line 303
    sput-boolean v6, LQb/a;->c:Z

    .line 304
    .line 305
    return-object p0

    .line 306
    :goto_9
    sput-boolean v6, LQb/a;->c:Z

    .line 307
    .line 308
    throw p0
.end method
