.class public final Lׅ/p5;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/p5;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/p5;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget v3, v0, Lׅ/p5;->B:I

    .line 6
    .line 7
    packed-switch v3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lׅ/p5;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, Lcom/maxmpz/milk/MilkRenderer;

    .line 13
    .line 14
    iget-object v4, v3, Lcom/maxmpz/milk/MilkRenderer;->О:Landroid/view/View;

    .line 15
    .line 16
    iget-object v5, v3, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 17
    .line 18
    iget-wide v6, v3, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 19
    .line 20
    const-wide/16 v8, 0x0

    .line 21
    .line 22
    cmp-long v10, v6, v8

    .line 23
    .line 24
    if-eqz v10, :cond_9

    .line 25
    .line 26
    iget-object v8, v3, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v10, 0x1

    .line 30
    if-eqz v8, :cond_2

    .line 31
    .line 32
    iget v11, v3, Lcom/maxmpz/milk/MilkRenderer;->С:I

    .line 33
    .line 34
    and-int/lit8 v11, v11, 0x40

    .line 35
    .line 36
    if-eqz v11, :cond_2

    .line 37
    .line 38
    iget v11, v3, Lcom/maxmpz/milk/MilkRenderer;->c:I

    .line 39
    .line 40
    add-int/2addr v11, v10

    .line 41
    iput v11, v3, Lcom/maxmpz/milk/MilkRenderer;->c:I

    .line 42
    .line 43
    if-ne v11, v10, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget v12, v3, Lcom/maxmpz/milk/MilkRenderer;->с:I

    .line 47
    .line 48
    if-gt v11, v12, :cond_2

    .line 49
    .line 50
    if-lt v11, v12, :cond_1

    .line 51
    .line 52
    iput v9, v3, Lcom/maxmpz/milk/MilkRenderer;->c:I

    .line 53
    .line 54
    :cond_1
    invoke-virtual {v8, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 55
    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_2
    :goto_0
    invoke-static {v6, v7, v1, v2}, Lcom/maxmpz/milk/MilkRenderer;->native_render_frame(JJ)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    const/4 v7, -0x2

    .line 63
    if-eqz v6, :cond_5

    .line 64
    .line 65
    iget-object v6, v3, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 66
    .line 67
    if-eqz v6, :cond_3

    .line 68
    .line 69
    invoke-virtual {v6, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    iget v6, v3, Lcom/maxmpz/milk/MilkRenderer;->С:I

    .line 74
    .line 75
    and-int/lit8 v6, v6, 0x40

    .line 76
    .line 77
    if-eqz v6, :cond_4

    .line 78
    .line 79
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 80
    .line 81
    .line 82
    move-result-wide v8

    .line 83
    sub-long/2addr v8, v1

    .line 84
    long-to-int v1, v8

    .line 85
    const v2, 0xf4240

    .line 86
    .line 87
    .line 88
    div-int/2addr v1, v2

    .line 89
    rsub-int/lit8 v1, v1, 0x21

    .line 90
    .line 91
    if-lez v1, :cond_4

    .line 92
    .line 93
    int-to-long v1, v1

    .line 94
    invoke-static {v1, v2}, Landroid/os/SystemClock;->sleep(J)V

    .line 95
    .line 96
    .line 97
    :cond_4
    invoke-virtual {v5, v7}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    iget v1, v3, Lcom/maxmpz/milk/MilkRenderer;->о:I

    .line 102
    .line 103
    if-lez v1, :cond_7

    .line 104
    .line 105
    sub-int/2addr v1, v10

    .line 106
    iput v1, v3, Lcom/maxmpz/milk/MilkRenderer;->о:I

    .line 107
    .line 108
    iget-object v1, v3, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 109
    .line 110
    if-eqz v1, :cond_6

    .line 111
    .line 112
    invoke-virtual {v1, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_6
    invoke-virtual {v5, v7}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 117
    .line 118
    .line 119
    :cond_7
    :goto_1
    iput-boolean v9, v3, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 120
    .line 121
    invoke-virtual {v3}, Lcom/maxmpz/milk/MilkRenderer;->A()V

    .line 122
    .line 123
    .line 124
    :goto_2
    iget v1, v3, Lcom/maxmpz/milk/MilkRenderer;->C:I

    .line 125
    .line 126
    and-int/2addr v1, v10

    .line 127
    if-eqz v1, :cond_8

    .line 128
    .line 129
    invoke-virtual {v4}, Landroid/view/View;->postInvalidate()V

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_8
    iget v1, v3, Lcom/maxmpz/milk/MilkRenderer;->O:I

    .line 134
    .line 135
    if-lez v1, :cond_9

    .line 136
    .line 137
    invoke-virtual {v4}, Landroid/view/View;->postInvalidate()V

    .line 138
    .line 139
    .line 140
    iget v1, v3, Lcom/maxmpz/milk/MilkRenderer;->O:I

    .line 141
    .line 142
    sub-int/2addr v1, v10

    .line 143
    iput v1, v3, Lcom/maxmpz/milk/MilkRenderer;->O:I

    .line 144
    .line 145
    :cond_9
    :goto_3
    return-void

    .line 146
    :pswitch_0
    iget-object v1, v0, Lׅ/p5;->A:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v1, Lׅ/jo0;

    .line 149
    .line 150
    iget-object v1, v1, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 151
    .line 152
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 153
    .line 154
    const/4 v2, 0x1

    .line 155
    invoke-virtual {v1, v2, v2}, Lׅ/ej0;->р(ZZ)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :pswitch_1
    iget-object v1, v0, Lׅ/p5;->A:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v1, Lׅ/ls0;

    .line 162
    .line 163
    iget-object v1, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v1, Lׅ/z4;

    .line 166
    .line 167
    iget-object v1, v1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v1, Lׅ/q5;

    .line 170
    .line 171
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 172
    .line 173
    .line 174
    move-result-wide v2

    .line 175
    iget-object v4, v1, Lׅ/q5;->B:Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 178
    .line 179
    .line 180
    move-result-wide v5

    .line 181
    const/4 v7, 0x0

    .line 182
    const/4 v8, 0x0

    .line 183
    :goto_4
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    if-ge v8, v9, :cond_18

    .line 188
    .line 189
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    check-cast v9, Lׅ/jw1;

    .line 194
    .line 195
    if-nez v9, :cond_b

    .line 196
    .line 197
    :cond_a
    :goto_5
    move/from16 v30, v8

    .line 198
    .line 199
    goto/16 :goto_c

    .line 200
    .line 201
    :cond_b
    iget-object v11, v1, Lׅ/q5;->В:Lׅ/wu1;

    .line 202
    .line 203
    invoke-virtual {v11, v9}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v12

    .line 207
    check-cast v12, Ljava/lang/Long;

    .line 208
    .line 209
    if-nez v12, :cond_c

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_c
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 213
    .line 214
    .line 215
    move-result-wide v12

    .line 216
    cmp-long v14, v12, v5

    .line 217
    .line 218
    if-gez v14, :cond_a

    .line 219
    .line 220
    invoke-virtual {v11, v9}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    :goto_6
    iget-wide v11, v9, Lׅ/jw1;->X:J

    .line 224
    .line 225
    const-wide/16 v13, 0x0

    .line 226
    .line 227
    cmp-long v15, v11, v13

    .line 228
    .line 229
    if-nez v15, :cond_d

    .line 230
    .line 231
    iput-wide v2, v9, Lׅ/jw1;->X:J

    .line 232
    .line 233
    iget v10, v9, Lׅ/jw1;->B:F

    .line 234
    .line 235
    invoke-virtual {v9, v10}, Lׅ/jw1;->В(F)V

    .line 236
    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_d
    sub-long v20, v2, v11

    .line 240
    .line 241
    iput-wide v2, v9, Lׅ/jw1;->X:J

    .line 242
    .line 243
    iget-boolean v11, v9, Lׅ/jw1;->Н:Z

    .line 244
    .line 245
    const v12, -0x800001

    .line 246
    .line 247
    .line 248
    const v15, 0x7f7fffff    # Float.MAX_VALUE

    .line 249
    .line 250
    .line 251
    const/4 v13, 0x0

    .line 252
    if-eqz v11, :cond_f

    .line 253
    .line 254
    iget v11, v9, Lׅ/jw1;->K:F

    .line 255
    .line 256
    cmpl-float v14, v11, v15

    .line 257
    .line 258
    if-eqz v14, :cond_e

    .line 259
    .line 260
    iget-object v14, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 261
    .line 262
    float-to-double v10, v11

    .line 263
    iput-wide v10, v14, Lׅ/kw1;->y:D

    .line 264
    .line 265
    iput v15, v9, Lׅ/jw1;->K:F

    .line 266
    .line 267
    :cond_e
    iget-object v10, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 268
    .line 269
    iget-wide v10, v10, Lׅ/kw1;->y:D

    .line 270
    .line 271
    double-to-float v10, v10

    .line 272
    iput v10, v9, Lׅ/jw1;->B:F

    .line 273
    .line 274
    iput v13, v9, Lׅ/jw1;->В:F

    .line 275
    .line 276
    iput-boolean v7, v9, Lׅ/jw1;->Н:Z

    .line 277
    .line 278
    move/from16 v30, v8

    .line 279
    .line 280
    const v7, 0x7f7fffff    # Float.MAX_VALUE

    .line 281
    .line 282
    .line 283
    :goto_7
    const/4 v8, 0x1

    .line 284
    goto/16 :goto_9

    .line 285
    .line 286
    :cond_f
    iget v10, v9, Lׅ/jw1;->K:F

    .line 287
    .line 288
    cmpl-float v10, v10, v15

    .line 289
    .line 290
    if-eqz v10, :cond_10

    .line 291
    .line 292
    iget-object v10, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 293
    .line 294
    move v14, v8

    .line 295
    iget-wide v7, v10, Lׅ/kw1;->y:D

    .line 296
    .line 297
    iget v7, v9, Lׅ/jw1;->B:F

    .line 298
    .line 299
    float-to-double v7, v7

    .line 300
    iget v11, v9, Lׅ/jw1;->В:F

    .line 301
    .line 302
    move/from16 v30, v14

    .line 303
    .line 304
    float-to-double v13, v11

    .line 305
    const-wide/16 v16, 0x2

    .line 306
    .line 307
    div-long v28, v20, v16

    .line 308
    .line 309
    move-wide/from16 v24, v7

    .line 310
    .line 311
    move-object/from16 v23, v10

    .line 312
    .line 313
    move-wide/from16 v26, v13

    .line 314
    .line 315
    invoke-virtual/range {v23 .. v29}, Lׅ/kw1;->В(DDJ)Lׅ/fx;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    iget-object v8, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 320
    .line 321
    iget v10, v9, Lׅ/jw1;->K:F

    .line 322
    .line 323
    float-to-double v10, v10

    .line 324
    iput-wide v10, v8, Lׅ/kw1;->y:D

    .line 325
    .line 326
    iput v15, v9, Lׅ/jw1;->K:F

    .line 327
    .line 328
    iget v10, v7, Lׅ/fx;->В:F

    .line 329
    .line 330
    float-to-double v10, v10

    .line 331
    iget v7, v7, Lׅ/fx;->B:F

    .line 332
    .line 333
    float-to-double v13, v7

    .line 334
    move-object/from16 v23, v8

    .line 335
    .line 336
    move-wide/from16 v24, v10

    .line 337
    .line 338
    move-wide/from16 v26, v13

    .line 339
    .line 340
    invoke-virtual/range {v23 .. v29}, Lׅ/kw1;->В(DDJ)Lׅ/fx;

    .line 341
    .line 342
    .line 343
    move-result-object v7

    .line 344
    iget v8, v7, Lׅ/fx;->В:F

    .line 345
    .line 346
    iput v8, v9, Lׅ/jw1;->B:F

    .line 347
    .line 348
    iget v7, v7, Lׅ/fx;->B:F

    .line 349
    .line 350
    iput v7, v9, Lׅ/jw1;->В:F

    .line 351
    .line 352
    const v7, 0x7f7fffff    # Float.MAX_VALUE

    .line 353
    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_10
    move/from16 v30, v8

    .line 357
    .line 358
    const v7, 0x7f7fffff    # Float.MAX_VALUE

    .line 359
    .line 360
    .line 361
    iget-object v15, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 362
    .line 363
    iget v8, v9, Lׅ/jw1;->B:F

    .line 364
    .line 365
    float-to-double v10, v8

    .line 366
    iget v8, v9, Lׅ/jw1;->В:F

    .line 367
    .line 368
    float-to-double v13, v8

    .line 369
    move-wide/from16 v16, v10

    .line 370
    .line 371
    move-wide/from16 v18, v13

    .line 372
    .line 373
    invoke-virtual/range {v15 .. v21}, Lׅ/kw1;->В(DDJ)Lׅ/fx;

    .line 374
    .line 375
    .line 376
    move-result-object v8

    .line 377
    iget v10, v8, Lׅ/fx;->В:F

    .line 378
    .line 379
    iput v10, v9, Lׅ/jw1;->B:F

    .line 380
    .line 381
    iget v8, v8, Lׅ/fx;->B:F

    .line 382
    .line 383
    iput v8, v9, Lׅ/jw1;->В:F

    .line 384
    .line 385
    :goto_8
    iget v8, v9, Lׅ/jw1;->B:F

    .line 386
    .line 387
    invoke-static {v8, v12}, Ljava/lang/Math;->max(FF)F

    .line 388
    .line 389
    .line 390
    move-result v8

    .line 391
    iput v8, v9, Lׅ/jw1;->B:F

    .line 392
    .line 393
    invoke-static {v8, v7}, Ljava/lang/Math;->min(FF)F

    .line 394
    .line 395
    .line 396
    move-result v8

    .line 397
    iput v8, v9, Lׅ/jw1;->B:F

    .line 398
    .line 399
    iget v10, v9, Lׅ/jw1;->В:F

    .line 400
    .line 401
    iget-object v11, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 402
    .line 403
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 404
    .line 405
    .line 406
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 407
    .line 408
    .line 409
    move-result v10

    .line 410
    float-to-double v13, v10

    .line 411
    move-wide v15, v13

    .line 412
    iget-wide v12, v11, Lׅ/kw1;->х:D

    .line 413
    .line 414
    cmpg-double v14, v15, v12

    .line 415
    .line 416
    if-gez v14, :cond_11

    .line 417
    .line 418
    iget-wide v12, v11, Lׅ/kw1;->y:D

    .line 419
    .line 420
    double-to-float v12, v12

    .line 421
    sub-float/2addr v8, v12

    .line 422
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 423
    .line 424
    .line 425
    move-result v8

    .line 426
    float-to-double v12, v8

    .line 427
    iget-wide v14, v11, Lׅ/kw1;->A:D

    .line 428
    .line 429
    cmpg-double v8, v12, v14

    .line 430
    .line 431
    if-gez v8, :cond_11

    .line 432
    .line 433
    iget-object v8, v9, Lׅ/jw1;->К:Lׅ/kw1;

    .line 434
    .line 435
    iget-wide v11, v8, Lׅ/kw1;->y:D

    .line 436
    .line 437
    double-to-float v8, v11

    .line 438
    iput v8, v9, Lׅ/jw1;->B:F

    .line 439
    .line 440
    const/4 v8, 0x0

    .line 441
    iput v8, v9, Lׅ/jw1;->В:F

    .line 442
    .line 443
    goto/16 :goto_7

    .line 444
    .line 445
    :cond_11
    const/4 v8, 0x0

    .line 446
    :goto_9
    iget v11, v9, Lׅ/jw1;->B:F

    .line 447
    .line 448
    invoke-static {v11, v7}, Ljava/lang/Math;->min(FF)F

    .line 449
    .line 450
    .line 451
    move-result v7

    .line 452
    iput v7, v9, Lׅ/jw1;->B:F

    .line 453
    .line 454
    const v10, -0x800001

    .line 455
    .line 456
    .line 457
    invoke-static {v7, v10}, Ljava/lang/Math;->max(FF)F

    .line 458
    .line 459
    .line 460
    move-result v7

    .line 461
    iput v7, v9, Lׅ/jw1;->B:F

    .line 462
    .line 463
    invoke-virtual {v9, v7}, Lׅ/jw1;->В(F)V

    .line 464
    .line 465
    .line 466
    if-eqz v8, :cond_17

    .line 467
    .line 468
    iget-object v7, v9, Lׅ/jw1;->y:Ljava/util/ArrayList;

    .line 469
    .line 470
    const/4 v11, 0x0

    .line 471
    iput-boolean v11, v9, Lׅ/jw1;->Х:Z

    .line 472
    .line 473
    sget-object v8, Lׅ/q5;->Х:Ljava/lang/ThreadLocal;

    .line 474
    .line 475
    invoke-virtual {v8}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v10

    .line 479
    if-nez v10, :cond_12

    .line 480
    .line 481
    new-instance v10, Lׅ/q5;

    .line 482
    .line 483
    invoke-direct {v10}, Lׅ/q5;-><init>()V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v8, v10}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    :cond_12
    invoke-virtual {v8}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v8

    .line 493
    check-cast v8, Lׅ/q5;

    .line 494
    .line 495
    iget-object v10, v8, Lׅ/q5;->В:Lׅ/wu1;

    .line 496
    .line 497
    invoke-virtual {v10, v9}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    iget-object v10, v8, Lׅ/q5;->B:Ljava/util/ArrayList;

    .line 501
    .line 502
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 503
    .line 504
    .line 505
    move-result v12

    .line 506
    if-ltz v12, :cond_13

    .line 507
    .line 508
    const/4 v13, 0x0

    .line 509
    invoke-virtual {v10, v12, v13}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    const/4 v10, 0x1

    .line 513
    iput-boolean v10, v8, Lׅ/q5;->х:Z

    .line 514
    .line 515
    :cond_13
    const-wide/16 v12, 0x0

    .line 516
    .line 517
    iput-wide v12, v9, Lׅ/jw1;->X:J

    .line 518
    .line 519
    const/4 v11, 0x0

    .line 520
    iput-boolean v11, v9, Lׅ/jw1;->А:Z

    .line 521
    .line 522
    const/4 v8, 0x0

    .line 523
    :goto_a
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 524
    .line 525
    .line 526
    move-result v9

    .line 527
    if-ge v8, v9, :cond_15

    .line 528
    .line 529
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v9

    .line 533
    if-nez v9, :cond_14

    .line 534
    .line 535
    add-int/lit8 v8, v8, 0x1

    .line 536
    .line 537
    goto :goto_a

    .line 538
    :cond_14
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 543
    .line 544
    .line 545
    new-instance v1, Ljava/lang/ClassCastException;

    .line 546
    .line 547
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 548
    .line 549
    .line 550
    throw v1

    .line 551
    :cond_15
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 552
    .line 553
    .line 554
    move-result v8

    .line 555
    const/16 v22, 0x1

    .line 556
    .line 557
    add-int/lit8 v8, v8, -0x1

    .line 558
    .line 559
    :goto_b
    if-ltz v8, :cond_17

    .line 560
    .line 561
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v9

    .line 565
    if-nez v9, :cond_16

    .line 566
    .line 567
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    :cond_16
    add-int/lit8 v8, v8, -0x1

    .line 571
    .line 572
    goto :goto_b

    .line 573
    :cond_17
    :goto_c
    add-int/lit8 v8, v30, 0x1

    .line 574
    .line 575
    const/4 v7, 0x0

    .line 576
    goto/16 :goto_4

    .line 577
    .line 578
    :cond_18
    iget-boolean v2, v1, Lׅ/q5;->х:Z

    .line 579
    .line 580
    if-eqz v2, :cond_1b

    .line 581
    .line 582
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 583
    .line 584
    .line 585
    move-result v2

    .line 586
    const/16 v22, 0x1

    .line 587
    .line 588
    add-int/lit8 v2, v2, -0x1

    .line 589
    .line 590
    :goto_d
    if-ltz v2, :cond_1a

    .line 591
    .line 592
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    if-nez v3, :cond_19

    .line 597
    .line 598
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    :cond_19
    add-int/lit8 v2, v2, -0x1

    .line 602
    .line 603
    goto :goto_d

    .line 604
    :cond_1a
    const/4 v11, 0x0

    .line 605
    iput-boolean v11, v1, Lׅ/q5;->х:Z

    .line 606
    .line 607
    :cond_1b
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    if-lez v2, :cond_1d

    .line 612
    .line 613
    iget-object v2, v1, Lׅ/q5;->A:Lׅ/ls0;

    .line 614
    .line 615
    if-nez v2, :cond_1c

    .line 616
    .line 617
    new-instance v2, Lׅ/ls0;

    .line 618
    .line 619
    iget-object v3, v1, Lׅ/q5;->А:Lׅ/z4;

    .line 620
    .line 621
    invoke-direct {v2, v3}, Lׅ/ls0;-><init>(Lׅ/z4;)V

    .line 622
    .line 623
    .line 624
    iput-object v2, v1, Lׅ/q5;->A:Lׅ/ls0;

    .line 625
    .line 626
    :cond_1c
    iget-object v1, v1, Lׅ/q5;->A:Lׅ/ls0;

    .line 627
    .line 628
    iget-object v2, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 629
    .line 630
    check-cast v2, Landroid/view/Choreographer;

    .line 631
    .line 632
    iget-object v1, v1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 633
    .line 634
    check-cast v1, Lׅ/p5;

    .line 635
    .line 636
    invoke-virtual {v2, v1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 637
    .line 638
    .line 639
    :cond_1d
    return-void

    .line 640
    nop

    .line 641
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
