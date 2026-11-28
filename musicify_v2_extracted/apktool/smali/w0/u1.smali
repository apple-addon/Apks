.class public final Lw0/u1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw0/p4;


# static fields
.field public static final a:Lw0/u1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/u1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/u1;->a:Lw0/u1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lw0/q4;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const v4, 0x7f677649

    .line 9
    .line 10
    .line 11
    move-object/from16 v5, p2

    .line 12
    .line 13
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const/4 v6, 0x2

    .line 22
    const/4 v7, 0x4

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    move v5, v7

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v5, v6

    .line 28
    :goto_0
    or-int/2addr v5, v1

    .line 29
    and-int/lit8 v8, v5, 0x3

    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    if-eq v8, v6, :cond_1

    .line 33
    .line 34
    move v6, v3

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v6, v9

    .line 37
    :goto_1
    and-int/lit8 v8, v5, 0x1

    .line 38
    .line 39
    invoke-virtual {v4, v8, v6}, Lz0/q;->s(IZ)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_10

    .line 44
    .line 45
    iget v6, v0, Lw0/q4;->h:F

    .line 46
    .line 47
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-nez v8, :cond_f

    .line 52
    .line 53
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    const v8, 0x7fffffff

    .line 58
    .line 59
    .line 60
    and-int/2addr v6, v8

    .line 61
    const/high16 v8, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 62
    .line 63
    if-ge v6, v8, :cond_f

    .line 64
    .line 65
    iget-object v6, v0, Lw0/q4;->j:Lw0/j6;

    .line 66
    .line 67
    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    const/4 v10, 0x0

    .line 72
    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    or-int/2addr v8, v10

    .line 77
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 82
    .line 83
    if-nez v8, :cond_2

    .line 84
    .line 85
    if-ne v10, v11, :cond_3

    .line 86
    .line 87
    :cond_2
    new-instance v8, Lw0/u1$c;

    .line 88
    .line 89
    invoke-direct {v8, v0}, Lw0/u1$c;-><init>(Lw0/q4;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v8}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    invoke-virtual {v4, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    check-cast v10, Lz0/D1;

    .line 100
    .line 101
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    check-cast v8, LV0/y;

    .line 106
    .line 107
    iget-wide v12, v8, LV0/y;->a:J

    .line 108
    .line 109
    sget-object v8, Ly0/A;->DefaultEffects:Ly0/A;

    .line 110
    .line 111
    invoke-static {v8, v4}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    invoke-static {v12, v13, v8, v4}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    new-instance v10, Lw0/u1$b;

    .line 120
    .line 121
    invoke-direct {v10, v0}, Lw0/u1$b;-><init>(Lw0/q4;)V

    .line 122
    .line 123
    .line 124
    const v12, -0x62e0c0ee

    .line 125
    .line 126
    .line 127
    invoke-static {v12, v3, v10, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 128
    .line 129
    .line 130
    move-result-object v22

    .line 131
    const v10, 0x292236d1

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v10}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 138
    .line 139
    .line 140
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 141
    .line 142
    iget-object v12, v0, Lw0/q4;->a:LO0/i;

    .line 143
    .line 144
    invoke-interface {v12, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    invoke-virtual {v4, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    if-nez v13, :cond_4

    .line 157
    .line 158
    if-ne v14, v11, :cond_5

    .line 159
    .line 160
    :cond_4
    new-instance v14, LS/g0;

    .line 161
    .line 162
    invoke-direct {v14, v8, v2}, LS/g0;-><init>(Ljava/lang/Object;I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v4, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_5
    check-cast v14, Loi/l;

    .line 169
    .line 170
    invoke-static {v12, v14}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    if-ne v12, v11, :cond_6

    .line 179
    .line 180
    new-instance v12, LI/J0;

    .line 181
    .line 182
    const/16 v13, 0xa

    .line 183
    .line 184
    invoke-direct {v12, v13}, LI/J0;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v4, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_6
    check-cast v12, Loi/l;

    .line 191
    .line 192
    invoke-static {v8, v9, v12}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    if-ne v13, v11, :cond_7

    .line 203
    .line 204
    sget-object v13, Lw0/u1$a;->a:Lw0/u1$a;

    .line 205
    .line 206
    invoke-virtual {v4, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_7
    check-cast v13, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 210
    .line 211
    invoke-static {v8, v12, v13}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    sget-object v12, LO0/c$a;->a:LO0/e;

    .line 216
    .line 217
    invoke-static {v12, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    invoke-interface {v4}, Lz0/n;->K()I

    .line 222
    .line 223
    .line 224
    move-result v13

    .line 225
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 226
    .line 227
    .line 228
    move-result-object v14

    .line 229
    invoke-static {v8, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 234
    .line 235
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 239
    .line 240
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 241
    .line 242
    .line 243
    iget-boolean v9, v4, Lz0/q;->S:Z

    .line 244
    .line 245
    if-eqz v9, :cond_8

    .line 246
    .line 247
    invoke-virtual {v4, v15}, Lz0/q;->H(Loi/a;)V

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_8
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 252
    .line 253
    .line 254
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 255
    .line 256
    invoke-static {v12, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 257
    .line 258
    .line 259
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 260
    .line 261
    invoke-static {v14, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 262
    .line 263
    .line 264
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 265
    .line 266
    iget-boolean v12, v4, Lz0/q;->S:Z

    .line 267
    .line 268
    if-nez v12, :cond_9

    .line 269
    .line 270
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v12

    .line 274
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v14

    .line 278
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    if-nez v12, :cond_a

    .line 283
    .line 284
    :cond_9
    invoke-static {v13, v4, v13, v9}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 285
    .line 286
    .line 287
    :cond_a
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 288
    .line 289
    invoke-static {v8, v9, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 290
    .line 291
    .line 292
    iget-object v8, v0, Lw0/q4;->i:LS/z0;

    .line 293
    .line 294
    invoke-static {v10, v8}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    invoke-static {v8}, LKf/f;->g(LO0/i;)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    sget-object v9, Lw0/v;->a:Lz0/T;

    .line 303
    .line 304
    and-int/lit8 v5, v5, 0xe

    .line 305
    .line 306
    if-ne v5, v7, :cond_b

    .line 307
    .line 308
    move v9, v3

    .line 309
    goto :goto_3

    .line 310
    :cond_b
    const/4 v9, 0x0

    .line 311
    :goto_3
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    if-nez v9, :cond_c

    .line 316
    .line 317
    if-ne v5, v11, :cond_d

    .line 318
    .line 319
    :cond_c
    new-instance v5, Lw0/t1;

    .line 320
    .line 321
    invoke-direct {v5, v0}, Lw0/t1;-><init>(Lw0/q4;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    :cond_d
    check-cast v5, Lx0/a0;

    .line 328
    .line 329
    move-object v9, v5

    .line 330
    move-object v5, v8

    .line 331
    iget-wide v7, v6, Lw0/j6;->c:J

    .line 332
    .line 333
    sget-object v19, LS/e;->e:LS/e$c;

    .line 334
    .line 335
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v10

    .line 339
    if-ne v10, v11, :cond_e

    .line 340
    .line 341
    new-instance v10, LK/V0;

    .line 342
    .line 343
    invoke-direct {v10, v2}, LK/V0;-><init>(I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v4, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    :cond_e
    move-object/from16 v18, v10

    .line 350
    .line 351
    check-cast v18, Loi/a;

    .line 352
    .line 353
    iget v2, v0, Lw0/q4;->h:F

    .line 354
    .line 355
    const/16 v25, 0x0

    .line 356
    .line 357
    move-object v11, v9

    .line 358
    iget-wide v9, v6, Lw0/j6;->d:J

    .line 359
    .line 360
    move-object v13, v11

    .line 361
    iget-wide v11, v6, Lw0/j6;->f:J

    .line 362
    .line 363
    iget-wide v14, v6, Lw0/j6;->e:J

    .line 364
    .line 365
    move-object v6, v13

    .line 366
    move-wide v13, v14

    .line 367
    iget-object v15, v0, Lw0/q4;->b:LH0/h;

    .line 368
    .line 369
    iget-object v3, v0, Lw0/q4;->c:Lz1/X;

    .line 370
    .line 371
    move/from16 v23, v2

    .line 372
    .line 373
    iget-object v2, v0, Lw0/q4;->d:Lz1/X;

    .line 374
    .line 375
    move-object/from16 v17, v2

    .line 376
    .line 377
    iget-object v2, v0, Lw0/q4;->e:LO0/e$a;

    .line 378
    .line 379
    move-object/from16 v20, v2

    .line 380
    .line 381
    iget-object v2, v0, Lw0/q4;->f:LH0/h;

    .line 382
    .line 383
    move-object/from16 v21, v2

    .line 384
    .line 385
    move-object/from16 v16, v3

    .line 386
    .line 387
    move-object/from16 v24, v4

    .line 388
    .line 389
    invoke-static/range {v5 .. v25}, Lw0/v;->c(LO0/i;Lx0/a0;JJJJLH0/h;Lz1/X;Lz1/X;Loi/a;LS/e$f;LO0/e$a;LH0/h;LH0/h;FLz0/n;I)V

    .line 390
    .line 391
    .line 392
    move-object/from16 v2, v24

    .line 393
    .line 394
    const/4 v3, 0x1

    .line 395
    invoke-virtual {v2, v3}, Lz0/q;->Y(Z)V

    .line 396
    .line 397
    .line 398
    goto :goto_4

    .line 399
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 400
    .line 401
    const-string v1, "The expandedHeight is expected to be specified and finite"

    .line 402
    .line 403
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    throw v0

    .line 407
    :cond_10
    move-object v2, v4

    .line 408
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 409
    .line 410
    .line 411
    :goto_4
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    if-eqz v2, :cond_11

    .line 416
    .line 417
    new-instance v3, LZ2/d;

    .line 418
    .line 419
    const/4 v5, 0x1

    .line 420
    move-object/from16 v4, p0

    .line 421
    .line 422
    invoke-direct {v3, v1, v5, v4, v0}, LZ2/d;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 426
    .line 427
    :cond_11
    return-void
.end method
