.class public final synthetic Lׅ/xf;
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
    iput p1, p0, Lׅ/xf;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/xf;->A:Ljava/lang/Object;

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
    .locals 8

    .line 1
    iget v0, p0, Lׅ/xf;->B:I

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
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v7, p0, Lׅ/xf;->A:Ljava/lang/Object;

    .line 13
    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    check-cast v7, Lcom/auris/audioplayer/preference/SkinSelectablePopupOptionPreference;

    .line 18
    .line 19
    sget v0, Lcom/auris/audioplayer/preference/SkinSelectablePopupOptionPreference;->A:I

    .line 20
    .line 21
    iget-object v0, v7, Lcom/auris/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/qv1;

    .line 22
    .line 23
    iget-object v1, v0, Lׅ/qv1;->A:Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 24
    .line 25
    iget-object v2, v1, Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/auris/audioplayer/plugin/SkinOption;

    .line 32
    .line 33
    invoke-virtual {v0, p2}, Lׅ/qv1;->В(Lcom/auris/audioplayer/plugin/SkinOption;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v7, v1, p2}, Lcom/auris/audioplayer/preference/SkinSelectablePopupOptionPreference;->В(Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;Lcom/auris/audioplayer/plugin/SkinOption;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_0
    check-cast v7, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 44
    .line 45
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 46
    .line 47
    const p2, 0x7f0801a1

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1, p2, v6}, Lcom/auris/widget/app/PseudoAlertDialog;->toProgress(Ljava/lang/String;Z)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 55
    .line 56
    .line 57
    new-instance p2, Ljava/lang/Thread;

    .line 58
    .line 59
    new-instance v0, Lׅ/iu1;

    .line 60
    .line 61
    invoke-direct {v0, v7, p1}, Lׅ/iu1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lcom/auris/widget/app/PseudoAlertDialog;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_1
    check-cast v7, Lׅ/st1;

    .line 72
    .line 73
    iget-object p1, v7, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 74
    .line 75
    new-instance p2, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const v0, 0x7f0809d3

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v0, ":\n\n\n"

    .line 91
    .line 92
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, "AurAudio Log"

    .line 96
    .line 97
    invoke-static {p1, v0, p2, v4, v6}, Lׅ/qq0;->V(Landroid/content/Context;Ljava/lang/String;Ljava/lang/StringBuilder;ZZ)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_2
    check-cast v7, Lׅ/nt1;

    .line 102
    .line 103
    invoke-static {v7, p1}, Lׅ/nt1;->F(Lׅ/nt1;Landroid/content/DialogInterface;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_3
    check-cast v7, Lׅ/ct1;

    .line 108
    .line 109
    invoke-static {v7, p1}, Lׅ/ct1;->F(Lׅ/ct1;Landroid/content/DialogInterface;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_4
    check-cast v7, Landroid/preference/Preference;

    .line 114
    .line 115
    check-cast v7, Landroid/preference/TwoStatePreference;

    .line 116
    .line 117
    invoke-virtual {v7, v6}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_5
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 122
    .line 123
    invoke-interface {v7}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :pswitch_6
    check-cast v7, Lׅ/nr1;

    .line 128
    .line 129
    iget-object p1, v7, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 130
    .line 131
    invoke-static {p1, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    new-instance p2, Lׅ/of1;

    .line 136
    .line 137
    iget-wide v0, v7, Lׅ/nr1;->Q:J

    .line 138
    .line 139
    iget v2, v7, Lׅ/nr1;->G:I

    .line 140
    .line 141
    iget-object v3, v7, Lׅ/nr1;->I:Ljava/lang/String;

    .line 142
    .line 143
    invoke-direct {p2, v2, v3, v0, v1}, Lׅ/of1;-><init>(ILjava/lang/String;J)V

    .line 144
    .line 145
    .line 146
    const v0, 0x7f0d054b

    .line 147
    .line 148
    .line 149
    invoke-interface {p1, v0, v6, v6, p2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_7
    check-cast v7, Lׅ/wp1;

    .line 154
    .line 155
    iget-object p2, v7, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 156
    .line 157
    invoke-static {p2, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    const v1, 0x7f0d0064

    .line 162
    .line 163
    .line 164
    invoke-interface {v0, v1, v6, v6, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 168
    .line 169
    const v0, 0x7f0801b7

    .line 170
    .line 171
    .line 172
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :pswitch_8
    check-cast v7, Lׅ/p31;

    .line 181
    .line 182
    invoke-virtual {v7, v4}, Lׅ/p31;->К(Z)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :pswitch_9
    check-cast v7, Lׅ/i11;

    .line 187
    .line 188
    iget-object p1, v7, Lׅ/i11;->B:Lcom/auris/widget/StateBus;

    .line 189
    .line 190
    const p2, 0x7f0d030a

    .line 191
    .line 192
    .line 193
    invoke-interface {p1, p2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p1, Landroid/app/Activity;

    .line 198
    .line 199
    if-eqz p1, :cond_0

    .line 200
    .line 201
    new-instance p2, Landroid/content/Intent;

    .line 202
    .line 203
    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 204
    .line 205
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    const-string v0, "package"

    .line 209
    .line 210
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-static {v0, v1, v5}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 219
    .line 220
    .line 221
    const/high16 v0, 0x800000

    .line 222
    .line 223
    invoke-virtual {p2, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 224
    .line 225
    .line 226
    :try_start_0
    invoke-virtual {p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 227
    .line 228
    .line 229
    goto :goto_0

    .line 230
    :catchall_0
    move-exception p1

    .line 231
    const-string p2, "PSKillerDetector"

    .line 232
    .line 233
    invoke-static {p2, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 234
    .line 235
    .line 236
    :cond_0
    :goto_0
    return-void

    .line 237
    :pswitch_a
    check-cast v7, Lcom/auris/audioplayer/preference/NumberListPreference;

    .line 238
    .line 239
    iput p2, v7, Lcom/auris/audioplayer/preference/NumberListPreference;->р:I

    .line 240
    .line 241
    invoke-virtual {v7, p1, v1}, Lcom/auris/audioplayer/preference/PseudoAlertDialogPreference;->onClick(Landroid/content/DialogInterface;I)V

    .line 242
    .line 243
    .line 244
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :pswitch_b
    check-cast v7, Lcom/auris/audioplayer/preference/ListPreference;

    .line 249
    .line 250
    iput p2, v7, Lcom/auris/audioplayer/preference/ListPreference;->P:I

    .line 251
    .line 252
    invoke-virtual {v7, p1, v1}, Lcom/auris/audioplayer/preference/PseudoAlertDialogPreference;->onClick(Landroid/content/DialogInterface;I)V

    .line 253
    .line 254
    .line 255
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :pswitch_c
    check-cast v7, Lׅ/yi0;

    .line 260
    .line 261
    sget p2, Lcom/auris/widget/player/KnobLabelAndValue;->E:I

    .line 262
    .line 263
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 264
    .line 265
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog;->getView()Landroid/view/View;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    const p2, 0x7f0d0235

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    check-cast p1, Lcom/auris/widget/base/EditText;

    .line 277
    .line 278
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    if-eqz p1, :cond_1

    .line 283
    .line 284
    move-object v2, p1

    .line 285
    :cond_1
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-interface {v7, p1}, Lׅ/yi0;->setValueFromDialog(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :pswitch_d
    check-cast v7, Lׅ/y20;

    .line 294
    .line 295
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 296
    .line 297
    iget-object v0, v7, Lׅ/y20;->A:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 298
    .line 299
    invoke-direct {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 300
    .line 301
    .line 302
    const v0, 0x7f08053d

    .line 303
    .line 304
    .line 305
    invoke-virtual {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    const v0, 0x7f080075

    .line 310
    .line 311
    .line 312
    invoke-virtual {p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    const v0, 0x7f080205

    .line 317
    .line 318
    .line 319
    invoke-virtual {p2, v0, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 320
    .line 321
    .line 322
    move-result-object p2

    .line 323
    new-instance v0, Lׅ/c3;

    .line 324
    .line 325
    const/4 v1, 0x6

    .line 326
    invoke-direct {v0, v7, v1, p1}, Lׅ/c3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    const p1, 0x7f080001

    .line 330
    .line 331
    .line 332
    invoke-virtual {p2, p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 337
    .line 338
    .line 339
    return-void

    .line 340
    :pswitch_e
    check-cast v7, Lcom/auris/audioplayer/preference/EditableButtonsRestorePrefBase;

    .line 341
    .line 342
    sget p2, Lcom/auris/audioplayer/preference/EditableButtonsRestorePrefBase;->h:I

    .line 343
    .line 344
    invoke-virtual {v7}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 345
    .line 346
    .line 347
    move-result-object p2

    .line 348
    const v0, 0x7f0d015d

    .line 349
    .line 350
    .line 351
    invoke-static {p2, v0}, Lcom/auris/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 352
    .line 353
    .line 354
    move-result-object p2

    .line 355
    if-eqz p2, :cond_2

    .line 356
    .line 357
    const v0, 0x7f0d005a

    .line 358
    .line 359
    .line 360
    invoke-interface {p2, v0, v6, v6, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    :cond_2
    sget-object p2, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 364
    .line 365
    new-instance v0, Lׅ/ka;

    .line 366
    .line 367
    const/16 v1, 0x9

    .line 368
    .line 369
    invoke-direct {v0, v7, v1, p1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    const-wide/16 v1, 0x64

    .line 373
    .line 374
    invoke-virtual {p2, v0, v1, v2}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 375
    .line 376
    .line 377
    return-void

    .line 378
    :pswitch_f
    check-cast v7, Lcom/auris/audioplayer/dialogs/EditTagActivity;

    .line 379
    .line 380
    sget p1, Lcom/auris/audioplayer/dialogs/EditTagActivity;->n:I

    .line 381
    .line 382
    const-string p1, "cant edit SD card"

    .line 383
    .line 384
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    new-instance p2, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    const-string v0, "https://forum.aurisapp.com/search/?&tags="

    .line 391
    .line 392
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    const-string p1, "&search_and_or=and&sortby=relevancy"

    .line 399
    .line 400
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    invoke-static {v7, p1}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    return-void

    .line 411
    :pswitch_10
    check-cast v7, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure$В;

    .line 412
    .line 413
    invoke-virtual {v7}, Landroidx/fragment/app/B;->getActivity()Lׅ/p70;

    .line 414
    .line 415
    .line 416
    move-result-object p1

    .line 417
    check-cast p1, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 418
    .line 419
    iget-object p2, v7, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 420
    .line 421
    const-string v0, "name"

    .line 422
    .line 423
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    iget-object p2, v7, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 427
    .line 428
    const-string v0, "path"

    .line 429
    .line 430
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object p2

    .line 434
    new-instance v0, Ljava/io/File;

    .line 435
    .line 436
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 440
    .line 441
    .line 442
    :try_start_1
    invoke-virtual {p1, v4}, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Z)V

    .line 443
    .line 444
    .line 445
    const/4 v0, 0x0

    .line 446
    :goto_1
    iget-object v1, p1, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 447
    .line 448
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    if-ge v0, v1, :cond_7

    .line 453
    .line 454
    iget-object v1, p1, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 455
    .line 456
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    check-cast v1, Lׅ/da2;

    .line 461
    .line 462
    iget-object v1, v1, Lׅ/da2;->f:Ljava/lang/String;

    .line 463
    .line 464
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v1

    .line 468
    if-eqz v1, :cond_6

    .line 469
    .line 470
    iget-object p2, p1, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 471
    .line 472
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 473
    .line 474
    .line 475
    move-result p2

    .line 476
    const/4 v1, 0x2

    .line 477
    if-lt p2, v1, :cond_4

    .line 478
    .line 479
    add-int/lit8 v2, v0, -0x1

    .line 480
    .line 481
    add-int/lit8 v3, p2, -0x1

    .line 482
    .line 483
    if-ge v2, v3, :cond_3

    .line 484
    .line 485
    goto :goto_2

    .line 486
    :cond_3
    add-int/lit8 v2, p2, -0x2

    .line 487
    .line 488
    goto :goto_2

    .line 489
    :cond_4
    const/4 v2, 0x0

    .line 490
    :goto_2
    if-ltz v2, :cond_5

    .line 491
    .line 492
    goto :goto_3

    .line 493
    :cond_5
    const/4 v2, 0x0

    .line 494
    :goto_3
    iget-object p2, p1, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 495
    .line 496
    iput-boolean v6, p2, Landroidx/viewpager/widget/ViewPager;->c:Z

    .line 497
    .line 498
    invoke-virtual {p2, v2, v6, v4, v6}, Landroidx/viewpager/widget/ViewPager;->a(IIZZ)V

    .line 499
    .line 500
    .line 501
    iget-object p2, p1, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 502
    .line 503
    new-instance v1, Lׅ/qf;

    .line 504
    .line 505
    invoke-direct {v1, v0, v2, v6, p1}, Lׅ/qf;-><init>(IIILjava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    const-wide/16 v2, 0x15e

    .line 509
    .line 510
    invoke-virtual {p2, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 511
    .line 512
    .line 513
    goto :goto_4

    .line 514
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 515
    .line 516
    goto :goto_1

    .line 517
    :catchall_1
    move-exception p2

    .line 518
    goto :goto_5

    .line 519
    :cond_7
    :goto_4
    invoke-virtual {p1, v6}, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Z)V

    .line 520
    .line 521
    .line 522
    return-void

    .line 523
    :goto_5
    invoke-virtual {p1, v6}, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Z)V

    .line 524
    .line 525
    .line 526
    throw p2

    .line 527
    :pswitch_data_0
    .packed-switch 0x0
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
