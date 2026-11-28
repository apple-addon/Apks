.class public final synthetic LSb/F5;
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
    iput p2, p0, LSb/F5;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/F5;->b:Ljava/lang/Object;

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
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LSb/F5;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LSb/F5;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lz0/S;

    .line 12
    .line 13
    check-cast v3, Lw0/p2;

    .line 14
    .line 15
    invoke-virtual {v3}, Landroid/app/Dialog;->show()V

    .line 16
    .line 17
    .line 18
    new-instance p0, LW/d0;

    .line 19
    .line 20
    invoke-direct {p0, v3, v1}, LW/d0;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast v3, Ljava/lang/String;

    .line 25
    .line 26
    check-cast p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;

    .line 27
    .line 28
    invoke-static {v3, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->a(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_1
    check-cast v3, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 34
    .line 35
    check-cast p1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 36
    .line 37
    invoke-static {v3, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore;->f(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/player/a;

    .line 47
    .line 48
    check-cast v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 49
    .line 50
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->setPlaybackState(Lcom/apple/android/music/player/a;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 66
    .line 67
    const-string p0, "unpinItem"

    .line 68
    .line 69
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    check-cast v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-eqz p0, :cond_2

    .line 82
    .line 83
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-ne p0, v1, :cond_2

    .line 90
    .line 91
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 104
    .line 105
    if-ne v0, v4, :cond_1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_1
    move v1, v2

    .line 109
    :goto_0
    new-instance v0, LSb/K;

    .line 110
    .line 111
    const/4 v2, 0x2

    .line 112
    invoke-direct {v0, v3, v2, p1}, LSb/K;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p1, v1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->unpinItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    invoke-static {}, LA/b;->g()Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_3

    .line 124
    .line 125
    sget-object p0, LQb/a;->a:LQb/a;

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-static {}, LQb/a;->j()Z

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    if-eqz p0, :cond_3

    .line 135
    .line 136
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_3
    new-instance p0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 145
    .line 146
    const-string v1, "subscribe"

    .line 147
    .line 148
    invoke-direct {p0, v1, v0, v0}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const/16 v0, 0xf

    .line 152
    .line 153
    invoke-virtual {v3, v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :goto_1
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 161
    .line 162
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->UNPIN:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    const/4 v8, 0x0

    .line 177
    const/4 v9, 0x0

    .line 178
    const/4 v11, 0x0

    .line 179
    const-string v12, "contextualAction"

    .line 180
    .line 181
    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0

    .line 187
    :pswitch_4
    check-cast p1, Ljava/lang/String;

    .line 188
    .line 189
    const-string p0, "updated"

    .line 190
    .line 191
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    sget p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 195
    .line 196
    check-cast v3, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 197
    .line 198
    invoke-virtual {v3}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {p0, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->setConcernComments(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    return-object p0

    .line 208
    :pswitch_5
    check-cast p1, Lz0/S;

    .line 209
    .line 210
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 211
    .line 212
    const-string p0, "$this$DisposableEffect"

    .line 213
    .line 214
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 218
    .line 219
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    sget-object p1, Lcom/apple/android/music/viewmodel/h;->DARK:Lcom/apple/android/music/viewmodel/h;

    .line 224
    .line 225
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 226
    .line 227
    .line 228
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$a;

    .line 229
    .line 230
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 231
    .line 232
    .line 233
    return-object p0

    .line 234
    :pswitch_6
    check-cast p1, Ljava/lang/Boolean;

    .line 235
    .line 236
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 237
    .line 238
    .line 239
    move-result p0

    .line 240
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 241
    .line 242
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 243
    .line 244
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistPublicStateUpdated(Z)V

    .line 249
    .line 250
    .line 251
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 255
    .line 256
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 257
    .line 258
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 259
    .line 260
    if-eqz p0, :cond_5

    .line 261
    .line 262
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    if-eqz p0, :cond_4

    .line 267
    .line 268
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->w0()Landroid/os/Parcelable;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    :cond_4
    iput-object v0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->Q:Landroid/os/Parcelable;

    .line 273
    .line 274
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    .line 276
    return-object p0

    .line 277
    :cond_5
    const-string p0, "recyclerView"

    .line 278
    .line 279
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw v0

    .line 283
    :pswitch_8
    check-cast p1, Ldk/a;

    .line 284
    .line 285
    const-string p0, "$this$buildSerialDescriptor"

    .line 286
    .line 287
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    sget-object p0, Lfk/o0;->b:Lfk/g0;

    .line 291
    .line 292
    const-string v0, "type"

    .line 293
    .line 294
    const/16 v1, 0xc

    .line 295
    .line 296
    invoke-static {p1, v0, p0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 297
    .line 298
    .line 299
    new-instance p0, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    const-string v0, "kotlinx.serialization.Sealed<"

    .line 302
    .line 303
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    check-cast v3, Lbk/g;

    .line 307
    .line 308
    iget-object v0, v3, Lbk/g;->a:Lvi/d;

    .line 309
    .line 310
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    const/16 v0, 0x3e

    .line 318
    .line 319
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    sget-object v0, Ldk/i$a;->a:Ldk/i$a;

    .line 327
    .line 328
    new-array v2, v2, [Ldk/e;

    .line 329
    .line 330
    new-instance v4, LZ/k;

    .line 331
    .line 332
    const/4 v5, 0x3

    .line 333
    invoke-direct {v4, v3, v5}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 334
    .line 335
    .line 336
    invoke-static {p0, v0, v2, v4}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    const-string v0, "value"

    .line 341
    .line 342
    invoke-static {p1, v0, p0, v1}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 343
    .line 344
    .line 345
    iget-object p0, v3, Lbk/g;->b:Ljava/util/List;

    .line 346
    .line 347
    const-string v0, "<set-?>"

    .line 348
    .line 349
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    iput-object p0, p1, Ldk/a;->b:Ljava/util/List;

    .line 353
    .line 354
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 355
    .line 356
    return-object p0

    .line 357
    :pswitch_9
    check-cast p1, Lw1/L;

    .line 358
    .line 359
    sget-object p0, Lp0/S;->c:Lw1/K;

    .line 360
    .line 361
    new-instance v4, Lp0/Q;

    .line 362
    .line 363
    sget-object v5, Lb0/F0;->Cursor:Lb0/F0;

    .line 364
    .line 365
    check-cast v3, Lp0/r;

    .line 366
    .line 367
    invoke-interface {v3}, Lp0/r;->a()J

    .line 368
    .line 369
    .line 370
    move-result-wide v6

    .line 371
    sget-object v8, Lp0/P;->Middle:Lp0/P;

    .line 372
    .line 373
    const/4 v9, 0x1

    .line 374
    invoke-direct/range {v4 .. v9}, Lp0/Q;-><init>(Lb0/F0;JLp0/P;Z)V

    .line 375
    .line 376
    .line 377
    invoke-interface {p1, p0, v4}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 378
    .line 379
    .line 380
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 381
    .line 382
    return-object p0

    .line 383
    :pswitch_a
    check-cast v3, Landroidx/lifecycle/MediatorLiveData;

    .line 384
    .line 385
    invoke-virtual {v3, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 389
    .line 390
    return-object p0

    .line 391
    :pswitch_b
    check-cast p1, Lm1/y0$a;

    .line 392
    .line 393
    const-string p0, "$this$layout"

    .line 394
    .line 395
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    check-cast v3, Lm1/y0;

    .line 399
    .line 400
    const/4 p0, 0x0

    .line 401
    invoke-virtual {p1, v3, v2, v2, p0}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 402
    .line 403
    .line 404
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 405
    .line 406
    return-object p0

    .line 407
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
