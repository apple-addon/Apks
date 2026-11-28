.class public final synthetic LI/A0;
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
    iput p2, p0, LI/A0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/A0;->b:Ljava/lang/Object;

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
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v3, p0, LI/A0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LI/A0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, LI/C0$d;

    .line 12
    .line 13
    iget-object p0, v3, LI/C0$d;->h:Lz0/C0;

    .line 14
    .line 15
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 v0, 0x0

    .line 26
    cmpl-float p0, p0, v0

    .line 27
    .line 28
    if-lez p0, :cond_0

    .line 29
    .line 30
    move v1, v2

    .line 31
    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast v3, Lw0/n4;

    .line 37
    .line 38
    iget-object p0, v3, Lw0/n4;->c:LI/l;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_1
    check-cast v3, Llb/b;

    .line 42
    .line 43
    iget-object p0, v3, Llb/b;->e:Lai/t;

    .line 44
    .line 45
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_2
    check-cast v3, LN8/d;

    .line 53
    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-static {}, Lk7/f;->a()LN8/c;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string v0, "0"

    .line 61
    .line 62
    invoke-virtual {v3, p0, v0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_3
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v1, "approveFollowRequests(all) rejected httpStatusCode="

    .line 79
    .line 80
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_4
    check-cast v3, Lm7/c;

    .line 92
    .line 93
    invoke-static {v3}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->a(Lm7/c;)I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :pswitch_5
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 103
    .line 104
    check-cast v3, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 105
    .line 106
    invoke-static {v3, v0, v2, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getProfileId()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-nez p0, :cond_3

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    new-instance v6, Landroid/os/Bundle;

    .line 121
    .line 122
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-static {v6}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 126
    .line 127
    .line 128
    sget-object v0, Ll8/a;->CONCERN_TYPE_PROFILE:Ll8/a;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const-string v1, "concern_type"

    .line 135
    .line 136
    invoke-virtual {v6, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string v0, "connect_post_id"

    .line 140
    .line 141
    invoke-virtual {v6, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    const v5, 0x7f0a0944

    .line 149
    .line 150
    .line 151
    const/16 v9, 0xc

    .line 152
    .line 153
    const/4 v7, 0x0

    .line 154
    const/4 v8, 0x0

    .line 155
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 156
    .line 157
    .line 158
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    return-object p0

    .line 161
    :pswitch_6
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 162
    .line 163
    check-cast v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 164
    .line 165
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p0, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->setSignOutDialogOpen(Z)V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/apple/android/music/player2/m;->getId()I

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    check-cast v3, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 182
    .line 183
    invoke-virtual {v3, p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setBottomSheetMenuId(I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v3, v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setShowBottomSheet(Z)V

    .line 187
    .line 188
    .line 189
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :pswitch_8
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 193
    .line 194
    check-cast v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 195
    .line 196
    invoke-interface {v3}, Lcom/apple/android/music/library2/J;->B0()V

    .line 197
    .line 198
    .line 199
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0

    .line 202
    :pswitch_9
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 203
    .line 204
    check-cast v3, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 205
    .line 206
    invoke-virtual {v3}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->setEditMode(Z)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->updatePinItemNewPositions()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    if-nez v4, :cond_4

    .line 225
    .line 226
    goto :goto_1

    .line 227
    :cond_4
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 228
    .line 229
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 230
    .line 231
    const/4 v11, 0x0

    .line 232
    const-string v12, "contextualAction"

    .line 233
    .line 234
    const-string v7, "Done"

    .line 235
    .line 236
    const/4 v8, 0x0

    .line 237
    const/4 v9, 0x0

    .line 238
    const/4 v10, 0x0

    .line 239
    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 243
    .line 244
    return-object p0

    .line 245
    :pswitch_a
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 246
    .line 247
    move-object v4, v3

    .line 248
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 249
    .line 250
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-static {v4}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->startAddMusicMode(Landroid/os/Bundle;LO4/w;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 273
    .line 274
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 275
    .line 276
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 277
    .line 278
    const-string v8, "addMusic"

    .line 279
    .line 280
    const/4 v11, 0x0

    .line 281
    const/4 v9, 0x0

    .line 282
    const/4 v10, 0x0

    .line 283
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 284
    .line 285
    .line 286
    move-object v5, v6

    .line 287
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 288
    .line 289
    .line 290
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD_SONG:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 291
    .line 292
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v8

    .line 296
    const/4 v9, 0x0

    .line 297
    const/4 v10, 0x0

    .line 298
    const-string v7, "contextualAction"

    .line 299
    .line 300
    const/16 v11, 0x1e8

    .line 301
    .line 302
    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 303
    .line 304
    .line 305
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    return-object p0

    .line 308
    :pswitch_b
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 309
    .line 310
    check-cast v3, Lz0/t0;

    .line 311
    .line 312
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object p0

    .line 316
    check-cast p0, Ljava/util/List;

    .line 317
    .line 318
    if-eqz p0, :cond_5

    .line 319
    .line 320
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    :cond_5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    return-object p0

    .line 329
    :pswitch_c
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 330
    .line 331
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->r1(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)Lic/a;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    return-object p0

    .line 336
    :pswitch_d
    check-cast v3, Loi/a;

    .line 337
    .line 338
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    return-object p0

    .line 344
    :pswitch_e
    check-cast v3, Lcom/apple/android/music/social/lightidentity/a;

    .line 345
    .line 346
    iget-object p0, v3, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 347
    .line 348
    if-eqz p0, :cond_6

    .line 349
    .line 350
    iget-object p0, p0, Lq8/i7;->d0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 351
    .line 352
    if-eqz p0, :cond_6

    .line 353
    .line 354
    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 355
    .line 356
    .line 357
    :cond_6
    iget-object p0, v3, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 358
    .line 359
    if-eqz p0, :cond_7

    .line 360
    .line 361
    iget-object p0, p0, Lq8/i7;->d0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 362
    .line 363
    if-eqz p0, :cond_7

    .line 364
    .line 365
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 366
    .line 367
    .line 368
    :cond_7
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    if-eqz p0, :cond_8

    .line 373
    .line 374
    const-string v1, "input_method"

    .line 375
    .line 376
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    goto :goto_2

    .line 381
    :cond_8
    move-object p0, v0

    .line 382
    :goto_2
    check-cast p0, Landroid/view/inputmethod/InputMethodManager;

    .line 383
    .line 384
    if-eqz p0, :cond_a

    .line 385
    .line 386
    iget-object v1, v3, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 387
    .line 388
    if-eqz v1, :cond_9

    .line 389
    .line 390
    iget-object v0, v1, Lq8/i7;->d0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 391
    .line 392
    :cond_9
    invoke-virtual {p0, v0, v2}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 393
    .line 394
    .line 395
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 396
    .line 397
    return-object p0

    .line 398
    :pswitch_f
    check-cast v3, LX/d;

    .line 399
    .line 400
    invoke-virtual {v3}, LX/d;->o()I

    .line 401
    .line 402
    .line 403
    move-result p0

    .line 404
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 405
    .line 406
    .line 407
    move-result-object p0

    .line 408
    return-object p0

    .line 409
    :pswitch_10
    check-cast v3, Lz0/q0;

    .line 410
    .line 411
    invoke-interface {v3}, Lz0/q0;->a()F

    .line 412
    .line 413
    .line 414
    move-result p0

    .line 415
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 416
    .line 417
    .line 418
    move-result-object p0

    .line 419
    return-object p0

    .line 420
    :pswitch_11
    check-cast v3, LI/C0;

    .line 421
    .line 422
    invoke-virtual {v3}, LI/C0;->b()J

    .line 423
    .line 424
    .line 425
    move-result-wide v0

    .line 426
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    return-object p0

    .line 431
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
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
