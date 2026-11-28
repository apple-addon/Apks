.class public final LZ2/q1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/content/Context;LX2/k;)Lc3/h;
    .locals 6

    .line 1
    invoke-static {}, Lc3/h;->E()Lc3/h$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, p1, Lg3/n;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lc3/i;->BOX:Lc3/i;

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    instance-of v1, p1, LX2/l;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    sget-object v1, Lc3/i;->BUTTON:Lc3/i;

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_1
    instance-of v1, p1, Lg3/p;

    .line 22
    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    move-object v1, p1

    .line 26
    check-cast v1, Lg3/p;

    .line 27
    .line 28
    iget-object v1, v1, Lg3/p;->d:LX2/s;

    .line 29
    .line 30
    invoke-static {v1}, LZ2/X0;->a(LX2/s;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    sget-object v1, Lc3/i;->RADIO_ROW:Lc3/i;

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_2
    sget-object v1, Lc3/i;->ROW:Lc3/i;

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_3
    instance-of v1, p1, Lg3/o;

    .line 45
    .line 46
    if-eqz v1, :cond_5

    .line 47
    .line 48
    move-object v1, p1

    .line 49
    check-cast v1, Lg3/o;

    .line 50
    .line 51
    iget-object v1, v1, Lg3/o;->d:LX2/s;

    .line 52
    .line 53
    invoke-static {v1}, LZ2/X0;->a(LX2/s;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    sget-object v1, Lc3/i;->RADIO_COLUMN:Lc3/i;

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_4
    sget-object v1, Lc3/i;->COLUMN:Lc3/i;

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_5
    instance-of v1, p1, Ll3/a;

    .line 68
    .line 69
    if-eqz v1, :cond_6

    .line 70
    .line 71
    sget-object v1, Lc3/i;->TEXT:Lc3/i;

    .line 72
    .line 73
    goto/16 :goto_0

    .line 74
    .line 75
    :cond_6
    instance-of v1, p1, Lb3/c;

    .line 76
    .line 77
    if-eqz v1, :cond_7

    .line 78
    .line 79
    sget-object v1, Lc3/i;->LIST_ITEM:Lc3/i;

    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :cond_7
    instance-of v1, p1, Lb3/a;

    .line 84
    .line 85
    if-eqz v1, :cond_8

    .line 86
    .line 87
    sget-object v1, Lc3/i;->LAZY_COLUMN:Lc3/i;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_8
    instance-of v1, p1, LZ2/L;

    .line 91
    .line 92
    if-eqz v1, :cond_9

    .line 93
    .line 94
    sget-object v1, Lc3/i;->ANDROID_REMOTE_VIEWS:Lc3/i;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_9
    instance-of v1, p1, LZ2/M;

    .line 98
    .line 99
    if-eqz v1, :cond_a

    .line 100
    .line 101
    sget-object v1, Lc3/i;->CHECK_BOX:Lc3/i;

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_a
    instance-of v1, p1, Lg3/q;

    .line 105
    .line 106
    if-eqz v1, :cond_b

    .line 107
    .line 108
    sget-object v1, Lc3/i;->SPACER:Lc3/i;

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_b
    instance-of v1, p1, LZ2/T;

    .line 112
    .line 113
    if-eqz v1, :cond_c

    .line 114
    .line 115
    sget-object v1, Lc3/i;->SWITCH:Lc3/i;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_c
    instance-of v1, p1, LX2/n;

    .line 119
    .line 120
    if-eqz v1, :cond_d

    .line 121
    .line 122
    sget-object v1, Lc3/i;->IMAGE:Lc3/i;

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_d
    instance-of v1, p1, LZ2/P;

    .line 126
    .line 127
    if-eqz v1, :cond_e

    .line 128
    .line 129
    sget-object v1, Lc3/i;->LINEAR_PROGRESS_INDICATOR:Lc3/i;

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_e
    instance-of v1, p1, LZ2/N;

    .line 133
    .line 134
    if-eqz v1, :cond_f

    .line 135
    .line 136
    sget-object v1, Lc3/i;->CIRCULAR_PROGRESS_INDICATOR:Lc3/i;

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_f
    instance-of v1, p1, Lb3/d;

    .line 140
    .line 141
    if-eqz v1, :cond_10

    .line 142
    .line 143
    sget-object v1, Lc3/i;->LAZY_VERTICAL_GRID:Lc3/i;

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_10
    instance-of v1, p1, Lb3/f;

    .line 147
    .line 148
    if-eqz v1, :cond_11

    .line 149
    .line 150
    sget-object v1, Lc3/i;->LIST_ITEM:Lc3/i;

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_11
    instance-of v1, p1, LZ2/a1;

    .line 154
    .line 155
    if-eqz v1, :cond_12

    .line 156
    .line 157
    sget-object v1, Lc3/i;->REMOTE_VIEWS_ROOT:Lc3/i;

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_12
    instance-of v1, p1, LZ2/Q;

    .line 161
    .line 162
    if-eqz v1, :cond_13

    .line 163
    .line 164
    sget-object v1, Lc3/i;->RADIO_BUTTON:Lc3/i;

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_13
    instance-of v1, p1, LZ2/S;

    .line 168
    .line 169
    if-eqz v1, :cond_26

    .line 170
    .line 171
    sget-object v1, Lc3/i;->SIZE_BOX:Lc3/i;

    .line 172
    .line 173
    :goto_0
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 174
    .line 175
    .line 176
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 177
    .line 178
    check-cast v2, Lc3/h;

    .line 179
    .line 180
    invoke-static {v2, v1}, Lc3/h;->r(Lc3/h;Lc3/i;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p1}, LX2/k;->a()LX2/s;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    sget-object v2, LZ2/r1;->a:LZ2/r1;

    .line 188
    .line 189
    const/4 v3, 0x0

    .line 190
    invoke-interface {v1, v3, v2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    check-cast v1, Lg3/E;

    .line 195
    .line 196
    if-eqz v1, :cond_14

    .line 197
    .line 198
    iget-object v1, v1, Lg3/E;->a:Lm3/b;

    .line 199
    .line 200
    if-nez v1, :cond_15

    .line 201
    .line 202
    :cond_14
    sget-object v1, Lm3/b$e;->a:Lm3/b$e;

    .line 203
    .line 204
    :cond_15
    invoke-static {v1, p0}, LZ2/q1;->c(Lm3/b;Landroid/content/Context;)Lc3/d;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 209
    .line 210
    .line 211
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 212
    .line 213
    check-cast v2, Lc3/h;

    .line 214
    .line 215
    invoke-static {v2, v1}, Lc3/h;->s(Lc3/h;Lc3/d;)V

    .line 216
    .line 217
    .line 218
    invoke-interface {p1}, LX2/k;->a()LX2/s;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    sget-object v2, LZ2/s1;->a:LZ2/s1;

    .line 223
    .line 224
    invoke-interface {v1, v3, v2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    check-cast v1, Lg3/r;

    .line 229
    .line 230
    if-eqz v1, :cond_16

    .line 231
    .line 232
    iget-object v1, v1, Lg3/r;->a:Lm3/b;

    .line 233
    .line 234
    if-nez v1, :cond_17

    .line 235
    .line 236
    :cond_16
    sget-object v1, Lm3/b$e;->a:Lm3/b$e;

    .line 237
    .line 238
    :cond_17
    invoke-static {v1, p0}, LZ2/q1;->c(Lm3/b;Landroid/content/Context;)Lc3/d;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 243
    .line 244
    .line 245
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 246
    .line 247
    check-cast v2, Lc3/h;

    .line 248
    .line 249
    invoke-static {v2, v1}, Lc3/h;->t(Lc3/h;Lc3/d;)V

    .line 250
    .line 251
    .line 252
    invoke-interface {p1}, LX2/k;->a()LX2/s;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    sget-object v2, LZ2/q1$a;->a:LZ2/q1$a;

    .line 257
    .line 258
    invoke-interface {v1, v3, v2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    const/4 v2, 0x0

    .line 263
    const/4 v4, 0x1

    .line 264
    if-eqz v1, :cond_18

    .line 265
    .line 266
    move v1, v4

    .line 267
    goto :goto_1

    .line 268
    :cond_18
    move v1, v2

    .line 269
    :goto_1
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 270
    .line 271
    .line 272
    iget-object v5, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 273
    .line 274
    check-cast v5, Lc3/h;

    .line 275
    .line 276
    invoke-static {v5, v1}, Lc3/h;->y(Lc3/h;Z)V

    .line 277
    .line 278
    .line 279
    invoke-interface {p1}, LX2/k;->a()LX2/s;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    sget-object v5, LZ2/q1$b;->a:LZ2/q1$b;

    .line 284
    .line 285
    invoke-interface {v1, v3, v5}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    if-eqz v1, :cond_19

    .line 290
    .line 291
    sget-object v1, Lc3/j;->BACKGROUND_NODE:Lc3/j;

    .line 292
    .line 293
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 294
    .line 295
    .line 296
    iget-object v3, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 297
    .line 298
    check-cast v3, Lc3/h;

    .line 299
    .line 300
    invoke-static {v3, v1}, Lc3/h;->x(Lc3/h;Lc3/j;)V

    .line 301
    .line 302
    .line 303
    :cond_19
    instance-of v1, p1, LX2/n;

    .line 304
    .line 305
    if-eqz v1, :cond_1f

    .line 306
    .line 307
    move-object v1, p1

    .line 308
    check-cast v1, LX2/n;

    .line 309
    .line 310
    iget v3, v1, LX2/n;->e:I

    .line 311
    .line 312
    if-ne v3, v4, :cond_1a

    .line 313
    .line 314
    sget-object v3, Lc3/c;->FIT:Lc3/c;

    .line 315
    .line 316
    goto :goto_2

    .line 317
    :cond_1a
    if-nez v3, :cond_1b

    .line 318
    .line 319
    sget-object v3, Lc3/c;->CROP:Lc3/c;

    .line 320
    .line 321
    goto :goto_2

    .line 322
    :cond_1b
    const/4 v5, 0x2

    .line 323
    if-ne v3, v5, :cond_1e

    .line 324
    .line 325
    sget-object v3, Lc3/c;->FILL_BOUNDS:Lc3/c;

    .line 326
    .line 327
    :goto_2
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 328
    .line 329
    .line 330
    iget-object v5, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 331
    .line 332
    check-cast v5, Lc3/h;

    .line 333
    .line 334
    invoke-static {v5, v3}, Lc3/h;->w(Lc3/h;Lc3/c;)V

    .line 335
    .line 336
    .line 337
    invoke-static {v1}, LX2/D;->c(LX2/n;)Z

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    xor-int/2addr v3, v4

    .line 342
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 343
    .line 344
    .line 345
    iget-object v5, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 346
    .line 347
    check-cast v5, Lc3/h;

    .line 348
    .line 349
    invoke-static {v5, v3}, Lc3/h;->A(Lc3/h;Z)V

    .line 350
    .line 351
    .line 352
    iget-object v3, v1, LX2/n;->c:LX2/g;

    .line 353
    .line 354
    if-eqz v3, :cond_1c

    .line 355
    .line 356
    move v3, v4

    .line 357
    goto :goto_3

    .line 358
    :cond_1c
    move v3, v2

    .line 359
    :goto_3
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 360
    .line 361
    .line 362
    iget-object v5, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 363
    .line 364
    check-cast v5, Lc3/h;

    .line 365
    .line 366
    invoke-static {v5, v3}, Lc3/h;->B(Lc3/h;Z)V

    .line 367
    .line 368
    .line 369
    iget-object v1, v1, LX2/n;->d:Ljava/lang/Float;

    .line 370
    .line 371
    if-eqz v1, :cond_1d

    .line 372
    .line 373
    move v2, v4

    .line 374
    :cond_1d
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 375
    .line 376
    .line 377
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 378
    .line 379
    check-cast v1, Lc3/h;

    .line 380
    .line 381
    invoke-static {v1, v2}, Lc3/h;->C(Lc3/h;Z)V

    .line 382
    .line 383
    .line 384
    goto/16 :goto_4

    .line 385
    .line 386
    :cond_1e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 387
    .line 388
    new-instance p1, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    const-string v0, "Unknown content scale "

    .line 391
    .line 392
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    iget v0, v1, LX2/n;->e:I

    .line 396
    .line 397
    invoke-static {v0}, Lg3/m;->a(I)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    throw p0

    .line 416
    :cond_1f
    instance-of v1, p1, Lg3/o;

    .line 417
    .line 418
    if-eqz v1, :cond_20

    .line 419
    .line 420
    move-object v1, p1

    .line 421
    check-cast v1, Lg3/o;

    .line 422
    .line 423
    iget v1, v1, Lg3/o;->f:I

    .line 424
    .line 425
    invoke-static {v1}, LZ2/q1;->e(I)Lc3/e;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 430
    .line 431
    .line 432
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 433
    .line 434
    check-cast v2, Lc3/h;

    .line 435
    .line 436
    invoke-static {v2, v1}, Lc3/h;->u(Lc3/h;Lc3/e;)V

    .line 437
    .line 438
    .line 439
    goto :goto_4

    .line 440
    :cond_20
    instance-of v1, p1, Lg3/p;

    .line 441
    .line 442
    if-eqz v1, :cond_21

    .line 443
    .line 444
    move-object v1, p1

    .line 445
    check-cast v1, Lg3/p;

    .line 446
    .line 447
    iget v1, v1, Lg3/p;->f:I

    .line 448
    .line 449
    invoke-static {v1}, LZ2/q1;->d(I)Lc3/k;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 454
    .line 455
    .line 456
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 457
    .line 458
    check-cast v2, Lc3/h;

    .line 459
    .line 460
    invoke-static {v2, v1}, Lc3/h;->v(Lc3/h;Lc3/k;)V

    .line 461
    .line 462
    .line 463
    goto :goto_4

    .line 464
    :cond_21
    instance-of v1, p1, Lg3/n;

    .line 465
    .line 466
    if-eqz v1, :cond_22

    .line 467
    .line 468
    move-object v1, p1

    .line 469
    check-cast v1, Lg3/n;

    .line 470
    .line 471
    iget-object v2, v1, Lg3/n;->e:Lg3/a;

    .line 472
    .line 473
    iget v2, v2, Lg3/a;->a:I

    .line 474
    .line 475
    invoke-static {v2}, LZ2/q1;->e(I)Lc3/e;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 480
    .line 481
    .line 482
    iget-object v3, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 483
    .line 484
    check-cast v3, Lc3/h;

    .line 485
    .line 486
    invoke-static {v3, v2}, Lc3/h;->u(Lc3/h;Lc3/e;)V

    .line 487
    .line 488
    .line 489
    iget-object v1, v1, Lg3/n;->e:Lg3/a;

    .line 490
    .line 491
    iget v1, v1, Lg3/a;->b:I

    .line 492
    .line 493
    invoke-static {v1}, LZ2/q1;->d(I)Lc3/k;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 498
    .line 499
    .line 500
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 501
    .line 502
    check-cast v2, Lc3/h;

    .line 503
    .line 504
    invoke-static {v2, v1}, Lc3/h;->v(Lc3/h;Lc3/k;)V

    .line 505
    .line 506
    .line 507
    goto :goto_4

    .line 508
    :cond_22
    instance-of v1, p1, Lb3/a;

    .line 509
    .line 510
    if-eqz v1, :cond_23

    .line 511
    .line 512
    move-object v1, p1

    .line 513
    check-cast v1, Lb3/a;

    .line 514
    .line 515
    iget v1, v1, Lb3/b;->e:I

    .line 516
    .line 517
    invoke-static {v1}, LZ2/q1;->e(I)Lc3/e;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 522
    .line 523
    .line 524
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 525
    .line 526
    check-cast v2, Lc3/h;

    .line 527
    .line 528
    invoke-static {v2, v1}, Lc3/h;->u(Lc3/h;Lc3/e;)V

    .line 529
    .line 530
    .line 531
    :cond_23
    :goto_4
    instance-of v1, p1, LX2/p;

    .line 532
    .line 533
    if-eqz v1, :cond_25

    .line 534
    .line 535
    instance-of v1, p1, Lb3/b;

    .line 536
    .line 537
    if-nez v1, :cond_25

    .line 538
    .line 539
    check-cast p1, LX2/p;

    .line 540
    .line 541
    iget-object p1, p1, LX2/p;->c:Ljava/util/ArrayList;

    .line 542
    .line 543
    new-instance v1, Ljava/util/ArrayList;

    .line 544
    .line 545
    const/16 v2, 0xa

    .line 546
    .line 547
    invoke-static {p1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 555
    .line 556
    .line 557
    move-result-object p1

    .line 558
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 559
    .line 560
    .line 561
    move-result v2

    .line 562
    if-eqz v2, :cond_24

    .line 563
    .line 564
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    check-cast v2, LX2/k;

    .line 569
    .line 570
    invoke-static {p0, v2}, LZ2/q1;->a(Landroid/content/Context;LX2/k;)Lc3/h;

    .line 571
    .line 572
    .line 573
    move-result-object v2

    .line 574
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    goto :goto_5

    .line 578
    :cond_24
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 579
    .line 580
    .line 581
    iget-object p0, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 582
    .line 583
    check-cast p0, Lc3/h;

    .line 584
    .line 585
    invoke-static {p0, v1}, Lc3/h;->z(Lc3/h;Ljava/util/ArrayList;)V

    .line 586
    .line 587
    .line 588
    :cond_25
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 589
    .line 590
    .line 591
    move-result-object p0

    .line 592
    check-cast p0, Lc3/h;

    .line 593
    .line 594
    return-object p0

    .line 595
    :cond_26
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 596
    .line 597
    new-instance v0, Ljava/lang/StringBuilder;

    .line 598
    .line 599
    const-string v1, "Unknown element type "

    .line 600
    .line 601
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 605
    .line 606
    .line 607
    move-result-object p1

    .line 608
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object p1

    .line 612
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object p1

    .line 619
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    throw p0
.end method

.method public static final b(I)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "appWidgetLayout-"

    .line 2
    .line 3
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final c(Lm3/b;Landroid/content/Context;)Lc3/d;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    instance-of p0, p0, Lm3/b$b;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lc3/d;->EXPAND:Lc3/d;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lc3/d;->WRAP:Lc3/d;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    invoke-static {p0, p1}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    instance-of p1, p0, Lm3/b$a;

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    sget-object p0, Lc3/d;->EXACT:Lc3/d;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_2
    instance-of p1, p0, Lm3/b$e;

    .line 29
    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    sget-object p0, Lc3/d;->WRAP:Lc3/d;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_3
    instance-of p1, p0, Lm3/b$c;

    .line 36
    .line 37
    if-eqz p1, :cond_4

    .line 38
    .line 39
    sget-object p0, Lc3/d;->FILL:Lc3/d;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_4
    instance-of p0, p0, Lm3/b$b;

    .line 43
    .line 44
    if-eqz p0, :cond_5

    .line 45
    .line 46
    sget-object p0, Lc3/d;->EXPAND:Lc3/d;

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "After resolution, no other type should be present"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public static final d(I)Lc3/k;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lc3/k;->TOP:Lc3/k;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p0, v0, :cond_1

    .line 8
    .line 9
    sget-object p0, Lc3/k;->CENTER_VERTICALLY:Lc3/k;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    const/4 v0, 0x2

    .line 13
    if-ne p0, v0, :cond_2

    .line 14
    .line 15
    sget-object p0, Lc3/k;->BOTTOM:Lc3/k;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v2, "unknown vertical alignment "

    .line 23
    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lg3/a$b;->b(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public static final e(I)Lc3/e;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lc3/e;->START:Lc3/e;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p0, v0, :cond_1

    .line 8
    .line 9
    sget-object p0, Lc3/e;->CENTER_HORIZONTALLY:Lc3/e;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    const/4 v0, 0x2

    .line 13
    if-ne p0, v0, :cond_2

    .line 14
    .line 15
    sget-object p0, Lc3/e;->END:Lc3/e;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v2, "unknown horizontal alignment "

    .line 23
    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lg3/a$a;->b(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method
