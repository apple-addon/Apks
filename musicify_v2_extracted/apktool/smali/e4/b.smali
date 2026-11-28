.class public final Le4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:[B

.field public final b:LC3/K;

.field public final c:Z

.field public final d:LZ3/s$a;

.field public e:LZ3/p;

.field public f:LZ3/M;

.field public g:I

.field public h:Lz3/z;

.field public i:LZ3/v;

.field public j:I

.field public k:I

.field public l:Le4/a;

.field public m:I

.field public n:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x2a

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    iput-object v0, p0, Le4/b;->a:[B

    .line 9
    .line 10
    new-instance v0, LC3/K;

    .line 11
    .line 12
    const v1, 0x8000

    .line 13
    .line 14
    .line 15
    new-array v1, v1, [B

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, v1, v2}, LC3/K;-><init>([BI)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Le4/b;->b:LC3/K;

    .line 22
    .line 23
    iput-boolean v2, p0, Le4/b;->c:Z

    .line 24
    .line 25
    new-instance v0, LZ3/s$a;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Le4/b;->d:LZ3/s$a;

    .line 31
    .line 32
    iput v2, p0, Le4/b;->g:I

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 2

    .line 1
    iput-object p1, p0, Le4/b;->e:LZ3/p;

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
    move-result-object v0

    .line 9
    iput-object v0, p0, Le4/b;->f:LZ3/M;

    .line 10
    .line 11
    invoke-interface {p1}, LZ3/p;->endTracks()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LZ3/j;

    .line 2
    .line 3
    sget-object p0, Ln4/g;->c:LG3/f;

    .line 4
    .line 5
    new-instance v0, LZ3/B;

    .line 6
    .line 7
    invoke-direct {v0}, LZ3/B;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, p1, p0, v1}, LZ3/B;->a(LZ3/j;Ln4/g$a;I)Lz3/z;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lz3/z;->a:[Lz3/z$a;

    .line 18
    .line 19
    array-length p0, p0

    .line 20
    :cond_0
    new-instance p0, LC3/K;

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    invoke-direct {p0, v0}, LC3/K;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, LC3/K;->a:[B

    .line 27
    .line 28
    invoke-virtual {p1, v2, v1, v0, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, LC3/K;->C()J

    .line 32
    .line 33
    .line 34
    move-result-wide p0

    .line 35
    const-wide/32 v2, 0x664c6143

    .line 36
    .line 37
    .line 38
    cmp-long p0, p0, v2

    .line 39
    .line 40
    if-nez p0, :cond_1

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_1
    return v1
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 30
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    iget v3, v0, Le4/b;->g:I

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v3, :cond_29

    .line 10
    .line 11
    iget-object v6, v0, Le4/b;->a:[B

    .line 12
    .line 13
    if-eq v3, v2, :cond_28

    .line 14
    .line 15
    const/4 v7, 0x4

    .line 16
    const/4 v8, 0x3

    .line 17
    if-eq v3, v1, :cond_26

    .line 18
    .line 19
    const/4 v9, 0x7

    .line 20
    const/4 v10, 0x6

    .line 21
    if-eq v3, v8, :cond_1d

    .line 22
    .line 23
    const-wide/16 v11, 0x0

    .line 24
    .line 25
    const-wide/16 v13, -0x1

    .line 26
    .line 27
    const/4 v6, 0x5

    .line 28
    if-eq v3, v7, :cond_17

    .line 29
    .line 30
    if-ne v3, v6, :cond_16

    .line 31
    .line 32
    iget-object v3, v0, Le4/b;->f:LZ3/M;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v3, v0, Le4/b;->i:LZ3/v;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object v3, v0, Le4/b;->l:Le4/a;

    .line 43
    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    iget-object v6, v3, LZ3/e;->c:LZ3/e$c;

    .line 47
    .line 48
    if-eqz v6, :cond_0

    .line 49
    .line 50
    move-object/from16 v0, p1

    .line 51
    .line 52
    check-cast v0, LZ3/j;

    .line 53
    .line 54
    move-object/from16 v1, p2

    .line 55
    .line 56
    invoke-virtual {v3, v0, v1}, LZ3/e;->a(LZ3/j;LZ3/E;)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    return v0

    .line 61
    :cond_0
    iget-wide v6, v0, Le4/b;->n:J

    .line 62
    .line 63
    cmp-long v3, v6, v13

    .line 64
    .line 65
    const/4 v6, -0x1

    .line 66
    if-nez v3, :cond_8

    .line 67
    .line 68
    iget-object v3, v0, Le4/b;->i:LZ3/v;

    .line 69
    .line 70
    move-object/from16 v7, p1

    .line 71
    .line 72
    check-cast v7, LZ3/j;

    .line 73
    .line 74
    iput v5, v7, LZ3/j;->f:I

    .line 75
    .line 76
    move-object/from16 v7, p1

    .line 77
    .line 78
    check-cast v7, LZ3/j;

    .line 79
    .line 80
    invoke-virtual {v7, v2, v5}, LZ3/j;->c(IZ)Z

    .line 81
    .line 82
    .line 83
    new-array v8, v2, [B

    .line 84
    .line 85
    invoke-virtual {v7, v8, v5, v2, v5}, LZ3/j;->peekFully([BIIZ)Z

    .line 86
    .line 87
    .line 88
    aget-byte v8, v8, v5

    .line 89
    .line 90
    and-int/2addr v8, v2

    .line 91
    if-ne v8, v2, :cond_1

    .line 92
    .line 93
    move v8, v2

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    move v8, v5

    .line 96
    :goto_0
    invoke-virtual {v7, v1, v5}, LZ3/j;->c(IZ)Z

    .line 97
    .line 98
    .line 99
    if-eqz v8, :cond_2

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    move v9, v10

    .line 103
    :goto_1
    new-instance v1, LC3/K;

    .line 104
    .line 105
    invoke-direct {v1, v9}, LC3/K;-><init>(I)V

    .line 106
    .line 107
    .line 108
    iget-object v10, v1, LC3/K;->a:[B

    .line 109
    .line 110
    move v13, v5

    .line 111
    :goto_2
    if-ge v13, v9, :cond_4

    .line 112
    .line 113
    sub-int v14, v9, v13

    .line 114
    .line 115
    invoke-virtual {v7, v10, v13, v14}, LZ3/j;->e([BII)I

    .line 116
    .line 117
    .line 118
    move-result v14

    .line 119
    if-ne v14, v6, :cond_3

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_3
    add-int/2addr v13, v14

    .line 123
    goto :goto_2

    .line 124
    :cond_4
    :goto_3
    invoke-virtual {v1, v13}, LC3/K;->M(I)V

    .line 125
    .line 126
    .line 127
    iput v5, v7, LZ3/j;->f:I

    .line 128
    .line 129
    :try_start_0
    invoke-virtual {v1}, LC3/K;->I()J

    .line 130
    .line 131
    .line 132
    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    if-eqz v8, :cond_5

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_5
    iget v1, v3, LZ3/v;->b:I

    .line 137
    .line 138
    int-to-long v8, v1

    .line 139
    mul-long/2addr v6, v8

    .line 140
    :goto_4
    iget-wide v8, v3, LZ3/v;->j:J

    .line 141
    .line 142
    cmp-long v1, v8, v11

    .line 143
    .line 144
    if-eqz v1, :cond_6

    .line 145
    .line 146
    cmp-long v1, v6, v8

    .line 147
    .line 148
    if-lez v1, :cond_6

    .line 149
    .line 150
    :catch_0
    move v2, v5

    .line 151
    goto :goto_5

    .line 152
    :cond_6
    move-wide v11, v6

    .line 153
    :goto_5
    if-eqz v2, :cond_7

    .line 154
    .line 155
    iput-wide v11, v0, Le4/b;->n:J

    .line 156
    .line 157
    goto/16 :goto_d

    .line 158
    .line 159
    :cond_7
    invoke-static {v4, v4}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    throw v0

    .line 164
    :cond_8
    iget-object v1, v0, Le4/b;->b:LC3/K;

    .line 165
    .line 166
    iget v3, v1, LC3/K;->c:I

    .line 167
    .line 168
    const-wide/32 v7, 0xf4240

    .line 169
    .line 170
    .line 171
    const v4, 0x8000

    .line 172
    .line 173
    .line 174
    if-ge v3, v4, :cond_b

    .line 175
    .line 176
    iget-object v9, v1, LC3/K;->a:[B

    .line 177
    .line 178
    sub-int/2addr v4, v3

    .line 179
    move-object/from16 v10, p1

    .line 180
    .line 181
    check-cast v10, LZ3/j;

    .line 182
    .line 183
    invoke-virtual {v10, v9, v3, v4}, LZ3/j;->read([BII)I

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    if-ne v4, v6, :cond_9

    .line 188
    .line 189
    move v9, v2

    .line 190
    goto :goto_6

    .line 191
    :cond_9
    move v9, v5

    .line 192
    :goto_6
    if-nez v9, :cond_a

    .line 193
    .line 194
    add-int/2addr v3, v4

    .line 195
    invoke-virtual {v1, v3}, LC3/K;->M(I)V

    .line 196
    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_a
    invoke-virtual {v1}, LC3/K;->a()I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-nez v3, :cond_c

    .line 204
    .line 205
    iget-wide v1, v0, Le4/b;->n:J

    .line 206
    .line 207
    mul-long/2addr v1, v7

    .line 208
    iget-object v3, v0, Le4/b;->i:LZ3/v;

    .line 209
    .line 210
    sget v4, LC3/d0;->a:I

    .line 211
    .line 212
    iget v3, v3, LZ3/v;->e:I

    .line 213
    .line 214
    int-to-long v3, v3

    .line 215
    div-long v8, v1, v3

    .line 216
    .line 217
    iget-object v7, v0, Le4/b;->f:LZ3/M;

    .line 218
    .line 219
    iget v11, v0, Le4/b;->m:I

    .line 220
    .line 221
    const/4 v13, 0x0

    .line 222
    const/4 v10, 0x1

    .line 223
    const/4 v12, 0x0

    .line 224
    invoke-interface/range {v7 .. v13}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 225
    .line 226
    .line 227
    return v6

    .line 228
    :cond_b
    move v9, v5

    .line 229
    :cond_c
    :goto_7
    iget v3, v1, LC3/K;->b:I

    .line 230
    .line 231
    iget v4, v0, Le4/b;->m:I

    .line 232
    .line 233
    iget v6, v0, Le4/b;->j:I

    .line 234
    .line 235
    if-ge v4, v6, :cond_d

    .line 236
    .line 237
    sub-int/2addr v6, v4

    .line 238
    invoke-virtual {v1}, LC3/K;->a()I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    .line 243
    .line 244
    .line 245
    move-result v4

    .line 246
    invoke-virtual {v1, v4}, LC3/K;->O(I)V

    .line 247
    .line 248
    .line 249
    :cond_d
    iget-object v4, v0, Le4/b;->i:LZ3/v;

    .line 250
    .line 251
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    iget v4, v1, LC3/K;->b:I

    .line 255
    .line 256
    :goto_8
    iget v6, v1, LC3/K;->c:I

    .line 257
    .line 258
    const/16 v10, 0x10

    .line 259
    .line 260
    sub-int/2addr v6, v10

    .line 261
    iget-object v11, v0, Le4/b;->d:LZ3/s$a;

    .line 262
    .line 263
    if-gt v4, v6, :cond_f

    .line 264
    .line 265
    invoke-virtual {v1, v4}, LC3/K;->N(I)V

    .line 266
    .line 267
    .line 268
    iget-object v6, v0, Le4/b;->i:LZ3/v;

    .line 269
    .line 270
    iget v12, v0, Le4/b;->k:I

    .line 271
    .line 272
    invoke-static {v1, v6, v12, v11}, LZ3/s;->a(LC3/K;LZ3/v;ILZ3/s$a;)Z

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    if-eqz v6, :cond_e

    .line 277
    .line 278
    invoke-virtual {v1, v4}, LC3/K;->N(I)V

    .line 279
    .line 280
    .line 281
    iget-wide v11, v11, LZ3/s$a;->a:J

    .line 282
    .line 283
    goto :goto_c

    .line 284
    :cond_e
    add-int/2addr v4, v2

    .line 285
    goto :goto_8

    .line 286
    :cond_f
    if-eqz v9, :cond_13

    .line 287
    .line 288
    :goto_9
    iget v6, v1, LC3/K;->c:I

    .line 289
    .line 290
    iget v9, v0, Le4/b;->j:I

    .line 291
    .line 292
    sub-int v9, v6, v9

    .line 293
    .line 294
    if-gt v4, v9, :cond_12

    .line 295
    .line 296
    invoke-virtual {v1, v4}, LC3/K;->N(I)V

    .line 297
    .line 298
    .line 299
    :try_start_1
    iget-object v6, v0, Le4/b;->i:LZ3/v;

    .line 300
    .line 301
    iget v9, v0, Le4/b;->k:I

    .line 302
    .line 303
    invoke-static {v1, v6, v9, v11}, LZ3/s;->a(LC3/K;LZ3/v;ILZ3/s$a;)Z

    .line 304
    .line 305
    .line 306
    move-result v6
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_1

    .line 307
    goto :goto_a

    .line 308
    :catch_1
    move v6, v5

    .line 309
    :goto_a
    iget v9, v1, LC3/K;->b:I

    .line 310
    .line 311
    iget v12, v1, LC3/K;->c:I

    .line 312
    .line 313
    if-le v9, v12, :cond_10

    .line 314
    .line 315
    move v6, v5

    .line 316
    :cond_10
    if-eqz v6, :cond_11

    .line 317
    .line 318
    invoke-virtual {v1, v4}, LC3/K;->N(I)V

    .line 319
    .line 320
    .line 321
    iget-wide v11, v11, LZ3/s$a;->a:J

    .line 322
    .line 323
    goto :goto_c

    .line 324
    :cond_11
    add-int/2addr v4, v2

    .line 325
    goto :goto_9

    .line 326
    :cond_12
    invoke-virtual {v1, v6}, LC3/K;->N(I)V

    .line 327
    .line 328
    .line 329
    goto :goto_b

    .line 330
    :cond_13
    invoke-virtual {v1, v4}, LC3/K;->N(I)V

    .line 331
    .line 332
    .line 333
    :goto_b
    move-wide v11, v13

    .line 334
    :goto_c
    iget v2, v1, LC3/K;->b:I

    .line 335
    .line 336
    sub-int/2addr v2, v3

    .line 337
    invoke-virtual {v1, v3}, LC3/K;->N(I)V

    .line 338
    .line 339
    .line 340
    iget-object v3, v0, Le4/b;->f:LZ3/M;

    .line 341
    .line 342
    invoke-interface {v3, v2, v1}, LZ3/M;->b(ILC3/K;)V

    .line 343
    .line 344
    .line 345
    iget v3, v0, Le4/b;->m:I

    .line 346
    .line 347
    add-int/2addr v3, v2

    .line 348
    iput v3, v0, Le4/b;->m:I

    .line 349
    .line 350
    cmp-long v2, v11, v13

    .line 351
    .line 352
    if-eqz v2, :cond_14

    .line 353
    .line 354
    iget-wide v13, v0, Le4/b;->n:J

    .line 355
    .line 356
    mul-long/2addr v13, v7

    .line 357
    iget-object v2, v0, Le4/b;->i:LZ3/v;

    .line 358
    .line 359
    sget v4, LC3/d0;->a:I

    .line 360
    .line 361
    iget v2, v2, LZ3/v;->e:I

    .line 362
    .line 363
    int-to-long v6, v2

    .line 364
    div-long v16, v13, v6

    .line 365
    .line 366
    iget-object v15, v0, Le4/b;->f:LZ3/M;

    .line 367
    .line 368
    const/16 v21, 0x0

    .line 369
    .line 370
    const/16 v18, 0x1

    .line 371
    .line 372
    const/16 v20, 0x0

    .line 373
    .line 374
    move/from16 v19, v3

    .line 375
    .line 376
    invoke-interface/range {v15 .. v21}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 377
    .line 378
    .line 379
    iput v5, v0, Le4/b;->m:I

    .line 380
    .line 381
    iput-wide v11, v0, Le4/b;->n:J

    .line 382
    .line 383
    :cond_14
    iget-object v0, v1, LC3/K;->a:[B

    .line 384
    .line 385
    array-length v0, v0

    .line 386
    iget v2, v1, LC3/K;->c:I

    .line 387
    .line 388
    sub-int/2addr v0, v2

    .line 389
    invoke-virtual {v1}, LC3/K;->a()I

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    if-ge v2, v10, :cond_15

    .line 394
    .line 395
    if-ge v0, v10, :cond_15

    .line 396
    .line 397
    invoke-virtual {v1}, LC3/K;->a()I

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    iget-object v2, v1, LC3/K;->a:[B

    .line 402
    .line 403
    iget v3, v1, LC3/K;->b:I

    .line 404
    .line 405
    invoke-static {v2, v3, v2, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v1, v5}, LC3/K;->N(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1, v0}, LC3/K;->M(I)V

    .line 412
    .line 413
    .line 414
    :cond_15
    :goto_d
    return v5

    .line 415
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 416
    .line 417
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 418
    .line 419
    .line 420
    throw v0

    .line 421
    :cond_17
    move-object/from16 v2, p1

    .line 422
    .line 423
    check-cast v2, LZ3/j;

    .line 424
    .line 425
    iput v5, v2, LZ3/j;->f:I

    .line 426
    .line 427
    new-instance v2, LC3/K;

    .line 428
    .line 429
    invoke-direct {v2, v1}, LC3/K;-><init>(I)V

    .line 430
    .line 431
    .line 432
    iget-object v3, v2, LC3/K;->a:[B

    .line 433
    .line 434
    move-object/from16 v7, p1

    .line 435
    .line 436
    check-cast v7, LZ3/j;

    .line 437
    .line 438
    invoke-virtual {v7, v3, v5, v1, v5}, LZ3/j;->peekFully([BIIZ)Z

    .line 439
    .line 440
    .line 441
    invoke-virtual {v2}, LC3/K;->H()I

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    shr-int/lit8 v1, v2, 0x2

    .line 446
    .line 447
    const/16 v3, 0x3ffe

    .line 448
    .line 449
    if-ne v1, v3, :cond_1c

    .line 450
    .line 451
    iput v5, v7, LZ3/j;->f:I

    .line 452
    .line 453
    iput v2, v0, Le4/b;->k:I

    .line 454
    .line 455
    iget-object v1, v0, Le4/b;->e:LZ3/p;

    .line 456
    .line 457
    sget v2, LC3/d0;->a:I

    .line 458
    .line 459
    iget-wide v2, v7, LZ3/j;->d:J

    .line 460
    .line 461
    iget-object v4, v0, Le4/b;->i:LZ3/v;

    .line 462
    .line 463
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 464
    .line 465
    .line 466
    iget-object v4, v0, Le4/b;->i:LZ3/v;

    .line 467
    .line 468
    iget-object v8, v4, LZ3/v;->k:LZ3/v$a;

    .line 469
    .line 470
    if-eqz v8, :cond_18

    .line 471
    .line 472
    iget-object v8, v8, LZ3/v$a;->a:[J

    .line 473
    .line 474
    array-length v8, v8

    .line 475
    if-lez v8, :cond_18

    .line 476
    .line 477
    new-instance v7, LZ3/u;

    .line 478
    .line 479
    invoke-direct {v7, v4, v2, v3}, LZ3/u;-><init>(LZ3/v;J)V

    .line 480
    .line 481
    .line 482
    move/from16 v29, v5

    .line 483
    .line 484
    goto/16 :goto_11

    .line 485
    .line 486
    :cond_18
    iget-wide v7, v7, LZ3/j;->c:J

    .line 487
    .line 488
    cmp-long v9, v7, v13

    .line 489
    .line 490
    if-eqz v9, :cond_1b

    .line 491
    .line 492
    iget-wide v13, v4, LZ3/v;->j:J

    .line 493
    .line 494
    cmp-long v9, v13, v11

    .line 495
    .line 496
    if-lez v9, :cond_1b

    .line 497
    .line 498
    new-instance v15, Le4/a;

    .line 499
    .line 500
    iget v9, v0, Le4/b;->k:I

    .line 501
    .line 502
    new-instance v11, LC2/f;

    .line 503
    .line 504
    invoke-direct {v11, v4}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    new-instance v12, Le4/a$a;

    .line 508
    .line 509
    invoke-direct {v12, v4, v9}, Le4/a$a;-><init>(LZ3/v;I)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v4}, LZ3/v;->b()J

    .line 513
    .line 514
    .line 515
    move-result-wide v18

    .line 516
    iget v9, v4, LZ3/v;->c:I

    .line 517
    .line 518
    iget v13, v4, LZ3/v;->d:I

    .line 519
    .line 520
    if-lez v13, :cond_19

    .line 521
    .line 522
    int-to-long v13, v13

    .line 523
    move/from16 v29, v5

    .line 524
    .line 525
    int-to-long v5, v9

    .line 526
    add-long/2addr v13, v5

    .line 527
    const-wide/16 v5, 0x2

    .line 528
    .line 529
    div-long/2addr v13, v5

    .line 530
    const-wide/16 v5, 0x1

    .line 531
    .line 532
    add-long/2addr v13, v5

    .line 533
    :goto_e
    move-wide/from16 v26, v13

    .line 534
    .line 535
    goto :goto_10

    .line 536
    :cond_19
    move/from16 v29, v5

    .line 537
    .line 538
    iget v5, v4, LZ3/v;->b:I

    .line 539
    .line 540
    iget v6, v4, LZ3/v;->a:I

    .line 541
    .line 542
    if-ne v6, v5, :cond_1a

    .line 543
    .line 544
    if-lez v6, :cond_1a

    .line 545
    .line 546
    int-to-long v5, v6

    .line 547
    goto :goto_f

    .line 548
    :cond_1a
    const-wide/16 v5, 0x1000

    .line 549
    .line 550
    :goto_f
    iget v13, v4, LZ3/v;->g:I

    .line 551
    .line 552
    int-to-long v13, v13

    .line 553
    mul-long/2addr v5, v13

    .line 554
    iget v13, v4, LZ3/v;->h:I

    .line 555
    .line 556
    int-to-long v13, v13

    .line 557
    mul-long/2addr v5, v13

    .line 558
    const-wide/16 v13, 0x8

    .line 559
    .line 560
    div-long/2addr v5, v13

    .line 561
    const-wide/16 v13, 0x40

    .line 562
    .line 563
    add-long/2addr v13, v5

    .line 564
    goto :goto_e

    .line 565
    :goto_10
    invoke-static {v10, v9}, Ljava/lang/Math;->max(II)I

    .line 566
    .line 567
    .line 568
    move-result v28

    .line 569
    iget-wide v4, v4, LZ3/v;->j:J

    .line 570
    .line 571
    move-wide/from16 v22, v2

    .line 572
    .line 573
    move-wide/from16 v20, v4

    .line 574
    .line 575
    move-wide/from16 v24, v7

    .line 576
    .line 577
    move-object/from16 v16, v11

    .line 578
    .line 579
    move-object/from16 v17, v12

    .line 580
    .line 581
    invoke-direct/range {v15 .. v28}, LZ3/e;-><init>(LZ3/e$d;LZ3/e$f;JJJJJI)V

    .line 582
    .line 583
    .line 584
    iput-object v15, v0, Le4/b;->l:Le4/a;

    .line 585
    .line 586
    iget-object v7, v15, LZ3/e;->a:LZ3/e$a;

    .line 587
    .line 588
    goto :goto_11

    .line 589
    :cond_1b
    move/from16 v29, v5

    .line 590
    .line 591
    new-instance v7, LZ3/F$b;

    .line 592
    .line 593
    invoke-virtual {v4}, LZ3/v;->b()J

    .line 594
    .line 595
    .line 596
    move-result-wide v2

    .line 597
    invoke-direct {v7, v2, v3}, LZ3/F$b;-><init>(J)V

    .line 598
    .line 599
    .line 600
    :goto_11
    invoke-interface {v1, v7}, LZ3/p;->b(LZ3/F;)V

    .line 601
    .line 602
    .line 603
    const/4 v1, 0x5

    .line 604
    iput v1, v0, Le4/b;->g:I

    .line 605
    .line 606
    return v29

    .line 607
    :cond_1c
    move v1, v5

    .line 608
    iput v1, v7, LZ3/j;->f:I

    .line 609
    .line 610
    const-string v0, "First frame does not start with sync code."

    .line 611
    .line 612
    invoke-static {v4, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    throw v0

    .line 617
    :cond_1d
    move v1, v5

    .line 618
    iget-object v2, v0, Le4/b;->i:LZ3/v;

    .line 619
    .line 620
    move/from16 v29, v1

    .line 621
    .line 622
    :goto_12
    if-nez v29, :cond_25

    .line 623
    .line 624
    move-object/from16 v3, p1

    .line 625
    .line 626
    check-cast v3, LZ3/j;

    .line 627
    .line 628
    iput v1, v3, LZ3/j;->f:I

    .line 629
    .line 630
    new-instance v3, LC3/I;

    .line 631
    .line 632
    new-array v4, v7, [B

    .line 633
    .line 634
    invoke-direct {v3, v4, v7}, LC3/I;-><init>([BI)V

    .line 635
    .line 636
    .line 637
    move-object/from16 v5, p1

    .line 638
    .line 639
    check-cast v5, LZ3/j;

    .line 640
    .line 641
    invoke-virtual {v5, v4, v1, v7, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 642
    .line 643
    .line 644
    invoke-virtual {v3}, LC3/I;->f()Z

    .line 645
    .line 646
    .line 647
    move-result v4

    .line 648
    invoke-virtual {v3, v9}, LC3/I;->g(I)I

    .line 649
    .line 650
    .line 651
    move-result v11

    .line 652
    const/16 v12, 0x18

    .line 653
    .line 654
    invoke-virtual {v3, v12}, LC3/I;->g(I)I

    .line 655
    .line 656
    .line 657
    move-result v3

    .line 658
    add-int/2addr v3, v7

    .line 659
    if-nez v11, :cond_1e

    .line 660
    .line 661
    const/16 v2, 0x26

    .line 662
    .line 663
    new-array v3, v2, [B

    .line 664
    .line 665
    invoke-virtual {v5, v3, v1, v2, v1}, LZ3/j;->readFully([BIIZ)Z

    .line 666
    .line 667
    .line 668
    new-instance v1, LZ3/v;

    .line 669
    .line 670
    invoke-direct {v1, v3, v7}, LZ3/v;-><init>([BI)V

    .line 671
    .line 672
    .line 673
    move-object v2, v1

    .line 674
    goto/16 :goto_18

    .line 675
    .line 676
    :cond_1e
    if-eqz v2, :cond_24

    .line 677
    .line 678
    if-ne v11, v8, :cond_1f

    .line 679
    .line 680
    new-instance v1, LC3/K;

    .line 681
    .line 682
    invoke-direct {v1, v3}, LC3/K;-><init>(I)V

    .line 683
    .line 684
    .line 685
    iget-object v11, v1, LC3/K;->a:[B

    .line 686
    .line 687
    const/4 v12, 0x0

    .line 688
    invoke-virtual {v5, v11, v12, v3, v12}, LZ3/j;->readFully([BIIZ)Z

    .line 689
    .line 690
    .line 691
    invoke-static {v1}, LZ3/t;->a(LC3/K;)LZ3/v$a;

    .line 692
    .line 693
    .line 694
    move-result-object v23

    .line 695
    new-instance v13, LZ3/v;

    .line 696
    .line 697
    iget-wide v11, v2, LZ3/v;->j:J

    .line 698
    .line 699
    iget-object v1, v2, LZ3/v;->l:Lz3/z;

    .line 700
    .line 701
    iget v14, v2, LZ3/v;->a:I

    .line 702
    .line 703
    iget v15, v2, LZ3/v;->b:I

    .line 704
    .line 705
    iget v3, v2, LZ3/v;->c:I

    .line 706
    .line 707
    iget v5, v2, LZ3/v;->d:I

    .line 708
    .line 709
    iget v9, v2, LZ3/v;->e:I

    .line 710
    .line 711
    iget v8, v2, LZ3/v;->g:I

    .line 712
    .line 713
    iget v2, v2, LZ3/v;->h:I

    .line 714
    .line 715
    move-object/from16 v24, v1

    .line 716
    .line 717
    move/from16 v20, v2

    .line 718
    .line 719
    move/from16 v16, v3

    .line 720
    .line 721
    move/from16 v17, v5

    .line 722
    .line 723
    move/from16 v19, v8

    .line 724
    .line 725
    move/from16 v18, v9

    .line 726
    .line 727
    move-wide/from16 v21, v11

    .line 728
    .line 729
    invoke-direct/range {v13 .. v24}, LZ3/v;-><init>(IIIIIIIJLZ3/v$a;Lz3/z;)V

    .line 730
    .line 731
    .line 732
    move-object v2, v13

    .line 733
    goto/16 :goto_18

    .line 734
    .line 735
    :cond_1f
    iget-object v1, v2, LZ3/v;->l:Lz3/z;

    .line 736
    .line 737
    if-ne v11, v7, :cond_21

    .line 738
    .line 739
    new-instance v8, LC3/K;

    .line 740
    .line 741
    invoke-direct {v8, v3}, LC3/K;-><init>(I)V

    .line 742
    .line 743
    .line 744
    iget-object v9, v8, LC3/K;->a:[B

    .line 745
    .line 746
    const/4 v12, 0x0

    .line 747
    invoke-virtual {v5, v9, v12, v3, v12}, LZ3/j;->readFully([BIIZ)Z

    .line 748
    .line 749
    .line 750
    invoke-virtual {v8, v7}, LC3/K;->O(I)V

    .line 751
    .line 752
    .line 753
    invoke-static {v8, v12, v12}, LZ3/P;->c(LC3/K;ZZ)LZ3/P$a;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    iget-object v3, v3, LZ3/P$a;->a:[Ljava/lang/String;

    .line 758
    .line 759
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    invoke-static {v3}, LZ3/P;->b(Ljava/util/List;)Lz3/z;

    .line 764
    .line 765
    .line 766
    move-result-object v3

    .line 767
    if-nez v1, :cond_20

    .line 768
    .line 769
    :goto_13
    move-object/from16 v22, v3

    .line 770
    .line 771
    goto :goto_14

    .line 772
    :cond_20
    invoke-virtual {v1, v3}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 773
    .line 774
    .line 775
    move-result-object v3

    .line 776
    goto :goto_13

    .line 777
    :goto_14
    new-instance v11, LZ3/v;

    .line 778
    .line 779
    iget-wide v8, v2, LZ3/v;->j:J

    .line 780
    .line 781
    iget-object v1, v2, LZ3/v;->k:LZ3/v$a;

    .line 782
    .line 783
    iget v12, v2, LZ3/v;->a:I

    .line 784
    .line 785
    iget v13, v2, LZ3/v;->b:I

    .line 786
    .line 787
    iget v14, v2, LZ3/v;->c:I

    .line 788
    .line 789
    iget v15, v2, LZ3/v;->d:I

    .line 790
    .line 791
    iget v3, v2, LZ3/v;->e:I

    .line 792
    .line 793
    iget v5, v2, LZ3/v;->g:I

    .line 794
    .line 795
    iget v2, v2, LZ3/v;->h:I

    .line 796
    .line 797
    move-object/from16 v21, v1

    .line 798
    .line 799
    move/from16 v18, v2

    .line 800
    .line 801
    move/from16 v16, v3

    .line 802
    .line 803
    move/from16 v17, v5

    .line 804
    .line 805
    move-wide/from16 v19, v8

    .line 806
    .line 807
    invoke-direct/range {v11 .. v22}, LZ3/v;-><init>(IIIIIIIJLZ3/v$a;Lz3/z;)V

    .line 808
    .line 809
    .line 810
    :goto_15
    move-object v2, v11

    .line 811
    goto :goto_18

    .line 812
    :cond_21
    if-ne v11, v10, :cond_23

    .line 813
    .line 814
    new-instance v8, LC3/K;

    .line 815
    .line 816
    invoke-direct {v8, v3}, LC3/K;-><init>(I)V

    .line 817
    .line 818
    .line 819
    iget-object v9, v8, LC3/K;->a:[B

    .line 820
    .line 821
    const/4 v12, 0x0

    .line 822
    invoke-virtual {v5, v9, v12, v3, v12}, LZ3/j;->readFully([BIIZ)Z

    .line 823
    .line 824
    .line 825
    invoke-virtual {v8, v7}, LC3/K;->O(I)V

    .line 826
    .line 827
    .line 828
    invoke-static {v8}, Ll4/a;->b(LC3/K;)Ll4/a;

    .line 829
    .line 830
    .line 831
    move-result-object v3

    .line 832
    invoke-static {v3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    new-instance v5, Lz3/z;

    .line 837
    .line 838
    invoke-direct {v5, v3}, Lz3/z;-><init>(Ljava/util/List;)V

    .line 839
    .line 840
    .line 841
    if-nez v1, :cond_22

    .line 842
    .line 843
    :goto_16
    move-object/from16 v22, v5

    .line 844
    .line 845
    goto :goto_17

    .line 846
    :cond_22
    invoke-virtual {v1, v5}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 847
    .line 848
    .line 849
    move-result-object v5

    .line 850
    goto :goto_16

    .line 851
    :goto_17
    new-instance v11, LZ3/v;

    .line 852
    .line 853
    iget-wide v8, v2, LZ3/v;->j:J

    .line 854
    .line 855
    iget-object v1, v2, LZ3/v;->k:LZ3/v$a;

    .line 856
    .line 857
    iget v12, v2, LZ3/v;->a:I

    .line 858
    .line 859
    iget v13, v2, LZ3/v;->b:I

    .line 860
    .line 861
    iget v14, v2, LZ3/v;->c:I

    .line 862
    .line 863
    iget v15, v2, LZ3/v;->d:I

    .line 864
    .line 865
    iget v3, v2, LZ3/v;->e:I

    .line 866
    .line 867
    iget v5, v2, LZ3/v;->g:I

    .line 868
    .line 869
    iget v2, v2, LZ3/v;->h:I

    .line 870
    .line 871
    move-object/from16 v21, v1

    .line 872
    .line 873
    move/from16 v18, v2

    .line 874
    .line 875
    move/from16 v16, v3

    .line 876
    .line 877
    move/from16 v17, v5

    .line 878
    .line 879
    move-wide/from16 v19, v8

    .line 880
    .line 881
    invoke-direct/range {v11 .. v22}, LZ3/v;-><init>(IIIIIIIJLZ3/v$a;Lz3/z;)V

    .line 882
    .line 883
    .line 884
    goto :goto_15

    .line 885
    :cond_23
    const/4 v12, 0x0

    .line 886
    invoke-virtual {v5, v3, v12}, LZ3/j;->h(IZ)Z

    .line 887
    .line 888
    .line 889
    :goto_18
    sget v1, LC3/d0;->a:I

    .line 890
    .line 891
    iput-object v2, v0, Le4/b;->i:LZ3/v;

    .line 892
    .line 893
    move/from16 v29, v4

    .line 894
    .line 895
    const/4 v1, 0x0

    .line 896
    const/4 v8, 0x3

    .line 897
    const/4 v9, 0x7

    .line 898
    goto/16 :goto_12

    .line 899
    .line 900
    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 901
    .line 902
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 903
    .line 904
    .line 905
    throw v0

    .line 906
    :cond_25
    iget-object v1, v0, Le4/b;->i:LZ3/v;

    .line 907
    .line 908
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 909
    .line 910
    .line 911
    iget-object v1, v0, Le4/b;->i:LZ3/v;

    .line 912
    .line 913
    iget v1, v1, LZ3/v;->c:I

    .line 914
    .line 915
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    .line 916
    .line 917
    .line 918
    move-result v1

    .line 919
    iput v1, v0, Le4/b;->j:I

    .line 920
    .line 921
    iget-object v1, v0, Le4/b;->i:LZ3/v;

    .line 922
    .line 923
    iget-object v2, v0, Le4/b;->h:Lz3/z;

    .line 924
    .line 925
    invoke-virtual {v1, v6, v2}, LZ3/v;->c([BLz3/z;)Lz3/r;

    .line 926
    .line 927
    .line 928
    move-result-object v1

    .line 929
    iget-object v2, v0, Le4/b;->f:LZ3/M;

    .line 930
    .line 931
    invoke-virtual {v1}, Lz3/r;->a()Lz3/r$a;

    .line 932
    .line 933
    .line 934
    move-result-object v1

    .line 935
    const-string v3, "audio/flac"

    .line 936
    .line 937
    invoke-static {v3}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    move-result-object v3

    .line 941
    iput-object v3, v1, Lz3/r$a;->m:Ljava/lang/String;

    .line 942
    .line 943
    invoke-static {v1, v2}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 944
    .line 945
    .line 946
    iget-object v1, v0, Le4/b;->f:LZ3/M;

    .line 947
    .line 948
    iget-object v2, v0, Le4/b;->i:LZ3/v;

    .line 949
    .line 950
    invoke-virtual {v2}, LZ3/v;->b()J

    .line 951
    .line 952
    .line 953
    move-result-wide v2

    .line 954
    invoke-interface {v1, v2, v3}, LZ3/M;->g(J)V

    .line 955
    .line 956
    .line 957
    iput v7, v0, Le4/b;->g:I

    .line 958
    .line 959
    const/4 v12, 0x0

    .line 960
    return v12

    .line 961
    :cond_26
    move v12, v5

    .line 962
    new-instance v1, LC3/K;

    .line 963
    .line 964
    invoke-direct {v1, v7}, LC3/K;-><init>(I)V

    .line 965
    .line 966
    .line 967
    iget-object v2, v1, LC3/K;->a:[B

    .line 968
    .line 969
    move-object/from16 v3, p1

    .line 970
    .line 971
    check-cast v3, LZ3/j;

    .line 972
    .line 973
    invoke-virtual {v3, v2, v12, v7, v12}, LZ3/j;->readFully([BIIZ)Z

    .line 974
    .line 975
    .line 976
    invoke-virtual {v1}, LC3/K;->C()J

    .line 977
    .line 978
    .line 979
    move-result-wide v1

    .line 980
    const-wide/32 v5, 0x664c6143

    .line 981
    .line 982
    .line 983
    cmp-long v1, v1, v5

    .line 984
    .line 985
    if-nez v1, :cond_27

    .line 986
    .line 987
    const/4 v1, 0x3

    .line 988
    iput v1, v0, Le4/b;->g:I

    .line 989
    .line 990
    return v12

    .line 991
    :cond_27
    const-string v0, "Failed to read FLAC stream marker."

    .line 992
    .line 993
    invoke-static {v4, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 994
    .line 995
    .line 996
    move-result-object v0

    .line 997
    throw v0

    .line 998
    :cond_28
    move v12, v5

    .line 999
    array-length v2, v6

    .line 1000
    move-object/from16 v3, p1

    .line 1001
    .line 1002
    check-cast v3, LZ3/j;

    .line 1003
    .line 1004
    invoke-virtual {v3, v6, v12, v2, v12}, LZ3/j;->peekFully([BIIZ)Z

    .line 1005
    .line 1006
    .line 1007
    move-object/from16 v2, p1

    .line 1008
    .line 1009
    check-cast v2, LZ3/j;

    .line 1010
    .line 1011
    iput v12, v2, LZ3/j;->f:I

    .line 1012
    .line 1013
    iput v1, v0, Le4/b;->g:I

    .line 1014
    .line 1015
    return v12

    .line 1016
    :cond_29
    move v12, v5

    .line 1017
    move-object/from16 v1, p1

    .line 1018
    .line 1019
    check-cast v1, LZ3/j;

    .line 1020
    .line 1021
    iput v12, v1, LZ3/j;->f:I

    .line 1022
    .line 1023
    move-object/from16 v1, p1

    .line 1024
    .line 1025
    check-cast v1, LZ3/j;

    .line 1026
    .line 1027
    invoke-virtual {v1}, LZ3/j;->getPeekPosition()J

    .line 1028
    .line 1029
    .line 1030
    move-result-wide v5

    .line 1031
    iget-boolean v3, v0, Le4/b;->c:Z

    .line 1032
    .line 1033
    if-nez v3, :cond_2a

    .line 1034
    .line 1035
    move-object v3, v4

    .line 1036
    goto :goto_19

    .line 1037
    :cond_2a
    sget-object v3, Ln4/g;->c:LG3/f;

    .line 1038
    .line 1039
    :goto_19
    new-instance v7, LZ3/B;

    .line 1040
    .line 1041
    invoke-direct {v7}, LZ3/B;-><init>()V

    .line 1042
    .line 1043
    .line 1044
    const/4 v12, 0x0

    .line 1045
    invoke-virtual {v7, v1, v3, v12}, LZ3/B;->a(LZ3/j;Ln4/g$a;I)Lz3/z;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v3

    .line 1049
    if-eqz v3, :cond_2c

    .line 1050
    .line 1051
    iget-object v7, v3, Lz3/z;->a:[Lz3/z$a;

    .line 1052
    .line 1053
    array-length v7, v7

    .line 1054
    if-nez v7, :cond_2b

    .line 1055
    .line 1056
    goto :goto_1a

    .line 1057
    :cond_2b
    move-object v4, v3

    .line 1058
    :cond_2c
    :goto_1a
    invoke-virtual {v1}, LZ3/j;->getPeekPosition()J

    .line 1059
    .line 1060
    .line 1061
    move-result-wide v7

    .line 1062
    sub-long/2addr v7, v5

    .line 1063
    long-to-int v3, v7

    .line 1064
    const/4 v12, 0x0

    .line 1065
    invoke-virtual {v1, v3, v12}, LZ3/j;->h(IZ)Z

    .line 1066
    .line 1067
    .line 1068
    iput-object v4, v0, Le4/b;->h:Lz3/z;

    .line 1069
    .line 1070
    iput v2, v0, Le4/b;->g:I

    .line 1071
    .line 1072
    return v12
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, v0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    iput p2, p0, Le4/b;->g:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Le4/b;->l:Le4/a;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, p3, p4}, LZ3/e;->c(J)V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    cmp-long p1, p3, v0

    .line 19
    .line 20
    if-nez p1, :cond_2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const-wide/16 v0, -0x1

    .line 24
    .line 25
    :goto_1
    iput-wide v0, p0, Le4/b;->n:J

    .line 26
    .line 27
    iput p2, p0, Le4/b;->m:I

    .line 28
    .line 29
    iget-object p0, p0, Le4/b;->b:LC3/K;

    .line 30
    .line 31
    invoke-virtual {p0, p2}, LC3/K;->K(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
