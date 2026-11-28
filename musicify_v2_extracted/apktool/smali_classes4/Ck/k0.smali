.class public final synthetic LCk/k0;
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
    iput p2, p0, LCk/k0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/k0;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LCk/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCk/k0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lo1/L0;

    .line 11
    .line 12
    const-string p0, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lx0/j0;

    .line 18
    .line 19
    iput-boolean v1, p1, Lx0/j0;->M:Z

    .line 20
    .line 21
    iget-object p0, p1, Lx0/j0;->L:Lx0/z;

    .line 22
    .line 23
    check-cast v2, Lw1/L;

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Lx0/z;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 33
    .line 34
    .line 35
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_0
    check-cast p1, Li1/x;

    .line 39
    .line 40
    invoke-static {p1, v0}, LOc/c;->m(Li1/x;Z)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    check-cast v2, Lb0/m1;

    .line 45
    .line 46
    invoke-interface {v2, v0, v1}, Lb0/m1;->e(J)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Li1/x;->a()V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 56
    .line 57
    check-cast v2, Lg0/b;

    .line 58
    .line 59
    iget-object p0, v2, Lg0/b;->e:LM0/t;

    .line 60
    .line 61
    invoke-virtual {p0}, LM0/t;->d()V

    .line 62
    .line 63
    .line 64
    new-instance p0, Lg0/g;

    .line 65
    .line 66
    invoke-direct {p0, v2}, Lg0/g;-><init>(Lg0/b;)V

    .line 67
    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_2
    check-cast p1, Landroid/net/Uri;

    .line 71
    .line 72
    sget p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 73
    .line 74
    const-string p0, "uri"

    .line 75
    .line 76
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 80
    .line 81
    const/4 p0, 0x0

    .line 82
    invoke-static {v2, p0, p1, v1}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->h1(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_3
    check-cast p1, LU0/c;

    .line 89
    .line 90
    check-cast v2, Loi/a;

    .line 91
    .line 92
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0

    .line 98
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 99
    .line 100
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 101
    .line 102
    if-nez p1, :cond_0

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-ne p0, v1, :cond_1

    .line 110
    .line 111
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 112
    .line 113
    if-eqz p0, :cond_14

    .line 114
    .line 115
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_8

    .line 119
    .line 120
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    const/4 v3, 0x7

    .line 128
    if-ne p0, v3, :cond_5

    .line 129
    .line 130
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 131
    .line 132
    if-eqz p0, :cond_3

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 135
    .line 136
    .line 137
    :cond_3
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 138
    .line 139
    if-eqz p0, :cond_4

    .line 140
    .line 141
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getManageCollabLiveData()Landroidx/lifecycle/H;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    new-instance p1, Landroid/os/Bundle;

    .line 169
    .line 170
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 171
    .line 172
    .line 173
    const-string v0, "refresh_pl_metadata"

    .line 174
    .line 175
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->setResultBundle(Landroid/os/Bundle;)V

    .line 179
    .line 180
    .line 181
    goto/16 :goto_8

    .line 182
    .line 183
    :cond_5
    :goto_1
    if-nez p1, :cond_6

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    const/16 v3, 0x8

    .line 191
    .line 192
    if-ne p0, v3, :cond_8

    .line 193
    .line 194
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 195
    .line 196
    if-eqz p0, :cond_7

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 199
    .line 200
    .line 201
    :cond_7
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->queryPlaylistCollaborators(Z)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_8

    .line 217
    .line 218
    :cond_8
    :goto_2
    if-nez p1, :cond_9

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 222
    .line 223
    .line 224
    move-result p0

    .line 225
    const/16 v3, 0x9

    .line 226
    .line 227
    if-ne p0, v3, :cond_a

    .line 228
    .line 229
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteUrl()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    const-string p1, "qrcode_url"

    .line 242
    .line 243
    invoke-static {p1, p0}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    const p1, 0x7f14033f

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    const-string v0, "qrcode_title"

    .line 255
    .line 256
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const p1, 0x7f14033e

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    const-string v0, "qrcode_subtitle"

    .line 267
    .line 268
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    const-string p1, "qrcode_height"

    .line 272
    .line 273
    const/16 v0, 0x1f4

    .line 274
    .line 275
    invoke-virtual {p0, p1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 276
    .line 277
    .line 278
    new-instance p1, Lcom/apple/android/music/common/QRCodeFragment;

    .line 279
    .line 280
    invoke-direct {p1}, Lcom/apple/android/music/common/QRCodeFragment;-><init>()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p1, p0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    const-string v0, "QRCOdeFragment"

    .line 291
    .line 292
    invoke-virtual {p1, p0, v0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    goto/16 :goto_8

    .line 296
    .line 297
    :cond_a
    :goto_3
    if-nez p1, :cond_b

    .line 298
    .line 299
    goto :goto_4

    .line 300
    :cond_b
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 301
    .line 302
    .line 303
    move-result p0

    .line 304
    const/16 v3, 0xa

    .line 305
    .line 306
    if-ne p0, v3, :cond_c

    .line 307
    .line 308
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 313
    .line 314
    .line 315
    move-result-object p0

    .line 316
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteUrl()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    if-eqz p0, :cond_14

    .line 321
    .line 322
    new-instance p1, Landroid/content/Intent;

    .line 323
    .line 324
    const-string v0, "android.intent.action.SEND"

    .line 325
    .line 326
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    const-string v0, "text/plain"

    .line 330
    .line 331
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 332
    .line 333
    .line 334
    const-string v0, "android.intent.extra.TEXT"

    .line 335
    .line 336
    invoke-virtual {p1, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 337
    .line 338
    .line 339
    const-string v0, "android.intent.extra.SUBJECT"

    .line 340
    .line 341
    const-string v1, ""

    .line 342
    .line 343
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 344
    .line 345
    .line 346
    const-string v0, "sms_body"

    .line 347
    .line 348
    invoke-virtual {p1, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 349
    .line 350
    .line 351
    const-string v0, "label"

    .line 352
    .line 353
    invoke-static {v0, p0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    invoke-virtual {p1, p0}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 358
    .line 359
    .line 360
    const p0, 0x7f140346

    .line 361
    .line 362
    .line 363
    invoke-virtual {v2, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    invoke-static {p1, p0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 368
    .line 369
    .line 370
    move-result-object p0

    .line 371
    const/high16 v0, 0x10000000

    .line 372
    .line 373
    invoke-virtual {p0, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {p1, v0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    if-eqz p1, :cond_14

    .line 389
    .line 390
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    invoke-virtual {p1, p0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 395
    .line 396
    .line 397
    goto/16 :goto_8

    .line 398
    .line 399
    :cond_c
    :goto_4
    const p0, 0x7f140295

    .line 400
    .line 401
    .line 402
    const/4 v3, 0x2

    .line 403
    const-string v4, "b"

    .line 404
    .line 405
    if-nez p1, :cond_d

    .line 406
    .line 407
    goto :goto_5

    .line 408
    :cond_d
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 409
    .line 410
    .line 411
    move-result v5

    .line 412
    const/4 v6, 0x4

    .line 413
    if-ne v5, v6, :cond_e

    .line 414
    .line 415
    new-instance p1, Ljava/util/ArrayList;

    .line 416
    .line 417
    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 418
    .line 419
    .line 420
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 421
    .line 422
    invoke-virtual {v2, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object p0

    .line 426
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/V;

    .line 427
    .line 428
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 429
    .line 430
    .line 431
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 438
    .line 439
    const v0, 0x7f140348

    .line 440
    .line 441
    .line 442
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/W;

    .line 447
    .line 448
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/W;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;)V

    .line 449
    .line 450
    .line 451
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 452
    .line 453
    .line 454
    invoke-static {p1, p0}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 455
    .line 456
    .line 457
    move-result-object p0

    .line 458
    const v0, 0x7f1405d0

    .line 459
    .line 460
    .line 461
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 466
    .line 467
    const v0, 0x7f1405cf

    .line 468
    .line 469
    .line 470
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 475
    .line 476
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 477
    .line 478
    invoke-static {p0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 479
    .line 480
    .line 481
    move-result-object p0

    .line 482
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 483
    .line 484
    .line 485
    move-result-object p1

    .line 486
    invoke-virtual {p0, p1, v4}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    goto/16 :goto_8

    .line 490
    .line 491
    :cond_e
    :goto_5
    if-nez p1, :cond_f

    .line 492
    .line 493
    goto :goto_6

    .line 494
    :cond_f
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 495
    .line 496
    .line 497
    move-result v5

    .line 498
    const/4 v6, 0x6

    .line 499
    if-ne v5, v6, :cond_10

    .line 500
    .line 501
    new-instance p1, Ljava/util/ArrayList;

    .line 502
    .line 503
    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 504
    .line 505
    .line 506
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 507
    .line 508
    invoke-virtual {v2, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object p0

    .line 512
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/V;

    .line 513
    .line 514
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 515
    .line 516
    .line 517
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 524
    .line 525
    const v1, 0x7f140347

    .line 526
    .line 527
    .line 528
    invoke-virtual {v2, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/X;

    .line 533
    .line 534
    invoke-direct {v3, v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/X;-><init>(Landroidx/fragment/app/o;I)V

    .line 535
    .line 536
    .line 537
    invoke-direct {p0, v1, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 538
    .line 539
    .line 540
    invoke-static {p1, p0}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 541
    .line 542
    .line 543
    move-result-object p0

    .line 544
    const v0, 0x7f1404a5

    .line 545
    .line 546
    .line 547
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 552
    .line 553
    const v0, 0x7f1404a4

    .line 554
    .line 555
    .line 556
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 561
    .line 562
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 563
    .line 564
    invoke-static {p0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 565
    .line 566
    .line 567
    move-result-object p0

    .line 568
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 569
    .line 570
    .line 571
    move-result-object p1

    .line 572
    invoke-virtual {p0, p1, v4}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    goto :goto_8

    .line 576
    :cond_10
    :goto_6
    if-nez p1, :cond_11

    .line 577
    .line 578
    goto :goto_7

    .line 579
    :cond_11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 580
    .line 581
    .line 582
    move-result p0

    .line 583
    const/16 v0, 0xb

    .line 584
    .line 585
    if-ne p0, v0, :cond_12

    .line 586
    .line 587
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 588
    .line 589
    .line 590
    move-result-object p0

    .line 591
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 592
    .line 593
    .line 594
    move-result-object p1

    .line 595
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 596
    .line 597
    .line 598
    invoke-static {p1}, Lgc/d;->i(Landroid/content/Context;)V

    .line 599
    .line 600
    .line 601
    goto :goto_8

    .line 602
    :cond_12
    :goto_7
    if-nez p1, :cond_13

    .line 603
    .line 604
    goto :goto_8

    .line 605
    :cond_13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 606
    .line 607
    .line 608
    move-result p0

    .line 609
    const/16 p1, 0xc

    .line 610
    .line 611
    if-ne p0, p1, :cond_14

    .line 612
    .line 613
    new-instance p0, Ljava/util/ArrayList;

    .line 614
    .line 615
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 616
    .line 617
    .line 618
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 619
    .line 620
    const v0, 0x7f1407a7

    .line 621
    .line 622
    .line 623
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/V;

    .line 628
    .line 629
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 630
    .line 631
    .line 632
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 633
    .line 634
    .line 635
    invoke-static {p0, p1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 636
    .line 637
    .line 638
    move-result-object p1

    .line 639
    const v0, 0x7f140320

    .line 640
    .line 641
    .line 642
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 647
    .line 648
    const v0, 0x7f140319

    .line 649
    .line 650
    .line 651
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 656
    .line 657
    iput-object p0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 658
    .line 659
    invoke-static {p1}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 660
    .line 661
    .line 662
    move-result-object p0

    .line 663
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 664
    .line 665
    .line 666
    move-result-object p1

    .line 667
    invoke-virtual {p0, p1, v4}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    :cond_14
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 671
    .line 672
    return-object p0

    .line 673
    :pswitch_5
    check-cast p1, Lw1/L;

    .line 674
    .line 675
    const-string p0, "$this$semantics"

    .line 676
    .line 677
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 678
    .line 679
    .line 680
    check-cast v2, Ljava/lang/String;

    .line 681
    .line 682
    invoke-static {v2, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 683
    .line 684
    .line 685
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 686
    .line 687
    return-object p0

    .line 688
    :pswitch_6
    check-cast p1, Lm1/y0$a;

    .line 689
    .line 690
    check-cast v2, Lm1/y0;

    .line 691
    .line 692
    invoke-static {p1, v2, v0, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 693
    .line 694
    .line 695
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 696
    .line 697
    return-object p0

    .line 698
    :pswitch_7
    check-cast p1, LV0/M;

    .line 699
    .line 700
    const-string p0, "$this$graphicsLayer"

    .line 701
    .line 702
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 703
    .line 704
    .line 705
    check-cast v2, LCk/r0;

    .line 706
    .line 707
    iget-object p0, v2, LCk/K;->t:LI/c;

    .line 708
    .line 709
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object p0

    .line 713
    check-cast p0, LU0/c;

    .line 714
    .line 715
    iget-wide v0, p0, LU0/c;->a:J

    .line 716
    .line 717
    const-wide v2, 0xffffffffL

    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    and-long/2addr v0, v2

    .line 723
    long-to-int p0, v0

    .line 724
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 725
    .line 726
    .line 727
    move-result p0

    .line 728
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 729
    .line 730
    .line 731
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 732
    .line 733
    return-object p0

    .line 734
    nop

    .line 735
    :pswitch_data_0
    .packed-switch 0x0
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
