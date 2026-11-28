.class public final synthetic Lw0/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/D1;

.field public final synthetic b:Lz0/D1;

.field public final synthetic c:LX0/j;

.field public final synthetic d:Lz0/D1;

.field public final synthetic e:LI/C0$d;

.field public final synthetic f:LI/C0$d;

.field public final synthetic g:LX0/j;

.field public final synthetic h:Lw0/U;


# direct methods
.method public synthetic constructor <init>(Lz0/D1;Lz0/D1;LX0/j;Lz0/D1;LI/C0$d;LI/C0$d;LX0/j;Lw0/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/a0;->a:Lz0/D1;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/a0;->b:Lz0/D1;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/a0;->c:LX0/j;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/a0;->d:Lz0/D1;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/a0;->e:LI/C0$d;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/a0;->f:LI/C0$d;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/a0;->g:LX0/j;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/a0;->h:Lw0/U;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX0/e;

    .line 6
    .line 7
    iget-object v2, v0, Lw0/a0;->a:Lz0/D1;

    .line 8
    .line 9
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LV0/y;

    .line 14
    .line 15
    iget-wide v2, v2, LV0/y;->a:J

    .line 16
    .line 17
    iget-object v4, v0, Lw0/a0;->b:Lz0/D1;

    .line 18
    .line 19
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, LV0/y;

    .line 24
    .line 25
    iget-wide v13, v4, LV0/y;->a:J

    .line 26
    .line 27
    sget v4, Lw0/c0;->c:F

    .line 28
    .line 29
    invoke-interface {v1, v4}, LO1/c;->A1(F)F

    .line 30
    .line 31
    .line 32
    move-result v15

    .line 33
    iget-object v4, v0, Lw0/a0;->c:LX0/j;

    .line 34
    .line 35
    const/high16 v5, 0x40000000    # 2.0f

    .line 36
    .line 37
    iget v6, v4, LX0/j;->a:F

    .line 38
    .line 39
    div-float v16, v6, v5

    .line 40
    .line 41
    invoke-interface {v1}, LX0/e;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v7

    .line 45
    const/16 v17, 0x20

    .line 46
    .line 47
    shr-long v7, v7, v17

    .line 48
    .line 49
    long-to-int v5, v7

    .line 50
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result v18

    .line 54
    invoke-static {v2, v3, v13, v14}, LV0/y;->c(JJ)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    const/4 v7, 0x0

    .line 59
    const-wide v19, 0xffffffffL

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    if-eqz v5, :cond_0

    .line 65
    .line 66
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    int-to-long v4, v4

    .line 71
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    int-to-long v8, v6

    .line 76
    shl-long v4, v4, v17

    .line 77
    .line 78
    and-long v8, v8, v19

    .line 79
    .line 80
    or-long/2addr v4, v8

    .line 81
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    int-to-long v8, v6

    .line 86
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    int-to-long v10, v6

    .line 91
    shl-long v8, v8, v17

    .line 92
    .line 93
    and-long v10, v10, v19

    .line 94
    .line 95
    or-long/2addr v8, v10

    .line 96
    sget-object v10, LX0/i;->a:LX0/i;

    .line 97
    .line 98
    move v11, v7

    .line 99
    move-wide v6, v4

    .line 100
    const-wide/16 v4, 0x0

    .line 101
    .line 102
    const/16 v12, 0xe2

    .line 103
    .line 104
    move v13, v11

    .line 105
    const/4 v11, 0x0

    .line 106
    invoke-static/range {v1 .. v12}, LX0/e;->f0(LX0/e;JJJJLX0/f;LV0/B;I)V

    .line 107
    .line 108
    .line 109
    goto/16 :goto_0

    .line 110
    .line 111
    :cond_0
    move v5, v7

    .line 112
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    int-to-long v7, v7

    .line 117
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    int-to-long v9, v9

    .line 122
    shl-long v7, v7, v17

    .line 123
    .line 124
    and-long v9, v9, v19

    .line 125
    .line 126
    or-long/2addr v7, v9

    .line 127
    const/4 v9, 0x2

    .line 128
    int-to-float v9, v9

    .line 129
    mul-float/2addr v9, v6

    .line 130
    sub-float v9, v18, v9

    .line 131
    .line 132
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    int-to-long v10, v10

    .line 137
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    move v12, v6

    .line 142
    int-to-long v5, v9

    .line 143
    shl-long v9, v10, v17

    .line 144
    .line 145
    and-long v5, v5, v19

    .line 146
    .line 147
    or-long/2addr v5, v9

    .line 148
    sub-float v9, v15, v12

    .line 149
    .line 150
    const/4 v11, 0x0

    .line 151
    invoke-static {v11, v9}, Ljava/lang/Math;->max(FF)F

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 156
    .line 157
    .line 158
    move-result v10

    .line 159
    move/from16 p1, v12

    .line 160
    .line 161
    int-to-long v11, v10

    .line 162
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    int-to-long v9, v9

    .line 167
    shl-long v11, v11, v17

    .line 168
    .line 169
    and-long v9, v9, v19

    .line 170
    .line 171
    or-long/2addr v9, v11

    .line 172
    move-wide v11, v5

    .line 173
    move-object v6, v4

    .line 174
    move-wide v4, v7

    .line 175
    move-wide v8, v9

    .line 176
    sget-object v10, LX0/i;->a:LX0/i;

    .line 177
    .line 178
    move-wide/from16 v25, v11

    .line 179
    .line 180
    move-object v12, v6

    .line 181
    move-wide/from16 v6, v25

    .line 182
    .line 183
    const/4 v11, 0x0

    .line 184
    move-object/from16 v22, v12

    .line 185
    .line 186
    const/16 v12, 0xe0

    .line 187
    .line 188
    move/from16 v21, p1

    .line 189
    .line 190
    move-wide/from16 v23, v13

    .line 191
    .line 192
    const/4 v13, 0x0

    .line 193
    invoke-static/range {v1 .. v12}, LX0/e;->f0(LX0/e;JJJJLX0/f;LV0/B;I)V

    .line 194
    .line 195
    .line 196
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    int-to-long v2, v2

    .line 201
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    int-to-long v4, v4

    .line 206
    shl-long v2, v2, v17

    .line 207
    .line 208
    and-long v4, v4, v19

    .line 209
    .line 210
    or-long/2addr v4, v2

    .line 211
    sub-float v18, v18, v21

    .line 212
    .line 213
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    int-to-long v2, v2

    .line 218
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    int-to-long v6, v6

    .line 223
    shl-long v2, v2, v17

    .line 224
    .line 225
    and-long v6, v6, v19

    .line 226
    .line 227
    or-long/2addr v6, v2

    .line 228
    sub-float v15, v15, v16

    .line 229
    .line 230
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    int-to-long v2, v2

    .line 235
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    int-to-long v8, v8

    .line 240
    shl-long v2, v2, v17

    .line 241
    .line 242
    and-long v8, v8, v19

    .line 243
    .line 244
    or-long/2addr v8, v2

    .line 245
    const/4 v11, 0x0

    .line 246
    const/16 v12, 0xe0

    .line 247
    .line 248
    move-object/from16 v10, v22

    .line 249
    .line 250
    move-wide/from16 v2, v23

    .line 251
    .line 252
    invoke-static/range {v1 .. v12}, LX0/e;->f0(LX0/e;JJJJLX0/f;LV0/B;I)V

    .line 253
    .line 254
    .line 255
    :goto_0
    iget-object v2, v0, Lw0/a0;->d:Lz0/D1;

    .line 256
    .line 257
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    check-cast v2, LV0/y;

    .line 262
    .line 263
    iget-wide v2, v2, LV0/y;->a:J

    .line 264
    .line 265
    iget-object v4, v0, Lw0/a0;->e:LI/C0$d;

    .line 266
    .line 267
    iget-object v4, v4, LI/C0$d;->h:Lz0/C0;

    .line 268
    .line 269
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    check-cast v4, Ljava/lang/Number;

    .line 274
    .line 275
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    iget-object v5, v0, Lw0/a0;->f:LI/C0$d;

    .line 280
    .line 281
    iget-object v5, v5, LI/C0$d;->h:Lz0/C0;

    .line 282
    .line 283
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    check-cast v5, Ljava/lang/Number;

    .line 288
    .line 289
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    invoke-interface {v1}, LX0/e;->c()J

    .line 294
    .line 295
    .line 296
    move-result-wide v6

    .line 297
    shr-long v6, v6, v17

    .line 298
    .line 299
    long-to-int v6, v6

    .line 300
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    const v7, 0x3ecccccd    # 0.4f

    .line 305
    .line 306
    .line 307
    const/high16 v8, 0x3f000000    # 0.5f

    .line 308
    .line 309
    invoke-static {v7, v8, v5}, LO1/q;->m(FFF)F

    .line 310
    .line 311
    .line 312
    move-result v7

    .line 313
    const v9, 0x3f333333    # 0.7f

    .line 314
    .line 315
    .line 316
    invoke-static {v9, v8, v5}, LO1/q;->m(FFF)F

    .line 317
    .line 318
    .line 319
    move-result v9

    .line 320
    invoke-static {v8, v8, v5}, LO1/q;->m(FFF)F

    .line 321
    .line 322
    .line 323
    move-result v10

    .line 324
    const v11, 0x3e99999a    # 0.3f

    .line 325
    .line 326
    .line 327
    invoke-static {v11, v8, v5}, LO1/q;->m(FFF)F

    .line 328
    .line 329
    .line 330
    move-result v5

    .line 331
    iget-object v8, v0, Lw0/a0;->h:Lw0/U;

    .line 332
    .line 333
    iget-object v11, v8, Lw0/U;->a:LV0/k;

    .line 334
    .line 335
    invoke-virtual {v11}, LV0/k;->t()V

    .line 336
    .line 337
    .line 338
    const v11, 0x3e4ccccd    # 0.2f

    .line 339
    .line 340
    .line 341
    mul-float/2addr v11, v6

    .line 342
    mul-float/2addr v10, v6

    .line 343
    iget-object v12, v8, Lw0/U;->a:LV0/k;

    .line 344
    .line 345
    invoke-virtual {v12, v11, v10}, LV0/k;->J(FF)V

    .line 346
    .line 347
    .line 348
    mul-float/2addr v7, v6

    .line 349
    mul-float/2addr v9, v6

    .line 350
    invoke-virtual {v12, v7, v9}, LV0/k;->M(FF)V

    .line 351
    .line 352
    .line 353
    const v7, 0x3f4ccccd    # 0.8f

    .line 354
    .line 355
    .line 356
    mul-float/2addr v7, v6

    .line 357
    mul-float/2addr v6, v5

    .line 358
    invoke-virtual {v12, v7, v6}, LV0/k;->M(FF)V

    .line 359
    .line 360
    .line 361
    iget-object v5, v8, Lw0/U;->b:LV0/l;

    .line 362
    .line 363
    invoke-virtual {v5, v12}, LV0/l;->b(LV0/k;)V

    .line 364
    .line 365
    .line 366
    iget-object v6, v8, Lw0/U;->c:LV0/k;

    .line 367
    .line 368
    invoke-virtual {v6}, LV0/k;->t()V

    .line 369
    .line 370
    .line 371
    iget-object v7, v5, LV0/l;->a:Landroid/graphics/PathMeasure;

    .line 372
    .line 373
    invoke-virtual {v7}, Landroid/graphics/PathMeasure;->getLength()F

    .line 374
    .line 375
    .line 376
    move-result v7

    .line 377
    mul-float/2addr v7, v4

    .line 378
    invoke-virtual {v5, v13, v7, v6}, LV0/l;->a(FFLV0/k;)Z

    .line 379
    .line 380
    .line 381
    iget-object v5, v0, Lw0/a0;->g:LX0/j;

    .line 382
    .line 383
    const/16 v6, 0x34

    .line 384
    .line 385
    iget-object v0, v8, Lw0/U;->c:LV0/k;

    .line 386
    .line 387
    const/4 v4, 0x0

    .line 388
    move-object/from16 v25, v1

    .line 389
    .line 390
    move-object v1, v0

    .line 391
    move-object/from16 v0, v25

    .line 392
    .line 393
    invoke-static/range {v0 .. v6}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V

    .line 394
    .line 395
    .line 396
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 397
    .line 398
    return-object v0
.end method
