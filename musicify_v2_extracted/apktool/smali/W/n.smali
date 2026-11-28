.class public final synthetic LW/n;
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
    iput p2, p0, LW/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LW/n;->b:Ljava/lang/Object;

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
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    iget-object v4, p0, LW/n;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LW/n;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LO1/l;

    .line 13
    .line 14
    iget-wide p0, p1, LO1/l;->a:J

    .line 15
    .line 16
    const-wide v0, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p0, v0

    .line 22
    long-to-int p0, p0

    .line 23
    int-to-float p0, p0

    .line 24
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast v4, Loi/l;

    .line 29
    .line 30
    invoke-interface {v4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 37
    .line 38
    check-cast v4, Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v4, p1}, Lw1/H;->l(Ljava/lang/String;Lw1/L;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lw1/D;->t:Lw1/K;

    .line 44
    .line 45
    sget-object v0, Lw1/H;->a:[Lvi/l;

    .line 46
    .line 47
    const/16 v1, 0xb

    .line 48
    .line 49
    aget-object v0, v0, v1

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_1
    check-cast p1, Li1/x;

    .line 63
    .line 64
    iget-wide v0, p1, Li1/x;->c:J

    .line 65
    .line 66
    check-cast v4, Lp0/q;

    .line 67
    .line 68
    invoke-interface {v4, v0, v1}, Lp0/q;->b(J)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-eqz p0, :cond_0

    .line 73
    .line 74
    invoke-virtual {p1}, Li1/x;->a()V

    .line 75
    .line 76
    .line 77
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_2
    check-cast p1, Lz0/S;

    .line 81
    .line 82
    new-instance p0, Li0/f;

    .line 83
    .line 84
    check-cast v4, Li0/c;

    .line 85
    .line 86
    invoke-direct {p0, v4}, Li0/f;-><init>(Li0/c;)V

    .line 87
    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_3
    check-cast p1, LX0/c;

    .line 91
    .line 92
    const-string p0, "$this$drawWithContent"

    .line 93
    .line 94
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance p0, LBa/f0;

    .line 98
    .line 99
    const/4 v0, 0x7

    .line 100
    invoke-direct {p0, p1, v0}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    check-cast v4, LY0/e;

    .line 104
    .line 105
    invoke-static {p1, v4, p0}, LX0/e;->t0(LX0/c;LY0/e;Loi/l;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1, v4}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_4
    check-cast p1, LU/E;

    .line 115
    .line 116
    const-string p0, "$this$LazyColumnBottomSheet"

    .line 117
    .line 118
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    check-cast v4, Lcom/apple/android/music/ui/modal/y0;

    .line 122
    .line 123
    if-eqz v4, :cond_5

    .line 124
    .line 125
    iget-object p0, v4, Lcom/apple/android/music/ui/modal/y0;->a:Ljava/util/ArrayList;

    .line 126
    .line 127
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    if-eqz v5, :cond_5

    .line 136
    .line 137
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    add-int/lit8 v6, v3, 0x1

    .line 142
    .line 143
    if-ltz v3, :cond_4

    .line 144
    .line 145
    check-cast v5, Lcom/apple/android/music/ui/modal/K;

    .line 146
    .line 147
    iget-object v7, v5, Lcom/apple/android/music/ui/modal/K;->a:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-eqz v7, :cond_1

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_1
    iget-boolean v7, v5, Lcom/apple/android/music/ui/modal/K;->b:Z

    .line 157
    .line 158
    if-eqz v7, :cond_2

    .line 159
    .line 160
    new-instance v7, Lcom/apple/android/music/ui/modal/F;

    .line 161
    .line 162
    invoke-direct {v7, v5}, Lcom/apple/android/music/ui/modal/F;-><init>(Lcom/apple/android/music/ui/modal/K;)V

    .line 163
    .line 164
    .line 165
    new-instance v5, LH0/h;

    .line 166
    .line 167
    const v8, 0x764a275e

    .line 168
    .line 169
    .line 170
    invoke-direct {v5, v8, v7, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 171
    .line 172
    .line 173
    const/4 v7, 0x2

    .line 174
    const-string v8, "library_pin_actions"

    .line 175
    .line 176
    invoke-static {p1, v8, v5, v7}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 177
    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_2
    iget-object v5, v5, Lcom/apple/android/music/ui/modal/K;->a:Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    new-instance v8, Lb9/a;

    .line 187
    .line 188
    invoke-direct {v8, v5, v0}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    new-instance v9, Lcom/apple/android/music/ui/modal/G;

    .line 192
    .line 193
    invoke-direct {v9, v5}, Lcom/apple/android/music/ui/modal/G;-><init>(Ljava/util/ArrayList;)V

    .line 194
    .line 195
    .line 196
    new-instance v5, LH0/h;

    .line 197
    .line 198
    const v10, 0xeef87cc

    .line 199
    .line 200
    .line 201
    invoke-direct {v5, v10, v9, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 202
    .line 203
    .line 204
    invoke-static {p1, v7, v8, v5, v0}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 205
    .line 206
    .line 207
    :goto_1
    invoke-static {p0}, Lbi/o;->s(Ljava/util/List;)I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eq v5, v3, :cond_3

    .line 212
    .line 213
    sget-object v3, Lcom/apple/android/music/ui/modal/N;->a:LH0/h;

    .line 214
    .line 215
    const/4 v5, 0x3

    .line 216
    invoke-static {p1, v1, v3, v5}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 217
    .line 218
    .line 219
    :cond_3
    :goto_2
    move v3, v6

    .line 220
    goto :goto_0

    .line 221
    :cond_4
    invoke-static {}, Lbi/o;->z()V

    .line 222
    .line 223
    .line 224
    throw v1

    .line 225
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    return-object p0

    .line 228
    :pswitch_5
    check-cast p1, Landroid/view/View;

    .line 229
    .line 230
    const-string p0, "<this>"

    .line 231
    .line 232
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 236
    .line 237
    .line 238
    move-result p0

    .line 239
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    check-cast v4, LY7/d;

    .line 244
    .line 245
    invoke-virtual {v4, p0, p1}, LY7/d;->f(II)V

    .line 246
    .line 247
    .line 248
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 249
    .line 250
    return-object p0

    .line 251
    :pswitch_6
    check-cast p1, [Ljava/lang/String;

    .line 252
    .line 253
    if-eqz p1, :cond_6

    .line 254
    .line 255
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    move-object v1, p0

    .line 260
    check-cast v1, Ljava/lang/String;

    .line 261
    .line 262
    :cond_6
    if-eqz v1, :cond_7

    .line 263
    .line 264
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    if-lez p0, :cond_7

    .line 269
    .line 270
    check-cast v4, Lz0/t0;

    .line 271
    .line 272
    invoke-interface {v4, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    new-instance p0, LP9/e;

    .line 276
    .line 277
    sget-object p1, Lcom/apple/android/music/viewmodel/g;->LIBRARY_PINS_FORCE_NEW_QUERY:Lcom/apple/android/music/viewmodel/g;

    .line 278
    .line 279
    invoke-direct {p0, p1, v3}, LP9/e;-><init>(Lcom/apple/android/music/viewmodel/g;I)V

    .line 280
    .line 281
    .line 282
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 283
    .line 284
    .line 285
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 286
    .line 287
    return-object p0

    .line 288
    :pswitch_7
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 289
    .line 290
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 291
    .line 292
    invoke-static {v4, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->b(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    return-object p0

    .line 297
    :pswitch_8
    check-cast p1, Lr9/c;

    .line 298
    .line 299
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 300
    .line 301
    iget-object p0, v4, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 302
    .line 303
    if-eqz p0, :cond_8

    .line 304
    .line 305
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-virtual {p0, v0, p1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 317
    .line 318
    return-object p0

    .line 319
    :pswitch_9
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 320
    .line 321
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 322
    .line 323
    check-cast v4, Lq8/q4;

    .line 324
    .line 325
    invoke-virtual {v4, p1}, Lq8/q4;->r0(Landroid/graphics/drawable/Drawable;)V

    .line 326
    .line 327
    .line 328
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 329
    .line 330
    return-object p0

    .line 331
    :pswitch_a
    check-cast p1, Lo5/c;

    .line 332
    .line 333
    const-string p0, "it"

    .line 334
    .line 335
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    new-instance p0, Landroidx/room/b;

    .line 339
    .line 340
    invoke-direct {p0, p1}, Landroidx/room/b;-><init>(Lo5/c;)V

    .line 341
    .line 342
    .line 343
    check-cast v4, LCk/i0;

    .line 344
    .line 345
    invoke-virtual {v4, p0}, LCk/i0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 349
    .line 350
    return-object p0

    .line 351
    :pswitch_b
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 352
    .line 353
    const-string p0, "listener"

    .line 354
    .line 355
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    check-cast v4, LY9/f;

    .line 359
    .line 360
    invoke-virtual {v4}, LY9/f;->getShuffleMode()I

    .line 361
    .line 362
    .line 363
    move-result p0

    .line 364
    invoke-interface {p1, v4, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V

    .line 365
    .line 366
    .line 367
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 368
    .line 369
    return-object p0

    .line 370
    :pswitch_c
    check-cast p1, Lb0/R0;

    .line 371
    .line 372
    const-string p0, "$this$KeyboardActions"

    .line 373
    .line 374
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    check-cast v4, Loi/a;

    .line 378
    .line 379
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 383
    .line 384
    return-object p0

    .line 385
    :pswitch_d
    check-cast p1, Lm1/y0$a;

    .line 386
    .line 387
    check-cast v4, Lm1/y0;

    .line 388
    .line 389
    invoke-static {p1, v4, v3, v3}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 390
    .line 391
    .line 392
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 393
    .line 394
    return-object p0

    .line 395
    :pswitch_data_0
    .packed-switch 0x0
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
