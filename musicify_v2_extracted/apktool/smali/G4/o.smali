.class public final LG4/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG4/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG4/o$a;
    }
.end annotation


# instance fields
.field public final a:LG4/F;

.field public final b:Z

.field public final c:Z

.field public final d:LG4/v;

.field public final e:LG4/v;

.field public final f:LG4/v;

.field public g:J

.field public final h:[Z

.field public i:Ljava/lang/String;

.field public j:LZ3/M;

.field public k:LG4/o$a;

.field public l:Z

.field public m:J

.field public n:Z

.field public final o:LC3/K;


# direct methods
.method public constructor <init>(LG4/F;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG4/o;->a:LG4/F;

    .line 5
    .line 6
    iput-boolean p2, p0, LG4/o;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, LG4/o;->c:Z

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    new-array p1, p1, [Z

    .line 12
    .line 13
    iput-object p1, p0, LG4/o;->h:[Z

    .line 14
    .line 15
    new-instance p1, LG4/v;

    .line 16
    .line 17
    const/4 p2, 0x7

    .line 18
    invoke-direct {p1, p2}, LG4/v;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LG4/o;->d:LG4/v;

    .line 22
    .line 23
    new-instance p1, LG4/v;

    .line 24
    .line 25
    const/16 p2, 0x8

    .line 26
    .line 27
    invoke-direct {p1, p2}, LG4/v;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LG4/o;->e:LG4/v;

    .line 31
    .line 32
    new-instance p1, LG4/v;

    .line 33
    .line 34
    const/4 p2, 0x6

    .line 35
    invoke-direct {p1, p2}, LG4/v;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LG4/o;->f:LG4/v;

    .line 39
    .line 40
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    iput-wide p1, p0, LG4/o;->m:J

    .line 46
    .line 47
    new-instance p1, LC3/K;

    .line 48
    .line 49
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, LG4/o;->o:LC3/K;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final a(JIIJ)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    iget-boolean v2, v0, LG4/o;->l:Z

    .line 6
    .line 7
    iget-object v3, v0, LG4/o;->a:LG4/F;

    .line 8
    .line 9
    const/4 v4, 0x4

    .line 10
    const/4 v5, 0x1

    .line 11
    iget-object v3, v3, LG4/F;->c:LD3/j;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    iget-object v2, v0, LG4/o;->k:LG4/o$a;

    .line 16
    .line 17
    iget-boolean v2, v2, LG4/o$a;->c:Z

    .line 18
    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    :cond_0
    iget-object v2, v0, LG4/o;->d:LG4/v;

    .line 22
    .line 23
    invoke-virtual {v2, v1}, LG4/v;->b(I)Z

    .line 24
    .line 25
    .line 26
    iget-object v6, v0, LG4/o;->e:LG4/v;

    .line 27
    .line 28
    invoke-virtual {v6, v1}, LG4/v;->b(I)Z

    .line 29
    .line 30
    .line 31
    iget-boolean v7, v0, LG4/o;->l:Z

    .line 32
    .line 33
    const/4 v8, 0x3

    .line 34
    if-nez v7, :cond_1

    .line 35
    .line 36
    iget-boolean v7, v2, LG4/v;->c:Z

    .line 37
    .line 38
    if-eqz v7, :cond_3

    .line 39
    .line 40
    iget-boolean v7, v6, LG4/v;->c:Z

    .line 41
    .line 42
    if-eqz v7, :cond_3

    .line 43
    .line 44
    new-instance v7, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object v9, v2, LG4/v;->d:[B

    .line 50
    .line 51
    iget v10, v2, LG4/v;->e:I

    .line 52
    .line 53
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    iget-object v9, v6, LG4/v;->d:[B

    .line 61
    .line 62
    iget v10, v6, LG4/v;->e:I

    .line 63
    .line 64
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    iget-object v9, v2, LG4/v;->d:[B

    .line 72
    .line 73
    iget v10, v2, LG4/v;->e:I

    .line 74
    .line 75
    invoke-static {v9, v8, v10}, LD3/g;->k([BII)LD3/g$m;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    iget-object v9, v6, LG4/v;->d:[B

    .line 80
    .line 81
    iget v10, v6, LG4/v;->e:I

    .line 82
    .line 83
    new-instance v11, LD3/i;

    .line 84
    .line 85
    invoke-direct {v11, v9, v4, v10}, LD3/i;-><init>([BII)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v11}, LD3/i;->f()I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    invoke-virtual {v11}, LD3/i;->f()I

    .line 93
    .line 94
    .line 95
    move-result v10

    .line 96
    invoke-virtual {v11}, LD3/i;->i()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v11}, LD3/i;->d()Z

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    new-instance v12, LD3/g$l;

    .line 104
    .line 105
    invoke-direct {v12, v9, v10, v11}, LD3/g$l;-><init>(IIZ)V

    .line 106
    .line 107
    .line 108
    sget-object v10, LC3/l;->a:[B

    .line 109
    .line 110
    iget v10, v8, LD3/g$m;->a:I

    .line 111
    .line 112
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    iget v11, v8, LD3/g$m;->b:I

    .line 117
    .line 118
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    iget v13, v8, LD3/g$m;->c:I

    .line 123
    .line 124
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v13

    .line 128
    filled-new-array {v10, v11, v13}, [Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    const-string v11, "avc1.%02X%02X%02X"

    .line 133
    .line 134
    invoke-static {v11, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    iget-object v11, v0, LG4/o;->j:LZ3/M;

    .line 139
    .line 140
    new-instance v13, Lz3/r$a;

    .line 141
    .line 142
    invoke-direct {v13}, Lz3/r$a;-><init>()V

    .line 143
    .line 144
    .line 145
    iget-object v14, v0, LG4/o;->i:Ljava/lang/String;

    .line 146
    .line 147
    iput-object v14, v13, Lz3/r$a;->a:Ljava/lang/String;

    .line 148
    .line 149
    const-string v14, "video/mp2t"

    .line 150
    .line 151
    invoke-static {v14}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    iput-object v14, v13, Lz3/r$a;->m:Ljava/lang/String;

    .line 156
    .line 157
    const-string v14, "video/avc"

    .line 158
    .line 159
    invoke-static {v14}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v14

    .line 163
    iput-object v14, v13, Lz3/r$a;->n:Ljava/lang/String;

    .line 164
    .line 165
    iput-object v10, v13, Lz3/r$a;->j:Ljava/lang/String;

    .line 166
    .line 167
    iget v10, v8, LD3/g$m;->e:I

    .line 168
    .line 169
    iput v10, v13, Lz3/r$a;->u:I

    .line 170
    .line 171
    iget v10, v8, LD3/g$m;->f:I

    .line 172
    .line 173
    iput v10, v13, Lz3/r$a;->v:I

    .line 174
    .line 175
    iget v10, v8, LD3/g$m;->h:I

    .line 176
    .line 177
    add-int/lit8 v18, v10, 0x8

    .line 178
    .line 179
    iget v10, v8, LD3/g$m;->i:I

    .line 180
    .line 181
    add-int/lit8 v19, v10, 0x8

    .line 182
    .line 183
    new-instance v14, Lz3/l;

    .line 184
    .line 185
    iget v10, v8, LD3/g$m;->r:I

    .line 186
    .line 187
    const/16 v20, 0x0

    .line 188
    .line 189
    iget v15, v8, LD3/g$m;->p:I

    .line 190
    .line 191
    iget v4, v8, LD3/g$m;->q:I

    .line 192
    .line 193
    move/from16 v16, v4

    .line 194
    .line 195
    move/from16 v17, v10

    .line 196
    .line 197
    invoke-direct/range {v14 .. v20}, Lz3/l;-><init>(IIIII[B)V

    .line 198
    .line 199
    .line 200
    iput-object v14, v13, Lz3/r$a;->D:Lz3/l;

    .line 201
    .line 202
    iget v4, v8, LD3/g$m;->g:F

    .line 203
    .line 204
    iput v4, v13, Lz3/r$a;->A:F

    .line 205
    .line 206
    iput-object v7, v13, Lz3/r$a;->q:Ljava/util/List;

    .line 207
    .line 208
    iget v4, v8, LD3/g$m;->s:I

    .line 209
    .line 210
    iput v4, v13, Lz3/r$a;->p:I

    .line 211
    .line 212
    invoke-static {v13, v11}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 213
    .line 214
    .line 215
    iput-boolean v5, v0, LG4/o;->l:Z

    .line 216
    .line 217
    invoke-virtual {v3, v4}, LD3/j;->c(I)V

    .line 218
    .line 219
    .line 220
    iget-object v4, v0, LG4/o;->k:LG4/o$a;

    .line 221
    .line 222
    iget-object v4, v4, LG4/o$a;->d:Landroid/util/SparseArray;

    .line 223
    .line 224
    iget v7, v8, LD3/g$m;->d:I

    .line 225
    .line 226
    invoke-virtual {v4, v7, v8}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    iget-object v4, v0, LG4/o;->k:LG4/o$a;

    .line 230
    .line 231
    iget-object v4, v4, LG4/o$a;->e:Landroid/util/SparseArray;

    .line 232
    .line 233
    invoke-virtual {v4, v9, v12}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2}, LG4/v;->c()V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v6}, LG4/v;->c()V

    .line 240
    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_1
    iget-boolean v4, v2, LG4/v;->c:Z

    .line 244
    .line 245
    if-eqz v4, :cond_2

    .line 246
    .line 247
    iget-object v4, v2, LG4/v;->d:[B

    .line 248
    .line 249
    iget v6, v2, LG4/v;->e:I

    .line 250
    .line 251
    invoke-static {v4, v8, v6}, LD3/g;->k([BII)LD3/g$m;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    iget v6, v4, LD3/g$m;->s:I

    .line 256
    .line 257
    invoke-virtual {v3, v6}, LD3/j;->c(I)V

    .line 258
    .line 259
    .line 260
    iget-object v6, v0, LG4/o;->k:LG4/o$a;

    .line 261
    .line 262
    iget-object v6, v6, LG4/o$a;->d:Landroid/util/SparseArray;

    .line 263
    .line 264
    iget v7, v4, LD3/g$m;->d:I

    .line 265
    .line 266
    invoke-virtual {v6, v7, v4}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2}, LG4/v;->c()V

    .line 270
    .line 271
    .line 272
    goto :goto_0

    .line 273
    :cond_2
    iget-boolean v2, v6, LG4/v;->c:Z

    .line 274
    .line 275
    if-eqz v2, :cond_3

    .line 276
    .line 277
    iget-object v2, v6, LG4/v;->d:[B

    .line 278
    .line 279
    iget v4, v6, LG4/v;->e:I

    .line 280
    .line 281
    new-instance v7, LD3/i;

    .line 282
    .line 283
    const/4 v8, 0x4

    .line 284
    invoke-direct {v7, v2, v8, v4}, LD3/i;-><init>([BII)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v7}, LD3/i;->f()I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    invoke-virtual {v7}, LD3/i;->f()I

    .line 292
    .line 293
    .line 294
    move-result v4

    .line 295
    invoke-virtual {v7}, LD3/i;->i()V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v7}, LD3/i;->d()Z

    .line 299
    .line 300
    .line 301
    move-result v7

    .line 302
    new-instance v8, LD3/g$l;

    .line 303
    .line 304
    invoke-direct {v8, v2, v4, v7}, LD3/g$l;-><init>(IIZ)V

    .line 305
    .line 306
    .line 307
    iget-object v4, v0, LG4/o;->k:LG4/o$a;

    .line 308
    .line 309
    iget-object v4, v4, LG4/o$a;->e:Landroid/util/SparseArray;

    .line 310
    .line 311
    invoke-virtual {v4, v2, v8}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v6}, LG4/v;->c()V

    .line 315
    .line 316
    .line 317
    :cond_3
    :goto_0
    iget-object v2, v0, LG4/o;->f:LG4/v;

    .line 318
    .line 319
    invoke-virtual {v2, v1}, LG4/v;->b(I)Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-eqz v1, :cond_4

    .line 324
    .line 325
    iget-object v1, v2, LG4/v;->d:[B

    .line 326
    .line 327
    iget v4, v2, LG4/v;->e:I

    .line 328
    .line 329
    invoke-static {v1, v4}, LD3/g;->m([BI)I

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    iget-object v2, v2, LG4/v;->d:[B

    .line 334
    .line 335
    iget-object v4, v0, LG4/o;->o:LC3/K;

    .line 336
    .line 337
    invoke-virtual {v4, v2, v1}, LC3/K;->L([BI)V

    .line 338
    .line 339
    .line 340
    const/4 v8, 0x4

    .line 341
    invoke-virtual {v4, v8}, LC3/K;->N(I)V

    .line 342
    .line 343
    .line 344
    move-wide/from16 v1, p5

    .line 345
    .line 346
    invoke-virtual {v3, v1, v2, v4}, LD3/j;->a(JLC3/K;)V

    .line 347
    .line 348
    .line 349
    :cond_4
    iget-object v1, v0, LG4/o;->k:LG4/o$a;

    .line 350
    .line 351
    iget-boolean v2, v0, LG4/o;->l:Z

    .line 352
    .line 353
    iget v3, v1, LG4/o$a;->i:I

    .line 354
    .line 355
    const/16 v4, 0x9

    .line 356
    .line 357
    const/4 v6, 0x0

    .line 358
    if-eq v3, v4, :cond_b

    .line 359
    .line 360
    iget-boolean v3, v1, LG4/o$a;->c:Z

    .line 361
    .line 362
    if-eqz v3, :cond_e

    .line 363
    .line 364
    iget-object v3, v1, LG4/o$a;->n:LG4/o$a$a;

    .line 365
    .line 366
    iget-object v4, v1, LG4/o$a;->m:LG4/o$a$a;

    .line 367
    .line 368
    iget-boolean v7, v3, LG4/o$a$a;->a:Z

    .line 369
    .line 370
    if-nez v7, :cond_5

    .line 371
    .line 372
    goto/16 :goto_3

    .line 373
    .line 374
    :cond_5
    iget-boolean v7, v4, LG4/o$a$a;->a:Z

    .line 375
    .line 376
    if-nez v7, :cond_6

    .line 377
    .line 378
    goto :goto_1

    .line 379
    :cond_6
    iget-object v7, v3, LG4/o$a$a;->c:LD3/g$m;

    .line 380
    .line 381
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    iget-object v8, v4, LG4/o$a$a;->c:LD3/g$m;

    .line 385
    .line 386
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 387
    .line 388
    .line 389
    iget v9, v3, LG4/o$a$a;->f:I

    .line 390
    .line 391
    iget v10, v4, LG4/o$a$a;->f:I

    .line 392
    .line 393
    if-ne v9, v10, :cond_b

    .line 394
    .line 395
    iget v9, v3, LG4/o$a$a;->g:I

    .line 396
    .line 397
    iget v10, v4, LG4/o$a$a;->g:I

    .line 398
    .line 399
    if-ne v9, v10, :cond_b

    .line 400
    .line 401
    iget-boolean v9, v3, LG4/o$a$a;->h:Z

    .line 402
    .line 403
    iget-boolean v10, v4, LG4/o$a$a;->h:Z

    .line 404
    .line 405
    if-ne v9, v10, :cond_b

    .line 406
    .line 407
    iget-boolean v9, v3, LG4/o$a$a;->i:Z

    .line 408
    .line 409
    if-eqz v9, :cond_7

    .line 410
    .line 411
    iget-boolean v9, v4, LG4/o$a$a;->i:Z

    .line 412
    .line 413
    if-eqz v9, :cond_7

    .line 414
    .line 415
    iget-boolean v9, v3, LG4/o$a$a;->j:Z

    .line 416
    .line 417
    iget-boolean v10, v4, LG4/o$a$a;->j:Z

    .line 418
    .line 419
    if-ne v9, v10, :cond_b

    .line 420
    .line 421
    :cond_7
    iget v9, v3, LG4/o$a$a;->d:I

    .line 422
    .line 423
    iget v10, v4, LG4/o$a$a;->d:I

    .line 424
    .line 425
    if-eq v9, v10, :cond_8

    .line 426
    .line 427
    if-eqz v9, :cond_b

    .line 428
    .line 429
    if-eqz v10, :cond_b

    .line 430
    .line 431
    :cond_8
    iget v8, v8, LD3/g$m;->m:I

    .line 432
    .line 433
    iget v7, v7, LD3/g$m;->m:I

    .line 434
    .line 435
    if-nez v7, :cond_9

    .line 436
    .line 437
    if-nez v8, :cond_9

    .line 438
    .line 439
    iget v9, v3, LG4/o$a$a;->m:I

    .line 440
    .line 441
    iget v10, v4, LG4/o$a$a;->m:I

    .line 442
    .line 443
    if-ne v9, v10, :cond_b

    .line 444
    .line 445
    iget v9, v3, LG4/o$a$a;->n:I

    .line 446
    .line 447
    iget v10, v4, LG4/o$a$a;->n:I

    .line 448
    .line 449
    if-ne v9, v10, :cond_b

    .line 450
    .line 451
    :cond_9
    if-ne v7, v5, :cond_a

    .line 452
    .line 453
    if-ne v8, v5, :cond_a

    .line 454
    .line 455
    iget v7, v3, LG4/o$a$a;->o:I

    .line 456
    .line 457
    iget v8, v4, LG4/o$a$a;->o:I

    .line 458
    .line 459
    if-ne v7, v8, :cond_b

    .line 460
    .line 461
    iget v7, v3, LG4/o$a$a;->p:I

    .line 462
    .line 463
    iget v8, v4, LG4/o$a$a;->p:I

    .line 464
    .line 465
    if-ne v7, v8, :cond_b

    .line 466
    .line 467
    :cond_a
    iget-boolean v7, v3, LG4/o$a$a;->k:Z

    .line 468
    .line 469
    iget-boolean v8, v4, LG4/o$a$a;->k:Z

    .line 470
    .line 471
    if-ne v7, v8, :cond_b

    .line 472
    .line 473
    if-eqz v7, :cond_e

    .line 474
    .line 475
    iget v3, v3, LG4/o$a$a;->l:I

    .line 476
    .line 477
    iget v4, v4, LG4/o$a$a;->l:I

    .line 478
    .line 479
    if-eq v3, v4, :cond_e

    .line 480
    .line 481
    :cond_b
    :goto_1
    if-eqz v2, :cond_d

    .line 482
    .line 483
    iget-boolean v2, v1, LG4/o$a;->o:Z

    .line 484
    .line 485
    if-eqz v2, :cond_d

    .line 486
    .line 487
    iget-wide v2, v1, LG4/o$a;->j:J

    .line 488
    .line 489
    sub-long v7, p1, v2

    .line 490
    .line 491
    long-to-int v4, v7

    .line 492
    add-int v12, p3, v4

    .line 493
    .line 494
    iget-wide v8, v1, LG4/o$a;->q:J

    .line 495
    .line 496
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    cmp-long v4, v8, v10

    .line 502
    .line 503
    if-eqz v4, :cond_d

    .line 504
    .line 505
    iget-wide v10, v1, LG4/o$a;->p:J

    .line 506
    .line 507
    cmp-long v4, v2, v10

    .line 508
    .line 509
    if-nez v4, :cond_c

    .line 510
    .line 511
    goto :goto_2

    .line 512
    :cond_c
    move-wide v13, v10

    .line 513
    iget-boolean v10, v1, LG4/o$a;->r:Z

    .line 514
    .line 515
    sub-long/2addr v2, v13

    .line 516
    long-to-int v11, v2

    .line 517
    iget-object v7, v1, LG4/o$a;->a:LZ3/M;

    .line 518
    .line 519
    const/4 v13, 0x0

    .line 520
    invoke-interface/range {v7 .. v13}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 521
    .line 522
    .line 523
    :cond_d
    :goto_2
    iget-wide v2, v1, LG4/o$a;->j:J

    .line 524
    .line 525
    iput-wide v2, v1, LG4/o$a;->p:J

    .line 526
    .line 527
    iget-wide v2, v1, LG4/o$a;->l:J

    .line 528
    .line 529
    iput-wide v2, v1, LG4/o$a;->q:J

    .line 530
    .line 531
    iput-boolean v6, v1, LG4/o$a;->r:Z

    .line 532
    .line 533
    iput-boolean v5, v1, LG4/o$a;->o:Z

    .line 534
    .line 535
    :cond_e
    :goto_3
    iget-boolean v2, v1, LG4/o$a;->b:Z

    .line 536
    .line 537
    if-eqz v2, :cond_11

    .line 538
    .line 539
    iget-object v2, v1, LG4/o$a;->n:LG4/o$a$a;

    .line 540
    .line 541
    iget-boolean v3, v2, LG4/o$a$a;->b:Z

    .line 542
    .line 543
    if-eqz v3, :cond_10

    .line 544
    .line 545
    iget v2, v2, LG4/o$a$a;->e:I

    .line 546
    .line 547
    const/4 v3, 0x7

    .line 548
    if-eq v2, v3, :cond_f

    .line 549
    .line 550
    const/4 v3, 0x2

    .line 551
    if-ne v2, v3, :cond_10

    .line 552
    .line 553
    :cond_f
    move v2, v5

    .line 554
    goto :goto_4

    .line 555
    :cond_10
    move v2, v6

    .line 556
    goto :goto_4

    .line 557
    :cond_11
    iget-boolean v2, v1, LG4/o$a;->s:Z

    .line 558
    .line 559
    :goto_4
    iget-boolean v3, v1, LG4/o$a;->r:Z

    .line 560
    .line 561
    iget v4, v1, LG4/o$a;->i:I

    .line 562
    .line 563
    const/4 v7, 0x5

    .line 564
    if-eq v4, v7, :cond_13

    .line 565
    .line 566
    if-eqz v2, :cond_12

    .line 567
    .line 568
    if-ne v4, v5, :cond_12

    .line 569
    .line 570
    goto :goto_5

    .line 571
    :cond_12
    move v5, v6

    .line 572
    :cond_13
    :goto_5
    or-int v2, v3, v5

    .line 573
    .line 574
    iput-boolean v2, v1, LG4/o$a;->r:Z

    .line 575
    .line 576
    const/16 v3, 0x18

    .line 577
    .line 578
    iput v3, v1, LG4/o$a;->i:I

    .line 579
    .line 580
    if-eqz v2, :cond_14

    .line 581
    .line 582
    iput-boolean v6, v0, LG4/o;->n:Z

    .line 583
    .line 584
    :cond_14
    return-void
.end method

.method public final b(LC3/K;)V
    .locals 15

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const/4 v7, 0x3

    .line 4
    iget-object v2, p0, LG4/o;->j:LZ3/M;

    .line 5
    .line 6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget v2, LC3/d0;->a:I

    .line 10
    .line 11
    iget v2, v1, LC3/K;->b:I

    .line 12
    .line 13
    iget v8, v1, LC3/K;->c:I

    .line 14
    .line 15
    iget-object v9, v1, LC3/K;->a:[B

    .line 16
    .line 17
    iget-wide v3, p0, LG4/o;->g:J

    .line 18
    .line 19
    invoke-virtual {v1}, LC3/K;->a()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    int-to-long v5, v5

    .line 24
    add-long/2addr v3, v5

    .line 25
    iput-wide v3, p0, LG4/o;->g:J

    .line 26
    .line 27
    iget-object v3, p0, LG4/o;->j:LZ3/M;

    .line 28
    .line 29
    invoke-virtual {v1}, LC3/K;->a()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-interface {v3, v4, v1}, LZ3/M;->b(ILC3/K;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object v1, p0, LG4/o;->h:[Z

    .line 37
    .line 38
    invoke-static {v9, v2, v8, v1}, LD3/g;->b([BII[Z)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-ne v1, v8, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0, v9, v2, v8}, LG4/o;->e([BII)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    add-int/lit8 v3, v1, 0x3

    .line 49
    .line 50
    aget-byte v3, v9, v3

    .line 51
    .line 52
    and-int/lit8 v10, v3, 0x1f

    .line 53
    .line 54
    if-lez v1, :cond_1

    .line 55
    .line 56
    add-int/lit8 v3, v1, -0x1

    .line 57
    .line 58
    aget-byte v3, v9, v3

    .line 59
    .line 60
    if-nez v3, :cond_1

    .line 61
    .line 62
    add-int/lit8 v1, v1, -0x1

    .line 63
    .line 64
    const/4 v3, 0x4

    .line 65
    move v12, v3

    .line 66
    :goto_1
    move v11, v1

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    move v12, v7

    .line 69
    goto :goto_1

    .line 70
    :goto_2
    sub-int v1, v11, v2

    .line 71
    .line 72
    if-lez v1, :cond_2

    .line 73
    .line 74
    invoke-virtual {p0, v9, v2, v11}, LG4/o;->e([BII)V

    .line 75
    .line 76
    .line 77
    :cond_2
    sub-int v3, v8, v11

    .line 78
    .line 79
    iget-wide v4, p0, LG4/o;->g:J

    .line 80
    .line 81
    int-to-long v13, v3

    .line 82
    sub-long/2addr v4, v13

    .line 83
    if-gez v1, :cond_3

    .line 84
    .line 85
    neg-int v1, v1

    .line 86
    :goto_3
    move-wide v13, v4

    .line 87
    goto :goto_4

    .line 88
    :cond_3
    const/4 v1, 0x0

    .line 89
    goto :goto_3

    .line 90
    :goto_4
    iget-wide v5, p0, LG4/o;->m:J

    .line 91
    .line 92
    move-object v0, p0

    .line 93
    move v4, v1

    .line 94
    move-wide v1, v13

    .line 95
    invoke-virtual/range {v0 .. v6}, LG4/o;->a(JIIJ)V

    .line 96
    .line 97
    .line 98
    iget-wide v4, p0, LG4/o;->m:J

    .line 99
    .line 100
    move v3, v10

    .line 101
    invoke-virtual/range {v0 .. v5}, LG4/o;->f(JIJ)V

    .line 102
    .line 103
    .line 104
    add-int v2, v11, v12

    .line 105
    .line 106
    goto :goto_0
.end method

.method public final c(Z)V
    .locals 7

    .line 1
    iget-object v1, p0, LG4/o;->j:LZ3/M;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v1, LC3/d0;->a:I

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LG4/o;->a:LG4/F;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iget-object v1, v1, LG4/F;->c:LD3/j;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, LD3/j;->b(I)V

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, LG4/o;->g:J

    .line 19
    .line 20
    iget-wide v5, p0, LG4/o;->m:J

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v0, p0

    .line 25
    invoke-virtual/range {v0 .. v6}, LG4/o;->a(JIIJ)V

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, LG4/o;->g:J

    .line 29
    .line 30
    const/16 v3, 0x9

    .line 31
    .line 32
    iget-wide v4, p0, LG4/o;->m:J

    .line 33
    .line 34
    invoke-virtual/range {v0 .. v5}, LG4/o;->f(JIJ)V

    .line 35
    .line 36
    .line 37
    iget-wide v1, p0, LG4/o;->g:J

    .line 38
    .line 39
    iget-wide v5, p0, LG4/o;->m:J

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-virtual/range {v0 .. v6}, LG4/o;->a(JIIJ)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public final d(LZ3/p;LG4/K$c;)V
    .locals 4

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
    iput-object v0, p0, LG4/o;->i:Ljava/lang/String;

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
    iput-object v0, p0, LG4/o;->j:LZ3/M;

    .line 22
    .line 23
    new-instance v1, LG4/o$a;

    .line 24
    .line 25
    iget-boolean v2, p0, LG4/o;->b:Z

    .line 26
    .line 27
    iget-boolean v3, p0, LG4/o;->c:Z

    .line 28
    .line 29
    invoke-direct {v1, v0, v2, v3}, LG4/o$a;-><init>(LZ3/M;ZZ)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, LG4/o;->k:LG4/o$a;

    .line 33
    .line 34
    iget-object p0, p0, LG4/o;->a:LG4/F;

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2}, LG4/F;->a(LZ3/p;LG4/K$c;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final e([BII)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-boolean v4, v0, LG4/o;->l:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    iget-object v4, v0, LG4/o;->k:LG4/o$a;

    .line 14
    .line 15
    iget-boolean v4, v4, LG4/o$a;->c:Z

    .line 16
    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v4, v0, LG4/o;->d:LG4/v;

    .line 20
    .line 21
    invoke-virtual {v4, v1, v2, v3}, LG4/v;->a([BII)V

    .line 22
    .line 23
    .line 24
    iget-object v4, v0, LG4/o;->e:LG4/v;

    .line 25
    .line 26
    invoke-virtual {v4, v1, v2, v3}, LG4/v;->a([BII)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v4, v0, LG4/o;->f:LG4/v;

    .line 30
    .line 31
    invoke-virtual {v4, v1, v2, v3}, LG4/v;->a([BII)V

    .line 32
    .line 33
    .line 34
    iget-object v0, v0, LG4/o;->k:LG4/o$a;

    .line 35
    .line 36
    iget-boolean v4, v0, LG4/o$a;->k:Z

    .line 37
    .line 38
    if-nez v4, :cond_2

    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_2
    sub-int/2addr v3, v2

    .line 43
    iget-object v4, v0, LG4/o$a;->g:[B

    .line 44
    .line 45
    array-length v5, v4

    .line 46
    iget v6, v0, LG4/o$a;->h:I

    .line 47
    .line 48
    add-int/2addr v6, v3

    .line 49
    const/4 v7, 0x2

    .line 50
    if-ge v5, v6, :cond_3

    .line 51
    .line 52
    mul-int/2addr v6, v7

    .line 53
    invoke-static {v4, v6}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iput-object v4, v0, LG4/o$a;->g:[B

    .line 58
    .line 59
    :cond_3
    iget-object v4, v0, LG4/o$a;->g:[B

    .line 60
    .line 61
    iget v5, v0, LG4/o$a;->h:I

    .line 62
    .line 63
    invoke-static {v1, v2, v4, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 64
    .line 65
    .line 66
    iget v1, v0, LG4/o$a;->h:I

    .line 67
    .line 68
    add-int/2addr v1, v3

    .line 69
    iput v1, v0, LG4/o$a;->h:I

    .line 70
    .line 71
    iget-object v2, v0, LG4/o$a;->g:[B

    .line 72
    .line 73
    iget-object v3, v0, LG4/o$a;->f:LD3/i;

    .line 74
    .line 75
    iput-object v2, v3, LD3/i;->a:[B

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    iput v2, v3, LD3/i;->c:I

    .line 79
    .line 80
    iput v2, v3, LD3/i;->d:I

    .line 81
    .line 82
    iput v1, v3, LD3/i;->b:I

    .line 83
    .line 84
    iput v2, v3, LD3/i;->e:I

    .line 85
    .line 86
    invoke-virtual {v3}, LD3/i;->a()V

    .line 87
    .line 88
    .line 89
    const/16 v1, 0x8

    .line 90
    .line 91
    invoke-virtual {v3, v1}, LD3/i;->b(I)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_4

    .line 96
    .line 97
    goto/16 :goto_4

    .line 98
    .line 99
    :cond_4
    invoke-virtual {v3}, LD3/i;->i()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v7}, LD3/i;->e(I)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    const/4 v4, 0x5

    .line 107
    invoke-virtual {v3, v4}, LD3/i;->j(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_5

    .line 115
    .line 116
    goto/16 :goto_4

    .line 117
    .line 118
    :cond_5
    invoke-virtual {v3}, LD3/i;->f()I

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_6

    .line 126
    .line 127
    goto/16 :goto_4

    .line 128
    .line 129
    :cond_6
    invoke-virtual {v3}, LD3/i;->f()I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    iget-boolean v6, v0, LG4/o$a;->c:Z

    .line 134
    .line 135
    const/4 v8, 0x1

    .line 136
    if-nez v6, :cond_7

    .line 137
    .line 138
    iput-boolean v2, v0, LG4/o$a;->k:Z

    .line 139
    .line 140
    iget-object v0, v0, LG4/o$a;->n:LG4/o$a$a;

    .line 141
    .line 142
    iput v5, v0, LG4/o$a$a;->e:I

    .line 143
    .line 144
    iput-boolean v8, v0, LG4/o$a$a;->b:Z

    .line 145
    .line 146
    return-void

    .line 147
    :cond_7
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-nez v6, :cond_8

    .line 152
    .line 153
    goto/16 :goto_4

    .line 154
    .line 155
    :cond_8
    invoke-virtual {v3}, LD3/i;->f()I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    iget-object v9, v0, LG4/o$a;->e:Landroid/util/SparseArray;

    .line 160
    .line 161
    invoke-virtual {v9, v6}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    if-gez v10, :cond_9

    .line 166
    .line 167
    iput-boolean v2, v0, LG4/o$a;->k:Z

    .line 168
    .line 169
    return-void

    .line 170
    :cond_9
    invoke-virtual {v9, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    check-cast v9, LD3/g$l;

    .line 175
    .line 176
    iget-object v10, v0, LG4/o$a;->d:Landroid/util/SparseArray;

    .line 177
    .line 178
    iget v11, v9, LD3/g$l;->a:I

    .line 179
    .line 180
    invoke-virtual {v10, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    check-cast v10, LD3/g$m;

    .line 185
    .line 186
    iget-boolean v11, v10, LD3/g$m;->j:Z

    .line 187
    .line 188
    if-eqz v11, :cond_b

    .line 189
    .line 190
    invoke-virtual {v3, v7}, LD3/i;->b(I)Z

    .line 191
    .line 192
    .line 193
    move-result v11

    .line 194
    if-nez v11, :cond_a

    .line 195
    .line 196
    goto/16 :goto_4

    .line 197
    .line 198
    :cond_a
    invoke-virtual {v3, v7}, LD3/i;->j(I)V

    .line 199
    .line 200
    .line 201
    :cond_b
    iget v7, v10, LD3/g$m;->l:I

    .line 202
    .line 203
    invoke-virtual {v3, v7}, LD3/i;->b(I)Z

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    if-nez v11, :cond_c

    .line 208
    .line 209
    goto/16 :goto_4

    .line 210
    .line 211
    :cond_c
    invoke-virtual {v3, v7}, LD3/i;->e(I)I

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    iget-boolean v11, v10, LD3/g$m;->k:Z

    .line 216
    .line 217
    if-nez v11, :cond_10

    .line 218
    .line 219
    invoke-virtual {v3, v8}, LD3/i;->b(I)Z

    .line 220
    .line 221
    .line 222
    move-result v11

    .line 223
    if-nez v11, :cond_d

    .line 224
    .line 225
    goto/16 :goto_4

    .line 226
    .line 227
    :cond_d
    invoke-virtual {v3}, LD3/i;->d()Z

    .line 228
    .line 229
    .line 230
    move-result v11

    .line 231
    if-eqz v11, :cond_f

    .line 232
    .line 233
    invoke-virtual {v3, v8}, LD3/i;->b(I)Z

    .line 234
    .line 235
    .line 236
    move-result v12

    .line 237
    if-nez v12, :cond_e

    .line 238
    .line 239
    goto/16 :goto_4

    .line 240
    .line 241
    :cond_e
    invoke-virtual {v3}, LD3/i;->d()Z

    .line 242
    .line 243
    .line 244
    move-result v12

    .line 245
    move v13, v8

    .line 246
    goto :goto_1

    .line 247
    :cond_f
    move v12, v2

    .line 248
    :goto_0
    move v13, v12

    .line 249
    goto :goto_1

    .line 250
    :cond_10
    move v11, v2

    .line 251
    move v12, v11

    .line 252
    goto :goto_0

    .line 253
    :goto_1
    iget v14, v0, LG4/o$a;->i:I

    .line 254
    .line 255
    if-ne v14, v4, :cond_11

    .line 256
    .line 257
    move v4, v8

    .line 258
    goto :goto_2

    .line 259
    :cond_11
    move v4, v2

    .line 260
    :goto_2
    if-eqz v4, :cond_13

    .line 261
    .line 262
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 263
    .line 264
    .line 265
    move-result v14

    .line 266
    if-nez v14, :cond_12

    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_12
    invoke-virtual {v3}, LD3/i;->f()I

    .line 270
    .line 271
    .line 272
    move-result v14

    .line 273
    goto :goto_3

    .line 274
    :cond_13
    move v14, v2

    .line 275
    :goto_3
    iget-boolean v9, v9, LD3/g$l;->b:Z

    .line 276
    .line 277
    iget v15, v10, LD3/g$m;->m:I

    .line 278
    .line 279
    if-nez v15, :cond_17

    .line 280
    .line 281
    iget v15, v10, LD3/g$m;->n:I

    .line 282
    .line 283
    invoke-virtual {v3, v15}, LD3/i;->b(I)Z

    .line 284
    .line 285
    .line 286
    move-result v16

    .line 287
    if-nez v16, :cond_14

    .line 288
    .line 289
    goto :goto_4

    .line 290
    :cond_14
    invoke-virtual {v3, v15}, LD3/i;->e(I)I

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    if-eqz v9, :cond_16

    .line 295
    .line 296
    if-nez v11, :cond_16

    .line 297
    .line 298
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    if-nez v9, :cond_15

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_15
    invoke-virtual {v3}, LD3/i;->g()I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    move v9, v2

    .line 310
    goto :goto_6

    .line 311
    :cond_16
    move v3, v2

    .line 312
    move v9, v3

    .line 313
    goto :goto_6

    .line 314
    :cond_17
    if-ne v15, v8, :cond_1b

    .line 315
    .line 316
    iget-boolean v15, v10, LD3/g$m;->o:Z

    .line 317
    .line 318
    if-nez v15, :cond_1b

    .line 319
    .line 320
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 321
    .line 322
    .line 323
    move-result v15

    .line 324
    if-nez v15, :cond_18

    .line 325
    .line 326
    goto :goto_4

    .line 327
    :cond_18
    invoke-virtual {v3}, LD3/i;->g()I

    .line 328
    .line 329
    .line 330
    move-result v15

    .line 331
    if-eqz v9, :cond_1a

    .line 332
    .line 333
    if-nez v11, :cond_1a

    .line 334
    .line 335
    invoke-virtual {v3}, LD3/i;->c()Z

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    if-nez v9, :cond_19

    .line 340
    .line 341
    :goto_4
    return-void

    .line 342
    :cond_19
    invoke-virtual {v3}, LD3/i;->g()I

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    move v9, v3

    .line 347
    move v3, v2

    .line 348
    move v2, v15

    .line 349
    move v15, v3

    .line 350
    goto :goto_6

    .line 351
    :cond_1a
    move v3, v2

    .line 352
    move v9, v3

    .line 353
    move v2, v15

    .line 354
    :goto_5
    move v15, v9

    .line 355
    goto :goto_6

    .line 356
    :cond_1b
    move v3, v2

    .line 357
    move v9, v3

    .line 358
    goto :goto_5

    .line 359
    :goto_6
    iget-object v8, v0, LG4/o$a;->n:LG4/o$a$a;

    .line 360
    .line 361
    iput-object v10, v8, LG4/o$a$a;->c:LD3/g$m;

    .line 362
    .line 363
    iput v1, v8, LG4/o$a$a;->d:I

    .line 364
    .line 365
    iput v5, v8, LG4/o$a$a;->e:I

    .line 366
    .line 367
    iput v7, v8, LG4/o$a$a;->f:I

    .line 368
    .line 369
    iput v6, v8, LG4/o$a$a;->g:I

    .line 370
    .line 371
    iput-boolean v11, v8, LG4/o$a$a;->h:Z

    .line 372
    .line 373
    iput-boolean v13, v8, LG4/o$a$a;->i:Z

    .line 374
    .line 375
    iput-boolean v12, v8, LG4/o$a$a;->j:Z

    .line 376
    .line 377
    iput-boolean v4, v8, LG4/o$a$a;->k:Z

    .line 378
    .line 379
    iput v14, v8, LG4/o$a$a;->l:I

    .line 380
    .line 381
    iput v15, v8, LG4/o$a$a;->m:I

    .line 382
    .line 383
    iput v3, v8, LG4/o$a$a;->n:I

    .line 384
    .line 385
    iput v2, v8, LG4/o$a$a;->o:I

    .line 386
    .line 387
    iput v9, v8, LG4/o$a$a;->p:I

    .line 388
    .line 389
    const/4 v1, 0x1

    .line 390
    iput-boolean v1, v8, LG4/o$a$a;->a:Z

    .line 391
    .line 392
    iput-boolean v1, v8, LG4/o$a$a;->b:Z

    .line 393
    .line 394
    const/4 v1, 0x0

    .line 395
    iput-boolean v1, v0, LG4/o$a;->k:Z

    .line 396
    .line 397
    return-void
.end method

.method public final f(JIJ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LG4/o;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LG4/o;->k:LG4/o$a;

    .line 6
    .line 7
    iget-boolean v0, v0, LG4/o$a;->c:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LG4/o;->d:LG4/v;

    .line 12
    .line 13
    invoke-virtual {v0, p3}, LG4/v;->d(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LG4/o;->e:LG4/v;

    .line 17
    .line 18
    invoke-virtual {v0, p3}, LG4/v;->d(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, LG4/o;->f:LG4/v;

    .line 22
    .line 23
    invoke-virtual {v0, p3}, LG4/v;->d(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LG4/o;->k:LG4/o$a;

    .line 27
    .line 28
    iget-boolean p0, p0, LG4/o;->n:Z

    .line 29
    .line 30
    iput p3, v0, LG4/o$a;->i:I

    .line 31
    .line 32
    iput-wide p4, v0, LG4/o$a;->l:J

    .line 33
    .line 34
    iput-wide p1, v0, LG4/o$a;->j:J

    .line 35
    .line 36
    iput-boolean p0, v0, LG4/o$a;->s:Z

    .line 37
    .line 38
    iget-boolean p0, v0, LG4/o$a;->b:Z

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    if-eq p3, p1, :cond_3

    .line 44
    .line 45
    :cond_2
    iget-boolean p0, v0, LG4/o$a;->c:Z

    .line 46
    .line 47
    if-eqz p0, :cond_4

    .line 48
    .line 49
    const/4 p0, 0x5

    .line 50
    if-eq p3, p0, :cond_3

    .line 51
    .line 52
    if-eq p3, p1, :cond_3

    .line 53
    .line 54
    const/4 p0, 0x2

    .line 55
    if-ne p3, p0, :cond_4

    .line 56
    .line 57
    :cond_3
    iget-object p0, v0, LG4/o$a;->m:LG4/o$a$a;

    .line 58
    .line 59
    iget-object p2, v0, LG4/o$a;->n:LG4/o$a$a;

    .line 60
    .line 61
    iput-object p2, v0, LG4/o$a;->m:LG4/o$a$a;

    .line 62
    .line 63
    iput-object p0, v0, LG4/o$a;->n:LG4/o$a$a;

    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    iput-boolean p2, p0, LG4/o$a$a;->b:Z

    .line 67
    .line 68
    iput-boolean p2, p0, LG4/o$a$a;->a:Z

    .line 69
    .line 70
    iput p2, v0, LG4/o$a;->h:I

    .line 71
    .line 72
    iput-boolean p1, v0, LG4/o$a;->k:Z

    .line 73
    .line 74
    :cond_4
    return-void
.end method

.method public final packetStarted(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LG4/o;->m:J

    .line 2
    .line 3
    iget-boolean p1, p0, LG4/o;->n:Z

    .line 4
    .line 5
    and-int/lit8 p2, p3, 0x2

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p2, 0x0

    .line 12
    :goto_0
    or-int/2addr p1, p2

    .line 13
    iput-boolean p1, p0, LG4/o;->n:Z

    .line 14
    .line 15
    return-void
.end method

.method public final seek()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LG4/o;->g:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LG4/o;->n:Z

    .line 7
    .line 8
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v1, p0, LG4/o;->m:J

    .line 14
    .line 15
    iget-object v1, p0, LG4/o;->h:[Z

    .line 16
    .line 17
    invoke-static {v1}, LD3/g;->a([Z)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LG4/o;->d:LG4/v;

    .line 21
    .line 22
    invoke-virtual {v1}, LG4/v;->c()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LG4/o;->e:LG4/v;

    .line 26
    .line 27
    invoke-virtual {v1}, LG4/v;->c()V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, LG4/o;->f:LG4/v;

    .line 31
    .line 32
    invoke-virtual {v1}, LG4/v;->c()V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LG4/o;->a:LG4/F;

    .line 36
    .line 37
    iget-object v1, v1, LG4/F;->c:LD3/j;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, LD3/j;->b(I)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, LG4/o;->k:LG4/o$a;

    .line 43
    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    iput-boolean v0, p0, LG4/o$a;->k:Z

    .line 47
    .line 48
    iput-boolean v0, p0, LG4/o$a;->o:Z

    .line 49
    .line 50
    iget-object p0, p0, LG4/o$a;->n:LG4/o$a$a;

    .line 51
    .line 52
    iput-boolean v0, p0, LG4/o$a$a;->b:Z

    .line 53
    .line 54
    iput-boolean v0, p0, LG4/o$a$a;->a:Z

    .line 55
    .line 56
    :cond_0
    return-void
.end method
