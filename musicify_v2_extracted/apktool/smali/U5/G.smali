.class public final synthetic LU5/G;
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
    iput p2, p0, LU5/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/G;->b:Ljava/lang/Object;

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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LU5/G;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LU5/G;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lm1/y0$a;

    .line 12
    .line 13
    check-cast v3, Lm1/y0;

    .line 14
    .line 15
    invoke-static {p1, v3, v2, v2}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    check-cast v3, Lo0/q;

    .line 28
    .line 29
    iget-object p1, v3, Lo0/q;->b0:Lo0/q$a;

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    move v0, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iput-boolean p0, p1, Lo0/q$a;->c:Z

    .line 36
    .line 37
    invoke-static {v3}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 42
    .line 43
    .line 44
    invoke-static {v3}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 49
    .line 50
    .line 51
    invoke-static {v3}, Lo1/s;->a(Lo1/r;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 60
    .line 61
    const-string p0, "entity"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast v3, Lla/d;

    .line 67
    .line 68
    iget-object p0, v3, Lla/d;->k:LK/F;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, LK/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_2
    check-cast p1, LR0/d;

    .line 77
    .line 78
    iget-object p0, p1, LR0/d;->a:Landroid/view/DragEvent;

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/view/DragEvent;->getClipDescription()Landroid/content/ClipDescription;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast v3, LYb/a;

    .line 85
    .line 86
    invoke-virtual {v3}, LYb/a;->invoke()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Ljava/lang/Iterable;

    .line 91
    .line 92
    instance-of v1, p1, Ljava/util/Collection;

    .line 93
    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    move-object v1, p1

    .line 97
    check-cast v1, Ljava/util/Collection;

    .line 98
    .line 99
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_3

    .line 115
    .line 116
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, LL/a;

    .line 121
    .line 122
    sget-object v3, LL/a;->c:LL/a;

    .line 123
    .line 124
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-nez v3, :cond_4

    .line 129
    .line 130
    iget-object v1, v1, LL/a;->a:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {p0, v1}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_2

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_3
    :goto_1
    move v0, v2

    .line 140
    :cond_4
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :pswitch_3
    check-cast p1, Lm1/A;

    .line 146
    .line 147
    check-cast v3, Lz0/t0;

    .line 148
    .line 149
    invoke-interface {v3, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    .line 154
    return-object p0

    .line 155
    :pswitch_4
    check-cast p1, Lkotlin/Pair;

    .line 156
    .line 157
    sget p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->U0:I

    .line 158
    .line 159
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Ljava/lang/Number;

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    move-object v4, v3

    .line 173
    check-cast v4, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 174
    .line 175
    const/4 v3, 0x2

    .line 176
    if-eq p0, v3, :cond_7

    .line 177
    .line 178
    const/4 v3, 0x3

    .line 179
    if-eq p0, v3, :cond_6

    .line 180
    .line 181
    packed-switch p0, :pswitch_data_1

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1}, Lkotlin/Pair;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    goto/16 :goto_3

    .line 188
    .line 189
    :pswitch_5
    invoke-virtual {v4, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    check-cast p0, Landroid/os/Bundle;

    .line 197
    .line 198
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    if-eqz p0, :cond_8

    .line 202
    .line 203
    new-instance p1, Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 206
    .line 207
    .line 208
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 209
    .line 210
    const v2, 0x7f1407a7

    .line 211
    .line 212
    .line 213
    invoke-virtual {v4, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    const-string v0, "dialog_title"

    .line 224
    .line 225
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 230
    .line 231
    invoke-direct {v1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 232
    .line 233
    .line 234
    if-nez v0, :cond_5

    .line 235
    .line 236
    const v0, 0x7f1405db

    .line 237
    .line 238
    .line 239
    invoke-virtual {v4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    const-string v2, "getString(...)"

    .line 244
    .line 245
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    iput-object v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 249
    .line 250
    const-string v0, "dialog_message"

    .line 251
    .line 252
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    iput-object p0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 257
    .line 258
    iput-object p1, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-static {v1}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    invoke-virtual {v4}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    const-string v0, "b"

    .line 269
    .line 270
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    goto :goto_3

    .line 274
    :pswitch_6
    invoke-virtual {v4, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :pswitch_7
    invoke-virtual {v4, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 279
    .line 280
    .line 281
    goto :goto_3

    .line 282
    :cond_6
    new-instance p0, Lcom/apple/android/music/utils/J0;

    .line 283
    .line 284
    invoke-direct {p0}, Lcom/apple/android/music/utils/J0;-><init>()V

    .line 285
    .line 286
    .line 287
    const/4 v7, 0x0

    .line 288
    const/4 v8, 0x0

    .line 289
    const-string v5, "student"

    .line 290
    .line 291
    const-string v6, "offers"

    .line 292
    .line 293
    const/4 v9, 0x0

    .line 294
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    const/16 p1, 0x3e9

    .line 299
    .line 300
    invoke-virtual {v4, p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 301
    .line 302
    .line 303
    goto :goto_3

    .line 304
    :cond_7
    iget-object p0, v4, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->S0:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 305
    .line 306
    if-eqz p0, :cond_8

    .line 307
    .line 308
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 309
    .line 310
    .line 311
    :cond_8
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 312
    .line 313
    return-object p0

    .line 314
    :pswitch_8
    check-cast p1, Ljava/lang/Integer;

    .line 315
    .line 316
    check-cast v3, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 317
    .line 318
    iget-object p0, v3, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 319
    .line 320
    if-eqz p0, :cond_b

    .line 321
    .line 322
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    if-eqz v0, :cond_a

    .line 327
    .line 328
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 329
    .line 330
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    if-eqz v1, :cond_9

    .line 335
    .line 336
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    invoke-static {v1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    add-int/2addr v1, p1

    .line 345
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 346
    .line 347
    :cond_9
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 348
    .line 349
    .line 350
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 351
    .line 352
    return-object p0

    .line 353
    :cond_a
    new-instance p0, Ljava/lang/NullPointerException;

    .line 354
    .line 355
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 356
    .line 357
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    throw p0

    .line 361
    :cond_b
    const-string p0, "favoriteToolbarTooltipViewLayout"

    .line 362
    .line 363
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v1

    .line 367
    :pswitch_9
    check-cast p1, LV0/M;

    .line 368
    .line 369
    const-string p0, "$this$graphicsLayer"

    .line 370
    .line 371
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    check-cast v3, LI/c;

    .line 375
    .line 376
    invoke-virtual {v3}, LI/c;->d()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    check-cast p0, Ljava/lang/Number;

    .line 381
    .line 382
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 383
    .line 384
    .line 385
    move-result p0

    .line 386
    invoke-interface {p1, p0}, LV0/M;->a1(F)V

    .line 387
    .line 388
    .line 389
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 390
    .line 391
    return-object p0

    .line 392
    :pswitch_a
    check-cast v3, LY7/d;

    .line 393
    .line 394
    check-cast p1, Landroid/view/View;

    .line 395
    .line 396
    invoke-static {v3, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->c(LY7/d;Landroid/view/View;)Lkotlin/Unit;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    return-object p0

    .line 401
    :pswitch_b
    check-cast p1, Lcom/apple/android/music/common/views/Y;

    .line 402
    .line 403
    check-cast v3, Lcom/apple/android/music/common/views/Q;

    .line 404
    .line 405
    iget-object p0, v3, Lcom/apple/android/music/common/views/Q;->a:Landroidx/lifecycle/d0;

    .line 406
    .line 407
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object p0

    .line 411
    check-cast p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 412
    .line 413
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->onLongPressed(Lcom/apple/android/music/common/views/Y;)V

    .line 417
    .line 418
    .line 419
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 420
    .line 421
    return-object p0

    .line 422
    :pswitch_c
    check-cast p1, Landroid/net/Uri;

    .line 423
    .line 424
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 425
    .line 426
    if-eqz p1, :cond_c

    .line 427
    .line 428
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    check-cast v3, Lcom/apple/android/music/common/MainActivity;

    .line 432
    .line 433
    const/16 p0, 0x8

    .line 434
    .line 435
    invoke-static {p1, v3, v1, p0}, Lcom/apple/android/music/navigation/deeplink/e;->c(Landroid/net/Uri;Landroidx/fragment/app/t;Landroid/os/Bundle;I)V

    .line 436
    .line 437
    .line 438
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 439
    .line 440
    return-object p0

    .line 441
    :pswitch_d
    move-object v4, p1

    .line 442
    check-cast v4, Lm1/A;

    .line 443
    .line 444
    move-object v0, v3

    .line 445
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 446
    .line 447
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 448
    .line 449
    const-string p1, "collaborationToolbarTooltipViewLayout"

    .line 450
    .line 451
    if-eqz p0, :cond_10

    .line 452
    .line 453
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    if-eqz v2, :cond_f

    .line 458
    .line 459
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-nez v2, :cond_f

    .line 464
    .line 465
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 466
    .line 467
    if-eqz p0, :cond_e

    .line 468
    .line 469
    iget-object p0, p0, Lq8/tb;->Z:Lq8/T0;

    .line 470
    .line 471
    iget-object p0, p0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 472
    .line 473
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 474
    .line 475
    if-eqz v2, :cond_d

    .line 476
    .line 477
    const/4 v5, 0x4

    .line 478
    const/4 v6, 0x0

    .line 479
    const/4 v3, 0x0

    .line 480
    move-object v1, p0

    .line 481
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    goto :goto_4

    .line 485
    :cond_d
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    throw v1

    .line 489
    :cond_e
    const-string p0, "mBinding"

    .line 490
    .line 491
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    throw v1

    .line 495
    :cond_f
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/V1;

    .line 496
    .line 497
    invoke-direct {p1, v0, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/V1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lm1/A;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {p0, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 501
    .line 502
    .line 503
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 504
    .line 505
    return-object p0

    .line 506
    :cond_10
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    throw v1

    .line 510
    :pswitch_e
    check-cast v3, Ljava/lang/String;

    .line 511
    .line 512
    check-cast p1, Lo5/a;

    .line 513
    .line 514
    const-string p0, "_connection"

    .line 515
    .line 516
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    const-string p0, "SELECT state FROM workspec WHERE id=?"

    .line 520
    .line 521
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 522
    .line 523
    .line 524
    move-result-object p0

    .line 525
    :try_start_0
    invoke-interface {p0, v0, v3}, Lo5/c;->J(ILjava/lang/String;)V

    .line 526
    .line 527
    .line 528
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 529
    .line 530
    .line 531
    move-result p1

    .line 532
    if-eqz p1, :cond_13

    .line 533
    .line 534
    invoke-interface {p0, v2}, Lo5/c;->N(I)Z

    .line 535
    .line 536
    .line 537
    move-result p1

    .line 538
    if-eqz p1, :cond_11

    .line 539
    .line 540
    move-object p1, v1

    .line 541
    goto :goto_5

    .line 542
    :cond_11
    invoke-interface {p0, v2}, Lo5/c;->n0(I)J

    .line 543
    .line 544
    .line 545
    move-result-wide v2

    .line 546
    long-to-int p1, v2

    .line 547
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 548
    .line 549
    .line 550
    move-result-object p1

    .line 551
    :goto_5
    if-nez p1, :cond_12

    .line 552
    .line 553
    goto :goto_6

    .line 554
    :cond_12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 555
    .line 556
    .line 557
    move-result p1

    .line 558
    invoke-static {p1}, LU5/X;->f(I)LM5/C$b;

    .line 559
    .line 560
    .line 561
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 562
    goto :goto_6

    .line 563
    :catchall_0
    move-exception v0

    .line 564
    move-object p1, v0

    .line 565
    goto :goto_7

    .line 566
    :cond_13
    :goto_6
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 567
    .line 568
    .line 569
    return-object v1

    .line 570
    :goto_7
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 571
    .line 572
    .line 573
    throw p1

    .line 574
    nop

    .line 575
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    :pswitch_data_1
    .packed-switch 0x67
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch
.end method
