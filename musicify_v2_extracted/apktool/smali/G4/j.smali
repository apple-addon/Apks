.class public final LG4/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/l;


# instance fields
.field public final a:LC3/K;

.field public final b:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:LZ3/M;

.field public h:I

.field public i:I

.field public j:I

.field public k:J

.field public l:Lz3/r;

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:J


# direct methods
.method public constructor <init>(Ljava/lang/String;II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    new-array p3, p3, [B

    .line 7
    .line 8
    invoke-direct {v0, p3}, LC3/K;-><init>([B)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LG4/j;->a:LC3/K;

    .line 12
    .line 13
    const/4 p3, 0x0

    .line 14
    iput p3, p0, LG4/j;->h:I

    .line 15
    .line 16
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    iput-wide v0, p0, LG4/j;->q:J

    .line 22
    .line 23
    new-instance p3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    invoke-direct {p3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p3, p0, LG4/j;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    .line 30
    const/4 p3, -0x1

    .line 31
    iput p3, p0, LG4/j;->o:I

    .line 32
    .line 33
    iput p3, p0, LG4/j;->p:I

    .line 34
    .line 35
    iput-object p1, p0, LG4/j;->c:Ljava/lang/String;

    .line 36
    .line 37
    iput p2, p0, LG4/j;->d:I

    .line 38
    .line 39
    const-string p1, "video/mp2t"

    .line 40
    .line 41
    iput-object p1, p0, LG4/j;->e:Ljava/lang/String;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final a(LC3/K;[BI)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, LC3/K;->a()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, LG4/j;->i:I

    .line 6
    .line 7
    sub-int v1, p3, v1

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget v1, p0, LG4/j;->i:I

    .line 14
    .line 15
    invoke-virtual {p1, p2, v1, v0}, LC3/K;->k([BII)V

    .line 16
    .line 17
    .line 18
    iget p1, p0, LG4/j;->i:I

    .line 19
    .line 20
    add-int/2addr p1, v0

    .line 21
    iput p1, p0, LG4/j;->i:I

    .line 22
    .line 23
    if-ne p1, p3, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final b(LC3/K;)V
    .locals 40
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v4, 0x4

    .line 6
    const/4 v8, 0x1

    .line 7
    iget-object v9, v0, LG4/j;->g:LZ3/M;

    .line 8
    .line 9
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {v1}, LC3/K;->a()I

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    if-lez v9, :cond_33

    .line 17
    .line 18
    iget v9, v0, LG4/j;->h:I

    .line 19
    .line 20
    const/16 v16, 0x7d00

    .line 21
    .line 22
    const v17, 0xac44

    .line 23
    .line 24
    .line 25
    const v18, 0xbb80

    .line 26
    .line 27
    .line 28
    const/16 v19, 0x10

    .line 29
    .line 30
    const/4 v12, 0x5

    .line 31
    const/16 v14, 0x20

    .line 32
    .line 33
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    const/16 v23, -0x1

    .line 39
    .line 40
    const/4 v10, 0x2

    .line 41
    const/4 v2, 0x0

    .line 42
    const/16 v27, 0xc

    .line 43
    .line 44
    iget-object v7, v0, LG4/j;->a:LC3/K;

    .line 45
    .line 46
    packed-switch v9, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :pswitch_0
    invoke-virtual {v1}, LC3/K;->a()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    iget v5, v0, LG4/j;->m:I

    .line 60
    .line 61
    iget v7, v0, LG4/j;->i:I

    .line 62
    .line 63
    sub-int/2addr v5, v7

    .line 64
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    iget-object v5, v0, LG4/j;->g:LZ3/M;

    .line 69
    .line 70
    invoke-interface {v5, v3, v1}, LZ3/M;->b(ILC3/K;)V

    .line 71
    .line 72
    .line 73
    iget v5, v0, LG4/j;->i:I

    .line 74
    .line 75
    add-int/2addr v5, v3

    .line 76
    iput v5, v0, LG4/j;->i:I

    .line 77
    .line 78
    iget v3, v0, LG4/j;->m:I

    .line 79
    .line 80
    if-ne v5, v3, :cond_0

    .line 81
    .line 82
    iget-wide v9, v0, LG4/j;->q:J

    .line 83
    .line 84
    cmp-long v3, v9, v21

    .line 85
    .line 86
    if-eqz v3, :cond_1

    .line 87
    .line 88
    move v3, v8

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    move v3, v2

    .line 91
    :goto_1
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 92
    .line 93
    .line 94
    iget-object v9, v0, LG4/j;->g:LZ3/M;

    .line 95
    .line 96
    iget-wide v10, v0, LG4/j;->q:J

    .line 97
    .line 98
    iget v3, v0, LG4/j;->n:I

    .line 99
    .line 100
    if-ne v3, v4, :cond_2

    .line 101
    .line 102
    move v12, v2

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    move v12, v8

    .line 105
    :goto_2
    iget v13, v0, LG4/j;->m:I

    .line 106
    .line 107
    const/4 v14, 0x0

    .line 108
    const/4 v15, 0x0

    .line 109
    invoke-interface/range {v9 .. v15}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 110
    .line 111
    .line 112
    iget-wide v9, v0, LG4/j;->q:J

    .line 113
    .line 114
    iget-wide v11, v0, LG4/j;->k:J

    .line 115
    .line 116
    add-long/2addr v9, v11

    .line 117
    iput-wide v9, v0, LG4/j;->q:J

    .line 118
    .line 119
    iput v2, v0, LG4/j;->h:I

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :pswitch_1
    iget-object v9, v7, LC3/K;->a:[B

    .line 123
    .line 124
    iget v12, v0, LG4/j;->p:I

    .line 125
    .line 126
    invoke-virtual {v0, v1, v9, v12}, LG4/j;->a(LC3/K;[BI)Z

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    if-eqz v9, :cond_0

    .line 131
    .line 132
    iget-object v9, v7, LC3/K;->a:[B

    .line 133
    .line 134
    iget-object v12, v0, LG4/j;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 135
    .line 136
    move/from16 v28, v4

    .line 137
    .line 138
    invoke-static {v9}, LZ3/m;->c([B)LC3/I;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {v4, v14}, LC3/I;->g(I)I

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    const/16 v29, 0x8

    .line 147
    .line 148
    const v6, 0x40411bf2

    .line 149
    .line 150
    .line 151
    if-ne v14, v6, :cond_3

    .line 152
    .line 153
    move v6, v8

    .line 154
    goto :goto_3

    .line 155
    :cond_3
    move v6, v2

    .line 156
    :goto_3
    sget-object v14, LZ3/m;->e:[I

    .line 157
    .line 158
    invoke-static {v4, v14}, LZ3/m;->d(LC3/I;[I)I

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    add-int/lit8 v24, v14, 0x1

    .line 163
    .line 164
    if-eqz v6, :cond_e

    .line 165
    .line 166
    invoke-virtual {v4}, LC3/I;->f()Z

    .line 167
    .line 168
    .line 169
    move-result v20

    .line 170
    if-eqz v20, :cond_d

    .line 171
    .line 172
    add-int/lit8 v3, v14, -0x1

    .line 173
    .line 174
    aget-byte v20, v9, v3

    .line 175
    .line 176
    shl-int/lit8 v20, v20, 0x8

    .line 177
    .line 178
    const v25, 0xffff

    .line 179
    .line 180
    .line 181
    and-int v20, v20, v25

    .line 182
    .line 183
    aget-byte v14, v9, v14

    .line 184
    .line 185
    and-int/lit16 v14, v14, 0xff

    .line 186
    .line 187
    or-int v14, v20, v14

    .line 188
    .line 189
    sget v20, LC3/d0;->a:I

    .line 190
    .line 191
    move v5, v2

    .line 192
    move/from16 v2, v25

    .line 193
    .line 194
    :goto_4
    if-ge v5, v3, :cond_4

    .line 195
    .line 196
    aget-byte v15, v9, v5

    .line 197
    .line 198
    and-int/lit16 v11, v15, 0xff

    .line 199
    .line 200
    shr-int/lit8 v11, v11, 0x4

    .line 201
    .line 202
    shr-int/lit8 v13, v2, 0xc

    .line 203
    .line 204
    and-int/lit16 v13, v13, 0xff

    .line 205
    .line 206
    xor-int/2addr v11, v13

    .line 207
    and-int/lit16 v11, v11, 0xff

    .line 208
    .line 209
    shl-int/lit8 v2, v2, 0x4

    .line 210
    .line 211
    and-int v2, v2, v25

    .line 212
    .line 213
    sget-object v13, LC3/d0;->o:[I

    .line 214
    .line 215
    aget v11, v13, v11

    .line 216
    .line 217
    xor-int/2addr v2, v11

    .line 218
    and-int v2, v2, v25

    .line 219
    .line 220
    and-int/lit8 v11, v15, 0xf

    .line 221
    .line 222
    shr-int/lit8 v15, v2, 0xc

    .line 223
    .line 224
    and-int/lit16 v15, v15, 0xff

    .line 225
    .line 226
    xor-int/2addr v11, v15

    .line 227
    and-int/lit16 v11, v11, 0xff

    .line 228
    .line 229
    shl-int/lit8 v2, v2, 0x4

    .line 230
    .line 231
    and-int v2, v2, v25

    .line 232
    .line 233
    aget v11, v13, v11

    .line 234
    .line 235
    xor-int/2addr v2, v11

    .line 236
    and-int v2, v2, v25

    .line 237
    .line 238
    add-int/2addr v5, v8

    .line 239
    goto :goto_4

    .line 240
    :cond_4
    if-ne v14, v2, :cond_c

    .line 241
    .line 242
    invoke-virtual {v4, v10}, LC3/I;->g(I)I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    if-eqz v2, :cond_7

    .line 247
    .line 248
    if-eq v2, v8, :cond_6

    .line 249
    .line 250
    if-ne v2, v10, :cond_5

    .line 251
    .line 252
    const/16 v3, 0x180

    .line 253
    .line 254
    :goto_5
    const/4 v2, 0x3

    .line 255
    goto :goto_6

    .line 256
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    const-string v1, "Unsupported base duration index in DTS UHD header: "

    .line 259
    .line 260
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    const/4 v1, 0x0

    .line 271
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    throw v0

    .line 276
    :cond_6
    const/16 v3, 0x1e0

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_7
    const/4 v2, 0x3

    .line 280
    const/16 v3, 0x200

    .line 281
    .line 282
    :goto_6
    invoke-virtual {v4, v2}, LC3/I;->g(I)I

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    add-int/2addr v5, v8

    .line 287
    mul-int/2addr v5, v3

    .line 288
    invoke-virtual {v4, v10}, LC3/I;->g(I)I

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_a

    .line 293
    .line 294
    if-eq v2, v8, :cond_9

    .line 295
    .line 296
    if-ne v2, v10, :cond_8

    .line 297
    .line 298
    move/from16 v2, v18

    .line 299
    .line 300
    goto :goto_7

    .line 301
    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    const-string v1, "Unsupported clock rate index in DTS UHD header: "

    .line 304
    .line 305
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    const/4 v1, 0x0

    .line 316
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    throw v0

    .line 321
    :cond_9
    move/from16 v2, v17

    .line 322
    .line 323
    goto :goto_7

    .line 324
    :cond_a
    move/from16 v2, v16

    .line 325
    .line 326
    :goto_7
    invoke-virtual {v4}, LC3/I;->f()Z

    .line 327
    .line 328
    .line 329
    move-result v3

    .line 330
    if-eqz v3, :cond_b

    .line 331
    .line 332
    const/16 v3, 0x24

    .line 333
    .line 334
    invoke-virtual {v4, v3}, LC3/I;->o(I)V

    .line 335
    .line 336
    .line 337
    :cond_b
    invoke-virtual {v4, v10}, LC3/I;->g(I)I

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    shl-int v3, v8, v3

    .line 342
    .line 343
    mul-int v14, v2, v3

    .line 344
    .line 345
    int-to-long v9, v5

    .line 346
    int-to-long v2, v2

    .line 347
    sget-object v38, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 348
    .line 349
    const-wide/32 v34, 0xf4240

    .line 350
    .line 351
    .line 352
    move-wide/from16 v36, v2

    .line 353
    .line 354
    move-wide/from16 v32, v9

    .line 355
    .line 356
    invoke-static/range {v32 .. v38}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 357
    .line 358
    .line 359
    move-result-wide v2

    .line 360
    goto :goto_8

    .line 361
    :cond_c
    const-string v0, "CRC check failed"

    .line 362
    .line 363
    const/4 v1, 0x0

    .line 364
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    throw v0

    .line 369
    :cond_d
    const-string v0, "Only supports full channel mask-based audio presentation"

    .line 370
    .line 371
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    throw v0

    .line 376
    :cond_e
    move-wide/from16 v2, v21

    .line 377
    .line 378
    const v14, -0x7fffffff

    .line 379
    .line 380
    .line 381
    :goto_8
    const/4 v5, 0x0

    .line 382
    const/4 v9, 0x0

    .line 383
    :goto_9
    if-ge v5, v6, :cond_f

    .line 384
    .line 385
    sget-object v10, LZ3/m;->f:[I

    .line 386
    .line 387
    invoke-static {v4, v10}, LZ3/m;->d(LC3/I;[I)I

    .line 388
    .line 389
    .line 390
    move-result v10

    .line 391
    add-int/2addr v9, v10

    .line 392
    add-int/2addr v5, v8

    .line 393
    goto :goto_9

    .line 394
    :cond_f
    if-eqz v6, :cond_10

    .line 395
    .line 396
    sget-object v5, LZ3/m;->g:[I

    .line 397
    .line 398
    invoke-static {v4, v5}, LZ3/m;->d(LC3/I;[I)I

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    invoke-virtual {v12, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 403
    .line 404
    .line 405
    :cond_10
    invoke-virtual {v12}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    if-eqz v5, :cond_11

    .line 410
    .line 411
    sget-object v5, LZ3/m;->h:[I

    .line 412
    .line 413
    invoke-static {v4, v5}, LZ3/m;->d(LC3/I;[I)I

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    goto :goto_a

    .line 418
    :cond_11
    const/4 v4, 0x0

    .line 419
    :goto_a
    add-int/2addr v9, v4

    .line 420
    add-int v15, v9, v24

    .line 421
    .line 422
    new-instance v9, LZ3/m$a;

    .line 423
    .line 424
    const-string v13, "audio/vnd.dts.uhd;profile=p2"

    .line 425
    .line 426
    const/4 v10, 0x2

    .line 427
    move-wide v11, v2

    .line 428
    invoke-direct/range {v9 .. v15}, LZ3/m$a;-><init>(IJLjava/lang/String;II)V

    .line 429
    .line 430
    .line 431
    iget v2, v0, LG4/j;->n:I

    .line 432
    .line 433
    const/4 v3, 0x3

    .line 434
    if-ne v2, v3, :cond_12

    .line 435
    .line 436
    invoke-virtual {v0, v9}, LG4/j;->e(LZ3/m$a;)V

    .line 437
    .line 438
    .line 439
    :cond_12
    iput v15, v0, LG4/j;->m:I

    .line 440
    .line 441
    cmp-long v2, v11, v21

    .line 442
    .line 443
    if-nez v2, :cond_13

    .line 444
    .line 445
    const-wide/16 v12, 0x0

    .line 446
    .line 447
    goto :goto_b

    .line 448
    :cond_13
    move-wide v12, v11

    .line 449
    :goto_b
    iput-wide v12, v0, LG4/j;->k:J

    .line 450
    .line 451
    const/4 v2, 0x0

    .line 452
    invoke-virtual {v7, v2}, LC3/K;->N(I)V

    .line 453
    .line 454
    .line 455
    iget-object v2, v0, LG4/j;->g:LZ3/M;

    .line 456
    .line 457
    iget v3, v0, LG4/j;->p:I

    .line 458
    .line 459
    invoke-interface {v2, v3, v7}, LZ3/M;->b(ILC3/K;)V

    .line 460
    .line 461
    .line 462
    const/4 v2, 0x6

    .line 463
    iput v2, v0, LG4/j;->h:I

    .line 464
    .line 465
    :cond_14
    :goto_c
    move/from16 v4, v28

    .line 466
    .line 467
    goto/16 :goto_0

    .line 468
    .line 469
    :pswitch_2
    move/from16 v28, v4

    .line 470
    .line 471
    const/4 v2, 0x6

    .line 472
    const/16 v29, 0x8

    .line 473
    .line 474
    iget-object v3, v7, LC3/K;->a:[B

    .line 475
    .line 476
    invoke-virtual {v0, v1, v3, v2}, LG4/j;->a(LC3/K;[BI)Z

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    if-eqz v2, :cond_14

    .line 481
    .line 482
    iget-object v2, v7, LC3/K;->a:[B

    .line 483
    .line 484
    invoke-static {v2}, LZ3/m;->c([B)LC3/I;

    .line 485
    .line 486
    .line 487
    move-result-object v2

    .line 488
    invoke-virtual {v2, v14}, LC3/I;->o(I)V

    .line 489
    .line 490
    .line 491
    sget-object v3, LZ3/m;->i:[I

    .line 492
    .line 493
    invoke-static {v2, v3}, LZ3/m;->d(LC3/I;[I)I

    .line 494
    .line 495
    .line 496
    move-result v2

    .line 497
    add-int/2addr v2, v8

    .line 498
    iput v2, v0, LG4/j;->p:I

    .line 499
    .line 500
    iget v3, v0, LG4/j;->i:I

    .line 501
    .line 502
    if-le v3, v2, :cond_15

    .line 503
    .line 504
    sub-int v2, v3, v2

    .line 505
    .line 506
    sub-int/2addr v3, v2

    .line 507
    iput v3, v0, LG4/j;->i:I

    .line 508
    .line 509
    iget v3, v1, LC3/K;->b:I

    .line 510
    .line 511
    sub-int/2addr v3, v2

    .line 512
    invoke-virtual {v1, v3}, LC3/K;->N(I)V

    .line 513
    .line 514
    .line 515
    :cond_15
    iput v12, v0, LG4/j;->h:I

    .line 516
    .line 517
    goto :goto_c

    .line 518
    :pswitch_3
    move/from16 v28, v4

    .line 519
    .line 520
    const/16 v29, 0x8

    .line 521
    .line 522
    iget-object v2, v7, LC3/K;->a:[B

    .line 523
    .line 524
    iget v3, v0, LG4/j;->o:I

    .line 525
    .line 526
    invoke-virtual {v0, v1, v2, v3}, LG4/j;->a(LC3/K;[BI)Z

    .line 527
    .line 528
    .line 529
    move-result v2

    .line 530
    if-eqz v2, :cond_26

    .line 531
    .line 532
    iget-object v2, v7, LC3/K;->a:[B

    .line 533
    .line 534
    invoke-static {v2}, LZ3/m;->c([B)LC3/I;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    const/16 v3, 0x28

    .line 539
    .line 540
    invoke-virtual {v2, v3}, LC3/I;->o(I)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v2, v10}, LC3/I;->g(I)I

    .line 544
    .line 545
    .line 546
    move-result v3

    .line 547
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 548
    .line 549
    .line 550
    move-result v4

    .line 551
    if-nez v4, :cond_16

    .line 552
    .line 553
    move/from16 v4, v19

    .line 554
    .line 555
    move/from16 v5, v29

    .line 556
    .line 557
    goto :goto_d

    .line 558
    :cond_16
    const/16 v4, 0x14

    .line 559
    .line 560
    move/from16 v5, v27

    .line 561
    .line 562
    :goto_d
    invoke-virtual {v2, v5}, LC3/I;->o(I)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v2, v4}, LC3/I;->g(I)I

    .line 566
    .line 567
    .line 568
    move-result v5

    .line 569
    add-int/lit8 v39, v5, 0x1

    .line 570
    .line 571
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 572
    .line 573
    .line 574
    move-result v5

    .line 575
    if-eqz v5, :cond_1b

    .line 576
    .line 577
    invoke-virtual {v2, v10}, LC3/I;->g(I)I

    .line 578
    .line 579
    .line 580
    move-result v6

    .line 581
    const/4 v9, 0x3

    .line 582
    invoke-virtual {v2, v9}, LC3/I;->g(I)I

    .line 583
    .line 584
    .line 585
    move-result v11

    .line 586
    add-int/2addr v11, v8

    .line 587
    const/16 v13, 0x200

    .line 588
    .line 589
    mul-int/2addr v11, v13

    .line 590
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 591
    .line 592
    .line 593
    move-result v13

    .line 594
    if-eqz v13, :cond_17

    .line 595
    .line 596
    const/16 v13, 0x24

    .line 597
    .line 598
    invoke-virtual {v2, v13}, LC3/I;->o(I)V

    .line 599
    .line 600
    .line 601
    :cond_17
    invoke-virtual {v2, v9}, LC3/I;->g(I)I

    .line 602
    .line 603
    .line 604
    move-result v13

    .line 605
    add-int/2addr v13, v8

    .line 606
    invoke-virtual {v2, v9}, LC3/I;->g(I)I

    .line 607
    .line 608
    .line 609
    move-result v9

    .line 610
    add-int/2addr v9, v8

    .line 611
    if-ne v13, v8, :cond_1a

    .line 612
    .line 613
    if-ne v9, v8, :cond_1a

    .line 614
    .line 615
    add-int/2addr v3, v8

    .line 616
    invoke-virtual {v2, v3}, LC3/I;->g(I)I

    .line 617
    .line 618
    .line 619
    move-result v9

    .line 620
    const/4 v13, 0x0

    .line 621
    :goto_e
    if-ge v13, v3, :cond_19

    .line 622
    .line 623
    shr-int v14, v9, v13

    .line 624
    .line 625
    and-int/2addr v14, v8

    .line 626
    if-ne v14, v8, :cond_18

    .line 627
    .line 628
    move/from16 v14, v29

    .line 629
    .line 630
    invoke-virtual {v2, v14}, LC3/I;->o(I)V

    .line 631
    .line 632
    .line 633
    :cond_18
    add-int/2addr v13, v8

    .line 634
    const/16 v29, 0x8

    .line 635
    .line 636
    goto :goto_e

    .line 637
    :cond_19
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 638
    .line 639
    .line 640
    move-result v3

    .line 641
    if-eqz v3, :cond_1c

    .line 642
    .line 643
    invoke-virtual {v2, v10}, LC3/I;->o(I)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {v2, v10}, LC3/I;->g(I)I

    .line 647
    .line 648
    .line 649
    move-result v3

    .line 650
    add-int/2addr v3, v8

    .line 651
    shl-int/2addr v3, v10

    .line 652
    invoke-virtual {v2, v10}, LC3/I;->g(I)I

    .line 653
    .line 654
    .line 655
    move-result v9

    .line 656
    add-int/2addr v9, v8

    .line 657
    const/4 v13, 0x0

    .line 658
    :goto_f
    if-ge v13, v9, :cond_1c

    .line 659
    .line 660
    invoke-virtual {v2, v3}, LC3/I;->o(I)V

    .line 661
    .line 662
    .line 663
    add-int/2addr v13, v8

    .line 664
    goto :goto_f

    .line 665
    :cond_1a
    const-string v0, "Multiple audio presentations or assets not supported"

    .line 666
    .line 667
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    throw v0

    .line 672
    :cond_1b
    move/from16 v6, v23

    .line 673
    .line 674
    const/4 v11, 0x0

    .line 675
    :cond_1c
    invoke-virtual {v2, v4}, LC3/I;->o(I)V

    .line 676
    .line 677
    .line 678
    move/from16 v3, v27

    .line 679
    .line 680
    invoke-virtual {v2, v3}, LC3/I;->o(I)V

    .line 681
    .line 682
    .line 683
    if-eqz v5, :cond_20

    .line 684
    .line 685
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 686
    .line 687
    .line 688
    move-result v4

    .line 689
    if-eqz v4, :cond_1d

    .line 690
    .line 691
    move/from16 v4, v28

    .line 692
    .line 693
    invoke-virtual {v2, v4}, LC3/I;->o(I)V

    .line 694
    .line 695
    .line 696
    :cond_1d
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 697
    .line 698
    .line 699
    move-result v4

    .line 700
    if-eqz v4, :cond_1e

    .line 701
    .line 702
    const/16 v4, 0x18

    .line 703
    .line 704
    invoke-virtual {v2, v4}, LC3/I;->o(I)V

    .line 705
    .line 706
    .line 707
    :cond_1e
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 708
    .line 709
    .line 710
    move-result v4

    .line 711
    if-eqz v4, :cond_1f

    .line 712
    .line 713
    const/16 v4, 0xa

    .line 714
    .line 715
    invoke-virtual {v2, v4}, LC3/I;->g(I)I

    .line 716
    .line 717
    .line 718
    move-result v4

    .line 719
    add-int/2addr v4, v8

    .line 720
    invoke-virtual {v2, v4}, LC3/I;->p(I)V

    .line 721
    .line 722
    .line 723
    :cond_1f
    invoke-virtual {v2, v12}, LC3/I;->o(I)V

    .line 724
    .line 725
    .line 726
    sget-object v4, LZ3/m;->d:[I

    .line 727
    .line 728
    const/4 v9, 0x4

    .line 729
    invoke-virtual {v2, v9}, LC3/I;->g(I)I

    .line 730
    .line 731
    .line 732
    move-result v12

    .line 733
    aget v14, v4, v12

    .line 734
    .line 735
    const/16 v4, 0x8

    .line 736
    .line 737
    invoke-virtual {v2, v4}, LC3/I;->g(I)I

    .line 738
    .line 739
    .line 740
    move-result v2

    .line 741
    add-int/2addr v2, v8

    .line 742
    move/from16 v34, v2

    .line 743
    .line 744
    move/from16 v38, v14

    .line 745
    .line 746
    goto :goto_10

    .line 747
    :cond_20
    move/from16 v34, v23

    .line 748
    .line 749
    const v38, -0x7fffffff

    .line 750
    .line 751
    .line 752
    :goto_10
    if-eqz v5, :cond_24

    .line 753
    .line 754
    if-eqz v6, :cond_23

    .line 755
    .line 756
    if-eq v6, v8, :cond_22

    .line 757
    .line 758
    if-ne v6, v10, :cond_21

    .line 759
    .line 760
    move/from16 v2, v18

    .line 761
    .line 762
    goto :goto_11

    .line 763
    :cond_21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 764
    .line 765
    const-string v1, "Unsupported reference clock code in DTS HD header: "

    .line 766
    .line 767
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 771
    .line 772
    .line 773
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    const/4 v1, 0x0

    .line 778
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    throw v0

    .line 783
    :cond_22
    move/from16 v2, v17

    .line 784
    .line 785
    goto :goto_11

    .line 786
    :cond_23
    move/from16 v2, v16

    .line 787
    .line 788
    :goto_11
    int-to-long v12, v11

    .line 789
    int-to-long v4, v2

    .line 790
    sget v2, LC3/d0;->a:I

    .line 791
    .line 792
    sget-object v18, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 793
    .line 794
    const-wide/32 v14, 0xf4240

    .line 795
    .line 796
    .line 797
    move-wide/from16 v16, v4

    .line 798
    .line 799
    invoke-static/range {v12 .. v18}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 800
    .line 801
    .line 802
    move-result-wide v4

    .line 803
    move-wide/from16 v35, v4

    .line 804
    .line 805
    goto :goto_12

    .line 806
    :cond_24
    move-wide/from16 v35, v21

    .line 807
    .line 808
    :goto_12
    new-instance v33, LZ3/m$a;

    .line 809
    .line 810
    const-string v37, "audio/vnd.dts.hd;profile=lbr"

    .line 811
    .line 812
    invoke-direct/range {v33 .. v39}, LZ3/m$a;-><init>(IJLjava/lang/String;II)V

    .line 813
    .line 814
    .line 815
    move-object/from16 v2, v33

    .line 816
    .line 817
    move/from16 v5, v39

    .line 818
    .line 819
    invoke-virtual {v0, v2}, LG4/j;->e(LZ3/m$a;)V

    .line 820
    .line 821
    .line 822
    iput v5, v0, LG4/j;->m:I

    .line 823
    .line 824
    cmp-long v2, v35, v21

    .line 825
    .line 826
    if-nez v2, :cond_25

    .line 827
    .line 828
    const-wide/16 v12, 0x0

    .line 829
    .line 830
    goto :goto_13

    .line 831
    :cond_25
    move-wide/from16 v12, v35

    .line 832
    .line 833
    :goto_13
    iput-wide v12, v0, LG4/j;->k:J

    .line 834
    .line 835
    const/4 v2, 0x0

    .line 836
    invoke-virtual {v7, v2}, LC3/K;->N(I)V

    .line 837
    .line 838
    .line 839
    iget-object v2, v0, LG4/j;->g:LZ3/M;

    .line 840
    .line 841
    iget v4, v0, LG4/j;->o:I

    .line 842
    .line 843
    invoke-interface {v2, v4, v7}, LZ3/M;->b(ILC3/K;)V

    .line 844
    .line 845
    .line 846
    const/4 v2, 0x6

    .line 847
    iput v2, v0, LG4/j;->h:I

    .line 848
    .line 849
    :cond_26
    :goto_14
    const/4 v4, 0x4

    .line 850
    goto/16 :goto_0

    .line 851
    .line 852
    :pswitch_4
    move/from16 v3, v27

    .line 853
    .line 854
    iget-object v2, v7, LC3/K;->a:[B

    .line 855
    .line 856
    const/4 v4, 0x7

    .line 857
    invoke-virtual {v0, v1, v2, v4}, LG4/j;->a(LC3/K;[BI)Z

    .line 858
    .line 859
    .line 860
    move-result v2

    .line 861
    if-eqz v2, :cond_26

    .line 862
    .line 863
    iget-object v2, v7, LC3/K;->a:[B

    .line 864
    .line 865
    invoke-static {v2}, LZ3/m;->c([B)LC3/I;

    .line 866
    .line 867
    .line 868
    move-result-object v2

    .line 869
    const/16 v4, 0x2a

    .line 870
    .line 871
    invoke-virtual {v2, v4}, LC3/I;->o(I)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {v2}, LC3/I;->f()Z

    .line 875
    .line 876
    .line 877
    move-result v4

    .line 878
    if-eqz v4, :cond_27

    .line 879
    .line 880
    move v4, v3

    .line 881
    goto :goto_15

    .line 882
    :cond_27
    const/16 v4, 0x8

    .line 883
    .line 884
    :goto_15
    invoke-virtual {v2, v4}, LC3/I;->g(I)I

    .line 885
    .line 886
    .line 887
    move-result v2

    .line 888
    add-int/2addr v2, v8

    .line 889
    iput v2, v0, LG4/j;->o:I

    .line 890
    .line 891
    const/4 v2, 0x3

    .line 892
    iput v2, v0, LG4/j;->h:I

    .line 893
    .line 894
    goto :goto_14

    .line 895
    :pswitch_5
    move/from16 v3, v27

    .line 896
    .line 897
    iget-object v2, v7, LC3/K;->a:[B

    .line 898
    .line 899
    const/16 v4, 0x12

    .line 900
    .line 901
    invoke-virtual {v0, v1, v2, v4}, LG4/j;->a(LC3/K;[BI)Z

    .line 902
    .line 903
    .line 904
    move-result v2

    .line 905
    if-eqz v2, :cond_26

    .line 906
    .line 907
    iget-object v2, v7, LC3/K;->a:[B

    .line 908
    .line 909
    iget-object v5, v0, LG4/j;->l:Lz3/r;

    .line 910
    .line 911
    const/16 v6, 0x3c

    .line 912
    .line 913
    if-nez v5, :cond_2a

    .line 914
    .line 915
    iget-object v5, v0, LG4/j;->f:Ljava/lang/String;

    .line 916
    .line 917
    invoke-static {v2}, LZ3/m;->c([B)LC3/I;

    .line 918
    .line 919
    .line 920
    move-result-object v9

    .line 921
    invoke-virtual {v9, v6}, LC3/I;->o(I)V

    .line 922
    .line 923
    .line 924
    const/4 v11, 0x6

    .line 925
    invoke-virtual {v9, v11}, LC3/I;->g(I)I

    .line 926
    .line 927
    .line 928
    move-result v13

    .line 929
    sget-object v11, LZ3/m;->a:[I

    .line 930
    .line 931
    aget v11, v11, v13

    .line 932
    .line 933
    const/4 v13, 0x4

    .line 934
    invoke-virtual {v9, v13}, LC3/I;->g(I)I

    .line 935
    .line 936
    .line 937
    move-result v15

    .line 938
    sget-object v13, LZ3/m;->b:[I

    .line 939
    .line 940
    aget v13, v13, v15

    .line 941
    .line 942
    invoke-virtual {v9, v12}, LC3/I;->g(I)I

    .line 943
    .line 944
    .line 945
    move-result v15

    .line 946
    const/16 v3, 0x1d

    .line 947
    .line 948
    if-lt v15, v3, :cond_28

    .line 949
    .line 950
    move/from16 v3, v23

    .line 951
    .line 952
    :goto_16
    const/16 v15, 0xa

    .line 953
    .line 954
    goto :goto_17

    .line 955
    :cond_28
    sget-object v3, LZ3/m;->c:[I

    .line 956
    .line 957
    aget v3, v3, v15

    .line 958
    .line 959
    mul-int/lit16 v3, v3, 0x3e8

    .line 960
    .line 961
    div-int/2addr v3, v10

    .line 962
    goto :goto_16

    .line 963
    :goto_17
    invoke-virtual {v9, v15}, LC3/I;->o(I)V

    .line 964
    .line 965
    .line 966
    invoke-virtual {v9, v10}, LC3/I;->g(I)I

    .line 967
    .line 968
    .line 969
    move-result v9

    .line 970
    if-lez v9, :cond_29

    .line 971
    .line 972
    move v9, v8

    .line 973
    goto :goto_18

    .line 974
    :cond_29
    const/4 v9, 0x0

    .line 975
    :goto_18
    add-int/2addr v11, v9

    .line 976
    new-instance v9, Lz3/r$a;

    .line 977
    .line 978
    invoke-direct {v9}, Lz3/r$a;-><init>()V

    .line 979
    .line 980
    .line 981
    iput-object v5, v9, Lz3/r$a;->a:Ljava/lang/String;

    .line 982
    .line 983
    iget-object v5, v0, LG4/j;->e:Ljava/lang/String;

    .line 984
    .line 985
    invoke-static {v5}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v5

    .line 989
    iput-object v5, v9, Lz3/r$a;->m:Ljava/lang/String;

    .line 990
    .line 991
    const-string v5, "audio/vnd.dts"

    .line 992
    .line 993
    invoke-static {v5}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v5

    .line 997
    iput-object v5, v9, Lz3/r$a;->n:Ljava/lang/String;

    .line 998
    .line 999
    iput v3, v9, Lz3/r$a;->h:I

    .line 1000
    .line 1001
    iput v11, v9, Lz3/r$a;->F:I

    .line 1002
    .line 1003
    iput v13, v9, Lz3/r$a;->G:I

    .line 1004
    .line 1005
    const/4 v3, 0x0

    .line 1006
    iput-object v3, v9, Lz3/r$a;->r:Lz3/p;

    .line 1007
    .line 1008
    iget-object v3, v0, LG4/j;->c:Ljava/lang/String;

    .line 1009
    .line 1010
    iput-object v3, v9, Lz3/r$a;->d:Ljava/lang/String;

    .line 1011
    .line 1012
    iget v3, v0, LG4/j;->d:I

    .line 1013
    .line 1014
    iput v3, v9, Lz3/r$a;->f:I

    .line 1015
    .line 1016
    new-instance v3, Lz3/r;

    .line 1017
    .line 1018
    invoke-direct {v3, v9}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1019
    .line 1020
    .line 1021
    iput-object v3, v0, LG4/j;->l:Lz3/r;

    .line 1022
    .line 1023
    iget-object v5, v0, LG4/j;->g:LZ3/M;

    .line 1024
    .line 1025
    invoke-interface {v5, v3}, LZ3/M;->f(Lz3/r;)V

    .line 1026
    .line 1027
    .line 1028
    :cond_2a
    invoke-static {v2}, LZ3/m;->a([B)I

    .line 1029
    .line 1030
    .line 1031
    move-result v3

    .line 1032
    iput v3, v0, LG4/j;->m:I

    .line 1033
    .line 1034
    const/16 v31, 0x0

    .line 1035
    .line 1036
    aget-byte v3, v2, v31

    .line 1037
    .line 1038
    const/4 v5, -0x2

    .line 1039
    if-eq v3, v5, :cond_2d

    .line 1040
    .line 1041
    move/from16 v5, v23

    .line 1042
    .line 1043
    if-eq v3, v5, :cond_2c

    .line 1044
    .line 1045
    const/16 v9, 0x1f

    .line 1046
    .line 1047
    if-eq v3, v9, :cond_2b

    .line 1048
    .line 1049
    const/16 v28, 0x4

    .line 1050
    .line 1051
    aget-byte v3, v2, v28

    .line 1052
    .line 1053
    and-int/2addr v3, v8

    .line 1054
    const/16 v30, 0x6

    .line 1055
    .line 1056
    shl-int/lit8 v3, v3, 0x6

    .line 1057
    .line 1058
    aget-byte v2, v2, v12

    .line 1059
    .line 1060
    :goto_19
    and-int/lit16 v2, v2, 0xfc

    .line 1061
    .line 1062
    :goto_1a
    shr-int/2addr v2, v10

    .line 1063
    or-int/2addr v2, v3

    .line 1064
    goto :goto_1c

    .line 1065
    :cond_2b
    const/16 v28, 0x4

    .line 1066
    .line 1067
    const/16 v30, 0x6

    .line 1068
    .line 1069
    aget-byte v3, v2, v12

    .line 1070
    .line 1071
    const/16 v24, 0x7

    .line 1072
    .line 1073
    and-int/lit8 v3, v3, 0x7

    .line 1074
    .line 1075
    shl-int/lit8 v3, v3, 0x4

    .line 1076
    .line 1077
    aget-byte v2, v2, v30

    .line 1078
    .line 1079
    :goto_1b
    and-int/2addr v2, v6

    .line 1080
    goto :goto_1a

    .line 1081
    :cond_2c
    const/16 v24, 0x7

    .line 1082
    .line 1083
    const/16 v28, 0x4

    .line 1084
    .line 1085
    aget-byte v3, v2, v28

    .line 1086
    .line 1087
    and-int/lit8 v3, v3, 0x7

    .line 1088
    .line 1089
    shl-int/lit8 v3, v3, 0x4

    .line 1090
    .line 1091
    aget-byte v2, v2, v24

    .line 1092
    .line 1093
    goto :goto_1b

    .line 1094
    :cond_2d
    move/from16 v5, v23

    .line 1095
    .line 1096
    const/16 v28, 0x4

    .line 1097
    .line 1098
    aget-byte v3, v2, v12

    .line 1099
    .line 1100
    and-int/2addr v3, v8

    .line 1101
    const/16 v30, 0x6

    .line 1102
    .line 1103
    shl-int/lit8 v3, v3, 0x6

    .line 1104
    .line 1105
    aget-byte v2, v2, v28

    .line 1106
    .line 1107
    goto :goto_19

    .line 1108
    :goto_1c
    add-int/2addr v2, v8

    .line 1109
    mul-int/2addr v2, v14

    .line 1110
    int-to-long v2, v2

    .line 1111
    iget-object v6, v0, LG4/j;->l:Lz3/r;

    .line 1112
    .line 1113
    iget v6, v6, Lz3/r;->H:I

    .line 1114
    .line 1115
    invoke-static {v6, v2, v3}, LC3/d0;->T(IJ)J

    .line 1116
    .line 1117
    .line 1118
    move-result-wide v2

    .line 1119
    invoke-static {v2, v3}, LYf/b;->i1(J)I

    .line 1120
    .line 1121
    .line 1122
    move-result v2

    .line 1123
    int-to-long v2, v2

    .line 1124
    iput-wide v2, v0, LG4/j;->k:J

    .line 1125
    .line 1126
    const/4 v2, 0x0

    .line 1127
    invoke-virtual {v7, v2}, LC3/K;->N(I)V

    .line 1128
    .line 1129
    .line 1130
    iget-object v2, v0, LG4/j;->g:LZ3/M;

    .line 1131
    .line 1132
    invoke-interface {v2, v4, v7}, LZ3/M;->b(ILC3/K;)V

    .line 1133
    .line 1134
    .line 1135
    const/4 v2, 0x6

    .line 1136
    iput v2, v0, LG4/j;->h:I

    .line 1137
    .line 1138
    goto/16 :goto_14

    .line 1139
    .line 1140
    :pswitch_6
    move/from16 v5, v23

    .line 1141
    .line 1142
    :goto_1d
    invoke-virtual {v1}, LC3/K;->a()I

    .line 1143
    .line 1144
    .line 1145
    move-result v2

    .line 1146
    if-lez v2, :cond_32

    .line 1147
    .line 1148
    iget v2, v0, LG4/j;->j:I

    .line 1149
    .line 1150
    const/16 v29, 0x8

    .line 1151
    .line 1152
    shl-int/lit8 v2, v2, 0x8

    .line 1153
    .line 1154
    iput v2, v0, LG4/j;->j:I

    .line 1155
    .line 1156
    invoke-virtual {v1}, LC3/K;->A()I

    .line 1157
    .line 1158
    .line 1159
    move-result v3

    .line 1160
    or-int/2addr v2, v3

    .line 1161
    iput v2, v0, LG4/j;->j:I

    .line 1162
    .line 1163
    invoke-static {v2}, LZ3/m;->b(I)I

    .line 1164
    .line 1165
    .line 1166
    move-result v2

    .line 1167
    iput v2, v0, LG4/j;->n:I

    .line 1168
    .line 1169
    if-eqz v2, :cond_31

    .line 1170
    .line 1171
    iget-object v3, v7, LC3/K;->a:[B

    .line 1172
    .line 1173
    iget v4, v0, LG4/j;->j:I

    .line 1174
    .line 1175
    const/16 v26, 0x18

    .line 1176
    .line 1177
    shr-int/lit8 v6, v4, 0x18

    .line 1178
    .line 1179
    and-int/lit16 v6, v6, 0xff

    .line 1180
    .line 1181
    int-to-byte v6, v6

    .line 1182
    const/16 v31, 0x0

    .line 1183
    .line 1184
    aput-byte v6, v3, v31

    .line 1185
    .line 1186
    shr-int/lit8 v6, v4, 0x10

    .line 1187
    .line 1188
    and-int/lit16 v6, v6, 0xff

    .line 1189
    .line 1190
    int-to-byte v6, v6

    .line 1191
    aput-byte v6, v3, v8

    .line 1192
    .line 1193
    const/16 v29, 0x8

    .line 1194
    .line 1195
    shr-int/lit8 v6, v4, 0x8

    .line 1196
    .line 1197
    and-int/lit16 v6, v6, 0xff

    .line 1198
    .line 1199
    int-to-byte v6, v6

    .line 1200
    aput-byte v6, v3, v10

    .line 1201
    .line 1202
    and-int/lit16 v4, v4, 0xff

    .line 1203
    .line 1204
    int-to-byte v4, v4

    .line 1205
    const/4 v9, 0x3

    .line 1206
    aput-byte v4, v3, v9

    .line 1207
    .line 1208
    const/4 v4, 0x4

    .line 1209
    iput v4, v0, LG4/j;->i:I

    .line 1210
    .line 1211
    const/4 v3, 0x0

    .line 1212
    iput v3, v0, LG4/j;->j:I

    .line 1213
    .line 1214
    if-eq v2, v9, :cond_30

    .line 1215
    .line 1216
    if-ne v2, v4, :cond_2e

    .line 1217
    .line 1218
    goto :goto_1e

    .line 1219
    :cond_2e
    if-ne v2, v8, :cond_2f

    .line 1220
    .line 1221
    iput v8, v0, LG4/j;->h:I

    .line 1222
    .line 1223
    goto/16 :goto_0

    .line 1224
    .line 1225
    :cond_2f
    iput v10, v0, LG4/j;->h:I

    .line 1226
    .line 1227
    goto/16 :goto_0

    .line 1228
    .line 1229
    :cond_30
    :goto_1e
    iput v4, v0, LG4/j;->h:I

    .line 1230
    .line 1231
    goto/16 :goto_0

    .line 1232
    .line 1233
    :cond_31
    const/16 v26, 0x18

    .line 1234
    .line 1235
    const/16 v29, 0x8

    .line 1236
    .line 1237
    goto :goto_1d

    .line 1238
    :cond_32
    const/16 v26, 0x18

    .line 1239
    .line 1240
    const/16 v29, 0x8

    .line 1241
    .line 1242
    goto/16 :goto_14

    .line 1243
    .line 1244
    :cond_33
    return-void

    .line 1245
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(LZ3/p;LG4/K$c;)V
    .locals 1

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
    iput-object v0, p0, LG4/j;->f:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 12
    .line 13
    .line 14
    iget p2, p2, LG4/K$c;->d:I

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-interface {p1, p2, v0}, LZ3/p;->track(II)LZ3/M;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, LG4/j;->g:LZ3/M;

    .line 22
    .line 23
    return-void
.end method

.method public final e(LZ3/m$a;)V
    .locals 4

    .line 1
    const v0, -0x7fffffff

    .line 2
    .line 3
    .line 4
    iget v1, p1, LZ3/m$a;->b:I

    .line 5
    .line 6
    if-eq v1, v0, :cond_3

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iget v2, p1, LZ3/m$a;->c:I

    .line 10
    .line 11
    if-ne v2, v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, LG4/j;->l:Lz3/r;

    .line 15
    .line 16
    iget-object p1, p1, LZ3/m$a;->a:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget v3, v0, Lz3/r;->G:I

    .line 21
    .line 22
    if-ne v2, v3, :cond_1

    .line 23
    .line 24
    iget v3, v0, Lz3/r;->H:I

    .line 25
    .line 26
    if-ne v1, v3, :cond_1

    .line 27
    .line 28
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, LG4/j;->l:Lz3/r;

    .line 37
    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    new-instance v0, Lz3/r$a;

    .line 41
    .line 42
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {v0}, Lz3/r;->a()Lz3/r$a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :goto_0
    iget-object v3, p0, LG4/j;->f:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v3, v0, Lz3/r$a;->a:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v3, p0, LG4/j;->e:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v3}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iput-object v3, v0, Lz3/r$a;->m:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 67
    .line 68
    iput v2, v0, Lz3/r$a;->F:I

    .line 69
    .line 70
    iput v1, v0, Lz3/r$a;->G:I

    .line 71
    .line 72
    iget-object p1, p0, LG4/j;->c:Ljava/lang/String;

    .line 73
    .line 74
    iput-object p1, v0, Lz3/r$a;->d:Ljava/lang/String;

    .line 75
    .line 76
    iget p1, p0, LG4/j;->d:I

    .line 77
    .line 78
    iput p1, v0, Lz3/r$a;->f:I

    .line 79
    .line 80
    new-instance p1, Lz3/r;

    .line 81
    .line 82
    invoke-direct {p1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, LG4/j;->l:Lz3/r;

    .line 86
    .line 87
    iget-object p0, p0, LG4/j;->g:LZ3/M;

    .line 88
    .line 89
    invoke-interface {p0, p1}, LZ3/M;->f(Lz3/r;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    :goto_1
    return-void
.end method

.method public final packetStarted(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LG4/j;->q:J

    .line 2
    .line 3
    return-void
.end method

.method public final seek()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LG4/j;->h:I

    .line 3
    .line 4
    iput v0, p0, LG4/j;->i:I

    .line 5
    .line 6
    iput v0, p0, LG4/j;->j:I

    .line 7
    .line 8
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v1, p0, LG4/j;->q:J

    .line 14
    .line 15
    iget-object p0, p0, LG4/j;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
