.class public final Lb0/P0$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb0/P0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final a(Landroid/view/KeyEvent;)Lb0/N0;
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isAltPressed()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, LE1/M;->b(I)J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    sget-wide v3, Lg1/a;->f:J

    .line 23
    .line 24
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    sget-object v0, Lb0/N0;->SELECT_LINE_LEFT:Lb0/N0;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-wide v3, Lg1/a;->g:J

    .line 34
    .line 35
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    sget-object v0, Lb0/N0;->SELECT_LINE_RIGHT:Lb0/N0;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    sget-wide v3, Lg1/a;->d:J

    .line 45
    .line 46
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    sget-object v0, Lb0/N0;->SELECT_HOME:Lb0/N0;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    sget-wide v3, Lg1/a;->e:J

    .line 56
    .line 57
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_7

    .line 62
    .line 63
    sget-object v0, Lb0/N0;->SELECT_END:Lb0/N0;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isAltPressed()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_7

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    invoke-static {p0}, LE1/M;->b(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    sget-wide v3, Lg1/a;->f:J

    .line 81
    .line 82
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    sget-object v0, Lb0/N0;->LINE_LEFT:Lb0/N0;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    sget-wide v3, Lg1/a;->g:J

    .line 92
    .line 93
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    sget-object v0, Lb0/N0;->LINE_RIGHT:Lb0/N0;

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    sget-wide v3, Lg1/a;->d:J

    .line 103
    .line 104
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-eqz p0, :cond_6

    .line 109
    .line 110
    sget-object v0, Lb0/N0;->HOME:Lb0/N0;

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    sget-wide v3, Lg1/a;->e:J

    .line 114
    .line 115
    invoke-static {v1, v2, v3, v4}, Lg1/a;->a(JJ)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_7

    .line 120
    .line 121
    sget-object v0, Lb0/N0;->END:Lb0/N0;

    .line 122
    .line 123
    :cond_7
    :goto_0
    if-nez v0, :cond_3c

    .line 124
    .line 125
    sget-object p0, Lb0/O0;->a:Lb0/O0$b;

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/4 v1, 0x0

    .line 135
    if-eqz v0, :cond_b

    .line 136
    .line 137
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_b

    .line 142
    .line 143
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    invoke-static {v0}, LE1/M;->b(I)J

    .line 148
    .line 149
    .line 150
    move-result-wide v2

    .line 151
    sget-wide v4, Lg1/a;->f:J

    .line 152
    .line 153
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_8

    .line 158
    .line 159
    sget-object v1, Lb0/N0;->SELECT_LEFT_WORD:Lb0/N0;

    .line 160
    .line 161
    goto/16 :goto_1

    .line 162
    .line 163
    :cond_8
    sget-wide v4, Lg1/a;->g:J

    .line 164
    .line 165
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_9

    .line 170
    .line 171
    sget-object v1, Lb0/N0;->SELECT_RIGHT_WORD:Lb0/N0;

    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_9
    sget-wide v4, Lg1/a;->d:J

    .line 176
    .line 177
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-eqz v0, :cond_a

    .line 182
    .line 183
    sget-object v1, Lb0/N0;->SELECT_PREV_PARAGRAPH:Lb0/N0;

    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :cond_a
    sget-wide v4, Lg1/a;->e:J

    .line 188
    .line 189
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_17

    .line 194
    .line 195
    sget-object v1, Lb0/N0;->SELECT_NEXT_PARAGRAPH:Lb0/N0;

    .line 196
    .line 197
    goto/16 :goto_1

    .line 198
    .line 199
    :cond_b
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_13

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    invoke-static {v0}, LE1/M;->b(I)J

    .line 210
    .line 211
    .line 212
    move-result-wide v2

    .line 213
    sget-wide v4, Lg1/a;->f:J

    .line 214
    .line 215
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_c

    .line 220
    .line 221
    sget-object v1, Lb0/N0;->LEFT_WORD:Lb0/N0;

    .line 222
    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :cond_c
    sget-wide v4, Lg1/a;->g:J

    .line 226
    .line 227
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_d

    .line 232
    .line 233
    sget-object v1, Lb0/N0;->RIGHT_WORD:Lb0/N0;

    .line 234
    .line 235
    goto/16 :goto_1

    .line 236
    .line 237
    :cond_d
    sget-wide v4, Lg1/a;->d:J

    .line 238
    .line 239
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_e

    .line 244
    .line 245
    sget-object v1, Lb0/N0;->PREV_PARAGRAPH:Lb0/N0;

    .line 246
    .line 247
    goto/16 :goto_1

    .line 248
    .line 249
    :cond_e
    sget-wide v4, Lg1/a;->e:J

    .line 250
    .line 251
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-eqz v0, :cond_f

    .line 256
    .line 257
    sget-object v1, Lb0/N0;->NEXT_PARAGRAPH:Lb0/N0;

    .line 258
    .line 259
    goto/16 :goto_1

    .line 260
    .line 261
    :cond_f
    sget-wide v4, Lg1/a;->k:J

    .line 262
    .line 263
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-eqz v0, :cond_10

    .line 268
    .line 269
    sget-object v1, Lb0/N0;->DELETE_PREV_CHAR:Lb0/N0;

    .line 270
    .line 271
    goto/16 :goto_1

    .line 272
    .line 273
    :cond_10
    sget-wide v4, Lg1/a;->t:J

    .line 274
    .line 275
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_11

    .line 280
    .line 281
    sget-object v1, Lb0/N0;->DELETE_NEXT_WORD:Lb0/N0;

    .line 282
    .line 283
    goto :goto_1

    .line 284
    :cond_11
    sget-wide v4, Lg1/a;->s:J

    .line 285
    .line 286
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_12

    .line 291
    .line 292
    sget-object v1, Lb0/N0;->DELETE_PREV_WORD:Lb0/N0;

    .line 293
    .line 294
    goto :goto_1

    .line 295
    :cond_12
    sget-wide v4, Lg1/a;->B:J

    .line 296
    .line 297
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    if-eqz v0, :cond_17

    .line 302
    .line 303
    sget-object v1, Lb0/N0;->DESELECT:Lb0/N0;

    .line 304
    .line 305
    goto :goto_1

    .line 306
    :cond_13
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_15

    .line 311
    .line 312
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    invoke-static {v0}, LE1/M;->b(I)J

    .line 317
    .line 318
    .line 319
    move-result-wide v2

    .line 320
    sget-wide v4, Lg1/a;->v:J

    .line 321
    .line 322
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 323
    .line 324
    .line 325
    move-result v0

    .line 326
    if-eqz v0, :cond_14

    .line 327
    .line 328
    sget-object v1, Lb0/N0;->SELECT_LINE_START:Lb0/N0;

    .line 329
    .line 330
    goto :goto_1

    .line 331
    :cond_14
    sget-wide v4, Lg1/a;->w:J

    .line 332
    .line 333
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-eqz v0, :cond_17

    .line 338
    .line 339
    sget-object v1, Lb0/N0;->SELECT_LINE_END:Lb0/N0;

    .line 340
    .line 341
    goto :goto_1

    .line 342
    :cond_15
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isAltPressed()Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-eqz v0, :cond_17

    .line 347
    .line 348
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    invoke-static {v0}, LE1/M;->b(I)J

    .line 353
    .line 354
    .line 355
    move-result-wide v2

    .line 356
    sget-wide v4, Lg1/a;->s:J

    .line 357
    .line 358
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-eqz v0, :cond_16

    .line 363
    .line 364
    sget-object v1, Lb0/N0;->DELETE_FROM_LINE_START:Lb0/N0;

    .line 365
    .line 366
    goto :goto_1

    .line 367
    :cond_16
    sget-wide v4, Lg1/a;->t:J

    .line 368
    .line 369
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-eqz v0, :cond_17

    .line 374
    .line 375
    sget-object v1, Lb0/N0;->DELETE_TO_LINE_END:Lb0/N0;

    .line 376
    .line 377
    :cond_17
    :goto_1
    if-nez v1, :cond_3b

    .line 378
    .line 379
    iget-object p0, p0, Lb0/O0$b;->a:LMf/c;

    .line 380
    .line 381
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    new-instance v0, Lg1/b;

    .line 385
    .line 386
    invoke-direct {v0, p1}, Lg1/b;-><init>(Landroid/view/KeyEvent;)V

    .line 387
    .line 388
    .line 389
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast p0, Lb0/O0$a;

    .line 392
    .line 393
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Ljava/lang/Boolean;

    .line 398
    .line 399
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    if-eqz v0, :cond_18

    .line 404
    .line 405
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-eqz v0, :cond_18

    .line 410
    .line 411
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 412
    .line 413
    .line 414
    move-result p0

    .line 415
    invoke-static {p0}, LE1/M;->b(I)J

    .line 416
    .line 417
    .line 418
    move-result-wide p0

    .line 419
    sget-wide v0, Lg1/a;->o:J

    .line 420
    .line 421
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 422
    .line 423
    .line 424
    move-result p0

    .line 425
    if-eqz p0, :cond_39

    .line 426
    .line 427
    sget-object p0, Lb0/N0;->REDO:Lb0/N0;

    .line 428
    .line 429
    :goto_2
    move-object v1, p0

    .line 430
    goto/16 :goto_6

    .line 431
    .line 432
    :cond_18
    new-instance v0, Lg1/b;

    .line 433
    .line 434
    invoke-direct {v0, p1}, Lg1/b;-><init>(Landroid/view/KeyEvent;)V

    .line 435
    .line 436
    .line 437
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object p0

    .line 441
    check-cast p0, Ljava/lang/Boolean;

    .line 442
    .line 443
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 444
    .line 445
    .line 446
    move-result p0

    .line 447
    if-eqz p0, :cond_1f

    .line 448
    .line 449
    invoke-static {p1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 450
    .line 451
    .line 452
    move-result-wide p0

    .line 453
    sget-wide v0, Lg1/a;->j:J

    .line 454
    .line 455
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    if-nez v0, :cond_1e

    .line 460
    .line 461
    sget-wide v0, Lg1/a;->x:J

    .line 462
    .line 463
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    if-eqz v0, :cond_19

    .line 468
    .line 469
    goto :goto_3

    .line 470
    :cond_19
    sget-wide v0, Lg1/a;->l:J

    .line 471
    .line 472
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-eqz v0, :cond_1a

    .line 477
    .line 478
    sget-object p0, Lb0/N0;->PASTE:Lb0/N0;

    .line 479
    .line 480
    goto :goto_2

    .line 481
    :cond_1a
    sget-wide v0, Lg1/a;->m:J

    .line 482
    .line 483
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    if-eqz v0, :cond_1b

    .line 488
    .line 489
    sget-object p0, Lb0/N0;->CUT:Lb0/N0;

    .line 490
    .line 491
    goto :goto_2

    .line 492
    :cond_1b
    sget-wide v0, Lg1/a;->i:J

    .line 493
    .line 494
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    if-eqz v0, :cond_1c

    .line 499
    .line 500
    sget-object p0, Lb0/N0;->SELECT_ALL:Lb0/N0;

    .line 501
    .line 502
    goto :goto_2

    .line 503
    :cond_1c
    sget-wide v0, Lg1/a;->n:J

    .line 504
    .line 505
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 506
    .line 507
    .line 508
    move-result v0

    .line 509
    if-eqz v0, :cond_1d

    .line 510
    .line 511
    sget-object p0, Lb0/N0;->REDO:Lb0/N0;

    .line 512
    .line 513
    goto :goto_2

    .line 514
    :cond_1d
    sget-wide v0, Lg1/a;->o:J

    .line 515
    .line 516
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 517
    .line 518
    .line 519
    move-result p0

    .line 520
    if-eqz p0, :cond_39

    .line 521
    .line 522
    sget-object p0, Lb0/N0;->UNDO:Lb0/N0;

    .line 523
    .line 524
    goto :goto_2

    .line 525
    :cond_1e
    :goto_3
    sget-object p0, Lb0/N0;->COPY:Lb0/N0;

    .line 526
    .line 527
    goto :goto_2

    .line 528
    :cond_1f
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 529
    .line 530
    .line 531
    move-result p0

    .line 532
    if-eqz p0, :cond_20

    .line 533
    .line 534
    goto/16 :goto_4

    .line 535
    .line 536
    :cond_20
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 537
    .line 538
    .line 539
    move-result p0

    .line 540
    if-eqz p0, :cond_29

    .line 541
    .line 542
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 543
    .line 544
    .line 545
    move-result p0

    .line 546
    invoke-static {p0}, LE1/M;->b(I)J

    .line 547
    .line 548
    .line 549
    move-result-wide p0

    .line 550
    sget-wide v0, Lg1/a;->f:J

    .line 551
    .line 552
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    if-eqz v0, :cond_21

    .line 557
    .line 558
    sget-object p0, Lb0/N0;->SELECT_LEFT_CHAR:Lb0/N0;

    .line 559
    .line 560
    goto/16 :goto_2

    .line 561
    .line 562
    :cond_21
    sget-wide v0, Lg1/a;->g:J

    .line 563
    .line 564
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    if-eqz v0, :cond_22

    .line 569
    .line 570
    sget-object p0, Lb0/N0;->SELECT_RIGHT_CHAR:Lb0/N0;

    .line 571
    .line 572
    goto/16 :goto_2

    .line 573
    .line 574
    :cond_22
    sget-wide v0, Lg1/a;->d:J

    .line 575
    .line 576
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    if-eqz v0, :cond_23

    .line 581
    .line 582
    sget-object p0, Lb0/N0;->SELECT_UP:Lb0/N0;

    .line 583
    .line 584
    goto/16 :goto_2

    .line 585
    .line 586
    :cond_23
    sget-wide v0, Lg1/a;->e:J

    .line 587
    .line 588
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 589
    .line 590
    .line 591
    move-result v0

    .line 592
    if-eqz v0, :cond_24

    .line 593
    .line 594
    sget-object p0, Lb0/N0;->SELECT_DOWN:Lb0/N0;

    .line 595
    .line 596
    goto/16 :goto_2

    .line 597
    .line 598
    :cond_24
    sget-wide v0, Lg1/a;->C:J

    .line 599
    .line 600
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 601
    .line 602
    .line 603
    move-result v0

    .line 604
    if-eqz v0, :cond_25

    .line 605
    .line 606
    sget-object p0, Lb0/N0;->SELECT_PAGE_UP:Lb0/N0;

    .line 607
    .line 608
    goto/16 :goto_2

    .line 609
    .line 610
    :cond_25
    sget-wide v0, Lg1/a;->D:J

    .line 611
    .line 612
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 613
    .line 614
    .line 615
    move-result v0

    .line 616
    if-eqz v0, :cond_26

    .line 617
    .line 618
    sget-object p0, Lb0/N0;->SELECT_PAGE_DOWN:Lb0/N0;

    .line 619
    .line 620
    goto/16 :goto_2

    .line 621
    .line 622
    :cond_26
    sget-wide v0, Lg1/a;->v:J

    .line 623
    .line 624
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    if-eqz v0, :cond_27

    .line 629
    .line 630
    sget-object p0, Lb0/N0;->SELECT_LINE_START:Lb0/N0;

    .line 631
    .line 632
    goto/16 :goto_2

    .line 633
    .line 634
    :cond_27
    sget-wide v0, Lg1/a;->w:J

    .line 635
    .line 636
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 637
    .line 638
    .line 639
    move-result v0

    .line 640
    if-eqz v0, :cond_28

    .line 641
    .line 642
    sget-object p0, Lb0/N0;->SELECT_LINE_END:Lb0/N0;

    .line 643
    .line 644
    goto/16 :goto_2

    .line 645
    .line 646
    :cond_28
    sget-wide v0, Lg1/a;->x:J

    .line 647
    .line 648
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 649
    .line 650
    .line 651
    move-result p0

    .line 652
    if-eqz p0, :cond_39

    .line 653
    .line 654
    sget-object p0, Lb0/N0;->PASTE:Lb0/N0;

    .line 655
    .line 656
    goto/16 :goto_2

    .line 657
    .line 658
    :cond_29
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 659
    .line 660
    .line 661
    move-result p0

    .line 662
    invoke-static {p0}, LE1/M;->b(I)J

    .line 663
    .line 664
    .line 665
    move-result-wide p0

    .line 666
    sget-wide v0, Lg1/a;->f:J

    .line 667
    .line 668
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    if-eqz v0, :cond_2a

    .line 673
    .line 674
    sget-object p0, Lb0/N0;->LEFT_CHAR:Lb0/N0;

    .line 675
    .line 676
    goto/16 :goto_2

    .line 677
    .line 678
    :cond_2a
    sget-wide v0, Lg1/a;->g:J

    .line 679
    .line 680
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 681
    .line 682
    .line 683
    move-result v0

    .line 684
    if-eqz v0, :cond_2b

    .line 685
    .line 686
    sget-object p0, Lb0/N0;->RIGHT_CHAR:Lb0/N0;

    .line 687
    .line 688
    goto/16 :goto_2

    .line 689
    .line 690
    :cond_2b
    sget-wide v0, Lg1/a;->d:J

    .line 691
    .line 692
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-eqz v0, :cond_2c

    .line 697
    .line 698
    sget-object p0, Lb0/N0;->UP:Lb0/N0;

    .line 699
    .line 700
    goto/16 :goto_2

    .line 701
    .line 702
    :cond_2c
    sget-wide v0, Lg1/a;->e:J

    .line 703
    .line 704
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 705
    .line 706
    .line 707
    move-result v0

    .line 708
    if-eqz v0, :cond_2d

    .line 709
    .line 710
    sget-object p0, Lb0/N0;->DOWN:Lb0/N0;

    .line 711
    .line 712
    goto/16 :goto_2

    .line 713
    .line 714
    :cond_2d
    sget-wide v0, Lg1/a;->h:J

    .line 715
    .line 716
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 717
    .line 718
    .line 719
    move-result v0

    .line 720
    if-eqz v0, :cond_2e

    .line 721
    .line 722
    sget-object p0, Lb0/N0;->CENTER:Lb0/N0;

    .line 723
    .line 724
    goto/16 :goto_2

    .line 725
    .line 726
    :cond_2e
    sget-wide v0, Lg1/a;->C:J

    .line 727
    .line 728
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 729
    .line 730
    .line 731
    move-result v0

    .line 732
    if-eqz v0, :cond_2f

    .line 733
    .line 734
    sget-object p0, Lb0/N0;->PAGE_UP:Lb0/N0;

    .line 735
    .line 736
    goto/16 :goto_2

    .line 737
    .line 738
    :cond_2f
    sget-wide v0, Lg1/a;->D:J

    .line 739
    .line 740
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 741
    .line 742
    .line 743
    move-result v0

    .line 744
    if-eqz v0, :cond_30

    .line 745
    .line 746
    sget-object p0, Lb0/N0;->PAGE_DOWN:Lb0/N0;

    .line 747
    .line 748
    goto/16 :goto_2

    .line 749
    .line 750
    :cond_30
    sget-wide v0, Lg1/a;->v:J

    .line 751
    .line 752
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 753
    .line 754
    .line 755
    move-result v0

    .line 756
    if-eqz v0, :cond_31

    .line 757
    .line 758
    sget-object p0, Lb0/N0;->LINE_START:Lb0/N0;

    .line 759
    .line 760
    goto/16 :goto_2

    .line 761
    .line 762
    :cond_31
    sget-wide v0, Lg1/a;->w:J

    .line 763
    .line 764
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 765
    .line 766
    .line 767
    move-result v0

    .line 768
    if-eqz v0, :cond_32

    .line 769
    .line 770
    sget-object p0, Lb0/N0;->LINE_END:Lb0/N0;

    .line 771
    .line 772
    goto/16 :goto_2

    .line 773
    .line 774
    :cond_32
    sget-wide v0, Lg1/a;->r:J

    .line 775
    .line 776
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 777
    .line 778
    .line 779
    move-result v0

    .line 780
    if-nez v0, :cond_3a

    .line 781
    .line 782
    sget-wide v0, Lg1/a;->E:J

    .line 783
    .line 784
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 785
    .line 786
    .line 787
    move-result v0

    .line 788
    if-eqz v0, :cond_33

    .line 789
    .line 790
    goto :goto_5

    .line 791
    :cond_33
    sget-wide v0, Lg1/a;->s:J

    .line 792
    .line 793
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 794
    .line 795
    .line 796
    move-result v0

    .line 797
    if-eqz v0, :cond_34

    .line 798
    .line 799
    sget-object p0, Lb0/N0;->DELETE_PREV_CHAR:Lb0/N0;

    .line 800
    .line 801
    goto/16 :goto_2

    .line 802
    .line 803
    :cond_34
    sget-wide v0, Lg1/a;->t:J

    .line 804
    .line 805
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 806
    .line 807
    .line 808
    move-result v0

    .line 809
    if-eqz v0, :cond_35

    .line 810
    .line 811
    sget-object p0, Lb0/N0;->DELETE_NEXT_CHAR:Lb0/N0;

    .line 812
    .line 813
    goto/16 :goto_2

    .line 814
    .line 815
    :cond_35
    sget-wide v0, Lg1/a;->A:J

    .line 816
    .line 817
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 818
    .line 819
    .line 820
    move-result v0

    .line 821
    if-eqz v0, :cond_36

    .line 822
    .line 823
    sget-object p0, Lb0/N0;->PASTE:Lb0/N0;

    .line 824
    .line 825
    goto/16 :goto_2

    .line 826
    .line 827
    :cond_36
    sget-wide v0, Lg1/a;->y:J

    .line 828
    .line 829
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 830
    .line 831
    .line 832
    move-result v0

    .line 833
    if-eqz v0, :cond_37

    .line 834
    .line 835
    sget-object p0, Lb0/N0;->CUT:Lb0/N0;

    .line 836
    .line 837
    goto/16 :goto_2

    .line 838
    .line 839
    :cond_37
    sget-wide v0, Lg1/a;->z:J

    .line 840
    .line 841
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 842
    .line 843
    .line 844
    move-result v0

    .line 845
    if-eqz v0, :cond_38

    .line 846
    .line 847
    sget-object p0, Lb0/N0;->COPY:Lb0/N0;

    .line 848
    .line 849
    goto/16 :goto_2

    .line 850
    .line 851
    :cond_38
    sget-wide v0, Lg1/a;->p:J

    .line 852
    .line 853
    invoke-static {p0, p1, v0, v1}, Lg1/a;->a(JJ)Z

    .line 854
    .line 855
    .line 856
    move-result p0

    .line 857
    if-eqz p0, :cond_39

    .line 858
    .line 859
    sget-object p0, Lb0/N0;->TAB:Lb0/N0;

    .line 860
    .line 861
    goto/16 :goto_2

    .line 862
    .line 863
    :cond_39
    :goto_4
    const/4 p0, 0x0

    .line 864
    goto/16 :goto_2

    .line 865
    .line 866
    :cond_3a
    :goto_5
    sget-object p0, Lb0/N0;->NEW_LINE:Lb0/N0;

    .line 867
    .line 868
    goto/16 :goto_2

    .line 869
    .line 870
    :cond_3b
    :goto_6
    return-object v1

    .line 871
    :cond_3c
    return-object v0
.end method
