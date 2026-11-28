.class public final Lb4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb4/b$b;,
        Lb4/b$a;
    }
.end annotation


# instance fields
.field public final a:LC3/K;

.field public final b:Lb4/b$b;

.field public final c:Z

.field public final d:Lw4/e;

.field public e:I

.field public f:LZ3/p;

.field public g:Lb4/c;

.field public h:J

.field public i:[Lb4/e;

.field public j:J

.field public k:Lb4/e;

.field public l:I

.field public m:J

.field public n:J

.field public o:I

.field public p:Z


# direct methods
.method public constructor <init>(ILw4/e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lb4/b;->d:Lw4/e;

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    and-int/2addr p1, p2

    .line 8
    const/4 v0, 0x0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move p2, v0

    .line 13
    :goto_0
    iput-boolean p2, p0, Lb4/b;->c:Z

    .line 14
    .line 15
    new-instance p1, LC3/K;

    .line 16
    .line 17
    const/16 p2, 0xc

    .line 18
    .line 19
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lb4/b;->a:LC3/K;

    .line 23
    .line 24
    new-instance p1, Lb4/b$b;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lb4/b;->b:Lb4/b$b;

    .line 30
    .line 31
    new-instance p1, LM5/c;

    .line 32
    .line 33
    const/4 p2, 0x4

    .line 34
    invoke-direct {p1, p2}, LM5/c;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lb4/b;->f:LZ3/p;

    .line 38
    .line 39
    new-array p1, v0, [Lb4/e;

    .line 40
    .line 41
    iput-object p1, p0, Lb4/b;->i:[Lb4/e;

    .line 42
    .line 43
    const-wide/16 p1, -0x1

    .line 44
    .line 45
    iput-wide p1, p0, Lb4/b;->m:J

    .line 46
    .line 47
    iput-wide p1, p0, Lb4/b;->n:J

    .line 48
    .line 49
    const/4 p1, -0x1

    .line 50
    iput p1, p0, Lb4/b;->l:I

    .line 51
    .line 52
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    iput-wide p1, p0, Lb4/b;->h:J

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lb4/b;->e:I

    .line 3
    .line 4
    iget-boolean v0, p0, Lb4/b;->c:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lw4/o;

    .line 9
    .line 10
    iget-object v1, p0, Lb4/b;->d:Lw4/e;

    .line 11
    .line 12
    invoke-direct {v0, p1, v1}, Lw4/o;-><init>(LZ3/p;Lw4/n$a;)V

    .line 13
    .line 14
    .line 15
    move-object p1, v0

    .line 16
    :cond_0
    iput-object p1, p0, Lb4/b;->f:LZ3/p;

    .line 17
    .line 18
    const-wide/16 v0, -0x1

    .line 19
    .line 20
    iput-wide v0, p0, Lb4/b;->j:J

    .line 21
    .line 22
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lb4/b;->a:LC3/K;

    .line 2
    .line 3
    iget-object v0, p0, LC3/K;->a:[B

    .line 4
    .line 5
    check-cast p1, LZ3/j;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0xc

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1, v2, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, LC3/K;->N(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LC3/K;->o()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const v0, 0x46464952

    .line 21
    .line 22
    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x4

    .line 27
    invoke-virtual {p0, p1}, LC3/K;->O(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LC3/K;->o()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const p1, 0x20495641

    .line 35
    .line 36
    .line 37
    if-ne p0, p1, :cond_1

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    :goto_0
    return v1
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 23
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
    const/4 v2, 0x1

    .line 6
    iget-wide v3, v0, Lb4/b;->j:J

    .line 7
    .line 8
    const-wide/16 v5, -0x1

    .line 9
    .line 10
    cmp-long v7, v3, v5

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v7, :cond_2

    .line 14
    .line 15
    move-object v7, v1

    .line 16
    check-cast v7, LZ3/j;

    .line 17
    .line 18
    iget-wide v9, v7, LZ3/j;->d:J

    .line 19
    .line 20
    cmp-long v7, v3, v9

    .line 21
    .line 22
    if-ltz v7, :cond_0

    .line 23
    .line 24
    const-wide/32 v11, 0x40000

    .line 25
    .line 26
    .line 27
    add-long/2addr v11, v9

    .line 28
    cmp-long v7, v3, v11

    .line 29
    .line 30
    if-lez v7, :cond_1

    .line 31
    .line 32
    :cond_0
    move-object/from16 v7, p2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sub-long/2addr v3, v9

    .line 36
    long-to-int v3, v3

    .line 37
    move-object v4, v1

    .line 38
    check-cast v4, LZ3/j;

    .line 39
    .line 40
    invoke-virtual {v4, v3, v8}, LZ3/j;->h(IZ)Z

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :goto_0
    iput-wide v3, v7, LZ3/E;->a:J

    .line 45
    .line 46
    move v3, v2

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    :goto_1
    move v3, v8

    .line 49
    :goto_2
    iput-wide v5, v0, Lb4/b;->j:J

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    return v2

    .line 54
    :cond_3
    iget v3, v0, Lb4/b;->e:I

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    const v7, 0x6c726468

    .line 58
    .line 59
    .line 60
    const/4 v9, 0x6

    .line 61
    const/16 v11, 0x10

    .line 62
    .line 63
    const v12, 0x69766f6d

    .line 64
    .line 65
    .line 66
    const/4 v14, 0x4

    .line 67
    const/16 v15, 0x8

    .line 68
    .line 69
    move-wide/from16 v16, v5

    .line 70
    .line 71
    const-wide/16 v18, 0x8

    .line 72
    .line 73
    const/16 p2, 0x3

    .line 74
    .line 75
    iget-object v10, v0, Lb4/b;->b:Lb4/b$b;

    .line 76
    .line 77
    const/16 v20, 0x2

    .line 78
    .line 79
    iget-object v13, v0, Lb4/b;->a:LC3/K;

    .line 80
    .line 81
    packed-switch v3, :pswitch_data_0

    .line 82
    .line 83
    .line 84
    new-instance v0, Ljava/lang/AssertionError;

    .line 85
    .line 86
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 87
    .line 88
    .line 89
    throw v0

    .line 90
    :pswitch_0
    move-object v3, v1

    .line 91
    check-cast v3, LZ3/j;

    .line 92
    .line 93
    iget-wide v9, v3, LZ3/j;->d:J

    .line 94
    .line 95
    iget-wide v5, v0, Lb4/b;->n:J

    .line 96
    .line 97
    cmp-long v5, v9, v5

    .line 98
    .line 99
    if-ltz v5, :cond_4

    .line 100
    .line 101
    const/4 v0, -0x1

    .line 102
    return v0

    .line 103
    :cond_4
    iget-object v5, v0, Lb4/b;->k:Lb4/e;

    .line 104
    .line 105
    if-eqz v5, :cond_a

    .line 106
    .line 107
    iget v3, v5, Lb4/e;->h:I

    .line 108
    .line 109
    iget-object v6, v5, Lb4/e;->b:LZ3/M;

    .line 110
    .line 111
    invoke-interface {v6, v1, v3, v8}, LZ3/M;->a(Lz3/m;IZ)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    sub-int/2addr v3, v1

    .line 116
    iput v3, v5, Lb4/e;->h:I

    .line 117
    .line 118
    if-nez v3, :cond_5

    .line 119
    .line 120
    move v1, v2

    .line 121
    goto :goto_3

    .line 122
    :cond_5
    move v1, v8

    .line 123
    :goto_3
    if-eqz v1, :cond_8

    .line 124
    .line 125
    iget v3, v5, Lb4/e;->g:I

    .line 126
    .line 127
    if-lez v3, :cond_7

    .line 128
    .line 129
    iget v3, v5, Lb4/e;->i:I

    .line 130
    .line 131
    iget-wide v6, v5, Lb4/e;->e:J

    .line 132
    .line 133
    int-to-long v9, v3

    .line 134
    mul-long/2addr v6, v9

    .line 135
    iget v9, v5, Lb4/e;->f:I

    .line 136
    .line 137
    int-to-long v9, v9

    .line 138
    div-long v12, v6, v9

    .line 139
    .line 140
    iget-object v6, v5, Lb4/e;->n:[I

    .line 141
    .line 142
    invoke-static {v6, v3}, Ljava/util/Arrays;->binarySearch([II)I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-ltz v3, :cond_6

    .line 147
    .line 148
    move v14, v2

    .line 149
    goto :goto_4

    .line 150
    :cond_6
    move v14, v8

    .line 151
    :goto_4
    iget v15, v5, Lb4/e;->g:I

    .line 152
    .line 153
    const/16 v16, 0x0

    .line 154
    .line 155
    const/16 v17, 0x0

    .line 156
    .line 157
    iget-object v11, v5, Lb4/e;->b:LZ3/M;

    .line 158
    .line 159
    invoke-interface/range {v11 .. v17}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 160
    .line 161
    .line 162
    :cond_7
    iget v3, v5, Lb4/e;->i:I

    .line 163
    .line 164
    add-int/2addr v3, v2

    .line 165
    iput v3, v5, Lb4/e;->i:I

    .line 166
    .line 167
    :cond_8
    if-eqz v1, :cond_9

    .line 168
    .line 169
    iput-object v4, v0, Lb4/b;->k:Lb4/e;

    .line 170
    .line 171
    :cond_9
    return v8

    .line 172
    :cond_a
    check-cast v1, LZ3/j;

    .line 173
    .line 174
    iget-wide v5, v1, LZ3/j;->d:J

    .line 175
    .line 176
    const-wide/16 v9, 0x1

    .line 177
    .line 178
    and-long/2addr v5, v9

    .line 179
    cmp-long v5, v5, v9

    .line 180
    .line 181
    if-nez v5, :cond_b

    .line 182
    .line 183
    invoke-virtual {v1, v2, v8}, LZ3/j;->h(IZ)Z

    .line 184
    .line 185
    .line 186
    :cond_b
    iget-object v5, v13, LC3/K;->a:[B

    .line 187
    .line 188
    const/16 v6, 0xc

    .line 189
    .line 190
    invoke-virtual {v1, v5, v8, v6, v8}, LZ3/j;->peekFully([BIIZ)Z

    .line 191
    .line 192
    .line 193
    invoke-virtual {v13, v8}, LC3/K;->N(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v13}, LC3/K;->o()I

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    const v3, 0x5453494c

    .line 201
    .line 202
    .line 203
    if-ne v5, v3, :cond_d

    .line 204
    .line 205
    invoke-virtual {v13, v15}, LC3/K;->N(I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v13}, LC3/K;->o()I

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-ne v0, v12, :cond_c

    .line 213
    .line 214
    const/16 v15, 0xc

    .line 215
    .line 216
    :cond_c
    invoke-virtual {v1, v15, v8}, LZ3/j;->h(IZ)Z

    .line 217
    .line 218
    .line 219
    iput v8, v1, LZ3/j;->f:I

    .line 220
    .line 221
    return v8

    .line 222
    :cond_d
    invoke-virtual {v13}, LC3/K;->o()I

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    const v6, 0x4b4e554a    # 1.352225E7f

    .line 227
    .line 228
    .line 229
    if-ne v5, v6, :cond_e

    .line 230
    .line 231
    iget-wide v1, v1, LZ3/j;->d:J

    .line 232
    .line 233
    int-to-long v3, v3

    .line 234
    add-long/2addr v1, v3

    .line 235
    add-long v1, v1, v18

    .line 236
    .line 237
    iput-wide v1, v0, Lb4/b;->j:J

    .line 238
    .line 239
    return v8

    .line 240
    :cond_e
    invoke-virtual {v1, v15, v8}, LZ3/j;->h(IZ)Z

    .line 241
    .line 242
    .line 243
    iput v8, v1, LZ3/j;->f:I

    .line 244
    .line 245
    iget-object v6, v0, Lb4/b;->i:[Lb4/e;

    .line 246
    .line 247
    array-length v7, v6

    .line 248
    move v9, v8

    .line 249
    :goto_5
    if-ge v9, v7, :cond_11

    .line 250
    .line 251
    aget-object v10, v6, v9

    .line 252
    .line 253
    iget v11, v10, Lb4/e;->c:I

    .line 254
    .line 255
    if-eq v11, v5, :cond_10

    .line 256
    .line 257
    iget v11, v10, Lb4/e;->d:I

    .line 258
    .line 259
    if-ne v11, v5, :cond_f

    .line 260
    .line 261
    goto :goto_6

    .line 262
    :cond_f
    add-int/2addr v9, v2

    .line 263
    goto :goto_5

    .line 264
    :cond_10
    :goto_6
    move-object v4, v10

    .line 265
    :cond_11
    if-nez v4, :cond_12

    .line 266
    .line 267
    iget-wide v1, v1, LZ3/j;->d:J

    .line 268
    .line 269
    int-to-long v3, v3

    .line 270
    add-long/2addr v1, v3

    .line 271
    iput-wide v1, v0, Lb4/b;->j:J

    .line 272
    .line 273
    return v8

    .line 274
    :cond_12
    iput v3, v4, Lb4/e;->g:I

    .line 275
    .line 276
    iput v3, v4, Lb4/e;->h:I

    .line 277
    .line 278
    iput-object v4, v0, Lb4/b;->k:Lb4/e;

    .line 279
    .line 280
    return v8

    .line 281
    :pswitch_1
    new-instance v3, LC3/K;

    .line 282
    .line 283
    iget v5, v0, Lb4/b;->o:I

    .line 284
    .line 285
    invoke-direct {v3, v5}, LC3/K;-><init>(I)V

    .line 286
    .line 287
    .line 288
    iget-object v5, v3, LC3/K;->a:[B

    .line 289
    .line 290
    iget v6, v0, Lb4/b;->o:I

    .line 291
    .line 292
    check-cast v1, LZ3/j;

    .line 293
    .line 294
    invoke-virtual {v1, v5, v8, v6, v8}, LZ3/j;->readFully([BIIZ)Z

    .line 295
    .line 296
    .line 297
    invoke-virtual {v3}, LC3/K;->a()I

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    if-ge v1, v11, :cond_13

    .line 302
    .line 303
    const-wide/16 v5, 0x0

    .line 304
    .line 305
    goto :goto_8

    .line 306
    :cond_13
    iget v1, v3, LC3/K;->b:I

    .line 307
    .line 308
    invoke-virtual {v3, v15}, LC3/K;->O(I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v3}, LC3/K;->o()I

    .line 312
    .line 313
    .line 314
    move-result v7

    .line 315
    int-to-long v12, v7

    .line 316
    iget-wide v5, v0, Lb4/b;->m:J

    .line 317
    .line 318
    cmp-long v7, v12, v5

    .line 319
    .line 320
    if-lez v7, :cond_14

    .line 321
    .line 322
    const-wide/16 v5, 0x0

    .line 323
    .line 324
    goto :goto_7

    .line 325
    :cond_14
    add-long v5, v5, v18

    .line 326
    .line 327
    :goto_7
    invoke-virtual {v3, v1}, LC3/K;->N(I)V

    .line 328
    .line 329
    .line 330
    :goto_8
    invoke-virtual {v3}, LC3/K;->a()I

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-lt v1, v11, :cond_1d

    .line 335
    .line 336
    invoke-virtual {v3}, LC3/K;->o()I

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    invoke-virtual {v3}, LC3/K;->o()I

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    invoke-virtual {v3}, LC3/K;->o()I

    .line 345
    .line 346
    .line 347
    move-result v10

    .line 348
    int-to-long v12, v10

    .line 349
    add-long/2addr v12, v5

    .line 350
    invoke-virtual {v3, v14}, LC3/K;->O(I)V

    .line 351
    .line 352
    .line 353
    iget-object v10, v0, Lb4/b;->i:[Lb4/e;

    .line 354
    .line 355
    array-length v15, v10

    .line 356
    move v4, v8

    .line 357
    :goto_9
    if-ge v4, v15, :cond_16

    .line 358
    .line 359
    aget-object v14, v10, v4

    .line 360
    .line 361
    move/from16 v22, v8

    .line 362
    .line 363
    iget v8, v14, Lb4/e;->c:I

    .line 364
    .line 365
    if-eq v8, v1, :cond_17

    .line 366
    .line 367
    iget v8, v14, Lb4/e;->d:I

    .line 368
    .line 369
    if-ne v8, v1, :cond_15

    .line 370
    .line 371
    goto :goto_a

    .line 372
    :cond_15
    add-int/2addr v4, v2

    .line 373
    move/from16 v8, v22

    .line 374
    .line 375
    const/4 v14, 0x4

    .line 376
    goto :goto_9

    .line 377
    :cond_16
    move/from16 v22, v8

    .line 378
    .line 379
    const/4 v14, 0x0

    .line 380
    :cond_17
    :goto_a
    if-nez v14, :cond_18

    .line 381
    .line 382
    :goto_b
    move/from16 v8, v22

    .line 383
    .line 384
    const/4 v4, 0x0

    .line 385
    const/4 v14, 0x4

    .line 386
    goto :goto_8

    .line 387
    :cond_18
    and-int/lit8 v1, v7, 0x10

    .line 388
    .line 389
    if-ne v1, v11, :cond_19

    .line 390
    .line 391
    move v1, v2

    .line 392
    goto :goto_c

    .line 393
    :cond_19
    move/from16 v1, v22

    .line 394
    .line 395
    :goto_c
    iget-wide v7, v14, Lb4/e;->l:J

    .line 396
    .line 397
    cmp-long v4, v7, v16

    .line 398
    .line 399
    if-nez v4, :cond_1a

    .line 400
    .line 401
    iput-wide v12, v14, Lb4/e;->l:J

    .line 402
    .line 403
    :cond_1a
    if-eqz v1, :cond_1c

    .line 404
    .line 405
    iget v1, v14, Lb4/e;->k:I

    .line 406
    .line 407
    iget-object v4, v14, Lb4/e;->n:[I

    .line 408
    .line 409
    array-length v4, v4

    .line 410
    if-ne v1, v4, :cond_1b

    .line 411
    .line 412
    iget-object v1, v14, Lb4/e;->m:[J

    .line 413
    .line 414
    array-length v4, v1

    .line 415
    mul-int/lit8 v4, v4, 0x3

    .line 416
    .line 417
    div-int/lit8 v4, v4, 0x2

    .line 418
    .line 419
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    iput-object v1, v14, Lb4/e;->m:[J

    .line 424
    .line 425
    iget-object v1, v14, Lb4/e;->n:[I

    .line 426
    .line 427
    array-length v4, v1

    .line 428
    mul-int/lit8 v4, v4, 0x3

    .line 429
    .line 430
    div-int/lit8 v4, v4, 0x2

    .line 431
    .line 432
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    iput-object v1, v14, Lb4/e;->n:[I

    .line 437
    .line 438
    :cond_1b
    iget-object v1, v14, Lb4/e;->m:[J

    .line 439
    .line 440
    iget v4, v14, Lb4/e;->k:I

    .line 441
    .line 442
    aput-wide v12, v1, v4

    .line 443
    .line 444
    iget-object v1, v14, Lb4/e;->n:[I

    .line 445
    .line 446
    iget v7, v14, Lb4/e;->j:I

    .line 447
    .line 448
    aput v7, v1, v4

    .line 449
    .line 450
    add-int/2addr v4, v2

    .line 451
    iput v4, v14, Lb4/e;->k:I

    .line 452
    .line 453
    :cond_1c
    iget v1, v14, Lb4/e;->j:I

    .line 454
    .line 455
    add-int/2addr v1, v2

    .line 456
    iput v1, v14, Lb4/e;->j:I

    .line 457
    .line 458
    goto :goto_b

    .line 459
    :cond_1d
    move/from16 v22, v8

    .line 460
    .line 461
    iget-object v1, v0, Lb4/b;->i:[Lb4/e;

    .line 462
    .line 463
    array-length v3, v1

    .line 464
    move/from16 v4, v22

    .line 465
    .line 466
    :goto_d
    if-ge v4, v3, :cond_1f

    .line 467
    .line 468
    aget-object v5, v1, v4

    .line 469
    .line 470
    iget-object v6, v5, Lb4/e;->m:[J

    .line 471
    .line 472
    iget v7, v5, Lb4/e;->k:I

    .line 473
    .line 474
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    iput-object v6, v5, Lb4/e;->m:[J

    .line 479
    .line 480
    iget-object v6, v5, Lb4/e;->n:[I

    .line 481
    .line 482
    iget v7, v5, Lb4/e;->k:I

    .line 483
    .line 484
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    iput-object v6, v5, Lb4/e;->n:[I

    .line 489
    .line 490
    iget v6, v5, Lb4/e;->c:I

    .line 491
    .line 492
    const/high16 v7, 0x62770000

    .line 493
    .line 494
    and-int/2addr v6, v7

    .line 495
    if-ne v6, v7, :cond_1e

    .line 496
    .line 497
    iget-object v6, v5, Lb4/e;->a:Lb4/d;

    .line 498
    .line 499
    iget v6, v6, Lb4/d;->f:I

    .line 500
    .line 501
    if-eqz v6, :cond_1e

    .line 502
    .line 503
    iget v6, v5, Lb4/e;->k:I

    .line 504
    .line 505
    if-lez v6, :cond_1e

    .line 506
    .line 507
    iput v6, v5, Lb4/e;->f:I

    .line 508
    .line 509
    :cond_1e
    add-int/2addr v4, v2

    .line 510
    goto :goto_d

    .line 511
    :cond_1f
    iput-boolean v2, v0, Lb4/b;->p:Z

    .line 512
    .line 513
    iget-object v1, v0, Lb4/b;->i:[Lb4/e;

    .line 514
    .line 515
    array-length v1, v1

    .line 516
    if-nez v1, :cond_20

    .line 517
    .line 518
    iget-object v1, v0, Lb4/b;->f:LZ3/p;

    .line 519
    .line 520
    new-instance v2, LZ3/F$b;

    .line 521
    .line 522
    iget-wide v3, v0, Lb4/b;->h:J

    .line 523
    .line 524
    invoke-direct {v2, v3, v4}, LZ3/F$b;-><init>(J)V

    .line 525
    .line 526
    .line 527
    invoke-interface {v1, v2}, LZ3/p;->b(LZ3/F;)V

    .line 528
    .line 529
    .line 530
    goto :goto_e

    .line 531
    :cond_20
    iget-object v1, v0, Lb4/b;->f:LZ3/p;

    .line 532
    .line 533
    new-instance v2, Lb4/b$a;

    .line 534
    .line 535
    iget-wide v3, v0, Lb4/b;->h:J

    .line 536
    .line 537
    invoke-direct {v2, v0, v3, v4}, Lb4/b$a;-><init>(Lb4/b;J)V

    .line 538
    .line 539
    .line 540
    invoke-interface {v1, v2}, LZ3/p;->b(LZ3/F;)V

    .line 541
    .line 542
    .line 543
    :goto_e
    iput v9, v0, Lb4/b;->e:I

    .line 544
    .line 545
    iget-wide v1, v0, Lb4/b;->m:J

    .line 546
    .line 547
    iput-wide v1, v0, Lb4/b;->j:J

    .line 548
    .line 549
    return v22

    .line 550
    :pswitch_2
    move/from16 v22, v8

    .line 551
    .line 552
    iget-object v2, v13, LC3/K;->a:[B

    .line 553
    .line 554
    move-object v3, v1

    .line 555
    check-cast v3, LZ3/j;

    .line 556
    .line 557
    move/from16 v4, v22

    .line 558
    .line 559
    invoke-virtual {v3, v2, v4, v15, v4}, LZ3/j;->readFully([BIIZ)Z

    .line 560
    .line 561
    .line 562
    invoke-virtual {v13, v4}, LC3/K;->N(I)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v13}, LC3/K;->o()I

    .line 566
    .line 567
    .line 568
    move-result v2

    .line 569
    invoke-virtual {v13}, LC3/K;->o()I

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    const v5, 0x31786469

    .line 574
    .line 575
    .line 576
    if-ne v2, v5, :cond_21

    .line 577
    .line 578
    const/4 v1, 0x5

    .line 579
    iput v1, v0, Lb4/b;->e:I

    .line 580
    .line 581
    iput v3, v0, Lb4/b;->o:I

    .line 582
    .line 583
    return v4

    .line 584
    :cond_21
    check-cast v1, LZ3/j;

    .line 585
    .line 586
    iget-wide v1, v1, LZ3/j;->d:J

    .line 587
    .line 588
    int-to-long v5, v3

    .line 589
    add-long/2addr v1, v5

    .line 590
    iput-wide v1, v0, Lb4/b;->j:J

    .line 591
    .line 592
    return v4

    .line 593
    :pswitch_3
    move v4, v8

    .line 594
    iget-wide v5, v0, Lb4/b;->m:J

    .line 595
    .line 596
    cmp-long v7, v5, v16

    .line 597
    .line 598
    if-eqz v7, :cond_22

    .line 599
    .line 600
    move-object v7, v1

    .line 601
    check-cast v7, LZ3/j;

    .line 602
    .line 603
    iget-wide v7, v7, LZ3/j;->d:J

    .line 604
    .line 605
    cmp-long v7, v7, v5

    .line 606
    .line 607
    if-eqz v7, :cond_22

    .line 608
    .line 609
    iput-wide v5, v0, Lb4/b;->j:J

    .line 610
    .line 611
    return v4

    .line 612
    :cond_22
    iget-object v5, v13, LC3/K;->a:[B

    .line 613
    .line 614
    move-object v6, v1

    .line 615
    check-cast v6, LZ3/j;

    .line 616
    .line 617
    const/16 v7, 0xc

    .line 618
    .line 619
    invoke-virtual {v6, v5, v4, v7, v4}, LZ3/j;->peekFully([BIIZ)Z

    .line 620
    .line 621
    .line 622
    check-cast v1, LZ3/j;

    .line 623
    .line 624
    iput v4, v1, LZ3/j;->f:I

    .line 625
    .line 626
    invoke-virtual {v13, v4}, LC3/K;->N(I)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 630
    .line 631
    .line 632
    invoke-virtual {v13}, LC3/K;->o()I

    .line 633
    .line 634
    .line 635
    move-result v5

    .line 636
    iput v5, v10, Lb4/b$b;->a:I

    .line 637
    .line 638
    invoke-virtual {v13}, LC3/K;->o()I

    .line 639
    .line 640
    .line 641
    move-result v5

    .line 642
    iput v5, v10, Lb4/b$b;->b:I

    .line 643
    .line 644
    iput v4, v10, Lb4/b$b;->c:I

    .line 645
    .line 646
    invoke-virtual {v13}, LC3/K;->o()I

    .line 647
    .line 648
    .line 649
    move-result v5

    .line 650
    iget v6, v10, Lb4/b$b;->a:I

    .line 651
    .line 652
    const v7, 0x46464952

    .line 653
    .line 654
    .line 655
    if-ne v6, v7, :cond_23

    .line 656
    .line 657
    const/16 v7, 0xc

    .line 658
    .line 659
    invoke-virtual {v1, v7, v4}, LZ3/j;->h(IZ)Z

    .line 660
    .line 661
    .line 662
    return v4

    .line 663
    :cond_23
    const v3, 0x5453494c

    .line 664
    .line 665
    .line 666
    if-ne v6, v3, :cond_24

    .line 667
    .line 668
    if-eq v5, v12, :cond_25

    .line 669
    .line 670
    :cond_24
    const/4 v4, 0x0

    .line 671
    goto :goto_f

    .line 672
    :cond_25
    iget-wide v3, v1, LZ3/j;->d:J

    .line 673
    .line 674
    iput-wide v3, v0, Lb4/b;->m:J

    .line 675
    .line 676
    iget v5, v10, Lb4/b$b;->b:I

    .line 677
    .line 678
    int-to-long v5, v5

    .line 679
    add-long/2addr v3, v5

    .line 680
    add-long v3, v3, v18

    .line 681
    .line 682
    iput-wide v3, v0, Lb4/b;->n:J

    .line 683
    .line 684
    iget-boolean v3, v0, Lb4/b;->p:Z

    .line 685
    .line 686
    if-nez v3, :cond_27

    .line 687
    .line 688
    iget-object v3, v0, Lb4/b;->g:Lb4/c;

    .line 689
    .line 690
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 691
    .line 692
    .line 693
    iget v3, v3, Lb4/c;->b:I

    .line 694
    .line 695
    and-int/2addr v3, v11

    .line 696
    if-ne v3, v11, :cond_26

    .line 697
    .line 698
    const/4 v3, 0x4

    .line 699
    iput v3, v0, Lb4/b;->e:I

    .line 700
    .line 701
    iget-wide v1, v0, Lb4/b;->n:J

    .line 702
    .line 703
    iput-wide v1, v0, Lb4/b;->j:J

    .line 704
    .line 705
    const/16 v22, 0x0

    .line 706
    .line 707
    return v22

    .line 708
    :cond_26
    iget-object v3, v0, Lb4/b;->f:LZ3/p;

    .line 709
    .line 710
    new-instance v4, LZ3/F$b;

    .line 711
    .line 712
    iget-wide v5, v0, Lb4/b;->h:J

    .line 713
    .line 714
    invoke-direct {v4, v5, v6}, LZ3/F$b;-><init>(J)V

    .line 715
    .line 716
    .line 717
    invoke-interface {v3, v4}, LZ3/p;->b(LZ3/F;)V

    .line 718
    .line 719
    .line 720
    iput-boolean v2, v0, Lb4/b;->p:Z

    .line 721
    .line 722
    :cond_27
    iget-wide v1, v1, LZ3/j;->d:J

    .line 723
    .line 724
    const-wide/16 v3, 0xc

    .line 725
    .line 726
    add-long/2addr v1, v3

    .line 727
    iput-wide v1, v0, Lb4/b;->j:J

    .line 728
    .line 729
    iput v9, v0, Lb4/b;->e:I

    .line 730
    .line 731
    const/4 v4, 0x0

    .line 732
    return v4

    .line 733
    :goto_f
    iget-wide v1, v1, LZ3/j;->d:J

    .line 734
    .line 735
    iget v3, v10, Lb4/b$b;->b:I

    .line 736
    .line 737
    int-to-long v5, v3

    .line 738
    add-long/2addr v1, v5

    .line 739
    add-long v1, v1, v18

    .line 740
    .line 741
    iput-wide v1, v0, Lb4/b;->j:J

    .line 742
    .line 743
    return v4

    .line 744
    :pswitch_4
    move v4, v8

    .line 745
    iget v3, v0, Lb4/b;->l:I

    .line 746
    .line 747
    const/16 v21, 0x4

    .line 748
    .line 749
    add-int/lit8 v3, v3, -0x4

    .line 750
    .line 751
    new-instance v5, LC3/K;

    .line 752
    .line 753
    invoke-direct {v5, v3}, LC3/K;-><init>(I)V

    .line 754
    .line 755
    .line 756
    iget-object v6, v5, LC3/K;->a:[B

    .line 757
    .line 758
    check-cast v1, LZ3/j;

    .line 759
    .line 760
    invoke-virtual {v1, v6, v4, v3, v4}, LZ3/j;->readFully([BIIZ)Z

    .line 761
    .line 762
    .line 763
    invoke-static {v7, v5}, Lb4/f;->b(ILC3/K;)Lb4/f;

    .line 764
    .line 765
    .line 766
    move-result-object v1

    .line 767
    iget v3, v1, Lb4/f;->b:I

    .line 768
    .line 769
    if-ne v3, v7, :cond_32

    .line 770
    .line 771
    const-class v3, Lb4/c;

    .line 772
    .line 773
    invoke-virtual {v1, v3}, Lb4/f;->a(Ljava/lang/Class;)Lb4/a;

    .line 774
    .line 775
    .line 776
    move-result-object v3

    .line 777
    check-cast v3, Lb4/c;

    .line 778
    .line 779
    if-eqz v3, :cond_31

    .line 780
    .line 781
    iput-object v3, v0, Lb4/b;->g:Lb4/c;

    .line 782
    .line 783
    iget v4, v3, Lb4/c;->c:I

    .line 784
    .line 785
    int-to-long v4, v4

    .line 786
    iget v3, v3, Lb4/c;->a:I

    .line 787
    .line 788
    int-to-long v6, v3

    .line 789
    mul-long/2addr v4, v6

    .line 790
    iput-wide v4, v0, Lb4/b;->h:J

    .line 791
    .line 792
    new-instance v3, Ljava/util/ArrayList;

    .line 793
    .line 794
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 795
    .line 796
    .line 797
    iget-object v1, v1, Lb4/f;->a:LUf/l0;

    .line 798
    .line 799
    const/4 v4, 0x0

    .line 800
    invoke-virtual {v1, v4}, LUf/E;->B(I)LUf/E$b;

    .line 801
    .line 802
    .line 803
    move-result-object v1

    .line 804
    const/4 v4, 0x0

    .line 805
    :goto_10
    invoke-virtual {v1}, LUf/a;->hasNext()Z

    .line 806
    .line 807
    .line 808
    move-result v5

    .line 809
    if-eqz v5, :cond_30

    .line 810
    .line 811
    invoke-virtual {v1}, LUf/a;->next()Ljava/lang/Object;

    .line 812
    .line 813
    .line 814
    move-result-object v5

    .line 815
    check-cast v5, Lb4/a;

    .line 816
    .line 817
    invoke-interface {v5}, Lb4/a;->getType()I

    .line 818
    .line 819
    .line 820
    move-result v6

    .line 821
    const v7, 0x6c727473

    .line 822
    .line 823
    .line 824
    if-ne v6, v7, :cond_2f

    .line 825
    .line 826
    check-cast v5, Lb4/f;

    .line 827
    .line 828
    add-int/lit8 v6, v4, 0x1

    .line 829
    .line 830
    const-class v7, Lb4/d;

    .line 831
    .line 832
    invoke-virtual {v5, v7}, Lb4/f;->a(Ljava/lang/Class;)Lb4/a;

    .line 833
    .line 834
    .line 835
    move-result-object v7

    .line 836
    check-cast v7, Lb4/d;

    .line 837
    .line 838
    const-class v8, Lb4/g;

    .line 839
    .line 840
    invoke-virtual {v5, v8}, Lb4/f;->a(Ljava/lang/Class;)Lb4/a;

    .line 841
    .line 842
    .line 843
    move-result-object v8

    .line 844
    check-cast v8, Lb4/g;

    .line 845
    .line 846
    if-nez v7, :cond_29

    .line 847
    .line 848
    const-string v4, "Missing Stream Header"

    .line 849
    .line 850
    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    .line 851
    .line 852
    .line 853
    :cond_28
    :goto_11
    const/4 v8, 0x0

    .line 854
    goto :goto_12

    .line 855
    :cond_29
    if-nez v8, :cond_2a

    .line 856
    .line 857
    const-string v4, "Missing Stream Format"

    .line 858
    .line 859
    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    .line 860
    .line 861
    .line 862
    goto :goto_11

    .line 863
    :cond_2a
    iget v9, v7, Lb4/d;->d:I

    .line 864
    .line 865
    int-to-long v10, v9

    .line 866
    iget v9, v7, Lb4/d;->b:I

    .line 867
    .line 868
    int-to-long v12, v9

    .line 869
    const-wide/32 v14, 0xf4240

    .line 870
    .line 871
    .line 872
    mul-long/2addr v12, v14

    .line 873
    iget v9, v7, Lb4/d;->c:I

    .line 874
    .line 875
    int-to-long v14, v9

    .line 876
    sget v9, LC3/d0;->a:I

    .line 877
    .line 878
    sget-object v16, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 879
    .line 880
    invoke-static/range {v10 .. v16}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 881
    .line 882
    .line 883
    move-result-wide v9

    .line 884
    iget-object v8, v8, Lb4/g;->a:Lz3/r;

    .line 885
    .line 886
    invoke-virtual {v8}, Lz3/r;->a()Lz3/r$a;

    .line 887
    .line 888
    .line 889
    move-result-object v11

    .line 890
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 891
    .line 892
    .line 893
    move-result-object v12

    .line 894
    iput-object v12, v11, Lz3/r$a;->a:Ljava/lang/String;

    .line 895
    .line 896
    iget v12, v7, Lb4/d;->e:I

    .line 897
    .line 898
    if-eqz v12, :cond_2b

    .line 899
    .line 900
    iput v12, v11, Lz3/r$a;->o:I

    .line 901
    .line 902
    :cond_2b
    const-class v12, Lb4/h;

    .line 903
    .line 904
    invoke-virtual {v5, v12}, Lb4/f;->a(Ljava/lang/Class;)Lb4/a;

    .line 905
    .line 906
    .line 907
    move-result-object v5

    .line 908
    check-cast v5, Lb4/h;

    .line 909
    .line 910
    if-eqz v5, :cond_2c

    .line 911
    .line 912
    iget-object v5, v5, Lb4/h;->a:Ljava/lang/String;

    .line 913
    .line 914
    iput-object v5, v11, Lz3/r$a;->b:Ljava/lang/String;

    .line 915
    .line 916
    :cond_2c
    iget-object v5, v8, Lz3/r;->o:Ljava/lang/String;

    .line 917
    .line 918
    invoke-static {v5}, Lz3/A;->h(Ljava/lang/String;)I

    .line 919
    .line 920
    .line 921
    move-result v5

    .line 922
    if-eq v5, v2, :cond_2d

    .line 923
    .line 924
    move/from16 v8, v20

    .line 925
    .line 926
    if-ne v5, v8, :cond_28

    .line 927
    .line 928
    :cond_2d
    iget-object v8, v0, Lb4/b;->f:LZ3/p;

    .line 929
    .line 930
    invoke-interface {v8, v4, v5}, LZ3/p;->track(II)LZ3/M;

    .line 931
    .line 932
    .line 933
    move-result-object v5

    .line 934
    new-instance v8, Lz3/r;

    .line 935
    .line 936
    invoke-direct {v8, v11}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 937
    .line 938
    .line 939
    invoke-interface {v5, v8}, LZ3/M;->f(Lz3/r;)V

    .line 940
    .line 941
    .line 942
    invoke-interface {v5, v9, v10}, LZ3/M;->g(J)V

    .line 943
    .line 944
    .line 945
    iget-wide v11, v0, Lb4/b;->h:J

    .line 946
    .line 947
    invoke-static {v11, v12, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 948
    .line 949
    .line 950
    move-result-wide v8

    .line 951
    iput-wide v8, v0, Lb4/b;->h:J

    .line 952
    .line 953
    new-instance v8, Lb4/e;

    .line 954
    .line 955
    invoke-direct {v8, v4, v7, v5}, Lb4/e;-><init>(ILb4/d;LZ3/M;)V

    .line 956
    .line 957
    .line 958
    :goto_12
    if-eqz v8, :cond_2e

    .line 959
    .line 960
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 961
    .line 962
    .line 963
    :cond_2e
    move v4, v6

    .line 964
    :cond_2f
    const/16 v20, 0x2

    .line 965
    .line 966
    goto/16 :goto_10

    .line 967
    .line 968
    :cond_30
    const/4 v4, 0x0

    .line 969
    new-array v1, v4, [Lb4/e;

    .line 970
    .line 971
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 972
    .line 973
    .line 974
    move-result-object v1

    .line 975
    check-cast v1, [Lb4/e;

    .line 976
    .line 977
    iput-object v1, v0, Lb4/b;->i:[Lb4/e;

    .line 978
    .line 979
    iget-object v1, v0, Lb4/b;->f:LZ3/p;

    .line 980
    .line 981
    invoke-interface {v1}, LZ3/p;->endTracks()V

    .line 982
    .line 983
    .line 984
    move/from16 v1, p2

    .line 985
    .line 986
    iput v1, v0, Lb4/b;->e:I

    .line 987
    .line 988
    return v4

    .line 989
    :cond_31
    const-string v0, "AviHeader not found"

    .line 990
    .line 991
    const/4 v1, 0x0

    .line 992
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    throw v0

    .line 997
    :cond_32
    const/4 v1, 0x0

    .line 998
    new-instance v0, Ljava/lang/StringBuilder;

    .line 999
    .line 1000
    const-string v2, "Unexpected header list type "

    .line 1001
    .line 1002
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v0

    .line 1012
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v0

    .line 1016
    throw v0

    .line 1017
    :pswitch_5
    iget-object v2, v13, LC3/K;->a:[B

    .line 1018
    .line 1019
    check-cast v1, LZ3/j;

    .line 1020
    .line 1021
    const/4 v4, 0x0

    .line 1022
    const/16 v6, 0xc

    .line 1023
    .line 1024
    invoke-virtual {v1, v2, v4, v6, v4}, LZ3/j;->readFully([BIIZ)Z

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v13, v4}, LC3/K;->N(I)V

    .line 1028
    .line 1029
    .line 1030
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1031
    .line 1032
    .line 1033
    invoke-virtual {v13}, LC3/K;->o()I

    .line 1034
    .line 1035
    .line 1036
    move-result v1

    .line 1037
    iput v1, v10, Lb4/b$b;->a:I

    .line 1038
    .line 1039
    invoke-virtual {v13}, LC3/K;->o()I

    .line 1040
    .line 1041
    .line 1042
    move-result v1

    .line 1043
    iput v1, v10, Lb4/b$b;->b:I

    .line 1044
    .line 1045
    iput v4, v10, Lb4/b$b;->c:I

    .line 1046
    .line 1047
    iget v1, v10, Lb4/b$b;->a:I

    .line 1048
    .line 1049
    const v3, 0x5453494c

    .line 1050
    .line 1051
    .line 1052
    if-ne v1, v3, :cond_34

    .line 1053
    .line 1054
    invoke-virtual {v13}, LC3/K;->o()I

    .line 1055
    .line 1056
    .line 1057
    move-result v1

    .line 1058
    iput v1, v10, Lb4/b$b;->c:I

    .line 1059
    .line 1060
    if-ne v1, v7, :cond_33

    .line 1061
    .line 1062
    iget v1, v10, Lb4/b$b;->b:I

    .line 1063
    .line 1064
    iput v1, v0, Lb4/b;->l:I

    .line 1065
    .line 1066
    const/4 v8, 0x2

    .line 1067
    iput v8, v0, Lb4/b;->e:I

    .line 1068
    .line 1069
    return v4

    .line 1070
    :cond_33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1071
    .line 1072
    const-string v1, "hdrl expected, found: "

    .line 1073
    .line 1074
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1075
    .line 1076
    .line 1077
    iget v1, v10, Lb4/b$b;->c:I

    .line 1078
    .line 1079
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v0

    .line 1086
    const/4 v3, 0x0

    .line 1087
    invoke-static {v3, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v0

    .line 1091
    throw v0

    .line 1092
    :cond_34
    const/4 v3, 0x0

    .line 1093
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1094
    .line 1095
    const-string v1, "LIST expected, found: "

    .line 1096
    .line 1097
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1098
    .line 1099
    .line 1100
    iget v1, v10, Lb4/b$b;->a:I

    .line 1101
    .line 1102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v0

    .line 1109
    invoke-static {v3, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v0

    .line 1113
    throw v0

    .line 1114
    :pswitch_6
    move-object v3, v4

    .line 1115
    invoke-virtual/range {p0 .. p1}, Lb4/b;->b(LZ3/o;)Z

    .line 1116
    .line 1117
    .line 1118
    move-result v4

    .line 1119
    if-eqz v4, :cond_35

    .line 1120
    .line 1121
    check-cast v1, LZ3/j;

    .line 1122
    .line 1123
    const/4 v4, 0x0

    .line 1124
    const/16 v6, 0xc

    .line 1125
    .line 1126
    invoke-virtual {v1, v6, v4}, LZ3/j;->h(IZ)Z

    .line 1127
    .line 1128
    .line 1129
    iput v2, v0, Lb4/b;->e:I

    .line 1130
    .line 1131
    return v4

    .line 1132
    :cond_35
    const-string v0, "AVI Header List not found"

    .line 1133
    .line 1134
    invoke-static {v3, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v0

    .line 1138
    throw v0

    .line 1139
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

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 5

    .line 1
    const-wide/16 p3, -0x1

    .line 2
    .line 3
    iput-wide p3, p0, Lb4/b;->j:J

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    iput-object p3, p0, Lb4/b;->k:Lb4/e;

    .line 7
    .line 8
    iget-object p3, p0, Lb4/b;->i:[Lb4/e;

    .line 9
    .line 10
    array-length p4, p3

    .line 11
    const/4 v0, 0x0

    .line 12
    move v1, v0

    .line 13
    :goto_0
    if-ge v1, p4, :cond_1

    .line 14
    .line 15
    aget-object v2, p3, v1

    .line 16
    .line 17
    iget v3, v2, Lb4/e;->k:I

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    iput v0, v2, Lb4/e;->i:I

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v3, v2, Lb4/e;->m:[J

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-static {v3, p1, p2, v4}, LC3/d0;->f([JJZ)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    iget-object v4, v2, Lb4/e;->n:[I

    .line 32
    .line 33
    aget v3, v4, v3

    .line 34
    .line 35
    iput v3, v2, Lb4/e;->i:I

    .line 36
    .line 37
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const-wide/16 p3, 0x0

    .line 41
    .line 42
    cmp-long p1, p1, p3

    .line 43
    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    iget-object p1, p0, Lb4/b;->i:[Lb4/e;

    .line 47
    .line 48
    array-length p1, p1

    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    iput v0, p0, Lb4/b;->e:I

    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    const/4 p1, 0x3

    .line 55
    iput p1, p0, Lb4/b;->e:I

    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    const/4 p1, 0x6

    .line 59
    iput p1, p0, Lb4/b;->e:I

    .line 60
    .line 61
    return-void
.end method
