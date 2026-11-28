.class public final synthetic LBa/c0;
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
    iput p2, p0, LBa/c0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/c0;->b:Ljava/lang/Object;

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
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const-string v2, "it"

    .line 4
    .line 5
    iget-object v3, p0, LBa/c0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LBa/c0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object v5, p1

    .line 13
    check-cast v5, Ljava/lang/String;

    .line 14
    .line 15
    const-string p0, "query"

    .line 16
    .line 17
    invoke-static {v5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v7, LK9/a;->QUERY:LK9/a;

    .line 21
    .line 22
    const/16 v10, 0x10

    .line 23
    .line 24
    const/4 v11, 0x0

    .line 25
    move-object v4, v3

    .line 26
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v9, 0x0

    .line 30
    move-object v6, v5

    .line 31
    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->doAnthemQuery$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 38
    .line 39
    const-string p0, "$this$DisposableEffect"

    .line 40
    .line 41
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, Lla/I$c;

    .line 45
    .line 46
    check-cast v3, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 47
    .line 48
    invoke-direct {p0, v3}, Lla/I$c;-><init>(Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;)V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_1
    check-cast p1, LE1/j;

    .line 53
    .line 54
    check-cast v3, Ll0/F0;

    .line 55
    .line 56
    invoke-virtual {v3, p1}, Ll0/F0;->b(LE1/j;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_2
    move-object v0, p1

    .line 63
    check-cast v0, LX0/e;

    .line 64
    .line 65
    const-string p0, "$this$Canvas"

    .line 66
    .line 67
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    move p0, v1

    .line 71
    sget-wide v1, LV0/y;->e:J

    .line 72
    .line 73
    check-cast v3, Lz0/q0;

    .line 74
    .line 75
    invoke-interface {v3}, Lz0/W;->a()F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    const/high16 v7, 0x42480000    # 50.0f

    .line 80
    .line 81
    sub-float/2addr p1, v7

    .line 82
    int-to-float p0, p0

    .line 83
    div-float/2addr p1, p0

    .line 84
    invoke-interface {v3}, Lz0/W;->a()F

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    div-float/2addr v4, p0

    .line 89
    invoke-interface {v3}, Lz0/W;->a()F

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    div-float/2addr v3, p0

    .line 94
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    int-to-long v4, p0

    .line 99
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    int-to-long v8, p0

    .line 104
    const/16 p0, 0x20

    .line 105
    .line 106
    shl-long v3, v4, p0

    .line 107
    .line 108
    const-wide v5, 0xffffffffL

    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    and-long/2addr v5, v8

    .line 114
    or-long v10, v3, v5

    .line 115
    .line 116
    new-instance v4, LX0/j;

    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    const/4 v8, 0x0

    .line 121
    const/16 v9, 0x1e

    .line 122
    .line 123
    invoke-direct/range {v4 .. v9}, LX0/j;-><init>(IIFFI)V

    .line 124
    .line 125
    .line 126
    const/4 v7, 0x0

    .line 127
    const/16 v8, 0xf

    .line 128
    .line 129
    const/16 v9, 0x28

    .line 130
    .line 131
    move v3, p1

    .line 132
    move-object v6, v4

    .line 133
    move-wide v4, v10

    .line 134
    invoke-static/range {v0 .. v9}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 135
    .line 136
    .line 137
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :pswitch_3
    check-cast p1, Ljava/lang/Float;

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    check-cast v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 147
    .line 148
    iget p1, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->k:F

    .line 149
    .line 150
    const/high16 v0, 0x3f800000    # 1.0f

    .line 151
    .line 152
    invoke-static {v0, p1, p0}, Lla/f0;->D(FFF)F

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    iget v1, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->j:F

    .line 157
    .line 158
    invoke-static {v0, v1, p0}, Lla/f0;->D(FFF)F

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    sget v1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->c0:F

    .line 163
    .line 164
    sget v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->d0:F

    .line 165
    .line 166
    add-float/2addr v2, v1

    .line 167
    invoke-static {v1, v2, p0}, Lla/f0;->D(FFF)F

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    invoke-virtual {v3, p1}, Landroid/view/View;->setScaleX(F)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v0}, Landroid/view/View;->setScaleY(F)V

    .line 175
    .line 176
    .line 177
    iget-object v1, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 178
    .line 179
    iget-object v2, v1, Lq8/eg;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 180
    .line 181
    invoke-virtual {v2, p0}, Lcom/google/android/material/card/MaterialCardView;->setRadius(F)V

    .line 182
    .line 183
    .line 184
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e0:F

    .line 185
    .line 186
    div-float p1, p0, p1

    .line 187
    .line 188
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    iget-object v1, v1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 197
    .line 198
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/views/MaskingView;->setMaskWidth(Ljava/lang/Integer;)V

    .line 199
    .line 200
    .line 201
    div-float/2addr p0, v0

    .line 202
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/views/MaskingView;->setMaskHeight(Ljava/lang/Integer;)V

    .line 211
    .line 212
    .line 213
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object p0

    .line 216
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 217
    .line 218
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 219
    .line 220
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->S()V

    .line 221
    .line 222
    .line 223
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    return-object p0

    .line 226
    :pswitch_5
    check-cast p1, Landroid/view/View;

    .line 227
    .line 228
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    check-cast v3, Lcom/apple/android/music/common/ReactionsFragment;

    .line 232
    .line 233
    iget-object p0, v3, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 234
    .line 235
    if-eqz p0, :cond_0

    .line 236
    .line 237
    iget-object p0, p0, Lq8/i5;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 238
    .line 239
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 240
    .line 241
    .line 242
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 243
    .line 244
    return-object p0

    .line 245
    :cond_0
    const-string p0, "binding"

    .line 246
    .line 247
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    const/4 p0, 0x0

    .line 251
    throw p0

    .line 252
    :pswitch_6
    check-cast p1, Ljava/lang/String;

    .line 253
    .line 254
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 258
    .line 259
    check-cast v3, Lz0/t0;

    .line 260
    .line 261
    invoke-interface {v3, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 265
    .line 266
    return-object p0

    .line 267
    :pswitch_7
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 268
    .line 269
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 270
    .line 271
    check-cast v3, Lq8/q4;

    .line 272
    .line 273
    invoke-virtual {v3, p1}, Lq8/q4;->s0(Landroid/graphics/drawable/Drawable;)V

    .line 274
    .line 275
    .line 276
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 277
    .line 278
    return-object p0

    .line 279
    :pswitch_8
    move p0, v1

    .line 280
    check-cast p1, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 281
    .line 282
    const-string v1, "item"

    .line 283
    .line 284
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    const-string v2, "getItem(...)"

    .line 292
    .line 293
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    check-cast v3, LY9/f;

    .line 297
    .line 298
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 299
    .line 300
    .line 301
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-ne v2, p0, :cond_2

    .line 306
    .line 307
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    if-eqz p0, :cond_1

    .line 312
    .line 313
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 314
    .line 315
    .line 316
    move-result p0

    .line 317
    if-nez p0, :cond_2

    .line 318
    .line 319
    :cond_1
    move p0, v0

    .line 320
    goto :goto_0

    .line 321
    :cond_2
    const/4 p0, 0x0

    .line 322
    :goto_0
    xor-int/2addr v0, p0

    .line 323
    if-eqz p0, :cond_3

    .line 324
    .line 325
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 330
    .line 331
    .line 332
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 337
    .line 338
    .line 339
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    :cond_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    return-object p0

    .line 351
    :pswitch_9
    check-cast p1, Ljava/lang/String;

    .line 352
    .line 353
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 357
    .line 358
    .line 359
    move-result p0

    .line 360
    check-cast v3, Ljava/lang/String;

    .line 361
    .line 362
    if-eqz p0, :cond_4

    .line 363
    .line 364
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 365
    .line 366
    .line 367
    move-result p0

    .line 368
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    if-ge p0, v0, :cond_5

    .line 373
    .line 374
    move-object p1, v3

    .line 375
    goto :goto_1

    .line 376
    :cond_4
    invoke-static {v3, p1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p1

    .line 380
    :cond_5
    :goto_1
    return-object p1

    .line 381
    :pswitch_a
    move-object v0, p1

    .line 382
    check-cast v0, LX0/e;

    .line 383
    .line 384
    const-string p0, "$this$drawBehind"

    .line 385
    .line 386
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    check-cast v3, LBa/l0;

    .line 390
    .line 391
    iget-object p0, v3, LBa/l0;->b:Loi/a;

    .line 392
    .line 393
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    check-cast p0, Ljava/lang/Number;

    .line 398
    .line 399
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 400
    .line 401
    .line 402
    move-result p0

    .line 403
    invoke-static {p0}, LF3/m;->c(I)J

    .line 404
    .line 405
    .line 406
    move-result-wide p0

    .line 407
    iget-boolean v1, v3, LBa/l0;->a:Z

    .line 408
    .line 409
    if-eqz v1, :cond_6

    .line 410
    .line 411
    sget v1, LBa/j0;->c:F

    .line 412
    .line 413
    goto :goto_2

    .line 414
    :cond_6
    sget v1, LBa/j0;->b:F

    .line 415
    .line 416
    :goto_2
    invoke-static {p0, p1, v1}, LV0/y;->b(JF)J

    .line 417
    .line 418
    .line 419
    move-result-wide v1

    .line 420
    invoke-static {}, LV0/A;->a()[F

    .line 421
    .line 422
    .line 423
    move-result-object p0

    .line 424
    const p1, 0x400ccccd    # 2.2f

    .line 425
    .line 426
    .line 427
    invoke-static {p1, p0}, LV0/A;->b(F[F)V

    .line 428
    .line 429
    .line 430
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 431
    .line 432
    new-instance v7, LV0/B;

    .line 433
    .line 434
    invoke-direct {v7, p0}, LV0/B;-><init>([F)V

    .line 435
    .line 436
    .line 437
    const/4 v6, 0x0

    .line 438
    const/4 v8, 0x0

    .line 439
    const/4 v3, 0x0

    .line 440
    const-wide/16 v4, 0x0

    .line 441
    .line 442
    const/16 v9, 0x5e

    .line 443
    .line 444
    invoke-static/range {v0 .. v9}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 445
    .line 446
    .line 447
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 448
    .line 449
    return-object p0

    .line 450
    nop

    .line 451
    :pswitch_data_0
    .packed-switch 0x0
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
