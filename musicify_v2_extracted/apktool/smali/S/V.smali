.class public final synthetic LS/V;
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
    iput p2, p0, LS/V;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/V;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LS/V;->c:Ljava/lang/Object;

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
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LS/V;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v4, p0, LS/V;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LS/V;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Le0/g;

    .line 14
    .line 15
    check-cast v4, Loi/a;

    .line 16
    .line 17
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    check-cast v3, LO4/u;

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v3}, LO4/u;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    :cond_0
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-interface {p1}, Le0/g;->close()V

    .line 37
    .line 38
    .line 39
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/y;

    .line 43
    .line 44
    check-cast v4, Lcom/apple/android/music/common/MainActivity;

    .line 45
    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    invoke-virtual {v4}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move-object p0, v0

    .line 54
    :goto_0
    if-eqz p0, :cond_5

    .line 55
    .line 56
    check-cast v3, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 57
    .line 58
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    .line 63
    .line 64
    const v6, 0x7f0d0207

    .line 65
    .line 66
    .line 67
    invoke-static {v1, v6, p0, v2, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lq8/j3;

    .line 72
    .line 73
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v1, v5}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v1, v3}, Lq8/j3;->r0(Landroidx/lifecycle/H;)V

    .line 89
    .line 90
    .line 91
    if-eqz p1, :cond_3

    .line 92
    .line 93
    iget-object p1, p1, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 94
    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :cond_3
    invoke-virtual {v1, v0}, Lq8/j3;->setTitle(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2}, Lq8/j3;->o0(Z)V

    .line 105
    .line 106
    .line 107
    new-instance p1, Lcom/apple/android/music/common/views/j0;

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v3, "getContext(...)"

    .line 114
    .line 115
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-direct {p1, v0}, Lcom/apple/android/music/common/views/j0;-><init>(Landroid/content/Context;)V

    .line 119
    .line 120
    .line 121
    const/4 v0, 0x0

    .line 122
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/j0;->setProgress(F)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const v3, 0x7f06010b

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v3}, Landroid/content/Context;->getColor(I)I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    iget-object v3, p1, Lm/b;->a:Landroid/graphics/Paint;

    .line 137
    .line 138
    invoke-virtual {v3}, Landroid/graphics/Paint;->getColor()I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-eq v0, v5, :cond_4

    .line 143
    .line 144
    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 148
    .line 149
    .line 150
    :cond_4
    invoke-virtual {v1, p1}, Lq8/j3;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 151
    .line 152
    .line 153
    new-instance p1, LD1/g;

    .line 154
    .line 155
    const/4 v0, 0x6

    .line 156
    invoke-direct {p1, v4, v0}, LD1/g;-><init>(Ljava/lang/Object;I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, p1}, Lq8/j3;->p0(Loi/l;)V

    .line 160
    .line 161
    .line 162
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lrf/l;

    .line 163
    .line 164
    iget-object p1, p0, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 165
    .line 166
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 169
    .line 170
    .line 171
    iget-object p0, p0, Lrf/l;->a:Lcom/google/android/material/internal/NavigationMenuView;

    .line 172
    .line 173
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    invoke-virtual {p0, v2, v2, v2, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 178
    .line 179
    .line 180
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 184
    .line 185
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 186
    .line 187
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 188
    .line 189
    .line 190
    move-result p0

    .line 191
    if-nez p0, :cond_f

    .line 192
    .line 193
    sget-object p0, LEa/a;->a:LEa/a;

    .line 194
    .line 195
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    check-cast v4, Landroid/content/Intent;

    .line 199
    .line 200
    check-cast v3, Lcom/apple/android/music/common/MainActivity;

    .line 201
    .line 202
    const-string p0, "activity"

    .line 203
    .line 204
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    const-string p0, "query"

    .line 208
    .line 209
    invoke-virtual {v4, p0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    if-eqz p0, :cond_f

    .line 214
    .line 215
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-eqz p1, :cond_6

    .line 220
    .line 221
    goto/16 :goto_4

    .line 222
    .line 223
    :cond_6
    new-instance v8, LEa/a$a;

    .line 224
    .line 225
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 226
    .line 227
    invoke-direct {p1, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-direct {v8, p1}, LEa/a$a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    sget-object v3, LEa/b;->a:LEa/b;

    .line 238
    .line 239
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    sput-boolean v2, LEa/b;->f:Z

    .line 243
    .line 244
    sput-object p0, LEa/b;->c:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 247
    .line 248
    .line 249
    move-result p0

    .line 250
    if-nez p0, :cond_7

    .line 251
    .line 252
    const-string p0, "music"

    .line 253
    .line 254
    sput-object p0, LEa/b;->c:Ljava/lang/String;

    .line 255
    .line 256
    :cond_7
    if-eqz p1, :cond_e

    .line 257
    .line 258
    invoke-static {p1}, LEa/b;->l(Landroid/os/Bundle;)V

    .line 259
    .line 260
    .line 261
    const-string p0, "android.intent.extra.focus"

    .line 262
    .line 263
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    if-eqz p0, :cond_e

    .line 268
    .line 269
    const-string v3, "android.intent.extra.user_query"

    .line 270
    .line 271
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    sput-object v3, LEa/b;->d:Ljava/lang/String;

    .line 276
    .line 277
    if-eqz v3, :cond_8

    .line 278
    .line 279
    const-string v4, "playlist"

    .line 280
    .line 281
    invoke-static {v3, v4, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-ne v2, v1, :cond_8

    .line 286
    .line 287
    const-string p0, "vnd.android.cursor.item/playlist"

    .line 288
    .line 289
    :cond_8
    sget-object v1, LEa/b$c;->Companion:LEa/b$c$a;

    .line 290
    .line 291
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-static {p0}, LEa/b$c$a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    const-string v1, "android.intent.extra.title"

    .line 299
    .line 300
    if-nez p0, :cond_9

    .line 301
    .line 302
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    if-eqz v2, :cond_d

    .line 307
    .line 308
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    sput-object p1, LEa/b;->c:Ljava/lang/String;

    .line 313
    .line 314
    goto :goto_2

    .line 315
    :cond_9
    const-string v2, "android.intent.extra.artist"

    .line 316
    .line 317
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_a

    .line 322
    .line 323
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    sput-object v2, LEa/b;->e:Ljava/lang/String;

    .line 328
    .line 329
    :cond_a
    const-string v2, "PLAYLIST"

    .line 330
    .line 331
    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-eqz v2, :cond_d

    .line 336
    .line 337
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    if-eqz v2, :cond_b

    .line 342
    .line 343
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object p1

    .line 347
    goto :goto_1

    .line 348
    :cond_b
    sget-object p1, LEa/b;->c:Ljava/lang/String;

    .line 349
    .line 350
    if-eqz p1, :cond_c

    .line 351
    .line 352
    const-string v1, " playlist"

    .line 353
    .line 354
    const-string v2, ""

    .line 355
    .line 356
    invoke-static {p1, v1, v2}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    goto :goto_1

    .line 361
    :cond_c
    move-object p1, v0

    .line 362
    :goto_1
    sput-object p1, LEa/b;->c:Ljava/lang/String;

    .line 363
    .line 364
    :cond_d
    :goto_2
    move-object v7, p0

    .line 365
    goto :goto_3

    .line 366
    :cond_e
    move-object v7, v0

    .line 367
    :goto_3
    sget-object v9, LEa/b;->c:Ljava/lang/String;

    .line 368
    .line 369
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 370
    .line 371
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    sget-object p0, LEa/b;->h:LUj/d;

    .line 376
    .line 377
    new-instance v5, LEa/k;

    .line 378
    .line 379
    const/4 v10, 0x0

    .line 380
    invoke-direct/range {v5 .. v10}, LEa/k;-><init>(Landroid/content/Context;Ljava/lang/String;LEa/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 381
    .line 382
    .line 383
    const/4 p1, 0x3

    .line 384
    invoke-static {p0, v0, v0, v5, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 385
    .line 386
    .line 387
    sget-object p0, Lia/a;->a:Lia/a;

    .line 388
    .line 389
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 390
    .line 391
    .line 392
    invoke-static {v8}, Lia/a;->c(Lia/a$a;)V

    .line 393
    .line 394
    .line 395
    :cond_f
    :goto_4
    return-object v0

    .line 396
    :pswitch_2
    check-cast p1, Lm1/y0;

    .line 397
    .line 398
    if-eqz p1, :cond_10

    .line 399
    .line 400
    check-cast v3, LS/a0;

    .line 401
    .line 402
    invoke-interface {v3, p1}, LS/Y;->d(Lm1/y0;)I

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    invoke-interface {v3, p1}, LS/Y;->a(Lm1/y0;)I

    .line 407
    .line 408
    .line 409
    move-result p0

    .line 410
    goto :goto_5

    .line 411
    :cond_10
    move p0, v2

    .line 412
    :goto_5
    invoke-static {v2, p0}, LF/h;->a(II)J

    .line 413
    .line 414
    .line 415
    move-result-wide v0

    .line 416
    new-instance p0, LF/h;

    .line 417
    .line 418
    invoke-direct {p0, v0, v1}, LF/h;-><init>(J)V

    .line 419
    .line 420
    .line 421
    check-cast v4, LS/W;

    .line 422
    .line 423
    iput-object p0, v4, LS/W;->g:LF/h;

    .line 424
    .line 425
    iput-object p1, v4, LS/W;->e:Lm1/y0;

    .line 426
    .line 427
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 428
    .line 429
    return-object p0

    .line 430
    nop

    .line 431
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
