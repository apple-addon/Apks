.class public final synthetic LY9/i;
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
    iput p2, p0, LY9/i;->a:I

    iput-object p1, p0, LY9/i;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lw7/f;LN8/d;)V
    .locals 0

    .line 2
    const/16 p1, 0xb

    iput p1, p0, LY9/i;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LY9/i;->b:Ljava/lang/Object;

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
    iget-object v3, p0, LY9/i;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LY9/i;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LC8/c;

    .line 12
    .line 13
    const-string p0, "event"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v3, Lz8/h;

    .line 19
    .line 20
    iget-object p0, v3, Lz8/h;->h:Lv8/b;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lv8/b;->g(LC8/c;)V

    .line 25
    .line 26
    .line 27
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    :cond_0
    return-object v2

    .line 30
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 31
    .line 32
    invoke-static {p1, v1}, Lw1/H;->k(Lw1/L;I)V

    .line 33
    .line 34
    .line 35
    check-cast v3, Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v3, p1}, Lw1/H;->l(Ljava/lang/String;Lw1/L;)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 44
    .line 45
    const-string p0, "$this$DisposableEffect"

    .line 46
    .line 47
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LN8/c$b;

    .line 51
    .line 52
    invoke-direct {p0}, LN8/c$b;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, LN8/c$b;->a:Ljava/lang/String;

    .line 56
    .line 57
    const-string p1, "ShelfItem"

    .line 58
    .line 59
    iput-object p1, p0, LN8/c$b;->b:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-virtual {p0, v0, v1}, LN8/c$b;->b(J)V

    .line 66
    .line 67
    .line 68
    check-cast v3, LN8/d;

    .line 69
    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {v3, p0, v2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    new-instance p0, Lw7/f0;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 86
    .line 87
    const-string p0, "it"

    .line 88
    .line 89
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    sget-object p0, Lja/Y;->a:Lja/Y;

    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast v3, Lcom/apple/android/music/library/model/LibrarySections;

    .line 102
    .line 103
    invoke-static {v3}, Lja/Y;->z(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const/4 v0, -0x1

    .line 108
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0, p1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Ljava/lang/Integer;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_3
    check-cast v3, Lg0/b;

    .line 120
    .line 121
    iget-object p0, v3, Lg0/b;->h:Landroid/view/ActionMode;

    .line 122
    .line 123
    if-eqz p0, :cond_2

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/view/ActionMode;->invalidateContentRect()V

    .line 126
    .line 127
    .line 128
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :pswitch_4
    move-object v0, p1

    .line 132
    check-cast v0, LX0/e;

    .line 133
    .line 134
    const-string p0, "$this$Canvas"

    .line 135
    .line 136
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    check-cast v3, [Lkotlin/Pair;

    .line 140
    .line 141
    const/4 p0, 0x3

    .line 142
    invoke-static {v3, p0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    check-cast p0, [Lkotlin/Pair;

    .line 147
    .line 148
    const/16 p1, 0xe

    .line 149
    .line 150
    const/4 v1, 0x0

    .line 151
    invoke-static {p0, v1, v1, p1}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    const/4 v8, 0x0

    .line 156
    const/4 v9, 0x0

    .line 157
    const-wide/16 v2, 0x0

    .line 158
    .line 159
    const-wide/16 v4, 0x0

    .line 160
    .line 161
    const/4 v6, 0x0

    .line 162
    const/4 v7, 0x0

    .line 163
    const/16 v10, 0x7e

    .line 164
    .line 165
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 166
    .line 167
    .line 168
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    .line 170
    return-object p0

    .line 171
    :pswitch_5
    check-cast p1, Ljava/lang/String;

    .line 172
    .line 173
    sget p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 174
    .line 175
    const-string p0, "newName"

    .line 176
    .line 177
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const/4 p0, 0x2

    .line 181
    check-cast v3, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 182
    .line 183
    invoke-static {v3, p1, v2, p0}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->h1(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 184
    .line 185
    .line 186
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    .line 188
    return-object p0

    .line 189
    :pswitch_6
    check-cast p1, Ljava/lang/Throwable;

    .line 190
    .line 191
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 192
    .line 193
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    check-cast v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 197
    .line 198
    iget-object p0, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 199
    .line 200
    iget-object p0, p0, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 201
    .line 202
    invoke-virtual {p0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 203
    .line 204
    .line 205
    iget-object p0, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 206
    .line 207
    iget-object p0, p0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 208
    .line 209
    invoke-virtual {p0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 210
    .line 211
    .line 212
    iget-boolean p0, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->M:Z

    .line 213
    .line 214
    if-eqz p0, :cond_3

    .line 215
    .line 216
    invoke-virtual {v3}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->p()LNj/r0;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    iput-object p0, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 221
    .line 222
    :cond_3
    iget-object p0, v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl$b;

    .line 223
    .line 224
    if-eqz p0, :cond_4

    .line 225
    .line 226
    sget-object p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->ON:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 227
    .line 228
    check-cast p0, Lcom/apple/android/music/player/fragment/V;

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/V;->a(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 231
    .line 232
    .line 233
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0

    .line 236
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 237
    .line 238
    sget p0, Lcom/apple/android/music/common/activity/y;->X0:I

    .line 239
    .line 240
    check-cast v3, Lcom/apple/android/music/common/activity/y;

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 243
    .line 244
    .line 245
    move-result p0

    .line 246
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    new-instance v4, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    const-string v5, "gotoMainActivity, consumptionOnlyModeLaunched = "

    .line 253
    .line 254
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    const-string v5, ", this = "

    .line 261
    .line 262
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    const-string v5, "y"

    .line 273
    .line 274
    invoke-static {v5, v4, v0}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 275
    .line 276
    .line 277
    if-eqz p0, :cond_5

    .line 278
    .line 279
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 280
    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_5
    invoke-static {}, LA/b;->g()Z

    .line 284
    .line 285
    .line 286
    move-result p0

    .line 287
    if-eqz p0, :cond_6

    .line 288
    .line 289
    sget-object p0, LQb/a;->a:LQb/a;

    .line 290
    .line 291
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-static {}, LQb/a;->h()Z

    .line 295
    .line 296
    .line 297
    move-result p0

    .line 298
    if-eqz p0, :cond_6

    .line 299
    .line 300
    const p0, 0x7f0a0b02

    .line 301
    .line 302
    .line 303
    goto :goto_0

    .line 304
    :cond_6
    const p0, 0x7f0a0b04

    .line 305
    .line 306
    .line 307
    :goto_0
    new-instance v0, Landroid/content/Intent;

    .line 308
    .line 309
    const-class v4, Lcom/apple/android/music/common/MainContentActivity;

    .line 310
    .line 311
    invoke-direct {v0, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 312
    .line 313
    .line 314
    const-string v4, "intent_destination_id"

    .line 315
    .line 316
    invoke-virtual {v0, v4, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 317
    .line 318
    .line 319
    if-eqz p1, :cond_7

    .line 320
    .line 321
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    if-eqz p0, :cond_7

    .line 326
    .line 327
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    invoke-virtual {v0, p0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 332
    .line 333
    .line 334
    :cond_7
    const-string p0, "startEnterTransition"

    .line 335
    .line 336
    const p1, 0x7f01000c

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 340
    .line 341
    .line 342
    const-string p0, "startExitTransition"

    .line 343
    .line 344
    const p1, 0x7f01000e

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 348
    .line 349
    .line 350
    const-string p0, "finishEnterTransition"

    .line 351
    .line 352
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 353
    .line 354
    .line 355
    const-string p0, "finishExitTransition"

    .line 356
    .line 357
    const p1, 0x7f01000d

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 364
    .line 365
    .line 366
    :goto_1
    iput-boolean v1, v3, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 367
    .line 368
    return-object v2

    .line 369
    :pswitch_8
    check-cast p1, Lkotlin/Pair;

    .line 370
    .line 371
    check-cast v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 372
    .line 373
    iget-object p0, v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->d:LE7/a;

    .line 374
    .line 375
    invoke-virtual {p0}, LE7/a;->a()V

    .line 376
    .line 377
    .line 378
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 379
    .line 380
    return-object p0

    .line 381
    :pswitch_9
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 382
    .line 383
    check-cast p1, Ljava/util/List;

    .line 384
    .line 385
    invoke-static {v3, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->h(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/util/List;)Landroidx/lifecycle/H;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    return-object p0

    .line 390
    :pswitch_a
    check-cast p1, Ljava/lang/Boolean;

    .line 391
    .line 392
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 393
    .line 394
    check-cast v3, Lq8/q4;

    .line 395
    .line 396
    iget-object p0, v3, Lq8/q4;->d0:Landroid/widget/ImageView;

    .line 397
    .line 398
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 399
    .line 400
    .line 401
    move-result p1

    .line 402
    if-eqz p1, :cond_8

    .line 403
    .line 404
    goto :goto_2

    .line 405
    :cond_8
    const/4 v0, 0x4

    .line 406
    :goto_2
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 407
    .line 408
    .line 409
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 410
    .line 411
    return-object p0

    .line 412
    :pswitch_b
    check-cast v3, Landroidx/room/w;

    .line 413
    .line 414
    check-cast p1, Landroidx/room/c;

    .line 415
    .line 416
    invoke-static {v3, p1}, Landroidx/room/w;->a(Landroidx/room/w;Landroidx/room/c;)Lp5/c;

    .line 417
    .line 418
    .line 419
    move-result-object p0

    .line 420
    return-object p0

    .line 421
    :pswitch_c
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 422
    .line 423
    const-string p0, "listener"

    .line 424
    .line 425
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    check-cast v3, LY9/f;

    .line 429
    .line 430
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 431
    .line 432
    .line 433
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 434
    .line 435
    return-object p0

    .line 436
    nop

    .line 437
    :pswitch_data_0
    .packed-switch 0x0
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
