.class public final synthetic LI/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI/E0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/E0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    iget-object v4, v0, LI/E0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget v0, v0, LI/E0;->a:I

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    move-object/from16 v0, p1

    .line 14
    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    new-instance v1, Lcom/apple/android/music/common/views/b0;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 24
    .line 25
    .line 26
    check-cast v4, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 27
    .line 28
    invoke-virtual {v4, v1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 29
    .line 30
    .line 31
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object v0

    .line 34
    :pswitch_0
    move-object/from16 v0, p1

    .line 35
    .line 36
    check-cast v0, Lz1/c$d;

    .line 37
    .line 38
    iget-object v1, v0, Lz1/c$d;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Lz1/c$a;

    .line 41
    .line 42
    instance-of v2, v1, Lz1/o$b;

    .line 43
    .line 44
    const/16 v5, 0xe

    .line 45
    .line 46
    check-cast v4, Lz1/S;

    .line 47
    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    move-object v2, v1

    .line 51
    check-cast v2, Lz1/o$b;

    .line 52
    .line 53
    iget-object v6, v2, Lz1/o$b;->b:Lz1/S;

    .line 54
    .line 55
    if-nez v6, :cond_0

    .line 56
    .line 57
    new-instance v1, Lz1/o$b;

    .line 58
    .line 59
    iget-object v6, v2, Lz1/o$b;->a:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v2, v2, Lz1/o$b;->c:Lz1/p;

    .line 62
    .line 63
    invoke-direct {v1, v6, v4, v2}, Lz1/o$b;-><init>(Ljava/lang/String;Lz1/S;Lz1/p;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v1, v3, v3, v5}, Lz1/c$d;->a(Lz1/c$d;Lz1/c$a;III)Lz1/c$d;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    instance-of v2, v1, Lz1/o$a;

    .line 72
    .line 73
    if-eqz v2, :cond_1

    .line 74
    .line 75
    check-cast v1, Lz1/o$a;

    .line 76
    .line 77
    iget-object v2, v1, Lz1/o$a;->b:Lz1/S;

    .line 78
    .line 79
    if-nez v2, :cond_1

    .line 80
    .line 81
    new-instance v2, Lz1/o$a;

    .line 82
    .line 83
    iget-object v6, v1, Lz1/o$a;->a:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v1, v1, Lz1/o$a;->c:Lz1/p;

    .line 86
    .line 87
    invoke-direct {v2, v6, v4, v1}, Lz1/o$a;-><init>(Ljava/lang/String;Lz1/S;Lz1/p;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v0, v2, v3, v3, v5}, Lz1/c$d;->a(Lz1/c$d;Lz1/c$a;III)Lz1/c$d;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    :cond_1
    :goto_0
    return-object v0

    .line 95
    :pswitch_1
    move-object/from16 v0, p1

    .line 96
    .line 97
    check-cast v0, Lw1/L;

    .line 98
    .line 99
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 100
    .line 101
    sget-object v1, Lw1/p;->x:Lw1/K;

    .line 102
    .line 103
    sget-object v2, Lw1/H;->a:[Lvi/l;

    .line 104
    .line 105
    const/16 v3, 0x1d

    .line 106
    .line 107
    aget-object v2, v2, v3

    .line 108
    .line 109
    check-cast v4, Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v0, v1, v4}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object v0

    .line 117
    :pswitch_2
    move-object/from16 v0, p1

    .line 118
    .line 119
    check-cast v0, Ljava/util/List;

    .line 120
    .line 121
    check-cast v4, Lo0/o;

    .line 122
    .line 123
    invoke-virtual {v4}, Lo0/o;->s2()Lo0/e;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iget-object v5, v5, Lo0/e;->n:Lz1/Q;

    .line 128
    .line 129
    if-eqz v5, :cond_3

    .line 130
    .line 131
    new-instance v6, Lz1/P;

    .line 132
    .line 133
    iget-object v2, v5, Lz1/Q;->a:Lz1/P;

    .line 134
    .line 135
    iget-object v7, v4, Lo0/o;->M:Lz1/X;

    .line 136
    .line 137
    iget-object v4, v4, Lo0/o;->b0:LV0/C;

    .line 138
    .line 139
    if-eqz v4, :cond_2

    .line 140
    .line 141
    invoke-interface {v4}, LV0/C;->a()J

    .line 142
    .line 143
    .line 144
    move-result-wide v8

    .line 145
    goto :goto_1

    .line 146
    :cond_2
    sget-wide v8, LV0/y;->i:J

    .line 147
    .line 148
    :goto_1
    const/16 v18, 0x0

    .line 149
    .line 150
    const-wide/16 v19, 0x0

    .line 151
    .line 152
    const-wide/16 v10, 0x0

    .line 153
    .line 154
    const/4 v12, 0x0

    .line 155
    const/4 v13, 0x0

    .line 156
    const/4 v14, 0x0

    .line 157
    const-wide/16 v15, 0x0

    .line 158
    .line 159
    const/16 v17, 0x0

    .line 160
    .line 161
    const v21, 0xfffffe

    .line 162
    .line 163
    .line 164
    invoke-static/range {v7 .. v21}, Lz1/X;->e(Lz1/X;JJLD1/p;LD1/n;LD1/f;JLK1/i;IJI)Lz1/X;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    iget-object v13, v2, Lz1/P;->g:LO1/c;

    .line 169
    .line 170
    iget-object v14, v2, Lz1/P;->h:LO1/n;

    .line 171
    .line 172
    iget-object v7, v2, Lz1/P;->a:Lz1/c;

    .line 173
    .line 174
    iget-object v9, v2, Lz1/P;->c:Ljava/util/List;

    .line 175
    .line 176
    iget v10, v2, Lz1/P;->d:I

    .line 177
    .line 178
    iget-boolean v11, v2, Lz1/P;->e:Z

    .line 179
    .line 180
    iget v12, v2, Lz1/P;->f:I

    .line 181
    .line 182
    iget-object v15, v2, Lz1/P;->i:LD1/f$a;

    .line 183
    .line 184
    iget-wide v3, v2, Lz1/P;->j:J

    .line 185
    .line 186
    move-wide/from16 v16, v3

    .line 187
    .line 188
    invoke-direct/range {v6 .. v17}, Lz1/P;-><init>(Lz1/c;Lz1/X;Ljava/util/List;IZILO1/c;LO1/n;LD1/f$a;J)V

    .line 189
    .line 190
    .line 191
    new-instance v2, Lz1/Q;

    .line 192
    .line 193
    iget-object v3, v5, Lz1/Q;->b:Lz1/s;

    .line 194
    .line 195
    iget-wide v4, v5, Lz1/Q;->c:J

    .line 196
    .line 197
    invoke-direct {v2, v6, v3, v4, v5}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 198
    .line 199
    .line 200
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    :cond_3
    if-eqz v2, :cond_4

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_4
    const/4 v1, 0x0

    .line 207
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    return-object v0

    .line 212
    :pswitch_3
    move-object/from16 v0, p1

    .line 213
    .line 214
    check-cast v0, LO1/l;

    .line 215
    .line 216
    iget-wide v0, v0, LO1/l;->a:J

    .line 217
    .line 218
    const-wide v2, 0xffffffffL

    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    and-long/2addr v0, v2

    .line 224
    long-to-int v0, v0

    .line 225
    check-cast v4, Lz0/r0;

    .line 226
    .line 227
    invoke-interface {v4, v0}, Lz0/r0;->f(I)V

    .line 228
    .line 229
    .line 230
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 231
    .line 232
    return-object v0

    .line 233
    :pswitch_4
    check-cast v4, Lcom/apple/android/music/storeapi/model/Account;

    .line 234
    .line 235
    move-object/from16 v0, p1

    .line 236
    .line 237
    check-cast v0, Lcom/apple/android/music/storeapi/model/Account;

    .line 238
    .line 239
    invoke-static {v4, v0}, Lcom/apple/android/music/storeapi/stores/AccountStore;->a(Lcom/apple/android/music/storeapi/model/Account;Lcom/apple/android/music/storeapi/model/Account;)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    return-object v0

    .line 248
    :pswitch_5
    move-object/from16 v0, p1

    .line 249
    .line 250
    check-cast v0, Ljava/util/List;

    .line 251
    .line 252
    check-cast v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 253
    .line 254
    iget-object v3, v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->u0:Lcom/apple/android/music/player/b;

    .line 255
    .line 256
    const-string v5, "itemTouchHelper"

    .line 257
    .line 258
    if-eqz v3, :cond_a

    .line 259
    .line 260
    iget-object v3, v3, Lcom/apple/android/music/player/b;->C:Lcom/apple/android/music/player/z0;

    .line 261
    .line 262
    if-eqz v3, :cond_6

    .line 263
    .line 264
    const-string v6, "null cannot be cast to non-null type com.apple.android.music.player.NewUpNextTouchCallback"

    .line 265
    .line 266
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    iget-boolean v3, v3, Lcom/apple/android/music/player/z0;->l:Z

    .line 270
    .line 271
    if-nez v3, :cond_6

    .line 272
    .line 273
    iget-object v1, v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 274
    .line 275
    if-eqz v1, :cond_5

    .line 276
    .line 277
    invoke-virtual {v1, v0}, Lea/a;->x(Ljava/util/List;)V

    .line 278
    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_5
    const-string v0, "adapter"

    .line 282
    .line 283
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    throw v2

    .line 287
    :cond_6
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->u0:Lcom/apple/android/music/player/b;

    .line 288
    .line 289
    if-eqz v0, :cond_9

    .line 290
    .line 291
    iget-object v0, v0, Lcom/apple/android/music/player/b;->C:Lcom/apple/android/music/player/z0;

    .line 292
    .line 293
    if-eqz v0, :cond_7

    .line 294
    .line 295
    move-object v2, v0

    .line 296
    :cond_7
    if-eqz v2, :cond_8

    .line 297
    .line 298
    iput-boolean v1, v2, Lcom/apple/android/music/player/z0;->H:Z

    .line 299
    .line 300
    :cond_8
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 301
    .line 302
    return-object v0

    .line 303
    :cond_9
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw v2

    .line 307
    :cond_a
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    throw v2

    .line 311
    :pswitch_6
    move-object/from16 v0, p1

    .line 312
    .line 313
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 314
    .line 315
    sget v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 316
    .line 317
    const-string v1, "itemToRemove"

    .line 318
    .line 319
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    check-cast v4, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 323
    .line 324
    invoke-virtual {v4, v0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->A1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 325
    .line 326
    .line 327
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 328
    .line 329
    return-object v0

    .line 330
    :pswitch_7
    move-object/from16 v0, p1

    .line 331
    .line 332
    check-cast v0, Landroid/view/View;

    .line 333
    .line 334
    sget-object v0, Lcom/apple/android/music/common/views/CustomTextView;->T:Lcom/apple/android/music/common/views/CustomTextView$c;

    .line 335
    .line 336
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 337
    .line 338
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/CustomTextView;->i()V

    .line 339
    .line 340
    .line 341
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    return-object v0

    .line 344
    :pswitch_8
    move-object/from16 v1, p1

    .line 345
    .line 346
    check-cast v1, LX0/c;

    .line 347
    .line 348
    const-string v0, "$this$drawWithContent"

    .line 349
    .line 350
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 354
    .line 355
    .line 356
    const/4 v9, 0x0

    .line 357
    const/4 v10, 0x6

    .line 358
    move-object v2, v4

    .line 359
    check-cast v2, LV0/v;

    .line 360
    .line 361
    const-wide/16 v3, 0x0

    .line 362
    .line 363
    const-wide/16 v5, 0x0

    .line 364
    .line 365
    const/4 v7, 0x0

    .line 366
    const/4 v8, 0x0

    .line 367
    const/16 v11, 0x3e

    .line 368
    .line 369
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 370
    .line 371
    .line 372
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 373
    .line 374
    return-object v0

    .line 375
    :pswitch_9
    move-object/from16 v0, p1

    .line 376
    .line 377
    check-cast v0, Ldk/a;

    .line 378
    .line 379
    const-string v1, "$this$buildSerialDescriptor"

    .line 380
    .line 381
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    sget-object v1, Lfk/o0;->b:Lfk/g0;

    .line 385
    .line 386
    const-string v2, "type"

    .line 387
    .line 388
    const/16 v3, 0xc

    .line 389
    .line 390
    invoke-static {v0, v2, v1, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 391
    .line 392
    .line 393
    new-instance v1, Ljava/lang/StringBuilder;

    .line 394
    .line 395
    const-string v2, "kotlinx.serialization.Polymorphic<"

    .line 396
    .line 397
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    check-cast v4, Lbk/f;

    .line 401
    .line 402
    iget-object v2, v4, Lbk/f;->a:Lvi/d;

    .line 403
    .line 404
    invoke-interface {v2}, Lvi/d;->i()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v2

    .line 408
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    const/16 v2, 0x3e

    .line 412
    .line 413
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    sget-object v2, Ldk/i$a;->a:Ldk/i$a;

    .line 421
    .line 422
    const/4 v5, 0x0

    .line 423
    new-array v5, v5, [Ldk/e;

    .line 424
    .line 425
    invoke-static {v1, v2, v5}, Ldk/h;->d(Ljava/lang/String;Ldk/i;[Ldk/e;)Ldk/f;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    const-string v2, "value"

    .line 430
    .line 431
    invoke-static {v0, v2, v1, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 432
    .line 433
    .line 434
    iget-object v1, v4, Lbk/f;->b:Ljava/util/List;

    .line 435
    .line 436
    const-string v2, "<set-?>"

    .line 437
    .line 438
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    iput-object v1, v0, Ldk/a;->b:Ljava/util/List;

    .line 442
    .line 443
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 444
    .line 445
    return-object v0

    .line 446
    :pswitch_a
    move-object/from16 v0, p1

    .line 447
    .line 448
    check-cast v0, Lz0/S;

    .line 449
    .line 450
    const-string v1, "$this$DisposableEffect"

    .line 451
    .line 452
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    new-instance v0, LUa/I;

    .line 456
    .line 457
    check-cast v4, Ljava/util/Map;

    .line 458
    .line 459
    invoke-direct {v0, v4}, LUa/I;-><init>(Ljava/util/Map;)V

    .line 460
    .line 461
    .line 462
    return-object v0

    .line 463
    :pswitch_b
    move-object/from16 v0, p1

    .line 464
    .line 465
    check-cast v0, Lz0/S;

    .line 466
    .line 467
    new-instance v0, LI/O0;

    .line 468
    .line 469
    check-cast v4, LI/C0;

    .line 470
    .line 471
    invoke-direct {v0, v4}, LI/O0;-><init>(LI/C0;)V

    .line 472
    .line 473
    .line 474
    return-object v0

    .line 475
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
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
