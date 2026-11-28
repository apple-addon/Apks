.class public final Lcom/apple/android/music/AMApplicationObserver;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/AMApplicationObserver$a;,
        Lcom/apple/android/music/AMApplicationObserver$b;
    }
.end annotation


# static fields
.field public static h:Z


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Landroidx/lifecycle/N;

.field public c:Z

.field public d:Z

.field public e:J

.field public f:Ljava/lang/String;

.field public final g:LAh/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/lifecycle/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/AMApplicationObserver;->b:Landroidx/lifecycle/N;

    .line 7
    .line 8
    new-instance p1, LAh/a;

    .line 9
    .line 10
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/AMApplicationObserver;->g:LAh/a;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(Lcom/apple/android/music/AMApplicationObserver;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    .line 4
    .line 5
    instance-of v1, p1, Lcom/apple/android/music/c;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, Lcom/apple/android/music/c;

    .line 11
    .line 12
    iget v2, v1, Lcom/apple/android/music/c;->e:I

    .line 13
    .line 14
    const/high16 v3, -0x80000000

    .line 15
    .line 16
    and-int v4, v2, v3

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    sub-int/2addr v2, v3

    .line 21
    iput v2, v1, Lcom/apple/android/music/c;->e:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Lcom/apple/android/music/c;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/c;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p1, v1, Lcom/apple/android/music/c;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v3, v1, Lcom/apple/android/music/c;->e:I

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    const-string v7, "AMApplicationObserver"

    .line 39
    .line 40
    const/4 v8, 0x4

    .line 41
    const/4 v9, 0x1

    .line 42
    if-eqz v3, :cond_5

    .line 43
    .line 44
    if-eq v3, v9, :cond_4

    .line 45
    .line 46
    if-eq v3, v4, :cond_3

    .line 47
    .line 48
    if-eq v3, v0, :cond_2

    .line 49
    .line 50
    if-ne v3, v8, :cond_1

    .line 51
    .line 52
    iget-object p0, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 53
    .line 54
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    iget-object p0, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 68
    .line 69
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_3
    iget-object p0, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 75
    .line 76
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    iget-object p0, v1, Lcom/apple/android/music/c;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 81
    .line 82
    iget-object v3, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 83
    .line 84
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iput-object p0, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 92
    .line 93
    iput-object p0, v1, Lcom/apple/android/music/c;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 94
    .line 95
    iput v9, v1, Lcom/apple/android/music/c;->e:I

    .line 96
    .line 97
    invoke-virtual {p0, v1}, Lcom/apple/android/music/AMApplicationObserver;->d(Lgi/c;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne p1, v2, :cond_6

    .line 102
    .line 103
    goto/16 :goto_7

    .line 104
    .line 105
    :cond_6
    move-object v3, p0

    .line 106
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    iput-boolean p1, p0, Lcom/apple/android/music/AMApplicationObserver;->d:Z

    .line 113
    .line 114
    iget-boolean p0, v3, Lcom/apple/android/music/AMApplicationObserver;->d:Z

    .line 115
    .line 116
    if-eqz p0, :cond_8

    .line 117
    .line 118
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 119
    .line 120
    iput-object v3, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 121
    .line 122
    iput-object v6, v1, Lcom/apple/android/music/c;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 123
    .line 124
    iput v4, v1, Lcom/apple/android/music/c;->e:I

    .line 125
    .line 126
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->clear(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-ne p0, v2, :cond_7

    .line 131
    .line 132
    goto/16 :goto_7

    .line 133
    .line 134
    :cond_7
    move-object p0, v3

    .line 135
    :goto_2
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 136
    .line 137
    iget-object v3, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {v3}, Lmc/O;->p(Landroid/content/Context;)V

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_8
    move-object p0, v3

    .line 147
    :goto_3
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    if-nez p1, :cond_9

    .line 152
    .line 153
    const-string p1, "Initiate App: Bag Config is null - refetching the bag"

    .line 154
    .line 155
    invoke-static {v7, p1, v5}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 156
    .line 157
    .line 158
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iput-object p0, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 163
    .line 164
    iput-object v6, v1, Lcom/apple/android/music/c;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 165
    .line 166
    iput v0, v1, Lcom/apple/android/music/c;->e:I

    .line 167
    .line 168
    invoke-static {p1, v6, v1, v0}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 172
    if-ne p1, v2, :cond_9

    .line 173
    .line 174
    goto/16 :goto_7

    .line 175
    .line 176
    :catch_0
    const-string p1, "Failed to get the bag."

    .line 177
    .line 178
    invoke-static {v7, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    invoke-static {p1}, LNj/K;->c(I)V

    .line 183
    .line 184
    .line 185
    :cond_9
    :goto_4
    iput-object p0, v1, Lcom/apple/android/music/c;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 186
    .line 187
    iput-object v6, v1, Lcom/apple/android/music/c;->b:Lcom/apple/android/music/AMApplicationObserver;

    .line 188
    .line 189
    iput v8, v1, Lcom/apple/android/music/c;->e:I

    .line 190
    .line 191
    invoke-virtual {p0, v1}, Lcom/apple/android/music/AMApplicationObserver;->f(Lgi/c;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    if-ne p1, v2, :cond_a

    .line 196
    .line 197
    goto/16 :goto_7

    .line 198
    .line 199
    :cond_a
    :goto_5
    iget-boolean p1, p0, Lcom/apple/android/music/AMApplicationObserver;->d:Z

    .line 200
    .line 201
    iget-object v1, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 202
    .line 203
    if-eqz p1, :cond_10

    .line 204
    .line 205
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->isCrashlyticsCollectionEnabled()Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    if-eqz p1, :cond_b

    .line 214
    .line 215
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 216
    .line 217
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    new-instance v2, Lcom/apple/android/music/f;

    .line 222
    .line 223
    invoke-direct {v2, p0, v6}, Lcom/apple/android/music/f;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lkotlin/coroutines/Continuation;)V

    .line 224
    .line 225
    .line 226
    invoke-static {p1, v6, v6, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 227
    .line 228
    .line 229
    :cond_b
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-virtual {p1}, Llb/b;->k()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    sget-object v2, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_CHINA:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 238
    .line 239
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-static {p1, v2, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    iget-wide v2, p0, Lcom/apple/android/music/AMApplicationObserver;->e:J

    .line 248
    .line 249
    const-wide/16 v7, 0x0

    .line 250
    .line 251
    cmp-long v2, v2, v7

    .line 252
    .line 253
    if-nez v2, :cond_c

    .line 254
    .line 255
    invoke-static {v9}, Lja/c;->j(Z)V

    .line 256
    .line 257
    .line 258
    goto :goto_6

    .line 259
    :cond_c
    if-eqz p1, :cond_d

    .line 260
    .line 261
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    const v2, 0x7f05001e

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    if-nez p1, :cond_d

    .line 273
    .line 274
    invoke-static {v9}, Lja/c;->j(Z)V

    .line 275
    .line 276
    .line 277
    goto :goto_6

    .line 278
    :cond_d
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    const v2, 0x7f050021

    .line 283
    .line 284
    .line 285
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 286
    .line 287
    .line 288
    move-result p1

    .line 289
    if-eqz p1, :cond_e

    .line 290
    .line 291
    invoke-static {v5}, Lja/c;->j(Z)V

    .line 292
    .line 293
    .line 294
    goto :goto_6

    .line 295
    :cond_e
    invoke-static {v9}, Lja/c;->j(Z)V

    .line 296
    .line 297
    .line 298
    :goto_6
    new-instance p1, Lcom/apple/android/music/utils/f;

    .line 299
    .line 300
    invoke-direct {p1, v1}, Lcom/apple/android/music/utils/f;-><init>(Landroid/content/Context;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p1}, Lcom/apple/android/music/utils/f;->a()V

    .line 304
    .line 305
    .line 306
    sget-object p1, Lja/J;->a:Lja/J;

    .line 307
    .line 308
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 316
    .line 317
    sget-object v3, Lja/J;->f:LO2/e$a;

    .line 318
    .line 319
    invoke-virtual {p1, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    sget-object p1, LQb/a;->a:LQb/a;

    .line 323
    .line 324
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    invoke-static {}, LQb/a;->j()Z

    .line 328
    .line 329
    .line 330
    move-result p1

    .line 331
    if-eqz p1, :cond_f

    .line 332
    .line 333
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->getInstance()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    invoke-virtual {p1}, Lcom/google/firebase/messaging/FirebaseMessaging;->getToken()LVe/k;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    new-instance v2, LM0/s;

    .line 342
    .line 343
    invoke-direct {v2, p0, v0}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 344
    .line 345
    .line 346
    new-instance v0, LJ4/S;

    .line 347
    .line 348
    const/4 v3, 0x5

    .line 349
    invoke-direct {v0, v2, v3}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p1, v0}, LVe/k;->f(LVe/g;)LVe/F;

    .line 353
    .line 354
    .line 355
    :cond_f
    const-string p1, "com.apple.music.Chromecast"

    .line 356
    .line 357
    invoke-static {p1, v6}, Lja/T;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    sget-object p1, Lja/T;->a:Lja/T;

    .line 361
    .line 362
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    sget-object p1, Lja/T;->b:Ljava/lang/String;

    .line 366
    .line 367
    const-string v0, "TAG"

    .line 368
    .line 369
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 373
    .line 374
    sget-object v0, LXj/b;->b:LXj/b;

    .line 375
    .line 376
    new-instance v2, Lja/N;

    .line 377
    .line 378
    const-string v3, "key_music_user_token"

    .line 379
    .line 380
    invoke-direct {v2, v3, v6, v6}, Lja/N;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 381
    .line 382
    .line 383
    invoke-static {p1, v0, v2}, Lcom/apple/android/music/utils/H;->a(Ljava/lang/String;LNj/C;Loi/p;)V

    .line 384
    .line 385
    .line 386
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 387
    .line 388
    .line 389
    move-result-wide v2

    .line 390
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 391
    .line 392
    const-wide/16 v7, 0x2

    .line 393
    .line 394
    invoke-virtual {p1, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 395
    .line 396
    .line 397
    move-result-wide v7

    .line 398
    add-long/2addr v7, v2

    .line 399
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 400
    .line 401
    .line 402
    move-result-wide v2

    .line 403
    sget-object p1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 404
    .line 405
    const-wide/16 v10, 0xa

    .line 406
    .line 407
    invoke-virtual {p1, v10, v11}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 408
    .line 409
    .line 410
    move-result-wide v10

    .line 411
    add-long/2addr v10, v2

    .line 412
    invoke-static {v7, v8}, LBj/a;->c(J)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    invoke-static {v10, v11}, LBj/a;->c(J)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    filled-new-array {p1, v2}, [Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    const-string v2, "showInAppReviewDialog() upgrade, next review date debug: %s , release: %s"

    .line 429
    .line 430
    invoke-static {v2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    sput-object p1, Lja/c;->c0:Ljava/lang/Long;

    .line 438
    .line 439
    sget-object p1, Lja/c;->a:Lja/c;

    .line 440
    .line 441
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 442
    .line 443
    .line 444
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 445
    .line 446
    .line 447
    move-result-object p1

    .line 448
    sget-object v2, Lja/c;->Q:LO2/e$a;

    .line 449
    .line 450
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    invoke-virtual {p1, v2, v3}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    sget-object p1, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 458
    .line 459
    invoke-virtual {p1}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 460
    .line 461
    .line 462
    move-result-object p1

    .line 463
    sget-object v2, Lcom/apple/android/music/utils/s$a;->ON_APP_UPGRADE:Lcom/apple/android/music/utils/s$a;

    .line 464
    .line 465
    const-string v3, "auditSource"

    .line 466
    .line 467
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    const-wide/16 v7, -0x1

    .line 471
    .line 472
    invoke-virtual {p1, v2, v7, v8, v9}, Lcom/apple/android/music/utils/s;->f(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 473
    .line 474
    .line 475
    iget-object p1, p0, Lcom/apple/android/music/AMApplicationObserver;->b:Landroidx/lifecycle/N;

    .line 476
    .line 477
    if-eqz p1, :cond_10

    .line 478
    .line 479
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 480
    .line 481
    .line 482
    move-result-object p1

    .line 483
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 484
    .line 485
    new-instance v3, Lcom/apple/android/music/h;

    .line 486
    .line 487
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v0, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    new-instance v2, Lcom/apple/android/music/i;

    .line 495
    .line 496
    invoke-direct {v2, v4, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 497
    .line 498
    .line 499
    invoke-static {p1, v0, v6, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 500
    .line 501
    .line 502
    :cond_10
    invoke-static {}, LA/b;->g()Z

    .line 503
    .line 504
    .line 505
    move-result p1

    .line 506
    if-eqz p1, :cond_11

    .line 507
    .line 508
    invoke-virtual {p0}, Lcom/apple/android/music/AMApplicationObserver;->c()V

    .line 509
    .line 510
    .line 511
    :cond_11
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 512
    .line 513
    .line 514
    move-result-object p1

    .line 515
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 516
    .line 517
    .line 518
    invoke-static {v1}, Lgc/d;->h(Landroid/content/Context;)Z

    .line 519
    .line 520
    .line 521
    move-result p1

    .line 522
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    sput-object v0, Lja/u0;->z:Ljava/lang/Boolean;

    .line 527
    .line 528
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 529
    .line 530
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 531
    .line 532
    .line 533
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    sget-object v1, Lja/u0;->o:LO2/e$a;

    .line 538
    .line 539
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 540
    .line 541
    .line 542
    move-result-object v2

    .line 543
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    const-string v1, "getInstance(...)"

    .line 551
    .line 552
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCellularDataSaverEnabled(Z)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setDebugIsBuild(Z)V

    .line 559
    .line 560
    .line 561
    iput-boolean v9, p0, Lcom/apple/android/music/AMApplicationObserver;->c:Z

    .line 562
    .line 563
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 564
    .line 565
    :goto_7
    return-object v2
.end method


# virtual methods
.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, " \u2013 Apple Music Version "

    .line 4
    .line 5
    instance-of v2, p1, Lcom/apple/android/music/a;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lcom/apple/android/music/a;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/a;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/a;->e:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/a;

    .line 25
    .line 26
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/a;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p1, v2, Lcom/apple/android/music/a;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/a;->e:I

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x1

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    if-ne v4, v6, :cond_1

    .line 40
    .line 41
    iget-object p0, v2, Lcom/apple/android/music/a;->b:Ljava/lang/StringBuilder;

    .line 42
    .line 43
    iget-object v0, v2, Lcom/apple/android/music/a;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    sget-object p1, LR6/b;->b:LW6/a;

    .line 62
    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 74
    .line 75
    .line 76
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 77
    .line 78
    sget-object v7, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 79
    .line 80
    if-nez v4, :cond_4

    .line 81
    .line 82
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    move-object v4, v7

    .line 86
    :cond_4
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string v4, " / "

    .line 90
    .line 91
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-virtual {v7}, Llb/a;->c()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v7, " \u2013 Android "

    .line 106
    .line 107
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    sget-object v7, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v7, v0, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget-object v7, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 130
    .line 131
    .line 132
    move-result-wide v8

    .line 133
    new-instance v0, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :catch_0
    move-exception v0

    .line 156
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 157
    .line 158
    .line 159
    :goto_1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 160
    .line 161
    sget-object v0, LXj/b;->b:LXj/b;

    .line 162
    .line 163
    new-instance v1, Lcom/apple/android/music/b;

    .line 164
    .line 165
    const/4 v4, 0x2

    .line 166
    const/4 v7, 0x0

    .line 167
    invoke-direct {v1, v4, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 168
    .line 169
    .line 170
    iput-object p0, v2, Lcom/apple/android/music/a;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 171
    .line 172
    iput-object p1, v2, Lcom/apple/android/music/a;->b:Ljava/lang/StringBuilder;

    .line 173
    .line 174
    iput v6, v2, Lcom/apple/android/music/a;->e:I

    .line 175
    .line 176
    invoke-static {v0, v1, v2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-ne v0, v3, :cond_5

    .line 181
    .line 182
    return-object v3

    .line 183
    :cond_5
    move-object v10, v0

    .line 184
    move-object v0, p0

    .line 185
    move-object p0, p1

    .line 186
    move-object p1, v10

    .line 187
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    sget-object v1, LR6/b;->b:LW6/a;

    .line 198
    .line 199
    if-nez v1, :cond_6

    .line 200
    .line 201
    new-instance v1, LW6/a;

    .line 202
    .line 203
    invoke-direct {v1}, LW6/a;-><init>()V

    .line 204
    .line 205
    .line 206
    sput-object v1, LR6/b;->b:LW6/a;

    .line 207
    .line 208
    :cond_6
    sput-object p0, LR6/b;->c:Ljava/lang/String;

    .line 209
    .line 210
    sput-boolean p1, LR6/b;->d:Z

    .line 211
    .line 212
    new-instance p0, LS6/a;

    .line 213
    .line 214
    iget-object p1, v0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 215
    .line 216
    invoke-direct {p0, p1}, LS6/a;-><init>(Landroid/content/Context;)V

    .line 217
    .line 218
    .line 219
    sget-object p1, LR6/b;->b:LW6/a;

    .line 220
    .line 221
    if-eqz p1, :cond_7

    .line 222
    .line 223
    sget-object v0, LWh/a;->c:LOh/f;

    .line 224
    .line 225
    iget-object p1, p1, LW6/a;->a:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast p1, LXh/a;

    .line 228
    .line 229
    invoke-virtual {p1, v0}, Lzh/i;->l(LOh/f;)LKh/u;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {p1, p0}, Lzh/i;->d(Lzh/k;)V

    .line 238
    .line 239
    .line 240
    :cond_7
    const-string p0, "AMApplicationObserver"

    .line 241
    .line 242
    const-string p1, "onCreate: AMLog initialization"

    .line 243
    .line 244
    invoke-static {p0, p1, v5}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 245
    .line 246
    .line 247
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 248
    .line 249
    return-object p0
.end method

.method public final c()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lja/U;->b(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    iget-boolean p0, p0, Lcom/apple/android/music/AMApplicationObserver;->d:Z

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "AMApplicationObserver"

    .line 11
    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    sget-object p0, LQb/a;->a:LQb/a;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, LQb/a;->h()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_1

    .line 24
    .line 25
    :cond_0
    invoke-static {}, Lja/U;->c()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {v0, p0}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 30
    .line 31
    .line 32
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 33
    .line 34
    sget-object p0, LUj/q;->a:LOj/e;

    .line 35
    .line 36
    new-instance v0, Lcom/apple/android/music/AMApplicationObserver$c;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v3, p0, v0}, Lcom/apple/android/music/utils/H;->a(Ljava/lang/String;LNj/C;Loi/p;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lja/T0;->i()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-static {p0}, Lja/T0;->l(Z)V

    .line 49
    .line 50
    .line 51
    :cond_1
    sget-object p0, Lua/c;->d:Lua/c;

    .line 52
    .line 53
    invoke-virtual {p0}, Lua/c;->b()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isEqualizerSupportChecked()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    sget-object v0, Lua/a;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 67
    .line 68
    new-instance v0, Landroid/content/Intent;

    .line 69
    .line 70
    const-string v4, "android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL"

    .line 71
    .line 72
    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v4}, Llb/a;->a()LCk/b0;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iget-object v4, v4, LCk/b0;->a:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v4, Landroid/content/Context;

    .line 86
    .line 87
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v0, v4}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 99
    .line 100
    sget-object v4, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 101
    .line 102
    new-instance v5, Lua/b;

    .line 103
    .line 104
    const-string v6, "No Equalizer support for "

    .line 105
    .line 106
    const-string v7, " Model: "

    .line 107
    .line 108
    invoke-static {v6, v4, v7, v0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-direct {v5, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v5}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    :goto_0
    const/4 v0, 0x1

    .line 119
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setEqualizerSupportChecked(Z)V

    .line 120
    .line 121
    .line 122
    :cond_3
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->checkNotificationsSettingsInSync()V

    .line 123
    .line 124
    .line 125
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 126
    .line 127
    sget-object p0, LXj/b;->b:LXj/b;

    .line 128
    .line 129
    new-instance v0, Lcom/apple/android/music/AMApplicationObserver$d;

    .line 130
    .line 131
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v3, p0, v0}, Lcom/apple/android/music/utils/H;->a(Ljava/lang/String;LNj/C;Loi/p;)V

    .line 135
    .line 136
    .line 137
    sget-object p0, Lt8/e;->b:Lt8/e$a;

    .line 138
    .line 139
    invoke-virtual {p0}, Lt8/e$a;->a()Lt8/e;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final d(Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "IsVersionUpgrade:, currentVersion: "

    .line 4
    .line 5
    instance-of v2, p1, Lcom/apple/android/music/d;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lcom/apple/android/music/d;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/d;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/d;->e:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/d;

    .line 25
    .line 26
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/d;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p1, v2, Lcom/apple/android/music/d;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/d;->e:I

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x1

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    if-ne v4, v6, :cond_1

    .line 40
    .line 41
    iget-object p0, v2, Lcom/apple/android/music/d;->b:Landroid/content/pm/PackageInfo;

    .line 42
    .line 43
    iget-object v0, v2, Lcom/apple/android/music/d;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :try_start_1
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p1, v0, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 73
    .line 74
    sget-object v0, LXj/b;->b:LXj/b;

    .line 75
    .line 76
    new-instance v4, Lcom/apple/android/music/e;

    .line 77
    .line 78
    const/4 v7, 0x2

    .line 79
    const/4 v8, 0x0

    .line 80
    invoke-direct {v4, v7, v8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    iput-object p0, v2, Lcom/apple/android/music/d;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 84
    .line 85
    iput-object p1, v2, Lcom/apple/android/music/d;->b:Landroid/content/pm/PackageInfo;

    .line 86
    .line 87
    iput v6, v2, Lcom/apple/android/music/d;->e:I

    .line 88
    .line 89
    invoke-static {v0, v4, v2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-ne v0, v3, :cond_3

    .line 94
    .line 95
    return-object v3

    .line 96
    :cond_3
    move-object v9, v0

    .line 97
    move-object v0, p0

    .line 98
    move-object p0, p1

    .line 99
    move-object p1, v9

    .line 100
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 103
    .line 104
    .line 105
    move-result-wide v2

    .line 106
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 107
    .line 108
    .line 109
    move-result-wide p0

    .line 110
    const-string v4, "AMApplicationObserver"

    .line 111
    .line 112
    new-instance v6, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v1, ", incomingVersion: "

    .line 121
    .line 122
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v6, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v4, v1, v5}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 133
    .line 134
    .line 135
    iput-wide v2, v0, Lcom/apple/android/music/AMApplicationObserver;->e:J

    .line 136
    .line 137
    sget-object v0, Lja/c;->a:Lja/c;

    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    sget-object v4, Lja/c;->h:LO2/e$a;

    .line 151
    .line 152
    invoke-virtual {v0, v4, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    sget-object v4, Lja/c;->i:LO2/e$a;

    .line 164
    .line 165
    invoke-virtual {v0, v4, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    cmp-long p0, p0, v2

    .line 169
    .line 170
    if-lez p0, :cond_5

    .line 171
    .line 172
    const-wide/16 p0, 0x0

    .line 173
    .line 174
    cmp-long p0, v2, p0

    .line 175
    .line 176
    if-lez p0, :cond_4

    .line 177
    .line 178
    sget-object p0, Lja/J;->a:Lja/J;

    .line 179
    .line 180
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 188
    .line 189
    sget-object v0, Lja/J;->i:LO2/e$a;

    .line 190
    .line 191
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_4
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_5
    sget-object p0, Lja/J;->a:Lja/J;

    .line 198
    .line 199
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 207
    .line 208
    sget-object v0, Lja/J;->i:LO2/e$a;

    .line 209
    .line 210
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 211
    .line 212
    .line 213
    :catch_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 214
    .line 215
    return-object p0
.end method

.method public final e()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/AMApplicationObserver;->c:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lja/h1;->b()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/AMApplicationObserver$a;->a:Lcom/apple/android/music/AMApplicationObserver$a;

    .line 13
    .line 14
    sget-object v2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 15
    .line 16
    sget-object v2, Lcom/apple/android/music/figarometrics/events/EnterEvent$EnterType;->taskSwitch:Lcom/apple/android/music/figarometrics/events/EnterEvent$EnterType;

    .line 17
    .line 18
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v4, Lcom/apple/android/music/figarometrics/events/EnterEvent;

    .line 23
    .line 24
    invoke-direct {v4, v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/EnterEvent;-><init>(LN8/q;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/EnterEvent$EnterType;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v4}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const-string v3, "android.hardware.type.automotive"

    .line 47
    .line 48
    invoke-virtual {v2, v3}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    new-instance v0, Lv/a;

    .line 55
    .line 56
    invoke-direct {v0}, Landroidx/lifecycle/H;-><init>()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    new-instance v2, Lv/b;

    .line 61
    .line 62
    invoke-direct {v2, v0}, Lv/b;-><init>(Landroid/content/Context;)V

    .line 63
    .line 64
    .line 65
    move-object v0, v2

    .line 66
    :goto_0
    sget-object v2, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 67
    .line 68
    new-instance v3, LBc/a;

    .line 69
    .line 70
    const/4 v4, 0x2

    .line 71
    invoke-direct {v3, v4}, LBc/a;-><init>(I)V

    .line 72
    .line 73
    .line 74
    new-instance v4, Lcom/apple/android/music/AMApplicationObserver$sam$androidx_lifecycle_Observer$0;

    .line 75
    .line 76
    invoke-direct {v4, v3}, Lcom/apple/android/music/AMApplicationObserver$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v2, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->INSTANCE:Lcom/apple/mediaservices/amsfacade/MetricsClientId;

    .line 83
    .line 84
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->refresh(LNj/G;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 92
    .line 93
    sget-object v0, LUj/q;->a:LOj/e;

    .line 94
    .line 95
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 96
    .line 97
    new-instance v3, Lcom/apple/android/music/AMApplicationObserver$e;

    .line 98
    .line 99
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v2, Lcom/apple/android/music/AMApplicationObserver$f;

    .line 111
    .line 112
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/AMApplicationObserver$f;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lkotlin/coroutines/Continuation;)V

    .line 113
    .line 114
    .line 115
    const/4 p0, 0x3

    .line 116
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/j;->d:I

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
    iput v1, v0, Lcom/apple/android/music/j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/j;-><init>(Lcom/apple/android/music/AMApplicationObserver;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/j;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_3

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
    iget-object p0, v0, Lcom/apple/android/music/j;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 53
    .line 54
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lj9/a$a;->a()V

    .line 62
    .line 63
    .line 64
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 65
    .line 66
    sget-object p1, LXj/b;->b:LXj/b;

    .line 67
    .line 68
    new-instance v2, Lcom/apple/android/music/k;

    .line 69
    .line 70
    invoke-direct {v2, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    iput-object p0, v0, Lcom/apple/android/music/j;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 74
    .line 75
    iput v5, v0, Lcom/apple/android/music/j;->d:I

    .line 76
    .line 77
    invoke-static {p1, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v1, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1, v5}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCrashlyticsCollectionEnabled(Z)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/AndroidMediaServices$SVMediaServices;->init()V

    .line 100
    .line 101
    .line 102
    iput-object v3, v0, Lcom/apple/android/music/j;->a:Lcom/apple/android/music/AMApplicationObserver;

    .line 103
    .line 104
    iput v4, v0, Lcom/apple/android/music/j;->d:I

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Lcom/apple/android/music/AMApplicationObserver;->b(Lgi/c;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-ne p0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_6
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    const/4 p1, 0x0

    .line 121
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCrashlyticsCollectionEnabled(Z)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method

.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lcom/apple/android/music/AMApplicationObserver$b;->a:[I

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    aget p1, p1, v0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_12

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eq p1, v1, :cond_9

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    if-eq p1, v1, :cond_3

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq p1, v0, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x5

    .line 33
    if-eq p1, v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p2}, Landroidx/lifecycle/u$a;->a()Landroidx/lifecycle/u$b;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/AMApplicationObserver;->b:Landroidx/lifecycle/N;

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    iget-object p1, p1, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroidx/lifecycle/D;->d(Landroidx/lifecycle/B;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    sget-object p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$Companion;->getInstance()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->endConnection()V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/apple/android/music/AMApplicationObserver;->g:LAh/a;

    .line 67
    .line 68
    invoke-virtual {p1}, LAh/a;->dispose()V

    .line 69
    .line 70
    .line 71
    iput-object v2, p0, Lcom/apple/android/music/AMApplicationObserver;->b:Landroidx/lifecycle/N;

    .line 72
    .line 73
    :cond_2
    return-void

    .line 74
    :cond_3
    const-string p1, "Foreground"

    .line 75
    .line 76
    invoke-static {p1}, Lcom/apple/android/music/utils/r0;->a(Ljava/lang/String;)Landroid/util/Pair;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object p2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 81
    .line 82
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 83
    .line 84
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    sget-boolean p1, Lcom/apple/android/music/AMApplicationObserver;->h:Z

    .line 91
    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/AMApplicationObserver;->e()V

    .line 95
    .line 96
    .line 97
    const/4 p1, 0x0

    .line 98
    sput-boolean p1, Lcom/apple/android/music/AMApplicationObserver;->h:Z

    .line 99
    .line 100
    goto/16 :goto_0

    .line 101
    .line 102
    :cond_4
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object p1, p1, Lcom/apple/android/music/metrics/f;->q:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 109
    .line 110
    .line 111
    sget-object p1, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->INSTANCE:Lcom/apple/mediaservices/amsfacade/MetricsClientId;

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->getCachedId()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    if-nez p2, :cond_5

    .line 118
    .line 119
    sget-object p2, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 120
    .line 121
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->refresh(LNj/G;)V

    .line 126
    .line 127
    .line 128
    :cond_5
    iget-boolean p1, p0, Lcom/apple/android/music/AMApplicationObserver;->d:Z

    .line 129
    .line 130
    if-nez p1, :cond_6

    .line 131
    .line 132
    sget-object p1, Lja/B;->a:Lja/B;

    .line 133
    .line 134
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 139
    .line 140
    sget-object v0, Lja/B;->k:LO2/e$a;

    .line 141
    .line 142
    invoke-virtual {p1, v0, p2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Ljava/lang/Boolean;

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_7

    .line 153
    .line 154
    :cond_6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    const-string p2, "itfe"

    .line 163
    .line 164
    invoke-static {p1, p2}, Lcom/apple/android/music/storeapi/stores/StoreExtensionsKt;->removeCookieByName(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    sget-object p1, Lja/c;->a:Lja/c;

    .line 168
    .line 169
    sget-object p1, Lja/B;->a:Lja/B;

    .line 170
    .line 171
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 172
    .line 173
    sput-object p1, Lja/B;->B:Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    sget-object v0, Lja/B;->c:LO2/e$a;

    .line 180
    .line 181
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    sget-object v0, Lja/B;->b:LO2/e$a;

    .line 189
    .line 190
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    sget-object v0, Lja/B;->e:LO2/e$a;

    .line 198
    .line 199
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    sget-object v0, Lja/B;->j:LO2/e$a;

    .line 207
    .line 208
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    sget-object v0, Lja/B;->z:LO2/e$a;

    .line 216
    .line 217
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    sget-object v0, Lja/B;->A:LO2/e$a;

    .line 225
    .line 226
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    sget-object v0, Lja/B;->u:LO2/e$a;

    .line 234
    .line 235
    const-string v3, "Production"

    .line 236
    .line 237
    invoke-virtual {p2, v0, v3}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    sget-object v0, Lja/B;->w:LO2/e$a;

    .line 245
    .line 246
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    sget-object v0, Lja/B;->x:LO2/e$a;

    .line 254
    .line 255
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    sget-object v0, Lja/B;->r:LO2/e$a;

    .line 263
    .line 264
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    sget-object v0, Lja/B;->i:LO2/e$a;

    .line 272
    .line 273
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    sget-object v0, Lja/B;->k:LO2/e$a;

    .line 281
    .line 282
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    sget-object v0, Lja/B;->l:LO2/e$a;

    .line 290
    .line 291
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 295
    .line 296
    .line 297
    move-result-object p2

    .line 298
    sget-object v0, Lja/B;->o:LO2/e$a;

    .line 299
    .line 300
    const-string v3, "5"

    .line 301
    .line 302
    invoke-virtual {p2, v0, v3}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    sget-object v0, Lja/B;->q:LO2/e$a;

    .line 310
    .line 311
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 315
    .line 316
    .line 317
    move-result-object p2

    .line 318
    sget-object v0, Lja/B;->p:LO2/e$a;

    .line 319
    .line 320
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 324
    .line 325
    .line 326
    move-result-object p2

    .line 327
    sget-object v0, Lja/B;->n:LO2/e$a;

    .line 328
    .line 329
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 333
    .line 334
    .line 335
    move-result-object p2

    .line 336
    sget-object v0, Lja/B;->y:LO2/e$a;

    .line 337
    .line 338
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    sget-object v0, Lja/B;->d:LO2/e$a;

    .line 346
    .line 347
    invoke-virtual {p2, v0, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    sget-object v0, Lja/B;->s:LO2/e$a;

    .line 355
    .line 356
    sget-object v3, Lja/B;->t:Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {p2, v0, v3}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 362
    .line 363
    .line 364
    move-result-object p2

    .line 365
    sget-object v0, Lja/B;->m:LO2/e$a;

    .line 366
    .line 367
    const-string v3, ""

    .line 368
    .line 369
    invoke-virtual {p2, v0, v3}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    sget-object p2, Lja/a1;->a:Lja/a1;

    .line 373
    .line 374
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 375
    .line 376
    .line 377
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 378
    .line 379
    .line 380
    move-result-object p2

    .line 381
    sget-object v0, Lja/a1;->l:LO2/e$a;

    .line 382
    .line 383
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    sget-object p2, Lja/c;->a:Lja/c;

    .line 387
    .line 388
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 389
    .line 390
    .line 391
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 392
    .line 393
    .line 394
    move-result-object p2

    .line 395
    sget-object v0, Lja/c;->N:LO2/e$a;

    .line 396
    .line 397
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    sget-object p2, Lja/Y;->a:Lja/Y;

    .line 401
    .line 402
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 403
    .line 404
    .line 405
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 406
    .line 407
    .line 408
    move-result-object p2

    .line 409
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 410
    .line 411
    sget-object v3, Lja/Y;->d:LO2/e$a;

    .line 412
    .line 413
    invoke-virtual {p2, v3, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 414
    .line 415
    .line 416
    sget-object p2, Lja/M0;->a:Lja/M0;

    .line 417
    .line 418
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 419
    .line 420
    .line 421
    invoke-static {}, Lja/M0;->c()Lja/E0;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    sget-object v3, Lja/M0;->b:LO2/e$a;

    .line 426
    .line 427
    invoke-virtual {p2, v3, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    sget-object p2, Lja/t0;->a:Lja/t0;

    .line 431
    .line 432
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 433
    .line 434
    .line 435
    move-result-object p2

    .line 436
    sget-object v3, Lja/t0;->d:LO2/e$a;

    .line 437
    .line 438
    invoke-virtual {p2, v3, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 442
    .line 443
    .line 444
    move-result-object p2

    .line 445
    sget-object v0, Lja/Y;->f:LO2/e$a;

    .line 446
    .line 447
    invoke-virtual {p2, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 451
    .line 452
    .line 453
    move-result-object p1

    .line 454
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->clearDebugPreferences()V

    .line 455
    .line 456
    .line 457
    :cond_7
    :goto_0
    sget-object p1, Lr8/a;->a:Lr8/a;

    .line 458
    .line 459
    iget-object p0, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 460
    .line 461
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 462
    .line 463
    .line 464
    const-string p1, "context"

    .line 465
    .line 466
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    sget-object p1, Lr8/a;->b:LNj/r0;

    .line 470
    .line 471
    if-eqz p1, :cond_8

    .line 472
    .line 473
    invoke-interface {p1, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 474
    .line 475
    .line 476
    :cond_8
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 477
    .line 478
    sget-object p1, LXj/b;->b:LXj/b;

    .line 479
    .line 480
    sget-object p2, LNj/D$a;->a:LNj/D$a;

    .line 481
    .line 482
    new-instance v0, Lr8/f;

    .line 483
    .line 484
    invoke-direct {v0, p2}, Lei/a;-><init>(Lei/e$b;)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {p1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 492
    .line 493
    .line 494
    move-result-object p1

    .line 495
    new-instance p2, Lr8/g;

    .line 496
    .line 497
    invoke-direct {p2, p0, v2}, Lr8/g;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 498
    .line 499
    .line 500
    invoke-static {p1, v2, v2, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 501
    .line 502
    .line 503
    move-result-object p0

    .line 504
    sput-object p0, Lr8/a;->b:LNj/r0;

    .line 505
    .line 506
    new-instance p0, LP9/a;

    .line 507
    .line 508
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->APP_FOREGROUND:Lcom/apple/android/music/viewmodel/e;

    .line 509
    .line 510
    invoke-direct {p0, p1, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 514
    .line 515
    .line 516
    return-void

    .line 517
    :cond_9
    new-instance p1, LP9/a;

    .line 518
    .line 519
    sget-object p2, Lcom/apple/android/music/viewmodel/e;->APP_BACKGROUND:Lcom/apple/android/music/viewmodel/e;

    .line 520
    .line 521
    invoke-direct {p1, p2, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    invoke-static {p1}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 525
    .line 526
    .line 527
    const-string p1, "Background"

    .line 528
    .line 529
    invoke-static {p1}, Lcom/apple/android/music/utils/r0;->a(Ljava/lang/String;)Landroid/util/Pair;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    iget-object p2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 534
    .line 535
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 536
    .line 537
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    sput-boolean v0, Lcom/apple/android/music/AMApplicationObserver;->h:Z

    .line 544
    .line 545
    sget-object p1, Lr8/a;->a:Lr8/a;

    .line 546
    .line 547
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 548
    .line 549
    .line 550
    sget-object p1, Lr8/a;->b:LNj/r0;

    .line 551
    .line 552
    if-eqz p1, :cond_a

    .line 553
    .line 554
    invoke-interface {p1, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 555
    .line 556
    .line 557
    :cond_a
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 558
    .line 559
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 560
    .line 561
    .line 562
    invoke-static {}, Lmc/O;->l()V

    .line 563
    .line 564
    .line 565
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 566
    .line 567
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 568
    .line 569
    .line 570
    move-result-object p1

    .line 571
    iget-object p1, p1, Lcom/apple/android/music/AppleMusicApplication;->x:LAh/a;

    .line 572
    .line 573
    invoke-virtual {p1}, LAh/a;->d()V

    .line 574
    .line 575
    .line 576
    sget-object p1, LXa/h;->c:LNj/J0;

    .line 577
    .line 578
    if-eqz p1, :cond_b

    .line 579
    .line 580
    invoke-virtual {p1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 581
    .line 582
    .line 583
    :cond_b
    sget-object p1, LXa/h;->e:LHh/f;

    .line 584
    .line 585
    if-eqz p1, :cond_c

    .line 586
    .line 587
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 588
    .line 589
    .line 590
    :cond_c
    iget-object p0, p0, Lcom/apple/android/music/AMApplicationObserver;->g:LAh/a;

    .line 591
    .line 592
    invoke-virtual {p0}, LAh/a;->d()V

    .line 593
    .line 594
    .line 595
    :goto_1
    sget-object p0, Lcom/apple/android/music/player/fragment/m;->Y:Ljava/util/LinkedList;

    .line 596
    .line 597
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 598
    .line 599
    .line 600
    move-result p1

    .line 601
    if-nez p1, :cond_d

    .line 602
    .line 603
    invoke-virtual {p0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object p0

    .line 607
    check-cast p0, Landroid/graphics/SurfaceTexture;

    .line 608
    .line 609
    invoke-virtual {p0}, Landroid/graphics/SurfaceTexture;->release()V

    .line 610
    .line 611
    .line 612
    goto :goto_1

    .line 613
    :cond_d
    :goto_2
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k0:Ljava/util/LinkedList;

    .line 614
    .line 615
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 616
    .line 617
    .line 618
    move-result p1

    .line 619
    if-nez p1, :cond_e

    .line 620
    .line 621
    invoke-virtual {p0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object p0

    .line 625
    check-cast p0, Landroid/graphics/SurfaceTexture;

    .line 626
    .line 627
    invoke-virtual {p0}, Landroid/graphics/SurfaceTexture;->release()V

    .line 628
    .line 629
    .line 630
    goto :goto_2

    .line 631
    :cond_e
    invoke-static {}, Lja/h1;->b()Z

    .line 632
    .line 633
    .line 634
    move-result p0

    .line 635
    if-nez p0, :cond_f

    .line 636
    .line 637
    sget-object p0, Lcom/apple/android/music/AMApplicationObserver$a;->a:Lcom/apple/android/music/AMApplicationObserver$a;

    .line 638
    .line 639
    invoke-static {p0}, Lcom/apple/android/music/metrics/b;->p(Ljava/lang/Object;)LN8/q;

    .line 640
    .line 641
    .line 642
    move-result-object p1

    .line 643
    invoke-interface {p1}, LN8/q;->isMetricEnabled()Z

    .line 644
    .line 645
    .line 646
    move-result p1

    .line 647
    if-eqz p1, :cond_f

    .line 648
    .line 649
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 650
    .line 651
    .line 652
    move-result-object p1

    .line 653
    new-instance p2, Lcom/apple/android/music/figarometrics/events/ExitEvent;

    .line 654
    .line 655
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ExitEvent$ExitType;->taskSwitch:Lcom/apple/android/music/figarometrics/events/ExitEvent$ExitType;

    .line 656
    .line 657
    invoke-direct {p2, p0, v1, v2}, Lcom/apple/android/music/figarometrics/events/ExitEvent;-><init>(LN8/q;Lcom/apple/android/music/figarometrics/events/ExitEvent$ExitType;Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {p1, p2}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 661
    .line 662
    .line 663
    :cond_f
    sget-object p0, Lja/h1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 664
    .line 665
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 666
    .line 667
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 668
    .line 669
    .line 670
    invoke-static {}, Lja/h1;->c()Lja/E0;

    .line 671
    .line 672
    .line 673
    move-result-object p0

    .line 674
    sget-object p2, Lja/h1;->e:LO2/e$a;

    .line 675
    .line 676
    invoke-virtual {p0, p2, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 677
    .line 678
    .line 679
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 680
    .line 681
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 682
    .line 683
    .line 684
    move-result-object p0

    .line 685
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 686
    .line 687
    .line 688
    sget-boolean p1, LN8/m;->h:Z

    .line 689
    .line 690
    if-nez p1, :cond_11

    .line 691
    .line 692
    sget-boolean p1, LN8/m;->g:Z

    .line 693
    .line 694
    if-eqz p1, :cond_10

    .line 695
    .line 696
    goto :goto_3

    .line 697
    :cond_10
    sput-boolean v0, LN8/j;->n:Z

    .line 698
    .line 699
    iget-object p1, p0, LN8/j;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 700
    .line 701
    iget-object p0, p0, LN8/j;->f:LN8/j$a;

    .line 702
    .line 703
    invoke-interface {p1, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 704
    .line 705
    .line 706
    :cond_11
    :goto_3
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 707
    .line 708
    .line 709
    move-result-object p0

    .line 710
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 711
    .line 712
    .line 713
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 714
    .line 715
    iget-object p2, p0, LN8/j;->g:LN8/j$b;

    .line 716
    .line 717
    const-wide/16 v0, 0x3e8

    .line 718
    .line 719
    iget-object p0, p0, LN8/j;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 720
    .line 721
    invoke-interface {p0, p2, v0, v1, p1}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 722
    .line 723
    .line 724
    return-void

    .line 725
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/AMApplicationObserver;->e()V

    .line 726
    .line 727
    .line 728
    return-void
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 0

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "outState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p1, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/AMApplicationObserver;->f:Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "intent"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const-string v0, "android.intent.action.LOCALE_CHANGED"

    .line 16
    .line 17
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_4

    .line 22
    .line 23
    iget-object p2, p0, Lcom/apple/android/music/AMApplicationObserver;->f:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz p2, :cond_4

    .line 26
    .line 27
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-nez p2, :cond_4

    .line 40
    .line 41
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    sget-object p2, Lr2/f;->b:Lr2/f;

    .line 49
    .line 50
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 51
    .line 52
    const/16 v1, 0x21

    .line 53
    .line 54
    if-lt v0, v1, :cond_0

    .line 55
    .line 56
    const-string v0, "locale"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-static {v0}, Lk2/g;->a(Ljava/lang/Object;)Landroid/os/LocaleList;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    new-instance v0, Lr2/f;

    .line 69
    .line 70
    new-instance v1, Lr2/h;

    .line 71
    .line 72
    invoke-direct {v1, p2}, Lr2/h;-><init>(Landroid/os/LocaleList;)V

    .line 73
    .line 74
    .line 75
    invoke-direct {v0, v1}, Lr2/f;-><init>(Lr2/h;)V

    .line 76
    .line 77
    .line 78
    move-object p2, v0

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p2}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2}, Landroid/os/LocaleList;->toLanguageTags()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-static {p2}, Lr2/f;->a(Ljava/lang/String;)Lr2/f;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    :cond_1
    :goto_0
    iget-object p2, p2, Lr2/f;->a:Lr2/h;

    .line 101
    .line 102
    iget-object p2, p2, Lr2/h;->a:Landroid/os/LocaleList;

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    invoke-virtual {p2, v0}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    if-eqz p2, :cond_2

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    :cond_2
    const/4 p2, 0x0

    .line 115
    iput-object p2, p0, Lcom/apple/android/music/AMApplicationObserver;->f:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->reset()V

    .line 126
    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/AMApplicationObserver;->b:Landroidx/lifecycle/N;

    .line 129
    .line 130
    if-eqz p0, :cond_3

    .line 131
    .line 132
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 137
    .line 138
    sget-object v0, LXj/b;->b:LXj/b;

    .line 139
    .line 140
    new-instance v1, Lcom/apple/android/music/AMApplicationObserver$g;

    .line 141
    .line 142
    const/4 v2, 0x2

    .line 143
    invoke-direct {v1, v2, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p0, v0, p2, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 147
    .line 148
    .line 149
    :cond_3
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 150
    .line 151
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    invoke-static {p1}, Lmc/O;->p(Landroid/content/Context;)V

    .line 155
    .line 156
    .line 157
    :cond_4
    return-void
.end method
