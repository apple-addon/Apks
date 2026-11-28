.class public final synthetic Lׅ/tm;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/tm;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/tm;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroid/content/Context;

    .line 7
    .line 8
    check-cast p2, Lׅ/t10;

    .line 9
    .line 10
    new-instance v0, Lׅ/q10;

    .line 11
    .line 12
    invoke-direct {v0, p1, p2}, Lׅ/r10;-><init>(Landroid/content/Context;Lׅ/t10;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    check-cast p1, Landroid/content/Context;

    .line 17
    .line 18
    check-cast p2, Lׅ/t10;

    .line 19
    .line 20
    new-instance v0, Lׅ/se0;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2}, Lׅ/se0;-><init>(Landroid/content/Context;Lׅ/t10;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :pswitch_1
    check-cast p1, Ljava/lang/Long;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    check-cast p2, Lׅ/x10;

    .line 33
    .line 34
    const-wide/16 v2, 0x10

    .line 35
    .line 36
    and-long/2addr v0, v2

    .line 37
    const-wide/16 v2, 0x0

    .line 38
    .line 39
    cmp-long p1, v0, v2

    .line 40
    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    sget-object p1, Lׅ/fz0;->B:Lׅ/fz0;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p1, p2, Lׅ/x10;->О:Lׅ/zh0;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    sget-object p1, Lׅ/fz0;->y:Lׅ/fz0;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object p1, Lׅ/p20;->H:Lׅ/mt1;

    .line 56
    .line 57
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 58
    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    sget-object p1, Lׅ/fz0;->x:Lׅ/fz0;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    sget-object p1, Lׅ/fz0;->X:Lׅ/fz0;

    .line 65
    .line 66
    :goto_0
    return-object p1

    .line 67
    :pswitch_2
    check-cast p1, Ljava/lang/Long;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 70
    .line 71
    .line 72
    move-result-wide v0

    .line 73
    check-cast p2, Lׅ/x10;

    .line 74
    .line 75
    const-wide/32 v2, 0x800000

    .line 76
    .line 77
    .line 78
    and-long/2addr v0, v2

    .line 79
    const-wide/16 v2, 0x0

    .line 80
    .line 81
    cmp-long p1, v0, v2

    .line 82
    .line 83
    if-nez p1, :cond_3

    .line 84
    .line 85
    sget-object p1, Lׅ/fz0;->B:Lׅ/fz0;

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    iget-object p1, p2, Lׅ/x10;->с:Lׅ/ci0;

    .line 89
    .line 90
    iget p1, p1, Lׅ/zf0;->А:I

    .line 91
    .line 92
    const/4 p2, -0x2

    .line 93
    if-ne p1, p2, :cond_4

    .line 94
    .line 95
    sget-object p1, Lׅ/fz0;->A:Lׅ/fz0;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    if-nez p1, :cond_5

    .line 99
    .line 100
    sget-object p1, Lׅ/z10;->Н:Lׅ/z10;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object p1, Lׅ/z10;->C:Lׅ/mt1;

    .line 106
    .line 107
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 108
    .line 109
    if-eqz p1, :cond_5

    .line 110
    .line 111
    sget-object p1, Lׅ/fz0;->X:Lׅ/fz0;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_5
    sget-object p1, Lׅ/fz0;->x:Lׅ/fz0;

    .line 115
    .line 116
    :goto_1
    return-object p1

    .line 117
    :pswitch_3
    check-cast p1, Ljava/lang/Long;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 120
    .line 121
    .line 122
    move-result-wide v0

    .line 123
    check-cast p2, Lׅ/x10;

    .line 124
    .line 125
    const-wide/32 v2, 0x2000000

    .line 126
    .line 127
    .line 128
    and-long/2addr v0, v2

    .line 129
    const-wide/16 v2, 0x0

    .line 130
    .line 131
    cmp-long p1, v0, v2

    .line 132
    .line 133
    if-nez p1, :cond_6

    .line 134
    .line 135
    sget-object p1, Lׅ/fz0;->B:Lׅ/fz0;

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_6
    iget-object p1, p2, Lׅ/x10;->f:Lׅ/ci0;

    .line 139
    .line 140
    iget p1, p1, Lׅ/zf0;->А:I

    .line 141
    .line 142
    const/4 p2, 0x1

    .line 143
    if-ne p1, p2, :cond_7

    .line 144
    .line 145
    sget-object p1, Lׅ/fz0;->A:Lׅ/fz0;

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_7
    if-nez p1, :cond_8

    .line 149
    .line 150
    sget-object p1, Lׅ/z10;->Н:Lׅ/z10;

    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    sget-object p1, Lׅ/z10;->С:Lׅ/mt1;

    .line 156
    .line 157
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 158
    .line 159
    if-eqz p1, :cond_8

    .line 160
    .line 161
    sget-object p1, Lׅ/fz0;->X:Lׅ/fz0;

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_8
    sget-object p1, Lׅ/fz0;->x:Lׅ/fz0;

    .line 165
    .line 166
    :goto_2
    return-object p1

    .line 167
    :pswitch_4
    check-cast p1, Ljava/lang/Long;

    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 170
    .line 171
    .line 172
    move-result-wide v0

    .line 173
    check-cast p2, Lׅ/x10;

    .line 174
    .line 175
    const-wide/32 v2, 0x8000000

    .line 176
    .line 177
    .line 178
    and-long/2addr v0, v2

    .line 179
    const-wide/16 v2, 0x0

    .line 180
    .line 181
    cmp-long p1, v0, v2

    .line 182
    .line 183
    if-nez p1, :cond_9

    .line 184
    .line 185
    sget-object p1, Lׅ/fz0;->B:Lׅ/fz0;

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_9
    iget-object p1, p2, Lׅ/x10;->h:Lׅ/ci0;

    .line 189
    .line 190
    iget p1, p1, Lׅ/zf0;->А:I

    .line 191
    .line 192
    const/4 p2, 0x1

    .line 193
    if-ne p1, p2, :cond_a

    .line 194
    .line 195
    sget-object p1, Lׅ/fz0;->A:Lׅ/fz0;

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_a
    if-nez p1, :cond_b

    .line 199
    .line 200
    sget-object p1, Lׅ/z10;->Н:Lׅ/z10;

    .line 201
    .line 202
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    sget-object p1, Lׅ/z10;->с:Lׅ/mt1;

    .line 206
    .line 207
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 208
    .line 209
    if-eqz p1, :cond_b

    .line 210
    .line 211
    sget-object p1, Lׅ/fz0;->X:Lׅ/fz0;

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_b
    sget-object p1, Lׅ/fz0;->x:Lׅ/fz0;

    .line 215
    .line 216
    :goto_3
    return-object p1

    .line 217
    :pswitch_5
    check-cast p1, Ljava/lang/Long;

    .line 218
    .line 219
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 220
    .line 221
    .line 222
    move-result-wide v0

    .line 223
    check-cast p2, Lׅ/x10;

    .line 224
    .line 225
    const-wide/32 v2, 0x4000000

    .line 226
    .line 227
    .line 228
    and-long/2addr v0, v2

    .line 229
    const-wide/16 v2, 0x0

    .line 230
    .line 231
    cmp-long p1, v0, v2

    .line 232
    .line 233
    if-nez p1, :cond_c

    .line 234
    .line 235
    sget-object p1, Lׅ/fz0;->B:Lׅ/fz0;

    .line 236
    .line 237
    goto :goto_4

    .line 238
    :cond_c
    iget-object p1, p2, Lׅ/x10;->g:Lׅ/ci0;

    .line 239
    .line 240
    iget p1, p1, Lׅ/zf0;->А:I

    .line 241
    .line 242
    const/4 p2, 0x1

    .line 243
    if-ne p1, p2, :cond_d

    .line 244
    .line 245
    sget-object p1, Lׅ/fz0;->A:Lׅ/fz0;

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_d
    if-nez p1, :cond_e

    .line 249
    .line 250
    sget-object p1, Lׅ/z10;->Н:Lׅ/z10;

    .line 251
    .line 252
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    sget-object p1, Lׅ/z10;->c:Lׅ/mt1;

    .line 256
    .line 257
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 258
    .line 259
    if-eqz p1, :cond_e

    .line 260
    .line 261
    sget-object p1, Lׅ/fz0;->X:Lׅ/fz0;

    .line 262
    .line 263
    goto :goto_4

    .line 264
    :cond_e
    sget-object p1, Lׅ/fz0;->x:Lׅ/fz0;

    .line 265
    .line 266
    :goto_4
    return-object p1

    .line 267
    :pswitch_6
    check-cast p1, Lcom/maxmpz/dsp/data/Band;

    .line 268
    .line 269
    check-cast p2, Ljava/lang/Integer;

    .line 270
    .line 271
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 272
    .line 273
    .line 274
    move-result p2

    .line 275
    const/4 v0, 0x2

    .line 276
    if-eq p2, v0, :cond_12

    .line 277
    .line 278
    const/4 v1, 0x3

    .line 279
    if-eq p2, v1, :cond_11

    .line 280
    .line 281
    const/4 v0, 0x4

    .line 282
    if-eq p2, v0, :cond_10

    .line 283
    .line 284
    const/4 v0, 0x5

    .line 285
    if-eq p2, v0, :cond_f

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_f
    const/4 p2, 0x1

    .line 289
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 290
    .line 291
    .line 292
    const/16 p2, 0x2134

    .line 293
    .line 294
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 295
    .line 296
    .line 297
    const p2, -0x3f433333    # -5.9f

    .line 298
    .line 299
    .line 300
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 301
    .line 302
    .line 303
    const p2, 0x3f547ae1    # 0.83f

    .line 304
    .line 305
    .line 306
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 307
    .line 308
    .line 309
    const p2, -0x66ff67

    .line 310
    .line 311
    .line 312
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 313
    .line 314
    goto :goto_5

    .line 315
    :cond_10
    const/4 p2, 0x0

    .line 316
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 317
    .line 318
    .line 319
    const/16 p2, 0x38

    .line 320
    .line 321
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 322
    .line 323
    .line 324
    const p2, -0x3eb1999a    # -12.9f

    .line 325
    .line 326
    .line 327
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 328
    .line 329
    .line 330
    const p2, 0x3f866666    # 1.05f

    .line 331
    .line 332
    .line 333
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 334
    .line 335
    .line 336
    const p2, -0x77ef00

    .line 337
    .line 338
    .line 339
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 340
    .line 341
    goto :goto_5

    .line 342
    :cond_11
    invoke-virtual {p1, v0}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 343
    .line 344
    .line 345
    const/16 p2, 0x5aa

    .line 346
    .line 347
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 348
    .line 349
    .line 350
    const/high16 p2, 0x40c00000    # 6.0f

    .line 351
    .line 352
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 353
    .line 354
    .line 355
    const p2, 0x3f82d0e5    # 1.022f

    .line 356
    .line 357
    .line 358
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 359
    .line 360
    .line 361
    const p2, -0xcccd00

    .line 362
    .line 363
    .line 364
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 365
    .line 366
    goto :goto_5

    .line 367
    :cond_12
    invoke-virtual {p1, v0}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 368
    .line 369
    .line 370
    const/16 p2, 0x1f9

    .line 371
    .line 372
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 373
    .line 374
    .line 375
    const/high16 p2, 0x40400000    # 3.0f

    .line 376
    .line 377
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 378
    .line 379
    .line 380
    const p2, 0x3fa8f5c3    # 1.32f

    .line 381
    .line 382
    .line 383
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 384
    .line 385
    .line 386
    const p2, -0x6666cd

    .line 387
    .line 388
    .line 389
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 390
    .line 391
    :goto_5
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 392
    .line 393
    return-object p1

    .line 394
    :pswitch_7
    check-cast p1, Lcom/maxmpz/dsp/data/Band;

    .line 395
    .line 396
    check-cast p2, Ljava/lang/Integer;

    .line 397
    .line 398
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 399
    .line 400
    .line 401
    move-result p2

    .line 402
    const/4 v0, 0x2

    .line 403
    if-eq p2, v0, :cond_15

    .line 404
    .line 405
    const/4 v0, 0x3

    .line 406
    const/4 v1, 0x4

    .line 407
    if-eq p2, v0, :cond_14

    .line 408
    .line 409
    if-eq p2, v1, :cond_13

    .line 410
    .line 411
    goto :goto_6

    .line 412
    :cond_13
    const/4 p2, 0x5

    .line 413
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 414
    .line 415
    .line 416
    const/16 p2, 0x2ee0

    .line 417
    .line 418
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 419
    .line 420
    .line 421
    const p2, -0x3f533333    # -5.4f

    .line 422
    .line 423
    .line 424
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 425
    .line 426
    .line 427
    const p2, 0x3f19999a    # 0.6f

    .line 428
    .line 429
    .line 430
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 431
    .line 432
    .line 433
    const p2, -0x888889

    .line 434
    .line 435
    .line 436
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 437
    .line 438
    goto :goto_6

    .line 439
    :cond_14
    invoke-virtual {p1, v1}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 440
    .line 441
    .line 442
    const/16 p2, 0xc8

    .line 443
    .line 444
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 445
    .line 446
    .line 447
    const p2, -0x3f8ccccd    # -3.8f

    .line 448
    .line 449
    .line 450
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 451
    .line 452
    .line 453
    const p2, 0x3f8147ae    # 1.01f

    .line 454
    .line 455
    .line 456
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 457
    .line 458
    .line 459
    const p2, -0x88ff89

    .line 460
    .line 461
    .line 462
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 463
    .line 464
    goto :goto_6

    .line 465
    :cond_15
    invoke-virtual {p1, v0}, Lcom/maxmpz/dsp/data/Band;->H(I)V

    .line 466
    .line 467
    .line 468
    const/16 p2, 0x5dc

    .line 469
    .line 470
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->X(I)V

    .line 471
    .line 472
    .line 473
    const/high16 p2, 0x41100000    # 9.0f

    .line 474
    .line 475
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->y(F)V

    .line 476
    .line 477
    .line 478
    const p2, 0x3f3851ec    # 0.72f

    .line 479
    .line 480
    .line 481
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->K(F)V

    .line 482
    .line 483
    .line 484
    const p2, -0xaaab00

    .line 485
    .line 486
    .line 487
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 488
    .line 489
    :goto_6
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 490
    .line 491
    return-object p1

    .line 492
    :pswitch_8
    check-cast p1, Lkotlin/Pair;

    .line 493
    .line 494
    check-cast p2, Lkotlin/Pair;

    .line 495
    .line 496
    invoke-virtual {p2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object p2

    .line 500
    check-cast p2, Ljava/lang/String;

    .line 501
    .line 502
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 503
    .line 504
    .line 505
    move-result p2

    .line 506
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object p1

    .line 510
    check-cast p1, Ljava/lang/String;

    .line 511
    .line 512
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 513
    .line 514
    .line 515
    move-result p1

    .line 516
    sub-int/2addr p2, p1

    .line 517
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 518
    .line 519
    .line 520
    move-result-object p1

    .line 521
    return-object p1

    .line 522
    :pswitch_9
    check-cast p1, Ljava/lang/String;

    .line 523
    .line 524
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 525
    .line 526
    const-string v0, "acc"

    .line 527
    .line 528
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    const-string v0, "element"

    .line 532
    .line 533
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 537
    .line 538
    .line 539
    move-result v0

    .line 540
    if-nez v0, :cond_16

    .line 541
    .line 542
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object p1

    .line 546
    goto :goto_7

    .line 547
    :cond_16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 548
    .line 549
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    const-string p1, ", "

    .line 556
    .line 557
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object p1

    .line 567
    :goto_7
    return-object p1

    .line 568
    nop

    .line 569
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
