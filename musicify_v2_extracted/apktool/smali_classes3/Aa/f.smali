.class public final synthetic LAa/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LAa/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LAa/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LAa/f;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast v2, Lw0/M4;

    .line 22
    .line 23
    iget-object p0, v2, Lw0/M4;->n:Lz0/C0;

    .line 24
    .line 25
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    iget-object p0, v2, Lw0/M4;->b:Loi/a;

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_1
    check-cast v2, Lq0/E0;

    .line 48
    .line 49
    invoke-interface {v2}, Lq0/E0;->dismiss()V

    .line 50
    .line 51
    .line 52
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_2
    check-cast v2, Lm0/q;

    .line 56
    .line 57
    iget-object p0, v2, Lm0/q;->u:Lz0/C0;

    .line 58
    .line 59
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    xor-int/2addr p0, v0

    .line 70
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :pswitch_3
    check-cast v2, Loi/a;

    .line 76
    .line 77
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 84
    .line 85
    invoke-static {v2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->f(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lcom/apple/android/music/common/t0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v0, "toggleFollow failed for profileId="

    .line 93
    .line 94
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast v2, Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :pswitch_6
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 108
    .line 109
    check-cast v2, Loi/l;

    .line 110
    .line 111
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_7
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 118
    .line 119
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-eqz p0, :cond_1

    .line 124
    .line 125
    invoke-virtual {p0}, Le/i;->m0()Le/y;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_1

    .line 130
    .line 131
    invoke-virtual {p0}, Le/y;->d()V

    .line 132
    .line 133
    .line 134
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_8
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 138
    .line 139
    check-cast v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 140
    .line 141
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 146
    .line 147
    const/4 v7, 0x0

    .line 148
    const v4, 0x7f0a09b7

    .line 149
    .line 150
    .line 151
    const/4 v5, 0x0

    .line 152
    const/16 v8, 0xa

    .line 153
    .line 154
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 155
    .line 156
    .line 157
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :pswitch_9
    sget p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 161
    .line 162
    new-instance p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$f;

    .line 163
    .line 164
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 165
    .line 166
    invoke-direct {p0, v2}, Lcom/apple/android/music/player2/FullScreenVideoActivity$f;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 167
    .line 168
    .line 169
    return-object p0

    .line 170
    :pswitch_a
    check-cast v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 171
    .line 172
    invoke-virtual {v2}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->n1()Z

    .line 173
    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_b
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 179
    .line 180
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 181
    .line 182
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-nez p0, :cond_2

    .line 187
    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getCurrentAlbum()Lcom/apple/android/music/mediaapi/models/Album;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    if-nez v0, :cond_3

    .line 200
    .line 201
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    goto :goto_0

    .line 204
    :cond_3
    invoke-virtual {v2}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v1, v0, p0}, Lcom/apple/android/music/common/t0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 209
    .line 210
    .line 211
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    :goto_0
    return-object p0

    .line 214
    :pswitch_c
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 215
    .line 216
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 217
    .line 218
    const p0, 0x7f0a0080

    .line 219
    .line 220
    .line 221
    :try_start_0
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v3, v3, LO4/w;->b:LR4/m;

    .line 226
    .line 227
    invoke-virtual {v3, p0}, LR4/m;->e(I)LO4/s;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 228
    .line 229
    .line 230
    goto :goto_1

    .line 231
    :catch_0
    move v0, v1

    .line 232
    :goto_1
    const-class v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 233
    .line 234
    if-eqz v0, :cond_4

    .line 235
    .line 236
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 241
    .line 242
    invoke-virtual {v0, p0}, LR4/m;->e(I)LO4/s;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    new-instance v0, LG5/d;

    .line 247
    .line 248
    const/4 v4, 0x2

    .line 249
    invoke-direct {v0, p0, v4}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 250
    .line 251
    .line 252
    sget-object p0, Lai/m;->NONE:Lai/m;

    .line 253
    .line 254
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/z0;

    .line 255
    .line 256
    invoke-direct {v4, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/z0;-><init>(LG5/d;)V

    .line 257
    .line 258
    .line 259
    invoke-static {p0, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 264
    .line 265
    invoke-virtual {v0, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/A0;

    .line 270
    .line 271
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/A0;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/B0;

    .line 275
    .line 276
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/B0;-><init>(Lai/k;)V

    .line 277
    .line 278
    .line 279
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/C0;

    .line 280
    .line 281
    invoke-direct {v4, v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/C0;-><init>(Landroidx/fragment/app/o;Lai/k;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v2, v0, v3, v1, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_4
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;

    .line 296
    .line 297
    invoke-direct {p0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/D0;-><init>(Ljava/lang/Object;I)V

    .line 298
    .line 299
    .line 300
    sget-object v0, Lai/m;->NONE:Lai/m;

    .line 301
    .line 302
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/E0;

    .line 303
    .line 304
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/E0;-><init>(Ljava/lang/Object;I)V

    .line 305
    .line 306
    .line 307
    invoke-static {v0, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 312
    .line 313
    invoke-virtual {v0, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/F0;

    .line 318
    .line 319
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/F0;-><init>(Lai/k;)V

    .line 320
    .line 321
    .line 322
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/G0;

    .line 323
    .line 324
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/G0;-><init>(Lai/k;)V

    .line 325
    .line 326
    .line 327
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/H0;

    .line 328
    .line 329
    invoke-direct {v4, v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/H0;-><init>(Landroidx/fragment/app/o;Lai/k;)V

    .line 330
    .line 331
    .line 332
    invoke-static {v2, v0, v1, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 341
    .line 342
    :goto_2
    return-object p0

    .line 343
    :pswitch_d
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;->e:I

    .line 344
    .line 345
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;

    .line 346
    .line 347
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    const/4 v6, 0x0

    .line 352
    const/4 v7, 0x0

    .line 353
    const v4, 0x7f0a03c2

    .line 354
    .line 355
    .line 356
    const/4 v5, 0x0

    .line 357
    const/16 v8, 0xe

    .line 358
    .line 359
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 360
    .line 361
    .line 362
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 363
    .line 364
    return-object p0

    .line 365
    :pswitch_e
    check-cast v2, LK/p1;

    .line 366
    .line 367
    iget-object p0, v2, LK/p1;->a:Lz0/A0;

    .line 368
    .line 369
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 370
    .line 371
    .line 372
    move-result p0

    .line 373
    iget-object v2, v2, LK/p1;->e:Lz0/A0;

    .line 374
    .line 375
    invoke-virtual {v2}, Lz0/q1;->p()I

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    if-ge p0, v2, :cond_5

    .line 380
    .line 381
    goto :goto_3

    .line 382
    :cond_5
    move v0, v1

    .line 383
    :goto_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 384
    .line 385
    .line 386
    move-result-object p0

    .line 387
    return-object p0

    .line 388
    :pswitch_f
    check-cast v2, LG5/g;

    .line 389
    .line 390
    iget-object p0, v2, LG5/g;->a:Ljava/lang/ClassLoader;

    .line 391
    .line 392
    const-string v2, "androidx.window.extensions.layout.FoldingFeature"

    .line 393
    .line 394
    invoke-virtual {p0, v2}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    move-result-object p0

    .line 398
    const-string v2, "loadClass(...)"

    .line 399
    .line 400
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    new-array v2, v1, [Ljava/lang/Class;

    .line 404
    .line 405
    const-string v3, "getBounds"

    .line 406
    .line 407
    invoke-virtual {p0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    const-string v3, "getType"

    .line 412
    .line 413
    new-array v4, v1, [Ljava/lang/Class;

    .line 414
    .line 415
    invoke-virtual {p0, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 416
    .line 417
    .line 418
    move-result-object v3

    .line 419
    const-string v4, "getState"

    .line 420
    .line 421
    new-array v5, v1, [Ljava/lang/Class;

    .line 422
    .line 423
    invoke-virtual {p0, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 424
    .line 425
    .line 426
    move-result-object p0

    .line 427
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 431
    .line 432
    const-class v5, Landroid/graphics/Rect;

    .line 433
    .line 434
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    invoke-static {v2, v5}, LD1/c;->k(Ljava/lang/reflect/Method;Lvi/d;)Z

    .line 439
    .line 440
    .line 441
    move-result v5

    .line 442
    if-eqz v5, :cond_6

    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    if-eqz v2, :cond_6

    .line 453
    .line 454
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 458
    .line 459
    invoke-virtual {v4, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    invoke-static {v3, v5}, LD1/c;->k(Ljava/lang/reflect/Method;Lvi/d;)Z

    .line 464
    .line 465
    .line 466
    move-result v5

    .line 467
    if-eqz v5, :cond_6

    .line 468
    .line 469
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 470
    .line 471
    .line 472
    move-result v3

    .line 473
    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 474
    .line 475
    .line 476
    move-result v3

    .line 477
    if-eqz v3, :cond_6

    .line 478
    .line 479
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v4, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    invoke-static {p0, v2}, LD1/c;->k(Ljava/lang/reflect/Method;Lvi/d;)Z

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    if-eqz v2, :cond_6

    .line 491
    .line 492
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 493
    .line 494
    .line 495
    move-result p0

    .line 496
    invoke-static {p0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 497
    .line 498
    .line 499
    move-result p0

    .line 500
    if-eqz p0, :cond_6

    .line 501
    .line 502
    goto :goto_4

    .line 503
    :cond_6
    move v0, v1

    .line 504
    :goto_4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 505
    .line 506
    .line 507
    move-result-object p0

    .line 508
    return-object p0

    .line 509
    :pswitch_10
    check-cast v2, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 510
    .line 511
    invoke-static {v2}, Lcom/apple/android/music/room2/PathRoomFragment;->z1(Lcom/apple/android/music/room2/PathRoomFragment;)LRb/z;

    .line 512
    .line 513
    .line 514
    move-result-object p0

    .line 515
    return-object p0

    .line 516
    nop

    .line 517
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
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
