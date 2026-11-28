.class public final synthetic Lׅ/si1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/si1;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/si1;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 5

    .line 1
    iget p1, p0, Lׅ/si1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/si1;->B:Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lcom/maxmpz/audioplayer/preference/UberLevelPref;

    .line 13
    .line 14
    sget p1, Lcom/maxmpz/audioplayer/preference/UberLevelPref;->l:I

    .line 15
    .line 16
    invoke-virtual {v3}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const v0, 0x7f0d015c

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const v0, 0x7f0d003e

    .line 28
    .line 29
    .line 30
    const-string v1, "feature_packages#buy_uber_badges"

    .line 31
    .line 32
    invoke-interface {p1, v0, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return v4

    .line 36
    :pswitch_0
    check-cast v3, Lׅ/yq1;

    .line 37
    .line 38
    iget-object p1, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 41
    .line 42
    invoke-direct {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 43
    .line 44
    .line 45
    const v3, 0x7f08058a

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v3, 0x7f08073c

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v2, Lׅ/yf;

    .line 64
    .line 65
    const/16 v3, 0x11

    .line 66
    .line 67
    invoke-direct {v2, v3, p1}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const p1, 0x7f080001

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const v0, 0x7f080169

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 89
    .line 90
    .line 91
    return v4

    .line 92
    :pswitch_1
    check-cast v3, Lׅ/lo1;

    .line 93
    .line 94
    new-instance p1, Lׅ/pi1;

    .line 95
    .line 96
    const/16 v0, 0x10

    .line 97
    .line 98
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 102
    .line 103
    .line 104
    return v4

    .line 105
    :pswitch_2
    check-cast v3, Lׅ/lo1;

    .line 106
    .line 107
    sget-object p1, Lׅ/p20;->i1:Lׅ/mt1;

    .line 108
    .line 109
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 110
    .line 111
    new-instance v0, Lׅ/jr;

    .line 112
    .line 113
    invoke-direct {v0, v3, p1, v4}, Lׅ/jr;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;ZI)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3, v1, v0, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 117
    .line 118
    .line 119
    return v4

    .line 120
    :pswitch_3
    check-cast v3, Lׅ/ko1;

    .line 121
    .line 122
    new-instance p1, Lׅ/pi1;

    .line 123
    .line 124
    const/16 v0, 0xe

    .line 125
    .line 126
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 130
    .line 131
    .line 132
    return v4

    .line 133
    :pswitch_4
    check-cast v3, Lׅ/lo1;

    .line 134
    .line 135
    new-instance p1, Lׅ/pi1;

    .line 136
    .line 137
    const/16 v0, 0xd

    .line 138
    .line 139
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 143
    .line 144
    .line 145
    return v4

    .line 146
    :pswitch_5
    check-cast v3, Lׅ/lo1;

    .line 147
    .line 148
    iget-object p1, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 149
    .line 150
    const-string v0, "https://crowdin.net/project/poweramp-player"

    .line 151
    .line 152
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return v4

    .line 156
    :pswitch_6
    check-cast v3, Lׅ/lo1;

    .line 157
    .line 158
    new-instance p1, Lׅ/pi1;

    .line 159
    .line 160
    const/16 v0, 0xc

    .line 161
    .line 162
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 166
    .line 167
    .line 168
    return v4

    .line 169
    :pswitch_7
    check-cast v3, Lׅ/lo1;

    .line 170
    .line 171
    new-instance p1, Lׅ/pi1;

    .line 172
    .line 173
    const/16 v0, 0xb

    .line 174
    .line 175
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 179
    .line 180
    .line 181
    return v2

    .line 182
    :pswitch_8
    check-cast v3, Lׅ/jn0;

    .line 183
    .line 184
    iget-boolean p1, v3, Lׅ/jn0;->К:Z

    .line 185
    .line 186
    if-eqz p1, :cond_0

    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_0
    iget-object p1, v3, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 190
    .line 191
    invoke-static {p1}, Lׅ/jn0;->А(Landroid/content/Context;)Z

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    if-eqz p1, :cond_1

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_1
    invoke-virtual {v3, v2}, Lׅ/jn0;->x(Z)V

    .line 199
    .line 200
    .line 201
    :goto_0
    return v4

    .line 202
    :pswitch_9
    check-cast v3, Lׅ/vr1;

    .line 203
    .line 204
    new-instance p1, Lׅ/pi1;

    .line 205
    .line 206
    const/16 v0, 0xa

    .line 207
    .line 208
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3, p1, v1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 212
    .line 213
    .line 214
    return v4

    .line 215
    :pswitch_a
    check-cast v3, Lׅ/lo1;

    .line 216
    .line 217
    invoke-virtual {v3, v1, v1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 218
    .line 219
    .line 220
    return v4

    .line 221
    :pswitch_b
    check-cast v3, Lׅ/lo1;

    .line 222
    .line 223
    new-instance p1, Lׅ/tr1;

    .line 224
    .line 225
    invoke-direct {p1, v3, v2}, Lׅ/tr1;-><init>(Lׅ/lo1;I)V

    .line 226
    .line 227
    .line 228
    new-instance v0, Lׅ/tr1;

    .line 229
    .line 230
    invoke-direct {v0, v3, v4}, Lׅ/tr1;-><init>(Lׅ/lo1;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v3, p1, v0, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 234
    .line 235
    .line 236
    return v4

    .line 237
    :pswitch_c
    check-cast v3, Lׅ/lo1;

    .line 238
    .line 239
    invoke-virtual {v3, v1, v1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 240
    .line 241
    .line 242
    return v4

    .line 243
    :pswitch_d
    check-cast v3, Lׅ/fr1;

    .line 244
    .line 245
    new-instance p1, Lׅ/n3;

    .line 246
    .line 247
    invoke-direct {p1, v0}, Lׅ/n3;-><init>(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 251
    .line 252
    .line 253
    return v4

    .line 254
    :pswitch_e
    check-cast v3, Lׅ/z42;

    .line 255
    .line 256
    sget-object p1, Lׅ/p20;->x1:Lׅ/mt1;

    .line 257
    .line 258
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 259
    .line 260
    invoke-virtual {v3, p1, v2}, Lׅ/z42;->В(ZZ)V

    .line 261
    .line 262
    .line 263
    return v4

    .line 264
    :pswitch_f
    check-cast v3, Lׅ/cr1;

    .line 265
    .line 266
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    new-instance p1, Landroid/content/Intent;

    .line 270
    .line 271
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 272
    .line 273
    const-class v1, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;

    .line 274
    .line 275
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 279
    .line 280
    .line 281
    return v4

    .line 282
    :pswitch_10
    check-cast v3, Lׅ/lo1;

    .line 283
    .line 284
    iget-object p1, v3, Lׅ/yq1;->b:Lׅ/t0;

    .line 285
    .line 286
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 287
    .line 288
    .line 289
    return v2

    .line 290
    :pswitch_11
    check-cast v3, Lׅ/lo1;

    .line 291
    .line 292
    iget-object p1, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 293
    .line 294
    invoke-static {p1}, Lׅ/my1;->K(Landroid/content/Context;)V

    .line 295
    .line 296
    .line 297
    return v4

    .line 298
    :pswitch_12
    check-cast v3, Lׅ/gq1;

    .line 299
    .line 300
    new-instance p1, Lׅ/pi1;

    .line 301
    .line 302
    const/16 v0, 0x8

    .line 303
    .line 304
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    const/16 v0, 0x64

    .line 308
    .line 309
    invoke-virtual {v3, p1, v1, v0}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 310
    .line 311
    .line 312
    return v4

    .line 313
    :pswitch_13
    check-cast v3, Lׅ/lo1;

    .line 314
    .line 315
    new-instance p1, Lׅ/pi1;

    .line 316
    .line 317
    const/4 v0, 0x7

    .line 318
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 322
    .line 323
    .line 324
    return v4

    .line 325
    :pswitch_14
    check-cast v3, Lׅ/lo1;

    .line 326
    .line 327
    new-instance p1, Lׅ/dq1;

    .line 328
    .line 329
    invoke-direct {p1, v3, v2}, Lׅ/dq1;-><init>(Lׅ/lo1;I)V

    .line 330
    .line 331
    .line 332
    new-instance v0, Lׅ/dq1;

    .line 333
    .line 334
    invoke-direct {v0, v3, v4}, Lׅ/dq1;-><init>(Lׅ/lo1;I)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v3, p1, v0, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 338
    .line 339
    .line 340
    return v4

    .line 341
    :pswitch_15
    check-cast v3, Lׅ/lo1;

    .line 342
    .line 343
    new-instance p1, Lׅ/n3;

    .line 344
    .line 345
    invoke-direct {p1, v0}, Lׅ/n3;-><init>(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 349
    .line 350
    .line 351
    return v4

    .line 352
    :pswitch_16
    check-cast v3, Lׅ/so1;

    .line 353
    .line 354
    new-instance p1, Lׅ/po1;

    .line 355
    .line 356
    invoke-direct {p1, v3, v2}, Lׅ/po1;-><init>(Lׅ/so1;I)V

    .line 357
    .line 358
    .line 359
    new-instance v0, Lׅ/po1;

    .line 360
    .line 361
    invoke-direct {v0, v3, v4}, Lׅ/po1;-><init>(Lׅ/so1;I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v3, p1, v0, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 365
    .line 366
    .line 367
    return v4

    .line 368
    :pswitch_17
    check-cast v3, Lׅ/lo1;

    .line 369
    .line 370
    iget-object p1, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 371
    .line 372
    invoke-static {p1}, Lׅ/my1;->K(Landroid/content/Context;)V

    .line 373
    .line 374
    .line 375
    return v4

    .line 376
    :pswitch_18
    check-cast v3, Lׅ/ko1;

    .line 377
    .line 378
    new-instance p1, Lׅ/pi1;

    .line 379
    .line 380
    const/4 v0, 0x2

    .line 381
    invoke-direct {p1, v0, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v3, v1, p1, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 385
    .line 386
    .line 387
    return v4

    .line 388
    :pswitch_19
    check-cast v3, Landroid/content/Context;

    .line 389
    .line 390
    sget p1, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;->j:I

    .line 391
    .line 392
    sget-object p1, Lcom/maxmpz/audioplayer/dialogs/APMUnlockDialogActivity;->Companion:Lׅ/g0;

    .line 393
    .line 394
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    new-instance p1, Landroid/content/Intent;

    .line 398
    .line 399
    const-class v0, Lcom/maxmpz/audioplayer/dialogs/APMUnlockDialogActivity;

    .line 400
    .line 401
    invoke-direct {p1, v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 402
    .line 403
    .line 404
    const/high16 v0, 0x10000000

    .line 405
    .line 406
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    invoke-virtual {v3, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 411
    .line 412
    .line 413
    return v4

    .line 414
    nop

    .line 415
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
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
