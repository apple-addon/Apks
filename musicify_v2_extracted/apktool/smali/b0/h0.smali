.class public final synthetic Lb0/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb0/h0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/h0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb0/h0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lb0/h0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lb0/h0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ld0/a;

    .line 7
    .line 8
    invoke-virtual {p1}, Ld0/a;->a()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lb0/j1;->Cut:Lb0/j1;

    .line 12
    .line 13
    iget-object v1, p0, Lb0/h0;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lp0/p0;

    .line 16
    .line 17
    invoke-virtual {v1}, Lp0/p0;->n()LE1/L;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-wide v2, v2, LE1/L;->b:J

    .line 22
    .line 23
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lp0/p0;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    iget-object v2, v1, Lp0/p0;->f:LE1/Z;

    .line 36
    .line 37
    instance-of v2, v2, LE1/D;

    .line 38
    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    iget-object v2, v1, Lp0/p0;->h:Lp1/l0;

    .line 42
    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v2, 0x0

    .line 48
    :goto_0
    new-instance v3, Lp0/u0;

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    invoke-direct {v3, v1, v4}, Lp0/u0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    new-instance v5, Lb9/h;

    .line 55
    .line 56
    iget-object v6, p0, Lb0/h0;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v6, LNj/G;

    .line 59
    .line 60
    invoke-direct {v5, v6, v3}, Lb9/h;-><init>(LNj/G;Loi/l;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lb0/h0;->d:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    new-instance v7, LS/V;

    .line 72
    .line 73
    const/4 v8, 0x3

    .line 74
    invoke-direct {v7, v5, v8, v4}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object v5, p1, Ld0/a;->a:LF/H;

    .line 78
    .line 79
    if-eqz v2, :cond_1

    .line 80
    .line 81
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    invoke-virtual {v3, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    new-instance v8, Le0/d;

    .line 98
    .line 99
    invoke-direct {v8, v2, v3, v0, v7}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v8}, LF/H;->g(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    sget-object v0, Lb0/j1;->Copy:Lb0/j1;

    .line 106
    .line 107
    invoke-virtual {v1}, Lp0/p0;->n()LE1/L;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    iget-wide v2, v2, LE1/L;->b:J

    .line 112
    .line 113
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_2

    .line 118
    .line 119
    iget-object v2, v1, Lp0/p0;->f:LE1/Z;

    .line 120
    .line 121
    instance-of v2, v2, LE1/D;

    .line 122
    .line 123
    if-nez v2, :cond_2

    .line 124
    .line 125
    iget-object v2, v1, Lp0/p0;->h:Lp1/l0;

    .line 126
    .line 127
    if-eqz v2, :cond_2

    .line 128
    .line 129
    const/4 v2, 0x1

    .line 130
    goto :goto_1

    .line 131
    :cond_2
    const/4 v2, 0x0

    .line 132
    :goto_1
    new-instance v3, Lp0/v0;

    .line 133
    .line 134
    invoke-direct {v3, v1, v4}, Lp0/v0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    new-instance v7, Lb9/h;

    .line 138
    .line 139
    invoke-direct {v7, v6, v3}, Lb9/h;-><init>(LNj/G;Loi/l;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    new-instance v8, LS/V;

    .line 147
    .line 148
    const/4 v9, 0x3

    .line 149
    invoke-direct {v8, v7, v9, v4}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    if-eqz v2, :cond_3

    .line 153
    .line 154
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    new-instance v7, Le0/d;

    .line 171
    .line 172
    invoke-direct {v7, v2, v3, v0, v8}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5, v7}, LF/H;->g(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    sget-object v0, Lb0/j1;->Paste:Lb0/j1;

    .line 179
    .line 180
    invoke-virtual {v1}, Lp0/p0;->j()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-eqz v2, :cond_4

    .line 185
    .line 186
    iget-object v2, v1, Lp0/p0;->y:Lz0/C0;

    .line 187
    .line 188
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_4

    .line 199
    .line 200
    iget-object v2, v1, Lp0/p0;->h:Lp1/l0;

    .line 201
    .line 202
    if-eqz v2, :cond_4

    .line 203
    .line 204
    const/4 v2, 0x1

    .line 205
    goto :goto_2

    .line 206
    :cond_4
    const/4 v2, 0x0

    .line 207
    :goto_2
    new-instance v3, Lp0/w0;

    .line 208
    .line 209
    invoke-direct {v3, v1, v4}, Lp0/w0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 210
    .line 211
    .line 212
    new-instance v7, Lb9/h;

    .line 213
    .line 214
    invoke-direct {v7, v6, v3}, Lb9/h;-><init>(LNj/G;Loi/l;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    new-instance v6, LS/V;

    .line 222
    .line 223
    const/4 v8, 0x3

    .line 224
    invoke-direct {v6, v7, v8, v4}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    if-eqz v2, :cond_5

    .line 228
    .line 229
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    invoke-virtual {v3, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    new-instance v7, Le0/d;

    .line 246
    .line 247
    invoke-direct {v7, v2, v3, v0, v6}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v5, v7}, LF/H;->g(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :cond_5
    sget-object v0, Lb0/j1;->SelectAll:Lb0/j1;

    .line 254
    .line 255
    invoke-virtual {v1}, Lp0/p0;->n()LE1/L;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    iget-wide v2, v2, LE1/L;->b:J

    .line 260
    .line 261
    invoke-static {v2, v3}, Lz1/W;->e(J)I

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    invoke-virtual {v1}, Lp0/p0;->n()LE1/L;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    iget-object v3, v3, LE1/L;->a:Lz1/c;

    .line 270
    .line 271
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eq v2, v3, :cond_6

    .line 278
    .line 279
    const/4 v2, 0x1

    .line 280
    goto :goto_3

    .line 281
    :cond_6
    const/4 v2, 0x0

    .line 282
    :goto_3
    new-instance v3, LO4/u;

    .line 283
    .line 284
    const/16 v6, 0xa

    .line 285
    .line 286
    invoke-direct {v3, v1, v6}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 287
    .line 288
    .line 289
    new-instance v6, LF7/l;

    .line 290
    .line 291
    const/16 v7, 0xd

    .line 292
    .line 293
    invoke-direct {v6, v1, v7}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    new-instance v8, LS/V;

    .line 301
    .line 302
    const/4 v9, 0x3

    .line 303
    invoke-direct {v8, v6, v9, v3}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    if-eqz v2, :cond_7

    .line 307
    .line 308
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    invoke-virtual {v7, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    new-instance v6, Le0/d;

    .line 325
    .line 326
    invoke-direct {v6, v2, v3, v0, v8}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v5, v6}, LF/H;->g(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    :cond_7
    sget-object v0, Lb0/j1;->Autofill:Lb0/j1;

    .line 333
    .line 334
    invoke-virtual {v1}, Lp0/p0;->j()Z

    .line 335
    .line 336
    .line 337
    move-result v2

    .line 338
    if-eqz v2, :cond_8

    .line 339
    .line 340
    invoke-virtual {v1}, Lp0/p0;->n()LE1/L;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    iget-wide v2, v2, LE1/L;->b:J

    .line 345
    .line 346
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_8

    .line 351
    .line 352
    const/4 v2, 0x1

    .line 353
    goto :goto_4

    .line 354
    :cond_8
    const/4 v2, 0x0

    .line 355
    :goto_4
    new-instance v3, LF7/m;

    .line 356
    .line 357
    const/16 v6, 0xf

    .line 358
    .line 359
    invoke-direct {v3, v1, v6}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 363
    .line 364
    .line 365
    move-result-object p0

    .line 366
    new-instance v1, LS/V;

    .line 367
    .line 368
    const/4 v6, 0x3

    .line 369
    invoke-direct {v1, v3, v6, v4}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    if-eqz v2, :cond_9

    .line 373
    .line 374
    invoke-virtual {v0}, Lb0/j1;->e()Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    invoke-virtual {v0}, Lb0/j1;->g()I

    .line 379
    .line 380
    .line 381
    move-result v3

    .line 382
    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    invoke-virtual {v0}, Lb0/j1;->a()I

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    new-instance v3, Le0/d;

    .line 391
    .line 392
    invoke-direct {v3, v2, p0, v0, v1}, Le0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;ILoi/l;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v5, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    :cond_9
    invoke-virtual {p1}, Ld0/a;->a()V

    .line 399
    .line 400
    .line 401
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 402
    .line 403
    return-object p0

    .line 404
    :pswitch_0
    check-cast p1, LX0/e;

    .line 405
    .line 406
    iget-object v0, p0, Lb0/h0;->b:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v0, Lb0/U0;

    .line 409
    .line 410
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    if-eqz v1, :cond_f

    .line 415
    .line 416
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 417
    .line 418
    .line 419
    move-result-object p1

    .line 420
    invoke-virtual {p1}, LX0/a$b;->a()LV0/x;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    iget-object v2, v0, Lb0/U0;->A:Lz0/C0;

    .line 425
    .line 426
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    check-cast v2, Lz1/W;

    .line 431
    .line 432
    iget-wide v2, v2, Lz1/W;->a:J

    .line 433
    .line 434
    iget-object v4, v0, Lb0/U0;->B:Lz0/C0;

    .line 435
    .line 436
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    check-cast v4, Lz1/W;

    .line 441
    .line 442
    iget-wide v4, v4, Lz1/W;->a:J

    .line 443
    .line 444
    iget-wide v6, v0, Lb0/U0;->z:J

    .line 445
    .line 446
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 447
    .line 448
    .line 449
    move-result v8

    .line 450
    iget-object v1, v1, Lb0/O1;->a:Lz1/Q;

    .line 451
    .line 452
    iget-object v0, v0, Lb0/U0;->y:LV0/i;

    .line 453
    .line 454
    iget-object v9, p0, Lb0/h0;->d:Ljava/lang/Object;

    .line 455
    .line 456
    check-cast v9, LE1/B;

    .line 457
    .line 458
    if-nez v8, :cond_a

    .line 459
    .line 460
    invoke-virtual {v0, v6, v7}, LV0/i;->c(J)V

    .line 461
    .line 462
    .line 463
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 464
    .line 465
    .line 466
    move-result p0

    .line 467
    invoke-interface {v9, p0}, LE1/B;->b(I)I

    .line 468
    .line 469
    .line 470
    move-result p0

    .line 471
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    invoke-interface {v9, v2}, LE1/B;->b(I)I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    if-eq p0, v2, :cond_e

    .line 480
    .line 481
    invoke-virtual {v1, p0, v2}, Lz1/Q;->j(II)LV0/k;

    .line 482
    .line 483
    .line 484
    move-result-object p0

    .line 485
    invoke-interface {p1, p0, v0}, LV0/x;->o(LV0/X;LV0/W;)V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_6

    .line 489
    .line 490
    :cond_a
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 491
    .line 492
    .line 493
    move-result v2

    .line 494
    if-nez v2, :cond_d

    .line 495
    .line 496
    iget-object p0, v1, Lz1/Q;->a:Lz1/P;

    .line 497
    .line 498
    iget-object p0, p0, Lz1/P;->b:Lz1/X;

    .line 499
    .line 500
    invoke-virtual {p0}, Lz1/X;->b()J

    .line 501
    .line 502
    .line 503
    move-result-wide v2

    .line 504
    new-instance p0, LV0/y;

    .line 505
    .line 506
    invoke-direct {p0, v2, v3}, LV0/y;-><init>(J)V

    .line 507
    .line 508
    .line 509
    const-wide/16 v6, 0x10

    .line 510
    .line 511
    cmp-long v2, v2, v6

    .line 512
    .line 513
    if-nez v2, :cond_b

    .line 514
    .line 515
    const/4 p0, 0x0

    .line 516
    :cond_b
    if-eqz p0, :cond_c

    .line 517
    .line 518
    iget-wide v2, p0, LV0/y;->a:J

    .line 519
    .line 520
    goto :goto_5

    .line 521
    :cond_c
    sget-wide v2, LV0/y;->b:J

    .line 522
    .line 523
    :goto_5
    invoke-static {v2, v3}, LV0/y;->d(J)F

    .line 524
    .line 525
    .line 526
    move-result p0

    .line 527
    const v6, 0x3e4ccccd    # 0.2f

    .line 528
    .line 529
    .line 530
    mul-float/2addr p0, v6

    .line 531
    invoke-static {v2, v3, p0}, LV0/y;->b(JF)J

    .line 532
    .line 533
    .line 534
    move-result-wide v2

    .line 535
    invoke-virtual {v0, v2, v3}, LV0/i;->c(J)V

    .line 536
    .line 537
    .line 538
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 539
    .line 540
    .line 541
    move-result p0

    .line 542
    invoke-interface {v9, p0}, LE1/B;->b(I)I

    .line 543
    .line 544
    .line 545
    move-result p0

    .line 546
    invoke-static {v4, v5}, Lz1/W;->f(J)I

    .line 547
    .line 548
    .line 549
    move-result v2

    .line 550
    invoke-interface {v9, v2}, LE1/B;->b(I)I

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    if-eq p0, v2, :cond_e

    .line 555
    .line 556
    invoke-virtual {v1, p0, v2}, Lz1/Q;->j(II)LV0/k;

    .line 557
    .line 558
    .line 559
    move-result-object p0

    .line 560
    invoke-interface {p1, p0, v0}, LV0/x;->o(LV0/X;LV0/W;)V

    .line 561
    .line 562
    .line 563
    goto :goto_6

    .line 564
    :cond_d
    iget-object p0, p0, Lb0/h0;->c:Ljava/lang/Object;

    .line 565
    .line 566
    check-cast p0, LE1/L;

    .line 567
    .line 568
    iget-wide v2, p0, LE1/L;->b:J

    .line 569
    .line 570
    invoke-static {v2, v3}, Lz1/W;->d(J)Z

    .line 571
    .line 572
    .line 573
    move-result v2

    .line 574
    if-nez v2, :cond_e

    .line 575
    .line 576
    invoke-virtual {v0, v6, v7}, LV0/i;->c(J)V

    .line 577
    .line 578
    .line 579
    iget-wide v2, p0, LE1/L;->b:J

    .line 580
    .line 581
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 582
    .line 583
    .line 584
    move-result p0

    .line 585
    invoke-interface {v9, p0}, LE1/B;->b(I)I

    .line 586
    .line 587
    .line 588
    move-result p0

    .line 589
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 590
    .line 591
    .line 592
    move-result v2

    .line 593
    invoke-interface {v9, v2}, LE1/B;->b(I)I

    .line 594
    .line 595
    .line 596
    move-result v2

    .line 597
    if-eq p0, v2, :cond_e

    .line 598
    .line 599
    invoke-virtual {v1, p0, v2}, Lz1/Q;->j(II)LV0/k;

    .line 600
    .line 601
    .line 602
    move-result-object p0

    .line 603
    invoke-interface {p1, p0, v0}, LV0/x;->o(LV0/X;LV0/W;)V

    .line 604
    .line 605
    .line 606
    :cond_e
    :goto_6
    invoke-static {p1, v1}, Lz1/V;->a(LV0/x;Lz1/Q;)V

    .line 607
    .line 608
    .line 609
    :cond_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 610
    .line 611
    return-object p0

    .line 612
    nop

    .line 613
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
