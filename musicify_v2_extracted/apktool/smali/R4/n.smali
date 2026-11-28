.class public final synthetic LR4/n;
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
    iput p2, p0, LR4/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR4/n;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, LR4/n;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 11
    .line 12
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;

    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/ChannelLinkPageContentsKt;->a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, LT0/G;

    .line 20
    .line 21
    const-string v0, "focusState"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, LT0/G;->e()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Loi/l;

    .line 37
    .line 38
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_1
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 47
    .line 48
    check-cast p1, Ljava/lang/String;

    .line 49
    .line 50
    sget v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 51
    .line 52
    const-string v0, "url"

    .line 53
    .line 54
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Landroid/content/Intent;

    .line 58
    .line 59
    const-string v1, "android.intent.action.VIEW"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    :try_start_0
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    :catch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_2
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 80
    .line 81
    check-cast p1, Ljava/lang/Throwable;

    .line 82
    .line 83
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->a(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :pswitch_3
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 89
    .line 90
    sget-object v2, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 91
    .line 92
    const-string v2, "state"

    .line 93
    .line 94
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p0, Lcom/apple/android/music/library2/J;

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_1

    .line 112
    .line 113
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 114
    .line 115
    if-ne p1, v2, :cond_0

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->removeErrorPage()V

    .line 119
    .line 120
    .line 121
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->S0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const/4 v0, 0x0

    .line 126
    invoke-interface {p0, v0, p1, v1}, Lcom/apple/android/music/library2/J;->K0(ILjava/lang/String;Z)V

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_1
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->g0()V

    .line 131
    .line 132
    .line 133
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 134
    .line 135
    if-eq p1, v1, :cond_2

    .line 136
    .line 137
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->m()LNj/r0;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-eqz p1, :cond_2

    .line 142
    .line 143
    const-string v1, "MediaLibrary is no longer in initial import. No longer need to observe state."

    .line 144
    .line 145
    invoke-static {p1, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->canLoadContent()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-nez p1, :cond_3

    .line 153
    .line 154
    invoke-static {}, LF9/o;->t()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_3

    .line 159
    .line 160
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->F()V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    if-eqz p1, :cond_4

    .line 169
    .line 170
    move-object v0, p1

    .line 171
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 172
    .line 173
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 174
    .line 175
    :cond_4
    if-eqz v0, :cond_6

    .line 176
    .line 177
    if-eqz p1, :cond_6

    .line 178
    .line 179
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 180
    .line 181
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-nez p1, :cond_6

    .line 186
    .line 187
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 199
    .line 200
    if-ne p1, v1, :cond_5

    .line 201
    .line 202
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->a1(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    const-string v0, "code(...)"

    .line 211
    .line 212
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->a1(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 216
    .line 217
    .line 218
    :cond_6
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 219
    .line 220
    return-object p0

    .line 221
    :pswitch_4
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 224
    .line 225
    check-cast p1, Ljava/lang/Float;

    .line 226
    .line 227
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->d:Lcom/apple/android/music/common/views/VocalAttenuationControl$a;

    .line 232
    .line 233
    if-eqz p0, :cond_7

    .line 234
    .line 235
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 236
    .line 237
    sput-object p1, Lja/u0;->C:Ljava/lang/Float;

    .line 238
    .line 239
    sget-object p0, Lja/u0;->a:Lja/u0;

    .line 240
    .line 241
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    sget-object v1, Lja/u0;->s:LO2/e$a;

    .line 249
    .line 250
    invoke-virtual {p0, v1, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 254
    .line 255
    new-instance p0, Landroid/os/Bundle;

    .line 256
    .line 257
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 258
    .line 259
    .line 260
    const-string p1, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL"

    .line 261
    .line 262
    invoke-virtual {p0, p1, v0}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 263
    .line 264
    .line 265
    new-instance p1, LJ4/r4;

    .line 266
    .line 267
    const-string v0, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"

    .line 268
    .line 269
    invoke-direct {p1, v0, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 270
    .line 271
    .line 272
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 273
    .line 274
    if-eqz v0, :cond_7

    .line 275
    .line 276
    invoke-virtual {v0, p1, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 284
    .line 285
    return-object p0

    .line 286
    :pswitch_5
    check-cast p1, Landroid/graphics/Bitmap;

    .line 287
    .line 288
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 289
    .line 290
    check-cast p0, Lcom/apple/android/music/common/QRCodeFragment;

    .line 291
    .line 292
    iget-object v1, p0, Lcom/apple/android/music/common/QRCodeFragment;->a:Lq8/f5;

    .line 293
    .line 294
    const-string v2, "binding"

    .line 295
    .line 296
    if-eqz v1, :cond_c

    .line 297
    .line 298
    iget-object v1, v1, Lq8/f5;->X:Lcom/apple/android/music/common/views/Loader;

    .line 299
    .line 300
    const/16 v3, 0x8

    .line 301
    .line 302
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    iget-object v1, p0, Lcom/apple/android/music/common/QRCodeFragment;->a:Lq8/f5;

    .line 306
    .line 307
    if-eqz v1, :cond_b

    .line 308
    .line 309
    iget-object v1, v1, Lq8/f5;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 310
    .line 311
    invoke-virtual {v1, p1}, Lq/o;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    if-eqz p1, :cond_a

    .line 323
    .line 324
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 329
    .line 330
    div-int/lit8 p1, p1, 0x2

    .line 331
    .line 332
    iget-object v1, p0, Lcom/apple/android/music/common/QRCodeFragment;->a:Lq8/f5;

    .line 333
    .line 334
    if-eqz v1, :cond_9

    .line 335
    .line 336
    iget-object v1, v1, Lq8/f5;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 337
    .line 338
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 343
    .line 344
    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 345
    .line 346
    iget-object p0, p0, Lcom/apple/android/music/common/QRCodeFragment;->a:Lq8/f5;

    .line 347
    .line 348
    if-eqz p0, :cond_8

    .line 349
    .line 350
    iget-object p0, p0, Lq8/f5;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 351
    .line 352
    invoke-virtual {p0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 353
    .line 354
    .line 355
    goto :goto_2

    .line 356
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw v0

    .line 360
    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw v0

    .line 364
    :cond_a
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 365
    .line 366
    return-object p0

    .line 367
    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw v0

    .line 371
    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    throw v0

    .line 375
    :pswitch_6
    check-cast p1, Ljava/lang/Boolean;

    .line 376
    .line 377
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 378
    .line 379
    .line 380
    move-result p1

    .line 381
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 382
    .line 383
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 386
    .line 387
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 388
    .line 389
    .line 390
    move-result-object p0

    .line 391
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onEditTextFocusChanged(Z)V

    .line 392
    .line 393
    .line 394
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 395
    .line 396
    return-object p0

    .line 397
    :pswitch_7
    check-cast p1, Lkotlin/Pair;

    .line 398
    .line 399
    const-string v0, "it"

    .line 400
    .line 401
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 409
    .line 410
    check-cast p0, Ljava/lang/String;

    .line 411
    .line 412
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result p0

    .line 416
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 417
    .line 418
    .line 419
    move-result-object p0

    .line 420
    return-object p0

    .line 421
    :pswitch_8
    check-cast p1, Lo1/L0;

    .line 422
    .line 423
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    .line 424
    .line 425
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    check-cast p1, LW/M0;

    .line 429
    .line 430
    iget-object p1, p1, LW/M0;->L:LW/f0;

    .line 431
    .line 432
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 433
    .line 434
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 435
    .line 436
    iget-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 437
    .line 438
    check-cast v0, Ljava/util/List;

    .line 439
    .line 440
    if-eqz v0, :cond_d

    .line 441
    .line 442
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    goto :goto_3

    .line 446
    :cond_d
    filled-new-array {p1}, [LW/f0;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    invoke-static {p1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    :goto_3
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 455
    .line 456
    sget-object p0, Lo1/K0;->SkipSubtreeAndContinueTraversal:Lo1/K0;

    .line 457
    .line 458
    return-object p0

    .line 459
    :pswitch_9
    check-cast p1, Ljava/lang/String;

    .line 460
    .line 461
    const-string v0, "key"

    .line 462
    .line 463
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    iget-object p0, p0, LR4/n;->b:Ljava/lang/Object;

    .line 467
    .line 468
    check-cast p0, LO4/E;

    .line 469
    .line 470
    invoke-virtual {p0}, LO4/E;->b()Ljava/util/ArrayList;

    .line 471
    .line 472
    .line 473
    move-result-object p0

    .line 474
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result p0

    .line 478
    xor-int/2addr p0, v1

    .line 479
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 480
    .line 481
    .line 482
    move-result-object p0

    .line 483
    return-object p0

    .line 484
    nop

    .line 485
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
