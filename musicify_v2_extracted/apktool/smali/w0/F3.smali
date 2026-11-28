.class public final synthetic Lw0/F3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LS/t1;

.field public final synthetic b:Loi/p;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Loi/p;

.field public final synthetic e:I

.field public final synthetic f:Loi/p;

.field public final synthetic g:Lw0/L3;

.field public final synthetic h:Loi/p;


# direct methods
.method public synthetic constructor <init>(LS/t1;Loi/p;Loi/p;Loi/p;ILoi/p;Lw0/L3;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/F3;->a:LS/t1;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/F3;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/F3;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/F3;->d:Loi/p;

    .line 11
    .line 12
    iput p5, p0, Lw0/F3;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lw0/F3;->f:Loi/p;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/F3;->g:Lw0/L3;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/F3;->h:Loi/p;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    check-cast v6, Lm1/N0;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, LO1/a;

    .line 10
    .line 11
    iget-wide v2, v1, LO1/a;->a:J

    .line 12
    .line 13
    invoke-static {v2, v3}, LO1/a;->h(J)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    iget-wide v2, v1, LO1/a;->a:J

    .line 18
    .line 19
    invoke-static {v2, v3}, LO1/a;->g(J)I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    const/4 v12, 0x0

    .line 24
    const/4 v13, 0x0

    .line 25
    iget-wide v8, v1, LO1/a;->a:J

    .line 26
    .line 27
    const/4 v10, 0x0

    .line 28
    const/4 v11, 0x0

    .line 29
    const/16 v14, 0xa

    .line 30
    .line 31
    invoke-static/range {v8 .. v14}, LO1/a;->a(JIIIII)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    invoke-interface {v6}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iget-object v5, v0, Lw0/F3;->a:LS/t1;

    .line 40
    .line 41
    invoke-interface {v5, v6, v3}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-interface {v6}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    invoke-interface {v5, v6, v8}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    invoke-interface {v5, v6}, LS/t1;->a(LO1/c;)I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    sget-object v10, Lw0/Q3;->TopBar:Lw0/Q3;

    .line 58
    .line 59
    iget-object v11, v0, Lw0/F3;->b:Loi/p;

    .line 60
    .line 61
    invoke-interface {v6, v10, v11}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-static {v10}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    check-cast v10, Lm1/Z;

    .line 70
    .line 71
    invoke-interface {v10, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    sget-object v11, Lw0/Q3;->Snackbar:Lw0/Q3;

    .line 76
    .line 77
    iget-object v12, v0, Lw0/F3;->c:Loi/p;

    .line 78
    .line 79
    invoke-interface {v6, v11, v12}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    invoke-static {v11}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    check-cast v11, Lm1/Z;

    .line 88
    .line 89
    neg-int v12, v3

    .line 90
    sub-int/2addr v12, v8

    .line 91
    neg-int v9, v9

    .line 92
    invoke-static {v12, v9, v1, v2}, LO1/b;->i(IIJ)J

    .line 93
    .line 94
    .line 95
    move-result-wide v13

    .line 96
    invoke-interface {v11, v13, v14}, Lm1/Z;->z(J)Lm1/y0;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    sget-object v13, Lw0/Q3;->Fab:Lw0/Q3;

    .line 101
    .line 102
    iget-object v14, v0, Lw0/F3;->d:Loi/p;

    .line 103
    .line 104
    invoke-interface {v6, v13, v14}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    invoke-static {v13}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v13

    .line 112
    check-cast v13, Lm1/Z;

    .line 113
    .line 114
    invoke-static {v12, v9, v1, v2}, LO1/b;->i(IIJ)J

    .line 115
    .line 116
    .line 117
    move-result-wide v14

    .line 118
    invoke-interface {v13, v14, v15}, Lm1/Z;->z(J)Lm1/y0;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    iget v12, v9, Lm1/y0;->a:I

    .line 123
    .line 124
    sget v13, Lw0/P3;->a:F

    .line 125
    .line 126
    iget v14, v0, Lw0/F3;->e:I

    .line 127
    .line 128
    const/16 v16, 0x0

    .line 129
    .line 130
    if-nez v12, :cond_0

    .line 131
    .line 132
    iget v15, v9, Lm1/y0;->b:I

    .line 133
    .line 134
    if-nez v15, :cond_0

    .line 135
    .line 136
    move/from16 v17, v4

    .line 137
    .line 138
    move-object/from16 v4, v16

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_0
    iget v15, v9, Lm1/y0;->b:I

    .line 142
    .line 143
    if-nez v14, :cond_2

    .line 144
    .line 145
    move/from16 p2, v3

    .line 146
    .line 147
    invoke-interface {v6}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    move/from16 v17, v4

    .line 152
    .line 153
    sget-object v4, LO1/n;->Ltr:LO1/n;

    .line 154
    .line 155
    if-ne v3, v4, :cond_1

    .line 156
    .line 157
    invoke-interface {v6, v13}, LO1/c;->x0(F)I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    :goto_0
    add-int v3, v3, p2

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_1
    invoke-interface {v6, v13}, LO1/c;->x0(F)I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    :goto_1
    sub-int v4, v17, v3

    .line 169
    .line 170
    sub-int/2addr v4, v12

    .line 171
    sub-int v3, v4, v8

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_2
    move/from16 p2, v3

    .line 175
    .line 176
    move/from16 v17, v4

    .line 177
    .line 178
    const/4 v3, 0x2

    .line 179
    if-ne v14, v3, :cond_3

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_3
    const/4 v4, 0x3

    .line 183
    if-ne v14, v4, :cond_5

    .line 184
    .line 185
    :goto_2
    invoke-interface {v6}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    sget-object v4, LO1/n;->Ltr:LO1/n;

    .line 190
    .line 191
    if-ne v3, v4, :cond_4

    .line 192
    .line 193
    invoke-interface {v6, v13}, LO1/c;->x0(F)I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    goto :goto_1

    .line 198
    :cond_4
    invoke-interface {v6, v13}, LO1/c;->x0(F)I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    goto :goto_0

    .line 203
    :cond_5
    sub-int v4, v17, v12

    .line 204
    .line 205
    add-int v4, v4, p2

    .line 206
    .line 207
    sub-int/2addr v4, v8

    .line 208
    div-int/lit8 v3, v4, 0x2

    .line 209
    .line 210
    :goto_3
    new-instance v4, Lw0/D1;

    .line 211
    .line 212
    invoke-direct {v4, v3, v15}, Lw0/D1;-><init>(II)V

    .line 213
    .line 214
    .line 215
    :goto_4
    sget-object v3, Lw0/Q3;->BottomBar:Lw0/Q3;

    .line 216
    .line 217
    iget-object v8, v0, Lw0/F3;->f:Loi/p;

    .line 218
    .line 219
    invoke-interface {v6, v3, v8}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    check-cast v3, Lm1/Z;

    .line 228
    .line 229
    invoke-interface {v3, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    iget v8, v3, Lm1/y0;->a:I

    .line 234
    .line 235
    if-nez v8, :cond_6

    .line 236
    .line 237
    iget v8, v3, Lm1/y0;->b:I

    .line 238
    .line 239
    if-nez v8, :cond_6

    .line 240
    .line 241
    const/4 v8, 0x1

    .line 242
    goto :goto_5

    .line 243
    :cond_6
    const/4 v8, 0x0

    .line 244
    :goto_5
    if-eqz v4, :cond_9

    .line 245
    .line 246
    iget v15, v4, Lw0/D1;->b:I

    .line 247
    .line 248
    if-nez v8, :cond_8

    .line 249
    .line 250
    const/4 v12, 0x3

    .line 251
    if-ne v14, v12, :cond_7

    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_7
    iget v12, v3, Lm1/y0;->b:I

    .line 255
    .line 256
    add-int/2addr v12, v15

    .line 257
    invoke-interface {v6, v13}, LO1/c;->x0(F)I

    .line 258
    .line 259
    .line 260
    move-result v13

    .line 261
    :goto_6
    add-int/2addr v13, v12

    .line 262
    goto :goto_8

    .line 263
    :cond_8
    :goto_7
    invoke-interface {v6, v13}, LO1/c;->x0(F)I

    .line 264
    .line 265
    .line 266
    move-result v12

    .line 267
    add-int/2addr v12, v15

    .line 268
    invoke-interface {v5, v6}, LS/t1;->a(LO1/c;)I

    .line 269
    .line 270
    .line 271
    move-result v13

    .line 272
    goto :goto_6

    .line 273
    :goto_8
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object v12

    .line 277
    goto :goto_9

    .line 278
    :cond_9
    move-object/from16 v12, v16

    .line 279
    .line 280
    :goto_9
    iget v13, v11, Lm1/y0;->b:I

    .line 281
    .line 282
    if-eqz v13, :cond_d

    .line 283
    .line 284
    if-eqz v12, :cond_a

    .line 285
    .line 286
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 287
    .line 288
    .line 289
    move-result v14

    .line 290
    goto :goto_a

    .line 291
    :cond_a
    iget v14, v3, Lm1/y0;->b:I

    .line 292
    .line 293
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v14

    .line 297
    if-nez v8, :cond_b

    .line 298
    .line 299
    move-object/from16 v16, v14

    .line 300
    .line 301
    :cond_b
    if-eqz v16, :cond_c

    .line 302
    .line 303
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 304
    .line 305
    .line 306
    move-result v14

    .line 307
    goto :goto_a

    .line 308
    :cond_c
    invoke-interface {v5, v6}, LS/t1;->a(LO1/c;)I

    .line 309
    .line 310
    .line 311
    move-result v14

    .line 312
    :goto_a
    add-int/2addr v13, v14

    .line 313
    goto :goto_b

    .line 314
    :cond_d
    const/4 v13, 0x0

    .line 315
    :goto_b
    new-instance v14, LS/m0;

    .line 316
    .line 317
    invoke-direct {v14, v5, v6}, LS/m0;-><init>(LS/t1;LO1/c;)V

    .line 318
    .line 319
    .line 320
    iget v15, v10, Lm1/y0;->a:I

    .line 321
    .line 322
    if-nez v15, :cond_e

    .line 323
    .line 324
    iget v15, v10, Lm1/y0;->b:I

    .line 325
    .line 326
    if-nez v15, :cond_e

    .line 327
    .line 328
    invoke-virtual {v14}, LS/m0;->d()F

    .line 329
    .line 330
    .line 331
    move-result v15

    .line 332
    goto :goto_c

    .line 333
    :cond_e
    iget v15, v10, Lm1/y0;->b:I

    .line 334
    .line 335
    invoke-interface {v6, v15}, LO1/c;->q1(I)F

    .line 336
    .line 337
    .line 338
    move-result v15

    .line 339
    :goto_c
    if-eqz v8, :cond_f

    .line 340
    .line 341
    invoke-virtual {v14}, LS/m0;->a()F

    .line 342
    .line 343
    .line 344
    move-result v8

    .line 345
    :goto_d
    move-object/from16 p1, v3

    .line 346
    .line 347
    goto :goto_e

    .line 348
    :cond_f
    iget v8, v3, Lm1/y0;->b:I

    .line 349
    .line 350
    invoke-interface {v6, v8}, LO1/c;->q1(I)F

    .line 351
    .line 352
    .line 353
    move-result v8

    .line 354
    goto :goto_d

    .line 355
    :goto_e
    invoke-interface {v6}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-static {v14, v3}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 360
    .line 361
    .line 362
    move-result v3

    .line 363
    move-object/from16 p2, v4

    .line 364
    .line 365
    invoke-interface {v6}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 366
    .line 367
    .line 368
    move-result-object v4

    .line 369
    invoke-static {v14, v4}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    new-instance v14, LS/T0;

    .line 374
    .line 375
    invoke-direct {v14, v3, v15, v4, v8}, LS/T0;-><init>(FFFF)V

    .line 376
    .line 377
    .line 378
    iget-object v3, v0, Lw0/F3;->g:Lw0/L3;

    .line 379
    .line 380
    iget-object v3, v3, Lw0/L3;->b:Lz0/C0;

    .line 381
    .line 382
    invoke-virtual {v3, v14}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    sget-object v3, Lw0/Q3;->MainContent:Lw0/Q3;

    .line 386
    .line 387
    iget-object v0, v0, Lw0/F3;->h:Loi/p;

    .line 388
    .line 389
    invoke-interface {v6, v3, v0}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-static {v0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Lm1/Z;

    .line 398
    .line 399
    invoke-interface {v0, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    new-instance v0, Lw0/H3;

    .line 404
    .line 405
    move-object v2, v10

    .line 406
    move-object v3, v11

    .line 407
    move v8, v13

    .line 408
    move/from16 v4, v17

    .line 409
    .line 410
    move-object/from16 v10, p2

    .line 411
    .line 412
    move-object v11, v9

    .line 413
    move-object/from16 v9, p1

    .line 414
    .line 415
    invoke-direct/range {v0 .. v12}, Lw0/H3;-><init>(Lm1/y0;Lm1/y0;Lm1/y0;ILS/t1;Lm1/N0;IILm1/y0;Lw0/D1;Lm1/y0;Ljava/lang/Integer;)V

    .line 416
    .line 417
    .line 418
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 419
    .line 420
    invoke-interface {v6, v4, v7, v1, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    return-object v0
.end method
