.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/g;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/g;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/g;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LSb/P1;

    .line 11
    .line 12
    const-string p0, "state"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, LSb/P1;->Start:LSb/P1;

    .line 18
    .line 19
    if-ne p1, p0, :cond_0

    .line 20
    .line 21
    move v0, v1

    .line 22
    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast v2, Lz0/t0;

    .line 27
    .line 28
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 35
    .line 36
    const-string p0, "id"

    .line 37
    .line 38
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->b:I

    .line 42
    .line 43
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->approve(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 61
    .line 62
    iget-object p0, v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->c:Lz0/C0;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/player/a;

    .line 71
    .line 72
    check-cast v2, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 73
    .line 74
    iget-object p0, v2, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 75
    .line 76
    if-eqz p0, :cond_1

    .line 77
    .line 78
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->setPlaybackState(Lcom/apple/android/music/player/a;)V

    .line 82
    .line 83
    .line 84
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;

    .line 88
    .line 89
    check-cast p1, [B

    .line 90
    .line 91
    invoke-static {v2, p1}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->i(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;[B)Lkotlin/Unit;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 97
    .line 98
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 99
    .line 100
    const-string p0, "librarySection"

    .line 101
    .line 102
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    const-string v3, "library"

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 121
    .line 122
    if-ne p0, v3, :cond_2

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {v4}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-ne v4, v3, :cond_2

    .line 133
    .line 134
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 139
    .line 140
    invoke-static {v4}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    const-string v5, "generateState(...)"

    .line 145
    .line 146
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, v4}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V

    .line 150
    .line 151
    .line 152
    :cond_2
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 153
    .line 154
    if-eq p0, v3, :cond_f

    .line 155
    .line 156
    new-instance v6, Landroid/os/Bundle;

    .line 157
    .line 158
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 159
    .line 160
    .line 161
    sget-object v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$l;->b:[I

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    aget v3, v3, v4

    .line 168
    .line 169
    const-string v4, "intent_key_library_downloaded_music"

    .line 170
    .line 171
    if-eq v3, v1, :cond_9

    .line 172
    .line 173
    const/4 v5, 0x2

    .line 174
    if-eq v3, v5, :cond_6

    .line 175
    .line 176
    const/4 v5, 0x3

    .line 177
    if-eq v3, v5, :cond_5

    .line 178
    .line 179
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 180
    .line 181
    if-eq p0, v3, :cond_4

    .line 182
    .line 183
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 184
    .line 185
    if-ne p0, v3, :cond_3

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_3
    move v3, v0

    .line 189
    goto :goto_1

    .line 190
    :cond_4
    :goto_0
    move v3, v1

    .line 191
    :goto_1
    invoke-virtual {v6, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 192
    .line 193
    .line 194
    const v3, 0x7f0a06c8

    .line 195
    .line 196
    .line 197
    :goto_2
    move v5, v3

    .line 198
    goto/16 :goto_6

    .line 199
    .line 200
    :cond_5
    invoke-static {v6}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 201
    .line 202
    .line 203
    const v3, 0x7f0a0319

    .line 204
    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_6
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 208
    .line 209
    if-eq p0, v3, :cond_8

    .line 210
    .line 211
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 212
    .line 213
    if-ne p0, v3, :cond_7

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_7
    move v3, v0

    .line 217
    goto :goto_4

    .line 218
    :cond_8
    :goto_3
    move v3, v1

    .line 219
    :goto_4
    invoke-virtual {v6, v4, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 220
    .line 221
    .line 222
    const v3, 0x7f0a06dd

    .line 223
    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_9
    invoke-virtual {v6, v4, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-virtual {v3}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    if-nez v3, :cond_b

    .line 238
    .line 239
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    const-string v4, "requireActivity(...)"

    .line 244
    .line 245
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    new-instance v4, Lcom/apple/android/music/library3/A;

    .line 249
    .line 250
    invoke-direct {v4, v3}, Lcom/apple/android/music/library3/A;-><init>(Landroidx/fragment/app/t;)V

    .line 251
    .line 252
    .line 253
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 254
    .line 255
    const-class v5, Lcom/apple/android/music/common/ActivityViewModel;

    .line 256
    .line 257
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    new-instance v5, Lcom/apple/android/music/common/q0;

    .line 262
    .line 263
    invoke-direct {v5, v3, v1}, Lcom/apple/android/music/common/q0;-><init>(Ljava/lang/Object;I)V

    .line 264
    .line 265
    .line 266
    new-instance v5, LE1/Q;

    .line 267
    .line 268
    invoke-direct {v5, v3, v1}, LE1/Q;-><init>(Ljava/lang/Object;I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-virtual {v3}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    invoke-virtual {v3}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    const-string v8, "factory"

    .line 284
    .line 285
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    new-instance v8, Lu3/d;

    .line 289
    .line 290
    invoke-direct {v8, v5, v7, v3}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v4}, Lvi/d;->h()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    if-eqz v3, :cond_a

    .line 298
    .line 299
    const-string v5, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 300
    .line 301
    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    invoke-virtual {v8, v3, v4}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    check-cast v3, Lcom/apple/android/music/common/ActivityViewModel;

    .line 310
    .line 311
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 312
    .line 313
    const/16 v5, 0x46

    .line 314
    .line 315
    invoke-virtual {v3, v5, v4}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 320
    .line 321
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 322
    .line 323
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    throw p0

    .line 327
    :cond_b
    :goto_5
    const v3, 0x7f0a0071

    .line 328
    .line 329
    .line 330
    goto/16 :goto_2

    .line 331
    .line 332
    :goto_6
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    const-string v4, "intent_key_library_detail_title"

    .line 341
    .line 342
    invoke-virtual {v6, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    const-string v3, "intent_key_library_detail_pagetype_position"

    .line 346
    .line 347
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    invoke-virtual {v6, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 352
    .line 353
    .line 354
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 355
    .line 356
    if-eq p0, v3, :cond_d

    .line 357
    .line 358
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 359
    .line 360
    if-ne p0, v3, :cond_c

    .line 361
    .line 362
    goto :goto_7

    .line 363
    :cond_c
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    new-instance v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 368
    .line 369
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 370
    .line 371
    .line 372
    move-result p1

    .line 373
    invoke-virtual {v2, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    invoke-direct {v0, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/b;->C(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 381
    .line 382
    .line 383
    goto :goto_8

    .line 384
    :cond_d
    :goto_7
    const-string p0, "intent_key_library_add_music"

    .line 385
    .line 386
    invoke-virtual {v6, p0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 387
    .line 388
    .line 389
    iget-object p0, v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->M:Lcom/apple/android/music/common/t0;

    .line 390
    .line 391
    if-eqz p0, :cond_e

    .line 392
    .line 393
    iget v0, p0, Lcom/apple/android/music/common/r;->c:I

    .line 394
    .line 395
    :cond_e
    const-string p0, "intent_key_playlist_track_count"

    .line 396
    .line 397
    invoke-virtual {v6, p0, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 398
    .line 399
    .line 400
    :goto_8
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    const/4 v8, 0x0

    .line 405
    const/16 v9, 0xc

    .line 406
    .line 407
    const/4 v7, 0x0

    .line 408
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 409
    .line 410
    .line 411
    :cond_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 412
    .line 413
    return-object p0

    .line 414
    :pswitch_5
    move-object v4, p1

    .line 415
    check-cast v4, Lm1/A;

    .line 416
    .line 417
    move-object v0, v2

    .line 418
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 419
    .line 420
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 421
    .line 422
    const/4 p1, 0x0

    .line 423
    const-string v1, "classicalPrestoTooltipViewLayout"

    .line 424
    .line 425
    if-eqz p0, :cond_13

    .line 426
    .line 427
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eqz v2, :cond_12

    .line 432
    .line 433
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    if-nez v2, :cond_12

    .line 438
    .line 439
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 440
    .line 441
    if-eqz p0, :cond_11

    .line 442
    .line 443
    iget-object p0, p0, Lq8/p0;->b0:Lq8/T0;

    .line 444
    .line 445
    iget-object p0, p0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 446
    .line 447
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 448
    .line 449
    if-eqz v2, :cond_10

    .line 450
    .line 451
    const/4 v5, 0x4

    .line 452
    const/4 v6, 0x0

    .line 453
    const/4 v3, 0x0

    .line 454
    move-object v1, p0

    .line 455
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    goto :goto_9

    .line 459
    :cond_10
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    throw p1

    .line 463
    :cond_11
    const-string p0, "mBinding"

    .line 464
    .line 465
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw p1

    .line 469
    :cond_12
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/o;

    .line 470
    .line 471
    invoke-direct {p1, v0, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/o;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lm1/A;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {p0, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 475
    .line 476
    .line 477
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 478
    .line 479
    return-object p0

    .line 480
    :cond_13
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw p1

    .line 484
    nop

    .line 485
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
