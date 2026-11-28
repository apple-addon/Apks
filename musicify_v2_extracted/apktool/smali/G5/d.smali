.class public final synthetic LG5/d;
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
    iput p2, p0, LG5/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG5/d;->b:Ljava/lang/Object;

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
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v4, p0, LG5/d;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LG5/d;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v4, Lz0/t0;

    .line 13
    .line 14
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-interface {v4, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    check-cast v4, Lu0/m;

    .line 23
    .line 24
    iget-object p0, v4, Lu0/m;->f:Lz0/z0;

    .line 25
    .line 26
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    const/high16 v0, 0x3f000000    # 0.5f

    .line 31
    .line 32
    mul-float/2addr p0, v0

    .line 33
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast v4, Lnc/e;

    .line 39
    .line 40
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/G;->Q()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_0

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    new-instance p0, Lcom/apple/android/music/widget/charts/a;

    .line 52
    .line 53
    invoke-direct {p0}, Lcom/apple/android/music/widget/charts/a;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v5, Landroid/os/Bundle;

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-direct {v5, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 69
    .line 70
    .line 71
    :goto_0
    invoke-virtual {p0, v5}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    new-instance v5, Landroidx/fragment/app/a;

    .line 82
    .line 83
    invoke-direct {v5, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v5, v4}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 87
    .line 88
    .line 89
    const v0, 0x7f0a00e1

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v0, p0, v2, v3}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {v5, p0}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v1}, Landroidx/fragment/app/a;->h(Z)I

    .line 103
    .line 104
    .line 105
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0

    .line 108
    :pswitch_2
    check-cast v4, Lm0/q;

    .line 109
    .line 110
    iget-object p0, v4, Lm0/q;->m:Loi/a;

    .line 111
    .line 112
    if-eqz p0, :cond_2

    .line 113
    .line 114
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :pswitch_3
    check-cast v4, LSb/i5;

    .line 121
    .line 122
    iget-object p0, v4, LSb/i5;->a:Lz0/A0;

    .line 123
    .line 124
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :pswitch_4
    check-cast v4, Lla/v0;

    .line 134
    .line 135
    iget-object p0, v4, Lla/v0;->h:Loi/a;

    .line 136
    .line 137
    if-eqz p0, :cond_3

    .line 138
    .line 139
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    return-object p0

    .line 145
    :pswitch_5
    check-cast v4, Ljava/lang/Throwable;

    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const-string v0, "accept: recommendedFriendsResponseObservable "

    .line 152
    .line 153
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :pswitch_6
    check-cast v4, Loi/a;

    .line 159
    .line 160
    invoke-static {v4}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;->a(Loi/a;)Lkotlin/Unit;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    return-object p0

    .line 165
    :pswitch_7
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 166
    .line 167
    new-instance p0, Lic/a;

    .line 168
    .line 169
    check-cast v4, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 170
    .line 171
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 176
    .line 177
    .line 178
    return-object p0

    .line 179
    :pswitch_8
    sget p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 180
    .line 181
    new-instance p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;

    .line 182
    .line 183
    check-cast v4, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 184
    .line 185
    invoke-direct {p0, v4, v2}, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 186
    .line 187
    .line 188
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    const/4 v1, -0x1

    .line 193
    invoke-static {p0, v1}, Lcom/apple/android/music/library3/Q0;->g(LQj/g;I)LQj/g;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    new-instance v1, Lcom/apple/android/music/player2/FullScreenVideoActivity$d;

    .line 198
    .line 199
    invoke-direct {v1, v0, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 200
    .line 201
    .line 202
    new-instance v0, LQj/y;

    .line 203
    .line 204
    invoke-direct {v0, p0, v1}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 205
    .line 206
    .line 207
    return-object v0

    .line 208
    :pswitch_9
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 209
    .line 210
    check-cast v4, LO4/s;

    .line 211
    .line 212
    return-object v4

    .line 213
    :pswitch_a
    check-cast v4, Lb9/x;

    .line 214
    .line 215
    iget-object p0, v4, Lb9/x;->f:Lz0/C0;

    .line 216
    .line 217
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    move-object v7, p0

    .line 222
    check-cast v7, Ljava/lang/String;

    .line 223
    .line 224
    if-nez v7, :cond_4

    .line 225
    .line 226
    invoke-virtual {v4}, Lb9/x;->z1()V

    .line 227
    .line 228
    .line 229
    goto :goto_2

    .line 230
    :cond_4
    new-instance v5, Lcom/apple/android/music/ui/modal/V;

    .line 231
    .line 232
    invoke-virtual {v4}, Lb9/x;->A1()I

    .line 233
    .line 234
    .line 235
    move-result p0

    .line 236
    invoke-virtual {v4, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    new-instance p0, Lcom/apple/android/music/ui/modal/V$b;

    .line 241
    .line 242
    const v1, 0x7f140b16

    .line 243
    .line 244
    .line 245
    invoke-virtual {v4, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    const-string v2, "getString(...)"

    .line 250
    .line 251
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    new-instance v3, LG5/e;

    .line 255
    .line 256
    const/4 v8, 0x4

    .line 257
    invoke-direct {v3, v4, v8}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 258
    .line 259
    .line 260
    invoke-direct {p0, v1, v3, v0}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 261
    .line 262
    .line 263
    new-instance v1, Lcom/apple/android/music/ui/modal/V$b;

    .line 264
    .line 265
    const v3, 0x7f140b15

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    new-instance v2, LG5/f;

    .line 276
    .line 277
    const/4 v8, 0x5

    .line 278
    invoke-direct {v2, v4, v8}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 279
    .line 280
    .line 281
    invoke-direct {v1, v3, v2, v0}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 282
    .line 283
    .line 284
    filled-new-array {p0, v1}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    const/4 v9, 0x0

    .line 293
    const/16 v10, 0x38

    .line 294
    .line 295
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v4, v5}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 299
    .line 300
    .line 301
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 302
    .line 303
    return-object p0

    .line 304
    :pswitch_b
    check-cast v4, LG5/g;

    .line 305
    .line 306
    iget-object p0, v4, LG5/g;->a:Ljava/lang/ClassLoader;

    .line 307
    .line 308
    const-string v0, "androidx.window.extensions.layout.DisplayFoldFeature"

    .line 309
    .line 310
    invoke-virtual {p0, v0}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    const-string v0, "loadClass(...)"

    .line 315
    .line 316
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    new-array v0, v1, [Ljava/lang/Class;

    .line 320
    .line 321
    const-string v2, "getType"

    .line 322
    .line 323
    invoke-virtual {p0, v2, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 328
    .line 329
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    const-string v5, "hasProperty"

    .line 334
    .line 335
    invoke-virtual {p0, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    const-class v5, [I

    .line 340
    .line 341
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    const-string v6, "hasProperties"

    .line 346
    .line 347
    invoke-virtual {p0, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 355
    .line 356
    .line 357
    move-result v5

    .line 358
    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_5

    .line 363
    .line 364
    invoke-static {v2, v0}, LD1/c;->j(Ljava/lang/Class;Ljava/lang/reflect/Method;)Z

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-eqz v0, :cond_5

    .line 369
    .line 370
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 378
    .line 379
    .line 380
    move-result v0

    .line 381
    if-eqz v0, :cond_5

    .line 382
    .line 383
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 384
    .line 385
    invoke-static {v0, v4}, LD1/c;->j(Ljava/lang/Class;Ljava/lang/reflect/Method;)Z

    .line 386
    .line 387
    .line 388
    move-result v2

    .line 389
    if-eqz v2, :cond_5

    .line 390
    .line 391
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    invoke-static {v2}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 399
    .line 400
    .line 401
    move-result v2

    .line 402
    if-eqz v2, :cond_5

    .line 403
    .line 404
    invoke-static {v0, p0}, LD1/c;->j(Ljava/lang/Class;Ljava/lang/reflect/Method;)Z

    .line 405
    .line 406
    .line 407
    move-result p0

    .line 408
    if-eqz p0, :cond_5

    .line 409
    .line 410
    move v1, v3

    .line 411
    :cond_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 412
    .line 413
    .line 414
    move-result-object p0

    .line 415
    return-object p0

    .line 416
    nop

    .line 417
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
