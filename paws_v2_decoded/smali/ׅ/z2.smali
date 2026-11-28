.class public final synthetic Lׅ/z2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/z2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 13

    .line 1
    iget v0, p0, Lׅ/z2;->B:I

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p2, Lcom/maxmpz/audioplayer/preference/TagsPreference;

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, [Z

    .line 19
    .line 20
    sget v1, Lcom/maxmpz/audioplayer/preference/TagsPreference;->o:I

    .line 21
    .line 22
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->getView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroid/view/ViewGroup;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const v1, 0x7f0d0235

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/maxmpz/widget/base/EditText;

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    iget-object p2, p2, Lcom/maxmpz/audioplayer/preference/TagsPreference;->K:Lcom/maxmpz/audioplayer/preference/TagsEdit;

    .line 44
    .line 45
    if-eqz p2, :cond_0

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    aget-boolean v0, v0, v3

    .line 56
    .line 57
    new-instance v1, Lׅ/rn;

    .line 58
    .line 59
    invoke-direct {v1, p1, p2, v0}, Lׅ/rn;-><init>(Ljava/lang/String;Lcom/maxmpz/audioplayer/preference/TagsEdit;Z)V

    .line 60
    .line 61
    .line 62
    const-wide/16 v2, 0x0

    .line 63
    .line 64
    invoke-virtual {p2, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void

    .line 68
    :pswitch_0
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Lׅ/vr1;

    .line 71
    .line 72
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p2, Landroid/preference/Preference;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    check-cast p2, Landroid/preference/SwitchPreference;

    .line 80
    .line 81
    invoke-virtual {p2, v4}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 82
    .line 83
    .line 84
    :try_start_0
    iget-object p1, p1, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 85
    .line 86
    new-instance p2, Landroid/content/Intent;

    .line 87
    .line 88
    const-string v0, "android.settings.action.MANAGE_OVERLAY_PERMISSION"

    .line 89
    .line 90
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    const-string p2, "SettingsHelperLockscreen"

    .line 99
    .line 100
    invoke-static {p2, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 101
    .line 102
    .line 103
    :goto_0
    return-void

    .line 104
    :pswitch_1
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 107
    .line 108
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p2, Landroid/content/Context;

    .line 111
    .line 112
    sget v0, Lcom/maxmpz/audioplayer/preference/RestorePlayUnlockerPurchasePref;->k:I

    .line 113
    .line 114
    iget-boolean p1, p1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 115
    .line 116
    if-nez p1, :cond_3

    .line 117
    .line 118
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-nez p1, :cond_1

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_1
    new-instance p2, Landroid/content/Intent;

    .line 126
    .line 127
    const-string v0, "android.intent.action.VIEW"

    .line 128
    .line 129
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    new-instance v0, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    new-instance v1, Ljava/lang/String;

    .line 138
    .line 139
    sget-object v5, Lׅ/s8;->X:[C

    .line 140
    .line 141
    sget-object v6, Lcom/maxmpz/app/base/BaseApplication;->r:Lcom/maxmpz/app/base/BaseApplication;

    .line 142
    .line 143
    const/16 v6, 0x31

    .line 144
    .line 145
    new-array v7, v6, [C

    .line 146
    .line 147
    :goto_1
    if-ge v3, v6, :cond_2

    .line 148
    .line 149
    aget-char v8, v5, v3

    .line 150
    .line 151
    xor-int/lit8 v8, v8, 0x4d

    .line 152
    .line 153
    int-to-char v8, v8

    .line 154
    aput-char v8, v7, v3

    .line 155
    .line 156
    add-int/lit8 v3, v3, 0x1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_2
    invoke-direct {v1, v7}, Ljava/lang/String;-><init>([C)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v1, "&referrer=utm_source%3Dapp%26utm_medium%3Dapp%26utm_campaign%3Duni"

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 179
    .line 180
    .line 181
    :try_start_1
    invoke-virtual {p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :catch_0
    move-exception p2

    .line 186
    const-string v0, "SettingsHelperBuyMethods"

    .line 187
    .line 188
    invoke-static {v0, v2, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 189
    .line 190
    .line 191
    const-string p2, "Failed to open Google Play app"

    .line 192
    .line 193
    invoke-static {p1, p2, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 198
    .line 199
    .line 200
    :cond_3
    :goto_2
    return-void

    .line 201
    :pswitch_2
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast p1, Lׅ/n21;

    .line 204
    .line 205
    iget-object v0, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 208
    .line 209
    const/4 v1, -0x1

    .line 210
    if-ne p2, v1, :cond_4

    .line 211
    .line 212
    iget-object p2, p1, Lׅ/n21;->A:Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 213
    .line 214
    iget-object p2, p2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 215
    .line 216
    invoke-virtual {p2, v4}, Lׅ/wn1;->х(Z)V

    .line 217
    .line 218
    .line 219
    iget-object p1, p1, Lׅ/n21;->B:Landroid/content/Context;

    .line 220
    .line 221
    const p2, 0x7f0d0037

    .line 222
    .line 223
    .line 224
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    const p2, 0x7f0d006b

    .line 229
    .line 230
    .line 231
    invoke-interface {p1, p2, v3, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_4
    return-void

    .line 235
    :pswitch_3
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 238
    .line 239
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast p2, Lׅ/m40;

    .line 242
    .line 243
    iget-object v0, p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->F:Lׅ/gk1;

    .line 244
    .line 245
    iget-object v1, p2, Lׅ/m40;->X:Ljava/lang/String;

    .line 246
    .line 247
    invoke-static {v1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    if-nez v1, :cond_5

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_5
    iget-object p2, p2, Lׅ/m40;->X:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-virtual {v0, v1, p2}, Lׅ/gk1;->X(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    if-eqz v0, :cond_6

    .line 265
    .line 266
    :try_start_2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    const/4 v3, 0x3

    .line 275
    invoke-virtual {v1, v0, v3}, Landroid/content/ContentResolver;->releasePersistableUriPermission(Landroid/net/Uri;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 276
    .line 277
    .line 278
    goto :goto_3

    .line 279
    :catchall_1
    move-exception v0

    .line 280
    const-string v1, "MusicFoldersLayout"

    .line 281
    .line 282
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 283
    .line 284
    .line 285
    :cond_6
    :goto_3
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->C1(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iput-boolean v4, p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 289
    .line 290
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1()V

    .line 291
    .line 292
    .line 293
    :goto_4
    return-void

    .line 294
    :pswitch_4
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 297
    .line 298
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast p2, Lׅ/l40;

    .line 301
    .line 302
    sget-boolean v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 303
    .line 304
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    iget-object p2, p2, Lׅ/m40;->X:Ljava/lang/String;

    .line 308
    .line 309
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->C1(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    iput-boolean v4, p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->M:Z

    .line 313
    .line 314
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z1()V

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    :pswitch_5
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast p1, Landroid/app/Activity;

    .line 321
    .line 322
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 323
    .line 324
    check-cast p2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 325
    .line 326
    sget-object v0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->Companion:Lׅ/oj0;

    .line 327
    .line 328
    iget-object p2, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast p2, Ljava/lang/String;

    .line 331
    .line 332
    invoke-static {p1, p2}, Lׅ/my1;->К(Landroid/content/Context;Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    return-void

    .line 336
    :pswitch_6
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 337
    .line 338
    check-cast p1, Lׅ/ne0;

    .line 339
    .line 340
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 341
    .line 342
    check-cast p2, Landroid/content/DialogInterface;

    .line 343
    .line 344
    iget-object p1, p1, Lׅ/ne0;->x:Lׅ/se0;

    .line 345
    .line 346
    iput-boolean v4, p1, Lׅ/r10;->A:Z

    .line 347
    .line 348
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    check-cast p2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 352
    .line 353
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 354
    .line 355
    .line 356
    return-void

    .line 357
    :pswitch_7
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast p1, Lׅ/m10;

    .line 360
    .line 361
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 362
    .line 363
    check-cast p2, Landroid/content/DialogInterface;

    .line 364
    .line 365
    iget-object p1, p1, Lׅ/m10;->p:Lׅ/q10;

    .line 366
    .line 367
    iput-boolean v4, p1, Lׅ/r10;->A:Z

    .line 368
    .line 369
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    check-cast p2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 373
    .line 374
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 375
    .line 376
    .line 377
    return-void

    .line 378
    :pswitch_8
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast p1, Lׅ/m10;

    .line 381
    .line 382
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 383
    .line 384
    check-cast p2, Ljava/util/regex/Pattern;

    .line 385
    .line 386
    iget-object v0, p1, Lׅ/m10;->y:Lׅ/s;

    .line 387
    .line 388
    const-string v1, "pa"

    .line 389
    .line 390
    const-string v2, "peq"

    .line 391
    .line 392
    if-ne v1, v2, :cond_7

    .line 393
    .line 394
    const-string v0, ".peq-settings"

    .line 395
    .line 396
    goto :goto_6

    .line 397
    :cond_7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 398
    .line 399
    const-string v2, ".poweramp-"

    .line 400
    .line 401
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0}, Lׅ/s;->O()Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-eqz v0, :cond_8

    .line 409
    .line 410
    const-string v0, "settings"

    .line 411
    .line 412
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    goto :goto_5

    .line 416
    :cond_8
    const-string v0, "backup"

    .line 417
    .line 418
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    :goto_5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    :goto_6
    invoke-static {}, Ljava/text/DateFormat;->getDateTimeInstance()Ljava/text/DateFormat;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    new-instance v2, Ljava/util/Date;

    .line 430
    .line 431
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 432
    .line 433
    .line 434
    move-result-wide v5

    .line 435
    invoke-direct {v2, v5, v6}, Ljava/util/Date;-><init>(J)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v1, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    invoke-virtual {p2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 443
    .line 444
    .line 445
    move-result-object p2

    .line 446
    const-string v1, "-"

    .line 447
    .line 448
    invoke-virtual {p2, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object p2

    .line 452
    invoke-static {p2, v0}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object p2

    .line 456
    iget-object v0, p1, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 457
    .line 458
    const v1, 0x7f0d015b

    .line 459
    .line 460
    .line 461
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    new-instance v1, Lׅ/la;

    .line 466
    .line 467
    invoke-direct {v1, v4, p1}, Lׅ/la;-><init>(ILjava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 471
    .line 472
    .line 473
    invoke-static {}, Lcom/maxmpz/widget/app/AlertDialogActivity;->getLastStarted()Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 474
    .line 475
    .line 476
    move-result-object p1

    .line 477
    new-instance v0, Lׅ/kp;

    .line 478
    .line 479
    const-string v1, "application/x-poweramp-settings"

    .line 480
    .line 481
    invoke-direct {v0, p2, v1}, Lׅ/kp;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    invoke-static {p1, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToCreateFile(Landroid/app/Activity;Lׅ/kp;)V

    .line 485
    .line 486
    .line 487
    return-void

    .line 488
    :pswitch_9
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 489
    .line 490
    check-cast p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$B;

    .line 491
    .line 492
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 493
    .line 494
    check-cast p2, Landroid/widget/EditText;

    .line 495
    .line 496
    invoke-virtual {p1}, Landroidx/fragment/app/B;->getActivity()Lׅ/f60;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    check-cast v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 501
    .line 502
    iget-object p1, p1, Landroidx/fragment/app/B;->T0:Ljava/lang/String;

    .line 503
    .line 504
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 505
    .line 506
    .line 507
    move-result-object p2

    .line 508
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object p2

    .line 512
    invoke-virtual {v0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->onEditNameDialogOk(Ljava/lang/String;Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    return-void

    .line 516
    :pswitch_a
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 517
    .line 518
    check-cast p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 519
    .line 520
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 521
    .line 522
    check-cast p2, Lׅ/l00;

    .line 523
    .line 524
    sget-boolean v0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 525
    .line 526
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 527
    .line 528
    .line 529
    :try_start_3
    invoke-virtual {p2}, Lׅ/l00;->В()[Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    array-length v1, v0

    .line 534
    if-gtz v1, :cond_9

    .line 535
    .line 536
    goto/16 :goto_a

    .line 537
    .line 538
    :cond_9
    invoke-virtual {p2}, Lׅ/l00;->B()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    if-nez v1, :cond_a

    .line 543
    .line 544
    goto/16 :goto_a

    .line 545
    .line 546
    :cond_a
    new-instance v4, Ljava/lang/StringBuilder;

    .line 547
    .line 548
    const/16 v5, 0x5000

    .line 549
    .line 550
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 551
    .line 552
    .line 553
    array-length v5, v0

    .line 554
    const/4 v6, 0x0

    .line 555
    :goto_7
    if-ge v3, v5, :cond_d

    .line 556
    .line 557
    aget-object v7, v0, v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 558
    .line 559
    add-int/lit8 v8, v6, 0x1

    .line 560
    .line 561
    const/4 v9, 0x5

    .line 562
    const-string v10, "/"

    .line 563
    .line 564
    if-gt v6, v9, :cond_c

    .line 565
    .line 566
    :try_start_4
    const-string v6, "New Trace collected :\n"

    .line 567
    .line 568
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    const-string v6, "=====================\n "

    .line 572
    .line 573
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 574
    .line 575
    .line 576
    new-instance v6, Ljava/lang/StringBuilder;

    .line 577
    .line 578
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 582
    .line 583
    .line 584
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v6

    .line 594
    new-instance v9, Ljava/io/BufferedReader;

    .line 595
    .line 596
    new-instance v11, Ljava/io/InputStreamReader;

    .line 597
    .line 598
    new-instance v12, Ljava/io/FileInputStream;

    .line 599
    .line 600
    invoke-direct {v12, v6}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 604
    .line 605
    invoke-direct {v11, v12, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 606
    .line 607
    .line 608
    invoke-direct {v9, v11}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 609
    .line 610
    .line 611
    :goto_8
    invoke-virtual {v9}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v6

    .line 615
    if-eqz v6, :cond_b

    .line 616
    .line 617
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    const-string v6, "\n"

    .line 621
    .line 622
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 623
    .line 624
    .line 625
    goto :goto_8

    .line 626
    :catch_1
    move-exception p2

    .line 627
    goto :goto_9

    .line 628
    :cond_b
    invoke-virtual {v9}, Ljava/io/BufferedReader;->close()V

    .line 629
    .line 630
    .line 631
    :cond_c
    new-instance v6, Ljava/io/File;

    .line 632
    .line 633
    new-instance v9, Ljava/lang/StringBuilder;

    .line 634
    .line 635
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 639
    .line 640
    .line 641
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    .line 646
    .line 647
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v7

    .line 651
    invoke-direct {v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 655
    .line 656
    .line 657
    add-int/lit8 v3, v3, 0x1

    .line 658
    .line 659
    move v6, v8

    .line 660
    goto :goto_7

    .line 661
    :cond_d
    invoke-virtual {p2, v4}, Lׅ/l00;->A(Ljava/lang/StringBuilder;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 662
    .line 663
    .line 664
    goto :goto_a

    .line 665
    :goto_9
    const-string v0, "ErrorReporter"

    .line 666
    .line 667
    invoke-static {v0, v2, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 668
    .line 669
    .line 670
    :goto_a
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 671
    .line 672
    .line 673
    return-void

    .line 674
    :pswitch_b
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 675
    .line 676
    check-cast p1, Landroid/content/Context;

    .line 677
    .line 678
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 679
    .line 680
    check-cast p2, Lׅ/h31;

    .line 681
    .line 682
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->X(Landroid/content/Context;Lׅ/h31;)V

    .line 683
    .line 684
    .line 685
    return-void

    .line 686
    :pswitch_c
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 687
    .line 688
    check-cast p1, Lׅ/ma;

    .line 689
    .line 690
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 691
    .line 692
    check-cast p2, Landroid/content/DialogInterface;

    .line 693
    .line 694
    iput-boolean v4, p1, Lׅ/na;->B:Z

    .line 695
    .line 696
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 697
    .line 698
    .line 699
    check-cast p2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 700
    .line 701
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 702
    .line 703
    .line 704
    return-void

    .line 705
    :pswitch_d
    iget-object p1, p0, Lׅ/z2;->A:Ljava/lang/Object;

    .line 706
    .line 707
    check-cast p1, Landroid/app/Activity;

    .line 708
    .line 709
    iget-object p2, p0, Lׅ/z2;->X:Ljava/lang/Object;

    .line 710
    .line 711
    check-cast p2, Landroid/content/Intent;

    .line 712
    .line 713
    const/4 v0, 0x0

    .line 714
    invoke-virtual {p1, p2, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 715
    .line 716
    .line 717
    return-void

    .line 718
    nop

    .line 719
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
