.class public final synthetic LO/b0;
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
    iput p2, p0, LO/b0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/b0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LO/b0;->c:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, -0x1

    .line 4
    iget-object v3, p0, LO/b0;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v4, p0, LO/b0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LO/b0;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Ljava/lang/Boolean;

    .line 14
    .line 15
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->b:I

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    check-cast v4, Landroid/view/View;

    .line 24
    .line 25
    sget-object p0, LW7/d;->a:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const p1, 0x7f140783

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {v4, p0, v2}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    .line 43
    .line 44
    .line 45
    check-cast v3, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->onActionFailureShown()V

    .line 52
    .line 53
    .line 54
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 58
    .line 59
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 60
    .line 61
    const-string p0, "$this$DisposableEffect"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast v3, Lz0/t0;

    .line 67
    .line 68
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 79
    .line 80
    const/4 p1, 0x0

    .line 81
    const-string v3, "0"

    .line 82
    .line 83
    if-nez p0, :cond_5

    .line 84
    .line 85
    invoke-static {}, Lja/c;->c()Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 93
    .line 94
    const-string v5, "classicalPrestoTooltipViewLayout"

    .line 95
    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_5

    .line 103
    .line 104
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 105
    .line 106
    if-eqz p0, :cond_3

    .line 107
    .line 108
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object p0, v4, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 112
    .line 113
    sget-object v5, Lk7/f;->a:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {p0, v5}, LN8/d;->e(Ljava/lang/String;)LN8/c;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-nez p0, :cond_2

    .line 120
    .line 121
    new-instance p0, Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 124
    .line 125
    .line 126
    new-instance v6, Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 129
    .line 130
    .line 131
    new-instance v0, LN8/c;

    .line 132
    .line 133
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 134
    .line 135
    .line 136
    new-instance v7, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 139
    .line 140
    .line 141
    iput-object v5, v0, LN8/c;->a:Ljava/lang/String;

    .line 142
    .line 143
    iput v1, v0, LN8/c;->b:I

    .line 144
    .line 145
    const-string v7, "bubbleTip"

    .line 146
    .line 147
    iput-object v7, v0, LN8/c;->c:Ljava/lang/String;

    .line 148
    .line 149
    iput-object p1, v0, LN8/c;->d:Ljava/lang/String;

    .line 150
    .line 151
    iput v2, v0, LN8/c;->e:I

    .line 152
    .line 153
    iput-object p0, v0, LN8/c;->f:Ljava/util/List;

    .line 154
    .line 155
    iput-object p1, v0, LN8/c;->g:Ljava/lang/Integer;

    .line 156
    .line 157
    iput-object p1, v0, LN8/c;->i:Ljava/util/Map;

    .line 158
    .line 159
    iput-object p1, v0, LN8/c;->j:Ljava/util/Map;

    .line 160
    .line 161
    iput-object v5, v0, LN8/c;->n:Ljava/lang/String;

    .line 162
    .line 163
    iput-object p1, v0, LN8/c;->o:Ljava/lang/String;

    .line 164
    .line 165
    iput-object v6, v0, LN8/c;->k:Ljava/util/List;

    .line 166
    .line 167
    iput-object p1, v0, LN8/c;->p:Ljava/lang/String;

    .line 168
    .line 169
    iput-object p1, v0, LN8/c;->q:Ljava/lang/String;

    .line 170
    .line 171
    iput-boolean v1, v0, LN8/c;->r:Z

    .line 172
    .line 173
    iput-boolean v1, v0, LN8/c;->s:Z

    .line 174
    .line 175
    iput-object p1, v0, LN8/c;->l:LN8/c$d;

    .line 176
    .line 177
    iput-object p1, v0, LN8/c;->m:Ljava/lang/String;

    .line 178
    .line 179
    iput-object p1, v0, LN8/c;->h:Ljava/lang/String;

    .line 180
    .line 181
    iput-object p1, v0, LN8/c;->t:Ljava/lang/String;

    .line 182
    .line 183
    iget-object p0, v4, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 184
    .line 185
    invoke-virtual {p0, v0, v3}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_2
    iget-object p0, v4, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 190
    .line 191
    invoke-virtual {p0, v5}, LN8/d;->b(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1

    .line 199
    :cond_4
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p1

    .line 203
    :cond_5
    :goto_0
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->L:LN8/q;

    .line 204
    .line 205
    const-string v0, "metricProvider"

    .line 206
    .line 207
    if-eqz p0, :cond_9

    .line 208
    .line 209
    invoke-interface {p0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    if-eqz p0, :cond_6

    .line 214
    .line 215
    invoke-static {}, Lk7/f;->a()LN8/c;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-virtual {p0, v1, v3}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    :cond_6
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->L:LN8/q;

    .line 223
    .line 224
    if-eqz p0, :cond_8

    .line 225
    .line 226
    invoke-interface {p0}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    if-eqz p0, :cond_7

    .line 231
    .line 232
    const-string p1, "OpenInAppleClassical"

    .line 233
    .line 234
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    :cond_7
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/n;

    .line 238
    .line 239
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 240
    .line 241
    .line 242
    return-object p0

    .line 243
    :cond_8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw p1

    .line 247
    :cond_9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p1

    .line 251
    :pswitch_1
    check-cast p1, Landroid/content/Context;

    .line 252
    .line 253
    sget p0, Lcom/apple/android/music/ui/fragment/WebViewFragment;->a:I

    .line 254
    .line 255
    const-string p0, "context"

    .line 256
    .line 257
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    new-instance p0, Landroid/webkit/WebView;

    .line 261
    .line 262
    invoke-direct {p0, p1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 263
    .line 264
    .line 265
    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    .line 266
    .line 267
    invoke-direct {p1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, p1}, Landroid/webkit/WebView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 271
    .line 272
    .line 273
    check-cast v4, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;

    .line 274
    .line 275
    invoke-virtual {p0, v4}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    invoke-virtual {p1, v1}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-virtual {p1, v1}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    .line 304
    .line 305
    .line 306
    sget-object p1, LD5/g;->a:LD5/g$a;

    .line 307
    .line 308
    sget-object p1, LD5/a;->c:Ljava/util/HashSet;

    .line 309
    .line 310
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    new-instance v1, Ljava/util/HashSet;

    .line 315
    .line 316
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 317
    .line 318
    .line 319
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    :cond_a
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 324
    .line 325
    .line 326
    move-result v2

    .line 327
    if-eqz v2, :cond_b

    .line 328
    .line 329
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, LD5/d;

    .line 334
    .line 335
    invoke-interface {v2}, LD5/d;->b()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    const-string v5, "ALGORITHMIC_DARKENING"

    .line 340
    .line 341
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v4

    .line 345
    if-eqz v4, :cond_a

    .line 346
    .line 347
    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    goto :goto_1

    .line 351
    :cond_b
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    .line 352
    .line 353
    .line 354
    move-result p1

    .line 355
    if-nez p1, :cond_10

    .line 356
    .line 357
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    :cond_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    if-eqz v1, :cond_e

    .line 366
    .line 367
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    check-cast v1, LD5/d;

    .line 372
    .line 373
    invoke-interface {v1}, LD5/d;->a()Z

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    if-eqz v1, :cond_c

    .line 378
    .line 379
    invoke-virtual {p0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    sget-object v1, LD5/g;->a:LD5/g$a;

    .line 384
    .line 385
    invoke-virtual {v1}, LD5/a;->d()Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    if-eqz v1, :cond_d

    .line 390
    .line 391
    sget-object v1, LD5/h$a;->a:Lae/n;

    .line 392
    .line 393
    iget-object v1, v1, Lae/n;->a:Ljava/lang/Object;

    .line 394
    .line 395
    check-cast v1, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 396
    .line 397
    invoke-interface {v1, p1}, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;->convertSettings(Landroid/webkit/WebSettings;)Ljava/lang/reflect/InvocationHandler;

    .line 398
    .line 399
    .line 400
    move-result-object p1

    .line 401
    const-class v1, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;

    .line 402
    .line 403
    invoke-static {v1, p1}, Lyk/a;->a(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    check-cast p1, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;

    .line 408
    .line 409
    invoke-interface {p1, v0}, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;->setAlgorithmicDarkeningAllowed(Z)V

    .line 410
    .line 411
    .line 412
    goto :goto_2

    .line 413
    :cond_d
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 414
    .line 415
    const-string p1, "This method is not supported by the current version of the framework and the current WebView APK"

    .line 416
    .line 417
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    throw p0

    .line 421
    :cond_e
    :goto_2
    check-cast v3, Ljava/lang/String;

    .line 422
    .line 423
    if-eqz v3, :cond_f

    .line 424
    .line 425
    invoke-virtual {p0, v3}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    :cond_f
    return-object p0

    .line 429
    :cond_10
    new-instance p0, Ljava/lang/RuntimeException;

    .line 430
    .line 431
    const-string p1, "Unknown feature ALGORITHMIC_DARKENING"

    .line 432
    .line 433
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    throw p0

    .line 437
    :pswitch_2
    check-cast p1, Lo5/a;

    .line 438
    .line 439
    const-string p0, "_connection"

    .line 440
    .line 441
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    check-cast v4, LU5/q;

    .line 445
    .line 446
    iget-object p0, v4, LU5/q;->b:LU5/q$a;

    .line 447
    .line 448
    check-cast v3, LU5/m;

    .line 449
    .line 450
    invoke-virtual {p0, p1, v3}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 454
    .line 455
    return-object p0

    .line 456
    :pswitch_3
    check-cast p1, LO/F$b;

    .line 457
    .line 458
    iget-wide p0, p1, LO/F$b;->a:J

    .line 459
    .line 460
    check-cast v3, LO/d0;

    .line 461
    .line 462
    iget-boolean v0, v3, LO/d0;->p0:Z

    .line 463
    .line 464
    if-eqz v0, :cond_11

    .line 465
    .line 466
    const/high16 v0, -0x40800000    # -1.0f

    .line 467
    .line 468
    :goto_3
    invoke-static {p0, p1, v0}, LU0/c;->g(JF)J

    .line 469
    .line 470
    .line 471
    move-result-wide p0

    .line 472
    goto :goto_4

    .line 473
    :cond_11
    const/high16 v0, 0x3f800000    # 1.0f

    .line 474
    .line 475
    goto :goto_3

    .line 476
    :goto_4
    iget-object v0, v3, LO/d0;->l0:LO/D0;

    .line 477
    .line 478
    sget-object v1, LO/a0;->a:LO/a0$a;

    .line 479
    .line 480
    sget-object v1, LO/D0;->Vertical:LO/D0;

    .line 481
    .line 482
    if-ne v0, v1, :cond_12

    .line 483
    .line 484
    const-wide v0, 0xffffffffL

    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    and-long/2addr p0, v0

    .line 490
    :goto_5
    long-to-int p0, p0

    .line 491
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 492
    .line 493
    .line 494
    move-result p0

    .line 495
    goto :goto_6

    .line 496
    :cond_12
    const/16 v0, 0x20

    .line 497
    .line 498
    shr-long/2addr p0, v0

    .line 499
    goto :goto_5

    .line 500
    :goto_6
    check-cast v4, LO/X;

    .line 501
    .line 502
    invoke-interface {v4, p0}, LO/X;->a(F)V

    .line 503
    .line 504
    .line 505
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 506
    .line 507
    return-object p0

    .line 508
    nop

    .line 509
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
