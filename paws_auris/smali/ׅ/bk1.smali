.class public final synthetic Lׅ/bk1;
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
    iput p1, p0, Lׅ/bk1;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/bk1;->B:Ljava/lang/Object;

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
    iget p1, p0, Lׅ/bk1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/bk1;->B:Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lcom/auris/audioplayer/preference/UberLevelPref;

    .line 13
    .line 14
    sget p1, Lcom/auris/audioplayer/preference/UberLevelPref;->l:I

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
    invoke-static {p1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface {p1, v0, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return v4

    .line 36
    :pswitch_0
    check-cast v3, Lׅ/js1;

    .line 37
    .line 38
    iget-object p1, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    new-instance v0, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 41
    .line 42
    invoke-direct {v0, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 43
    .line 44
    .line 45
    const v3, 0x7f0804ff

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v3, 0x7f0806aa

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v2, Lׅ/xf;

    .line 64
    .line 65
    const/16 v3, 0x10

    .line 66
    .line 67
    invoke-direct {v2, v3, p1}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const p1, 0x7f080001

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const v0, 0x7f0800f9

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->create()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog;->show()V

    .line 89
    .line 90
    .line 91
    return v4

    .line 92
    :pswitch_1
    check-cast v3, Lׅ/yp1;

    .line 93
    .line 94
    new-instance p1, Lׅ/zp1;

    .line 95
    .line 96
    const/16 v0, 0xd

    .line 97
    .line 98
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 102
    .line 103
    .line 104
    return v4

    .line 105
    :pswitch_2
    check-cast v3, Lׅ/yp1;

    .line 106
    .line 107
    sget-object p1, Lׅ/b40;->h1:Lׅ/xu1;

    .line 108
    .line 109
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 110
    .line 111
    new-instance v0, Lׅ/ss;

    .line 112
    .line 113
    invoke-direct {v0, v3, p1}, Lׅ/ss;-><init>(Lׅ/yp1;Z)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3, v1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 117
    .line 118
    .line 119
    return v4

    .line 120
    :pswitch_3
    check-cast v3, Lׅ/xp1;

    .line 121
    .line 122
    new-instance p1, Lׅ/zp1;

    .line 123
    .line 124
    const/16 v0, 0xb

    .line 125
    .line 126
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 130
    .line 131
    .line 132
    return v4

    .line 133
    :pswitch_4
    check-cast v3, Lׅ/yp1;

    .line 134
    .line 135
    new-instance p1, Lׅ/zp1;

    .line 136
    .line 137
    const/16 v0, 0xa

    .line 138
    .line 139
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 143
    .line 144
    .line 145
    return v4

    .line 146
    :pswitch_5
    check-cast v3, Lׅ/yp1;

    .line 147
    .line 148
    iget-object p1, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 149
    .line 150
    const-string v0, "https://crowdin.net/project/auraudio-player"

    .line 151
    .line 152
    invoke-static {p1, v0}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return v4

    .line 156
    :pswitch_6
    check-cast v3, Lׅ/yp1;

    .line 157
    .line 158
    new-instance p1, Lׅ/zp1;

    .line 159
    .line 160
    const/16 v0, 0x9

    .line 161
    .line 162
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 166
    .line 167
    .line 168
    return v4

    .line 169
    :pswitch_7
    check-cast v3, Lׅ/yp1;

    .line 170
    .line 171
    new-instance p1, Lׅ/zp1;

    .line 172
    .line 173
    const/16 v0, 0x8

    .line 174
    .line 175
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 179
    .line 180
    .line 181
    return v2

    .line 182
    :pswitch_8
    check-cast v3, Lׅ/ht1;

    .line 183
    .line 184
    new-instance p1, Lׅ/zp1;

    .line 185
    .line 186
    const/4 v0, 0x7

    .line 187
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3, p1, v1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 191
    .line 192
    .line 193
    return v4

    .line 194
    :pswitch_9
    check-cast v3, Lׅ/yp1;

    .line 195
    .line 196
    invoke-virtual {v3, v1, v1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 197
    .line 198
    .line 199
    return v4

    .line 200
    :pswitch_a
    check-cast v3, Lׅ/yp1;

    .line 201
    .line 202
    new-instance p1, Lׅ/ft1;

    .line 203
    .line 204
    invoke-direct {p1, v3, v2}, Lׅ/ft1;-><init>(Lׅ/yp1;I)V

    .line 205
    .line 206
    .line 207
    new-instance v0, Lׅ/ft1;

    .line 208
    .line 209
    invoke-direct {v0, v3, v4}, Lׅ/ft1;-><init>(Lׅ/yp1;I)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 213
    .line 214
    .line 215
    return v4

    .line 216
    :pswitch_b
    check-cast v3, Lׅ/yp1;

    .line 217
    .line 218
    invoke-virtual {v3, v1, v1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 219
    .line 220
    .line 221
    return v4

    .line 222
    :pswitch_c
    check-cast v3, Lׅ/qs1;

    .line 223
    .line 224
    new-instance p1, Lׅ/p3;

    .line 225
    .line 226
    invoke-direct {p1, v0}, Lׅ/p3;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 230
    .line 231
    .line 232
    return v4

    .line 233
    :pswitch_d
    check-cast v3, Lׅ/h52;

    .line 234
    .line 235
    sget-object p1, Lׅ/b40;->w1:Lׅ/xu1;

    .line 236
    .line 237
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 238
    .line 239
    invoke-virtual {v3, p1, v2}, Lׅ/h52;->В(ZZ)V

    .line 240
    .line 241
    .line 242
    return v4

    .line 243
    :pswitch_e
    check-cast v3, Lׅ/ns1;

    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    new-instance p1, Landroid/content/Intent;

    .line 249
    .line 250
    iget-object v0, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 251
    .line 252
    const-class v1, Lcom/auris/audioplayer/dialogs/ChangelogActivity;

    .line 253
    .line 254
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 258
    .line 259
    .line 260
    return v4

    .line 261
    :pswitch_f
    check-cast v3, Lׅ/yp1;

    .line 262
    .line 263
    iget-object p1, v3, Lׅ/js1;->с:Lׅ/q0;

    .line 264
    .line 265
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 266
    .line 267
    .line 268
    return v2

    .line 269
    :pswitch_10
    check-cast v3, Lׅ/yp1;

    .line 270
    .line 271
    iget-object p1, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 272
    .line 273
    invoke-static {p1}, Lׅ/qq0;->M(Landroid/content/Context;)V

    .line 274
    .line 275
    .line 276
    return v4

    .line 277
    :pswitch_11
    check-cast v3, Lׅ/ur1;

    .line 278
    .line 279
    new-instance p1, Lׅ/zp1;

    .line 280
    .line 281
    const/4 v0, 0x5

    .line 282
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    const/16 v0, 0x64

    .line 286
    .line 287
    invoke-virtual {v3, p1, v1, v0}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 288
    .line 289
    .line 290
    return v4

    .line 291
    :pswitch_12
    check-cast v3, Lׅ/yp1;

    .line 292
    .line 293
    new-instance p1, Lׅ/zp1;

    .line 294
    .line 295
    const/4 v0, 0x4

    .line 296
    invoke-direct {p1, v0, v3}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 300
    .line 301
    .line 302
    return v4

    .line 303
    :pswitch_13
    check-cast v3, Lׅ/yp1;

    .line 304
    .line 305
    new-instance p1, Lׅ/rr1;

    .line 306
    .line 307
    invoke-direct {p1, v3, v2}, Lׅ/rr1;-><init>(Lׅ/yp1;I)V

    .line 308
    .line 309
    .line 310
    new-instance v0, Lׅ/rr1;

    .line 311
    .line 312
    invoke-direct {v0, v3, v4}, Lׅ/rr1;-><init>(Lׅ/yp1;I)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v3, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 316
    .line 317
    .line 318
    return v4

    .line 319
    :pswitch_14
    check-cast v3, Lׅ/yp1;

    .line 320
    .line 321
    new-instance p1, Lׅ/p3;

    .line 322
    .line 323
    invoke-direct {p1, v0}, Lׅ/p3;-><init>(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 327
    .line 328
    .line 329
    return v4

    .line 330
    :pswitch_15
    check-cast v3, Lׅ/gq1;

    .line 331
    .line 332
    new-instance p1, Lׅ/dq1;

    .line 333
    .line 334
    invoke-direct {p1, v3, v2}, Lׅ/dq1;-><init>(Lׅ/gq1;I)V

    .line 335
    .line 336
    .line 337
    new-instance v0, Lׅ/dq1;

    .line 338
    .line 339
    invoke-direct {v0, v3, v4}, Lׅ/dq1;-><init>(Lׅ/gq1;I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 343
    .line 344
    .line 345
    return v4

    .line 346
    :pswitch_16
    check-cast v3, Lׅ/yp1;

    .line 347
    .line 348
    iget-object p1, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 349
    .line 350
    invoke-static {p1}, Lׅ/qq0;->M(Landroid/content/Context;)V

    .line 351
    .line 352
    .line 353
    return v4

    .line 354
    :pswitch_17
    check-cast v3, Lׅ/xp1;

    .line 355
    .line 356
    new-instance p1, Lׅ/u70;

    .line 357
    .line 358
    const/16 v0, 0x1d

    .line 359
    .line 360
    invoke-direct {p1, v0, v3}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3, v1, p1, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 364
    .line 365
    .line 366
    return v4

    .line 367
    :pswitch_18
    check-cast v3, Landroid/content/Context;

    .line 368
    .line 369
    sget p1, Lcom/auris/audioplayer/preference/RestoreWebsiteFvPurchasePref;->j:I

    .line 370
    .line 371
    sget-object p1, Lcom/auris/audioplayer/dialogs/APMUnlockDialogActivity;->Companion:Lׅ/d0;

    .line 372
    .line 373
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    new-instance p1, Landroid/content/Intent;

    .line 377
    .line 378
    const-class v0, Lcom/auris/audioplayer/dialogs/APMUnlockDialogActivity;

    .line 379
    .line 380
    invoke-direct {p1, v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 381
    .line 382
    .line 383
    const/high16 v0, 0x10000000

    .line 384
    .line 385
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 386
    .line 387
    .line 388
    move-result-object p1

    .line 389
    invoke-virtual {v3, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 390
    .line 391
    .line 392
    return v4

    .line 393
    :pswitch_data_0
    .packed-switch 0x0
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
