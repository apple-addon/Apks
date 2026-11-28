.class public final synthetic LO4/D;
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
    iput p2, p0, LO4/D;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO4/D;->b:Ljava/lang/Object;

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
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    const-wide v3, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/16 v5, 0x20

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    iget-object v7, v0, LO4/D;->b:Ljava/lang/Object;

    .line 14
    .line 15
    iget v0, v0, LO4/D;->a:I

    .line 16
    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    move-object/from16 v0, p1

    .line 21
    .line 22
    check-cast v0, LX0/e;

    .line 23
    .line 24
    const-string v1, "$this$record"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast v7, LX0/c;

    .line 30
    .line 31
    invoke-interface {v7}, LX0/c;->Z1()V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object v0

    .line 37
    :pswitch_0
    move-object/from16 v0, p1

    .line 38
    .line 39
    check-cast v0, LX0/e;

    .line 40
    .line 41
    invoke-interface {v0}, LX0/e;->E1()LX0/a$b;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v0}, LX0/e;->c()J

    .line 50
    .line 51
    .line 52
    move-result-wide v8

    .line 53
    shr-long/2addr v8, v5

    .line 54
    long-to-int v2, v8

    .line 55
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    float-to-int v2, v2

    .line 60
    invoke-interface {v0}, LX0/e;->c()J

    .line 61
    .line 62
    .line 63
    move-result-wide v8

    .line 64
    and-long/2addr v3, v8

    .line 65
    long-to-int v0, v3

    .line 66
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    float-to-int v0, v0

    .line 71
    check-cast v7, Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    invoke-virtual {v7, v6, v6, v2, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 74
    .line 75
    .line 76
    invoke-static {v1}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v7, v0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 81
    .line 82
    .line 83
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object v0

    .line 86
    :pswitch_1
    check-cast v7, Loi/p;

    .line 87
    .line 88
    move-object/from16 v0, p1

    .line 89
    .line 90
    check-cast v0, LH/q;

    .line 91
    .line 92
    invoke-static {v7, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->c(Loi/p;LH/q;)LH/b0;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :pswitch_2
    move-object/from16 v0, p1

    .line 98
    .line 99
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;

    .line 100
    .line 101
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 102
    .line 103
    check-cast v7, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 104
    .line 105
    iget-object v11, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;->a:Ljava/lang/String;

    .line 106
    .line 107
    iget-boolean v3, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;->c:Z

    .line 108
    .line 109
    iget v12, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;->b:I

    .line 110
    .line 111
    if-eqz v3, :cond_2

    .line 112
    .line 113
    invoke-interface {v7}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    if-eqz v0, :cond_1

    .line 118
    .line 119
    invoke-virtual {v7}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    if-eqz v3, :cond_0

    .line 128
    .line 129
    invoke-static {v3}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    new-instance v4, Lcom/apple/android/music/utils/m0;

    .line 134
    .line 135
    invoke-direct {v4, v0, v11, v12, v1}, Lcom/apple/android/music/utils/m0;-><init>(LJ4/x;Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v3, v1, v1, v4, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    :cond_0
    if-eqz v1, :cond_3

    .line 143
    .line 144
    new-instance v0, LDc/a;

    .line 145
    .line 146
    const/4 v2, 0x7

    .line 147
    invoke-direct {v0, v2}, LDc/a;-><init>(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_1
    invoke-static {}, LC3/k;->e()V

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_2
    new-instance v14, Lcom/apple/android/music/player/fragment/S;

    .line 159
    .line 160
    invoke-direct {v14, v7}, Lcom/apple/android/music/player/fragment/S;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 161
    .line 162
    .line 163
    iget-object v0, v7, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 164
    .line 165
    iget-object v13, v0, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 166
    .line 167
    invoke-virtual {v7}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    invoke-virtual {v7}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    const-string v0, "recycler"

    .line 176
    .line 177
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v0, "owner"

    .line 181
    .line 182
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    if-eqz v9, :cond_3

    .line 186
    .line 187
    invoke-static {v10}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    new-instance v8, Lcom/apple/android/music/utils/p0;

    .line 192
    .line 193
    const/4 v15, 0x0

    .line 194
    invoke-direct/range {v8 .. v15}, Lcom/apple/android/music/utils/p0;-><init>(Landroidx/fragment/app/t;Landroidx/lifecycle/C;Ljava/lang/String;ILandroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/player/fragment/S;Lkotlin/coroutines/Continuation;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v0, v1, v1, v8, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    new-instance v1, LI/h1;

    .line 202
    .line 203
    invoke-direct {v1, v2}, LI/h1;-><init>(I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 207
    .line 208
    .line 209
    :cond_3
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object v0

    .line 212
    :pswitch_3
    check-cast v7, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 213
    .line 214
    move-object/from16 v0, p1

    .line 215
    .line 216
    check-cast v0, Landroid/view/MenuItem;

    .line 217
    .line 218
    invoke-static {v7, v0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->r1(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroid/view/MenuItem;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    return-object v0

    .line 227
    :pswitch_4
    move-object/from16 v0, p1

    .line 228
    .line 229
    check-cast v0, Ljava/util/List;

    .line 230
    .line 231
    check-cast v7, Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 232
    .line 233
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 234
    .line 235
    .line 236
    invoke-static {v6, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    check-cast v2, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 241
    .line 242
    if-eqz v2, :cond_4

    .line 243
    .line 244
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getName()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    :cond_4
    iget-object v2, v7, Lcom/apple/android/music/common/views/EmojiSearchFragment;->b:Lcom/apple/android/music/common/views/X;

    .line 248
    .line 249
    if-eqz v2, :cond_6

    .line 250
    .line 251
    iput-object v0, v2, Lcom/apple/android/music/common/views/X;->e:Ljava/util/List;

    .line 252
    .line 253
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 254
    .line 255
    .line 256
    iget-object v0, v7, Lcom/apple/android/music/common/views/EmojiSearchFragment;->a:Lq8/w3;

    .line 257
    .line 258
    if-eqz v0, :cond_5

    .line 259
    .line 260
    iget-object v0, v0, Lq8/w3;->X:Landroidx/recyclerview/widget/RecyclerView;

    .line 261
    .line 262
    if-eqz v0, :cond_5

    .line 263
    .line 264
    invoke-virtual {v0, v6}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 265
    .line 266
    .line 267
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 268
    .line 269
    return-object v0

    .line 270
    :cond_6
    const-string v0, "adapter"

    .line 271
    .line 272
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    throw v1

    .line 276
    :pswitch_5
    check-cast v7, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 277
    .line 278
    move-object/from16 v0, p1

    .line 279
    .line 280
    check-cast v0, LBa/l0;

    .line 281
    .line 282
    invoke-static {v7, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->k1(Lcom/apple/android/music/common/BaseActivityFragment;LBa/l0;)Lkotlin/Unit;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    return-object v0

    .line 287
    :pswitch_6
    move-object/from16 v0, p1

    .line 288
    .line 289
    check-cast v0, LJ9/a;

    .line 290
    .line 291
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 292
    .line 293
    const/16 v1, 0x38

    .line 294
    .line 295
    check-cast v7, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 296
    .line 297
    invoke-virtual {v7, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 301
    .line 302
    return-object v0

    .line 303
    :pswitch_7
    move-object/from16 v0, p1

    .line 304
    .line 305
    check-cast v0, Lm1/y0$a;

    .line 306
    .line 307
    check-cast v7, Ljava/util/ArrayList;

    .line 308
    .line 309
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    move v2, v6

    .line 314
    :goto_1
    if-ge v2, v1, :cond_a

    .line 315
    .line 316
    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v8

    .line 320
    check-cast v8, LX/l;

    .line 321
    .line 322
    iget v9, v8, LX/l;->l:I

    .line 323
    .line 324
    const/high16 v10, -0x80000000

    .line 325
    .line 326
    if-eq v9, v10, :cond_7

    .line 327
    .line 328
    goto :goto_2

    .line 329
    :cond_7
    const-string v9, "position() should be called first"

    .line 330
    .line 331
    invoke-static {v9}, LR/d;->a(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    :goto_2
    iget-object v9, v8, LX/l;->b:Ljava/util/List;

    .line 335
    .line 336
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 337
    .line 338
    .line 339
    move-result v10

    .line 340
    move v11, v6

    .line 341
    :goto_3
    if-ge v11, v10, :cond_9

    .line 342
    .line 343
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v12

    .line 347
    check-cast v12, Lm1/y0;

    .line 348
    .line 349
    mul-int/lit8 v13, v11, 0x2

    .line 350
    .line 351
    iget-object v14, v8, LX/l;->j:[I

    .line 352
    .line 353
    aget v15, v14, v13

    .line 354
    .line 355
    add-int/lit8 v13, v13, 0x1

    .line 356
    .line 357
    aget v13, v14, v13

    .line 358
    .line 359
    int-to-long v14, v15

    .line 360
    shl-long/2addr v14, v5

    .line 361
    move-wide/from16 v16, v3

    .line 362
    .line 363
    int-to-long v3, v13

    .line 364
    and-long v3, v3, v16

    .line 365
    .line 366
    or-long/2addr v3, v14

    .line 367
    iget-wide v13, v8, LX/l;->c:J

    .line 368
    .line 369
    invoke-static {v3, v4, v13, v14}, LO1/j;->d(JJ)J

    .line 370
    .line 371
    .line 372
    move-result-wide v3

    .line 373
    iget-boolean v13, v8, LX/l;->h:Z

    .line 374
    .line 375
    if-eqz v13, :cond_8

    .line 376
    .line 377
    invoke-static {v0, v12, v3, v4}, Lm1/y0$a;->q(Lm1/y0$a;Lm1/y0;J)V

    .line 378
    .line 379
    .line 380
    goto :goto_4

    .line 381
    :cond_8
    invoke-static {v0, v12, v3, v4}, Lm1/y0$a;->m(Lm1/y0$a;Lm1/y0;J)V

    .line 382
    .line 383
    .line 384
    :goto_4
    add-int/lit8 v11, v11, 0x1

    .line 385
    .line 386
    move-wide/from16 v3, v16

    .line 387
    .line 388
    goto :goto_3

    .line 389
    :cond_9
    move-wide/from16 v16, v3

    .line 390
    .line 391
    add-int/lit8 v2, v2, 0x1

    .line 392
    .line 393
    goto :goto_1

    .line 394
    :cond_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 395
    .line 396
    return-object v0

    .line 397
    :pswitch_8
    move-object/from16 v0, p1

    .line 398
    .line 399
    check-cast v0, Ljava/lang/Boolean;

    .line 400
    .line 401
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    check-cast v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 406
    .line 407
    invoke-static {v7, v0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->g(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    return-object v0

    .line 412
    :pswitch_9
    move-object/from16 v0, p1

    .line 413
    .line 414
    check-cast v0, Ljava/lang/String;

    .line 415
    .line 416
    const-string v1, "argName"

    .line 417
    .line 418
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    const-string v1, "source"

    .line 422
    .line 423
    check-cast v7, Landroid/os/Bundle;

    .line 424
    .line 425
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v7, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    xor-int/lit8 v0, v0, 0x1

    .line 433
    .line 434
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    return-object v0

    .line 439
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
