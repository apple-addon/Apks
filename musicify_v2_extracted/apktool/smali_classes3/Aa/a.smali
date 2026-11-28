.class public final synthetic LAa/a;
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
    iput p2, p0, LAa/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/a;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LAa/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LAa/a;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 11
    .line 12
    check-cast v2, Lm0/q;

    .line 13
    .line 14
    invoke-virtual {v2}, Lm0/q;->d()V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    check-cast v2, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 21
    .line 22
    check-cast p1, Landroid/location/Location;

    .line 23
    .line 24
    invoke-static {v2, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->b(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Landroid/location/Location;)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_1
    check-cast p1, Lgk/l;

    .line 30
    .line 31
    const-string p0, "node"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast v2, Lhk/e;

    .line 37
    .line 38
    iget-object p0, v2, LI/Q0;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v2, p1, p0}, Lhk/e;->F(Lgk/l;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_2
    check-cast p1, Lz0/S;

    .line 55
    .line 56
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 57
    .line 58
    invoke-static {v2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->e(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lz0/S;)Lz0/Q;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_3
    check-cast p1, Ljava/lang/Long;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    check-cast v2, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;

    .line 70
    .line 71
    invoke-virtual {v2, p0, p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    const-string p1, "\n"

    .line 84
    .line 85
    invoke-static {p0, p1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 96
    .line 97
    check-cast v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 98
    .line 99
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    const p0, 0x7f14028d

    .line 104
    .line 105
    .line 106
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    new-instance v0, Lkotlin/Pair;

    .line 111
    .line 112
    const-string v1, "title"

    .line 113
    .line 114
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    const/16 p0, 0xc8

    .line 118
    .line 119
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    new-instance v1, Lkotlin/Pair;

    .line 124
    .line 125
    const-string v4, "default_value"

    .line 126
    .line 127
    invoke-direct {v1, v4, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    new-instance p0, Lkotlin/Pair;

    .line 131
    .line 132
    const-string v4, "selected_value"

    .line 133
    .line 134
    invoke-direct {p0, v4, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    new-instance p1, Lkotlin/Pair;

    .line 138
    .line 139
    const-string v4, "preference_key"

    .line 140
    .line 141
    const-string v5, "key_streaming_cache_size"

    .line 142
    .line 143
    invoke-direct {p1, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPlaybackCacheOptions()[LSa/Q;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    new-instance v5, Lkotlin/Pair;

    .line 155
    .line 156
    const-string v6, "entries"

    .line 157
    .line 158
    invoke-direct {v5, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    filled-new-array {v0, v1, p0, p1, v5}, [Lkotlin/Pair;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 170
    .line 171
    const/4 v7, 0x0

    .line 172
    const v4, 0x7f0a09bd

    .line 173
    .line 174
    .line 175
    const/16 v8, 0x8

    .line 176
    .line 177
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 178
    .line 179
    .line 180
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_5
    check-cast p1, Landroid/view/View;

    .line 184
    .line 185
    check-cast v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 186
    .line 187
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 188
    .line 189
    iget-object p0, p0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 190
    .line 191
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 192
    .line 193
    iget-object v0, p1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 194
    .line 195
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-nez v0, :cond_0

    .line 200
    .line 201
    iget-object p1, p1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 202
    .line 203
    invoke-virtual {p1}, Landroid/view/View;->isActivated()Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-eqz p1, :cond_0

    .line 208
    .line 209
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->r(Z)V

    .line 210
    .line 211
    .line 212
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0

    .line 215
    :pswitch_6
    check-cast p1, Ljava/util/SortedSet;

    .line 216
    .line 217
    sget-object p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 218
    .line 219
    check-cast v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 220
    .line 221
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getSongInfoLiveResult()Landroidx/lifecycle/H;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    check-cast p0, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 234
    .line 235
    if-eqz p0, :cond_7

    .line 236
    .line 237
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    if-eqz p0, :cond_7

    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    if-nez v3, :cond_1

    .line 248
    .line 249
    const/4 v3, -0x1

    .line 250
    goto :goto_0

    .line 251
    :cond_1
    sget-object v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$f;->a:[I

    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    aget v3, v4, v3

    .line 258
    .line 259
    :goto_0
    const/4 v4, 0x1

    .line 260
    if-eq v3, v4, :cond_2

    .line 261
    .line 262
    const/4 v4, 0x2

    .line 263
    if-eq v3, v4, :cond_2

    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_2
    iget-object v3, v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 267
    .line 268
    if-eqz v3, :cond_3

    .line 269
    .line 270
    invoke-virtual {v3, p0, p1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    :cond_3
    iget-object p0, v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 274
    .line 275
    const-string v3, "mBinding"

    .line 276
    .line 277
    if-eqz p0, :cond_6

    .line 278
    .line 279
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    invoke-virtual {p0, v4}, Lq8/w5;->q0(I)V

    .line 284
    .line 285
    .line 286
    iget-object p0, v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 287
    .line 288
    if-eqz p0, :cond_5

    .line 289
    .line 290
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-eqz v0, :cond_4

    .line 295
    .line 296
    goto :goto_1

    .line 297
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-interface {p1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    check-cast v1, Ljava/lang/Integer;

    .line 306
    .line 307
    invoke-interface {p1}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    check-cast p1, Ljava/lang/Integer;

    .line 312
    .line 313
    invoke-virtual {v0, v1, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->sumCharacterCount(Ljava/lang/Integer;Ljava/lang/Integer;)I

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    :goto_1
    invoke-virtual {p0, v1}, Lq8/w5;->o0(I)V

    .line 318
    .line 319
    .line 320
    goto :goto_2

    .line 321
    :cond_5
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw v0

    .line 325
    :cond_6
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw v0

    .line 329
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 330
    .line 331
    return-object p0

    .line 332
    :pswitch_7
    check-cast v2, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 333
    .line 334
    check-cast p1, Ljava/lang/Integer;

    .line 335
    .line 336
    invoke-static {v2, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->j1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    return-object p0

    .line 341
    :pswitch_8
    check-cast p1, Lm1/A;

    .line 342
    .line 343
    check-cast v2, Lb0/U0;

    .line 344
    .line 345
    invoke-virtual {v2}, Lb0/U0;->d()Lb0/O1;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    if-eqz p0, :cond_8

    .line 350
    .line 351
    iput-object p1, p0, Lb0/O1;->c:Lm1/A;

    .line 352
    .line 353
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 354
    .line 355
    return-object p0

    .line 356
    :pswitch_9
    check-cast p1, LO1/l;

    .line 357
    .line 358
    iget-wide p0, p1, LO1/l;->a:J

    .line 359
    .line 360
    const/16 v0, 0x20

    .line 361
    .line 362
    shr-long/2addr p0, v0

    .line 363
    long-to-int p0, p0

    .line 364
    int-to-float p0, p0

    .line 365
    check-cast v2, LWb/A;

    .line 366
    .line 367
    iget-object p1, v2, LWb/A;->d:Lz0/z0;

    .line 368
    .line 369
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    cmpg-float v0, p0, v0

    .line 374
    .line 375
    if-nez v0, :cond_9

    .line 376
    .line 377
    goto :goto_3

    .line 378
    :cond_9
    invoke-virtual {p1, p0}, Lz0/p1;->o(F)V

    .line 379
    .line 380
    .line 381
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 382
    .line 383
    return-object p0

    .line 384
    :pswitch_a
    check-cast p1, Ljava/lang/Integer;

    .line 385
    .line 386
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 387
    .line 388
    .line 389
    move-result p0

    .line 390
    check-cast v2, LW/r0;

    .line 391
    .line 392
    iget-object p1, v2, LW/r0;->L:Lvi/m;

    .line 393
    .line 394
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    check-cast p1, LW/L;

    .line 399
    .line 400
    if-ltz p0, :cond_a

    .line 401
    .line 402
    invoke-interface {p1}, LW/L;->getItemCount()I

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    if-ge p0, v1, :cond_a

    .line 407
    .line 408
    goto :goto_4

    .line 409
    :cond_a
    const-string v1, "Can\'t scroll to index "

    .line 410
    .line 411
    const-string v3, ", it is out of bounds [0, "

    .line 412
    .line 413
    invoke-static {p0, v1, v3}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-interface {p1}, LW/L;->getItemCount()I

    .line 418
    .line 419
    .line 420
    move-result p1

    .line 421
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    const/16 p1, 0x29

    .line 425
    .line 426
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    invoke-static {p1}, LR/d;->a(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    :goto_4
    invoke-virtual {v2}, LO0/i$c;->f2()LNj/G;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    new-instance v1, LW/r0$a;

    .line 441
    .line 442
    invoke-direct {v1, v2, p0, v0}, LW/r0$a;-><init>(LW/r0;ILkotlin/coroutines/Continuation;)V

    .line 443
    .line 444
    .line 445
    const/4 p0, 0x3

    .line 446
    invoke-static {p1, v0, v0, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 447
    .line 448
    .line 449
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 450
    .line 451
    return-object p0

    .line 452
    :pswitch_b
    check-cast p1, Lz1/Q;

    .line 453
    .line 454
    const-string p0, "layoutResult"

    .line 455
    .line 456
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    iget-object p0, p1, Lz1/Q;->b:Lz1/s;

    .line 460
    .line 461
    iget p0, p0, Lz1/s;->f:I

    .line 462
    .line 463
    check-cast v2, Lz0/r0;

    .line 464
    .line 465
    invoke-interface {v2, p0}, Lz0/r0;->f(I)V

    .line 466
    .line 467
    .line 468
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 469
    .line 470
    return-object p0

    .line 471
    :pswitch_c
    check-cast p1, Lm1/y0$a;

    .line 472
    .line 473
    check-cast v2, Lm1/y0;

    .line 474
    .line 475
    invoke-static {p1, v2, v1, v1}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 476
    .line 477
    .line 478
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 479
    .line 480
    return-object p0

    .line 481
    :pswitch_d
    check-cast p1, Ljava/lang/Boolean;

    .line 482
    .line 483
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 484
    .line 485
    .line 486
    move-result p0

    .line 487
    check-cast v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 488
    .line 489
    invoke-static {v2, p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->d(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 490
    .line 491
    .line 492
    move-result-object p0

    .line 493
    return-object p0

    .line 494
    :pswitch_e
    check-cast v2, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 495
    .line 496
    check-cast p1, Lz0/S;

    .line 497
    .line 498
    invoke-static {v2, p1}, Lcom/apple/android/music/room2/PathRoomFragment;->x1(Lcom/apple/android/music/room2/PathRoomFragment;Lz0/S;)Lz0/Q;

    .line 499
    .line 500
    .line 501
    move-result-object p0

    .line 502
    return-object p0

    .line 503
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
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
