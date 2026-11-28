.class public final Lmc/O$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lmc/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "player"

    .line 5
    .line 6
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    move-object/from16 v2, p2

    .line 10
    .line 11
    iget-object v2, v2, Lz3/F$b;->a:Lz3/q;

    .line 12
    .line 13
    iget-object v3, v2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 14
    .line 15
    invoke-virtual {v3}, Landroid/util/SparseBooleanArray;->size()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, ""

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    move-object v7, v4

    .line 23
    move v6, v5

    .line 24
    :goto_0
    if-ge v6, v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2, v6}, Lz3/q;->b(I)I

    .line 27
    .line 28
    .line 29
    move-result v8

    .line 30
    new-instance v9, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v7, ", "

    .line 42
    .line 43
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    add-int/2addr v6, v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    sget-object v3, Lmc/O;->a:Lmc/O;

    .line 53
    .line 54
    iget-object v3, v2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 55
    .line 56
    invoke-virtual {v3}, Landroid/util/SparseBooleanArray;->size()I

    .line 57
    .line 58
    .line 59
    const/16 v3, 0xe

    .line 60
    .line 61
    const/4 v6, 0x5

    .line 62
    const/4 v7, 0x4

    .line 63
    filled-new-array {v6, v7, v1, v3, v5}, [I

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v2, v3}, Lz3/q;->a([I)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_15

    .line 72
    .line 73
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-class v8, Lcom/apple/android/music/widget/ChartsWidgetProvider;

    .line 85
    .line 86
    const-class v9, Lcom/apple/android/music/widget/RecommendationsWidgetProvider;

    .line 87
    .line 88
    const-class v6, Lcom/apple/android/music/widget/AppleMusicWidget;

    .line 89
    .line 90
    const-class v7, Lcom/apple/android/music/widget/RecentlyPlayedWidgetProvider;

    .line 91
    .line 92
    const-class v10, Lcom/apple/android/music/widget/PinsWidgetReceiver;

    .line 93
    .line 94
    const-class v11, Lcom/apple/android/music/widget/RadioWidgetReceiver;

    .line 95
    .line 96
    filled-new-array/range {v6 .. v11}, [Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Ljava/lang/Iterable;

    .line 105
    .line 106
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-eqz v6, :cond_15

    .line 115
    .line 116
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    check-cast v6, Ljava/lang/Class;

    .line 121
    .line 122
    sget-object v7, Lmc/O;->a:Lmc/O;

    .line 123
    .line 124
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    invoke-static {v2, v6}, Lmc/O;->d(Landroid/content/Context;Ljava/lang/Class;)[I

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    const/4 v7, 0x0

    .line 132
    if-eqz v6, :cond_3

    .line 133
    .line 134
    array-length v6, v6

    .line 135
    if-nez v6, :cond_2

    .line 136
    .line 137
    move v6, v1

    .line 138
    goto :goto_1

    .line 139
    :cond_2
    move v6, v5

    .line 140
    :goto_1
    xor-int/2addr v6, v1

    .line 141
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    goto :goto_2

    .line 146
    :cond_3
    move-object v6, v7

    .line 147
    :goto_2
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    if-eqz v6, :cond_1

    .line 154
    .line 155
    invoke-interface {v0}, Lz3/F;->i0()Lz3/y;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    if-eqz v2, :cond_4

    .line 160
    .line 161
    iget-object v3, v2, Lz3/y;->J:Landroid/os/Bundle;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_4
    move-object v3, v7

    .line 165
    :goto_3
    invoke-interface {v0}, Lz3/F;->c()Lz3/w;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    if-eqz v2, :cond_6

    .line 170
    .line 171
    iget-object v8, v2, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 172
    .line 173
    if-eqz v8, :cond_6

    .line 174
    .line 175
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    if-nez v8, :cond_5

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_5
    move-object v4, v8

    .line 183
    :cond_6
    :goto_4
    if-eqz v3, :cond_7

    .line 184
    .line 185
    const-string v8, "android.media.IS_EXPLICIT"

    .line 186
    .line 187
    invoke-virtual {v3, v8}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    move/from16 v16, v8

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_7
    move/from16 v16, v5

    .line 195
    .line 196
    :goto_5
    if-eqz v16, :cond_9

    .line 197
    .line 198
    invoke-static {v4}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    if-eqz v8, :cond_9

    .line 203
    .line 204
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    if-nez v8, :cond_8

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_8
    move-object v10, v8

    .line 212
    goto :goto_7

    .line 213
    :cond_9
    :goto_6
    move-object v10, v4

    .line 214
    :goto_7
    if-eqz v2, :cond_a

    .line 215
    .line 216
    iget-object v4, v2, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 217
    .line 218
    if-eqz v4, :cond_a

    .line 219
    .line 220
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    move-object v11, v4

    .line 225
    goto :goto_8

    .line 226
    :cond_a
    move-object v11, v7

    .line 227
    :goto_8
    if-eqz v6, :cond_b

    .line 228
    .line 229
    iget-object v4, v6, Lz3/w;->a:Ljava/lang/String;

    .line 230
    .line 231
    move-object v13, v4

    .line 232
    goto :goto_9

    .line 233
    :cond_b
    move-object v13, v7

    .line 234
    :goto_9
    if-eqz v3, :cond_c

    .line 235
    .line 236
    const-string v4, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 237
    .line 238
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    move-object v12, v3

    .line 243
    goto :goto_a

    .line 244
    :cond_c
    move-object v12, v7

    .line 245
    :goto_a
    if-eqz v2, :cond_d

    .line 246
    .line 247
    iget-object v2, v2, Lz3/y;->n:Landroid/net/Uri;

    .line 248
    .line 249
    if-eqz v2, :cond_d

    .line 250
    .line 251
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    move-object v14, v2

    .line 256
    goto :goto_b

    .line 257
    :cond_d
    move-object v14, v7

    .line 258
    :goto_b
    invoke-interface {v0}, Lz3/F;->getPlaybackState()I

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    invoke-interface {v0}, Lz3/F;->getPlayWhenReady()Z

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    const/4 v4, 0x3

    .line 267
    if-eqz v3, :cond_f

    .line 268
    .line 269
    const/4 v3, 0x2

    .line 270
    if-eq v2, v3, :cond_e

    .line 271
    .line 272
    if-ne v2, v4, :cond_f

    .line 273
    .line 274
    :cond_e
    move v15, v1

    .line 275
    goto :goto_c

    .line 276
    :cond_f
    move v15, v5

    .line 277
    :goto_c
    invoke-static {v6}, Lmc/O;->h(Lz3/w;)Lmc/O$c;

    .line 278
    .line 279
    .line 280
    move-result-object v17

    .line 281
    invoke-interface {v0}, Lz3/F;->B()Z

    .line 282
    .line 283
    .line 284
    move-result v18

    .line 285
    const/4 v2, 0x6

    .line 286
    invoke-interface {v0, v2}, Lz3/F;->h(I)Z

    .line 287
    .line 288
    .line 289
    move-result v19

    .line 290
    invoke-interface {v0}, Lz3/F;->f()I

    .line 291
    .line 292
    .line 293
    move-result v20

    .line 294
    new-instance v9, Lmc/O$d;

    .line 295
    .line 296
    const/16 v21, 0x1e0

    .line 297
    .line 298
    invoke-direct/range {v9 .. v21}, Lmc/O$d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmc/O$c;ZZII)V

    .line 299
    .line 300
    .line 301
    iget-object v0, v9, Lmc/O$d;->a:Ljava/lang/String;

    .line 302
    .line 303
    sget-object v2, Lmc/O;->k:LQj/l0;

    .line 304
    .line 305
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 306
    .line 307
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    check-cast v2, Lmc/O$d;

    .line 312
    .line 313
    iget-object v3, v2, Lmc/O$d;->d:Ljava/lang/String;

    .line 314
    .line 315
    iget-object v8, v9, Lmc/O$d;->d:Ljava/lang/String;

    .line 316
    .line 317
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    iget-object v8, v2, Lmc/O$d;->a:Ljava/lang/String;

    .line 322
    .line 323
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v8

    .line 327
    if-nez v8, :cond_10

    .line 328
    .line 329
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-nez v0, :cond_10

    .line 334
    .line 335
    move v0, v1

    .line 336
    goto :goto_d

    .line 337
    :cond_10
    move v0, v5

    .line 338
    :goto_d
    iget-object v8, v9, Lmc/O$d;->e:Ljava/lang/String;

    .line 339
    .line 340
    iget-object v10, v2, Lmc/O$d;->e:Ljava/lang/String;

    .line 341
    .line 342
    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v8

    .line 346
    iget-boolean v10, v9, Lmc/O$d;->i:Z

    .line 347
    .line 348
    iget-boolean v11, v2, Lmc/O$d;->i:Z

    .line 349
    .line 350
    if-eq v11, v10, :cond_11

    .line 351
    .line 352
    move v10, v1

    .line 353
    goto :goto_e

    .line 354
    :cond_11
    move v10, v5

    .line 355
    :goto_e
    iget v11, v9, Lmc/O$d;->n:I

    .line 356
    .line 357
    iget v2, v2, Lmc/O$d;->n:I

    .line 358
    .line 359
    if-eq v2, v11, :cond_12

    .line 360
    .line 361
    goto :goto_f

    .line 362
    :cond_12
    move v1, v5

    .line 363
    :goto_f
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 364
    .line 365
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    if-eqz v3, :cond_13

    .line 370
    .line 371
    if-nez v0, :cond_13

    .line 372
    .line 373
    if-eqz v8, :cond_13

    .line 374
    .line 375
    if-nez v10, :cond_13

    .line 376
    .line 377
    if-eqz v1, :cond_15

    .line 378
    .line 379
    :cond_13
    sput-object v6, Lmc/O;->q:Lz3/w;

    .line 380
    .line 381
    sget-object v0, Lmc/O;->g:LNj/J0;

    .line 382
    .line 383
    if-eqz v0, :cond_14

    .line 384
    .line 385
    invoke-virtual {v0, v7}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 386
    .line 387
    .line 388
    :cond_14
    sget-object v0, Lmc/O;->f:LUj/d;

    .line 389
    .line 390
    new-instance v1, Lmc/S;

    .line 391
    .line 392
    invoke-direct {v1, v9, v2, v7}, Lmc/S;-><init>(Lmc/O$d;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 393
    .line 394
    .line 395
    invoke-static {v0, v7, v7, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    sput-object v0, Lmc/O;->g:LNj/J0;

    .line 400
    .line 401
    :cond_15
    return-void
.end method
