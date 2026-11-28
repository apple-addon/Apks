.class public final Lcom/apple/android/music/player2/X;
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
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic c:LH/U;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:J

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:J

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Loi/a;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic x:Loi/a;

.field public final synthetic y:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;Lcom/apple/android/music/player2/FullScreenVideoViewModel;LH/U;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/X;->a:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player2/X;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player2/X;->c:LH/U;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player2/X;->d:Ljava/lang/String;

    .line 8
    .line 9
    iput-wide p5, p0, Lcom/apple/android/music/player2/X;->e:J

    .line 10
    .line 11
    iput-object p7, p0, Lcom/apple/android/music/player2/X;->f:Ljava/lang/String;

    .line 12
    .line 13
    iput-wide p8, p0, Lcom/apple/android/music/player2/X;->g:J

    .line 14
    .line 15
    iput-object p10, p0, Lcom/apple/android/music/player2/X;->h:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p11, p0, Lcom/apple/android/music/player2/X;->j:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p12, p0, Lcom/apple/android/music/player2/X;->k:Loi/a;

    .line 20
    .line 21
    iput-object p13, p0, Lcom/apple/android/music/player2/X;->l:Ljava/lang/String;

    .line 22
    .line 23
    iput-object p14, p0, Lcom/apple/android/music/player2/X;->x:Loi/a;

    .line 24
    .line 25
    iput-object p15, p0, Lcom/apple/android/music/player2/X;->y:Lz0/t0;

    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 29
    .line 30
    .line 31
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
    iget-object v1, v0, Lcom/apple/android/music/player2/X;->a:Lz0/t0;

    .line 33
    .line 34
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const v1, 0x5d25f14c

    .line 40
    .line 41
    .line 42
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 43
    .line 44
    .line 45
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 46
    .line 47
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lbc/l;

    .line 52
    .line 53
    iget v11, v1, Lbc/l;->g:F

    .line 54
    .line 55
    const v1, -0x78ddcae1

    .line 56
    .line 57
    .line 58
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    iget-object v10, v0, Lcom/apple/android/music/player2/X;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 62
    .line 63
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getDisableScrubbing()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 68
    .line 69
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 70
    .line 71
    iget-object v14, v0, Lcom/apple/android/music/player2/X;->c:LH/U;

    .line 72
    .line 73
    const/4 v15, 0x0

    .line 74
    if-nez v1, :cond_4

    .line 75
    .line 76
    iget-object v1, v0, Lcom/apple/android/music/player2/X;->d:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v15, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v15, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-interface {v14, v1, v2, v3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v16

    .line 94
    const v1, -0x78dd9879

    .line 95
    .line 96
    .line 97
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v6, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-nez v1, :cond_2

    .line 109
    .line 110
    if-ne v2, v12, :cond_3

    .line 111
    .line 112
    :cond_2
    new-instance v2, Lcom/apple/android/music/player2/P;

    .line 113
    .line 114
    invoke-direct {v2, v10}, Lcom/apple/android/music/player2/P;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    move-object/from16 v17, v2

    .line 121
    .line 122
    check-cast v17, Loi/a;

    .line 123
    .line 124
    invoke-interface {v6}, Lz0/n;->J()V

    .line 125
    .line 126
    .line 127
    sget v1, Lcom/apple/android/music/player2/H;->a:F

    .line 128
    .line 129
    sget v2, Lcom/apple/android/music/player2/p0;->a:F

    .line 130
    .line 131
    sget v1, Lcom/apple/android/music/player2/p0;->b:F

    .line 132
    .line 133
    move-object v7, v6

    .line 134
    const-wide/16 v5, 0x0

    .line 135
    .line 136
    const/16 v8, 0x38

    .line 137
    .line 138
    iget-wide v3, v0, Lcom/apple/android/music/player2/X;->e:J

    .line 139
    .line 140
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    move-object v6, v7

    .line 145
    const/16 v7, 0x30

    .line 146
    .line 147
    const/16 v8, 0x30

    .line 148
    .line 149
    const/4 v2, 0x0

    .line 150
    const/4 v5, 0x0

    .line 151
    move-object/from16 v1, v16

    .line 152
    .line 153
    move-object/from16 v3, v17

    .line 154
    .line 155
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/D0;->a(LO0/i;ZLoi/a;Lcom/apple/android/music/player2/H$a;ZLz0/n;II)V

    .line 156
    .line 157
    .line 158
    :cond_4
    invoke-interface {v6}, Lz0/n;->J()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPauseDisplayed()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    const/16 v16, 0x1

    .line 166
    .line 167
    if-eqz v1, :cond_5

    .line 168
    .line 169
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressed()Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_5

    .line 174
    .line 175
    move/from16 v17, v16

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_5
    const/4 v1, 0x0

    .line 179
    move/from16 v17, v1

    .line 180
    .line 181
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/player2/X;->f:Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-static {v15, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-static {v15, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-interface {v14, v1, v2, v3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v18

    .line 199
    sget v1, Lcom/apple/android/music/player2/H;->a:F

    .line 200
    .line 201
    sget v2, Lcom/apple/android/music/player2/p0;->c:F

    .line 202
    .line 203
    if-eqz v17, :cond_6

    .line 204
    .line 205
    sget v1, Lcom/apple/android/music/player2/p0;->d:F

    .line 206
    .line 207
    :goto_2
    move-object v7, v6

    .line 208
    goto :goto_3

    .line 209
    :cond_6
    sget v1, Lcom/apple/android/music/player2/p0;->e:F

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :goto_3
    iget-wide v5, v0, Lcom/apple/android/music/player2/X;->g:J

    .line 213
    .line 214
    const/16 v8, 0x30

    .line 215
    .line 216
    iget-wide v3, v0, Lcom/apple/android/music/player2/X;->e:J

    .line 217
    .line 218
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    move-object v6, v7

    .line 223
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isPlaybackSuppressed()Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    xor-int/lit8 v5, v1, 0x1

    .line 228
    .line 229
    const v1, -0x78dc79f1

    .line 230
    .line 231
    .line 232
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v6, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    if-nez v1, :cond_7

    .line 244
    .line 245
    if-ne v2, v12, :cond_8

    .line 246
    .line 247
    :cond_7
    new-instance v2, Lcom/apple/android/music/player2/Q;

    .line 248
    .line 249
    invoke-direct {v2, v10}, Lcom/apple/android/music/player2/Q;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 250
    .line 251
    .line 252
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_8
    move-object v4, v2

    .line 256
    check-cast v4, Loi/a;

    .line 257
    .line 258
    invoke-interface {v6}, Lz0/n;->J()V

    .line 259
    .line 260
    .line 261
    const/4 v7, 0x0

    .line 262
    move/from16 v2, v17

    .line 263
    .line 264
    move-object/from16 v1, v18

    .line 265
    .line 266
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/player2/B;->a(LO0/i;ZLcom/apple/android/music/player2/H$a;Loi/a;ZLz0/n;I)V

    .line 267
    .line 268
    .line 269
    const v1, -0x78dc23da

    .line 270
    .line 271
    .line 272
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v10}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getDisableScrubbing()Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-nez v1, :cond_b

    .line 280
    .line 281
    iget-object v1, v0, Lcom/apple/android/music/player2/X;->h:Ljava/lang/String;

    .line 282
    .line 283
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-static {v15, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-static {v15, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-interface {v14, v1, v2, v3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 296
    .line 297
    .line 298
    move-result-object v16

    .line 299
    const v1, -0x78dbec15

    .line 300
    .line 301
    .line 302
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v6, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    if-nez v1, :cond_9

    .line 314
    .line 315
    if-ne v2, v12, :cond_a

    .line 316
    .line 317
    :cond_9
    new-instance v2, Lcom/apple/android/music/player2/S;

    .line 318
    .line 319
    invoke-direct {v2, v10}, Lcom/apple/android/music/player2/S;-><init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 320
    .line 321
    .line 322
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :cond_a
    move-object v10, v2

    .line 326
    check-cast v10, Loi/a;

    .line 327
    .line 328
    invoke-interface {v6}, Lz0/n;->J()V

    .line 329
    .line 330
    .line 331
    sget v2, Lcom/apple/android/music/player2/p0;->a:F

    .line 332
    .line 333
    sget v1, Lcom/apple/android/music/player2/p0;->b:F

    .line 334
    .line 335
    move-object v7, v6

    .line 336
    iget-wide v5, v0, Lcom/apple/android/music/player2/X;->g:J

    .line 337
    .line 338
    const/16 v8, 0x30

    .line 339
    .line 340
    iget-wide v3, v0, Lcom/apple/android/music/player2/X;->e:J

    .line 341
    .line 342
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    move-object v6, v7

    .line 347
    const/16 v7, 0x6030

    .line 348
    .line 349
    const/16 v8, 0x20

    .line 350
    .line 351
    const/4 v2, 0x1

    .line 352
    const/4 v5, 0x1

    .line 353
    move-object v3, v10

    .line 354
    move-object/from16 v1, v16

    .line 355
    .line 356
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player2/D0;->a(LO0/i;ZLoi/a;Lcom/apple/android/music/player2/H$a;ZLz0/n;II)V

    .line 357
    .line 358
    .line 359
    :cond_b
    invoke-interface {v6}, Lz0/n;->J()V

    .line 360
    .line 361
    .line 362
    iget-object v1, v0, Lcom/apple/android/music/player2/X;->j:Ljava/lang/String;

    .line 363
    .line 364
    invoke-static {v13, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 365
    .line 366
    .line 367
    move-result-object v10

    .line 368
    move v12, v11

    .line 369
    const/4 v11, 0x0

    .line 370
    move-object v1, v15

    .line 371
    const/4 v15, 0x1

    .line 372
    move-object v2, v13

    .line 373
    move v13, v12

    .line 374
    move-object v3, v14

    .line 375
    move v14, v12

    .line 376
    move-object v7, v2

    .line 377
    move-object v8, v3

    .line 378
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    iget-object v10, v0, Lcom/apple/android/music/player2/X;->y:Lz0/t0;

    .line 383
    .line 384
    invoke-static {v10}, Lcom/apple/android/music/player2/Y;->b(Lz0/t0;)Z

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    if-eqz v3, :cond_c

    .line 389
    .line 390
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    goto :goto_4

    .line 395
    :cond_c
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    invoke-static {v1, v9}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    invoke-virtual {v3, v4}, LH/M0;->b(LH/M0;)LH/N0;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    :goto_4
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v4

    .line 411
    check-cast v4, Ljava/lang/Boolean;

    .line 412
    .line 413
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    if-eqz v4, :cond_d

    .line 418
    .line 419
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    goto :goto_5

    .line 424
    :cond_d
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 425
    .line 426
    .line 427
    move-result-object v4

    .line 428
    invoke-static {v1, v9}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 429
    .line 430
    .line 431
    move-result-object v5

    .line 432
    invoke-virtual {v4, v5}, LH/O0;->b(LH/O0;)LH/P0;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    :goto_5
    invoke-interface {v8, v2, v3, v4}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    iget-object v5, v0, Lcom/apple/android/music/player2/X;->k:Loi/a;

    .line 441
    .line 442
    move-object v2, v1

    .line 443
    const/4 v1, 0x0

    .line 444
    move-object v11, v2

    .line 445
    iget-wide v2, v0, Lcom/apple/android/music/player2/X;->e:J

    .line 446
    .line 447
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player2/J;->a(IJLO0/i;Loi/a;Lz0/n;)V

    .line 448
    .line 449
    .line 450
    iget-object v1, v0, Lcom/apple/android/music/player2/X;->l:Ljava/lang/String;

    .line 451
    .line 452
    invoke-static {v7, v1}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    const/4 v13, 0x0

    .line 457
    const/4 v15, 0x4

    .line 458
    move-object v2, v11

    .line 459
    move v11, v12

    .line 460
    move v14, v11

    .line 461
    move-object/from16 v19, v10

    .line 462
    .line 463
    move-object v10, v1

    .line 464
    move-object v1, v2

    .line 465
    move-object/from16 v2, v19

    .line 466
    .line 467
    invoke-static/range {v10 .. v15}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 468
    .line 469
    .line 470
    move-result-object v3

    .line 471
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v4

    .line 475
    check-cast v4, Ljava/lang/Boolean;

    .line 476
    .line 477
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 478
    .line 479
    .line 480
    move-result v4

    .line 481
    if-eqz v4, :cond_e

    .line 482
    .line 483
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 484
    .line 485
    .line 486
    move-result-object v4

    .line 487
    goto :goto_6

    .line 488
    :cond_e
    invoke-static {v1, v9}, LH/p0;->e(LI/E;I)LH/N0;

    .line 489
    .line 490
    .line 491
    move-result-object v4

    .line 492
    invoke-static {v1, v9}, LH/p0;->k(Loi/l;I)LH/N0;

    .line 493
    .line 494
    .line 495
    move-result-object v5

    .line 496
    invoke-virtual {v4, v5}, LH/M0;->b(LH/M0;)LH/N0;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    :goto_6
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    check-cast v2, Ljava/lang/Boolean;

    .line 505
    .line 506
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 507
    .line 508
    .line 509
    move-result v2

    .line 510
    if-eqz v2, :cond_f

    .line 511
    .line 512
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 513
    .line 514
    .line 515
    move-result-object v1

    .line 516
    goto :goto_7

    .line 517
    :cond_f
    invoke-static {v1, v9}, LH/p0;->f(LI/E;I)LH/P0;

    .line 518
    .line 519
    .line 520
    move-result-object v2

    .line 521
    invoke-static {v1, v9}, LH/p0;->l(Loi/l;I)LH/P0;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    invoke-virtual {v2, v1}, LH/O0;->b(LH/O0;)LH/P0;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    :goto_7
    invoke-interface {v8, v3, v4, v1}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    iget-object v4, v0, Lcom/apple/android/music/player2/X;->x:Loi/a;

    .line 534
    .line 535
    const/4 v1, 0x0

    .line 536
    iget-wide v7, v0, Lcom/apple/android/music/player2/X;->e:J

    .line 537
    .line 538
    move v0, v1

    .line 539
    move-object v5, v6

    .line 540
    move-wide v1, v7

    .line 541
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/player2/w0;->a(IJLO0/i;Loi/a;Lz0/n;)V

    .line 542
    .line 543
    .line 544
    invoke-interface {v6}, Lz0/n;->J()V

    .line 545
    .line 546
    .line 547
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 548
    .line 549
    return-object v0
.end method
