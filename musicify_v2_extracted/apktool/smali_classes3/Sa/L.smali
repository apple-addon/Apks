.class public final synthetic LSa/L;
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
    iput p2, p0, LSa/L;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/L;->b:Ljava/lang/Object;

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
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LSa/L;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LSa/L;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/lang/Float;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    check-cast v1, Lw0/M4;

    .line 16
    .line 17
    iget-object p1, v1, Lw0/M4;->c:Lui/b;

    .line 18
    .line 19
    invoke-interface {p1}, Lui/c;->e()Ljava/lang/Comparable;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-interface {p1}, Lui/c;->f()Ljava/lang/Comparable;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ljava/lang/Number;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-static {p0, v2, v3}, Lui/j;->g(FFF)F

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    const/4 v2, 0x0

    .line 44
    iget v3, v1, Lw0/M4;->a:I

    .line 45
    .line 46
    if-lez v3, :cond_2

    .line 47
    .line 48
    add-int/2addr v3, v0

    .line 49
    if-ltz v3, :cond_2

    .line 50
    .line 51
    move v5, p0

    .line 52
    move v6, v5

    .line 53
    move v4, v2

    .line 54
    :goto_0
    invoke-interface {p1}, Lui/c;->e()Ljava/lang/Comparable;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    check-cast v7, Ljava/lang/Number;

    .line 59
    .line 60
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    invoke-interface {p1}, Lui/c;->f()Ljava/lang/Comparable;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    check-cast v8, Ljava/lang/Number;

    .line 69
    .line 70
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    int-to-float v9, v4

    .line 75
    int-to-float v10, v3

    .line 76
    div-float/2addr v9, v10

    .line 77
    invoke-static {v7, v8, v9}, LO1/q;->m(FFF)F

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    sub-float v8, v7, p0

    .line 82
    .line 83
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    cmpg-float v9, v9, v5

    .line 88
    .line 89
    if-gtz v9, :cond_0

    .line 90
    .line 91
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    move v6, v7

    .line 96
    :cond_0
    if-eq v4, v3, :cond_1

    .line 97
    .line 98
    add-int/2addr v4, v0

    .line 99
    goto :goto_0

    .line 100
    :cond_1
    move p0, v6

    .line 101
    :cond_2
    iget-object p1, v1, Lw0/M4;->d:Lz0/z0;

    .line 102
    .line 103
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    cmpg-float v3, p0, v3

    .line 108
    .line 109
    if-nez v3, :cond_3

    .line 110
    .line 111
    move v0, v2

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    invoke-virtual {p1}, Lz0/p1;->a()F

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    cmpg-float p1, p0, p1

    .line 118
    .line 119
    if-nez p1, :cond_4

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    iget-object p1, v1, Lw0/M4;->e:Loi/l;

    .line 123
    .line 124
    if-eqz p1, :cond_5

    .line 125
    .line 126
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    invoke-virtual {v1, p0}, Lw0/M4;->d(F)V

    .line 135
    .line 136
    .line 137
    :goto_1
    iget-object p0, v1, Lw0/M4;->b:Loi/a;

    .line 138
    .line 139
    if-eqz p0, :cond_6

    .line 140
    .line 141
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :cond_6
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :pswitch_0
    check-cast p1, LX0/e;

    .line 150
    .line 151
    const-string p0, "$this$record"

    .line 152
    .line 153
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    check-cast v1, LX0/c;

    .line 157
    .line 158
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 159
    .line 160
    .line 161
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 165
    .line 166
    const-string p0, "id"

    .line 167
    .line 168
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 172
    .line 173
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 174
    .line 175
    const-string p0, "key_profile_id"

    .line 176
    .line 177
    invoke-static {p0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    const/4 v5, 0x0

    .line 186
    const/4 v6, 0x0

    .line 187
    const v3, 0x7f0a0096

    .line 188
    .line 189
    .line 190
    const/16 v7, 0xc

    .line 191
    .line 192
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 193
    .line 194
    .line 195
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0

    .line 198
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 199
    .line 200
    check-cast v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 201
    .line 202
    iget-object p0, v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->b:Ljava/lang/String;

    .line 203
    .line 204
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_7

    .line 211
    .line 212
    iget-object p0, v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 213
    .line 214
    if-eqz p0, :cond_7

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 217
    .line 218
    .line 219
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    return-object p0

    .line 222
    :pswitch_3
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 223
    .line 224
    check-cast p1, Landroid/view/MenuItem;

    .line 225
    .line 226
    invoke-static {v1, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->t1(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Landroid/view/MenuItem;)Z

    .line 227
    .line 228
    .line 229
    move-result p0

    .line 230
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :pswitch_4
    check-cast v1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 236
    .line 237
    check-cast p1, Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-static {v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->l1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    return-object p0

    .line 244
    :pswitch_5
    check-cast p1, Lw1/L;

    .line 245
    .line 246
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 247
    .line 248
    const-string p0, "$this$clearAndSetSemantics"

    .line 249
    .line 250
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    check-cast v1, Ljava/lang/String;

    .line 254
    .line 255
    if-eqz v1, :cond_8

    .line 256
    .line 257
    invoke-static {v1, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 258
    .line 259
    .line 260
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 261
    .line 262
    return-object p0

    .line 263
    :pswitch_6
    check-cast p1, Ljava/lang/Integer;

    .line 264
    .line 265
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;

    .line 266
    .line 267
    if-nez p1, :cond_9

    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 271
    .line 272
    .line 273
    move-result p0

    .line 274
    if-ne p0, v0, :cond_a

    .line 275
    .line 276
    iget-object p0, v1, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;->c:Lcom/apple/android/music/common/views/Loader;

    .line 277
    .line 278
    if-eqz p0, :cond_11

    .line 279
    .line 280
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_7

    .line 284
    .line 285
    :cond_a
    :goto_3
    const-string p0, "b"

    .line 286
    .line 287
    const-string v0, "requireContext(...)"

    .line 288
    .line 289
    if-nez p1, :cond_b

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_b
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    const/4 v3, 0x5

    .line 297
    if-ne v2, v3, :cond_c

    .line 298
    .line 299
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    const/4 v8, 0x6

    .line 311
    const/4 v9, 0x0

    .line 312
    const/4 v6, 0x0

    .line 313
    const/4 v7, 0x0

    .line 314
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getRemoveCollabDialogBuilder$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/b$c;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    goto :goto_7

    .line 330
    :cond_c
    :goto_4
    if-nez p1, :cond_d

    .line 331
    .line 332
    goto :goto_6

    .line 333
    :cond_d
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    const/4 v3, 0x4

    .line 338
    if-ne v2, v3, :cond_f

    .line 339
    .line 340
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    const/4 v3, 0x0

    .line 360
    if-eqz v0, :cond_e

    .line 361
    .line 362
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    goto :goto_5

    .line 367
    :cond_e
    move-object v0, v3

    .line 368
    :goto_5
    invoke-virtual {p1, v2, v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getLeaveCollabDialogBuilder(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 369
    .line 370
    .line 371
    move-result-object p1

    .line 372
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/b$c;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 373
    .line 374
    .line 375
    move-result-object p1

    .line 376
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    goto :goto_7

    .line 384
    :cond_f
    :goto_6
    if-nez p1, :cond_10

    .line 385
    .line 386
    goto :goto_7

    .line 387
    :cond_10
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 388
    .line 389
    .line 390
    move-result p0

    .line 391
    const/16 p1, 0x8

    .line 392
    .line 393
    if-ne p0, p1, :cond_11

    .line 394
    .line 395
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 396
    .line 397
    .line 398
    move-result-object p0

    .line 399
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorsListReadOnly()V

    .line 400
    .line 401
    .line 402
    :cond_11
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 403
    .line 404
    return-object p0

    .line 405
    :pswitch_7
    check-cast p1, Ljava/lang/String;

    .line 406
    .line 407
    const-string p0, "it"

    .line 408
    .line 409
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->f:I

    .line 413
    .line 414
    check-cast v1, Lz0/t0;

    .line 415
    .line 416
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 420
    .line 421
    return-object p0

    .line 422
    :pswitch_8
    check-cast p1, Ljava/lang/Boolean;

    .line 423
    .line 424
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 425
    .line 426
    .line 427
    move-result p0

    .line 428
    check-cast v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 429
    .line 430
    invoke-static {v1, p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->c(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 431
    .line 432
    .line 433
    move-result-object p0

    .line 434
    return-object p0

    .line 435
    :pswitch_data_0
    .packed-switch 0x0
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
