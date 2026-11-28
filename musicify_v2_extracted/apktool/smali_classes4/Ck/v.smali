.class public final synthetic LCk/v;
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
    iput p2, p0, LCk/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/v;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LCk/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCk/v;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lw0/E1;

    .line 11
    .line 12
    iget-object p0, p1, Lw0/E1;->a:Lw0/N4;

    .line 13
    .line 14
    check-cast v2, Lw0/N4;

    .line 15
    .line 16
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Ldk/a;

    .line 26
    .line 27
    const-string p0, "$this$buildSerialDescriptor"

    .line 28
    .line 29
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v2, Lfk/Z;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 38
    .line 39
    iput-object p0, p1, Ldk/a;->b:Ljava/util/List;

    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 45
    .line 46
    const-string p0, "$this$DisposableEffect"

    .line 47
    .line 48
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Lcom/apple/android/music/ui/modal/U0;

    .line 52
    .line 53
    check-cast v2, Lp1/a1;

    .line 54
    .line 55
    invoke-direct {p0, v2, v1}, Lcom/apple/android/music/ui/modal/U0;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_2
    check-cast p1, Landroid/content/Intent;

    .line 60
    .line 61
    check-cast v2, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 62
    .line 63
    invoke-virtual {v2}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getFlowInterrupted()Z

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getFlowInterrupted()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_0

    .line 82
    .line 83
    invoke-virtual {v2}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->resumeRedeemFlow()V

    .line 88
    .line 89
    .line 90
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 94
    .line 95
    check-cast p1, Ljava/lang/Throwable;

    .line 96
    .line 97
    invoke-static {v2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->d(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :pswitch_4
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 103
    .line 104
    sget-object p0, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 105
    .line 106
    const-string p0, "event"

    .line 107
    .line 108
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 112
    .line 113
    check-cast v2, Lcom/apple/android/music/library2/J;

    .line 114
    .line 115
    const/16 v3, 0x1f

    .line 116
    .line 117
    if-eqz p0, :cond_12

    .line 118
    .line 119
    if-eq p0, v3, :cond_12

    .line 120
    .line 121
    const/4 v4, 0x3

    .line 122
    if-ne p0, v4, :cond_1

    .line 123
    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :cond_1
    const/16 v4, 0x32

    .line 127
    .line 128
    if-eq p0, v4, :cond_2

    .line 129
    .line 130
    invoke-interface {v2, p1}, Lcom/apple/android/music/library2/J;->S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 131
    .line 132
    .line 133
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    if-eqz v5, :cond_11

    .line 138
    .line 139
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 140
    .line 141
    iget-object v5, v5, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 142
    .line 143
    if-nez v5, :cond_3

    .line 144
    .line 145
    goto/16 :goto_2

    .line 146
    .line 147
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    invoke-interface {v2, v5}, Lcom/apple/android/music/library2/J;->I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 151
    .line 152
    .line 153
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    invoke-interface {v2, v5}, Lcom/apple/android/music/library2/J;->I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    const/16 v7, 0x1e

    .line 161
    .line 162
    if-eqz v6, :cond_8

    .line 163
    .line 164
    const/4 v1, 0x1

    .line 165
    if-eq p0, v4, :cond_5

    .line 166
    .line 167
    const/16 v3, 0x3d

    .line 168
    .line 169
    if-eq p0, v3, :cond_4

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_4
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->F()V

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    if-eqz v3, :cond_6

    .line 181
    .line 182
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 183
    .line 184
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-ne v3, v1, :cond_6

    .line 189
    .line 190
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->removeErrorPage()V

    .line 191
    .line 192
    .line 193
    invoke-interface {v2, p1}, Lcom/apple/android/music/library2/J;->H(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 194
    .line 195
    .line 196
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    goto/16 :goto_4

    .line 199
    .line 200
    :cond_6
    :goto_0
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 201
    .line 202
    if-ne v5, v3, :cond_7

    .line 203
    .line 204
    invoke-interface {v2, v0, v0, v0, v1}, Lcom/apple/android/music/library2/J;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 205
    .line 206
    .line 207
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    goto/16 :goto_4

    .line 210
    .line 211
    :cond_7
    invoke-interface {v2, p1}, Lcom/apple/android/music/library2/J;->f0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 212
    .line 213
    .line 214
    goto :goto_1

    .line 215
    :cond_8
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 216
    .line 217
    if-ne v5, v0, :cond_b

    .line 218
    .line 219
    const/4 v0, 0x5

    .line 220
    if-eq p0, v0, :cond_a

    .line 221
    .line 222
    const/16 v0, 0x17

    .line 223
    .line 224
    if-eq p0, v0, :cond_9

    .line 225
    .line 226
    const/16 v0, 0x13

    .line 227
    .line 228
    if-eq p0, v0, :cond_a

    .line 229
    .line 230
    const/16 v0, 0x14

    .line 231
    .line 232
    if-eq p0, v0, :cond_a

    .line 233
    .line 234
    packed-switch p0, :pswitch_data_1

    .line 235
    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_9
    :pswitch_5
    invoke-interface {v2, v1}, Lcom/apple/android/music/library2/J;->showLoader(Z)V

    .line 239
    .line 240
    .line 241
    goto :goto_1

    .line 242
    :cond_a
    :pswitch_6
    invoke-interface {v2, p1}, Lcom/apple/android/music/library2/J;->n(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 243
    .line 244
    .line 245
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_b
    if-eq p0, v7, :cond_f

    .line 249
    .line 250
    if-eq p0, v3, :cond_e

    .line 251
    .line 252
    if-eq p0, v4, :cond_d

    .line 253
    .line 254
    const/16 v0, 0x33

    .line 255
    .line 256
    if-eq p0, v0, :cond_d

    .line 257
    .line 258
    const/16 v0, 0x3c

    .line 259
    .line 260
    if-eq p0, v0, :cond_c

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_c
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->F()V

    .line 264
    .line 265
    .line 266
    goto :goto_1

    .line 267
    :cond_d
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->g0()V

    .line 268
    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_e
    invoke-interface {v2, v1}, Lcom/apple/android/music/library2/J;->showLoader(Z)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->F()V

    .line 275
    .line 276
    .line 277
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->g0()V

    .line 278
    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_f
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->F()V

    .line 282
    .line 283
    .line 284
    :goto_1
    if-ne p0, v7, :cond_10

    .line 285
    .line 286
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getActivity()Landroid/app/Activity;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    if-eqz p0, :cond_10

    .line 291
    .line 292
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 293
    .line 294
    .line 295
    :cond_10
    invoke-interface {v2, p1}, Lcom/apple/android/music/library2/J;->H(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 296
    .line 297
    .line 298
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 299
    .line 300
    goto :goto_4

    .line 301
    :cond_11
    :goto_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 305
    .line 306
    goto :goto_4

    .line 307
    :cond_12
    :goto_3
    invoke-static {}, LF9/o;->t()Z

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    if-eqz v0, :cond_13

    .line 312
    .line 313
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->F()V

    .line 314
    .line 315
    .line 316
    :cond_13
    if-ne p0, v3, :cond_14

    .line 317
    .line 318
    invoke-interface {v2, v1}, Lcom/apple/android/music/library2/J;->showLoader(Z)V

    .line 319
    .line 320
    .line 321
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->g0()V

    .line 322
    .line 323
    .line 324
    invoke-interface {v2, p1}, Lcom/apple/android/music/library2/J;->H(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 325
    .line 326
    .line 327
    :cond_14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 328
    .line 329
    :goto_4
    return-object p0

    .line 330
    :pswitch_7
    check-cast p1, Ljava/lang/Throwable;

    .line 331
    .line 332
    if-eqz p1, :cond_15

    .line 333
    .line 334
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 335
    .line 336
    :cond_15
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 337
    .line 338
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 339
    .line 340
    if-eqz p0, :cond_16

    .line 341
    .line 342
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onDragOverScrollEnded()V

    .line 343
    .line 344
    .line 345
    iput-object v0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Q:LNj/J0;

    .line 346
    .line 347
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 348
    .line 349
    return-object p0

    .line 350
    :cond_16
    const-string p0, "playlistPageController"

    .line 351
    .line 352
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    throw v0

    .line 356
    :pswitch_8
    check-cast p1, LU0/c;

    .line 357
    .line 358
    check-cast v2, Lp0/p0;

    .line 359
    .line 360
    invoke-virtual {v2}, Lp0/p0;->r()V

    .line 361
    .line 362
    .line 363
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 364
    .line 365
    return-object p0

    .line 366
    :pswitch_9
    check-cast p1, Lm1/A;

    .line 367
    .line 368
    const-string p0, "it"

    .line 369
    .line 370
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    const-wide/16 v0, 0x0

    .line 374
    .line 375
    invoke-interface {p1, v0, v1}, Lm1/A;->I(J)J

    .line 376
    .line 377
    .line 378
    move-result-wide p0

    .line 379
    new-instance v0, LU0/c;

    .line 380
    .line 381
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 382
    .line 383
    .line 384
    check-cast v2, Lz0/t0;

    .line 385
    .line 386
    invoke-interface {v2, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 390
    .line 391
    return-object p0

    .line 392
    nop

    .line 393
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    :pswitch_data_1
    .packed-switch 0xa
        :pswitch_6
        :pswitch_6
        :pswitch_5
    .end packed-switch
.end method
