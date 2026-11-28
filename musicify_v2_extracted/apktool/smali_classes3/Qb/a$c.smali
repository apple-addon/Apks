.class public final LQb/a$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQb/a;->c(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkSubscriptionStatus$2"
    f = "SubscriptionCoordinator.kt"
    l = {
        0x177,
        0x1a1,
        0x1ba,
        0x1ce,
        0x1d1,
        0x1d2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

.field public b:Lcom/apple/android/music/model/subscription/MusicStatus;

.field public c:Lcom/apple/android/music/model/subscription/MusicReason;

.field public d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Z

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(ZZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQb/a$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LQb/a$c;->g:Z

    .line 2
    .line 3
    iput-boolean p2, p0, LQb/a$c;->h:Z

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, LQb/a$c;

    .line 2
    .line 3
    iget-boolean v1, p0, LQb/a$c;->g:Z

    .line 4
    .line 5
    iget-boolean p0, p0, LQb/a$c;->h:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LQb/a$c;-><init>(ZZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LQb/a$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQb/a$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQb/a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    const/4 v6, 0x3

    .line 6
    const/4 v7, 0x2

    .line 7
    const/4 v8, 0x1

    .line 8
    sget-object v9, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 9
    .line 10
    iget v10, v0, LQb/a$c;->e:I

    .line 11
    .line 12
    const/4 v11, 0x0

    .line 13
    packed-switch v10, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0

    .line 24
    :pswitch_0
    iget-object v1, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 25
    .line 26
    iget-object v2, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, LNj/G;

    .line 29
    .line 30
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_1e

    .line 34
    .line 35
    :pswitch_1
    iget-object v1, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 36
    .line 37
    iget-object v0, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, LNj/G;

    .line 40
    .line 41
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_21

    .line 45
    .line 46
    :pswitch_2
    iget-object v1, v0, LQb/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 47
    .line 48
    iget-object v10, v0, LQb/a$c;->c:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 49
    .line 50
    iget-object v14, v0, LQb/a$c;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 51
    .line 52
    iget-object v15, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 53
    .line 54
    iget-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v5, LNj/G;

    .line 57
    .line 58
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move/from16 v19, v8

    .line 62
    .line 63
    const-wide/16 v17, 0x0

    .line 64
    .line 65
    goto/16 :goto_19

    .line 66
    .line 67
    :pswitch_3
    iget-object v5, v0, LQb/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 68
    .line 69
    iget-object v10, v0, LQb/a$c;->c:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 70
    .line 71
    iget-object v14, v0, LQb/a$c;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 72
    .line 73
    iget-object v15, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 74
    .line 75
    const-wide/16 v17, 0x0

    .line 76
    .line 77
    iget-object v12, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v12, LNj/G;

    .line 80
    .line 81
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object v2, v5

    .line 85
    move-object v5, v12

    .line 86
    goto/16 :goto_d

    .line 87
    .line 88
    :pswitch_4
    const-wide/16 v17, 0x0

    .line 89
    .line 90
    iget-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v5, LNj/G;

    .line 93
    .line 94
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object/from16 v10, p1

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :pswitch_5
    const-wide/16 v17, 0x0

    .line 101
    .line 102
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v5, LNj/G;

    .line 108
    .line 109
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    sget-object v12, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 114
    .line 115
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-static {v12}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    if-nez v10, :cond_0

    .line 127
    .line 128
    sget-object v0, LQb/a;->a:LQb/a;

    .line 129
    .line 130
    invoke-static {v0}, LQb/a;->a(LQb/a;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0

    .line 135
    :cond_0
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lcom/apple/android/music/utils/y$d;->c()Z

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    invoke-static {}, LA/b;->g()Z

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    if-nez v12, :cond_2

    .line 147
    .line 148
    if-eqz v10, :cond_1

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;

    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;->getDefaultDisabledSubscription()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    sget-object v1, LQb/a;->a:LQb/a;

    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    sput-object v0, LQb/a;->h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 163
    .line 164
    return-object v0

    .line 165
    :cond_2
    :goto_0
    iget-boolean v10, v0, LQb/a$c;->g:Z

    .line 166
    .line 167
    if-eqz v10, :cond_3

    .line 168
    .line 169
    sget-object v10, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;->SUBSCRIPTION_STATUS_FROM_SERVER:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_3
    sget-object v10, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;->SUBSCRIPTION_STATUS_FROM_CACHE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;

    .line 173
    .line 174
    :goto_1
    sget-object v12, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->INSTANCE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

    .line 175
    .line 176
    iget-boolean v13, v0, LQb/a$c;->h:Z

    .line 177
    .line 178
    iput-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 179
    .line 180
    iput v8, v0, LQb/a$c;->e:I

    .line 181
    .line 182
    invoke-virtual {v12, v10, v13, v0}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->getSubscriptionStatus(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    if-ne v10, v9, :cond_4

    .line 187
    .line 188
    goto/16 :goto_20

    .line 189
    .line 190
    :cond_4
    :goto_2
    check-cast v10, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 191
    .line 192
    if-nez v10, :cond_6

    .line 193
    .line 194
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    if-nez v12, :cond_6

    .line 199
    .line 200
    sget-object v12, LQb/a;->a:LQb/a;

    .line 201
    .line 202
    iget-boolean v13, v0, LQb/a$c;->h:Z

    .line 203
    .line 204
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    sget-object v12, LQb/a;->d:LNj/J0;

    .line 208
    .line 209
    if-eqz v12, :cond_5

    .line 210
    .line 211
    invoke-virtual {v12}, LNj/x0;->isActive()Z

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-ne v12, v8, :cond_5

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_5
    sget-object v12, LNj/Y;->a:LXj/c;

    .line 219
    .line 220
    sget-object v12, LXj/b;->b:LXj/b;

    .line 221
    .line 222
    invoke-static {v12}, LNj/H;->a(Lei/e;)LUj/d;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    new-instance v14, LQb/f;

    .line 227
    .line 228
    invoke-direct {v14, v13, v11}, LQb/f;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 229
    .line 230
    .line 231
    invoke-static {v12, v11, v11, v14, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 232
    .line 233
    .line 234
    move-result-object v12

    .line 235
    sput-object v12, LQb/a;->d:LNj/J0;

    .line 236
    .line 237
    :cond_6
    :goto_3
    if-eqz v10, :cond_2f

    .line 238
    .line 239
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 240
    .line 241
    .line 242
    move-result-object v12

    .line 243
    if-eqz v12, :cond_2e

    .line 244
    .line 245
    invoke-static {v12}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 246
    .line 247
    .line 248
    move-result-object v13

    .line 249
    invoke-static {v12}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicReason(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicReason;

    .line 250
    .line 251
    .line 252
    move-result-object v21

    .line 253
    invoke-static {v12}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicSource(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicSource;

    .line 254
    .line 255
    .line 256
    move-result-object v22

    .line 257
    sget-object v14, LQb/a;->a:LQb/a;

    .line 258
    .line 259
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    invoke-static/range {v21 .. v21}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    sget-object v14, LQb/a;->a:LQb/a;

    .line 266
    .line 267
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    invoke-static {}, Lja/a1;->i()Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 271
    .line 272
    .line 273
    move-result-object v14

    .line 274
    if-eq v14, v13, :cond_7

    .line 275
    .line 276
    move v14, v8

    .line 277
    goto :goto_4

    .line 278
    :cond_7
    const/4 v14, 0x0

    .line 279
    :goto_4
    new-instance v15, LP9/a;

    .line 280
    .line 281
    sget-object v4, Lcom/apple/android/music/viewmodel/e;->SUBSCRIPTION_STATUS_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 282
    .line 283
    new-instance v3, LP9/i;

    .line 284
    .line 285
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 286
    .line 287
    if-eq v13, v2, :cond_9

    .line 288
    .line 289
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 290
    .line 291
    if-ne v13, v2, :cond_8

    .line 292
    .line 293
    goto :goto_5

    .line 294
    :cond_8
    const/4 v2, 0x0

    .line 295
    goto :goto_6

    .line 296
    :cond_9
    :goto_5
    move v2, v8

    .line 297
    :goto_6
    invoke-direct {v3, v2, v14, v10}, LP9/i;-><init>(ZZLcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    .line 298
    .line 299
    .line 300
    invoke-direct {v15, v4, v3}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    invoke-static {v15}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 304
    .line 305
    .line 306
    if-eqz v14, :cond_f

    .line 307
    .line 308
    sget-object v2, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 309
    .line 310
    new-instance v2, LI7/b;

    .line 311
    .line 312
    invoke-static {}, Lja/a1;->i()Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 317
    .line 318
    .line 319
    iput-object v13, v2, LI7/b;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 320
    .line 321
    iput-object v3, v2, LI7/b;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 322
    .line 323
    sget-object v3, Lcom/apple/android/music/utils/StoreListener;->h:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 324
    .line 325
    if-eqz v3, :cond_a

    .line 326
    .line 327
    invoke-virtual {v3}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 328
    .line 329
    .line 330
    :cond_a
    if-eqz v3, :cond_b

    .line 331
    .line 332
    invoke-virtual {v3, v2}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_b
    sget-object v3, Lcom/apple/android/music/utils/StoreListener;->i:Landroidx/lifecycle/MutableLiveData;

    .line 336
    .line 337
    if-eqz v3, :cond_c

    .line 338
    .line 339
    goto :goto_7

    .line 340
    :cond_c
    move-object v3, v11

    .line 341
    :goto_7
    if-eqz v3, :cond_d

    .line 342
    .line 343
    invoke-virtual {v3, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    :cond_d
    sget-object v2, LI7/a;->c:LI7/a;

    .line 347
    .line 348
    if-nez v2, :cond_e

    .line 349
    .line 350
    new-instance v2, LI7/a;

    .line 351
    .line 352
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 353
    .line 354
    .line 355
    sput-object v2, LI7/a;->c:LI7/a;

    .line 356
    .line 357
    :cond_e
    sget-object v2, LI7/a;->c:LI7/a;

    .line 358
    .line 359
    iput-boolean v8, v2, LI7/a;->a:Z

    .line 360
    .line 361
    :cond_f
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getAccount()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    sget-object v3, Lja/a1;->a:Lja/a1;

    .line 366
    .line 367
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->isUnlinked()Ljava/lang/Boolean;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 372
    .line 373
    invoke-static {v4, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v23

    .line 377
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->getSubscriptionPartner()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v24

    .line 381
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->isFamilySubscription()Ljava/lang/Boolean;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-static {v4, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v25

    .line 389
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->isPurchaser()Ljava/lang/Boolean;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    invoke-static {v4, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v26

    .line 397
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->isInFreeTrial()Ljava/lang/Boolean;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    if-eqz v4, :cond_10

    .line 402
    .line 403
    move-object/from16 v27, v4

    .line 404
    .line 405
    goto :goto_8

    .line 406
    :cond_10
    move-object/from16 v27, v11

    .line 407
    .line 408
    :goto_8
    invoke-virtual {v12}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->isNotEligibleForFreeTrial()Ljava/lang/Boolean;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    if-eqz v4, :cond_12

    .line 413
    .line 414
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 415
    .line 416
    .line 417
    move-result v4

    .line 418
    if-eq v4, v8, :cond_11

    .line 419
    .line 420
    move v4, v8

    .line 421
    goto :goto_9

    .line 422
    :cond_11
    const/4 v4, 0x0

    .line 423
    :goto_9
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    move-object/from16 v28, v4

    .line 428
    .line 429
    goto :goto_a

    .line 430
    :cond_12
    move-object/from16 v28, v11

    .line 431
    .line 432
    :goto_a
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getFamily()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 433
    .line 434
    .line 435
    move-result-object v29

    .line 436
    if-eqz v2, :cond_13

    .line 437
    .line 438
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->isMinor()Ljava/lang/Boolean;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    move-object/from16 v30, v4

    .line 443
    .line 444
    goto :goto_b

    .line 445
    :cond_13
    move-object/from16 v30, v11

    .line 446
    .line 447
    :goto_b
    new-instance v19, Lja/a1$a;

    .line 448
    .line 449
    move-object/from16 v20, v13

    .line 450
    .line 451
    invoke-direct/range {v19 .. v30}, Lja/a1$a;-><init>(Lcom/apple/android/music/model/subscription/MusicStatus;Lcom/apple/android/music/model/subscription/MusicReason;Lcom/apple/android/music/model/subscription/MusicSource;ZLjava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/Boolean;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/lang/Boolean;)V

    .line 452
    .line 453
    .line 454
    move-object/from16 v13, v19

    .line 455
    .line 456
    move-object/from16 v4, v20

    .line 457
    .line 458
    move-object/from16 v12, v21

    .line 459
    .line 460
    iput-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 461
    .line 462
    iput-object v10, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 463
    .line 464
    iput-object v4, v0, LQb/a$c;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 465
    .line 466
    iput-object v12, v0, LQb/a$c;->c:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 467
    .line 468
    iput-object v2, v0, LQb/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 469
    .line 470
    iput v7, v0, LQb/a$c;->e:I

    .line 471
    .line 472
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    .line 474
    .line 475
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 476
    .line 477
    .line 478
    move-result-object v3

    .line 479
    iget-object v3, v3, Lja/E0;->a:LK2/i;

    .line 480
    .line 481
    new-instance v14, Lja/b1;

    .line 482
    .line 483
    invoke-direct {v14, v13, v11}, Lja/b1;-><init>(Lja/a1$a;Lkotlin/coroutines/Continuation;)V

    .line 484
    .line 485
    .line 486
    invoke-static {v3, v14, v0}, LO2/j;->f(LK2/i;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v3

    .line 490
    if-ne v3, v9, :cond_14

    .line 491
    .line 492
    goto :goto_c

    .line 493
    :cond_14
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 494
    .line 495
    :goto_c
    if-ne v3, v9, :cond_15

    .line 496
    .line 497
    goto/16 :goto_20

    .line 498
    .line 499
    :cond_15
    move-object v14, v4

    .line 500
    move-object v15, v10

    .line 501
    move-object v10, v12

    .line 502
    :goto_d
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    sget-object v4, LQb/a;->a:LQb/a;

    .line 507
    .line 508
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 509
    .line 510
    .line 511
    invoke-static {v14}, LQb/a;->e(Lcom/apple/android/music/model/subscription/MusicStatus;)I

    .line 512
    .line 513
    .line 514
    move-result v4

    .line 515
    invoke-virtual {v3, v4}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setSubscriptionStatus(I)V

    .line 516
    .line 517
    .line 518
    sget-object v3, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 519
    .line 520
    sget-object v3, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 521
    .line 522
    if-eq v14, v3, :cond_17

    .line 523
    .line 524
    sget-object v3, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 525
    .line 526
    if-ne v14, v3, :cond_16

    .line 527
    .line 528
    goto :goto_e

    .line 529
    :cond_16
    const/4 v3, 0x0

    .line 530
    goto :goto_f

    .line 531
    :cond_17
    :goto_e
    move v3, v8

    .line 532
    :goto_f
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    if-nez v10, :cond_18

    .line 537
    .line 538
    move-object v12, v11

    .line 539
    goto :goto_10

    .line 540
    :cond_18
    invoke-virtual {v10}, Lcom/apple/android/music/model/subscription/MusicReason;->getDisplayName()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v12

    .line 544
    :goto_10
    monitor-enter v4

    .line 545
    if-eqz v3, :cond_1a

    .line 546
    .line 547
    :try_start_0
    new-instance v3, LF/a;

    .line 548
    .line 549
    invoke-direct {v3, v7}, LF/b0;-><init>(I)V

    .line 550
    .line 551
    .line 552
    const-string v13, "name"

    .line 553
    .line 554
    move/from16 v19, v8

    .line 555
    .line 556
    const-string v8, "AppleMusic"

    .line 557
    .line 558
    invoke-virtual {v3, v13, v8}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    if-eqz v12, :cond_19

    .line 562
    .line 563
    const-string v8, "subscriptionType"

    .line 564
    .line 565
    invoke-virtual {v3, v8, v12}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    goto :goto_11

    .line 569
    :catchall_0
    move-exception v0

    .line 570
    goto/16 :goto_22

    .line 571
    .line 572
    :cond_19
    :goto_11
    sput-object v3, LN8/j;->p:LF/a;

    .line 573
    .line 574
    goto :goto_12

    .line 575
    :cond_1a
    move/from16 v19, v8

    .line 576
    .line 577
    sput-object v11, LN8/j;->p:LF/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 578
    .line 579
    :goto_12
    monitor-exit v4

    .line 580
    if-eqz v2, :cond_23

    .line 581
    .line 582
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->getStudentExpirationDate()Ljava/lang/Long;

    .line 583
    .line 584
    .line 585
    move-result-object v3

    .line 586
    if-eqz v3, :cond_23

    .line 587
    .line 588
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->getStudentExpirationDate()Ljava/lang/Long;

    .line 589
    .line 590
    .line 591
    move-result-object v3

    .line 592
    if-nez v3, :cond_1b

    .line 593
    .line 594
    goto :goto_13

    .line 595
    :cond_1b
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 596
    .line 597
    .line 598
    move-result-wide v3

    .line 599
    cmp-long v3, v3, v17

    .line 600
    .line 601
    if-eqz v3, :cond_23

    .line 602
    .line 603
    :goto_13
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->getStudentExpirationDate()Ljava/lang/Long;

    .line 604
    .line 605
    .line 606
    move-result-object v3

    .line 607
    if-eqz v3, :cond_1c

    .line 608
    .line 609
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 610
    .line 611
    .line 612
    move-result-wide v3

    .line 613
    goto :goto_14

    .line 614
    :cond_1c
    move-wide/from16 v3, v17

    .line 615
    .line 616
    :goto_14
    iput-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 617
    .line 618
    iput-object v15, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 619
    .line 620
    iput-object v14, v0, LQb/a$c;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 621
    .line 622
    iput-object v10, v0, LQb/a$c;->c:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 623
    .line 624
    iput-object v2, v0, LQb/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 625
    .line 626
    iput v6, v0, LQb/a$c;->e:I

    .line 627
    .line 628
    sget-object v8, Lja/a1;->a:Lja/a1;

    .line 629
    .line 630
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 631
    .line 632
    .line 633
    sget-object v8, Lja/a1;->H:LQj/y0;

    .line 634
    .line 635
    invoke-virtual {v8}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v8

    .line 639
    check-cast v8, LO2/e;

    .line 640
    .line 641
    if-eqz v8, :cond_1d

    .line 642
    .line 643
    sget-object v12, Lja/a1;->s:LO2/e$a;

    .line 644
    .line 645
    invoke-virtual {v8, v12}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v8

    .line 649
    check-cast v8, Ljava/lang/Long;

    .line 650
    .line 651
    if-eqz v8, :cond_1d

    .line 652
    .line 653
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 654
    .line 655
    .line 656
    move-result-wide v12

    .line 657
    goto :goto_15

    .line 658
    :cond_1d
    move-wide/from16 v12, v17

    .line 659
    .line 660
    :goto_15
    invoke-static {v3, v4}, Lcom/apple/android/music/utils/O0;->a(J)I

    .line 661
    .line 662
    .line 663
    move-result v3

    .line 664
    cmp-long v4, v12, v17

    .line 665
    .line 666
    if-eqz v4, :cond_1e

    .line 667
    .line 668
    invoke-static {v12, v13}, Lcom/apple/android/music/utils/O0;->a(J)I

    .line 669
    .line 670
    .line 671
    move-result v4

    .line 672
    goto :goto_16

    .line 673
    :cond_1e
    move/from16 v4, v19

    .line 674
    .line 675
    :goto_16
    if-lez v4, :cond_21

    .line 676
    .line 677
    const/16 v4, 0x1e

    .line 678
    .line 679
    if-ge v3, v4, :cond_21

    .line 680
    .line 681
    new-array v4, v1, [I

    .line 682
    .line 683
    fill-array-data v4, :array_0

    .line 684
    .line 685
    .line 686
    const/4 v8, 0x0

    .line 687
    :goto_17
    if-ge v8, v1, :cond_20

    .line 688
    .line 689
    aget v12, v4, v8

    .line 690
    .line 691
    if-ne v3, v12, :cond_1f

    .line 692
    .line 693
    move/from16 v1, v19

    .line 694
    .line 695
    goto :goto_18

    .line 696
    :cond_1f
    add-int/lit8 v8, v8, 0x1

    .line 697
    .line 698
    goto :goto_17

    .line 699
    :cond_20
    const/4 v1, 0x0

    .line 700
    :goto_18
    if-eqz v1, :cond_21

    .line 701
    .line 702
    sget-object v1, Lja/a1;->a:Lja/a1;

    .line 703
    .line 704
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 705
    .line 706
    .line 707
    move-result-wide v12

    .line 708
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 709
    .line 710
    .line 711
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 716
    .line 717
    .line 718
    move-result-object v4

    .line 719
    sget-object v8, Lja/a1;->s:LO2/e$a;

    .line 720
    .line 721
    invoke-virtual {v1, v8, v4}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 722
    .line 723
    .line 724
    new-instance v1, Ljava/util/HashMap;

    .line 725
    .line 726
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 727
    .line 728
    .line 729
    const-string v4, "days_pending_reverification"

    .line 730
    .line 731
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v3

    .line 735
    invoke-virtual {v1, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    new-instance v4, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;

    .line 743
    .line 744
    invoke-direct {v4, v1}, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;-><init>(Ljava/util/HashMap;)V

    .line 745
    .line 746
    .line 747
    invoke-virtual {v3, v4}, Llh/b;->f(Ljava/lang/Object;)V

    .line 748
    .line 749
    .line 750
    :cond_21
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 751
    .line 752
    if-ne v1, v9, :cond_22

    .line 753
    .line 754
    goto/16 :goto_20

    .line 755
    .line 756
    :cond_22
    move-object v1, v2

    .line 757
    :goto_19
    move-object v2, v1

    .line 758
    :cond_23
    move-object v1, v15

    .line 759
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    if-eqz v3, :cond_27

    .line 764
    .line 765
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired()Z

    .line 766
    .line 767
    .line 768
    move-result v3

    .line 769
    if-eqz v3, :cond_27

    .line 770
    .line 771
    if-eqz v2, :cond_25

    .line 772
    .line 773
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 774
    .line 775
    .line 776
    move-result-object v3

    .line 777
    invoke-virtual {v3}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getAgeVerificationExpirationDate()J

    .line 778
    .line 779
    .line 780
    move-result-wide v3

    .line 781
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->getVerifiedExpirationDate()Ljava/lang/Long;

    .line 782
    .line 783
    .line 784
    move-result-object v8

    .line 785
    if-nez v8, :cond_24

    .line 786
    .line 787
    goto :goto_1a

    .line 788
    :cond_24
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 789
    .line 790
    .line 791
    move-result-wide v12

    .line 792
    cmp-long v3, v3, v12

    .line 793
    .line 794
    if-nez v3, :cond_25

    .line 795
    .line 796
    move/from16 v16, v19

    .line 797
    .line 798
    goto :goto_1b

    .line 799
    :cond_25
    :goto_1a
    const/16 v16, 0x0

    .line 800
    .line 801
    :goto_1b
    if-nez v16, :cond_27

    .line 802
    .line 803
    new-instance v3, LP9/a;

    .line 804
    .line 805
    sget-object v4, Lcom/apple/android/music/viewmodel/e;->AGE_VERIFICATION_EXPIRATION_DATE:Lcom/apple/android/music/viewmodel/e;

    .line 806
    .line 807
    if-eqz v2, :cond_26

    .line 808
    .line 809
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->getVerifiedExpirationDate()Ljava/lang/Long;

    .line 810
    .line 811
    .line 812
    move-result-object v2

    .line 813
    if-eqz v2, :cond_26

    .line 814
    .line 815
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 816
    .line 817
    .line 818
    move-result-wide v12

    .line 819
    goto :goto_1c

    .line 820
    :cond_26
    move-wide/from16 v12, v17

    .line 821
    .line 822
    :goto_1c
    new-instance v2, Ljava/lang/Long;

    .line 823
    .line 824
    invoke-direct {v2, v12, v13}, Ljava/lang/Long;-><init>(J)V

    .line 825
    .line 826
    .line 827
    invoke-direct {v3, v4, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 828
    .line 829
    .line 830
    invoke-static {v3}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 831
    .line 832
    .line 833
    :cond_27
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicStatus;->DISABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 834
    .line 835
    if-ne v14, v2, :cond_28

    .line 836
    .line 837
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 838
    .line 839
    if-ne v10, v2, :cond_2c

    .line 840
    .line 841
    sget-boolean v2, LQb/a;->c:Z

    .line 842
    .line 843
    if-nez v2, :cond_2c

    .line 844
    .line 845
    sget-object v2, LX6/e;->a:LX6/e;

    .line 846
    .line 847
    iput-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 848
    .line 849
    iput-object v1, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 850
    .line 851
    iput-object v11, v0, LQb/a$c;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 852
    .line 853
    iput-object v11, v0, LQb/a$c;->c:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 854
    .line 855
    iput-object v11, v0, LQb/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 856
    .line 857
    const/4 v3, 0x4

    .line 858
    iput v3, v0, LQb/a$c;->e:I

    .line 859
    .line 860
    invoke-static {v2, v11, v0, v6}, LX6/e;->c(LX6/e;Lg7/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    if-ne v0, v9, :cond_2c

    .line 865
    .line 866
    goto :goto_20

    .line 867
    :cond_28
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 868
    .line 869
    if-ne v2, v14, :cond_2c

    .line 870
    .line 871
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 872
    .line 873
    iput-object v5, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 874
    .line 875
    iput-object v1, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 876
    .line 877
    iput-object v11, v0, LQb/a$c;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 878
    .line 879
    iput-object v11, v0, LQb/a$c;->c:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 880
    .line 881
    iput-object v11, v0, LQb/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 882
    .line 883
    const/4 v3, 0x5

    .line 884
    iput v3, v0, LQb/a$c;->e:I

    .line 885
    .line 886
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 887
    .line 888
    .line 889
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 890
    .line 891
    .line 892
    move-result-object v2

    .line 893
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 894
    .line 895
    sget-object v4, Lja/a1;->u:LO2/e$a;

    .line 896
    .line 897
    invoke-virtual {v2, v4, v3, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v2

    .line 901
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 902
    .line 903
    if-ne v2, v3, :cond_29

    .line 904
    .line 905
    goto :goto_1d

    .line 906
    :cond_29
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 907
    .line 908
    :goto_1d
    if-ne v2, v9, :cond_2a

    .line 909
    .line 910
    goto :goto_20

    .line 911
    :cond_2a
    move-object v2, v5

    .line 912
    :goto_1e
    sget-object v3, LQb/a;->a:LQb/a;

    .line 913
    .line 914
    iput-object v2, v0, LQb/a$c;->f:Ljava/lang/Object;

    .line 915
    .line 916
    iput-object v1, v0, LQb/a$c;->a:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 917
    .line 918
    const/4 v2, 0x6

    .line 919
    iput v2, v0, LQb/a$c;->e:I

    .line 920
    .line 921
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 922
    .line 923
    .line 924
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 925
    .line 926
    sget-object v2, LXj/b;->b:LXj/b;

    .line 927
    .line 928
    new-instance v3, LQb/e;

    .line 929
    .line 930
    invoke-direct {v3, v7, v11}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 931
    .line 932
    .line 933
    invoke-static {v2, v3, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 934
    .line 935
    .line 936
    move-result-object v0

    .line 937
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 938
    .line 939
    if-ne v0, v2, :cond_2b

    .line 940
    .line 941
    goto :goto_1f

    .line 942
    :cond_2b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 943
    .line 944
    :goto_1f
    if-ne v0, v9, :cond_2c

    .line 945
    .line 946
    :goto_20
    return-object v9

    .line 947
    :cond_2c
    :goto_21
    if-nez v1, :cond_2d

    .line 948
    .line 949
    goto :goto_23

    .line 950
    :cond_2d
    return-object v1

    .line 951
    :goto_22
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 952
    throw v0

    .line 953
    :cond_2e
    sget-object v0, LQb/a;->a:LQb/a;

    .line 954
    .line 955
    invoke-static {v0}, LQb/a;->a(LQb/a;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 956
    .line 957
    .line 958
    move-result-object v0

    .line 959
    return-object v0

    .line 960
    :cond_2f
    :goto_23
    sget-object v0, LQb/a;->a:LQb/a;

    .line 961
    .line 962
    invoke-static {v0}, LQb/a;->a(LQb/a;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    return-object v0

    .line 967
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch

    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    :array_0
    .array-data 4
        0x1c
        0x15
        0xe
        0x7
        0x6
        0x5
        0x4
        0x3
        0x2
        0x1
        0x0
    .end array-data
.end method
