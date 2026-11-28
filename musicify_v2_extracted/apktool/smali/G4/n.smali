.class public final LG4/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG4/n$a;,
        LG4/n$b;
    }
.end annotation


# static fields
.field public static final l:[F


# instance fields
.field public final a:LG4/N;

.field public final b:LC3/K;

.field public final c:[Z

.field public final d:LG4/n$a;

.field public final e:LG4/v;

.field public f:LG4/n$b;

.field public g:J

.field public h:Ljava/lang/String;

.field public i:LZ3/M;

.field public j:Z

.field public k:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, LG4/n;->l:[F

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f8ba2e9
        0x3f68ba2f
        0x3fba2e8c
        0x3f9b26ca
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>(LG4/N;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG4/n;->a:LG4/N;

    .line 5
    .line 6
    const/4 p1, 0x4

    .line 7
    new-array p1, p1, [Z

    .line 8
    .line 9
    iput-object p1, p0, LG4/n;->c:[Z

    .line 10
    .line 11
    new-instance p1, LG4/n$a;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/16 v0, 0x80

    .line 17
    .line 18
    new-array v0, v0, [B

    .line 19
    .line 20
    iput-object v0, p1, LG4/n$a;->e:[B

    .line 21
    .line 22
    iput-object p1, p0, LG4/n;->d:LG4/n$a;

    .line 23
    .line 24
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    iput-wide v0, p0, LG4/n;->k:J

    .line 30
    .line 31
    new-instance p1, LG4/v;

    .line 32
    .line 33
    const/16 v0, 0xb2

    .line 34
    .line 35
    invoke-direct {p1, v0}, LG4/v;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LG4/n;->e:LG4/v;

    .line 39
    .line 40
    new-instance p1, LC3/K;

    .line 41
    .line 42
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LG4/n;->b:LC3/K;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final b(LC3/K;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v3, 0x3

    .line 6
    const/4 v4, 0x1

    .line 7
    iget-object v5, v0, LG4/n;->f:LG4/n$b;

    .line 8
    .line 9
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v5, v0, LG4/n;->i:LZ3/M;

    .line 13
    .line 14
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget v5, v1, LC3/K;->b:I

    .line 18
    .line 19
    iget v6, v1, LC3/K;->c:I

    .line 20
    .line 21
    iget-object v7, v1, LC3/K;->a:[B

    .line 22
    .line 23
    iget-wide v8, v0, LG4/n;->g:J

    .line 24
    .line 25
    invoke-virtual {v1}, LC3/K;->a()I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    int-to-long v10, v10

    .line 30
    add-long/2addr v8, v10

    .line 31
    iput-wide v8, v0, LG4/n;->g:J

    .line 32
    .line 33
    iget-object v8, v0, LG4/n;->i:LZ3/M;

    .line 34
    .line 35
    invoke-virtual {v1}, LC3/K;->a()I

    .line 36
    .line 37
    .line 38
    move-result v9

    .line 39
    invoke-interface {v8, v9, v1}, LZ3/M;->b(ILC3/K;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object v8, v0, LG4/n;->c:[Z

    .line 43
    .line 44
    invoke-static {v7, v5, v6, v8}, LD3/g;->b([BII[Z)I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    iget-object v9, v0, LG4/n;->d:LG4/n$a;

    .line 49
    .line 50
    iget-object v10, v0, LG4/n;->e:LG4/v;

    .line 51
    .line 52
    if-ne v8, v6, :cond_2

    .line 53
    .line 54
    iget-boolean v1, v0, LG4/n;->j:Z

    .line 55
    .line 56
    if-nez v1, :cond_0

    .line 57
    .line 58
    invoke-virtual {v9, v7, v5, v6}, LG4/n$a;->a([BII)V

    .line 59
    .line 60
    .line 61
    :cond_0
    iget-object v0, v0, LG4/n;->f:LG4/n$b;

    .line 62
    .line 63
    invoke-virtual {v0, v7, v5, v6}, LG4/n$b;->a([BII)V

    .line 64
    .line 65
    .line 66
    if-eqz v10, :cond_1

    .line 67
    .line 68
    invoke-virtual {v10, v7, v5, v6}, LG4/v;->a([BII)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void

    .line 72
    :cond_2
    iget-object v11, v1, LC3/K;->a:[B

    .line 73
    .line 74
    add-int/lit8 v12, v8, 0x3

    .line 75
    .line 76
    aget-byte v11, v11, v12

    .line 77
    .line 78
    and-int/lit16 v13, v11, 0xff

    .line 79
    .line 80
    sub-int v14, v8, v5

    .line 81
    .line 82
    iget-boolean v15, v0, LG4/n;->j:Z

    .line 83
    .line 84
    if-nez v15, :cond_19

    .line 85
    .line 86
    if-lez v14, :cond_3

    .line 87
    .line 88
    invoke-virtual {v9, v7, v5, v8}, LG4/n$a;->a([BII)V

    .line 89
    .line 90
    .line 91
    :cond_3
    if-gez v14, :cond_4

    .line 92
    .line 93
    neg-int v15, v14

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    const/4 v15, 0x0

    .line 96
    :goto_1
    iget v3, v9, LG4/n$a;->b:I

    .line 97
    .line 98
    if-eqz v3, :cond_17

    .line 99
    .line 100
    const-string v17, "Unexpected start code value"

    .line 101
    .line 102
    if-eq v3, v4, :cond_15

    .line 103
    .line 104
    const/4 v4, 0x2

    .line 105
    if-eq v3, v4, :cond_13

    .line 106
    .line 107
    const/4 v4, 0x4

    .line 108
    const/4 v2, 0x3

    .line 109
    if-eq v3, v2, :cond_11

    .line 110
    .line 111
    if-ne v3, v4, :cond_10

    .line 112
    .line 113
    const/16 v2, 0xb3

    .line 114
    .line 115
    if-eq v13, v2, :cond_6

    .line 116
    .line 117
    const/16 v2, 0xb5

    .line 118
    .line 119
    if-ne v13, v2, :cond_5

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    move/from16 v20, v6

    .line 123
    .line 124
    goto/16 :goto_8

    .line 125
    .line 126
    :cond_6
    :goto_2
    iget v2, v9, LG4/n$a;->c:I

    .line 127
    .line 128
    sub-int/2addr v2, v15

    .line 129
    iput v2, v9, LG4/n$a;->c:I

    .line 130
    .line 131
    const/4 v2, 0x0

    .line 132
    iput-boolean v2, v9, LG4/n$a;->a:Z

    .line 133
    .line 134
    iget-object v2, v0, LG4/n;->i:LZ3/M;

    .line 135
    .line 136
    iget v3, v9, LG4/n$a;->d:I

    .line 137
    .line 138
    iget-object v11, v0, LG4/n;->h:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    iget-object v15, v9, LG4/n$a;->e:[B

    .line 144
    .line 145
    iget v9, v9, LG4/n$a;->c:I

    .line 146
    .line 147
    invoke-static {v15, v9}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    new-instance v15, LC3/I;

    .line 152
    .line 153
    array-length v4, v9

    .line 154
    invoke-direct {v15, v9, v4}, LC3/I;-><init>([BI)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v15, v3}, LC3/I;->p(I)V

    .line 158
    .line 159
    .line 160
    const/4 v3, 0x4

    .line 161
    invoke-virtual {v15, v3}, LC3/I;->p(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v15}, LC3/I;->n()V

    .line 165
    .line 166
    .line 167
    const/16 v4, 0x8

    .line 168
    .line 169
    invoke-virtual {v15, v4}, LC3/I;->o(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v15}, LC3/I;->f()Z

    .line 173
    .line 174
    .line 175
    move-result v17

    .line 176
    if-eqz v17, :cond_7

    .line 177
    .line 178
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 179
    .line 180
    .line 181
    const/4 v4, 0x3

    .line 182
    invoke-virtual {v15, v4}, LC3/I;->o(I)V

    .line 183
    .line 184
    .line 185
    :cond_7
    invoke-virtual {v15, v3}, LC3/I;->g(I)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    const-string v19, "Invalid aspect ratio"

    .line 190
    .line 191
    const/16 v4, 0xf

    .line 192
    .line 193
    if-ne v3, v4, :cond_9

    .line 194
    .line 195
    const/16 v4, 0x8

    .line 196
    .line 197
    invoke-virtual {v15, v4}, LC3/I;->g(I)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    invoke-virtual {v15, v4}, LC3/I;->g(I)I

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-nez v4, :cond_8

    .line 206
    .line 207
    invoke-static/range {v19 .. v19}, LC3/x;->g(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_8
    int-to-float v3, v3

    .line 212
    int-to-float v4, v4

    .line 213
    div-float v4, v3, v4

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_9
    const/4 v4, 0x7

    .line 217
    if-ge v3, v4, :cond_a

    .line 218
    .line 219
    sget-object v4, LG4/n;->l:[F

    .line 220
    .line 221
    aget v4, v4, v3

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_a
    invoke-static/range {v19 .. v19}, LC3/x;->g(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    :goto_3
    const/high16 v4, 0x3f800000    # 1.0f

    .line 228
    .line 229
    :goto_4
    invoke-virtual {v15}, LC3/I;->f()Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-eqz v3, :cond_b

    .line 234
    .line 235
    const/4 v3, 0x2

    .line 236
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 237
    .line 238
    .line 239
    const/4 v3, 0x1

    .line 240
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v15}, LC3/I;->f()Z

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    if-eqz v3, :cond_b

    .line 248
    .line 249
    const/16 v3, 0xf

    .line 250
    .line 251
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v15}, LC3/I;->n()V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v15}, LC3/I;->n()V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v15}, LC3/I;->n()V

    .line 267
    .line 268
    .line 269
    const/4 v3, 0x3

    .line 270
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 271
    .line 272
    .line 273
    const/16 v3, 0xb

    .line 274
    .line 275
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v15}, LC3/I;->n()V

    .line 279
    .line 280
    .line 281
    const/16 v3, 0xf

    .line 282
    .line 283
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v15}, LC3/I;->n()V

    .line 287
    .line 288
    .line 289
    :cond_b
    const/4 v3, 0x2

    .line 290
    invoke-virtual {v15, v3}, LC3/I;->g(I)I

    .line 291
    .line 292
    .line 293
    move-result v17

    .line 294
    if-eqz v17, :cond_c

    .line 295
    .line 296
    const-string v3, "Unhandled video object layer shape"

    .line 297
    .line 298
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    :cond_c
    invoke-virtual {v15}, LC3/I;->n()V

    .line 302
    .line 303
    .line 304
    const/16 v3, 0x10

    .line 305
    .line 306
    invoke-virtual {v15, v3}, LC3/I;->g(I)I

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    invoke-virtual {v15}, LC3/I;->n()V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v15}, LC3/I;->f()Z

    .line 314
    .line 315
    .line 316
    move-result v17

    .line 317
    if-eqz v17, :cond_f

    .line 318
    .line 319
    if-nez v3, :cond_d

    .line 320
    .line 321
    const-string v3, "Invalid vop_increment_time_resolution"

    .line 322
    .line 323
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    goto :goto_6

    .line 327
    :cond_d
    add-int/lit8 v3, v3, -0x1

    .line 328
    .line 329
    move/from16 v17, v3

    .line 330
    .line 331
    const/4 v3, 0x0

    .line 332
    :goto_5
    if-lez v17, :cond_e

    .line 333
    .line 334
    const/16 v18, 0x1

    .line 335
    .line 336
    add-int/lit8 v3, v3, 0x1

    .line 337
    .line 338
    shr-int/lit8 v17, v17, 0x1

    .line 339
    .line 340
    goto :goto_5

    .line 341
    :cond_e
    invoke-virtual {v15, v3}, LC3/I;->o(I)V

    .line 342
    .line 343
    .line 344
    :cond_f
    :goto_6
    invoke-virtual {v15}, LC3/I;->n()V

    .line 345
    .line 346
    .line 347
    const/16 v3, 0xd

    .line 348
    .line 349
    move/from16 v20, v6

    .line 350
    .line 351
    invoke-virtual {v15, v3}, LC3/I;->g(I)I

    .line 352
    .line 353
    .line 354
    move-result v6

    .line 355
    invoke-virtual {v15}, LC3/I;->n()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v15, v3}, LC3/I;->g(I)I

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    invoke-virtual {v15}, LC3/I;->n()V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v15}, LC3/I;->n()V

    .line 366
    .line 367
    .line 368
    new-instance v15, Lz3/r$a;

    .line 369
    .line 370
    invoke-direct {v15}, Lz3/r$a;-><init>()V

    .line 371
    .line 372
    .line 373
    iput-object v11, v15, Lz3/r$a;->a:Ljava/lang/String;

    .line 374
    .line 375
    const-string v11, "video/mp2t"

    .line 376
    .line 377
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v11

    .line 381
    iput-object v11, v15, Lz3/r$a;->m:Ljava/lang/String;

    .line 382
    .line 383
    const-string v11, "video/mp4v-es"

    .line 384
    .line 385
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v11

    .line 389
    iput-object v11, v15, Lz3/r$a;->n:Ljava/lang/String;

    .line 390
    .line 391
    iput v6, v15, Lz3/r$a;->u:I

    .line 392
    .line 393
    iput v3, v15, Lz3/r$a;->v:I

    .line 394
    .line 395
    iput v4, v15, Lz3/r$a;->A:F

    .line 396
    .line 397
    invoke-static {v9}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    iput-object v3, v15, Lz3/r$a;->q:Ljava/util/List;

    .line 402
    .line 403
    invoke-static {v15, v2}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 404
    .line 405
    .line 406
    const/4 v3, 0x1

    .line 407
    iput-boolean v3, v0, LG4/n;->j:Z

    .line 408
    .line 409
    :goto_7
    const/4 v4, 0x3

    .line 410
    goto :goto_9

    .line 411
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 412
    .line 413
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 414
    .line 415
    .line 416
    throw v0

    .line 417
    :cond_11
    move/from16 v20, v6

    .line 418
    .line 419
    and-int/lit16 v2, v11, 0xf0

    .line 420
    .line 421
    const/16 v3, 0x20

    .line 422
    .line 423
    if-eq v2, v3, :cond_12

    .line 424
    .line 425
    invoke-static/range {v17 .. v17}, LC3/x;->g(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    const/4 v2, 0x0

    .line 429
    iput-boolean v2, v9, LG4/n$a;->a:Z

    .line 430
    .line 431
    iput v2, v9, LG4/n$a;->c:I

    .line 432
    .line 433
    iput v2, v9, LG4/n$a;->b:I

    .line 434
    .line 435
    goto :goto_8

    .line 436
    :cond_12
    const/4 v2, 0x0

    .line 437
    iget v3, v9, LG4/n$a;->c:I

    .line 438
    .line 439
    iput v3, v9, LG4/n$a;->d:I

    .line 440
    .line 441
    const/4 v3, 0x4

    .line 442
    iput v3, v9, LG4/n$a;->b:I

    .line 443
    .line 444
    goto :goto_8

    .line 445
    :cond_13
    move/from16 v20, v6

    .line 446
    .line 447
    const/4 v2, 0x0

    .line 448
    const/16 v3, 0x1f

    .line 449
    .line 450
    if-le v13, v3, :cond_14

    .line 451
    .line 452
    invoke-static/range {v17 .. v17}, LC3/x;->g(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    iput-boolean v2, v9, LG4/n$a;->a:Z

    .line 456
    .line 457
    iput v2, v9, LG4/n$a;->c:I

    .line 458
    .line 459
    iput v2, v9, LG4/n$a;->b:I

    .line 460
    .line 461
    goto :goto_8

    .line 462
    :cond_14
    const/4 v3, 0x3

    .line 463
    iput v3, v9, LG4/n$a;->b:I

    .line 464
    .line 465
    goto :goto_8

    .line 466
    :cond_15
    move/from16 v20, v6

    .line 467
    .line 468
    const/4 v2, 0x0

    .line 469
    const/16 v3, 0xb5

    .line 470
    .line 471
    if-eq v13, v3, :cond_16

    .line 472
    .line 473
    invoke-static/range {v17 .. v17}, LC3/x;->g(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    iput-boolean v2, v9, LG4/n$a;->a:Z

    .line 477
    .line 478
    iput v2, v9, LG4/n$a;->c:I

    .line 479
    .line 480
    iput v2, v9, LG4/n$a;->b:I

    .line 481
    .line 482
    goto :goto_8

    .line 483
    :cond_16
    const/4 v3, 0x2

    .line 484
    iput v3, v9, LG4/n$a;->b:I

    .line 485
    .line 486
    goto :goto_8

    .line 487
    :cond_17
    move/from16 v20, v6

    .line 488
    .line 489
    const/16 v2, 0xb0

    .line 490
    .line 491
    if-ne v13, v2, :cond_18

    .line 492
    .line 493
    const/4 v3, 0x1

    .line 494
    iput v3, v9, LG4/n$a;->b:I

    .line 495
    .line 496
    iput-boolean v3, v9, LG4/n$a;->a:Z

    .line 497
    .line 498
    :cond_18
    :goto_8
    sget-object v2, LG4/n$a;->f:[B

    .line 499
    .line 500
    const/4 v3, 0x0

    .line 501
    const/4 v4, 0x3

    .line 502
    invoke-virtual {v9, v2, v3, v4}, LG4/n$a;->a([BII)V

    .line 503
    .line 504
    .line 505
    goto :goto_9

    .line 506
    :cond_19
    move/from16 v20, v6

    .line 507
    .line 508
    goto :goto_7

    .line 509
    :goto_9
    iget-object v2, v0, LG4/n;->f:LG4/n$b;

    .line 510
    .line 511
    invoke-virtual {v2, v7, v5, v8}, LG4/n$b;->a([BII)V

    .line 512
    .line 513
    .line 514
    if-eqz v10, :cond_1c

    .line 515
    .line 516
    if-lez v14, :cond_1a

    .line 517
    .line 518
    invoke-virtual {v10, v7, v5, v8}, LG4/v;->a([BII)V

    .line 519
    .line 520
    .line 521
    const/4 v2, 0x0

    .line 522
    goto :goto_a

    .line 523
    :cond_1a
    neg-int v2, v14

    .line 524
    :goto_a
    invoke-virtual {v10, v2}, LG4/v;->b(I)Z

    .line 525
    .line 526
    .line 527
    move-result v2

    .line 528
    if-eqz v2, :cond_1b

    .line 529
    .line 530
    iget-object v2, v10, LG4/v;->d:[B

    .line 531
    .line 532
    iget v3, v10, LG4/v;->e:I

    .line 533
    .line 534
    invoke-static {v2, v3}, LD3/g;->m([BI)I

    .line 535
    .line 536
    .line 537
    move-result v2

    .line 538
    sget v3, LC3/d0;->a:I

    .line 539
    .line 540
    iget-object v3, v10, LG4/v;->d:[B

    .line 541
    .line 542
    iget-object v5, v0, LG4/n;->b:LC3/K;

    .line 543
    .line 544
    invoke-virtual {v5, v3, v2}, LC3/K;->L([BI)V

    .line 545
    .line 546
    .line 547
    iget-wide v2, v0, LG4/n;->k:J

    .line 548
    .line 549
    iget-object v6, v0, LG4/n;->a:LG4/N;

    .line 550
    .line 551
    invoke-virtual {v6, v2, v3, v5}, LG4/N;->a(JLC3/K;)V

    .line 552
    .line 553
    .line 554
    :cond_1b
    const/16 v2, 0xb2

    .line 555
    .line 556
    if-ne v13, v2, :cond_1c

    .line 557
    .line 558
    iget-object v2, v1, LC3/K;->a:[B

    .line 559
    .line 560
    const/16 v16, 0x2

    .line 561
    .line 562
    add-int/lit8 v3, v8, 0x2

    .line 563
    .line 564
    aget-byte v2, v2, v3

    .line 565
    .line 566
    const/4 v3, 0x1

    .line 567
    if-ne v2, v3, :cond_1d

    .line 568
    .line 569
    invoke-virtual {v10, v13}, LG4/v;->d(I)V

    .line 570
    .line 571
    .line 572
    goto :goto_b

    .line 573
    :cond_1c
    const/4 v3, 0x1

    .line 574
    const/16 v16, 0x2

    .line 575
    .line 576
    :cond_1d
    :goto_b
    sub-int v6, v20, v8

    .line 577
    .line 578
    iget-wide v8, v0, LG4/n;->g:J

    .line 579
    .line 580
    int-to-long v10, v6

    .line 581
    sub-long/2addr v8, v10

    .line 582
    iget-object v2, v0, LG4/n;->f:LG4/n$b;

    .line 583
    .line 584
    iget-boolean v5, v0, LG4/n;->j:Z

    .line 585
    .line 586
    invoke-virtual {v2, v6, v8, v9, v5}, LG4/n$b;->b(IJZ)V

    .line 587
    .line 588
    .line 589
    iget-object v2, v0, LG4/n;->f:LG4/n$b;

    .line 590
    .line 591
    iget-wide v5, v0, LG4/n;->k:J

    .line 592
    .line 593
    iput v13, v2, LG4/n$b;->e:I

    .line 594
    .line 595
    const/4 v8, 0x0

    .line 596
    iput-boolean v8, v2, LG4/n$b;->d:Z

    .line 597
    .line 598
    const/16 v8, 0xb6

    .line 599
    .line 600
    if-eq v13, v8, :cond_1f

    .line 601
    .line 602
    const/16 v9, 0xb3

    .line 603
    .line 604
    if-ne v13, v9, :cond_1e

    .line 605
    .line 606
    goto :goto_c

    .line 607
    :cond_1e
    const/4 v9, 0x0

    .line 608
    goto :goto_d

    .line 609
    :cond_1f
    :goto_c
    move v9, v3

    .line 610
    :goto_d
    iput-boolean v9, v2, LG4/n$b;->b:Z

    .line 611
    .line 612
    if-ne v13, v8, :cond_20

    .line 613
    .line 614
    move v8, v3

    .line 615
    goto :goto_e

    .line 616
    :cond_20
    const/4 v8, 0x0

    .line 617
    :goto_e
    iput-boolean v8, v2, LG4/n$b;->c:Z

    .line 618
    .line 619
    const/4 v8, 0x0

    .line 620
    iput v8, v2, LG4/n$b;->f:I

    .line 621
    .line 622
    iput-wide v5, v2, LG4/n$b;->h:J

    .line 623
    .line 624
    move v5, v4

    .line 625
    move v4, v3

    .line 626
    move v3, v5

    .line 627
    move v5, v12

    .line 628
    move/from16 v6, v20

    .line 629
    .line 630
    goto/16 :goto_0
.end method

.method public final c(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, LG4/n;->f:LG4/n$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, LG4/n;->f:LG4/n$b;

    .line 9
    .line 10
    iget-wide v0, p0, LG4/n;->g:J

    .line 11
    .line 12
    iget-boolean v2, p0, LG4/n;->j:Z

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {p1, v3, v0, v1, v2}, LG4/n$b;->b(IJZ)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LG4/n;->f:LG4/n$b;

    .line 19
    .line 20
    iput-boolean v3, p0, LG4/n$b;->b:Z

    .line 21
    .line 22
    iput-boolean v3, p0, LG4/n$b;->c:Z

    .line 23
    .line 24
    iput-boolean v3, p0, LG4/n$b;->d:Z

    .line 25
    .line 26
    const/4 p1, -0x1

    .line 27
    iput p1, p0, LG4/n$b;->e:I

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final d(LZ3/p;LG4/K$c;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, LG4/K$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p2, LG4/K$c;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, LG4/n;->h:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 12
    .line 13
    .line 14
    iget v0, p2, LG4/K$c;->d:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LG4/n;->i:LZ3/M;

    .line 22
    .line 23
    new-instance v1, LG4/n$b;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LG4/n$b;-><init>(LZ3/M;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, LG4/n;->f:LG4/n$b;

    .line 29
    .line 30
    iget-object p0, p0, LG4/n;->a:LG4/N;

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, LG4/N;->b(LZ3/p;LG4/K$c;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final packetStarted(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LG4/n;->k:J

    .line 2
    .line 3
    return-void
.end method

.method public final seek()V
    .locals 2

    .line 1
    iget-object v0, p0, LG4/n;->c:[Z

    .line 2
    .line 3
    invoke-static {v0}, LD3/g;->a([Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG4/n;->d:LG4/n$a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, v0, LG4/n$a;->a:Z

    .line 10
    .line 11
    iput v1, v0, LG4/n$a;->c:I

    .line 12
    .line 13
    iput v1, v0, LG4/n$a;->b:I

    .line 14
    .line 15
    iget-object v0, p0, LG4/n;->f:LG4/n$b;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iput-boolean v1, v0, LG4/n$b;->b:Z

    .line 20
    .line 21
    iput-boolean v1, v0, LG4/n$b;->c:Z

    .line 22
    .line 23
    iput-boolean v1, v0, LG4/n$b;->d:Z

    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    iput v1, v0, LG4/n$b;->e:I

    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, LG4/n;->e:LG4/v;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, LG4/v;->c()V

    .line 33
    .line 34
    .line 35
    :cond_1
    const-wide/16 v0, 0x0

    .line 36
    .line 37
    iput-wide v0, p0, LG4/n;->g:J

    .line 38
    .line 39
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    iput-wide v0, p0, LG4/n;->k:J

    .line 45
    .line 46
    return-void
.end method
