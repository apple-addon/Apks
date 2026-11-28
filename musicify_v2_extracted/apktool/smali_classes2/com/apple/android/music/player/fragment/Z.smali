.class public final Lcom/apple/android/music/player/fragment/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v3, 0x7f0d04b4

    .line 17
    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-static {v1, v3, v4, v5, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lq8/xb;

    .line 26
    .line 27
    new-instance v2, Landroid/widget/PopupWindow;

    .line 28
    .line 29
    iget-object v3, v1, Lq8/xb;->X:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    const/4 v6, -0x2

    .line 32
    const/4 v7, 0x1

    .line 33
    invoke-direct {v2, v3, v6, v6, v7}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;IIZ)V

    .line 34
    .line 35
    .line 36
    iput-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 37
    .line 38
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    if-eqz v6, :cond_0

    .line 52
    .line 53
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 54
    .line 55
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getPronunciationLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-static {v6}, Lcom/apple/android/music/playback/util/LocaleUtil;->matchToSystemLyricsScript(Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    if-eqz v6, :cond_0

    .line 68
    .line 69
    move v6, v7

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    move v6, v5

    .line 72
    :goto_0
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 73
    .line 74
    invoke-virtual {v8}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-virtual {v8}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    check-cast v8, Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    sget-object v10, Landroidx/databinding/g;->b:Lq8/W2;

    .line 93
    .line 94
    const v11, 0x7f0d0442

    .line 95
    .line 96
    .line 97
    invoke-static {v9, v11, v4, v5, v10}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    check-cast v9, Lq8/T9;

    .line 102
    .line 103
    invoke-static {}, Lja/i0;->c()Lcom/apple/android/music/player/O;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    sget-object v12, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 108
    .line 109
    if-ne v10, v12, :cond_1

    .line 110
    .line 111
    const v10, 0x7f140655

    .line 112
    .line 113
    .line 114
    const v12, 0x7f14064f

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    const v10, 0x7f140654

    .line 119
    .line 120
    .line 121
    const v12, 0x7f14064e

    .line 122
    .line 123
    .line 124
    :goto_1
    if-eqz v6, :cond_3

    .line 125
    .line 126
    if-nez v8, :cond_2

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_2
    invoke-virtual {p1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v10

    .line 133
    goto :goto_3

    .line 134
    :cond_3
    :goto_2
    invoke-virtual {p1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    :goto_3
    invoke-virtual {v9, v10}, Lq8/T9;->setTitle(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    if-eqz v6, :cond_5

    .line 142
    .line 143
    if-nez v8, :cond_4

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_4
    const v8, 0x7f08052c

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v8}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    goto :goto_5

    .line 154
    :cond_5
    :goto_4
    const v8, 0x7f080631

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v8}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    :goto_5
    invoke-virtual {v9, v8}, Lq8/T9;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v9, v7}, Lq8/T9;->p0(Z)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9, v6}, Lq8/T9;->q0(Z)V

    .line 168
    .line 169
    .line 170
    new-instance v6, Lcom/apple/android/music/player/fragment/b0;

    .line 171
    .line 172
    invoke-direct {v6, v0, v2}, Lcom/apple/android/music/player/fragment/b0;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Landroid/widget/PopupWindow;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v9, v6}, Lq8/T9;->r0(Loi/l;)V

    .line 176
    .line 177
    .line 178
    iget-object v6, v9, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 179
    .line 180
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 184
    .line 185
    if-eqz v6, :cond_6

    .line 186
    .line 187
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    if-eqz v6, :cond_6

    .line 192
    .line 193
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 194
    .line 195
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 200
    .line 201
    invoke-virtual {v8}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    invoke-virtual {v6, v8}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->hasTranslation(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-eqz v6, :cond_6

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_6
    move v7, v5

    .line 213
    :goto_6
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 214
    .line 215
    invoke-virtual {v6}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    check-cast v6, Ljava/lang/Boolean;

    .line 224
    .line 225
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    sget-object v9, Landroidx/databinding/g;->b:Lq8/W2;

    .line 234
    .line 235
    invoke-static {v8, v11, v4, v5, v9}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    check-cast v4, Lq8/T9;

    .line 240
    .line 241
    if-eqz v7, :cond_8

    .line 242
    .line 243
    if-nez v6, :cond_7

    .line 244
    .line 245
    goto :goto_7

    .line 246
    :cond_7
    const v8, 0x7f140650

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    goto :goto_8

    .line 254
    :cond_8
    :goto_7
    const v8, 0x7f140656

    .line 255
    .line 256
    .line 257
    invoke-virtual {p1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    :goto_8
    invoke-virtual {v4, v8}, Lq8/T9;->setTitle(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    if-eqz v7, :cond_a

    .line 265
    .line 266
    if-nez v6, :cond_9

    .line 267
    .line 268
    goto :goto_9

    .line 269
    :cond_9
    const v6, 0x7f08052d

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 273
    .line 274
    .line 275
    move-result-object v6

    .line 276
    goto :goto_a

    .line 277
    :cond_a
    :goto_9
    const v6, 0x7f080643

    .line 278
    .line 279
    .line 280
    invoke-virtual {p1, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    :goto_a
    invoke-virtual {v4, v6}, Lq8/T9;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v4, v7}, Lq8/T9;->q0(Z)V

    .line 288
    .line 289
    .line 290
    new-instance v6, Lcom/apple/android/music/navigation/deeplink/F;

    .line 291
    .line 292
    invoke-direct {v6, v0, v2}, Lcom/apple/android/music/navigation/deeplink/F;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Landroid/widget/PopupWindow;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v4, v6}, Lq8/T9;->r0(Loi/l;)V

    .line 296
    .line 297
    .line 298
    iget-object v2, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 299
    .line 300
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 308
    .line 309
    .line 310
    move-result v3

    .line 311
    iget-object v4, v1, Lq8/xb;->X:Landroid/widget/LinearLayout;

    .line 312
    .line 313
    if-eqz v3, :cond_b

    .line 314
    .line 315
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Landroid/view/View;

    .line 320
    .line 321
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 322
    .line 323
    .line 324
    goto :goto_b

    .line 325
    :cond_b
    new-instance v2, LJ4/c;

    .line 326
    .line 327
    const/4 v3, 0x3

    .line 328
    invoke-direct {v2, p0, v3}, LJ4/c;-><init>(Ljava/lang/Object;I)V

    .line 329
    .line 330
    .line 331
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 332
    .line 333
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    const v7, 0x7f07022d

    .line 338
    .line 339
    .line 340
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    invoke-virtual {v3, v6}, Landroid/widget/PopupWindow;->setElevation(F)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    const v6, 0x7f050016

    .line 352
    .line 353
    .line 354
    invoke-virtual {v3, v6}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    const v6, 0x7f07051a

    .line 363
    .line 364
    .line 365
    invoke-virtual {p1, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 366
    .line 367
    .line 368
    move-result p1

    .line 369
    if-nez v3, :cond_c

    .line 370
    .line 371
    invoke-virtual {v2}, LJ4/c;->run()V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 375
    .line 376
    .line 377
    goto :goto_c

    .line 378
    :cond_c
    new-instance v3, LBa/x;

    .line 379
    .line 380
    invoke-direct {v3, p0, v2, v1, p1}, LBa/x;-><init>(Lcom/apple/android/music/player/fragment/Z;LJ4/c;Lq8/xb;I)V

    .line 381
    .line 382
    .line 383
    invoke-static {v4, v3}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 384
    .line 385
    .line 386
    :goto_c
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 387
    .line 388
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 389
    .line 390
    iget-object v1, v1, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 391
    .line 392
    invoke-virtual {p0, v1, p1, v5}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 393
    .line 394
    .line 395
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 396
    .line 397
    if-eqz p0, :cond_d

    .line 398
    .line 399
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 400
    .line 401
    .line 402
    move-result-object p0

    .line 403
    invoke-virtual {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)LN8/e;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 408
    .line 409
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 410
    .line 411
    const/4 v7, 0x0

    .line 412
    const/4 v8, 0x0

    .line 413
    const-string v4, "LyricsControls"

    .line 414
    .line 415
    const/4 v5, 0x0

    .line 416
    const/4 v6, 0x0

    .line 417
    const-string v9, "contextualAction"

    .line 418
    .line 419
    const/4 v10, 0x0

    .line 420
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 421
    .line 422
    .line 423
    :cond_d
    return-void
.end method
