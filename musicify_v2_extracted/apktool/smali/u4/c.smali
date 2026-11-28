.class public final Lu4/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public a:LZ3/p;

.field public b:Lu4/h;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu4/c;->a:LZ3/p;

    .line 2
    .line 3
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    check-cast p1, LZ3/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu4/c;->f(LZ3/j;)Z

    .line 4
    .line 5
    .line 6
    move-result p0
    :try_end_0
    .catch Lz3/B; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p0

    .line 8
    :catch_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lu4/c;->a:LZ3/p;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lu4/c;->b:Lu4/h;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    move-object/from16 v1, p1

    .line 14
    .line 15
    check-cast v1, LZ3/j;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lu4/c;->f(LZ3/j;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    iput v2, v1, LZ3/j;->f:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "Failed to determine bitstream type"

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_0
    iget-boolean v1, v0, Lu4/c;->c:Z

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    iget-object v1, v0, Lu4/c;->a:LZ3/p;

    .line 40
    .line 41
    invoke-interface {v1, v2, v3}, LZ3/p;->track(II)LZ3/M;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v4, v0, Lu4/c;->a:LZ3/p;

    .line 46
    .line 47
    invoke-interface {v4}, LZ3/p;->endTracks()V

    .line 48
    .line 49
    .line 50
    iget-object v4, v0, Lu4/c;->b:Lu4/h;

    .line 51
    .line 52
    iget-object v5, v0, Lu4/c;->a:LZ3/p;

    .line 53
    .line 54
    iput-object v5, v4, Lu4/h;->c:LZ3/p;

    .line 55
    .line 56
    iput-object v1, v4, Lu4/h;->b:LZ3/M;

    .line 57
    .line 58
    invoke-virtual {v4, v3}, Lu4/h;->d(Z)V

    .line 59
    .line 60
    .line 61
    iput-boolean v3, v0, Lu4/c;->c:Z

    .line 62
    .line 63
    :cond_2
    iget-object v7, v0, Lu4/c;->b:Lu4/h;

    .line 64
    .line 65
    iget-object v0, v7, Lu4/h;->b:LZ3/M;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    sget v0, LC3/d0;->a:I

    .line 71
    .line 72
    iget v0, v7, Lu4/h;->h:I

    .line 73
    .line 74
    iget-object v1, v7, Lu4/h;->a:Lu4/d;

    .line 75
    .line 76
    const-wide/16 v4, -0x1

    .line 77
    .line 78
    const/4 v6, -0x1

    .line 79
    const/4 v8, 0x3

    .line 80
    const/4 v9, 0x2

    .line 81
    if-eqz v0, :cond_c

    .line 82
    .line 83
    if-eq v0, v3, :cond_b

    .line 84
    .line 85
    if-eq v0, v9, :cond_4

    .line 86
    .line 87
    if-ne v0, v8, :cond_3

    .line 88
    .line 89
    return v6

    .line 90
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_4
    iget-object v0, v7, Lu4/h;->d:Lu4/f;

    .line 97
    .line 98
    move-object/from16 v9, p1

    .line 99
    .line 100
    check-cast v9, LZ3/j;

    .line 101
    .line 102
    invoke-interface {v0, v9}, Lu4/f;->a(LZ3/j;)J

    .line 103
    .line 104
    .line 105
    move-result-wide v10

    .line 106
    const-wide/16 v12, 0x0

    .line 107
    .line 108
    cmp-long v0, v10, v12

    .line 109
    .line 110
    if-ltz v0, :cond_5

    .line 111
    .line 112
    move-object/from16 v0, p2

    .line 113
    .line 114
    iput-wide v10, v0, LZ3/E;->a:J

    .line 115
    .line 116
    return v3

    .line 117
    :cond_5
    cmp-long v0, v10, v4

    .line 118
    .line 119
    if-gez v0, :cond_6

    .line 120
    .line 121
    const-wide/16 v14, 0x2

    .line 122
    .line 123
    add-long/2addr v10, v14

    .line 124
    neg-long v10, v10

    .line 125
    invoke-virtual {v7, v10, v11}, Lu4/h;->a(J)V

    .line 126
    .line 127
    .line 128
    :cond_6
    iget-boolean v0, v7, Lu4/h;->l:Z

    .line 129
    .line 130
    if-nez v0, :cond_7

    .line 131
    .line 132
    iget-object v0, v7, Lu4/h;->d:Lu4/f;

    .line 133
    .line 134
    invoke-interface {v0}, Lu4/f;->createSeekMap()LZ3/F;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    iget-object v10, v7, Lu4/h;->c:LZ3/p;

    .line 142
    .line 143
    invoke-interface {v10, v0}, LZ3/p;->b(LZ3/F;)V

    .line 144
    .line 145
    .line 146
    iget-object v10, v7, Lu4/h;->b:LZ3/M;

    .line 147
    .line 148
    invoke-interface {v0}, LZ3/F;->getDurationUs()J

    .line 149
    .line 150
    .line 151
    move-result-wide v14

    .line 152
    invoke-interface {v10, v14, v15}, LZ3/M;->g(J)V

    .line 153
    .line 154
    .line 155
    iput-boolean v3, v7, Lu4/h;->l:Z

    .line 156
    .line 157
    :cond_7
    iget-wide v10, v7, Lu4/h;->k:J

    .line 158
    .line 159
    cmp-long v0, v10, v12

    .line 160
    .line 161
    if-gtz v0, :cond_9

    .line 162
    .line 163
    invoke-virtual {v1, v9}, Lu4/d;->b(LZ3/j;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_8

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_8
    iput v8, v7, Lu4/h;->h:I

    .line 171
    .line 172
    return v6

    .line 173
    :cond_9
    :goto_1
    iput-wide v12, v7, Lu4/h;->k:J

    .line 174
    .line 175
    iget-object v0, v1, Lu4/d;->b:LC3/K;

    .line 176
    .line 177
    invoke-virtual {v7, v0}, Lu4/h;->b(LC3/K;)J

    .line 178
    .line 179
    .line 180
    move-result-wide v8

    .line 181
    cmp-long v1, v8, v12

    .line 182
    .line 183
    if-ltz v1, :cond_a

    .line 184
    .line 185
    iget-wide v10, v7, Lu4/h;->g:J

    .line 186
    .line 187
    add-long v12, v10, v8

    .line 188
    .line 189
    iget-wide v14, v7, Lu4/h;->e:J

    .line 190
    .line 191
    cmp-long v1, v12, v14

    .line 192
    .line 193
    if-ltz v1, :cond_a

    .line 194
    .line 195
    const-wide/32 v12, 0xf4240

    .line 196
    .line 197
    .line 198
    mul-long/2addr v10, v12

    .line 199
    iget v1, v7, Lu4/h;->i:I

    .line 200
    .line 201
    int-to-long v12, v1

    .line 202
    div-long v15, v10, v12

    .line 203
    .line 204
    iget-object v1, v7, Lu4/h;->b:LZ3/M;

    .line 205
    .line 206
    iget v3, v0, LC3/K;->c:I

    .line 207
    .line 208
    invoke-interface {v1, v3, v0}, LZ3/M;->b(ILC3/K;)V

    .line 209
    .line 210
    .line 211
    iget-object v14, v7, Lu4/h;->b:LZ3/M;

    .line 212
    .line 213
    iget v0, v0, LC3/K;->c:I

    .line 214
    .line 215
    const/16 v19, 0x0

    .line 216
    .line 217
    const/16 v20, 0x0

    .line 218
    .line 219
    const/16 v17, 0x1

    .line 220
    .line 221
    move/from16 v18, v0

    .line 222
    .line 223
    invoke-interface/range {v14 .. v20}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 224
    .line 225
    .line 226
    iput-wide v4, v7, Lu4/h;->e:J

    .line 227
    .line 228
    :cond_a
    iget-wide v0, v7, Lu4/h;->g:J

    .line 229
    .line 230
    add-long/2addr v0, v8

    .line 231
    iput-wide v0, v7, Lu4/h;->g:J

    .line 232
    .line 233
    return v2

    .line 234
    :cond_b
    iget-wide v0, v7, Lu4/h;->f:J

    .line 235
    .line 236
    long-to-int v0, v0

    .line 237
    move-object/from16 v1, p1

    .line 238
    .line 239
    check-cast v1, LZ3/j;

    .line 240
    .line 241
    invoke-virtual {v1, v0, v2}, LZ3/j;->h(IZ)Z

    .line 242
    .line 243
    .line 244
    iput v9, v7, Lu4/h;->h:I

    .line 245
    .line 246
    return v2

    .line 247
    :cond_c
    :goto_2
    move-object/from16 v0, p1

    .line 248
    .line 249
    check-cast v0, LZ3/j;

    .line 250
    .line 251
    invoke-virtual {v1, v0}, Lu4/d;->b(LZ3/j;)Z

    .line 252
    .line 253
    .line 254
    move-result v10

    .line 255
    if-nez v10, :cond_d

    .line 256
    .line 257
    iput v8, v7, Lu4/h;->h:I

    .line 258
    .line 259
    return v6

    .line 260
    :cond_d
    iget-wide v10, v0, LZ3/j;->d:J

    .line 261
    .line 262
    iget-wide v12, v7, Lu4/h;->f:J

    .line 263
    .line 264
    sub-long/2addr v10, v12

    .line 265
    iput-wide v10, v7, Lu4/h;->k:J

    .line 266
    .line 267
    iget-object v0, v7, Lu4/h;->j:Lu4/h$a;

    .line 268
    .line 269
    iget-object v10, v1, Lu4/d;->b:LC3/K;

    .line 270
    .line 271
    invoke-virtual {v7, v10, v12, v13, v0}, Lu4/h;->c(LC3/K;JLu4/h$a;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_e

    .line 276
    .line 277
    move-object/from16 v0, p1

    .line 278
    .line 279
    check-cast v0, LZ3/j;

    .line 280
    .line 281
    iget-wide v10, v0, LZ3/j;->d:J

    .line 282
    .line 283
    iput-wide v10, v7, Lu4/h;->f:J

    .line 284
    .line 285
    goto :goto_2

    .line 286
    :cond_e
    iget-object v0, v7, Lu4/h;->j:Lu4/h$a;

    .line 287
    .line 288
    iget-object v0, v0, Lu4/h$a;->a:Lz3/r;

    .line 289
    .line 290
    iget v6, v0, Lz3/r;->H:I

    .line 291
    .line 292
    iput v6, v7, Lu4/h;->i:I

    .line 293
    .line 294
    iget-boolean v6, v7, Lu4/h;->m:Z

    .line 295
    .line 296
    if-nez v6, :cond_f

    .line 297
    .line 298
    iget-object v6, v7, Lu4/h;->b:LZ3/M;

    .line 299
    .line 300
    invoke-interface {v6, v0}, LZ3/M;->f(Lz3/r;)V

    .line 301
    .line 302
    .line 303
    iput-boolean v3, v7, Lu4/h;->m:Z

    .line 304
    .line 305
    :cond_f
    iget-object v0, v7, Lu4/h;->j:Lu4/h$a;

    .line 306
    .line 307
    iget-object v0, v0, Lu4/h$a;->b:Lu4/b$a;

    .line 308
    .line 309
    if-eqz v0, :cond_10

    .line 310
    .line 311
    iput-object v0, v7, Lu4/h;->d:Lu4/f;

    .line 312
    .line 313
    :goto_3
    move v1, v9

    .line 314
    move-object v0, v10

    .line 315
    goto :goto_5

    .line 316
    :cond_10
    move-object/from16 v0, p1

    .line 317
    .line 318
    check-cast v0, LZ3/j;

    .line 319
    .line 320
    iget-wide v11, v0, LZ3/j;->c:J

    .line 321
    .line 322
    cmp-long v0, v11, v4

    .line 323
    .line 324
    if-nez v0, :cond_11

    .line 325
    .line 326
    new-instance v0, Lu4/h$b;

    .line 327
    .line 328
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 329
    .line 330
    .line 331
    iput-object v0, v7, Lu4/h;->d:Lu4/f;

    .line 332
    .line 333
    goto :goto_3

    .line 334
    :cond_11
    iget-object v0, v1, Lu4/d;->a:Lu4/e;

    .line 335
    .line 336
    iget v1, v0, Lu4/e;->a:I

    .line 337
    .line 338
    and-int/lit8 v1, v1, 0x4

    .line 339
    .line 340
    if-eqz v1, :cond_12

    .line 341
    .line 342
    move/from16 v16, v3

    .line 343
    .line 344
    goto :goto_4

    .line 345
    :cond_12
    move/from16 v16, v2

    .line 346
    .line 347
    :goto_4
    new-instance v6, Lu4/a;

    .line 348
    .line 349
    move v1, v9

    .line 350
    iget-wide v8, v7, Lu4/h;->f:J

    .line 351
    .line 352
    iget v3, v0, Lu4/e;->d:I

    .line 353
    .line 354
    iget v4, v0, Lu4/e;->e:I

    .line 355
    .line 356
    add-int/2addr v3, v4

    .line 357
    int-to-long v3, v3

    .line 358
    iget-wide v14, v0, Lu4/e;->b:J

    .line 359
    .line 360
    move-object v0, v10

    .line 361
    move-wide v10, v11

    .line 362
    move-wide v12, v3

    .line 363
    invoke-direct/range {v6 .. v16}, Lu4/a;-><init>(Lu4/h;JJJJZ)V

    .line 364
    .line 365
    .line 366
    iput-object v6, v7, Lu4/h;->d:Lu4/f;

    .line 367
    .line 368
    :goto_5
    iput v1, v7, Lu4/h;->h:I

    .line 369
    .line 370
    iget-object v1, v0, LC3/K;->a:[B

    .line 371
    .line 372
    array-length v3, v1

    .line 373
    const v4, 0xfe01

    .line 374
    .line 375
    .line 376
    if-ne v3, v4, :cond_13

    .line 377
    .line 378
    return v2

    .line 379
    :cond_13
    iget v3, v0, LC3/K;->c:I

    .line 380
    .line 381
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    iget v3, v0, LC3/K;->c:I

    .line 390
    .line 391
    invoke-virtual {v0, v1, v3}, LC3/K;->L([BI)V

    .line 392
    .line 393
    .line 394
    return v2
.end method

.method public final f(LZ3/j;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lu4/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lu4/e;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, p1, v1}, Lu4/e;->a(LZ3/j;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    iget v2, v0, Lu4/e;->a:I

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    and-int/2addr v2, v4

    .line 18
    if-eq v2, v4, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget v0, v0, Lu4/e;->e:I

    .line 22
    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    new-instance v2, LC3/K;

    .line 30
    .line 31
    invoke-direct {v2, v0}, LC3/K;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iget-object v4, v2, LC3/K;->a:[B

    .line 35
    .line 36
    invoke-virtual {p1, v4, v3, v0, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, LC3/K;->N(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, LC3/K;->a()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/4 v0, 0x5

    .line 47
    if-lt p1, v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2}, LC3/K;->A()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    const/16 v0, 0x7f

    .line 54
    .line 55
    if-ne p1, v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {v2}, LC3/K;->C()J

    .line 58
    .line 59
    .line 60
    move-result-wide v4

    .line 61
    const-wide/32 v6, 0x464c4143

    .line 62
    .line 63
    .line 64
    cmp-long p1, v4, v6

    .line 65
    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    new-instance p1, Lu4/b;

    .line 69
    .line 70
    invoke-direct {p1}, Lu4/h;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lu4/c;->b:Lu4/h;

    .line 74
    .line 75
    return v1

    .line 76
    :cond_1
    invoke-virtual {v2, v3}, LC3/K;->N(I)V

    .line 77
    .line 78
    .line 79
    :try_start_0
    invoke-static {v1, v2, v1}, LZ3/P;->d(ILC3/K;Z)Z

    .line 80
    .line 81
    .line 82
    move-result p1
    :try_end_0
    .catch Lz3/B; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move p1, v3

    .line 85
    :goto_0
    if-eqz p1, :cond_2

    .line 86
    .line 87
    new-instance p1, Lu4/i;

    .line 88
    .line 89
    invoke-direct {p1}, Lu4/h;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, Lu4/c;->b:Lu4/h;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-virtual {v2, v3}, LC3/K;->N(I)V

    .line 96
    .line 97
    .line 98
    sget-object p1, Lu4/g;->o:[B

    .line 99
    .line 100
    invoke-static {v2, p1}, Lu4/g;->e(LC3/K;[B)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_3

    .line 105
    .line 106
    new-instance p1, Lu4/g;

    .line 107
    .line 108
    invoke-direct {p1}, Lu4/h;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, Lu4/c;->b:Lu4/h;

    .line 112
    .line 113
    :goto_1
    return v1

    .line 114
    :cond_3
    :goto_2
    return v3
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 5

    .line 1
    iget-object p0, p0, Lu4/c;->b:Lu4/h;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lu4/h;->a:Lu4/d;

    .line 6
    .line 7
    iget-object v1, v0, Lu4/d;->a:Lu4/e;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, Lu4/e;->a:I

    .line 11
    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    iput-wide v3, v1, Lu4/e;->b:J

    .line 15
    .line 16
    iput v2, v1, Lu4/e;->c:I

    .line 17
    .line 18
    iput v2, v1, Lu4/e;->d:I

    .line 19
    .line 20
    iput v2, v1, Lu4/e;->e:I

    .line 21
    .line 22
    iget-object v1, v0, Lu4/d;->b:LC3/K;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, LC3/K;->K(I)V

    .line 25
    .line 26
    .line 27
    const/4 v1, -0x1

    .line 28
    iput v1, v0, Lu4/d;->c:I

    .line 29
    .line 30
    iput-boolean v2, v0, Lu4/d;->e:Z

    .line 31
    .line 32
    cmp-long p1, p1, v3

    .line 33
    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    iget-boolean p1, p0, Lu4/h;->l:Z

    .line 37
    .line 38
    xor-int/lit8 p1, p1, 0x1

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lu4/h;->d(Z)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget p1, p0, Lu4/h;->h:I

    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    iget p1, p0, Lu4/h;->i:I

    .line 49
    .line 50
    int-to-long p1, p1

    .line 51
    mul-long/2addr p1, p3

    .line 52
    const-wide/32 p3, 0xf4240

    .line 53
    .line 54
    .line 55
    div-long/2addr p1, p3

    .line 56
    iput-wide p1, p0, Lu4/h;->e:J

    .line 57
    .line 58
    iget-object p3, p0, Lu4/h;->d:Lu4/f;

    .line 59
    .line 60
    sget p4, LC3/d0;->a:I

    .line 61
    .line 62
    invoke-interface {p3, p1, p2}, Lu4/f;->startSeek(J)V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x2

    .line 66
    iput p1, p0, Lu4/h;->h:I

    .line 67
    .line 68
    :cond_1
    return-void
.end method
