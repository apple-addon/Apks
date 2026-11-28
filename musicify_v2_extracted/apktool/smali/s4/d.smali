.class public final Ls4/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:J

.field public final b:LC3/K;

.field public final c:LZ3/D$a;

.field public final d:LZ3/z;

.field public final e:LZ3/B;

.field public final f:LZ3/l;

.field public g:LZ3/p;

.field public h:LZ3/M;

.field public i:LZ3/M;

.field public j:I

.field public k:Lz3/z;

.field public l:Lz3/z;

.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:I

.field public r:Ls4/f;

.field public s:Z

.field public t:Z

.field public u:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Ls4/d;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    invoke-direct {p0, v0, v1}, Ls4/d;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Ls4/d;->a:J

    .line 5
    new-instance p1, LC3/K;

    const/16 p2, 0xa

    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    iput-object p1, p0, Ls4/d;->b:LC3/K;

    .line 6
    new-instance p1, LZ3/D$a;

    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Ls4/d;->c:LZ3/D$a;

    .line 9
    new-instance p1, LZ3/z;

    invoke-direct {p1}, LZ3/z;-><init>()V

    iput-object p1, p0, Ls4/d;->d:LZ3/z;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    iput-wide p1, p0, Ls4/d;->m:J

    .line 11
    new-instance p1, LZ3/B;

    invoke-direct {p1}, LZ3/B;-><init>()V

    iput-object p1, p0, Ls4/d;->e:LZ3/B;

    .line 12
    new-instance p1, LZ3/l;

    invoke-direct {p1}, LZ3/l;-><init>()V

    iput-object p1, p0, Ls4/d;->f:LZ3/l;

    .line 13
    iput-object p1, p0, Ls4/d;->i:LZ3/M;

    const-wide/16 p1, -0x1

    .line 14
    iput-wide p1, p0, Ls4/d;->p:J

    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 2

    .line 1
    iput-object p1, p0, Ls4/d;->g:LZ3/p;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Ls4/d;->h:LZ3/M;

    .line 10
    .line 11
    iput-object p1, p0, Ls4/d;->i:LZ3/M;

    .line 12
    .line 13
    iget-object p0, p0, Ls4/d;->g:LZ3/p;

    .line 14
    .line 15
    invoke-interface {p0}, LZ3/p;->endTracks()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, LZ3/j;

    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Ls4/d;->h(LZ3/j;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 52
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, Ls4/d;->b:LC3/K;

    .line 4
    .line 5
    iget-object v4, v0, Ls4/d;->c:LZ3/D$a;

    .line 6
    .line 7
    const/4 v7, 0x4

    .line 8
    const/4 v8, 0x1

    .line 9
    iget-object v9, v0, Ls4/d;->h:LZ3/M;

    .line 10
    .line 11
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget v9, LC3/d0;->a:I

    .line 15
    .line 16
    iget v9, v0, Ls4/d;->j:I

    .line 17
    .line 18
    const/4 v13, 0x0

    .line 19
    if-nez v9, :cond_0

    .line 20
    .line 21
    :try_start_0
    move-object/from16 v9, p1

    .line 22
    .line 23
    check-cast v9, LZ3/j;

    .line 24
    .line 25
    invoke-virtual {v0, v9, v13}, Ls4/d;->h(LZ3/j;Z)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-object v8, v4

    .line 30
    const/16 p2, 0x0

    .line 31
    .line 32
    const/4 v11, -0x1

    .line 33
    const/4 v13, -0x1

    .line 34
    const-wide/32 v22, 0xf4240

    .line 35
    .line 36
    .line 37
    goto/16 :goto_2d

    .line 38
    .line 39
    :cond_0
    :goto_0
    iget-object v9, v0, Ls4/d;->r:Ls4/f;

    .line 40
    .line 41
    const-wide/32 v22, 0xf4240

    .line 42
    .line 43
    .line 44
    if-nez v9, :cond_38

    .line 45
    .line 46
    new-instance v9, LC3/K;

    .line 47
    .line 48
    const/16 p2, 0x0

    .line 49
    .line 50
    iget v6, v4, LZ3/D$a;->c:I

    .line 51
    .line 52
    invoke-direct {v9, v6}, LC3/K;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iget-object v6, v9, LC3/K;->a:[B

    .line 56
    .line 57
    const-wide/16 v24, 0x0

    .line 58
    .line 59
    iget v11, v4, LZ3/D$a;->c:I

    .line 60
    .line 61
    move-object/from16 v12, p1

    .line 62
    .line 63
    check-cast v12, LZ3/j;

    .line 64
    .line 65
    invoke-virtual {v12, v6, v13, v11, v13}, LZ3/j;->peekFully([BIIZ)Z

    .line 66
    .line 67
    .line 68
    iget v6, v4, LZ3/D$a;->a:I

    .line 69
    .line 70
    and-int/2addr v6, v8

    .line 71
    const/16 v11, 0x15

    .line 72
    .line 73
    const/16 v12, 0x24

    .line 74
    .line 75
    if-eqz v6, :cond_1

    .line 76
    .line 77
    iget v6, v4, LZ3/D$a;->e:I

    .line 78
    .line 79
    if-eq v6, v8, :cond_3

    .line 80
    .line 81
    move v11, v12

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iget v6, v4, LZ3/D$a;->e:I

    .line 84
    .line 85
    if-eq v6, v8, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    const/16 v11, 0xd

    .line 89
    .line 90
    :cond_3
    :goto_1
    iget v6, v9, LC3/K;->c:I

    .line 91
    .line 92
    const/16 v16, 0x0

    .line 93
    .line 94
    add-int/lit8 v5, v11, 0x4

    .line 95
    .line 96
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    const v14, 0x56425249

    .line 102
    .line 103
    .line 104
    const v15, 0x496e666f

    .line 105
    .line 106
    .line 107
    const v10, 0x58696e67

    .line 108
    .line 109
    .line 110
    if-lt v6, v5, :cond_4

    .line 111
    .line 112
    invoke-virtual {v9, v11}, LC3/K;->N(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v9}, LC3/K;->m()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eq v5, v10, :cond_6

    .line 120
    .line 121
    if-ne v5, v15, :cond_4

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    iget v5, v9, LC3/K;->c:I

    .line 125
    .line 126
    const/16 v6, 0x28

    .line 127
    .line 128
    if-lt v5, v6, :cond_5

    .line 129
    .line 130
    invoke-virtual {v9, v12}, LC3/K;->N(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v9}, LC3/K;->m()I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-ne v5, v14, :cond_5

    .line 138
    .line 139
    move v5, v14

    .line 140
    goto :goto_2

    .line 141
    :cond_5
    move v5, v13

    .line 142
    :cond_6
    :goto_2
    iget-object v6, v0, Ls4/d;->d:LZ3/z;

    .line 143
    .line 144
    const-wide/16 v19, 0x1

    .line 145
    .line 146
    if-eq v5, v15, :cond_7

    .line 147
    .line 148
    if-eq v5, v14, :cond_8

    .line 149
    .line 150
    if-eq v5, v10, :cond_7

    .line 151
    .line 152
    move-object/from16 v3, p1

    .line 153
    .line 154
    check-cast v3, LZ3/j;

    .line 155
    .line 156
    iput v13, v3, LZ3/j;->f:I

    .line 157
    .line 158
    move-object/from16 v28, p2

    .line 159
    .line 160
    move-object/from16 v39, v2

    .line 161
    .line 162
    move-object v8, v4

    .line 163
    goto/16 :goto_19

    .line 164
    .line 165
    :cond_7
    move-object/from16 v39, v2

    .line 166
    .line 167
    move-object v8, v4

    .line 168
    const-wide/16 v26, -0x1

    .line 169
    .line 170
    goto/16 :goto_6

    .line 171
    .line 172
    :cond_8
    move-object/from16 v5, p1

    .line 173
    .line 174
    check-cast v5, LZ3/j;

    .line 175
    .line 176
    iget-wide v14, v5, LZ3/j;->d:J

    .line 177
    .line 178
    const/4 v10, 0x6

    .line 179
    invoke-virtual {v9, v10}, LC3/K;->O(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v9}, LC3/K;->m()I

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    const-wide/16 v26, -0x1

    .line 187
    .line 188
    iget v11, v4, LZ3/D$a;->c:I

    .line 189
    .line 190
    int-to-long v11, v11

    .line 191
    add-long v33, v14, v11

    .line 192
    .line 193
    int-to-long v10, v10

    .line 194
    add-long v10, v33, v10

    .line 195
    .line 196
    invoke-virtual {v9}, LC3/K;->m()I

    .line 197
    .line 198
    .line 199
    move-result v12

    .line 200
    if-gtz v12, :cond_9

    .line 201
    .line 202
    move-object/from16 v28, p2

    .line 203
    .line 204
    move-object/from16 v39, v2

    .line 205
    .line 206
    move-object v8, v4

    .line 207
    goto/16 :goto_5

    .line 208
    .line 209
    :cond_9
    iget v13, v4, LZ3/D$a;->d:I

    .line 210
    .line 211
    int-to-long v7, v12

    .line 212
    iget v12, v4, LZ3/D$a;->g:I

    .line 213
    .line 214
    move-object/from16 v39, v4

    .line 215
    .line 216
    int-to-long v3, v12

    .line 217
    mul-long/2addr v7, v3

    .line 218
    sub-long v7, v7, v19

    .line 219
    .line 220
    invoke-static {v13, v7, v8}, LC3/d0;->T(IJ)J

    .line 221
    .line 222
    .line 223
    move-result-wide v31

    .line 224
    invoke-virtual {v9}, LC3/K;->H()I

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    invoke-virtual {v9}, LC3/K;->H()I

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    invoke-virtual {v9}, LC3/K;->H()I

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    const/4 v8, 0x2

    .line 237
    invoke-virtual {v9, v8}, LC3/K;->O(I)V

    .line 238
    .line 239
    .line 240
    move-object/from16 v8, v39

    .line 241
    .line 242
    iget v12, v8, LZ3/D$a;->c:I

    .line 243
    .line 244
    int-to-long v12, v12

    .line 245
    add-long/2addr v14, v12

    .line 246
    new-array v12, v3, [J

    .line 247
    .line 248
    new-array v13, v3, [J

    .line 249
    .line 250
    move-object/from16 v29, v12

    .line 251
    .line 252
    const/4 v12, 0x0

    .line 253
    :goto_3
    if-ge v12, v3, :cond_e

    .line 254
    .line 255
    move-object/from16 v39, v2

    .line 256
    .line 257
    int-to-long v1, v12

    .line 258
    mul-long v1, v1, v31

    .line 259
    .line 260
    move-wide/from16 v19, v1

    .line 261
    .line 262
    int-to-long v1, v3

    .line 263
    div-long v1, v19, v1

    .line 264
    .line 265
    aput-wide v1, v29, v12

    .line 266
    .line 267
    aput-wide v14, v13, v12

    .line 268
    .line 269
    const/4 v1, 0x1

    .line 270
    if-eq v7, v1, :cond_d

    .line 271
    .line 272
    const/4 v1, 0x2

    .line 273
    if-eq v7, v1, :cond_c

    .line 274
    .line 275
    const/4 v1, 0x3

    .line 276
    if-eq v7, v1, :cond_b

    .line 277
    .line 278
    const/4 v1, 0x4

    .line 279
    if-eq v7, v1, :cond_a

    .line 280
    .line 281
    move-object/from16 v28, p2

    .line 282
    .line 283
    goto :goto_5

    .line 284
    :cond_a
    invoke-virtual {v9}, LC3/K;->E()I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    goto :goto_4

    .line 289
    :cond_b
    invoke-virtual {v9}, LC3/K;->D()I

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    goto :goto_4

    .line 294
    :cond_c
    invoke-virtual {v9}, LC3/K;->H()I

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    goto :goto_4

    .line 299
    :cond_d
    invoke-virtual {v9}, LC3/K;->A()I

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    :goto_4
    int-to-long v1, v1

    .line 304
    move-wide/from16 v19, v1

    .line 305
    .line 306
    int-to-long v1, v4

    .line 307
    mul-long v1, v1, v19

    .line 308
    .line 309
    add-long/2addr v14, v1

    .line 310
    const/16 v38, 0x1

    .line 311
    .line 312
    add-int/lit8 v12, v12, 0x1

    .line 313
    .line 314
    move-object/from16 v2, v39

    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_e
    move-object/from16 v39, v2

    .line 318
    .line 319
    iget-wide v1, v5, LZ3/j;->c:J

    .line 320
    .line 321
    cmp-long v3, v1, v26

    .line 322
    .line 323
    const-string v4, ", "

    .line 324
    .line 325
    if-eqz v3, :cond_f

    .line 326
    .line 327
    cmp-long v3, v1, v10

    .line 328
    .line 329
    if-eqz v3, :cond_f

    .line 330
    .line 331
    const-string v3, "VBRI data size mismatch: "

    .line 332
    .line 333
    invoke-static {v1, v2, v3, v4}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-virtual {v1, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    :cond_f
    cmp-long v1, v10, v14

    .line 348
    .line 349
    if-eqz v1, :cond_10

    .line 350
    .line 351
    const-string v1, "VBRI bytes and ToC mismatch (using max): "

    .line 352
    .line 353
    invoke-static {v10, v11, v1, v4}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-virtual {v1, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    const-string v2, "\nSeeking will be inaccurate."

    .line 361
    .line 362
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    invoke-static {v10, v11, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 373
    .line 374
    .line 375
    move-result-wide v10

    .line 376
    :cond_10
    move-wide/from16 v35, v10

    .line 377
    .line 378
    new-instance v28, Ls4/g;

    .line 379
    .line 380
    iget v1, v8, LZ3/D$a;->f:I

    .line 381
    .line 382
    move/from16 v37, v1

    .line 383
    .line 384
    move-object/from16 v30, v13

    .line 385
    .line 386
    invoke-direct/range {v28 .. v37}, Ls4/g;-><init>([J[JJJJI)V

    .line 387
    .line 388
    .line 389
    :goto_5
    iget v1, v8, LZ3/D$a;->c:I

    .line 390
    .line 391
    const/4 v2, 0x0

    .line 392
    invoke-virtual {v5, v1, v2}, LZ3/j;->h(IZ)Z

    .line 393
    .line 394
    .line 395
    goto/16 :goto_19

    .line 396
    .line 397
    :goto_6
    invoke-virtual {v9}, LC3/K;->m()I

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    const/16 v38, 0x1

    .line 402
    .line 403
    and-int/lit8 v2, v1, 0x1

    .line 404
    .line 405
    if-eqz v2, :cond_11

    .line 406
    .line 407
    invoke-virtual {v9}, LC3/K;->E()I

    .line 408
    .line 409
    .line 410
    move-result v2

    .line 411
    :goto_7
    const/16 v28, 0x2

    .line 412
    .line 413
    goto :goto_8

    .line 414
    :cond_11
    const/4 v2, -0x1

    .line 415
    goto :goto_7

    .line 416
    :goto_8
    and-int/lit8 v3, v1, 0x2

    .line 417
    .line 418
    if-eqz v3, :cond_12

    .line 419
    .line 420
    invoke-virtual {v9}, LC3/K;->C()J

    .line 421
    .line 422
    .line 423
    move-result-wide v3

    .line 424
    :goto_9
    const/4 v7, 0x4

    .line 425
    goto :goto_a

    .line 426
    :cond_12
    move-wide/from16 v3, v26

    .line 427
    .line 428
    goto :goto_9

    .line 429
    :goto_a
    and-int/lit8 v11, v1, 0x4

    .line 430
    .line 431
    if-ne v11, v7, :cond_14

    .line 432
    .line 433
    const/16 v7, 0x64

    .line 434
    .line 435
    new-array v11, v7, [J

    .line 436
    .line 437
    const/4 v12, 0x0

    .line 438
    :goto_b
    if-ge v12, v7, :cond_13

    .line 439
    .line 440
    invoke-virtual {v9}, LC3/K;->A()I

    .line 441
    .line 442
    .line 443
    move-result v13

    .line 444
    int-to-long v13, v13

    .line 445
    aput-wide v13, v11, v12

    .line 446
    .line 447
    const/16 v38, 0x1

    .line 448
    .line 449
    add-int/lit8 v12, v12, 0x1

    .line 450
    .line 451
    goto :goto_b

    .line 452
    :cond_13
    move-object/from16 v49, v11

    .line 453
    .line 454
    goto :goto_c

    .line 455
    :cond_14
    move-object/from16 v49, p2

    .line 456
    .line 457
    :goto_c
    and-int/lit8 v1, v1, 0x8

    .line 458
    .line 459
    if-eqz v1, :cond_15

    .line 460
    .line 461
    const/4 v1, 0x4

    .line 462
    invoke-virtual {v9, v1}, LC3/K;->O(I)V

    .line 463
    .line 464
    .line 465
    :cond_15
    invoke-virtual {v9}, LC3/K;->a()I

    .line 466
    .line 467
    .line 468
    move-result v1

    .line 469
    const/16 v7, 0x18

    .line 470
    .line 471
    if-lt v1, v7, :cond_17

    .line 472
    .line 473
    const/16 v1, 0xb

    .line 474
    .line 475
    invoke-virtual {v9, v1}, LC3/K;->O(I)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v9}, LC3/K;->m()I

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    invoke-virtual {v9}, LC3/K;->H()I

    .line 487
    .line 488
    .line 489
    move-result v7

    .line 490
    invoke-virtual {v9}, LC3/K;->H()I

    .line 491
    .line 492
    .line 493
    move-result v11

    .line 494
    invoke-static {v7}, Ls4/e$a;->a(I)Ls4/e$a;

    .line 495
    .line 496
    .line 497
    move-result-object v7

    .line 498
    invoke-static {v11}, Ls4/e$a;->a(I)Ls4/e$a;

    .line 499
    .line 500
    .line 501
    move-result-object v11

    .line 502
    const/4 v12, 0x0

    .line 503
    cmpg-float v12, v1, v12

    .line 504
    .line 505
    if-gtz v12, :cond_16

    .line 506
    .line 507
    if-nez v7, :cond_16

    .line 508
    .line 509
    if-nez v11, :cond_16

    .line 510
    .line 511
    move-object/from16 v12, p2

    .line 512
    .line 513
    :goto_d
    const/4 v1, 0x2

    .line 514
    goto :goto_e

    .line 515
    :cond_16
    new-instance v12, Ls4/e;

    .line 516
    .line 517
    invoke-direct {v12, v1, v7, v11}, Ls4/e;-><init>(FLs4/e$a;Ls4/e$a;)V

    .line 518
    .line 519
    .line 520
    goto :goto_d

    .line 521
    :goto_e
    invoke-virtual {v9, v1}, LC3/K;->O(I)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v9}, LC3/K;->D()I

    .line 525
    .line 526
    .line 527
    move-result v1

    .line 528
    const v7, 0xfff000

    .line 529
    .line 530
    .line 531
    and-int/2addr v7, v1

    .line 532
    shr-int/lit8 v7, v7, 0xc

    .line 533
    .line 534
    and-int/lit16 v1, v1, 0xfff

    .line 535
    .line 536
    goto :goto_f

    .line 537
    :cond_17
    move-object/from16 v12, p2

    .line 538
    .line 539
    const/4 v1, -0x1

    .line 540
    const/4 v7, -0x1

    .line 541
    :goto_f
    int-to-long v13, v2

    .line 542
    iget v2, v8, LZ3/D$a;->c:I

    .line 543
    .line 544
    iget v9, v8, LZ3/D$a;->d:I

    .line 545
    .line 546
    iget v11, v8, LZ3/D$a;->f:I

    .line 547
    .line 548
    iget v15, v8, LZ3/D$a;->g:I

    .line 549
    .line 550
    iget v10, v6, LZ3/z;->a:I

    .line 551
    .line 552
    move/from16 v46, v11

    .line 553
    .line 554
    const/4 v11, -0x1

    .line 555
    if-eq v10, v11, :cond_18

    .line 556
    .line 557
    iget v10, v6, LZ3/z;->b:I

    .line 558
    .line 559
    if-eq v10, v11, :cond_18

    .line 560
    .line 561
    goto :goto_10

    .line 562
    :cond_18
    if-eq v7, v11, :cond_19

    .line 563
    .line 564
    if-eq v1, v11, :cond_19

    .line 565
    .line 566
    iput v7, v6, LZ3/z;->a:I

    .line 567
    .line 568
    iput v1, v6, LZ3/z;->b:I

    .line 569
    .line 570
    :cond_19
    :goto_10
    if-eqz v12, :cond_1a

    .line 571
    .line 572
    new-instance v1, Lz3/z;

    .line 573
    .line 574
    const/4 v7, 0x1

    .line 575
    new-array v10, v7, [Lz3/z$a;

    .line 576
    .line 577
    aput-object v12, v10, v16

    .line 578
    .line 579
    invoke-direct {v1, v10}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 580
    .line 581
    .line 582
    goto :goto_11

    .line 583
    :cond_1a
    move-object/from16 v1, p2

    .line 584
    .line 585
    :goto_11
    iput-object v1, v0, Ls4/d;->l:Lz3/z;

    .line 586
    .line 587
    move-object/from16 v1, p1

    .line 588
    .line 589
    check-cast v1, LZ3/j;

    .line 590
    .line 591
    iget-wide v10, v1, LZ3/j;->d:J

    .line 592
    .line 593
    const/4 v7, 0x0

    .line 594
    invoke-virtual {v1, v2, v7}, LZ3/j;->h(IZ)Z

    .line 595
    .line 596
    .line 597
    move/from16 v43, v2

    .line 598
    .line 599
    iget-wide v1, v1, LZ3/j;->c:J

    .line 600
    .line 601
    const v7, 0x58696e67

    .line 602
    .line 603
    .line 604
    if-ne v5, v7, :cond_20

    .line 605
    .line 606
    cmp-long v5, v13, v26

    .line 607
    .line 608
    if-eqz v5, :cond_1b

    .line 609
    .line 610
    cmp-long v5, v13, v24

    .line 611
    .line 612
    if-nez v5, :cond_1c

    .line 613
    .line 614
    :cond_1b
    move-wide/from16 v28, v1

    .line 615
    .line 616
    goto :goto_12

    .line 617
    :cond_1c
    move-wide/from16 v28, v1

    .line 618
    .line 619
    int-to-long v1, v15

    .line 620
    mul-long/2addr v13, v1

    .line 621
    sub-long v13, v13, v19

    .line 622
    .line 623
    invoke-static {v9, v13, v14}, LC3/d0;->T(IJ)J

    .line 624
    .line 625
    .line 626
    move-result-wide v1

    .line 627
    move-wide/from16 v44, v1

    .line 628
    .line 629
    goto :goto_13

    .line 630
    :goto_12
    move-wide/from16 v44, v17

    .line 631
    .line 632
    :goto_13
    cmp-long v1, v44, v17

    .line 633
    .line 634
    if-nez v1, :cond_1e

    .line 635
    .line 636
    :cond_1d
    :goto_14
    move-object/from16 v28, p2

    .line 637
    .line 638
    goto/16 :goto_19

    .line 639
    .line 640
    :cond_1e
    cmp-long v1, v3, v26

    .line 641
    .line 642
    if-eqz v1, :cond_1f

    .line 643
    .line 644
    cmp-long v1, v28, v26

    .line 645
    .line 646
    if-eqz v1, :cond_1f

    .line 647
    .line 648
    add-long v1, v10, v3

    .line 649
    .line 650
    cmp-long v1, v1, v28

    .line 651
    .line 652
    if-eqz v1, :cond_1f

    .line 653
    .line 654
    sub-long v1, v28, v10

    .line 655
    .line 656
    const-string v5, "Data size mismatch between stream ("

    .line 657
    .line 658
    const-string v7, ") and Xing frame ("

    .line 659
    .line 660
    invoke-static {v1, v2, v5, v7}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 661
    .line 662
    .line 663
    move-result-object v5

    .line 664
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    const-string v7, "), using smaller value."

    .line 668
    .line 669
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 673
    .line 674
    .line 675
    move-result-object v5

    .line 676
    invoke-static {v5}, LC3/x;->f(Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 680
    .line 681
    .line 682
    move-result-wide v3

    .line 683
    :cond_1f
    move-wide/from16 v47, v3

    .line 684
    .line 685
    new-instance v40, Ls4/h;

    .line 686
    .line 687
    move-wide/from16 v41, v10

    .line 688
    .line 689
    invoke-direct/range {v40 .. v49}, Ls4/h;-><init>(JIJIJ[J)V

    .line 690
    .line 691
    .line 692
    move-object/from16 v28, v40

    .line 693
    .line 694
    goto :goto_19

    .line 695
    :cond_20
    move-wide/from16 v28, v1

    .line 696
    .line 697
    move-wide/from16 v41, v10

    .line 698
    .line 699
    move/from16 v1, v43

    .line 700
    .line 701
    cmp-long v2, v13, v26

    .line 702
    .line 703
    if-eqz v2, :cond_22

    .line 704
    .line 705
    cmp-long v2, v13, v24

    .line 706
    .line 707
    if-nez v2, :cond_21

    .line 708
    .line 709
    goto :goto_15

    .line 710
    :cond_21
    int-to-long v10, v15

    .line 711
    mul-long/2addr v10, v13

    .line 712
    sub-long v10, v10, v19

    .line 713
    .line 714
    invoke-static {v9, v10, v11}, LC3/d0;->T(IJ)J

    .line 715
    .line 716
    .line 717
    move-result-wide v9

    .line 718
    move-wide/from16 v34, v9

    .line 719
    .line 720
    goto :goto_16

    .line 721
    :cond_22
    :goto_15
    move-wide/from16 v34, v17

    .line 722
    .line 723
    :goto_16
    cmp-long v2, v34, v17

    .line 724
    .line 725
    if-nez v2, :cond_23

    .line 726
    .line 727
    goto :goto_14

    .line 728
    :cond_23
    cmp-long v2, v3, v26

    .line 729
    .line 730
    if-eqz v2, :cond_24

    .line 731
    .line 732
    add-long v9, v41, v3

    .line 733
    .line 734
    int-to-long v11, v1

    .line 735
    sub-long/2addr v3, v11

    .line 736
    move-wide/from16 v44, v9

    .line 737
    .line 738
    :goto_17
    move-wide/from16 v30, v3

    .line 739
    .line 740
    goto :goto_18

    .line 741
    :cond_24
    cmp-long v2, v28, v26

    .line 742
    .line 743
    if-eqz v2, :cond_1d

    .line 744
    .line 745
    sub-long v2, v28, v41

    .line 746
    .line 747
    int-to-long v4, v1

    .line 748
    sub-long v3, v2, v4

    .line 749
    .line 750
    move-wide/from16 v44, v28

    .line 751
    .line 752
    goto :goto_17

    .line 753
    :goto_18
    sget-object v36, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 754
    .line 755
    const-wide/32 v32, 0x7a1200

    .line 756
    .line 757
    .line 758
    invoke-static/range {v30 .. v36}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 759
    .line 760
    .line 761
    move-result-wide v2

    .line 762
    move-wide/from16 v4, v30

    .line 763
    .line 764
    move-object/from16 v7, v36

    .line 765
    .line 766
    invoke-static {v2, v3}, LYf/b;->i1(J)I

    .line 767
    .line 768
    .line 769
    move-result v48

    .line 770
    invoke-static {v4, v5, v13, v14, v7}, LWf/c;->b(JJLjava/math/RoundingMode;)J

    .line 771
    .line 772
    .line 773
    move-result-wide v2

    .line 774
    invoke-static {v2, v3}, LYf/b;->i1(J)I

    .line 775
    .line 776
    .line 777
    move-result v49

    .line 778
    new-instance v43, Ls4/a;

    .line 779
    .line 780
    int-to-long v1, v1

    .line 781
    add-long v46, v41, v1

    .line 782
    .line 783
    const/16 v51, 0x1

    .line 784
    .line 785
    const/16 v50, 0x0

    .line 786
    .line 787
    invoke-direct/range {v43 .. v51}, Ls4/a;-><init>(JJIIZZ)V

    .line 788
    .line 789
    .line 790
    move-object/from16 v28, v43

    .line 791
    .line 792
    :goto_19
    iget-object v1, v0, Ls4/d;->k:Lz3/z;

    .line 793
    .line 794
    move-object/from16 v2, p1

    .line 795
    .line 796
    check-cast v2, LZ3/j;

    .line 797
    .line 798
    iget-wide v3, v2, LZ3/j;->d:J

    .line 799
    .line 800
    if-nez v1, :cond_25

    .line 801
    .line 802
    :goto_1a
    move-object/from16 v1, p2

    .line 803
    .line 804
    goto/16 :goto_23

    .line 805
    .line 806
    :cond_25
    sget-object v5, LTf/l;->ALWAYS_TRUE:LTf/l;

    .line 807
    .line 808
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 809
    .line 810
    .line 811
    const-class v7, Ln4/k;

    .line 812
    .line 813
    iget-object v9, v1, Lz3/z;->a:[Lz3/z$a;

    .line 814
    .line 815
    array-length v10, v9

    .line 816
    move/from16 v11, v16

    .line 817
    .line 818
    :goto_1b
    if-ge v11, v10, :cond_28

    .line 819
    .line 820
    aget-object v12, v9, v11

    .line 821
    .line 822
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 823
    .line 824
    .line 825
    move-result-object v13

    .line 826
    invoke-virtual {v7, v13}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 827
    .line 828
    .line 829
    move-result v13

    .line 830
    if-eqz v13, :cond_26

    .line 831
    .line 832
    invoke-virtual {v7, v12}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v12

    .line 836
    check-cast v12, Lz3/z$a;

    .line 837
    .line 838
    invoke-interface {v5, v12}, LTf/j;->apply(Ljava/lang/Object;)Z

    .line 839
    .line 840
    .line 841
    move-result v13

    .line 842
    if-eqz v13, :cond_26

    .line 843
    .line 844
    goto :goto_1c

    .line 845
    :cond_26
    move-object/from16 v12, p2

    .line 846
    .line 847
    :goto_1c
    if-eqz v12, :cond_27

    .line 848
    .line 849
    goto :goto_1d

    .line 850
    :cond_27
    const/16 v38, 0x1

    .line 851
    .line 852
    add-int/lit8 v11, v11, 0x1

    .line 853
    .line 854
    goto :goto_1b

    .line 855
    :cond_28
    move-object/from16 v12, p2

    .line 856
    .line 857
    :goto_1d
    check-cast v12, Ln4/k;

    .line 858
    .line 859
    if-nez v12, :cond_29

    .line 860
    .line 861
    goto :goto_1a

    .line 862
    :cond_29
    iget-object v1, v1, Lz3/z;->a:[Lz3/z$a;

    .line 863
    .line 864
    array-length v5, v1

    .line 865
    const/4 v7, 0x0

    .line 866
    :goto_1e
    if-ge v7, v5, :cond_2c

    .line 867
    .line 868
    aget-object v9, v1, v7

    .line 869
    .line 870
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 871
    .line 872
    .line 873
    move-result-object v10

    .line 874
    const-class v11, Ln4/m;

    .line 875
    .line 876
    invoke-virtual {v11, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 877
    .line 878
    .line 879
    move-result v10

    .line 880
    if-eqz v10, :cond_2a

    .line 881
    .line 882
    invoke-virtual {v11, v9}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    move-result-object v9

    .line 886
    check-cast v9, Lz3/z$a;

    .line 887
    .line 888
    move-object v10, v9

    .line 889
    check-cast v10, Ln4/m;

    .line 890
    .line 891
    iget-object v10, v10, Ln4/h;->a:Ljava/lang/String;

    .line 892
    .line 893
    const-string v11, "TLEN"

    .line 894
    .line 895
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 896
    .line 897
    .line 898
    move-result v10

    .line 899
    if-eqz v10, :cond_2a

    .line 900
    .line 901
    goto :goto_1f

    .line 902
    :cond_2a
    move-object/from16 v9, p2

    .line 903
    .line 904
    :goto_1f
    if-eqz v9, :cond_2b

    .line 905
    .line 906
    goto :goto_20

    .line 907
    :cond_2b
    const/16 v38, 0x1

    .line 908
    .line 909
    add-int/lit8 v7, v7, 0x1

    .line 910
    .line 911
    goto :goto_1e

    .line 912
    :cond_2c
    move-object/from16 v9, p2

    .line 913
    .line 914
    :goto_20
    check-cast v9, Ln4/m;

    .line 915
    .line 916
    if-nez v9, :cond_2d

    .line 917
    .line 918
    move-wide/from16 v9, v17

    .line 919
    .line 920
    const/4 v7, 0x0

    .line 921
    goto :goto_21

    .line 922
    :cond_2d
    iget-object v1, v9, Ln4/m;->c:LUf/E;

    .line 923
    .line 924
    const/4 v7, 0x0

    .line 925
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 926
    .line 927
    .line 928
    move-result-object v1

    .line 929
    check-cast v1, Ljava/lang/String;

    .line 930
    .line 931
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 932
    .line 933
    .line 934
    move-result-wide v9

    .line 935
    invoke-static {v9, v10}, LC3/d0;->N(J)J

    .line 936
    .line 937
    .line 938
    move-result-wide v9

    .line 939
    :goto_21
    iget-object v1, v12, Ln4/k;->e:[I

    .line 940
    .line 941
    array-length v5, v1

    .line 942
    const/16 v38, 0x1

    .line 943
    .line 944
    add-int/lit8 v11, v5, 0x1

    .line 945
    .line 946
    new-array v13, v11, [J

    .line 947
    .line 948
    new-array v11, v11, [J

    .line 949
    .line 950
    aput-wide v3, v13, v7

    .line 951
    .line 952
    aput-wide v24, v11, v7

    .line 953
    .line 954
    move-wide/from16 v19, v24

    .line 955
    .line 956
    move/from16 v14, v38

    .line 957
    .line 958
    :goto_22
    if-gt v14, v5, :cond_2e

    .line 959
    .line 960
    add-int/lit8 v15, v14, -0x1

    .line 961
    .line 962
    aget v21, v1, v15

    .line 963
    .line 964
    iget v7, v12, Ln4/k;->c:I

    .line 965
    .line 966
    add-int v7, v7, v21

    .line 967
    .line 968
    move-wide/from16 v29, v3

    .line 969
    .line 970
    int-to-long v3, v7

    .line 971
    add-long v3, v29, v3

    .line 972
    .line 973
    iget-object v7, v12, Ln4/k;->f:[I

    .line 974
    .line 975
    aget v7, v7, v15

    .line 976
    .line 977
    iget v15, v12, Ln4/k;->d:I

    .line 978
    .line 979
    add-int/2addr v15, v7

    .line 980
    move-wide/from16 v29, v3

    .line 981
    .line 982
    int-to-long v3, v15

    .line 983
    add-long v19, v19, v3

    .line 984
    .line 985
    aput-wide v29, v13, v14

    .line 986
    .line 987
    aput-wide v19, v11, v14

    .line 988
    .line 989
    const/16 v38, 0x1

    .line 990
    .line 991
    add-int/lit8 v14, v14, 0x1

    .line 992
    .line 993
    move-wide/from16 v3, v29

    .line 994
    .line 995
    const/4 v7, 0x0

    .line 996
    const/16 v38, 0x1

    .line 997
    .line 998
    goto :goto_22

    .line 999
    :cond_2e
    new-instance v1, Ls4/c;

    .line 1000
    .line 1001
    invoke-direct {v1, v9, v10, v13, v11}, Ls4/c;-><init>(J[J[J)V

    .line 1002
    .line 1003
    .line 1004
    :goto_23
    iget-boolean v3, v0, Ls4/d;->s:Z

    .line 1005
    .line 1006
    if-eqz v3, :cond_2f

    .line 1007
    .line 1008
    new-instance v1, Ls4/f$a;

    .line 1009
    .line 1010
    move-wide/from16 v3, v17

    .line 1011
    .line 1012
    invoke-direct {v1, v3, v4}, LZ3/F$b;-><init>(J)V

    .line 1013
    .line 1014
    .line 1015
    move-object v13, v1

    .line 1016
    move-object/from16 v1, v39

    .line 1017
    .line 1018
    const/4 v7, 0x0

    .line 1019
    goto :goto_26

    .line 1020
    :cond_2f
    move-wide/from16 v3, v17

    .line 1021
    .line 1022
    if-eqz v1, :cond_30

    .line 1023
    .line 1024
    move-object/from16 v28, v1

    .line 1025
    .line 1026
    goto :goto_24

    .line 1027
    :cond_30
    if-eqz v28, :cond_31

    .line 1028
    .line 1029
    goto :goto_24

    .line 1030
    :cond_31
    move-object/from16 v28, p2

    .line 1031
    .line 1032
    :goto_24
    move-object/from16 v1, v39

    .line 1033
    .line 1034
    if-nez v28, :cond_32

    .line 1035
    .line 1036
    iget-object v5, v1, LC3/K;->a:[B

    .line 1037
    .line 1038
    move/from16 v9, v16

    .line 1039
    .line 1040
    const/4 v7, 0x4

    .line 1041
    invoke-virtual {v2, v5, v9, v7, v9}, LZ3/j;->peekFully([BIIZ)Z

    .line 1042
    .line 1043
    .line 1044
    invoke-virtual {v1, v9}, LC3/K;->N(I)V

    .line 1045
    .line 1046
    .line 1047
    invoke-virtual {v1}, LC3/K;->m()I

    .line 1048
    .line 1049
    .line 1050
    move-result v5

    .line 1051
    invoke-virtual {v8, v5}, LZ3/D$a;->a(I)Z

    .line 1052
    .line 1053
    .line 1054
    new-instance v13, Ls4/a;

    .line 1055
    .line 1056
    iget-wide v9, v2, LZ3/j;->d:J

    .line 1057
    .line 1058
    iget v5, v8, LZ3/D$a;->f:I

    .line 1059
    .line 1060
    iget v7, v8, LZ3/D$a;->c:I

    .line 1061
    .line 1062
    const/16 v21, 0x1

    .line 1063
    .line 1064
    iget-wide v14, v2, LZ3/j;->c:J

    .line 1065
    .line 1066
    move/from16 v18, v5

    .line 1067
    .line 1068
    move/from16 v19, v7

    .line 1069
    .line 1070
    move-wide/from16 v16, v9

    .line 1071
    .line 1072
    const/16 v20, 0x0

    .line 1073
    .line 1074
    invoke-direct/range {v13 .. v21}, Ls4/a;-><init>(JJIIZZ)V

    .line 1075
    .line 1076
    .line 1077
    move/from16 v7, v20

    .line 1078
    .line 1079
    goto :goto_25

    .line 1080
    :cond_32
    const/4 v7, 0x0

    .line 1081
    move-object/from16 v13, v28

    .line 1082
    .line 1083
    :goto_25
    invoke-interface {v13}, LZ3/F;->isSeekable()Z

    .line 1084
    .line 1085
    .line 1086
    move-result v5

    .line 1087
    if-nez v5, :cond_33

    .line 1088
    .line 1089
    instance-of v5, v13, Ls4/a;

    .line 1090
    .line 1091
    :cond_33
    invoke-interface {v13}, LZ3/F;->isSeekable()Z

    .line 1092
    .line 1093
    .line 1094
    move-result v5

    .line 1095
    if-nez v5, :cond_34

    .line 1096
    .line 1097
    instance-of v5, v13, Ls4/a;

    .line 1098
    .line 1099
    :cond_34
    iget-object v5, v0, Ls4/d;->h:LZ3/M;

    .line 1100
    .line 1101
    invoke-interface {v13}, LZ3/F;->getDurationUs()J

    .line 1102
    .line 1103
    .line 1104
    move-result-wide v9

    .line 1105
    invoke-interface {v5, v9, v10}, LZ3/M;->g(J)V

    .line 1106
    .line 1107
    .line 1108
    :goto_26
    iput-object v13, v0, Ls4/d;->r:Ls4/f;

    .line 1109
    .line 1110
    iget-object v5, v0, Ls4/d;->g:LZ3/p;

    .line 1111
    .line 1112
    invoke-interface {v5, v13}, LZ3/p;->b(LZ3/F;)V

    .line 1113
    .line 1114
    .line 1115
    iget-object v5, v0, Ls4/d;->k:Lz3/z;

    .line 1116
    .line 1117
    if-eqz v5, :cond_35

    .line 1118
    .line 1119
    iget-object v9, v0, Ls4/d;->l:Lz3/z;

    .line 1120
    .line 1121
    if-eqz v9, :cond_36

    .line 1122
    .line 1123
    invoke-virtual {v5, v9}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v5

    .line 1127
    goto :goto_27

    .line 1128
    :cond_35
    iget-object v5, v0, Ls4/d;->l:Lz3/z;

    .line 1129
    .line 1130
    :cond_36
    :goto_27
    new-instance v9, Lz3/r$a;

    .line 1131
    .line 1132
    invoke-direct {v9}, Lz3/r$a;-><init>()V

    .line 1133
    .line 1134
    .line 1135
    const-string v10, "audio/mpeg"

    .line 1136
    .line 1137
    invoke-static {v10}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v10

    .line 1141
    iput-object v10, v9, Lz3/r$a;->m:Ljava/lang/String;

    .line 1142
    .line 1143
    iget-object v10, v8, LZ3/D$a;->b:Ljava/lang/String;

    .line 1144
    .line 1145
    invoke-static {v10}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v10

    .line 1149
    iput-object v10, v9, Lz3/r$a;->n:Ljava/lang/String;

    .line 1150
    .line 1151
    const/16 v10, 0x1000

    .line 1152
    .line 1153
    iput v10, v9, Lz3/r$a;->o:I

    .line 1154
    .line 1155
    iget v10, v8, LZ3/D$a;->e:I

    .line 1156
    .line 1157
    iput v10, v9, Lz3/r$a;->F:I

    .line 1158
    .line 1159
    iget v10, v8, LZ3/D$a;->d:I

    .line 1160
    .line 1161
    iput v10, v9, Lz3/r$a;->G:I

    .line 1162
    .line 1163
    iget v10, v6, LZ3/z;->a:I

    .line 1164
    .line 1165
    iput v10, v9, Lz3/r$a;->I:I

    .line 1166
    .line 1167
    iget v6, v6, LZ3/z;->b:I

    .line 1168
    .line 1169
    iput v6, v9, Lz3/r$a;->J:I

    .line 1170
    .line 1171
    iput-object v5, v9, Lz3/r$a;->k:Lz3/z;

    .line 1172
    .line 1173
    iget-object v5, v0, Ls4/d;->r:Ls4/f;

    .line 1174
    .line 1175
    invoke-interface {v5}, Ls4/f;->b()I

    .line 1176
    .line 1177
    .line 1178
    move-result v5

    .line 1179
    const v6, -0x7fffffff

    .line 1180
    .line 1181
    .line 1182
    if-eq v5, v6, :cond_37

    .line 1183
    .line 1184
    iget-object v5, v0, Ls4/d;->r:Ls4/f;

    .line 1185
    .line 1186
    invoke-interface {v5}, Ls4/f;->b()I

    .line 1187
    .line 1188
    .line 1189
    move-result v5

    .line 1190
    iput v5, v9, Lz3/r$a;->h:I

    .line 1191
    .line 1192
    :cond_37
    iget-object v5, v0, Ls4/d;->i:LZ3/M;

    .line 1193
    .line 1194
    invoke-static {v9, v5}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 1195
    .line 1196
    .line 1197
    iget-wide v5, v2, LZ3/j;->d:J

    .line 1198
    .line 1199
    iput-wide v5, v0, Ls4/d;->o:J

    .line 1200
    .line 1201
    goto :goto_28

    .line 1202
    :cond_38
    move-object v1, v2

    .line 1203
    move-object v8, v4

    .line 1204
    move v7, v13

    .line 1205
    const/16 p2, 0x0

    .line 1206
    .line 1207
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    const-wide/16 v24, 0x0

    .line 1213
    .line 1214
    iget-wide v5, v0, Ls4/d;->o:J

    .line 1215
    .line 1216
    cmp-long v2, v5, v24

    .line 1217
    .line 1218
    if-eqz v2, :cond_39

    .line 1219
    .line 1220
    move-object/from16 v2, p1

    .line 1221
    .line 1222
    check-cast v2, LZ3/j;

    .line 1223
    .line 1224
    iget-wide v9, v2, LZ3/j;->d:J

    .line 1225
    .line 1226
    cmp-long v2, v9, v5

    .line 1227
    .line 1228
    if-gez v2, :cond_39

    .line 1229
    .line 1230
    sub-long/2addr v5, v9

    .line 1231
    long-to-int v2, v5

    .line 1232
    move-object/from16 v5, p1

    .line 1233
    .line 1234
    check-cast v5, LZ3/j;

    .line 1235
    .line 1236
    invoke-virtual {v5, v2, v7}, LZ3/j;->h(IZ)Z

    .line 1237
    .line 1238
    .line 1239
    :cond_39
    :goto_28
    iget v2, v0, Ls4/d;->q:I

    .line 1240
    .line 1241
    if-nez v2, :cond_3e

    .line 1242
    .line 1243
    move-object/from16 v2, p1

    .line 1244
    .line 1245
    check-cast v2, LZ3/j;

    .line 1246
    .line 1247
    iput v7, v2, LZ3/j;->f:I

    .line 1248
    .line 1249
    move-object/from16 v2, p1

    .line 1250
    .line 1251
    check-cast v2, LZ3/j;

    .line 1252
    .line 1253
    invoke-virtual {v0, v2}, Ls4/d;->g(LZ3/j;)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v5

    .line 1257
    if-eqz v5, :cond_3a

    .line 1258
    .line 1259
    goto/16 :goto_2c

    .line 1260
    .line 1261
    :cond_3a
    invoke-virtual {v1, v7}, LC3/K;->N(I)V

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v1}, LC3/K;->m()I

    .line 1265
    .line 1266
    .line 1267
    move-result v1

    .line 1268
    iget v5, v0, Ls4/d;->j:I

    .line 1269
    .line 1270
    int-to-long v5, v5

    .line 1271
    const v9, -0x1f400

    .line 1272
    .line 1273
    .line 1274
    and-int/2addr v9, v1

    .line 1275
    int-to-long v9, v9

    .line 1276
    const-wide/32 v11, -0x1f400

    .line 1277
    .line 1278
    .line 1279
    and-long/2addr v5, v11

    .line 1280
    cmp-long v5, v9, v5

    .line 1281
    .line 1282
    if-nez v5, :cond_3b

    .line 1283
    .line 1284
    invoke-static {v1}, LZ3/D;->a(I)I

    .line 1285
    .line 1286
    .line 1287
    move-result v5

    .line 1288
    const/4 v11, -0x1

    .line 1289
    if-ne v5, v11, :cond_3c

    .line 1290
    .line 1291
    :cond_3b
    const/4 v1, 0x1

    .line 1292
    goto :goto_29

    .line 1293
    :cond_3c
    invoke-virtual {v8, v1}, LZ3/D$a;->a(I)Z

    .line 1294
    .line 1295
    .line 1296
    iget-wide v5, v0, Ls4/d;->m:J

    .line 1297
    .line 1298
    cmp-long v1, v5, v3

    .line 1299
    .line 1300
    if-nez v1, :cond_3d

    .line 1301
    .line 1302
    iget-object v1, v0, Ls4/d;->r:Ls4/f;

    .line 1303
    .line 1304
    iget-wide v5, v2, LZ3/j;->d:J

    .line 1305
    .line 1306
    invoke-interface {v1, v5, v6}, Ls4/f;->getTimeUs(J)J

    .line 1307
    .line 1308
    .line 1309
    move-result-wide v5

    .line 1310
    iput-wide v5, v0, Ls4/d;->m:J

    .line 1311
    .line 1312
    iget-wide v5, v0, Ls4/d;->a:J

    .line 1313
    .line 1314
    cmp-long v1, v5, v3

    .line 1315
    .line 1316
    if-eqz v1, :cond_3d

    .line 1317
    .line 1318
    iget-object v1, v0, Ls4/d;->r:Ls4/f;

    .line 1319
    .line 1320
    move-wide/from16 v3, v24

    .line 1321
    .line 1322
    invoke-interface {v1, v3, v4}, Ls4/f;->getTimeUs(J)J

    .line 1323
    .line 1324
    .line 1325
    move-result-wide v3

    .line 1326
    iget-wide v9, v0, Ls4/d;->m:J

    .line 1327
    .line 1328
    sub-long/2addr v5, v3

    .line 1329
    add-long/2addr v5, v9

    .line 1330
    iput-wide v5, v0, Ls4/d;->m:J

    .line 1331
    .line 1332
    :cond_3d
    iget v1, v8, LZ3/D$a;->c:I

    .line 1333
    .line 1334
    iput v1, v0, Ls4/d;->q:I

    .line 1335
    .line 1336
    iget-wide v2, v2, LZ3/j;->d:J

    .line 1337
    .line 1338
    int-to-long v4, v1

    .line 1339
    add-long/2addr v2, v4

    .line 1340
    iput-wide v2, v0, Ls4/d;->p:J

    .line 1341
    .line 1342
    iget-object v1, v0, Ls4/d;->r:Ls4/f;

    .line 1343
    .line 1344
    instance-of v2, v1, Ls4/b;

    .line 1345
    .line 1346
    if-nez v2, :cond_3f

    .line 1347
    .line 1348
    :cond_3e
    const/4 v1, 0x1

    .line 1349
    goto :goto_2b

    .line 1350
    :cond_3f
    check-cast v1, Ls4/b;

    .line 1351
    .line 1352
    iget-wide v2, v0, Ls4/d;->n:J

    .line 1353
    .line 1354
    iget v0, v8, LZ3/D$a;->g:I

    .line 1355
    .line 1356
    int-to-long v4, v0

    .line 1357
    add-long/2addr v2, v4

    .line 1358
    mul-long v2, v2, v22

    .line 1359
    .line 1360
    iget v0, v8, LZ3/D$a;->d:I

    .line 1361
    .line 1362
    int-to-long v4, v0

    .line 1363
    div-long/2addr v2, v4

    .line 1364
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1365
    .line 1366
    .line 1367
    throw p2

    .line 1368
    :goto_29
    invoke-virtual {v2, v1, v7}, LZ3/j;->h(IZ)Z

    .line 1369
    .line 1370
    .line 1371
    iput v7, v0, Ls4/d;->j:I

    .line 1372
    .line 1373
    :goto_2a
    move v13, v7

    .line 1374
    const/4 v11, -0x1

    .line 1375
    goto :goto_2d

    .line 1376
    :goto_2b
    iget-object v2, v0, Ls4/d;->i:LZ3/M;

    .line 1377
    .line 1378
    iget v3, v0, Ls4/d;->q:I

    .line 1379
    .line 1380
    move-object/from16 v4, p1

    .line 1381
    .line 1382
    invoke-interface {v2, v4, v3, v1}, LZ3/M;->a(Lz3/m;IZ)I

    .line 1383
    .line 1384
    .line 1385
    move-result v1

    .line 1386
    const/4 v11, -0x1

    .line 1387
    if-ne v1, v11, :cond_40

    .line 1388
    .line 1389
    :goto_2c
    const/4 v11, -0x1

    .line 1390
    const/4 v13, -0x1

    .line 1391
    goto :goto_2d

    .line 1392
    :cond_40
    iget v2, v0, Ls4/d;->q:I

    .line 1393
    .line 1394
    sub-int/2addr v2, v1

    .line 1395
    iput v2, v0, Ls4/d;->q:I

    .line 1396
    .line 1397
    if-lez v2, :cond_41

    .line 1398
    .line 1399
    goto :goto_2a

    .line 1400
    :cond_41
    iget-object v9, v0, Ls4/d;->i:LZ3/M;

    .line 1401
    .line 1402
    iget-wide v1, v0, Ls4/d;->n:J

    .line 1403
    .line 1404
    iget-wide v3, v0, Ls4/d;->m:J

    .line 1405
    .line 1406
    mul-long v1, v1, v22

    .line 1407
    .line 1408
    iget v5, v8, LZ3/D$a;->d:I

    .line 1409
    .line 1410
    int-to-long v5, v5

    .line 1411
    div-long/2addr v1, v5

    .line 1412
    add-long v10, v1, v3

    .line 1413
    .line 1414
    iget v13, v8, LZ3/D$a;->c:I

    .line 1415
    .line 1416
    const/4 v14, 0x0

    .line 1417
    const/4 v15, 0x0

    .line 1418
    const/4 v12, 0x1

    .line 1419
    invoke-interface/range {v9 .. v15}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 1420
    .line 1421
    .line 1422
    iget-wide v1, v0, Ls4/d;->n:J

    .line 1423
    .line 1424
    iget v3, v8, LZ3/D$a;->g:I

    .line 1425
    .line 1426
    int-to-long v3, v3

    .line 1427
    add-long/2addr v1, v3

    .line 1428
    iput-wide v1, v0, Ls4/d;->n:J

    .line 1429
    .line 1430
    iput v7, v0, Ls4/d;->q:I

    .line 1431
    .line 1432
    goto :goto_2a

    .line 1433
    :goto_2d
    if-ne v13, v11, :cond_43

    .line 1434
    .line 1435
    iget-object v1, v0, Ls4/d;->r:Ls4/f;

    .line 1436
    .line 1437
    instance-of v2, v1, Ls4/b;

    .line 1438
    .line 1439
    if-eqz v2, :cond_43

    .line 1440
    .line 1441
    iget-wide v2, v0, Ls4/d;->n:J

    .line 1442
    .line 1443
    iget-wide v4, v0, Ls4/d;->m:J

    .line 1444
    .line 1445
    mul-long v2, v2, v22

    .line 1446
    .line 1447
    iget v6, v8, LZ3/D$a;->d:I

    .line 1448
    .line 1449
    int-to-long v6, v6

    .line 1450
    div-long/2addr v2, v6

    .line 1451
    add-long/2addr v2, v4

    .line 1452
    invoke-interface {v1}, LZ3/F;->getDurationUs()J

    .line 1453
    .line 1454
    .line 1455
    move-result-wide v4

    .line 1456
    cmp-long v1, v4, v2

    .line 1457
    .line 1458
    if-nez v1, :cond_42

    .line 1459
    .line 1460
    goto :goto_2e

    .line 1461
    :cond_42
    iget-object v0, v0, Ls4/d;->r:Ls4/f;

    .line 1462
    .line 1463
    check-cast v0, Ls4/b;

    .line 1464
    .line 1465
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1466
    .line 1467
    .line 1468
    throw p2

    .line 1469
    :cond_43
    :goto_2e
    return v13
.end method

.method public final f()V
    .locals 10

    .line 1
    iget-object v0, p0, Ls4/d;->r:Ls4/f;

    .line 2
    .line 3
    instance-of v1, v0, Ls4/a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LZ3/i;

    .line 8
    .line 9
    invoke-virtual {v0}, LZ3/i;->isSeekable()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-wide v0, p0, Ls4/d;->p:J

    .line 16
    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    cmp-long v2, v0, v2

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, p0, Ls4/d;->r:Ls4/f;

    .line 24
    .line 25
    invoke-interface {v2}, Ls4/f;->getDataEndPosition()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    cmp-long v0, v0, v2

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Ls4/d;->r:Ls4/f;

    .line 34
    .line 35
    check-cast v0, Ls4/a;

    .line 36
    .line 37
    iget-wide v2, p0, Ls4/d;->p:J

    .line 38
    .line 39
    new-instance v1, Ls4/a;

    .line 40
    .line 41
    iget-boolean v8, v0, Ls4/a;->l:Z

    .line 42
    .line 43
    iget-wide v4, v0, Ls4/a;->i:J

    .line 44
    .line 45
    const/4 v9, 0x0

    .line 46
    iget v6, v0, Ls4/a;->j:I

    .line 47
    .line 48
    iget v7, v0, Ls4/a;->k:I

    .line 49
    .line 50
    invoke-direct/range {v1 .. v9}, Ls4/a;-><init>(JJIIZZ)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Ls4/d;->r:Ls4/f;

    .line 54
    .line 55
    iget-object v0, p0, Ls4/d;->g:LZ3/p;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Ls4/d;->r:Ls4/f;

    .line 61
    .line 62
    invoke-interface {v0, v1}, LZ3/p;->b(LZ3/F;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Ls4/d;->h:LZ3/M;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Ls4/d;->r:Ls4/f;

    .line 71
    .line 72
    invoke-interface {p0}, LZ3/F;->getDurationUs()J

    .line 73
    .line 74
    .line 75
    move-result-wide v1

    .line 76
    invoke-interface {v0, v1, v2}, LZ3/M;->g(J)V

    .line 77
    .line 78
    .line 79
    :cond_0
    return-void
.end method

.method public final g(LZ3/j;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls4/d;->r:Ls4/f;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Ls4/f;->getDataEndPosition()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    const-wide/16 v4, -0x1

    .line 11
    .line 12
    cmp-long v0, v2, v4

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, LZ3/j;->getPeekPosition()J

    .line 17
    .line 18
    .line 19
    move-result-wide v4

    .line 20
    const-wide/16 v6, 0x4

    .line 21
    .line 22
    sub-long/2addr v2, v6

    .line 23
    cmp-long v0, v4, v2

    .line 24
    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_0
    iget-object p0, p0, Ls4/d;->b:LC3/K;

    .line 29
    .line 30
    iget-object p0, p0, LC3/K;->a:[B

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-virtual {p1, p0, v0, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 35
    .line 36
    .line 37
    move-result p0
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    xor-int/2addr p0, v1

    .line 39
    return p0

    .line 40
    :catch_0
    :goto_0
    return v1
.end method

.method public final h(LZ3/j;Z)Z
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, v1, LZ3/j;->f:I

    .line 7
    .line 8
    iget-wide v3, v1, LZ3/j;->d:J

    .line 9
    .line 10
    const-wide/16 v5, 0x0

    .line 11
    .line 12
    cmp-long v3, v3, v5

    .line 13
    .line 14
    const/high16 v4, 0x20000

    .line 15
    .line 16
    if-nez v3, :cond_2

    .line 17
    .line 18
    iget-object v3, v0, Ls4/d;->e:LZ3/B;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-virtual {v3, v1, v5, v4}, LZ3/B;->a(LZ3/j;Ln4/g$a;I)Lz3/z;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iput-object v3, v0, Ls4/d;->k:Lz3/z;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    iget-object v5, v0, Ls4/d;->d:LZ3/z;

    .line 30
    .line 31
    invoke-virtual {v5, v3}, LZ3/z;->b(Lz3/z;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v1}, LZ3/j;->getPeekPosition()J

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    long-to-int v3, v5

    .line 39
    if-nez p2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, v3, v2}, LZ3/j;->h(IZ)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    move v5, v2

    .line 45
    :goto_0
    move v6, v5

    .line 46
    move v7, v6

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v3, v2

    .line 49
    move v5, v3

    .line 50
    goto :goto_0

    .line 51
    :goto_1
    invoke-virtual/range {p0 .. p1}, Ls4/d;->g(LZ3/j;)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    const/4 v9, 0x1

    .line 56
    if-eqz v8, :cond_4

    .line 57
    .line 58
    if-lez v6, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    invoke-virtual {v0}, Ls4/d;->f()V

    .line 62
    .line 63
    .line 64
    new-instance v0, Ljava/io/EOFException;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_4
    iget-object v8, v0, Ls4/d;->b:LC3/K;

    .line 71
    .line 72
    invoke-virtual {v8, v2}, LC3/K;->N(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8}, LC3/K;->m()I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v5, :cond_5

    .line 80
    .line 81
    int-to-long v10, v5

    .line 82
    const v12, -0x1f400

    .line 83
    .line 84
    .line 85
    and-int/2addr v12, v8

    .line 86
    int-to-long v12, v12

    .line 87
    const-wide/32 v14, -0x1f400

    .line 88
    .line 89
    .line 90
    and-long/2addr v10, v14

    .line 91
    cmp-long v10, v12, v10

    .line 92
    .line 93
    if-nez v10, :cond_6

    .line 94
    .line 95
    :cond_5
    invoke-static {v8}, LZ3/D;->a(I)I

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    const/4 v11, -0x1

    .line 100
    if-ne v10, v11, :cond_a

    .line 101
    .line 102
    :cond_6
    add-int/lit8 v5, v7, 0x1

    .line 103
    .line 104
    if-ne v7, v4, :cond_8

    .line 105
    .line 106
    if-eqz p2, :cond_7

    .line 107
    .line 108
    return v2

    .line 109
    :cond_7
    invoke-virtual {v0}, Ls4/d;->f()V

    .line 110
    .line 111
    .line 112
    new-instance v0, Ljava/io/EOFException;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_8
    if-eqz p2, :cond_9

    .line 119
    .line 120
    iput v2, v1, LZ3/j;->f:I

    .line 121
    .line 122
    add-int v6, v3, v5

    .line 123
    .line 124
    invoke-virtual {v1, v6, v2}, LZ3/j;->c(IZ)Z

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_9
    invoke-virtual {v1, v9, v2}, LZ3/j;->h(IZ)Z

    .line 129
    .line 130
    .line 131
    :goto_2
    move v6, v2

    .line 132
    move v7, v5

    .line 133
    move v5, v6

    .line 134
    goto :goto_1

    .line 135
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 136
    .line 137
    if-ne v6, v9, :cond_b

    .line 138
    .line 139
    iget-object v5, v0, Ls4/d;->c:LZ3/D$a;

    .line 140
    .line 141
    invoke-virtual {v5, v8}, LZ3/D$a;->a(I)Z

    .line 142
    .line 143
    .line 144
    move v5, v8

    .line 145
    goto :goto_5

    .line 146
    :cond_b
    const/4 v8, 0x4

    .line 147
    if-ne v6, v8, :cond_d

    .line 148
    .line 149
    :goto_3
    if-eqz p2, :cond_c

    .line 150
    .line 151
    add-int/2addr v3, v7

    .line 152
    invoke-virtual {v1, v3, v2}, LZ3/j;->h(IZ)Z

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_c
    iput v2, v1, LZ3/j;->f:I

    .line 157
    .line 158
    :goto_4
    iput v5, v0, Ls4/d;->j:I

    .line 159
    .line 160
    return v9

    .line 161
    :cond_d
    :goto_5
    add-int/lit8 v10, v10, -0x4

    .line 162
    .line 163
    invoke-virtual {v1, v10, v2}, LZ3/j;->c(IZ)Z

    .line 164
    .line 165
    .line 166
    goto :goto_1
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Ls4/d;->j:I

    .line 3
    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, Ls4/d;->m:J

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Ls4/d;->n:J

    .line 14
    .line 15
    iput p1, p0, Ls4/d;->q:I

    .line 16
    .line 17
    const-wide/16 p1, -0x1

    .line 18
    .line 19
    iput-wide p1, p0, Ls4/d;->p:J

    .line 20
    .line 21
    iput-wide p3, p0, Ls4/d;->u:J

    .line 22
    .line 23
    iget-object p0, p0, Ls4/d;->r:Ls4/f;

    .line 24
    .line 25
    instance-of p1, p0, Ls4/b;

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    check-cast p0, Ls4/b;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    throw p0
.end method
