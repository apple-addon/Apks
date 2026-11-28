.class public final Lcom/apple/android/music/player2/V;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic b:LH/U;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:J

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Loi/a;

.field public final synthetic x:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;LH/U;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/V;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player2/V;->b:LH/U;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player2/V;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p4, p0, Lcom/apple/android/music/player2/V;->d:J

    .line 8
    .line 9
    iput-object p6, p0, Lcom/apple/android/music/player2/V;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-wide p7, p0, Lcom/apple/android/music/player2/V;->f:J

    .line 12
    .line 13
    iput-object p9, p0, Lcom/apple/android/music/player2/V;->g:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p10, p0, Lcom/apple/android/music/player2/V;->h:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p11, p0, Lcom/apple/android/music/player2/V;->j:Loi/a;

    .line 18
    .line 19
    iput-object p12, p0, Lcom/apple/android/music/player2/V;->k:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p13, p0, Lcom/apple/android/music/player2/V;->l:Loi/a;

    .line 22
    .line 23
    iput-object p14, p0, Lcom/apple/android/music/player2/V;->x:Lz0/t0;

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    check-cast v6, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v9, 0x3

    .line 16
    and-int/2addr v1, v9

    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_8

    .line 31
    .line 32
    :cond_1
    :goto_0
    const v1, 0x5d25f14c

    .line 33
    .line 34
    .line 35
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 36
    .line 37
    .line 38
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 39
    .line 40
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lbc/l;

    .line 45
    .line 46
    iget v11, v1, Lbc/l;->g:F

    .line 47
    .line 48
    const v1, -0x78ddcae1

    .line 49
    .line 50
    .line 51
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    iget-object v10, v0, Lcom/apple/android/music/player2/V;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 55
    .line 56
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getDisableScrubbing()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 61
    .line 62
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 63
    .line 64
    iget-object v14, v0, Lcom/apple/android/music/player2/V;->b:LH/U;

    .line 65
    .line 66
    const/4 v15, 0x0

    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    iget-object v1, v0, Lcom/apple/android/music/player2/V;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v15, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v15, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-interface {v14, v1, v2, v3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v16

    .line 87
    const v1, -0x78dd9879

    .line 88
    .line 89
    .line 90
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v6, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-nez v1, :cond_2

    .line 102
    .line 103
    if-ne v2, v12, :cond_3

    .line 104
    .line 105
    :cond_2
    new-instance v2, Lcom/apple/android/music/player2/P;

    .line 106
    .line 107
    invoke-direct {v2, v10}, Lcom/apple/android/music/player2/P;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    move-object/from16 v17, v2

    .line 114
    .line 115
    check-cast v17, Loi/a;

    .line 116
    .line 117
    invoke-interface {v6}, Lz0/n;->J()V

    .line 118
    .line 119
    .line 120
    sget v1, Lcom/apple/android/music/player2/H;->a:F

    .line 121
    .line 122
    sget v2, Lcom/apple/android/music/player2/p0;->a:F

    .line 123
    .line 124
    sget v1, Lcom/apple/android/music/player2/p0;->b:F

    .line 125
    .line 126
    move-object v7, v6

    .line 127
    const-wide/16 v5, 0x0

    .line 128
    .line 129
    const/16 v8, 0x38

    .line 130
    .line 131
    iget-wide v3, v0, Lcom/apple/android/music/player2/V;->d:J

    .line 132
    .line 133
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    move-object v6, v7

    .line 138
    const/16 v7, 0x30

    .line 139
    .line 140
    const/16 v8, 0x30

    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    const/4 v5, 0x0

    .line 144
    move-object/from16 v1, v16

    .line 145
    .line 146
    move-object/from16 v3, v17

    .line 147
    .line 148
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/D0;->a(LO0/i;ZLoi/a;Lcom/apple/android/music/player2/H$a;ZLz0/n;II)V

    .line 149
    .line 150
    .line 151
    :cond_4
    invoke-interface {v6}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayed()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    const/16 v16, 0x1

    .line 159
    .line 160
    if-eqz v1, :cond_5

    .line 161
    .line 162
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressed()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-nez v1, :cond_5

    .line 167
    .line 168
    move/from16 v17, v16

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_5
    const/4 v1, 0x0

    .line 172
    move/from16 v17, v1

    .line 173
    .line 174
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/player2/V;->e:Ljava/lang/String;

    .line 175
    .line 176
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-static {v15, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-static {v15, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-interface {v14, v1, v2, v3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 189
    .line 190
    .line 191
    move-result-object v18

    .line 192
    sget v1, Lcom/apple/android/music/player2/H;->a:F

    .line 193
    .line 194
    sget v2, Lcom/apple/android/music/player2/p0;->c:F

    .line 195
    .line 196
    if-eqz v17, :cond_6

    .line 197
    .line 198
    sget v1, Lcom/apple/android/music/player2/p0;->d:F

    .line 199
    .line 200
    :goto_2
    move-object v7, v6

    .line 201
    goto :goto_3

    .line 202
    :cond_6
    sget v1, Lcom/apple/android/music/player2/p0;->e:F

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :goto_3
    iget-wide v5, v0, Lcom/apple/android/music/player2/V;->f:J

    .line 206
    .line 207
    const/16 v8, 0x30

    .line 208
    .line 209
    iget-wide v3, v0, Lcom/apple/android/music/player2/V;->d:J

    .line 210
    .line 211
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    move-object v6, v7

    .line 216
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressed()Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    xor-int/lit8 v5, v1, 0x1

    .line 221
    .line 222
    const v1, -0x78dc79f1

    .line 223
    .line 224
    .line 225
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v6, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    if-nez v1, :cond_7

    .line 237
    .line 238
    if-ne v2, v12, :cond_8

    .line 239
    .line 240
    :cond_7
    new-instance v2, Lcom/apple/android/music/player2/Q;

    .line 241
    .line 242
    invoke-direct {v2, v10}, Lcom/apple/android/music/player2/Q;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 243
    .line 244
    .line 245
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    :cond_8
    move-object v4, v2

    .line 249
    check-cast v4, Loi/a;

    .line 250
    .line 251
    invoke-interface {v6}, Lz0/n;->J()V

    .line 252
    .line 253
    .line 254
    const/4 v7, 0x0

    .line 255
    move/from16 v2, v17

    .line 256
    .line 257
    move-object/from16 v1, v18

    .line 258
    .line 259
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/player2/B;->a(LO0/i;ZLcom/apple/android/music/player2/H$a;Loi/a;ZLz0/n;I)V

    .line 260
    .line 261
    .line 262
    const v1, -0x78dc23da

    .line 263
    .line 264
    .line 265
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getDisableScrubbing()Z

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-nez v1, :cond_b

    .line 273
    .line 274
    iget-object v1, v0, Lcom/apple/android/music/player2/V;->g:Ljava/lang/String;

    .line 275
    .line 276
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-static {v15, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    invoke-static {v15, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    invoke-interface {v14, v1, v2, v3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 289
    .line 290
    .line 291
    move-result-object v16

    .line 292
    const v1, -0x78dbec15

    .line 293
    .line 294
    .line 295
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v6, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    if-nez v1, :cond_9

    .line 307
    .line 308
    if-ne v2, v12, :cond_a

    .line 309
    .line 310
    :cond_9
    new-instance v2, Lcom/apple/android/music/player2/S;

    .line 311
    .line 312
    invoke-direct {v2, v10}, Lcom/apple/android/music/player2/S;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_a
    move-object v10, v2

    .line 319
    check-cast v10, Loi/a;

    .line 320
    .line 321
    invoke-interface {v6}, Lz0/n;->J()V

    .line 322
    .line 323
    .line 324
    sget v2, Lcom/apple/android/music/player2/p0;->a:F

    .line 325
    .line 326
    sget v1, Lcom/apple/android/music/player2/p0;->b:F

    .line 327
    .line 328
    move-object v7, v6

    .line 329
    iget-wide v5, v0, Lcom/apple/android/music/player2/V;->f:J

    .line 330
    .line 331
    const/16 v8, 0x30

    .line 332
    .line 333
    iget-wide v3, v0, Lcom/apple/android/music/player2/V;->d:J

    .line 334
    .line 335
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    move-object v6, v7

    .line 340
    const/16 v7, 0x6030

    .line 341
    .line 342
    const/16 v8, 0x20

    .line 343
    .line 344
    const/4 v2, 0x1

    .line 345
    const/4 v5, 0x1

    .line 346
    move-object v3, v10

    .line 347
    move-object/from16 v1, v16

    .line 348
    .line 349
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/D0;->a(LO0/i;ZLoi/a;Lcom/apple/android/music/player2/H$a;ZLz0/n;II)V

    .line 350
    .line 351
    .line 352
    :cond_b
    invoke-interface {v6}, Lz0/n;->J()V

    .line 353
    .line 354
    .line 355
    iget-object v1, v0, Lcom/apple/android/music/player2/V;->h:Ljava/lang/String;

    .line 356
    .line 357
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    move v12, v11

    .line 362
    const/4 v11, 0x0

    .line 363
    move-object v1, v15

    .line 364
    const/4 v15, 0x1

    .line 365
    move-object v2, v13

    .line 366
    move v13, v12

    .line 367
    move-object v3, v14

    .line 368
    move v14, v12

    .line 369
    move-object v7, v2

    .line 370
    move-object v8, v3

    .line 371
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    iget-object v10, v0, Lcom/apple/android/music/player2/V;->x:Lz0/t0;

    .line 376
    .line 377
    invoke-static {v10}, Lcom/apple/android/music/player2/Y;->b(Lz0/t0;)Z

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    if-eqz v3, :cond_c

    .line 382
    .line 383
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    goto :goto_4

    .line 388
    :cond_c
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    invoke-static {v1, v9}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    invoke-virtual {v3, v4}, LH/M0;->b(LH/M0;)LH/N0;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    :goto_4
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    check-cast v4, Ljava/lang/Boolean;

    .line 405
    .line 406
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 407
    .line 408
    .line 409
    move-result v4

    .line 410
    if-eqz v4, :cond_d

    .line 411
    .line 412
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 413
    .line 414
    .line 415
    move-result-object v4

    .line 416
    goto :goto_5

    .line 417
    :cond_d
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    invoke-static {v1, v9}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-virtual {v4, v5}, LH/O0;->b(LH/O0;)LH/P0;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    :goto_5
    invoke-interface {v8, v2, v3, v4}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    iget-object v5, v0, Lcom/apple/android/music/player2/V;->j:Loi/a;

    .line 434
    .line 435
    move-object v2, v1

    .line 436
    const/4 v1, 0x0

    .line 437
    move-object v11, v2

    .line 438
    iget-wide v2, v0, Lcom/apple/android/music/player2/V;->d:J

    .line 439
    .line 440
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player2/J;->a(IJLO0/i;Loi/a;Lz0/n;)V

    .line 441
    .line 442
    .line 443
    iget-object v1, v0, Lcom/apple/android/music/player2/V;->k:Ljava/lang/String;

    .line 444
    .line 445
    invoke-static {v7, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    const/4 v13, 0x0

    .line 450
    const/4 v15, 0x4

    .line 451
    move-object v2, v11

    .line 452
    move v11, v12

    .line 453
    move v14, v11

    .line 454
    move-object/from16 v19, v10

    .line 455
    .line 456
    move-object v10, v1

    .line 457
    move-object v1, v2

    .line 458
    move-object/from16 v2, v19

    .line 459
    .line 460
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    check-cast v4, Ljava/lang/Boolean;

    .line 469
    .line 470
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 471
    .line 472
    .line 473
    move-result v4

    .line 474
    if-eqz v4, :cond_e

    .line 475
    .line 476
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    goto :goto_6

    .line 481
    :cond_e
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    invoke-static {v1, v9}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    invoke-virtual {v4, v5}, LH/M0;->b(LH/M0;)LH/N0;

    .line 490
    .line 491
    .line 492
    move-result-object v4

    .line 493
    :goto_6
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    check-cast v2, Ljava/lang/Boolean;

    .line 498
    .line 499
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    if-eqz v2, :cond_f

    .line 504
    .line 505
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    goto :goto_7

    .line 510
    :cond_f
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    invoke-static {v1, v9}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    invoke-virtual {v2, v1}, LH/O0;->b(LH/O0;)LH/P0;

    .line 519
    .line 520
    .line 521
    move-result-object v1

    .line 522
    :goto_7
    invoke-interface {v8, v3, v4, v1}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    iget-object v4, v0, Lcom/apple/android/music/player2/V;->l:Loi/a;

    .line 527
    .line 528
    const/4 v1, 0x0

    .line 529
    iget-wide v7, v0, Lcom/apple/android/music/player2/V;->d:J

    .line 530
    .line 531
    move v0, v1

    .line 532
    move-object v5, v6

    .line 533
    move-wide v1, v7

    .line 534
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/player2/w0;->a(IJLO0/i;Loi/a;Lz0/n;)V

    .line 535
    .line 536
    .line 537
    invoke-interface {v6}, Lz0/n;->J()V

    .line 538
    .line 539
    .line 540
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 541
    .line 542
    return-object v0
.end method
