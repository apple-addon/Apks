.class public final synthetic Lׅ/yf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/yf;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/yf;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/yf;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    const v3, 0x7f0d0037

    .line 7
    .line 8
    .line 9
    const/16 v4, 0x9

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    iget-object v8, p0, Lׅ/yf;->A:Ljava/lang/Object;

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    check-cast v8, Lׅ/fv1;

    .line 20
    .line 21
    new-instance p2, Lׅ/yb0;

    .line 22
    .line 23
    invoke-direct {p2, p1, v4, v8}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v8}, Lׅ/fv1;->В()V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 30
    .line 31
    new-instance v0, Lׅ/tq1;

    .line 32
    .line 33
    const/16 v1, 0xe

    .line 34
    .line 35
    invoke-direct {v0, v8, v1, p2}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_0
    check-cast v8, Lcom/maxmpz/audioplayer/preference/SkinSelectablePopupOptionPreference;

    .line 43
    .line 44
    sget v0, Lcom/maxmpz/audioplayer/preference/SkinSelectablePopupOptionPreference;->A:I

    .line 45
    .line 46
    iget-object v0, v8, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

    .line 47
    .line 48
    iget-object v1, v0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 49
    .line 50
    iget-object v2, v1, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    check-cast p2, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 57
    .line 58
    invoke-virtual {v0, p2}, Lׅ/av1;->В(Lcom/maxmpz/audioplayer/plugin/SkinOption;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v8, v1, p2}, Lcom/maxmpz/audioplayer/preference/SkinSelectablePopupOptionPreference;->В(Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;Lcom/maxmpz/audioplayer/plugin/SkinOption;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_1
    check-cast v8, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 69
    .line 70
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 71
    .line 72
    const p2, 0x7f080208

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, p2, v7}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(Ljava/lang/String;Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 80
    .line 81
    .line 82
    new-instance p2, Ljava/lang/Thread;

    .line 83
    .line 84
    new-instance v0, Lׅ/xs1;

    .line 85
    .line 86
    invoke-direct {v0, v8, p1}, Lׅ/xs1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lcom/maxmpz/widget/app/PseudoAlertDialog;)V

    .line 87
    .line 88
    .line 89
    invoke-direct {p2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_2
    check-cast v8, Lׅ/hs1;

    .line 97
    .line 98
    iget-object p1, v8, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 99
    .line 100
    new-instance p2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const v0, 0x7f080a9d

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v0, ":\n\n\n"

    .line 116
    .line 117
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v0, "Poweramp Log"

    .line 121
    .line 122
    invoke-static {p1, v0, p2, v6, v7}, Lׅ/vp0;->Y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/StringBuilder;ZZ)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_3
    check-cast v8, Lׅ/cs1;

    .line 127
    .line 128
    invoke-static {v8, p1}, Lׅ/cs1;->J(Lׅ/cs1;Landroid/content/DialogInterface;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :pswitch_4
    check-cast v8, Lׅ/qr1;

    .line 133
    .line 134
    invoke-static {v8, p1}, Lׅ/qr1;->J(Lׅ/qr1;Landroid/content/DialogInterface;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :pswitch_5
    check-cast v8, Landroid/preference/Preference;

    .line 139
    .line 140
    check-cast v8, Landroid/preference/TwoStatePreference;

    .line 141
    .line 142
    invoke-virtual {v8, v7}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :pswitch_6
    check-cast v8, Lkotlin/jvm/functions/Function0;

    .line 147
    .line 148
    invoke-interface {v8}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :pswitch_7
    check-cast v8, Lׅ/zp1;

    .line 153
    .line 154
    iget-object p1, v8, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 155
    .line 156
    invoke-static {p1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    new-instance p2, Lׅ/de1;

    .line 161
    .line 162
    iget-wide v0, v8, Lׅ/zp1;->S:J

    .line 163
    .line 164
    iget v2, v8, Lׅ/zp1;->J:I

    .line 165
    .line 166
    iget-object v3, v8, Lׅ/zp1;->L:Ljava/lang/String;

    .line 167
    .line 168
    invoke-direct {p2, v2, v3, v0, v1}, Lׅ/de1;-><init>(ILjava/lang/String;J)V

    .line 169
    .line 170
    .line 171
    const v0, 0x7f0d054b

    .line 172
    .line 173
    .line 174
    invoke-interface {p1, v0, v7, v7, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :pswitch_8
    check-cast v8, Lׅ/jo1;

    .line 179
    .line 180
    iget-object p2, v8, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 181
    .line 182
    invoke-static {p2, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const v1, 0x7f0d0064

    .line 187
    .line 188
    .line 189
    invoke-interface {v0, v1, v7, v7, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 193
    .line 194
    const v0, 0x7f08021e

    .line 195
    .line 196
    .line 197
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :pswitch_9
    check-cast v8, Ljava/lang/String;

    .line 206
    .line 207
    sget-object p1, Lׅ/dk1;->k:Lׅ/dk1;

    .line 208
    .line 209
    iget-object p1, p1, Lׅ/kd;->i:Lcom/maxmpz/widget/MsgBus;

    .line 210
    .line 211
    const p2, 0xf0d015c

    .line 212
    .line 213
    .line 214
    invoke-interface {p1, p2, v6, v7, v8}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :pswitch_a
    check-cast v8, Lׅ/n21;

    .line 219
    .line 220
    invoke-virtual {v8, v6}, Lׅ/n21;->К(Z)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :pswitch_b
    check-cast v8, Lׅ/f01;

    .line 225
    .line 226
    iget-object p1, v8, Lׅ/f01;->B:Lcom/maxmpz/widget/StateBus;

    .line 227
    .line 228
    const p2, 0x7f0d030a

    .line 229
    .line 230
    .line 231
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    check-cast p1, Landroid/app/Activity;

    .line 236
    .line 237
    if-eqz p1, :cond_0

    .line 238
    .line 239
    new-instance p2, Landroid/content/Intent;

    .line 240
    .line 241
    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 242
    .line 243
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const-string v0, "package"

    .line 247
    .line 248
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-static {v0, v1, v5}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 257
    .line 258
    .line 259
    const/high16 v0, 0x800000

    .line 260
    .line 261
    invoke-virtual {p2, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 262
    .line 263
    .line 264
    :try_start_0
    invoke-virtual {p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 265
    .line 266
    .line 267
    goto :goto_0

    .line 268
    :catchall_0
    move-exception p1

    .line 269
    const-string p2, "PSKillerDetector"

    .line 270
    .line 271
    invoke-static {p2, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 272
    .line 273
    .line 274
    :cond_0
    :goto_0
    return-void

    .line 275
    :pswitch_c
    check-cast v8, Lcom/maxmpz/audioplayer/preference/NumberListPreference;

    .line 276
    .line 277
    iput p2, v8, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->р:I

    .line 278
    .line 279
    invoke-virtual {v8, p1, v1}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->onClick(Landroid/content/DialogInterface;I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :pswitch_d
    check-cast v8, Lcom/maxmpz/audioplayer/preference/ListPreference;

    .line 287
    .line 288
    iput p2, v8, Lcom/maxmpz/audioplayer/preference/ListPreference;->P:I

    .line 289
    .line 290
    invoke-virtual {v8, p1, v1}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->onClick(Landroid/content/DialogInterface;I)V

    .line 291
    .line 292
    .line 293
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :pswitch_e
    check-cast v8, Lׅ/hi0;

    .line 298
    .line 299
    sget p2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->E:I

    .line 300
    .line 301
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 302
    .line 303
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->getView()Landroid/view/View;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    const p2, 0x7f0d0235

    .line 308
    .line 309
    .line 310
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    check-cast p1, Lcom/maxmpz/widget/base/EditText;

    .line 315
    .line 316
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    if-eqz p1, :cond_1

    .line 321
    .line 322
    move-object v2, p1

    .line 323
    :cond_1
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-interface {v8, p1}, Lׅ/hi0;->setValueFromDialog(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :pswitch_f
    check-cast v8, Lׅ/m10;

    .line 332
    .line 333
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 334
    .line 335
    iget-object v0, v8, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 336
    .line 337
    invoke-direct {p2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 338
    .line 339
    .line 340
    const v0, 0x7f0805c8

    .line 341
    .line 342
    .line 343
    invoke-virtual {p2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 344
    .line 345
    .line 346
    move-result-object p2

    .line 347
    const v0, 0x7f0800d6

    .line 348
    .line 349
    .line 350
    invoke-virtual {p2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    const v0, 0x7f080205

    .line 355
    .line 356
    .line 357
    invoke-virtual {p2, v0, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 358
    .line 359
    .line 360
    move-result-object p2

    .line 361
    new-instance v0, Lׅ/z2;

    .line 362
    .line 363
    const/4 v1, 0x6

    .line 364
    invoke-direct {v0, v8, v1, p1}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    const p1, 0x7f080001

    .line 368
    .line 369
    .line 370
    invoke-virtual {p2, p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 371
    .line 372
    .line 373
    move-result-object p1

    .line 374
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 375
    .line 376
    .line 377
    return-void

    .line 378
    :pswitch_10
    check-cast v8, Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;

    .line 379
    .line 380
    sget p2, Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;->h:I

    .line 381
    .line 382
    invoke-virtual {v8}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 383
    .line 384
    .line 385
    move-result-object p2

    .line 386
    const v0, 0x7f0d015d

    .line 387
    .line 388
    .line 389
    invoke-static {p2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 390
    .line 391
    .line 392
    move-result-object p2

    .line 393
    if-eqz p2, :cond_2

    .line 394
    .line 395
    const v0, 0x7f0d005a

    .line 396
    .line 397
    .line 398
    invoke-interface {p2, v0, v7, v7, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    :cond_2
    sget-object p2, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 402
    .line 403
    new-instance v0, Lׅ/ka;

    .line 404
    .line 405
    invoke-direct {v0, v8, v4, p1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    const-wide/16 v1, 0x64

    .line 409
    .line 410
    invoke-virtual {p2, v0, v1, v2}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 411
    .line 412
    .line 413
    return-void

    .line 414
    :pswitch_11
    check-cast v8, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

    .line 415
    .line 416
    sget p1, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->s:I

    .line 417
    .line 418
    const-string p1, "cant edit SD card"

    .line 419
    .line 420
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    new-instance p2, Ljava/lang/StringBuilder;

    .line 425
    .line 426
    const-string v0, "https://forum.powerampapp.com/search/?&tags="

    .line 427
    .line 428
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    const-string p1, "&search_and_or=and&sortby=relevancy"

    .line 435
    .line 436
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object p1

    .line 443
    invoke-static {v8, p1}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    return-void

    .line 447
    :pswitch_12
    check-cast v8, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$В;

    .line 448
    .line 449
    invoke-virtual {v8}, Landroidx/fragment/app/B;->getActivity()Lׅ/f60;

    .line 450
    .line 451
    .line 452
    move-result-object p1

    .line 453
    check-cast p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 454
    .line 455
    iget-object p2, v8, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 456
    .line 457
    const-string v0, "name"

    .line 458
    .line 459
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    iget-object p2, v8, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 463
    .line 464
    const-string v0, "path"

    .line 465
    .line 466
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object p2

    .line 470
    new-instance v0, Ljava/io/File;

    .line 471
    .line 472
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 476
    .line 477
    .line 478
    :try_start_1
    invoke-virtual {p1, v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 479
    .line 480
    .line 481
    const/4 v0, 0x0

    .line 482
    :goto_1
    iget-object v1, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 483
    .line 484
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    if-ge v0, v1, :cond_7

    .line 489
    .line 490
    iget-object v1, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 491
    .line 492
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    check-cast v1, Lׅ/s92;

    .line 497
    .line 498
    iget-object v1, v1, Lׅ/s92;->f:Ljava/lang/String;

    .line 499
    .line 500
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    if-eqz v1, :cond_6

    .line 505
    .line 506
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 507
    .line 508
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 509
    .line 510
    .line 511
    move-result p2

    .line 512
    const/4 v1, 0x2

    .line 513
    if-lt p2, v1, :cond_4

    .line 514
    .line 515
    add-int/lit8 v2, v0, -0x1

    .line 516
    .line 517
    add-int/lit8 v3, p2, -0x1

    .line 518
    .line 519
    if-ge v2, v3, :cond_3

    .line 520
    .line 521
    goto :goto_2

    .line 522
    :cond_3
    add-int/lit8 v2, p2, -0x2

    .line 523
    .line 524
    goto :goto_2

    .line 525
    :cond_4
    const/4 v2, 0x0

    .line 526
    :goto_2
    if-ltz v2, :cond_5

    .line 527
    .line 528
    goto :goto_3

    .line 529
    :cond_5
    const/4 v2, 0x0

    .line 530
    :goto_3
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 531
    .line 532
    iput-boolean v7, p2, Landroidx/viewpager/widget/ViewPager;->c:Z

    .line 533
    .line 534
    invoke-virtual {p2, v2, v7, v6, v7}, Landroidx/viewpager/widget/ViewPager;->b(IIZZ)V

    .line 535
    .line 536
    .line 537
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 538
    .line 539
    new-instance v1, Lׅ/rf;

    .line 540
    .line 541
    invoke-direct {v1, v0, v2, v7, p1}, Lׅ/rf;-><init>(IIILjava/lang/Object;)V

    .line 542
    .line 543
    .line 544
    const-wide/16 v2, 0x15e

    .line 545
    .line 546
    invoke-virtual {p2, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 547
    .line 548
    .line 549
    goto :goto_4

    .line 550
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 551
    .line 552
    goto :goto_1

    .line 553
    :catchall_1
    move-exception p2

    .line 554
    goto :goto_5

    .line 555
    :cond_7
    :goto_4
    invoke-virtual {p1, v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 556
    .line 557
    .line 558
    return-void

    .line 559
    :goto_5
    invoke-virtual {p1, v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 560
    .line 561
    .line 562
    throw p2

    .line 563
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_12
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
