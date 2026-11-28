.class public final Lׅ/ai;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:Lׅ/ph1;

.field public final synthetic B:Lׅ/ae1;

.field public final synthetic H:Landroid/os/Bundle;

.field public final synthetic K:I

.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic x:I

.field public final synthetic y:Lׅ/fq0;

.field public final synthetic Р:Lcom/maxmpz/audioplayer/data/external/BrowserService;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/data/external/BrowserService;Lׅ/ae1;Lׅ/ph1;Landroid/net/Uri;ILׅ/fq0;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ai;->Р:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ai;->B:Lׅ/ae1;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/ai;->A:Lׅ/ph1;

    .line 6
    .line 7
    iput-object p4, p0, Lׅ/ai;->X:Landroid/net/Uri;

    .line 8
    .line 9
    iput p5, p0, Lׅ/ai;->x:I

    .line 10
    .line 11
    iput-object p6, p0, Lׅ/ai;->y:Lׅ/fq0;

    .line 12
    .line 13
    iput p7, p0, Lׅ/ai;->K:I

    .line 14
    .line 15
    iput-object p8, p0, Lׅ/ai;->H:Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ai;->B:Lׅ/ae1;

    .line 4
    .line 5
    check-cast v1, Lׅ/rg1;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/ai;->H:Landroid/os/Bundle;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    const-string v5, "android.service.media.extra.SUGGESTED"

    .line 13
    .line 14
    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    :goto_0
    new-instance v11, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v5, v0, Lׅ/ai;->Р:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 29
    .line 30
    iget-object v7, v0, Lׅ/ai;->X:Landroid/net/Uri;

    .line 31
    .line 32
    iget v14, v0, Lׅ/ai;->K:I

    .line 33
    .line 34
    const/4 v15, 0x2

    .line 35
    if-ne v14, v15, :cond_1

    .line 36
    .line 37
    iput-object v7, v5, Lcom/maxmpz/audioplayer/data/external/BrowserService;->d:Landroid/net/Uri;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :goto_1
    const/4 v2, 0x1

    .line 45
    :goto_2
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v16

    .line 49
    new-instance v8, Lׅ/s12;

    .line 50
    .line 51
    const/4 v6, 0x3

    .line 52
    invoke-direct {v8, v6}, Lׅ/s12;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v17

    .line 59
    instance-of v6, v1, Lׅ/se1;

    .line 60
    .line 61
    const/4 v9, -0x1

    .line 62
    const/4 v10, -0x1

    .line 63
    iget v9, v0, Lׅ/ai;->x:I

    .line 64
    .line 65
    const-string v12, "lim"

    .line 66
    .line 67
    const-string v13, ""

    .line 68
    .line 69
    const/16 v18, 0x9c4

    .line 70
    .line 71
    const/4 v15, 0x0

    .line 72
    const-wide/16 v20, 0x0

    .line 73
    .line 74
    if-nez v6, :cond_3

    .line 75
    .line 76
    instance-of v6, v1, Lׅ/te1;

    .line 77
    .line 78
    if-eqz v6, :cond_4

    .line 79
    .line 80
    :cond_3
    move-object v1, v12

    .line 81
    move-object v3, v13

    .line 82
    goto/16 :goto_a

    .line 83
    .line 84
    :cond_4
    instance-of v6, v1, Lׅ/ie1;

    .line 85
    .line 86
    if-eqz v6, :cond_6

    .line 87
    .line 88
    if-eqz v2, :cond_5

    .line 89
    .line 90
    sget-object v2, Lׅ/p20;->s1:Lׅ/mt1;

    .line 91
    .line 92
    iget-boolean v10, v2, Lׅ/hh;->А:Z

    .line 93
    .line 94
    move-object v2, v12

    .line 95
    const/4 v12, 0x0

    .line 96
    move-object v6, v13

    .line 97
    const/4 v13, 0x0

    .line 98
    move-object/from16 v20, v6

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    move-object/from16 v3, v20

    .line 102
    .line 103
    invoke-virtual/range {v5 .. v13}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/s12;IZLjava/util/ArrayList;IZ)V

    .line 104
    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_5
    move-object v2, v12

    .line 108
    move-object v3, v13

    .line 109
    :goto_3
    move-object v9, v7

    .line 110
    move-object v7, v1

    .line 111
    move-object v1, v2

    .line 112
    move-object v2, v9

    .line 113
    move-object v9, v8

    .line 114
    move-object/from16 v8, v16

    .line 115
    .line 116
    move-object/from16 v10, v17

    .line 117
    .line 118
    const/4 v12, 0x2

    .line 119
    const/16 v17, 0x1

    .line 120
    .line 121
    goto/16 :goto_e

    .line 122
    .line 123
    :cond_6
    move-object v6, v12

    .line 124
    move-object v3, v13

    .line 125
    instance-of v12, v1, Lׅ/qf1;

    .line 126
    .line 127
    if-eqz v12, :cond_c

    .line 128
    .line 129
    iget-object v12, v0, Lׅ/ai;->A:Lׅ/ph1;

    .line 130
    .line 131
    instance-of v13, v12, Lׅ/th1;

    .line 132
    .line 133
    if-eqz v13, :cond_b

    .line 134
    .line 135
    invoke-interface {v1, v7}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v23

    .line 139
    instance-of v12, v1, Lׅ/kf1;

    .line 140
    .line 141
    if-eqz v12, :cond_7

    .line 142
    .line 143
    invoke-interface {v1, v7}, Lׅ/rg1;->х(Landroid/net/Uri;)J

    .line 144
    .line 145
    .line 146
    move-result-wide v20

    .line 147
    :cond_7
    move-wide/from16 v25, v20

    .line 148
    .line 149
    instance-of v7, v1, Lׅ/pf1;

    .line 150
    .line 151
    if-eqz v7, :cond_9

    .line 152
    .line 153
    move-object v7, v1

    .line 154
    check-cast v7, Lׅ/pf1;

    .line 155
    .line 156
    invoke-interface {v7}, Lׅ/pf1;->А()Lׅ/kf1;

    .line 157
    .line 158
    .line 159
    move-result-object v16

    .line 160
    move-object/from16 v22, v1

    .line 161
    .line 162
    check-cast v22, Lׅ/qf1;

    .line 163
    .line 164
    const-wide/16 v25, 0x0

    .line 165
    .line 166
    const/16 v27, -0x1

    .line 167
    .line 168
    invoke-interface/range {v22 .. v27}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    move-wide/from16 v12, v23

    .line 173
    .line 174
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-interface {v7, v10, v12, v13}, Lׅ/pf1;->a(IJ)Landroid/net/Uri$Builder;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    invoke-virtual {v10}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    invoke-virtual {v10}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v17

    .line 190
    invoke-interface {v7}, Lׅ/pf1;->А()Lׅ/kf1;

    .line 191
    .line 192
    .line 193
    move-result-object v19

    .line 194
    if-eqz v2, :cond_8

    .line 195
    .line 196
    sget-object v2, Lׅ/p20;->s1:Lׅ/mt1;

    .line 197
    .line 198
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 199
    .line 200
    const/4 v12, 0x0

    .line 201
    const/4 v13, 0x0

    .line 202
    move-object v7, v6

    .line 203
    const/4 v6, 0x0

    .line 204
    move-object/from16 v28, v10

    .line 205
    .line 206
    move v10, v2

    .line 207
    move-object v2, v7

    .line 208
    move-object/from16 v7, v28

    .line 209
    .line 210
    invoke-virtual/range {v5 .. v13}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/s12;IZLjava/util/ArrayList;IZ)V

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_8
    move-object v2, v6

    .line 215
    move-object v7, v10

    .line 216
    :goto_4
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-virtual {v5, v1}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->Н(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    iput-object v1, v8, Lׅ/s12;->A:Ljava/lang/Object;

    .line 225
    .line 226
    invoke-interface/range {v16 .. v16}, Lׅ/kf1;->T()I

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    invoke-virtual {v5, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    iput-object v1, v8, Lׅ/s12;->X:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v15, v8, Lׅ/s12;->x:Ljava/lang/Object;

    .line 237
    .line 238
    iput-object v15, v8, Lׅ/s12;->y:Ljava/lang/Object;

    .line 239
    .line 240
    new-instance v1, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 241
    .line 242
    invoke-virtual {v8}, Lׅ/s12;->В()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    invoke-direct {v1, v6, v4}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-object/from16 v1, v19

    .line 253
    .line 254
    const/4 v6, 0x0

    .line 255
    const/16 v19, 0x1

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_9
    move-wide/from16 v12, v23

    .line 259
    .line 260
    move-object/from16 v22, v1

    .line 261
    .line 262
    check-cast v22, Lׅ/qf1;

    .line 263
    .line 264
    const/16 v27, -0x1

    .line 265
    .line 266
    invoke-interface/range {v22 .. v27}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 271
    .line 272
    .line 273
    move-result-object v7

    .line 274
    invoke-virtual {v7}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-interface/range {v22 .. v22}, Lׅ/qf1;->О()Lׅ/rg1;

    .line 279
    .line 280
    .line 281
    move-result-object v16

    .line 282
    if-eqz v2, :cond_a

    .line 283
    .line 284
    sget-object v2, Lׅ/p20;->s1:Lׅ/mt1;

    .line 285
    .line 286
    iget-boolean v10, v2, Lׅ/hh;->А:Z

    .line 287
    .line 288
    const/4 v12, 0x0

    .line 289
    const/4 v13, 0x0

    .line 290
    move-object v2, v6

    .line 291
    const/4 v6, 0x0

    .line 292
    invoke-virtual/range {v5 .. v13}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/s12;IZLjava/util/ArrayList;IZ)V

    .line 293
    .line 294
    .line 295
    goto :goto_5

    .line 296
    :cond_a
    move-object v2, v6

    .line 297
    :goto_5
    move-object/from16 v17, v1

    .line 298
    .line 299
    move-object/from16 v1, v16

    .line 300
    .line 301
    const/4 v6, 0x1

    .line 302
    const/16 v19, 0x2

    .line 303
    .line 304
    :goto_6
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 305
    .line 306
    .line 307
    move-result-object v16

    .line 308
    move-object v9, v7

    .line 309
    move-object v7, v1

    .line 310
    move-object v1, v2

    .line 311
    move-object v2, v9

    .line 312
    move-object v9, v8

    .line 313
    move-object/from16 v8, v16

    .line 314
    .line 315
    move-object/from16 v10, v17

    .line 316
    .line 317
    move/from16 v12, v19

    .line 318
    .line 319
    move/from16 v17, v6

    .line 320
    .line 321
    goto/16 :goto_e

    .line 322
    .line 323
    :cond_b
    instance-of v10, v12, Lׅ/qh1;

    .line 324
    .line 325
    if-eqz v10, :cond_d

    .line 326
    .line 327
    :cond_c
    move-object v2, v6

    .line 328
    goto :goto_9

    .line 329
    :cond_d
    if-eqz v2, :cond_e

    .line 330
    .line 331
    sget-object v2, Lׅ/p20;->s1:Lׅ/mt1;

    .line 332
    .line 333
    iget-boolean v10, v2, Lׅ/hh;->А:Z

    .line 334
    .line 335
    const/4 v12, 0x0

    .line 336
    const/4 v13, 0x1

    .line 337
    move-object v2, v6

    .line 338
    const/4 v6, 0x0

    .line 339
    invoke-virtual/range {v5 .. v13}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/s12;IZLjava/util/ArrayList;IZ)V

    .line 340
    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_e
    move-object v2, v6

    .line 344
    :goto_7
    move-object v9, v7

    .line 345
    move-object v7, v1

    .line 346
    move-object v1, v2

    .line 347
    move-object v2, v9

    .line 348
    move-object v9, v8

    .line 349
    move-object/from16 v8, v16

    .line 350
    .line 351
    move-object/from16 v10, v17

    .line 352
    .line 353
    const/4 v12, 0x1

    .line 354
    :goto_8
    const/16 v17, 0x0

    .line 355
    .line 356
    goto/16 :goto_e

    .line 357
    .line 358
    :goto_9
    move-object v9, v7

    .line 359
    move-object v7, v1

    .line 360
    move-object v1, v2

    .line 361
    move-object v2, v9

    .line 362
    move-object v9, v8

    .line 363
    move-object/from16 v8, v16

    .line 364
    .line 365
    move-object/from16 v10, v17

    .line 366
    .line 367
    const/4 v12, 0x0

    .line 368
    goto :goto_8

    .line 369
    :goto_a
    invoke-static {v4, v7}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v6

    .line 373
    cmp-long v12, v6, v20

    .line 374
    .line 375
    if-nez v12, :cond_f

    .line 376
    .line 377
    sget-object v12, Lׅ/a20;->h:Lׅ/di0;

    .line 378
    .line 379
    iget-wide v12, v12, Lׅ/gn0;->B:J

    .line 380
    .line 381
    cmp-long v17, v12, v20

    .line 382
    .line 383
    if-eqz v17, :cond_f

    .line 384
    .line 385
    move-wide v6, v12

    .line 386
    :cond_f
    iget-object v12, v5, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 387
    .line 388
    invoke-virtual {v12}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 389
    .line 390
    .line 391
    move-result-object v12

    .line 392
    invoke-virtual {v12, v10, v6, v7}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 393
    .line 394
    .line 395
    move-result-object v10

    .line 396
    const-string v13, "subfolders"

    .line 397
    .line 398
    invoke-virtual {v10, v13}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 399
    .line 400
    .line 401
    move-result-object v10

    .line 402
    invoke-virtual {v10, v3}, Landroid/net/Uri$Builder;->encodedQuery(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 403
    .line 404
    .line 405
    move-result-object v10

    .line 406
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v13

    .line 410
    invoke-virtual {v10, v1, v13}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 411
    .line 412
    .line 413
    move-result-object v10

    .line 414
    invoke-virtual {v10}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 415
    .line 416
    .line 417
    move-result-object v10

    .line 418
    sget-object v13, Lׅ/p20;->s1:Lׅ/mt1;

    .line 419
    .line 420
    iget-boolean v4, v13, Lׅ/hh;->А:Z

    .line 421
    .line 422
    if-eqz v4, :cond_10

    .line 423
    .line 424
    const/4 v4, 0x0

    .line 425
    invoke-static {v12, v4}, Lׅ/th;->х(Lׅ/rg1;Z)Landroid/net/Uri$Builder;

    .line 426
    .line 427
    .line 428
    move-result-object v22

    .line 429
    if-eqz v22, :cond_10

    .line 430
    .line 431
    invoke-virtual/range {v22 .. v22}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    goto :goto_b

    .line 436
    :cond_10
    move-object v4, v15

    .line 437
    :goto_b
    if-eqz v2, :cond_11

    .line 438
    .line 439
    iget-boolean v2, v13, Lׅ/hh;->А:Z

    .line 440
    .line 441
    move-object v13, v12

    .line 442
    const/4 v12, 0x0

    .line 443
    move-object/from16 v22, v13

    .line 444
    .line 445
    const/4 v13, 0x0

    .line 446
    move-wide/from16 v23, v6

    .line 447
    .line 448
    const/4 v6, 0x0

    .line 449
    move-object v7, v10

    .line 450
    move v10, v2

    .line 451
    invoke-virtual/range {v5 .. v13}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->X(Landroid/graphics/Canvas;Landroid/net/Uri;Lׅ/s12;IZLjava/util/ArrayList;IZ)V

    .line 452
    .line 453
    .line 454
    move-object v6, v7

    .line 455
    goto :goto_c

    .line 456
    :cond_11
    move-wide/from16 v23, v6

    .line 457
    .line 458
    move-object v6, v10

    .line 459
    move-object/from16 v22, v12

    .line 460
    .line 461
    :goto_c
    const/4 v12, 0x1

    .line 462
    const-string v10, "folders_hier"

    .line 463
    .line 464
    move-object v9, v8

    .line 465
    move-object v13, v11

    .line 466
    move-object/from16 v8, v16

    .line 467
    .line 468
    move-object/from16 v7, v22

    .line 469
    .line 470
    move-object v11, v4

    .line 471
    invoke-virtual/range {v5 .. v14}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->y(Landroid/net/Uri;Lׅ/rg1;Landroid/net/Uri$Builder;Lׅ/s12;Ljava/lang/String;Landroid/net/Uri;ILjava/util/ArrayList;I)V

    .line 472
    .line 473
    .line 474
    move-object v11, v13

    .line 475
    cmp-long v2, v23, v20

    .line 476
    .line 477
    if-eqz v2, :cond_12

    .line 478
    .line 479
    iget-object v2, v5, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 480
    .line 481
    invoke-virtual {v2}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 482
    .line 483
    .line 484
    move-result-object v22

    .line 485
    const-wide/16 v25, 0x0

    .line 486
    .line 487
    const/16 v27, -0x1

    .line 488
    .line 489
    invoke-virtual/range {v22 .. v27}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    invoke-virtual {v2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v4

    .line 501
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 502
    .line 503
    .line 504
    move-result-object v16

    .line 505
    iget-object v6, v5, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 506
    .line 507
    invoke-virtual {v6}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 508
    .line 509
    .line 510
    move-result-object v6

    .line 511
    invoke-virtual {v6}, Lׅ/se1;->d1()Lׅ/te1;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    move-object v7, v2

    .line 516
    move-object v10, v4

    .line 517
    const/4 v4, 0x1

    .line 518
    const/16 v19, 0x2

    .line 519
    .line 520
    goto :goto_d

    .line 521
    :cond_12
    move-object v7, v6

    .line 522
    move-object/from16 v16, v8

    .line 523
    .line 524
    move-object/from16 v6, v22

    .line 525
    .line 526
    const/4 v4, 0x0

    .line 527
    const/16 v19, 0x0

    .line 528
    .line 529
    :goto_d
    move-object v2, v7

    .line 530
    move-object/from16 v8, v16

    .line 531
    .line 532
    move/from16 v12, v19

    .line 533
    .line 534
    const/16 v17, 0x1

    .line 535
    .line 536
    move-object v7, v6

    .line 537
    :goto_e
    if-eqz v4, :cond_15

    .line 538
    .line 539
    if-eqz v17, :cond_13

    .line 540
    .line 541
    sget-object v4, Lׅ/p20;->t1:Lׅ/mt1;

    .line 542
    .line 543
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 544
    .line 545
    goto :goto_f

    .line 546
    :cond_13
    sget-object v4, Lׅ/p20;->s1:Lׅ/mt1;

    .line 547
    .line 548
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 549
    .line 550
    :goto_f
    if-eqz v4, :cond_14

    .line 551
    .line 552
    const/4 v4, 0x0

    .line 553
    invoke-static {v7, v4}, Lׅ/th;->х(Lׅ/rg1;Z)Landroid/net/Uri$Builder;

    .line 554
    .line 555
    .line 556
    move-result-object v4

    .line 557
    if-eqz v4, :cond_14

    .line 558
    .line 559
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 560
    .line 561
    .line 562
    move-result-object v15

    .line 563
    :cond_14
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    invoke-virtual {v2, v3}, Landroid/net/Uri$Builder;->encodedQuery(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 568
    .line 569
    .line 570
    move-result-object v2

    .line 571
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v3

    .line 575
    invoke-virtual {v2, v1, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 576
    .line 577
    .line 578
    move-result-object v1

    .line 579
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 580
    .line 581
    .line 582
    move-result-object v6

    .line 583
    move-object v13, v11

    .line 584
    move-object v11, v15

    .line 585
    invoke-virtual/range {v5 .. v14}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->y(Landroid/net/Uri;Lׅ/rg1;Landroid/net/Uri$Builder;Lׅ/s12;Ljava/lang/String;Landroid/net/Uri;ILjava/util/ArrayList;I)V

    .line 586
    .line 587
    .line 588
    move-object v11, v13

    .line 589
    :cond_15
    iget-object v1, v5, Lcom/maxmpz/audioplayer/data/external/BrowserService;->a:Landroid/os/Handler;

    .line 590
    .line 591
    new-instance v2, Lׅ/wh;

    .line 592
    .line 593
    const/4 v3, 0x1

    .line 594
    iget-object v4, v0, Lׅ/ai;->y:Lׅ/fq0;

    .line 595
    .line 596
    invoke-direct {v2, v4, v11, v3}, Lׅ/wh;-><init>(Lׅ/fq0;Ljava/util/ArrayList;I)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 600
    .line 601
    .line 602
    return-void
.end method
