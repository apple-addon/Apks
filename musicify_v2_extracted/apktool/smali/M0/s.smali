.class public final synthetic LM0/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/V0;I)V
    .locals 0

    .line 1
    const/4 p2, 0x7

    iput p2, p0, LM0/s;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM0/s;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LM0/s;->a:I

    iput-object p1, p0, LM0/s;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    iget v3, p0, LM0/s;->a:I

    .line 5
    .line 6
    packed-switch v3, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lm1/A;

    .line 10
    .line 11
    const-string v0, "lc"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Loi/l;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, LX0/e;

    .line 29
    .line 30
    const-string v0, "$this$record"

    .line 31
    .line 32
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, LX0/c;

    .line 38
    .line 39
    invoke-interface {p0}, LX0/c;->Z1()V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_1
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lg0/b;

    .line 48
    .line 49
    iget-object p0, p0, Lg0/b;->h:Landroid/view/ActionMode;

    .line 50
    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/ActionMode;->invalidate()V

    .line 54
    .line 55
    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 60
    .line 61
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, LAh/b;

    .line 64
    .line 65
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_3
    check-cast p1, Ljava/lang/String;

    .line 72
    .line 73
    const-string v0, "it"

    .line 74
    .line 75
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p0, Lz0/t0;

    .line 81
    .line 82
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_4
    check-cast p1, Landroid/view/View;

    .line 89
    .line 90
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 91
    .line 92
    const-string v0, "view"

    .line 93
    .line 94
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast p0, Landroid/widget/FrameLayout;

    .line 103
    .line 104
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_5
    check-cast p1, Landroid/widget/TextView;

    .line 111
    .line 112
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast p0, Lcom/apple/android/music/player/V0;

    .line 115
    .line 116
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sget-object v3, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 120
    .line 121
    iget v4, p0, Lcom/apple/android/music/player/V0;->u:F

    .line 122
    .line 123
    iget p0, p0, Lcom/apple/android/music/player/V0;->v:F

    .line 124
    .line 125
    new-array v5, v1, [F

    .line 126
    .line 127
    aput v4, v5, v0

    .line 128
    .line 129
    aput p0, v5, v2

    .line 130
    .line 131
    invoke-static {v3, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    sget-object v5, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 136
    .line 137
    new-array v1, v1, [F

    .line 138
    .line 139
    aput v4, v1, v0

    .line 140
    .line 141
    aput p0, v1, v2

    .line 142
    .line 143
    invoke-static {v5, v1}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    filled-new-array {v3, p0}, [Landroid/animation/PropertyValuesHolder;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-static {p1, p0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    const/16 p1, 0x32

    .line 156
    .line 157
    int-to-long v0, p1

    .line 158
    invoke-virtual {p0, v0, v1}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 159
    .line 160
    .line 161
    const/16 p1, 0x15e

    .line 162
    .line 163
    int-to-long v0, p1

    .line 164
    invoke-virtual {p0, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 165
    .line 166
    .line 167
    sget-object p1, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    .line 168
    .line 169
    invoke-virtual {p0, p1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 170
    .line 171
    .line 172
    return-object p0

    .line 173
    :pswitch_6
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 174
    .line 175
    sget v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 176
    .line 177
    iget-object v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    sget-object v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$k;->a:[I

    .line 183
    .line 184
    iget-object v3, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    aget v0, v0, v4

    .line 191
    .line 192
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 195
    .line 196
    if-eq v0, v2, :cond_5

    .line 197
    .line 198
    if-eq v0, v1, :cond_4

    .line 199
    .line 200
    const/4 v1, 0x3

    .line 201
    if-eq v0, v1, :cond_3

    .line 202
    .line 203
    const/4 p1, 0x4

    .line 204
    if-eq v0, p1, :cond_2

    .line 205
    .line 206
    const/4 p1, 0x5

    .line 207
    if-eq v0, p1, :cond_2

    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->h:Lz0/C0;

    .line 211
    .line 212
    invoke-virtual {p0, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    goto :goto_0

    .line 216
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a()Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    if-eqz p1, :cond_6

    .line 221
    .line 222
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 227
    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a()Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    if-eqz p1, :cond_6

    .line 235
    .line 236
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-virtual {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->showContextualUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 245
    .line 246
    .line 247
    goto :goto_0

    .line 248
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a()Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    if-eqz p1, :cond_6

    .line 253
    .line 254
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    if-eqz p0, :cond_6

    .line 259
    .line 260
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 261
    .line 262
    .line 263
    :cond_6
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object p0

    .line 266
    :pswitch_7
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 269
    .line 270
    check-cast p1, Ljava/lang/Boolean;

    .line 271
    .line 272
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->j(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    return-object p0

    .line 277
    :pswitch_8
    check-cast p1, Ljava/lang/Boolean;

    .line 278
    .line 279
    sget-object v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 280
    .line 281
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast p0, Lq8/q4;

    .line 284
    .line 285
    iget-object p0, p0, Lq8/q4;->d0:Landroid/widget/ImageView;

    .line 286
    .line 287
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 288
    .line 289
    .line 290
    move-result p1

    .line 291
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 292
    .line 293
    .line 294
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 295
    .line 296
    return-object p0

    .line 297
    :pswitch_9
    check-cast p1, Ljava/lang/String;

    .line 298
    .line 299
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast p0, Lcom/apple/android/music/AMApplicationObserver;

    .line 302
    .line 303
    iget-object p0, p0, Lcom/apple/android/music/AMApplicationObserver;->a:Landroid/content/Context;

    .line 304
    .line 305
    invoke-static {p0, p1, v2}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendRegistrationToServer(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 306
    .line 307
    .line 308
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 309
    .line 310
    return-object p0

    .line 311
    :pswitch_a
    check-cast p1, Lp5/b;

    .line 312
    .line 313
    const-string v0, "db"

    .line 314
    .line 315
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast p0, Landroidx/room/u;

    .line 321
    .line 322
    iput-object p1, p0, Landroidx/room/u;->g:Lp5/b;

    .line 323
    .line 324
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 325
    .line 326
    return-object p0

    .line 327
    :pswitch_b
    check-cast p1, Lb0/R0;

    .line 328
    .line 329
    const-string v0, "$this$KeyboardActions"

    .line 330
    .line 331
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast p0, Loi/a;

    .line 337
    .line 338
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    return-object p0

    .line 344
    :pswitch_c
    iget-object p0, p0, LM0/s;->b:Ljava/lang/Object;

    .line 345
    .line 346
    check-cast p0, LM0/t;

    .line 347
    .line 348
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 349
    .line 350
    .line 351
    iget-object v0, p0, LM0/t;->g:Ljava/lang/Object;

    .line 352
    .line 353
    monitor-enter v0

    .line 354
    :try_start_0
    iget-object p0, p0, LM0/t;->i:LM0/t$a;

    .line 355
    .line 356
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    iget-object v1, p0, LM0/t$a;->b:Ljava/lang/Object;

    .line 360
    .line 361
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    iget v2, p0, LM0/t$a;->d:I

    .line 365
    .line 366
    iget-object v3, p0, LM0/t$a;->c:LF/G;

    .line 367
    .line 368
    if-nez v3, :cond_7

    .line 369
    .line 370
    new-instance v3, LF/G;

    .line 371
    .line 372
    const/4 v4, 0x0

    .line 373
    invoke-direct {v3, v4}, LF/G;-><init>(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    iput-object v3, p0, LM0/t$a;->c:LF/G;

    .line 377
    .line 378
    iget-object v4, p0, LM0/t$a;->f:LF/K;

    .line 379
    .line 380
    invoke-virtual {v4, v1, v3}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 384
    .line 385
    :cond_7
    invoke-virtual {p0, p1, v2, v1, v3}, LM0/t$a;->b(Ljava/lang/Object;ILjava/lang/Object;LF/G;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 386
    .line 387
    .line 388
    monitor-exit v0

    .line 389
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 390
    .line 391
    return-object p0

    .line 392
    :catchall_0
    move-exception p0

    .line 393
    monitor-exit v0

    .line 394
    throw p0

    .line 395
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
