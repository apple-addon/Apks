.class public final Lpc/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lpc/D$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/D;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/D;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Lpc/D;->a:Ljava/lang/String;

    .line 28
    .line 29
    if-nez p1, :cond_b

    .line 30
    .line 31
    sget-object p1, Lpc/F;->Companion:Lpc/F$a;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const p1, 0x685db4d3

    .line 37
    .line 38
    .line 39
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    sget-object p1, LX2/j;->a:Lz0/E1;

    .line 43
    .line 44
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, LO1/h;

    .line 49
    .line 50
    iget-wide p1, p1, LO1/h;->a:J

    .line 51
    .line 52
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {}, Lpc/F;->t()F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-ltz v0, :cond_3

    .line 65
    .line 66
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-static {}, Lpc/F;->e()F

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-ltz v0, :cond_3

    .line 79
    .line 80
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-static {}, Lpc/F;->p()F

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-ltz p1, :cond_2

    .line 93
    .line 94
    sget-object p1, Lpc/F;->Row:Lpc/F;

    .line 95
    .line 96
    goto/16 :goto_1

    .line 97
    .line 98
    :cond_2
    sget-object p1, Lpc/F;->RowNoText:Lpc/F;

    .line 99
    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :cond_3
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    invoke-static {}, Lpc/F;->u()F

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-ltz v0, :cond_5

    .line 115
    .line 116
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-static {}, Lpc/F;->g()F

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-ltz v0, :cond_5

    .line 129
    .line 130
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    invoke-static {}, Lpc/F;->n()F

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-ltz p1, :cond_4

    .line 143
    .line 144
    sget-object p1, Lpc/F;->RowSmaller:Lpc/F;

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_4
    sget-object p1, Lpc/F;->RowSmallerNoText:Lpc/F;

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_5
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    invoke-static {}, Lpc/F;->r()F

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-ltz v0, :cond_6

    .line 163
    .line 164
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    invoke-static {}, Lpc/F;->a()F

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-ltz v0, :cond_6

    .line 177
    .line 178
    sget-object p1, Lpc/F;->ScrollingGrid:Lpc/F;

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_6
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    invoke-static {}, Lpc/F;->s()F

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-ltz v0, :cond_7

    .line 194
    .line 195
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    invoke-static {}, Lpc/F;->q()F

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-ltz v0, :cond_7

    .line 208
    .line 209
    sget-object p1, Lpc/F;->ScrollingGridSmaller:Lpc/F;

    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_7
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    invoke-static {}, Lpc/F;->v()F

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    invoke-static {v0, v1}, LO1/f;->a(FF)I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-ltz v0, :cond_8

    .line 225
    .line 226
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    invoke-static {}, Lpc/F;->o()F

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    if-ltz p1, :cond_8

    .line 239
    .line 240
    sget-object p1, Lpc/F;->RowSmallest:Lpc/F;

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_8
    sget-object p1, Lpc/F;->ScrollingList:Lpc/F;

    .line 244
    .line 245
    :goto_1
    invoke-interface {v4}, Lz0/n;->J()V

    .line 246
    .line 247
    .line 248
    iget-object v0, p0, Lpc/D;->b:Ljava/util/ArrayList;

    .line 249
    .line 250
    const/4 p0, 0x6

    .line 251
    if-eqz v0, :cond_9

    .line 252
    .line 253
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result p2

    .line 257
    goto :goto_2

    .line 258
    :cond_9
    move p2, p0

    .line 259
    :goto_2
    invoke-static {p2, p0}, Ljava/lang/Math;->min(II)I

    .line 260
    .line 261
    .line 262
    move-result p0

    .line 263
    const/4 p2, 0x1

    .line 264
    if-ge p0, p2, :cond_a

    .line 265
    .line 266
    move p0, p2

    .line 267
    :cond_a
    sget-object p2, Lpc/D$a;->a:[I

    .line 268
    .line 269
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    aget p1, p2, p1

    .line 274
    .line 275
    packed-switch p1, :pswitch_data_0

    .line 276
    .line 277
    .line 278
    const p0, 0x8934785

    .line 279
    .line 280
    .line 281
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v4}, Lz0/n;->J()V

    .line 285
    .line 286
    .line 287
    new-instance p0, Lai/n;

    .line 288
    .line 289
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 290
    .line 291
    .line 292
    throw p0

    .line 293
    :pswitch_0
    const p0, 0x893ed1f

    .line 294
    .line 295
    .line 296
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 297
    .line 298
    .line 299
    const/4 p0, 0x0

    .line 300
    invoke-static {v0, v4, p0}, Lpc/E;->c(Ljava/util/ArrayList;Lz0/n;I)V

    .line 301
    .line 302
    .line 303
    invoke-interface {v4}, Lz0/n;->J()V

    .line 304
    .line 305
    .line 306
    goto/16 :goto_3

    .line 307
    .line 308
    :pswitch_1
    const p0, 0x893d9c1

    .line 309
    .line 310
    .line 311
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 312
    .line 313
    .line 314
    sget v1, Loc/b;->D:F

    .line 315
    .line 316
    const/4 v2, 0x1

    .line 317
    const/4 v3, 0x0

    .line 318
    const/16 v5, 0x1b0

    .line 319
    .line 320
    const/16 v6, 0x8

    .line 321
    .line 322
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 323
    .line 324
    .line 325
    invoke-interface {v4}, Lz0/n;->J()V

    .line 326
    .line 327
    .line 328
    goto/16 :goto_3

    .line 329
    .line 330
    :pswitch_2
    const p0, 0x893c5fc

    .line 331
    .line 332
    .line 333
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 334
    .line 335
    .line 336
    sget v1, Loc/b;->C:F

    .line 337
    .line 338
    const/4 v2, 0x1

    .line 339
    const/4 v3, 0x0

    .line 340
    const/16 v5, 0x1b0

    .line 341
    .line 342
    const/16 v6, 0x8

    .line 343
    .line 344
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 345
    .line 346
    .line 347
    invoke-interface {v4}, Lz0/n;->J()V

    .line 348
    .line 349
    .line 350
    goto :goto_3

    .line 351
    :pswitch_3
    const p1, 0x893a86c

    .line 352
    .line 353
    .line 354
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 355
    .line 356
    .line 357
    sget v1, Loc/b;->z:F

    .line 358
    .line 359
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    const/4 v2, 0x0

    .line 364
    const/16 v5, 0x1b0

    .line 365
    .line 366
    const/4 v6, 0x0

    .line 367
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 368
    .line 369
    .line 370
    invoke-interface {v4}, Lz0/n;->J()V

    .line 371
    .line 372
    .line 373
    goto :goto_3

    .line 374
    :pswitch_4
    const p1, 0x893936f

    .line 375
    .line 376
    .line 377
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 378
    .line 379
    .line 380
    sget v1, Loc/b;->D:F

    .line 381
    .line 382
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    const/4 v2, 0x0

    .line 387
    const/16 v5, 0x1b0

    .line 388
    .line 389
    const/4 v6, 0x0

    .line 390
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 391
    .line 392
    .line 393
    invoke-interface {v4}, Lz0/n;->J()V

    .line 394
    .line 395
    .line 396
    goto :goto_3

    .line 397
    :pswitch_5
    const p1, 0x8937dee

    .line 398
    .line 399
    .line 400
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 401
    .line 402
    .line 403
    sget v1, Loc/b;->D:F

    .line 404
    .line 405
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    const/4 v2, 0x1

    .line 410
    const/16 v5, 0x1b0

    .line 411
    .line 412
    const/4 v6, 0x0

    .line 413
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 414
    .line 415
    .line 416
    invoke-interface {v4}, Lz0/n;->J()V

    .line 417
    .line 418
    .line 419
    goto :goto_3

    .line 420
    :pswitch_6
    const p1, 0x89369aa

    .line 421
    .line 422
    .line 423
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 424
    .line 425
    .line 426
    sget v1, Loc/b;->C:F

    .line 427
    .line 428
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    const/4 v2, 0x0

    .line 433
    const/16 v5, 0x1b0

    .line 434
    .line 435
    const/4 v6, 0x0

    .line 436
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 437
    .line 438
    .line 439
    invoke-interface {v4}, Lz0/n;->J()V

    .line 440
    .line 441
    .line 442
    goto :goto_3

    .line 443
    :pswitch_7
    const p1, 0x89355a9

    .line 444
    .line 445
    .line 446
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 447
    .line 448
    .line 449
    sget v1, Loc/b;->C:F

    .line 450
    .line 451
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    const/4 v2, 0x1

    .line 456
    const/16 v5, 0x1b0

    .line 457
    .line 458
    const/4 v6, 0x0

    .line 459
    invoke-static/range {v0 .. v6}, Lpc/E;->b(Ljava/util/List;FZLjava/lang/Integer;Lz0/n;II)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v4}, Lz0/n;->J()V

    .line 463
    .line 464
    .line 465
    :cond_b
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 466
    .line 467
    return-object p0

    .line 468
    nop

    .line 469
    :pswitch_data_0
    .packed-switch 0x1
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
