.class public final Lz0/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/y0;

.field public static final b:Lz0/y0;

.field public static final c:Lz0/y0;

.field public static final d:Lz0/y0;

.field public static final e:Lz0/y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz0/y0;

    .line 2
    .line 3
    const-string v1, "provider"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lz0/y0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lz0/v;->a:Lz0/y0;

    .line 9
    .line 10
    new-instance v0, Lz0/y0;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lz0/y0;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lz0/v;->b:Lz0/y0;

    .line 16
    .line 17
    new-instance v0, Lz0/y0;

    .line 18
    .line 19
    const-string v1, "compositionLocalMap"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Lz0/y0;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lz0/v;->c:Lz0/y0;

    .line 25
    .line 26
    new-instance v0, Lz0/y0;

    .line 27
    .line 28
    const-string v1, "providers"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Lz0/y0;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lz0/v;->d:Lz0/y0;

    .line 34
    .line 35
    new-instance v0, Lz0/y0;

    .line 36
    .line 37
    const-string v1, "reference"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Lz0/y0;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lz0/v;->e:Lz0/y0;

    .line 43
    .line 44
    return-void
.end method

.method public static final a(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lz0/m;

    .line 2
    .line 3
    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    .line 4
    .line 5
    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    .line 6
    .line 7
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Lz0/m;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw v0
.end method

.method public static final b(Ljava/lang/String;)Ljava/lang/Void;
    .locals 3

    .line 1
    new-instance v0, Lz0/m;

    .line 2
    .line 3
    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    .line 4
    .line 5
    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    .line 6
    .line 7
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Lz0/m;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw v0
.end method

.method public static final c(Lz0/L;Lz0/p0;Lz0/o1;Lz0/c;)Lz0/o0;
    .locals 38
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/L;",
            "Lz0/p0;",
            "Lz0/o1;",
            "Lz0/c<",
            "*>;)",
            "Lz0/o0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    new-instance v5, Lz0/l1;

    .line 11
    .line 12
    invoke-direct {v5}, Lz0/l1;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v6, v2, Lz0/o1;->e:Ljava/util/HashMap;

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    invoke-virtual {v5}, Lz0/l1;->e()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v6, v2, Lz0/o1;->f:LF/B;

    .line 23
    .line 24
    if-eqz v6, :cond_1

    .line 25
    .line 26
    new-instance v6, LF/B;

    .line 27
    .line 28
    invoke-direct {v6}, LF/B;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v6, v5, Lz0/l1;->l:LF/B;

    .line 32
    .line 33
    :cond_1
    iget v6, v2, Lz0/o1;->t:I

    .line 34
    .line 35
    if-eqz v3, :cond_7

    .line 36
    .line 37
    invoke-virtual {v2, v6}, Lz0/o1;->F(I)I

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    if-lez v8, :cond_7

    .line 42
    .line 43
    iget v8, v2, Lz0/o1;->v:I

    .line 44
    .line 45
    :goto_0
    if-lez v8, :cond_2

    .line 46
    .line 47
    invoke-virtual {v2, v8}, Lz0/o1;->y(I)Z

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    if-nez v9, :cond_2

    .line 52
    .line 53
    iget-object v9, v2, Lz0/o1;->b:[I

    .line 54
    .line 55
    invoke-virtual {v2, v8, v9}, Lz0/o1;->G(I[I)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    if-ltz v8, :cond_7

    .line 61
    .line 62
    invoke-virtual {v2, v8}, Lz0/o1;->y(I)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    if-eqz v9, :cond_7

    .line 67
    .line 68
    invoke-virtual {v2, v8}, Lz0/o1;->E(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    add-int/lit8 v10, v8, 0x1

    .line 73
    .line 74
    invoke-virtual {v2, v8}, Lz0/o1;->u(I)I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    add-int/2addr v11, v8

    .line 79
    const/4 v8, 0x0

    .line 80
    :goto_1
    if-ge v10, v11, :cond_5

    .line 81
    .line 82
    invoke-virtual {v2, v10}, Lz0/o1;->u(I)I

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    add-int/2addr v12, v10

    .line 87
    if-le v12, v6, :cond_3

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_3
    invoke-virtual {v2, v10}, Lz0/o1;->y(I)Z

    .line 91
    .line 92
    .line 93
    move-result v13

    .line 94
    if-eqz v13, :cond_4

    .line 95
    .line 96
    move v10, v4

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    invoke-virtual {v2, v10}, Lz0/o1;->F(I)I

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    :goto_2
    add-int/2addr v8, v10

    .line 103
    move v10, v12

    .line 104
    goto :goto_1

    .line 105
    :cond_5
    :goto_3
    invoke-virtual {v2, v6}, Lz0/o1;->y(I)Z

    .line 106
    .line 107
    .line 108
    move-result v10

    .line 109
    if-eqz v10, :cond_6

    .line 110
    .line 111
    move v6, v4

    .line 112
    goto :goto_4

    .line 113
    :cond_6
    invoke-virtual {v2, v6}, Lz0/o1;->F(I)I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    :goto_4
    invoke-interface {v3, v9}, Lz0/c;->j(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v3, v8, v6}, Lz0/c;->d(II)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v3}, Lz0/c;->l()V

    .line 124
    .line 125
    .line 126
    :cond_7
    iget-object v3, v1, Lz0/p0;->e:Lz0/a;

    .line 127
    .line 128
    invoke-virtual {v3}, Lz0/a;->a()Z

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    if-eqz v6, :cond_18

    .line 133
    .line 134
    const-string v6, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"

    .line 135
    .line 136
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    move-object v6, v0

    .line 140
    check-cast v6, Lz0/A;

    .line 141
    .line 142
    iget-object v8, v6, Lz0/A;->H:LF/K;

    .line 143
    .line 144
    iget v8, v8, LF/V;->e:I

    .line 145
    .line 146
    if-lez v8, :cond_17

    .line 147
    .line 148
    new-instance v8, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    iget-object v6, v6, Lz0/A;->H:LF/K;

    .line 154
    .line 155
    iget-object v9, v6, LF/V;->a:[J

    .line 156
    .line 157
    array-length v10, v9

    .line 158
    add-int/lit8 v10, v10, -0x2

    .line 159
    .line 160
    if-ltz v10, :cond_15

    .line 161
    .line 162
    const/4 v11, 0x0

    .line 163
    :goto_5
    aget-wide v12, v9, v11

    .line 164
    .line 165
    not-long v14, v12

    .line 166
    const/16 v16, 0x7

    .line 167
    .line 168
    shl-long v14, v14, v16

    .line 169
    .line 170
    and-long/2addr v14, v12

    .line 171
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    and-long v14, v14, v17

    .line 177
    .line 178
    cmp-long v14, v14, v17

    .line 179
    .line 180
    if-eqz v14, :cond_14

    .line 181
    .line 182
    sub-int v14, v11, v10

    .line 183
    .line 184
    not-int v14, v14

    .line 185
    ushr-int/lit8 v14, v14, 0x1f

    .line 186
    .line 187
    const/16 v15, 0x8

    .line 188
    .line 189
    rsub-int/lit8 v14, v14, 0x8

    .line 190
    .line 191
    move/from16 v19, v4

    .line 192
    .line 193
    const/4 v4, 0x0

    .line 194
    :goto_6
    if-ge v4, v14, :cond_13

    .line 195
    .line 196
    const-wide/16 v20, 0xff

    .line 197
    .line 198
    and-long v22, v12, v20

    .line 199
    .line 200
    const-wide/16 v24, 0x80

    .line 201
    .line 202
    cmp-long v22, v22, v24

    .line 203
    .line 204
    if-gez v22, :cond_12

    .line 205
    .line 206
    shl-int/lit8 v22, v11, 0x3

    .line 207
    .line 208
    add-int v7, v22, v4

    .line 209
    .line 210
    move/from16 p3, v15

    .line 211
    .line 212
    iget-object v15, v6, LF/V;->b:[Ljava/lang/Object;

    .line 213
    .line 214
    aget-object v15, v15, v7

    .line 215
    .line 216
    move/from16 v22, v4

    .line 217
    .line 218
    iget-object v4, v6, LF/V;->c:[Ljava/lang/Object;

    .line 219
    .line 220
    aget-object v4, v4, v7

    .line 221
    .line 222
    move-object/from16 v26, v9

    .line 223
    .line 224
    const-string v9, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap"

    .line 225
    .line 226
    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    instance-of v9, v4, LF/L;

    .line 230
    .line 231
    if-eqz v9, :cond_f

    .line 232
    .line 233
    const-string v9, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"

    .line 234
    .line 235
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    check-cast v4, LF/L;

    .line 239
    .line 240
    iget-object v9, v4, LF/X;->b:[Ljava/lang/Object;

    .line 241
    .line 242
    move-object/from16 v27, v9

    .line 243
    .line 244
    iget-object v9, v4, LF/X;->a:[J

    .line 245
    .line 246
    move-wide/from16 v28, v12

    .line 247
    .line 248
    array-length v12, v9

    .line 249
    add-int/lit8 v12, v12, -0x2

    .line 250
    .line 251
    if-ltz v12, :cond_d

    .line 252
    .line 253
    const/4 v13, 0x0

    .line 254
    :goto_7
    aget-wide v0, v9, v13

    .line 255
    .line 256
    move-object/from16 v31, v9

    .line 257
    .line 258
    move/from16 v30, v10

    .line 259
    .line 260
    not-long v9, v0

    .line 261
    shl-long v9, v9, v16

    .line 262
    .line 263
    and-long/2addr v9, v0

    .line 264
    and-long v9, v9, v17

    .line 265
    .line 266
    cmp-long v9, v9, v17

    .line 267
    .line 268
    if-eqz v9, :cond_c

    .line 269
    .line 270
    sub-int v9, v13, v12

    .line 271
    .line 272
    not-int v9, v9

    .line 273
    ushr-int/lit8 v9, v9, 0x1f

    .line 274
    .line 275
    rsub-int/lit8 v9, v9, 0x8

    .line 276
    .line 277
    const/4 v10, 0x0

    .line 278
    :goto_8
    if-ge v10, v9, :cond_b

    .line 279
    .line 280
    and-long v32, v0, v20

    .line 281
    .line 282
    cmp-long v32, v32, v24

    .line 283
    .line 284
    if-gez v32, :cond_9

    .line 285
    .line 286
    shl-int/lit8 v32, v13, 0x3

    .line 287
    .line 288
    move-wide/from16 v33, v0

    .line 289
    .line 290
    add-int v0, v32, v10

    .line 291
    .line 292
    aget-object v1, v27, v0

    .line 293
    .line 294
    move/from16 v32, v10

    .line 295
    .line 296
    move-object v10, v15

    .line 297
    check-cast v10, Lz0/S0;

    .line 298
    .line 299
    move-object/from16 v35, v15

    .line 300
    .line 301
    iget-object v15, v10, Lz0/S0;->c:Lz0/a;

    .line 302
    .line 303
    move-object/from16 v36, v5

    .line 304
    .line 305
    if-eqz v15, :cond_8

    .line 306
    .line 307
    invoke-virtual {v2, v3}, Lz0/o1;->c(Lz0/a;)I

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    move/from16 v37, v11

    .line 312
    .line 313
    iget-object v11, v2, Lz0/o1;->b:[I

    .line 314
    .line 315
    invoke-static {v5, v11}, Lz0/n1;->a(I[I)I

    .line 316
    .line 317
    .line 318
    move-result v11

    .line 319
    add-int/2addr v11, v5

    .line 320
    iget v15, v15, Lz0/a;->a:I

    .line 321
    .line 322
    if-gt v5, v15, :cond_a

    .line 323
    .line 324
    if-ge v15, v11, :cond_a

    .line 325
    .line 326
    new-instance v5, Lkotlin/Pair;

    .line 327
    .line 328
    invoke-direct {v5, v10, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    invoke-virtual {v4, v0}, LF/L;->m(I)V

    .line 335
    .line 336
    .line 337
    goto :goto_9

    .line 338
    :cond_8
    move/from16 v37, v11

    .line 339
    .line 340
    goto :goto_9

    .line 341
    :cond_9
    move-wide/from16 v33, v0

    .line 342
    .line 343
    move-object/from16 v36, v5

    .line 344
    .line 345
    move/from16 v32, v10

    .line 346
    .line 347
    move/from16 v37, v11

    .line 348
    .line 349
    move-object/from16 v35, v15

    .line 350
    .line 351
    :cond_a
    :goto_9
    shr-long v0, v33, p3

    .line 352
    .line 353
    add-int/lit8 v10, v32, 0x1

    .line 354
    .line 355
    move-object/from16 v15, v35

    .line 356
    .line 357
    move-object/from16 v5, v36

    .line 358
    .line 359
    move/from16 v11, v37

    .line 360
    .line 361
    goto :goto_8

    .line 362
    :cond_b
    move/from16 v0, p3

    .line 363
    .line 364
    move-object/from16 v36, v5

    .line 365
    .line 366
    move/from16 v37, v11

    .line 367
    .line 368
    move-object/from16 v35, v15

    .line 369
    .line 370
    if-ne v9, v0, :cond_e

    .line 371
    .line 372
    goto :goto_a

    .line 373
    :cond_c
    move-object/from16 v36, v5

    .line 374
    .line 375
    move/from16 v37, v11

    .line 376
    .line 377
    move-object/from16 v35, v15

    .line 378
    .line 379
    :goto_a
    if-eq v13, v12, :cond_e

    .line 380
    .line 381
    add-int/lit8 v13, v13, 0x1

    .line 382
    .line 383
    move/from16 v10, v30

    .line 384
    .line 385
    move-object/from16 v9, v31

    .line 386
    .line 387
    move-object/from16 v15, v35

    .line 388
    .line 389
    move-object/from16 v5, v36

    .line 390
    .line 391
    move/from16 v11, v37

    .line 392
    .line 393
    const/16 p3, 0x8

    .line 394
    .line 395
    goto/16 :goto_7

    .line 396
    .line 397
    :cond_d
    move-object/from16 v36, v5

    .line 398
    .line 399
    move/from16 v30, v10

    .line 400
    .line 401
    move/from16 v37, v11

    .line 402
    .line 403
    :cond_e
    invoke-virtual {v4}, LF/X;->b()Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    goto :goto_b

    .line 408
    :cond_f
    move-object/from16 v36, v5

    .line 409
    .line 410
    move/from16 v30, v10

    .line 411
    .line 412
    move/from16 v37, v11

    .line 413
    .line 414
    move-wide/from16 v28, v12

    .line 415
    .line 416
    move-object/from16 v35, v15

    .line 417
    .line 418
    const-string v0, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap"

    .line 419
    .line 420
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    move-object/from16 v15, v35

    .line 424
    .line 425
    check-cast v15, Lz0/S0;

    .line 426
    .line 427
    iget-object v0, v15, Lz0/S0;->c:Lz0/a;

    .line 428
    .line 429
    if-eqz v0, :cond_10

    .line 430
    .line 431
    invoke-virtual {v2, v3}, Lz0/o1;->c(Lz0/a;)I

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    iget-object v5, v2, Lz0/o1;->b:[I

    .line 436
    .line 437
    invoke-static {v1, v5}, Lz0/n1;->a(I[I)I

    .line 438
    .line 439
    .line 440
    move-result v5

    .line 441
    add-int/2addr v5, v1

    .line 442
    iget v0, v0, Lz0/a;->a:I

    .line 443
    .line 444
    if-gt v1, v0, :cond_10

    .line 445
    .line 446
    if-ge v0, v5, :cond_10

    .line 447
    .line 448
    new-instance v0, Lkotlin/Pair;

    .line 449
    .line 450
    invoke-direct {v0, v15, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move/from16 v0, v19

    .line 457
    .line 458
    goto :goto_b

    .line 459
    :cond_10
    const/4 v0, 0x0

    .line 460
    :goto_b
    if-eqz v0, :cond_11

    .line 461
    .line 462
    invoke-virtual {v6, v7}, LF/K;->l(I)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    :cond_11
    const/16 v0, 0x8

    .line 466
    .line 467
    goto :goto_c

    .line 468
    :cond_12
    move/from16 v22, v4

    .line 469
    .line 470
    move-object/from16 v36, v5

    .line 471
    .line 472
    move-object/from16 v26, v9

    .line 473
    .line 474
    move/from16 v30, v10

    .line 475
    .line 476
    move/from16 v37, v11

    .line 477
    .line 478
    move-wide/from16 v28, v12

    .line 479
    .line 480
    move v0, v15

    .line 481
    :goto_c
    shr-long v12, v28, v0

    .line 482
    .line 483
    add-int/lit8 v4, v22, 0x1

    .line 484
    .line 485
    move-object/from16 v1, p1

    .line 486
    .line 487
    move v15, v0

    .line 488
    move-object/from16 v9, v26

    .line 489
    .line 490
    move/from16 v10, v30

    .line 491
    .line 492
    move-object/from16 v5, v36

    .line 493
    .line 494
    move/from16 v11, v37

    .line 495
    .line 496
    move-object/from16 v0, p0

    .line 497
    .line 498
    goto/16 :goto_6

    .line 499
    .line 500
    :cond_13
    move-object/from16 v36, v5

    .line 501
    .line 502
    move-object/from16 v26, v9

    .line 503
    .line 504
    move/from16 v30, v10

    .line 505
    .line 506
    move/from16 v37, v11

    .line 507
    .line 508
    move v0, v15

    .line 509
    if-ne v14, v0, :cond_16

    .line 510
    .line 511
    move/from16 v10, v30

    .line 512
    .line 513
    move/from16 v7, v37

    .line 514
    .line 515
    goto :goto_d

    .line 516
    :cond_14
    move/from16 v19, v4

    .line 517
    .line 518
    move-object/from16 v36, v5

    .line 519
    .line 520
    move-object/from16 v26, v9

    .line 521
    .line 522
    move v7, v11

    .line 523
    :goto_d
    if-eq v7, v10, :cond_16

    .line 524
    .line 525
    add-int/lit8 v11, v7, 0x1

    .line 526
    .line 527
    move-object/from16 v0, p0

    .line 528
    .line 529
    move-object/from16 v1, p1

    .line 530
    .line 531
    move/from16 v4, v19

    .line 532
    .line 533
    move-object/from16 v9, v26

    .line 534
    .line 535
    move-object/from16 v5, v36

    .line 536
    .line 537
    goto/16 :goto_5

    .line 538
    .line 539
    :cond_15
    move/from16 v19, v4

    .line 540
    .line 541
    move-object/from16 v36, v5

    .line 542
    .line 543
    :cond_16
    :goto_e
    move-object/from16 v1, p1

    .line 544
    .line 545
    goto :goto_f

    .line 546
    :cond_17
    move/from16 v19, v4

    .line 547
    .line 548
    move-object/from16 v36, v5

    .line 549
    .line 550
    sget-object v8, Lbi/x;->a:Lbi/x;

    .line 551
    .line 552
    goto :goto_e

    .line 553
    :goto_f
    iget-object v0, v1, Lz0/p0;->f:Ljava/lang/Object;

    .line 554
    .line 555
    check-cast v0, Ljava/util/Collection;

    .line 556
    .line 557
    check-cast v8, Ljava/lang/Iterable;

    .line 558
    .line 559
    invoke-static {v8, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    iput-object v0, v1, Lz0/p0;->f:Ljava/lang/Object;

    .line 564
    .line 565
    goto :goto_10

    .line 566
    :cond_18
    move/from16 v19, v4

    .line 567
    .line 568
    move-object/from16 v36, v5

    .line 569
    .line 570
    :goto_10
    invoke-virtual/range {v36 .. v36}, Lz0/l1;->g()Lz0/o1;

    .line 571
    .line 572
    .line 573
    move-result-object v3

    .line 574
    :try_start_0
    invoke-virtual {v3}, Lz0/o1;->d()V

    .line 575
    .line 576
    .line 577
    iget-object v0, v1, Lz0/p0;->a:Lz0/n0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 578
    .line 579
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 580
    .line 581
    const v5, 0x78cc281

    .line 582
    .line 583
    .line 584
    const/4 v6, 0x0

    .line 585
    :try_start_1
    invoke-virtual {v3, v5, v0, v4, v6}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 586
    .line 587
    .line 588
    invoke-static {v3}, Lz0/o1;->z(Lz0/o1;)V

    .line 589
    .line 590
    .line 591
    iget-object v0, v1, Lz0/p0;->b:Ljava/lang/Object;

    .line 592
    .line 593
    invoke-virtual {v3, v0}, Lz0/o1;->U(Ljava/lang/Object;)V

    .line 594
    .line 595
    .line 596
    iget-object v0, v1, Lz0/p0;->e:Lz0/a;

    .line 597
    .line 598
    invoke-virtual {v2, v0, v3}, Lz0/o1;->D(Lz0/a;Lz0/o1;)Ljava/util/List;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    invoke-virtual {v3}, Lz0/o1;->N()I

    .line 603
    .line 604
    .line 605
    invoke-virtual {v3}, Lz0/o1;->j()V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v3}, Lz0/o1;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 609
    .line 610
    .line 611
    move/from16 v2, v19

    .line 612
    .line 613
    invoke-virtual {v3, v2}, Lz0/o1;->e(Z)V

    .line 614
    .line 615
    .line 616
    new-instance v2, Lz0/o0;

    .line 617
    .line 618
    move-object/from16 v3, v36

    .line 619
    .line 620
    invoke-direct {v2, v3}, Lz0/o0;-><init>(Lz0/l1;)V

    .line 621
    .line 622
    .line 623
    move-object v5, v0

    .line 624
    check-cast v5, Ljava/util/Collection;

    .line 625
    .line 626
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 627
    .line 628
    .line 629
    move-result v6

    .line 630
    if-nez v6, :cond_1c

    .line 631
    .line 632
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 633
    .line 634
    .line 635
    move-result v5

    .line 636
    const/4 v6, 0x0

    .line 637
    :goto_11
    if-ge v6, v5, :cond_1c

    .line 638
    .line 639
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v7

    .line 643
    check-cast v7, Lz0/a;

    .line 644
    .line 645
    invoke-virtual {v3, v7}, Lz0/l1;->q(Lz0/a;)Z

    .line 646
    .line 647
    .line 648
    move-result v8

    .line 649
    if-eqz v8, :cond_1b

    .line 650
    .line 651
    invoke-virtual {v3, v7}, Lz0/l1;->d(Lz0/a;)I

    .line 652
    .line 653
    .line 654
    move-result v7

    .line 655
    iget-object v8, v3, Lz0/l1;->a:[I

    .line 656
    .line 657
    invoke-static {v7, v8}, Lz0/n1;->c(I[I)I

    .line 658
    .line 659
    .line 660
    move-result v8

    .line 661
    const/16 v19, 0x1

    .line 662
    .line 663
    add-int/lit8 v7, v7, 0x1

    .line 664
    .line 665
    iget v9, v3, Lz0/l1;->b:I

    .line 666
    .line 667
    if-ge v7, v9, :cond_19

    .line 668
    .line 669
    iget-object v9, v3, Lz0/l1;->a:[I

    .line 670
    .line 671
    mul-int/lit8 v7, v7, 0x5

    .line 672
    .line 673
    add-int/lit8 v7, v7, 0x4

    .line 674
    .line 675
    aget v7, v9, v7

    .line 676
    .line 677
    goto :goto_12

    .line 678
    :cond_19
    iget-object v7, v3, Lz0/l1;->c:[Ljava/lang/Object;

    .line 679
    .line 680
    array-length v7, v7

    .line 681
    :goto_12
    sub-int/2addr v7, v8

    .line 682
    if-lez v7, :cond_1a

    .line 683
    .line 684
    iget-object v7, v3, Lz0/l1;->c:[Ljava/lang/Object;

    .line 685
    .line 686
    aget-object v7, v7, v8

    .line 687
    .line 688
    goto :goto_13

    .line 689
    :cond_1a
    move-object v7, v4

    .line 690
    :goto_13
    instance-of v7, v7, Lz0/S0;

    .line 691
    .line 692
    if-eqz v7, :cond_1b

    .line 693
    .line 694
    const/4 v4, 0x1

    .line 695
    goto :goto_14

    .line 696
    :cond_1b
    const/16 v19, 0x1

    .line 697
    .line 698
    add-int/lit8 v6, v6, 0x1

    .line 699
    .line 700
    goto :goto_11

    .line 701
    :cond_1c
    const/4 v4, 0x0

    .line 702
    :goto_14
    if-eqz v4, :cond_1d

    .line 703
    .line 704
    new-instance v4, Lz0/v$a;

    .line 705
    .line 706
    move-object/from16 v5, p0

    .line 707
    .line 708
    invoke-direct {v4, v5, v1}, Lz0/v$a;-><init>(Lz0/L;Lz0/p0;)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v3}, Lz0/l1;->g()Lz0/o1;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    :try_start_2
    invoke-static {v1, v0, v4}, Lz0/S0$a;->a(Lz0/o1;Ljava/util/List;Lz0/T0;)V

    .line 716
    .line 717
    .line 718
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 719
    .line 720
    const/4 v0, 0x1

    .line 721
    invoke-virtual {v1, v0}, Lz0/o1;->e(Z)V

    .line 722
    .line 723
    .line 724
    return-object v2

    .line 725
    :catchall_0
    move-exception v0

    .line 726
    const/4 v6, 0x0

    .line 727
    invoke-virtual {v1, v6}, Lz0/o1;->e(Z)V

    .line 728
    .line 729
    .line 730
    throw v0

    .line 731
    :cond_1d
    return-object v2

    .line 732
    :catchall_1
    move-exception v0

    .line 733
    const/4 v6, 0x0

    .line 734
    invoke-virtual {v3, v6}, Lz0/o1;->e(Z)V

    .line 735
    .line 736
    .line 737
    throw v0
.end method
