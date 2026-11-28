.class public final synthetic LAa/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LAa/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LAa/i;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LAa/i;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LAa/i;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LAa/i;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LX0/e;

    .line 13
    .line 14
    const-string p0, "$this$drawScaledContent"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast v3, Lcom/apple/android/music/library3/O;

    .line 20
    .line 21
    check-cast v2, LY0/e;

    .line 22
    .line 23
    invoke-virtual {v3, p1, v2}, Lcom/apple/android/music/library3/O;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    sget p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 36
    .line 37
    check-cast v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x3

    .line 43
    const/4 v4, 0x2

    .line 44
    const/4 v5, 0x1

    .line 45
    const/4 v6, 0x4

    .line 46
    if-eq p0, v5, :cond_1

    .line 47
    .line 48
    const v7, 0x7f0804ff

    .line 49
    .line 50
    .line 51
    if-eq p0, v4, :cond_2

    .line 52
    .line 53
    if-eq p0, p1, :cond_2

    .line 54
    .line 55
    if-eq p0, v6, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const v7, 0x7f0804fe

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const v7, 0x7f0804fd

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_0
    if-eq p0, v5, :cond_5

    .line 66
    .line 67
    const v8, 0x7f1407e9

    .line 68
    .line 69
    .line 70
    if-eq p0, v4, :cond_6

    .line 71
    .line 72
    if-eq p0, p1, :cond_4

    .line 73
    .line 74
    if-eq p0, v6, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const v8, 0x7f14082a

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    const v8, 0x7f1407e8

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_5
    const v8, 0x7f14045e

    .line 86
    .line 87
    .line 88
    :cond_6
    :goto_1
    if-eq p0, v5, :cond_9

    .line 89
    .line 90
    const v5, 0x7f14082f

    .line 91
    .line 92
    .line 93
    if-eq p0, v4, :cond_a

    .line 94
    .line 95
    if-eq p0, p1, :cond_8

    .line 96
    .line 97
    if-eq p0, v6, :cond_7

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_7
    const v5, 0x7f140829

    .line 101
    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_8
    const v5, 0x7f14082d

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_9
    const v5, 0x7f140828

    .line 109
    .line 110
    .line 111
    :cond_a
    :goto_2
    invoke-virtual {v3, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const-string v4, "getString(...)"

    .line 116
    .line 117
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    if-ne p0, v6, :cond_b

    .line 121
    .line 122
    const v5, 0x7f140938

    .line 123
    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_b
    const v5, 0x7f1405cd

    .line 127
    .line 128
    .line 129
    :goto_3
    invoke-virtual {v3, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    new-instance v4, Lcom/apple/android/music/collection2/fragment/h;

    .line 137
    .line 138
    check-cast v2, Landroid/content/Context;

    .line 139
    .line 140
    invoke-direct {v4, v3, p0, v2}, Lcom/apple/android/music/collection2/fragment/h;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;ILandroid/content/Context;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    sget-object v6, Landroidx/databinding/g;->b:Lq8/W2;

    .line 148
    .line 149
    const v9, 0x7f0d01ff

    .line 150
    .line 151
    .line 152
    invoke-static {p0, v9, v1, v0, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    const-string v0, "inflate(...)"

    .line 157
    .line 158
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    check-cast p0, Lq8/X2;

    .line 162
    .line 163
    invoke-virtual {p0, v7}, Lq8/X2;->o0(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v8}, Lq8/X2;->r0(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, p1}, Lq8/X2;->q0(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, v1}, Lq8/X2;->p0(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    new-instance p1, Landroid/view/ContextThemeWrapper;

    .line 176
    .line 177
    const v0, 0x7f15002b

    .line 178
    .line 179
    .line 180
    invoke-direct {p1, v2, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 181
    .line 182
    .line 183
    iget-object v0, v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->g:Landroid/app/AlertDialog;

    .line 184
    .line 185
    if-eqz v0, :cond_c

    .line 186
    .line 187
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 188
    .line 189
    .line 190
    :cond_c
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 191
    .line 192
    invoke-direct {v0, p1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 193
    .line 194
    .line 195
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 196
    .line 197
    invoke-virtual {v0, p0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    const p1, 0x7f1400ee

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, p1, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    new-instance p1, Lcom/apple/android/music/collection2/fragment/m;

    .line 209
    .line 210
    invoke-direct {p1, v4}, Lcom/apple/android/music/collection2/fragment/m;-><init>(Lcom/apple/android/music/collection2/fragment/h;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0, v5, p1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 222
    .line 223
    .line 224
    iput-object p0, v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->g:Landroid/app/AlertDialog;

    .line 225
    .line 226
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 227
    .line 228
    return-object p0

    .line 229
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 230
    .line 231
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->c:I

    .line 232
    .line 233
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;

    .line 237
    .line 238
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    invoke-virtual {p0}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 251
    .line 252
    invoke-virtual {v3, p0, p1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 256
    .line 257
    return-object p0

    .line 258
    :pswitch_2
    check-cast p1, LX0/g;

    .line 259
    .line 260
    const-string p0, "$this$colorBlob"

    .line 261
    .line 262
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    check-cast v3, Lkotlin/Pair;

    .line 266
    .line 267
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    check-cast p0, Ljava/lang/Number;

    .line 272
    .line 273
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 274
    .line 275
    .line 276
    move-result p0

    .line 277
    const v0, -0x41666666    # -0.3f

    .line 278
    .line 279
    .line 280
    mul-float/2addr p0, v0

    .line 281
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    check-cast v0, Ljava/lang/Number;

    .line 286
    .line 287
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    check-cast v2, LTa/f;

    .line 292
    .line 293
    iget-object v1, v2, LTa/f;->c:LTa/b;

    .line 294
    .line 295
    invoke-virtual {v1}, LTa/b;->b()Lkotlin/Pair;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    check-cast v1, Ljava/lang/Number;

    .line 304
    .line 305
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    neg-float v1, v1

    .line 310
    mul-float/2addr v0, v1

    .line 311
    add-float/2addr v0, p0

    .line 312
    const/4 p0, 0x0

    .line 313
    invoke-interface {p1, p0, v0}, LX0/g;->a(FF)V

    .line 314
    .line 315
    .line 316
    iget-object p0, v2, LTa/f;->b:LTa/b;

    .line 317
    .line 318
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    check-cast v0, Ljava/lang/Number;

    .line 327
    .line 328
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    const v1, 0x3f866666    # 1.05f

    .line 333
    .line 334
    .line 335
    mul-float/2addr v0, v1

    .line 336
    invoke-virtual {p0}, LTa/b;->b()Lkotlin/Pair;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    check-cast p0, Ljava/lang/Number;

    .line 345
    .line 346
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 347
    .line 348
    .line 349
    move-result p0

    .line 350
    const v1, 0x3e99999a    # 0.3f

    .line 351
    .line 352
    .line 353
    mul-float/2addr p0, v1

    .line 354
    invoke-interface {p1}, LX0/g;->t()J

    .line 355
    .line 356
    .line 357
    move-result-wide v1

    .line 358
    invoke-interface {p1, v0, p0, v1, v2}, LX0/g;->b(FFJ)V

    .line 359
    .line 360
    .line 361
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 362
    .line 363
    return-object p0

    .line 364
    :pswitch_3
    check-cast p1, LU0/c;

    .line 365
    .line 366
    check-cast v3, LSb/S0;

    .line 367
    .line 368
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    check-cast v2, Ljava/lang/String;

    .line 372
    .line 373
    iget-object p0, v3, LSb/S0;->a:LU/L;

    .line 374
    .line 375
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 376
    .line 377
    .line 378
    move-result-object p1

    .line 379
    invoke-interface {p1}, LU/w;->h()Ljava/util/List;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    check-cast p1, Ljava/lang/Iterable;

    .line 384
    .line 385
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 386
    .line 387
    .line 388
    move-result-object p1

    .line 389
    :cond_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 390
    .line 391
    .line 392
    move-result v4

    .line 393
    if-eqz v4, :cond_e

    .line 394
    .line 395
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v4

    .line 399
    move-object v5, v4

    .line 400
    check-cast v5, LU/l;

    .line 401
    .line 402
    invoke-interface {v5}, LU/l;->getKey()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-eqz v5, :cond_d

    .line 411
    .line 412
    goto :goto_4

    .line 413
    :cond_e
    move-object v4, v1

    .line 414
    :goto_4
    check-cast v4, LU/l;

    .line 415
    .line 416
    if-eqz v4, :cond_f

    .line 417
    .line 418
    invoke-interface {v4}, LU/l;->getIndex()I

    .line 419
    .line 420
    .line 421
    move-result p1

    .line 422
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    :cond_f
    iget-object p1, v3, LSb/S0;->f:Lz0/C0;

    .line 427
    .line 428
    invoke-virtual {p1, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 432
    .line 433
    .line 434
    move-result-object p1

    .line 435
    invoke-interface {p1}, LU/w;->h()Ljava/util/List;

    .line 436
    .line 437
    .line 438
    move-result-object p1

    .line 439
    invoke-virtual {v3}, LSb/S0;->a()Ljava/lang/Integer;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    if-eqz v1, :cond_10

    .line 444
    .line 445
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    invoke-virtual {p0}, LU/L;->h()I

    .line 450
    .line 451
    .line 452
    move-result p0

    .line 453
    sub-int/2addr v0, p0

    .line 454
    :cond_10
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object p0

    .line 458
    check-cast p0, LU/l;

    .line 459
    .line 460
    invoke-interface {p0}, LU/l;->a()I

    .line 461
    .line 462
    .line 463
    move-result p0

    .line 464
    iget-object p1, v3, LSb/S0;->i:Lz0/A0;

    .line 465
    .line 466
    invoke-virtual {p1, p0}, Lz0/q1;->f(I)V

    .line 467
    .line 468
    .line 469
    iget-object p0, v3, LSb/S0;->d:Loi/l;

    .line 470
    .line 471
    invoke-virtual {v3}, LSb/S0;->a()Ljava/lang/Integer;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 479
    .line 480
    return-object p0

    .line 481
    :pswitch_4
    check-cast p1, LU/E;

    .line 482
    .line 483
    const-string p0, "$this$StackedListScreen"

    .line 484
    .line 485
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    check-cast v2, Lcom/apple/android/music/room2/b$c;

    .line 489
    .line 490
    iget-object p0, v2, Lcom/apple/android/music/room2/b$c;->a:Ljava/lang/String;

    .line 491
    .line 492
    move-object v0, v3

    .line 493
    check-cast v0, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 494
    .line 495
    if-nez p0, :cond_12

    .line 496
    .line 497
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 498
    .line 499
    .line 500
    move-result-object p0

    .line 501
    if-eqz p0, :cond_11

    .line 502
    .line 503
    const-string v1, "intent_key_action_bar_title"

    .line 504
    .line 505
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    :cond_11
    move-object v2, v1

    .line 510
    goto :goto_5

    .line 511
    :cond_12
    move-object v2, p0

    .line 512
    :goto_5
    const/4 v3, 0x0

    .line 513
    const/4 v4, 0x0

    .line 514
    const/4 v5, 0x6

    .line 515
    const/4 v6, 0x0

    .line 516
    move-object v1, p1

    .line 517
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/room2/PathRoomFragment;->headers$default(Lcom/apple/android/music/room2/PathRoomFragment;LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 521
    .line 522
    return-object p0

    .line 523
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
