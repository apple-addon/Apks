.class public final LG4/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/l;


# static fields
.field public static final x:[B


# instance fields
.field public final a:Z

.field public final b:LC3/I;

.field public final c:LC3/K;

.field public final d:Ljava/lang/String;

.field public final e:I

.field public final f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:LZ3/M;

.field public i:LZ3/M;

.field public j:I

.field public k:I

.field public l:I

.field public m:Z

.field public n:Z

.field public o:I

.field public p:I

.field public q:I

.field public r:Z

.field public s:J

.field public t:I

.field public u:J

.field public v:LZ3/M;

.field public w:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, LG4/h;->x:[B

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 1
        0x49t
        0x44t
        0x33t
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IZ)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/I;

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    new-array v2, v1, [B

    .line 8
    .line 9
    invoke-direct {v0, v2, v1}, LC3/I;-><init>([BI)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LG4/h;->b:LC3/I;

    .line 13
    .line 14
    new-instance v0, LC3/K;

    .line 15
    .line 16
    sget-object v1, LG4/h;->x:[B

    .line 17
    .line 18
    const/16 v2, 0xa

    .line 19
    .line 20
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, LC3/K;-><init>([B)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LG4/h;->c:LC3/K;

    .line 28
    .line 29
    const/4 v0, -0x1

    .line 30
    iput v0, p0, LG4/h;->o:I

    .line 31
    .line 32
    iput v0, p0, LG4/h;->p:I

    .line 33
    .line 34
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    iput-wide v0, p0, LG4/h;->s:J

    .line 40
    .line 41
    iput-wide v0, p0, LG4/h;->u:J

    .line 42
    .line 43
    iput-boolean p4, p0, LG4/h;->a:Z

    .line 44
    .line 45
    iput-object p1, p0, LG4/h;->d:Ljava/lang/String;

    .line 46
    .line 47
    iput p3, p0, LG4/h;->e:I

    .line 48
    .line 49
    iput-object p2, p0, LG4/h;->f:Ljava/lang/String;

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    iput p1, p0, LG4/h;->j:I

    .line 53
    .line 54
    iput p1, p0, LG4/h;->k:I

    .line 55
    .line 56
    const/16 p1, 0x100

    .line 57
    .line 58
    iput p1, p0, LG4/h;->l:I

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final b(LC3/K;)V
    .locals 23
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
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    const/4 v5, 0x2

    .line 8
    const/4 v6, 0x1

    .line 9
    iget-object v7, v0, LG4/h;->h:LZ3/M;

    .line 10
    .line 11
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget v7, LC3/d0;->a:I

    .line 15
    .line 16
    :cond_0
    :goto_0
    invoke-virtual {v1}, LC3/K;->a()I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    if-lez v7, :cond_27

    .line 21
    .line 22
    iget v7, v0, LG4/h;->j:I

    .line 23
    .line 24
    iget-object v8, v0, LG4/h;->b:LC3/I;

    .line 25
    .line 26
    const/16 v9, 0x100

    .line 27
    .line 28
    const/4 v10, 0x4

    .line 29
    const/4 v11, 0x3

    .line 30
    const/16 v12, 0xd

    .line 31
    .line 32
    iget-object v13, v0, LG4/h;->c:LC3/K;

    .line 33
    .line 34
    if-eqz v7, :cond_d

    .line 35
    .line 36
    if-eq v7, v6, :cond_9

    .line 37
    .line 38
    const/16 v14, 0xa

    .line 39
    .line 40
    if-eq v7, v5, :cond_8

    .line 41
    .line 42
    if-eq v7, v11, :cond_3

    .line 43
    .line 44
    if-ne v7, v10, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, LC3/K;->a()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    iget v8, v0, LG4/h;->t:I

    .line 51
    .line 52
    iget v10, v0, LG4/h;->k:I

    .line 53
    .line 54
    sub-int/2addr v8, v10

    .line 55
    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    iget-object v8, v0, LG4/h;->v:LZ3/M;

    .line 60
    .line 61
    invoke-interface {v8, v7, v1}, LZ3/M;->b(ILC3/K;)V

    .line 62
    .line 63
    .line 64
    iget v8, v0, LG4/h;->k:I

    .line 65
    .line 66
    add-int/2addr v8, v7

    .line 67
    iput v8, v0, LG4/h;->k:I

    .line 68
    .line 69
    iget v7, v0, LG4/h;->t:I

    .line 70
    .line 71
    if-ne v8, v7, :cond_0

    .line 72
    .line 73
    iget-wide v7, v0, LG4/h;->u:J

    .line 74
    .line 75
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    cmp-long v7, v7, v10

    .line 81
    .line 82
    if-eqz v7, :cond_1

    .line 83
    .line 84
    move v7, v6

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move v7, v2

    .line 87
    :goto_1
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 88
    .line 89
    .line 90
    iget-object v10, v0, LG4/h;->v:LZ3/M;

    .line 91
    .line 92
    iget-wide v11, v0, LG4/h;->u:J

    .line 93
    .line 94
    iget v14, v0, LG4/h;->t:I

    .line 95
    .line 96
    const/4 v13, 0x1

    .line 97
    const/4 v15, 0x0

    .line 98
    const/16 v16, 0x0

    .line 99
    .line 100
    invoke-interface/range {v10 .. v16}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 101
    .line 102
    .line 103
    iget-wide v7, v0, LG4/h;->u:J

    .line 104
    .line 105
    iget-wide v10, v0, LG4/h;->w:J

    .line 106
    .line 107
    add-long/2addr v7, v10

    .line 108
    iput-wide v7, v0, LG4/h;->u:J

    .line 109
    .line 110
    iput v2, v0, LG4/h;->j:I

    .line 111
    .line 112
    iput v2, v0, LG4/h;->k:I

    .line 113
    .line 114
    iput v9, v0, LG4/h;->l:I

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw v0

    .line 123
    :cond_3
    iget-boolean v7, v0, LG4/h;->m:Z

    .line 124
    .line 125
    const/4 v9, 0x5

    .line 126
    if-eqz v7, :cond_4

    .line 127
    .line 128
    const/4 v7, 0x7

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    move v7, v9

    .line 131
    :goto_2
    iget-object v13, v8, LC3/I;->a:[B

    .line 132
    .line 133
    invoke-virtual {v1}, LC3/K;->a()I

    .line 134
    .line 135
    .line 136
    move-result v15

    .line 137
    const/16 v16, 0x7

    .line 138
    .line 139
    iget v4, v0, LG4/h;->k:I

    .line 140
    .line 141
    sub-int v4, v7, v4

    .line 142
    .line 143
    invoke-static {v15, v4}, Ljava/lang/Math;->min(II)I

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    iget v15, v0, LG4/h;->k:I

    .line 148
    .line 149
    invoke-virtual {v1, v13, v15, v4}, LC3/K;->k([BII)V

    .line 150
    .line 151
    .line 152
    iget v13, v0, LG4/h;->k:I

    .line 153
    .line 154
    add-int/2addr v13, v4

    .line 155
    iput v13, v0, LG4/h;->k:I

    .line 156
    .line 157
    if-ne v13, v7, :cond_0

    .line 158
    .line 159
    invoke-virtual {v8, v2}, LC3/I;->m(I)V

    .line 160
    .line 161
    .line 162
    iget-boolean v4, v0, LG4/h;->r:Z

    .line 163
    .line 164
    if-nez v4, :cond_6

    .line 165
    .line 166
    invoke-virtual {v8, v5}, LC3/I;->g(I)I

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    add-int/2addr v4, v6

    .line 171
    if-eq v4, v5, :cond_5

    .line 172
    .line 173
    new-instance v7, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    const-string v13, "Detected audio object type: "

    .line 176
    .line 177
    invoke-direct {v7, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v4, ", but assuming AAC LC."

    .line 184
    .line 185
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    move v4, v5

    .line 196
    :cond_5
    invoke-virtual {v8, v9}, LC3/I;->o(I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v8, v11}, LC3/I;->g(I)I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    iget v9, v0, LG4/h;->p:I

    .line 204
    .line 205
    shl-int/2addr v4, v11

    .line 206
    and-int/lit16 v4, v4, 0xf8

    .line 207
    .line 208
    shr-int/lit8 v13, v9, 0x1

    .line 209
    .line 210
    and-int/lit8 v13, v13, 0x7

    .line 211
    .line 212
    or-int/2addr v4, v13

    .line 213
    int-to-byte v4, v4

    .line 214
    shl-int/lit8 v9, v9, 0x7

    .line 215
    .line 216
    and-int/lit16 v9, v9, 0x80

    .line 217
    .line 218
    shl-int/2addr v7, v11

    .line 219
    and-int/lit8 v7, v7, 0x78

    .line 220
    .line 221
    or-int/2addr v7, v9

    .line 222
    int-to-byte v7, v7

    .line 223
    new-array v9, v5, [B

    .line 224
    .line 225
    aput-byte v4, v9, v2

    .line 226
    .line 227
    aput-byte v7, v9, v6

    .line 228
    .line 229
    new-instance v4, LC3/I;

    .line 230
    .line 231
    invoke-direct {v4, v9, v5}, LC3/I;-><init>([BI)V

    .line 232
    .line 233
    .line 234
    invoke-static {v4, v2}, LZ3/a;->b(LC3/I;Z)LZ3/a$a;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    new-instance v7, Lz3/r$a;

    .line 239
    .line 240
    invoke-direct {v7}, Lz3/r$a;-><init>()V

    .line 241
    .line 242
    .line 243
    iget-object v11, v0, LG4/h;->g:Ljava/lang/String;

    .line 244
    .line 245
    iput-object v11, v7, Lz3/r$a;->a:Ljava/lang/String;

    .line 246
    .line 247
    iget-object v11, v0, LG4/h;->f:Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v11

    .line 253
    iput-object v11, v7, Lz3/r$a;->m:Ljava/lang/String;

    .line 254
    .line 255
    const-string v11, "audio/mp4a-latm"

    .line 256
    .line 257
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v11

    .line 261
    iput-object v11, v7, Lz3/r$a;->n:Ljava/lang/String;

    .line 262
    .line 263
    iget-object v11, v4, LZ3/a$a;->c:Ljava/lang/String;

    .line 264
    .line 265
    iput-object v11, v7, Lz3/r$a;->j:Ljava/lang/String;

    .line 266
    .line 267
    iget v11, v4, LZ3/a$a;->b:I

    .line 268
    .line 269
    iput v11, v7, Lz3/r$a;->F:I

    .line 270
    .line 271
    iget v4, v4, LZ3/a$a;->a:I

    .line 272
    .line 273
    iput v4, v7, Lz3/r$a;->G:I

    .line 274
    .line 275
    invoke-static {v9}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    iput-object v4, v7, Lz3/r$a;->q:Ljava/util/List;

    .line 280
    .line 281
    iget-object v4, v0, LG4/h;->d:Ljava/lang/String;

    .line 282
    .line 283
    iput-object v4, v7, Lz3/r$a;->d:Ljava/lang/String;

    .line 284
    .line 285
    iget v4, v0, LG4/h;->e:I

    .line 286
    .line 287
    iput v4, v7, Lz3/r$a;->f:I

    .line 288
    .line 289
    new-instance v4, Lz3/r;

    .line 290
    .line 291
    invoke-direct {v4, v7}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 292
    .line 293
    .line 294
    iget v7, v4, Lz3/r;->H:I

    .line 295
    .line 296
    int-to-long v13, v7

    .line 297
    const-wide/32 v17, 0x3d090000

    .line 298
    .line 299
    .line 300
    div-long v13, v17, v13

    .line 301
    .line 302
    iput-wide v13, v0, LG4/h;->s:J

    .line 303
    .line 304
    iget-object v7, v0, LG4/h;->h:LZ3/M;

    .line 305
    .line 306
    invoke-interface {v7, v4}, LZ3/M;->f(Lz3/r;)V

    .line 307
    .line 308
    .line 309
    iput-boolean v6, v0, LG4/h;->r:Z

    .line 310
    .line 311
    goto :goto_3

    .line 312
    :cond_6
    invoke-virtual {v8, v14}, LC3/I;->o(I)V

    .line 313
    .line 314
    .line 315
    :goto_3
    invoke-virtual {v8, v10}, LC3/I;->o(I)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v8, v12}, LC3/I;->g(I)I

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    add-int/lit8 v7, v4, -0x7

    .line 323
    .line 324
    iget-boolean v8, v0, LG4/h;->m:Z

    .line 325
    .line 326
    if-eqz v8, :cond_7

    .line 327
    .line 328
    add-int/lit8 v7, v4, -0x9

    .line 329
    .line 330
    :cond_7
    iget-object v4, v0, LG4/h;->h:LZ3/M;

    .line 331
    .line 332
    iget-wide v8, v0, LG4/h;->s:J

    .line 333
    .line 334
    iput v10, v0, LG4/h;->j:I

    .line 335
    .line 336
    iput v2, v0, LG4/h;->k:I

    .line 337
    .line 338
    iput-object v4, v0, LG4/h;->v:LZ3/M;

    .line 339
    .line 340
    iput-wide v8, v0, LG4/h;->w:J

    .line 341
    .line 342
    iput v7, v0, LG4/h;->t:I

    .line 343
    .line 344
    goto/16 :goto_0

    .line 345
    .line 346
    :cond_8
    const/16 v16, 0x7

    .line 347
    .line 348
    iget-object v4, v13, LC3/K;->a:[B

    .line 349
    .line 350
    invoke-virtual {v1}, LC3/K;->a()I

    .line 351
    .line 352
    .line 353
    move-result v7

    .line 354
    iget v8, v0, LG4/h;->k:I

    .line 355
    .line 356
    rsub-int/lit8 v8, v8, 0xa

    .line 357
    .line 358
    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    .line 359
    .line 360
    .line 361
    move-result v7

    .line 362
    iget v8, v0, LG4/h;->k:I

    .line 363
    .line 364
    invoke-virtual {v1, v4, v8, v7}, LC3/K;->k([BII)V

    .line 365
    .line 366
    .line 367
    iget v4, v0, LG4/h;->k:I

    .line 368
    .line 369
    add-int/2addr v4, v7

    .line 370
    iput v4, v0, LG4/h;->k:I

    .line 371
    .line 372
    if-ne v4, v14, :cond_0

    .line 373
    .line 374
    iget-object v4, v0, LG4/h;->i:LZ3/M;

    .line 375
    .line 376
    invoke-interface {v4, v14, v13}, LZ3/M;->b(ILC3/K;)V

    .line 377
    .line 378
    .line 379
    const/4 v4, 0x6

    .line 380
    invoke-virtual {v13, v4}, LC3/K;->N(I)V

    .line 381
    .line 382
    .line 383
    iget-object v4, v0, LG4/h;->i:LZ3/M;

    .line 384
    .line 385
    invoke-virtual {v13}, LC3/K;->z()I

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    add-int/2addr v7, v14

    .line 390
    iput v10, v0, LG4/h;->j:I

    .line 391
    .line 392
    iput v14, v0, LG4/h;->k:I

    .line 393
    .line 394
    iput-object v4, v0, LG4/h;->v:LZ3/M;

    .line 395
    .line 396
    const-wide/16 v8, 0x0

    .line 397
    .line 398
    iput-wide v8, v0, LG4/h;->w:J

    .line 399
    .line 400
    iput v7, v0, LG4/h;->t:I

    .line 401
    .line 402
    goto/16 :goto_0

    .line 403
    .line 404
    :cond_9
    const/16 v16, 0x7

    .line 405
    .line 406
    invoke-virtual {v1}, LC3/K;->a()I

    .line 407
    .line 408
    .line 409
    move-result v4

    .line 410
    if-nez v4, :cond_a

    .line 411
    .line 412
    goto/16 :goto_0

    .line 413
    .line 414
    :cond_a
    iget-object v4, v8, LC3/I;->a:[B

    .line 415
    .line 416
    iget-object v7, v1, LC3/K;->a:[B

    .line 417
    .line 418
    iget v12, v1, LC3/K;->b:I

    .line 419
    .line 420
    aget-byte v7, v7, v12

    .line 421
    .line 422
    aput-byte v7, v4, v2

    .line 423
    .line 424
    invoke-virtual {v8, v5}, LC3/I;->m(I)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v8, v10}, LC3/I;->g(I)I

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    iget v7, v0, LG4/h;->p:I

    .line 432
    .line 433
    if-eq v7, v3, :cond_b

    .line 434
    .line 435
    if-eq v4, v7, :cond_b

    .line 436
    .line 437
    iput-boolean v2, v0, LG4/h;->n:Z

    .line 438
    .line 439
    iput v2, v0, LG4/h;->j:I

    .line 440
    .line 441
    iput v2, v0, LG4/h;->k:I

    .line 442
    .line 443
    iput v9, v0, LG4/h;->l:I

    .line 444
    .line 445
    goto/16 :goto_0

    .line 446
    .line 447
    :cond_b
    iget-boolean v7, v0, LG4/h;->n:Z

    .line 448
    .line 449
    if-nez v7, :cond_c

    .line 450
    .line 451
    iput-boolean v6, v0, LG4/h;->n:Z

    .line 452
    .line 453
    iget v7, v0, LG4/h;->q:I

    .line 454
    .line 455
    iput v7, v0, LG4/h;->o:I

    .line 456
    .line 457
    iput v4, v0, LG4/h;->p:I

    .line 458
    .line 459
    :cond_c
    iput v11, v0, LG4/h;->j:I

    .line 460
    .line 461
    iput v2, v0, LG4/h;->k:I

    .line 462
    .line 463
    goto/16 :goto_0

    .line 464
    .line 465
    :cond_d
    const/16 v16, 0x7

    .line 466
    .line 467
    iget-object v4, v1, LC3/K;->a:[B

    .line 468
    .line 469
    iget v7, v1, LC3/K;->b:I

    .line 470
    .line 471
    iget v14, v1, LC3/K;->c:I

    .line 472
    .line 473
    :goto_4
    if-ge v7, v14, :cond_26

    .line 474
    .line 475
    add-int/lit8 v15, v7, 0x1

    .line 476
    .line 477
    aget-byte v9, v4, v7

    .line 478
    .line 479
    move/from16 v18, v11

    .line 480
    .line 481
    and-int/lit16 v11, v9, 0xff

    .line 482
    .line 483
    iget v12, v0, LG4/h;->l:I

    .line 484
    .line 485
    const/16 v5, 0x200

    .line 486
    .line 487
    if-ne v12, v5, :cond_20

    .line 488
    .line 489
    int-to-byte v12, v11

    .line 490
    and-int/lit16 v12, v12, 0xff

    .line 491
    .line 492
    const v20, 0xff00

    .line 493
    .line 494
    .line 495
    or-int v12, v20, v12

    .line 496
    .line 497
    const v21, 0xfff6

    .line 498
    .line 499
    .line 500
    and-int v12, v12, v21

    .line 501
    .line 502
    const v5, 0xfff0

    .line 503
    .line 504
    .line 505
    if-ne v12, v5, :cond_20

    .line 506
    .line 507
    iget-boolean v12, v0, LG4/h;->n:Z

    .line 508
    .line 509
    if-nez v12, :cond_1d

    .line 510
    .line 511
    add-int/lit8 v12, v7, -0x1

    .line 512
    .line 513
    invoke-virtual {v1, v7}, LC3/K;->N(I)V

    .line 514
    .line 515
    .line 516
    iget-object v5, v8, LC3/I;->a:[B

    .line 517
    .line 518
    invoke-virtual {v1}, LC3/K;->a()I

    .line 519
    .line 520
    .line 521
    move-result v3

    .line 522
    if-ge v3, v6, :cond_e

    .line 523
    .line 524
    move/from16 v22, v6

    .line 525
    .line 526
    :goto_5
    const/4 v2, -0x1

    .line 527
    goto/16 :goto_a

    .line 528
    .line 529
    :cond_e
    invoke-virtual {v1, v5, v2, v6}, LC3/K;->k([BII)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v8, v10}, LC3/I;->m(I)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v8, v6}, LC3/I;->g(I)I

    .line 536
    .line 537
    .line 538
    move-result v3

    .line 539
    iget v5, v0, LG4/h;->o:I

    .line 540
    .line 541
    const/4 v10, -0x1

    .line 542
    if-eq v5, v10, :cond_f

    .line 543
    .line 544
    if-eq v3, v5, :cond_f

    .line 545
    .line 546
    move/from16 v22, v6

    .line 547
    .line 548
    move v2, v10

    .line 549
    goto/16 :goto_a

    .line 550
    .line 551
    :cond_f
    iget v5, v0, LG4/h;->p:I

    .line 552
    .line 553
    if-eq v5, v10, :cond_12

    .line 554
    .line 555
    iget-object v5, v8, LC3/I;->a:[B

    .line 556
    .line 557
    invoke-virtual {v1}, LC3/K;->a()I

    .line 558
    .line 559
    .line 560
    move-result v10

    .line 561
    if-ge v10, v6, :cond_10

    .line 562
    .line 563
    move/from16 v22, v6

    .line 564
    .line 565
    :goto_6
    const/4 v2, -0x1

    .line 566
    goto/16 :goto_b

    .line 567
    .line 568
    :cond_10
    invoke-virtual {v1, v5, v2, v6}, LC3/K;->k([BII)V

    .line 569
    .line 570
    .line 571
    const/4 v5, 0x2

    .line 572
    invoke-virtual {v8, v5}, LC3/I;->m(I)V

    .line 573
    .line 574
    .line 575
    const/4 v5, 0x4

    .line 576
    invoke-virtual {v8, v5}, LC3/I;->g(I)I

    .line 577
    .line 578
    .line 579
    move-result v10

    .line 580
    move/from16 v22, v6

    .line 581
    .line 582
    iget v6, v0, LG4/h;->p:I

    .line 583
    .line 584
    if-eq v10, v6, :cond_11

    .line 585
    .line 586
    :goto_7
    goto :goto_5

    .line 587
    :cond_11
    invoke-virtual {v1, v15}, LC3/K;->N(I)V

    .line 588
    .line 589
    .line 590
    goto :goto_8

    .line 591
    :cond_12
    move/from16 v22, v6

    .line 592
    .line 593
    const/4 v5, 0x4

    .line 594
    :goto_8
    iget-object v6, v8, LC3/I;->a:[B

    .line 595
    .line 596
    invoke-virtual {v1}, LC3/K;->a()I

    .line 597
    .line 598
    .line 599
    move-result v10

    .line 600
    if-ge v10, v5, :cond_13

    .line 601
    .line 602
    :goto_9
    goto :goto_6

    .line 603
    :cond_13
    invoke-virtual {v1, v6, v2, v5}, LC3/K;->k([BII)V

    .line 604
    .line 605
    .line 606
    const/16 v6, 0xe

    .line 607
    .line 608
    invoke-virtual {v8, v6}, LC3/I;->m(I)V

    .line 609
    .line 610
    .line 611
    const/16 v6, 0xd

    .line 612
    .line 613
    invoke-virtual {v8, v6}, LC3/I;->g(I)I

    .line 614
    .line 615
    .line 616
    move-result v10

    .line 617
    move/from16 v5, v16

    .line 618
    .line 619
    if-ge v10, v5, :cond_14

    .line 620
    .line 621
    goto :goto_7

    .line 622
    :cond_14
    iget-object v5, v1, LC3/K;->a:[B

    .line 623
    .line 624
    iget v6, v1, LC3/K;->c:I

    .line 625
    .line 626
    add-int/2addr v12, v10

    .line 627
    if-lt v12, v6, :cond_15

    .line 628
    .line 629
    goto :goto_9

    .line 630
    :cond_15
    aget-byte v10, v5, v12

    .line 631
    .line 632
    const/4 v2, -0x1

    .line 633
    if-ne v10, v2, :cond_17

    .line 634
    .line 635
    add-int/lit8 v12, v12, 0x1

    .line 636
    .line 637
    if-ne v12, v6, :cond_16

    .line 638
    .line 639
    goto :goto_b

    .line 640
    :cond_16
    aget-byte v5, v5, v12

    .line 641
    .line 642
    and-int/lit16 v6, v5, 0xff

    .line 643
    .line 644
    or-int v6, v20, v6

    .line 645
    .line 646
    and-int v6, v6, v21

    .line 647
    .line 648
    const v10, 0xfff0

    .line 649
    .line 650
    .line 651
    if-ne v6, v10, :cond_1c

    .line 652
    .line 653
    and-int/lit8 v5, v5, 0x8

    .line 654
    .line 655
    shr-int/lit8 v5, v5, 0x3

    .line 656
    .line 657
    if-ne v5, v3, :cond_1c

    .line 658
    .line 659
    goto :goto_b

    .line 660
    :cond_17
    const/16 v3, 0x49

    .line 661
    .line 662
    if-eq v10, v3, :cond_18

    .line 663
    .line 664
    goto :goto_a

    .line 665
    :cond_18
    add-int/lit8 v3, v12, 0x1

    .line 666
    .line 667
    if-ne v3, v6, :cond_19

    .line 668
    .line 669
    goto :goto_b

    .line 670
    :cond_19
    aget-byte v3, v5, v3

    .line 671
    .line 672
    const/16 v10, 0x44

    .line 673
    .line 674
    if-eq v3, v10, :cond_1a

    .line 675
    .line 676
    goto :goto_a

    .line 677
    :cond_1a
    const/16 v19, 0x2

    .line 678
    .line 679
    add-int/lit8 v12, v12, 0x2

    .line 680
    .line 681
    if-ne v12, v6, :cond_1b

    .line 682
    .line 683
    goto :goto_b

    .line 684
    :cond_1b
    aget-byte v3, v5, v12

    .line 685
    .line 686
    const/16 v5, 0x33

    .line 687
    .line 688
    if-ne v3, v5, :cond_1c

    .line 689
    .line 690
    goto :goto_b

    .line 691
    :cond_1c
    :goto_a
    move/from16 v3, v22

    .line 692
    .line 693
    goto :goto_e

    .line 694
    :cond_1d
    move v2, v3

    .line 695
    move/from16 v22, v6

    .line 696
    .line 697
    :goto_b
    and-int/lit8 v3, v9, 0x8

    .line 698
    .line 699
    shr-int/lit8 v3, v3, 0x3

    .line 700
    .line 701
    iput v3, v0, LG4/h;->q:I

    .line 702
    .line 703
    and-int/lit8 v3, v9, 0x1

    .line 704
    .line 705
    if-nez v3, :cond_1e

    .line 706
    .line 707
    move/from16 v3, v22

    .line 708
    .line 709
    goto :goto_c

    .line 710
    :cond_1e
    const/4 v3, 0x0

    .line 711
    :goto_c
    iput-boolean v3, v0, LG4/h;->m:Z

    .line 712
    .line 713
    iget-boolean v3, v0, LG4/h;->n:Z

    .line 714
    .line 715
    if-nez v3, :cond_1f

    .line 716
    .line 717
    move/from16 v3, v22

    .line 718
    .line 719
    iput v3, v0, LG4/h;->j:I

    .line 720
    .line 721
    const/4 v4, 0x0

    .line 722
    iput v4, v0, LG4/h;->k:I

    .line 723
    .line 724
    goto :goto_d

    .line 725
    :cond_1f
    move/from16 v5, v18

    .line 726
    .line 727
    move/from16 v3, v22

    .line 728
    .line 729
    const/4 v4, 0x0

    .line 730
    iput v5, v0, LG4/h;->j:I

    .line 731
    .line 732
    iput v4, v0, LG4/h;->k:I

    .line 733
    .line 734
    :goto_d
    invoke-virtual {v1, v15}, LC3/K;->N(I)V

    .line 735
    .line 736
    .line 737
    const/4 v5, 0x2

    .line 738
    const/4 v10, 0x0

    .line 739
    goto/16 :goto_11

    .line 740
    .line 741
    :cond_20
    move v2, v3

    .line 742
    move v3, v6

    .line 743
    :goto_e
    iget v5, v0, LG4/h;->l:I

    .line 744
    .line 745
    or-int v6, v5, v11

    .line 746
    .line 747
    const/16 v9, 0x149

    .line 748
    .line 749
    if-eq v6, v9, :cond_25

    .line 750
    .line 751
    const/16 v9, 0x1ff

    .line 752
    .line 753
    if-eq v6, v9, :cond_24

    .line 754
    .line 755
    const/16 v9, 0x344

    .line 756
    .line 757
    if-eq v6, v9, :cond_23

    .line 758
    .line 759
    const/16 v9, 0x433

    .line 760
    .line 761
    if-eq v6, v9, :cond_22

    .line 762
    .line 763
    const/16 v6, 0x100

    .line 764
    .line 765
    if-eq v5, v6, :cond_21

    .line 766
    .line 767
    iput v6, v0, LG4/h;->l:I

    .line 768
    .line 769
    const/4 v5, 0x2

    .line 770
    const/4 v9, 0x3

    .line 771
    const/4 v10, 0x0

    .line 772
    goto :goto_10

    .line 773
    :cond_21
    const/4 v5, 0x2

    .line 774
    const/4 v9, 0x3

    .line 775
    const/4 v10, 0x0

    .line 776
    goto :goto_f

    .line 777
    :cond_22
    const/4 v5, 0x2

    .line 778
    iput v5, v0, LG4/h;->j:I

    .line 779
    .line 780
    const/4 v9, 0x3

    .line 781
    iput v9, v0, LG4/h;->k:I

    .line 782
    .line 783
    const/4 v10, 0x0

    .line 784
    iput v10, v0, LG4/h;->t:I

    .line 785
    .line 786
    invoke-virtual {v13, v10}, LC3/K;->N(I)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v1, v15}, LC3/K;->N(I)V

    .line 790
    .line 791
    .line 792
    goto :goto_11

    .line 793
    :cond_23
    const/4 v5, 0x2

    .line 794
    const/16 v6, 0x100

    .line 795
    .line 796
    const/4 v9, 0x3

    .line 797
    const/4 v10, 0x0

    .line 798
    const/16 v7, 0x400

    .line 799
    .line 800
    iput v7, v0, LG4/h;->l:I

    .line 801
    .line 802
    goto :goto_f

    .line 803
    :cond_24
    const/4 v5, 0x2

    .line 804
    const/16 v6, 0x100

    .line 805
    .line 806
    const/16 v7, 0x200

    .line 807
    .line 808
    const/4 v9, 0x3

    .line 809
    const/4 v10, 0x0

    .line 810
    iput v7, v0, LG4/h;->l:I

    .line 811
    .line 812
    goto :goto_f

    .line 813
    :cond_25
    const/4 v5, 0x2

    .line 814
    const/16 v6, 0x100

    .line 815
    .line 816
    const/4 v9, 0x3

    .line 817
    const/4 v10, 0x0

    .line 818
    const/16 v7, 0x300

    .line 819
    .line 820
    iput v7, v0, LG4/h;->l:I

    .line 821
    .line 822
    :goto_f
    move v7, v15

    .line 823
    :goto_10
    move v11, v9

    .line 824
    const/16 v12, 0xd

    .line 825
    .line 826
    const/16 v16, 0x7

    .line 827
    .line 828
    move v9, v6

    .line 829
    move v6, v3

    .line 830
    move v3, v2

    .line 831
    move v2, v10

    .line 832
    const/4 v10, 0x4

    .line 833
    goto/16 :goto_4

    .line 834
    .line 835
    :cond_26
    move v10, v2

    .line 836
    move v2, v3

    .line 837
    move v3, v6

    .line 838
    invoke-virtual {v1, v7}, LC3/K;->N(I)V

    .line 839
    .line 840
    .line 841
    :goto_11
    move v6, v3

    .line 842
    move v3, v2

    .line 843
    move v2, v10

    .line 844
    goto/16 :goto_0

    .line 845
    .line 846
    :cond_27
    return-void
.end method

.method public final c(Z)V
    .locals 0

    .line 1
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
    iput-object v0, p0, LG4/h;->g:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 12
    .line 13
    .line 14
    iget v0, p2, LG4/K$c;->d:I

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LG4/h;->h:LZ3/M;

    .line 22
    .line 23
    iput-object v0, p0, LG4/h;->v:LZ3/M;

    .line 24
    .line 25
    iget-boolean v0, p0, LG4/h;->a:Z

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2}, LG4/K$c;->a()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 33
    .line 34
    .line 35
    iget v0, p2, LG4/K$c;->d:I

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LG4/h;->i:LZ3/M;

    .line 43
    .line 44
    new-instance v0, Lz3/r$a;

    .line 45
    .line 46
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2}, LG4/K$c;->b()V

    .line 50
    .line 51
    .line 52
    iget-object p2, p2, LG4/K$c;->e:Ljava/lang/String;

    .line 53
    .line 54
    iput-object p2, v0, Lz3/r$a;->a:Ljava/lang/String;

    .line 55
    .line 56
    iget-object p0, p0, LG4/h;->f:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {p0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iput-object p0, v0, Lz3/r$a;->m:Ljava/lang/String;

    .line 63
    .line 64
    const-string p0, "application/id3"

    .line 65
    .line 66
    invoke-static {p0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput-object p0, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {v0, p1}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_0
    new-instance p1, LZ3/l;

    .line 77
    .line 78
    invoke-direct {p1}, LZ3/l;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, LG4/h;->i:LZ3/M;

    .line 82
    .line 83
    return-void
.end method

.method public final packetStarted(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LG4/h;->u:J

    .line 2
    .line 3
    return-void
.end method

.method public final seek()V
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, LG4/h;->u:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, LG4/h;->n:Z

    .line 10
    .line 11
    iput v0, p0, LG4/h;->j:I

    .line 12
    .line 13
    iput v0, p0, LG4/h;->k:I

    .line 14
    .line 15
    const/16 v0, 0x100

    .line 16
    .line 17
    iput v0, p0, LG4/h;->l:I

    .line 18
    .line 19
    return-void
.end method
