.class public final synthetic LI/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI/q0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/q0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    iget v3, p0, LI/q0;->a:I

    .line 5
    .line 6
    packed-switch v3, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lz0/U0;

    .line 12
    .line 13
    invoke-virtual {p0}, Lz0/U0;->H()V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LD7/r;

    .line 22
    .line 23
    iget-object p0, p0, LD7/r;->a:Lz0/t0;

    .line 24
    .line 25
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_1
    sget v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 36
    .line 37
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    const-string v0, "item_id"

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :cond_0
    new-instance p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$a;

    .line 54
    .line 55
    invoke-direct {p0, v2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel$a;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_2
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, Lmc/H;

    .line 62
    .line 63
    iget-object v0, p0, Lmc/H;->b:Ljava/lang/String;

    .line 64
    .line 65
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 66
    .line 67
    iget-object p0, p0, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    const/4 v2, 0x6

    .line 70
    invoke-static {v0, p0, v1, v1, v2}, Lmc/O;->k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_3
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, Llb/a;

    .line 79
    .line 80
    const-string v3, "Content: "

    .line 81
    .line 82
    const-string v4, ".json"

    .line 83
    .line 84
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v5}, Llb/a;->i()Ljava/io/File;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    new-instance v6, Ljava/io/File;

    .line 93
    .line 94
    const-class v7, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 95
    .line 96
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 97
    .line 98
    invoke-virtual {v8, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-interface {v7}, Lvi/d;->i()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    if-nez v7, :cond_1

    .line 107
    .line 108
    const-string v7, "unknown"

    .line 109
    .line 110
    :cond_1
    const-string v9, ".json"

    .line 111
    .line 112
    invoke-virtual {v7, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    invoke-direct {v6, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    sget-object v5, Ljb/n;->a:Ljb/n;

    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    const-class v5, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 128
    .line 129
    monitor-enter v5

    .line 130
    :try_start_0
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 131
    .line 132
    .line 133
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 134
    monitor-exit v5

    .line 135
    if-eqz v6, :cond_7

    .line 136
    .line 137
    :try_start_1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v5}, Llb/a;->i()Ljava/io/File;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    new-instance v6, Ljava/io/File;

    .line 146
    .line 147
    const-class v7, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 148
    .line 149
    invoke-virtual {v8, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    invoke-interface {v7}, Lvi/d;->i()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    if-nez v7, :cond_2

    .line 158
    .line 159
    const-string v7, "unknown"

    .line 160
    .line 161
    :cond_2
    invoke-virtual {v7, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-direct {v6, v5, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    const-class v4, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 172
    .line 173
    monitor-enter v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 174
    :try_start_2
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-nez v5, :cond_3

    .line 179
    .line 180
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 181
    .line 182
    .line 183
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 184
    goto :goto_1

    .line 185
    :catchall_0
    move-exception p0

    .line 186
    goto/16 :goto_2

    .line 187
    .line 188
    :cond_3
    :try_start_4
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 189
    .line 190
    const-string v7, "UTF_8"

    .line 191
    .line 192
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-static {v6, v5}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v5
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 199
    :try_start_5
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    if-nez v7, :cond_4

    .line 204
    .line 205
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 206
    .line 207
    .line 208
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 209
    goto :goto_1

    .line 210
    :cond_4
    :try_start_7
    invoke-static {}, Ljb/n;->c()Lcom/google/gson/Gson;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    const-class v8, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 215
    .line 216
    invoke-virtual {v7, v5, v8}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 220
    if-nez v3, :cond_5

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_5
    move-object v2, v3

    .line 224
    :goto_0
    :try_start_8
    monitor-exit v4

    .line 225
    :goto_1
    check-cast v2, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 226
    .line 227
    if-eqz v2, :cond_6

    .line 228
    .line 229
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getStoreVersionCode()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {p0}, Llb/a;->k()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    const-string p0, "1626"

    .line 237
    .line 238
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result p0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    .line 242
    if-nez p0, :cond_6

    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_6
    move v0, v1

    .line 246
    goto :goto_3

    .line 247
    :catch_0
    move-exception p0

    .line 248
    :try_start_9
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 249
    .line 250
    const-string v2, "Failed to parse JSON"

    .line 251
    .line 252
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    invoke-static {v2, p0, v6, v0, v5}, Ljb/n;->d(Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;ZLjava/lang/String;)V

    .line 256
    .line 257
    .line 258
    new-instance v1, Ljava/lang/RuntimeException;

    .line 259
    .line 260
    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-direct {v1, v2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 265
    .line 266
    .line 267
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-virtual {v2, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 272
    .line 273
    .line 274
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->sendUnsentReports()V

    .line 279
    .line 280
    .line 281
    invoke-static {v6}, LE/a;->e(Ljava/io/File;)V

    .line 282
    .line 283
    .line 284
    throw p0

    .line 285
    :catch_1
    move-exception p0

    .line 286
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 287
    .line 288
    const-string v2, "Failed to read preferences file"

    .line 289
    .line 290
    const/16 v3, 0x18

    .line 291
    .line 292
    invoke-static {v1, v2, p0, v6, v3}, Ljb/n;->e(Ljb/n;Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;I)V

    .line 293
    .line 294
    .line 295
    invoke-static {v6}, LE/a;->e(Ljava/io/File;)V

    .line 296
    .line 297
    .line 298
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 299
    :goto_2
    :try_start_a
    monitor-exit v4

    .line 300
    throw p0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2

    .line 301
    :catch_2
    :goto_3
    move v1, v0

    .line 302
    :cond_7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 303
    .line 304
    .line 305
    move-result-object p0

    .line 306
    return-object p0

    .line 307
    :catchall_1
    move-exception p0

    .line 308
    monitor-exit v5

    .line 309
    throw p0

    .line 310
    :pswitch_4
    sget v1, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->d:I

    .line 311
    .line 312
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 315
    .line 316
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    if-eqz v1, :cond_8

    .line 321
    .line 322
    const-string v3, "item_id"

    .line 323
    .line 324
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    if-ne v1, v0, :cond_8

    .line 329
    .line 330
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    if-eqz p0, :cond_9

    .line 335
    .line 336
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    goto :goto_4

    .line 341
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    if-eqz p0, :cond_9

    .line 346
    .line 347
    const-string v0, "adamId"

    .line 348
    .line 349
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    :cond_9
    :goto_4
    new-instance p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$b;

    .line 354
    .line 355
    invoke-direct {p0, v2}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$b;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    return-object p0

    .line 359
    :pswitch_5
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast p0, Ldk/f;

    .line 362
    .line 363
    iget-object v0, p0, Ldk/f;->k:[Ldk/e;

    .line 364
    .line 365
    invoke-static {p0, v0}, LO2/j;->h(Ldk/e;[Ldk/e;)I

    .line 366
    .line 367
    .line 368
    move-result p0

    .line 369
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object p0

    .line 373
    return-object p0

    .line 374
    :pswitch_6
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 375
    .line 376
    check-cast p0, Ljava/lang/IllegalStateException;

    .line 377
    .line 378
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    const-string v0, "loadUserProfileWithHandleSuggestion() failed: "

    .line 383
    .line 384
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    return-object p0

    .line 389
    :pswitch_7
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast p0, Lcom/apple/android/music/utils/s;

    .line 392
    .line 393
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    sget-object v0, Lcom/apple/android/music/utils/s;->f:Ljava/util/List;

    .line 401
    .line 402
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 403
    .line 404
    .line 405
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 406
    .line 407
    .line 408
    sget-object v0, Landroidx/lifecycle/N;->h:Landroidx/lifecycle/N;

    .line 409
    .line 410
    iget-object v0, v0, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 411
    .line 412
    invoke-virtual {v0, p0}, Landroidx/lifecycle/D;->d(Landroidx/lifecycle/B;)V

    .line 413
    .line 414
    .line 415
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 416
    .line 417
    return-object p0

    .line 418
    :pswitch_8
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 419
    .line 420
    check-cast p0, Lcom/apple/android/music/ui/modal/Z;

    .line 421
    .line 422
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/Z;->d:Loi/a;

    .line 423
    .line 424
    if-eqz p0, :cond_a

    .line 425
    .line 426
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 430
    .line 431
    return-object p0

    .line 432
    :pswitch_9
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 433
    .line 434
    check-cast p0, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 435
    .line 436
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 437
    .line 438
    .line 439
    move-result-object p0

    .line 440
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 441
    .line 442
    .line 443
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 444
    .line 445
    return-object p0

    .line 446
    :pswitch_a
    sget v0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->b:I

    .line 447
    .line 448
    new-instance v0, Lic/b;

    .line 449
    .line 450
    new-instance v1, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 451
    .line 452
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 453
    .line 454
    check-cast p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 455
    .line 456
    invoke-direct {v1, p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 457
    .line 458
    .line 459
    invoke-direct {v0, v1}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 460
    .line 461
    .line 462
    return-object v0

    .line 463
    :pswitch_b
    sget-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 464
    .line 465
    new-instance v0, Lea/b;

    .line 466
    .line 467
    new-instance v1, LM0/k;

    .line 468
    .line 469
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 470
    .line 471
    check-cast p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 472
    .line 473
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 474
    .line 475
    .line 476
    move-result-object p0

    .line 477
    const-string v2, "requireContext(...)"

    .line 478
    .line 479
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    invoke-direct {v1, p0}, LM0/k;-><init>(Ljava/lang/Object;)V

    .line 483
    .line 484
    .line 485
    invoke-direct {v0, v1}, Lea/b;-><init>(LM0/k;)V

    .line 486
    .line 487
    .line 488
    return-object v0

    .line 489
    :pswitch_c
    sget v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 490
    .line 491
    invoke-static {}, LF9/o;->t()Z

    .line 492
    .line 493
    .line 494
    move-result v0

    .line 495
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 496
    .line 497
    check-cast p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 498
    .line 499
    if-eqz v0, :cond_b

    .line 500
    .line 501
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->F()V

    .line 502
    .line 503
    .line 504
    goto :goto_5

    .line 505
    :cond_b
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 506
    .line 507
    .line 508
    :goto_5
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->u()V

    .line 509
    .line 510
    .line 511
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 512
    .line 513
    return-object p0

    .line 514
    :pswitch_d
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 515
    .line 516
    check-cast p0, LYb/i;

    .line 517
    .line 518
    invoke-static {p0}, LYb/i;->s1(LYb/i;)Lcom/apple/android/music/common/t0;

    .line 519
    .line 520
    .line 521
    move-result-object p0

    .line 522
    return-object p0

    .line 523
    :pswitch_e
    new-instance v0, LU5/y;

    .line 524
    .line 525
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 526
    .line 527
    check-cast p0, Landroidx/work/impl/WorkDatabase_Impl;

    .line 528
    .line 529
    invoke-direct {v0, p0}, LU5/y;-><init>(Landroidx/room/w;)V

    .line 530
    .line 531
    .line 532
    return-object v0

    .line 533
    :pswitch_f
    iget-object p0, p0, LI/q0;->b:Ljava/lang/Object;

    .line 534
    .line 535
    check-cast p0, LI/n;

    .line 536
    .line 537
    iput-boolean v1, p0, LI/n;->f:Z

    .line 538
    .line 539
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 540
    .line 541
    return-object p0

    .line 542
    nop

    .line 543
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
