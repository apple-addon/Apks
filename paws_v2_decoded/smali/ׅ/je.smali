.class public final synthetic Lׅ/je;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/preference/BuyUberPref;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/je;->В:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/je;->B:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/je;->А:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, Lׅ/je;->В:I

    iput-object p1, p0, Lׅ/je;->А:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/je;->B:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 12

    .line 1
    iget p1, p0, Lׅ/je;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const-string v1, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iget-object v3, p0, Lׅ/je;->B:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/je;->А:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    packed-switch p1, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast v4, Lׅ/fs1;

    .line 16
    .line 17
    check-cast v3, Ljava/lang/String;

    .line 18
    .line 19
    new-instance p1, Landroid/content/Intent;

    .line 20
    .line 21
    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "package"

    .line 31
    .line 32
    invoke-static {v2, v1, v0}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    const/high16 v0, 0x800000

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    iget-object v0, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 47
    .line 48
    .line 49
    const p1, 0x7f080945

    .line 50
    .line 51
    .line 52
    invoke-static {v0, p1, v3}, Lcom/maxmpz/utils/AUtils;->o(Landroid/content/Context;ILjava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {v0, p1, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 61
    .line 62
    .line 63
    return v5

    .line 64
    :pswitch_0
    check-cast v4, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 65
    .line 66
    check-cast v3, Lׅ/zp1;

    .line 67
    .line 68
    iget-object p1, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 69
    .line 70
    new-instance v0, Landroid/content/Intent;

    .line 71
    .line 72
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-boolean v1, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 76
    .line 77
    if-nez v1, :cond_0

    .line 78
    .line 79
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    const-string v1, "com.maxmpz.audioplayer.unlock"

    .line 85
    .line 86
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    const-string v3, "package:"

    .line 89
    .line 90
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 108
    .line 109
    .line 110
    return v5

    .line 111
    :pswitch_1
    check-cast v4, Landroid/content/res/Resources;

    .line 112
    .line 113
    check-cast v3, Ljava/lang/String;

    .line 114
    .line 115
    sget-object p1, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->Companion:Lׅ/oj0;

    .line 116
    .line 117
    sget-object p1, Lׅ/ji0;->р:Lׅ/yf0;

    .line 118
    .line 119
    iget p1, p1, Lׅ/zf0;->А:I

    .line 120
    .line 121
    sget-object v0, Lׅ/ji0;->P:Lׅ/yf0;

    .line 122
    .line 123
    iget v0, v0, Lׅ/zf0;->А:I

    .line 124
    .line 125
    if-lez p1, :cond_2

    .line 126
    .line 127
    int-to-long v6, p1

    .line 128
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 129
    .line 130
    .line 131
    move-result-wide v8

    .line 132
    const/16 p1, 0x3e8

    .line 133
    .line 134
    int-to-long v10, p1

    .line 135
    div-long/2addr v8, v10

    .line 136
    cmp-long p1, v6, v8

    .line 137
    .line 138
    if-gtz p1, :cond_1

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_1
    const/4 p1, 0x0

    .line 142
    goto :goto_2

    .line 143
    :cond_2
    :goto_1
    const/4 p1, 0x1

    .line 144
    :goto_2
    sget-object v1, Lׅ/ji0;->о:Lׅ/yx1;

    .line 145
    .line 146
    iget-object v1, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 147
    .line 148
    const-string v6, ""

    .line 149
    .line 150
    if-nez v1, :cond_3

    .line 151
    .line 152
    move-object v1, v6

    .line 153
    :cond_3
    sget-object v7, Lׅ/ji0;->o:Lׅ/yx1;

    .line 154
    .line 155
    iget-object v7, v7, Lׅ/zx1;->А:Ljava/lang/String;

    .line 156
    .line 157
    if-nez v7, :cond_4

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_4
    move-object v6, v7

    .line 161
    :goto_3
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 162
    .line 163
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 164
    .line 165
    .line 166
    iput-object v6, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 167
    .line 168
    if-eqz p1, :cond_5

    .line 169
    .line 170
    iput-object v6, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 171
    .line 172
    :cond_5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_6

    .line 177
    .line 178
    const p1, 0x7f08010b

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    :cond_6
    const-string p1, "\n\n"

    .line 186
    .line 187
    if-eq v0, v5, :cond_9

    .line 188
    .line 189
    const/16 v8, 0x9

    .line 190
    .line 191
    if-ne v0, v8, :cond_7

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_7
    const-string v0, "NO_MORE_ACTIVATIONS_LEFT"

    .line 195
    .line 196
    invoke-static {v0, v3}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_b

    .line 201
    .line 202
    const-string v0, "NO_ORDER_FOR_ACT"

    .line 203
    .line 204
    invoke-static {v0, v3}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-nez v0, :cond_b

    .line 209
    .line 210
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-lez v0, :cond_8

    .line 215
    .line 216
    invoke-virtual {v6, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    :cond_8
    const p1, 0x7f080364

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    :goto_4
    invoke-static {v6, p1}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    goto :goto_6

    .line 232
    :cond_9
    :goto_5
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-lez v0, :cond_a

    .line 237
    .line 238
    invoke-virtual {v6, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    :cond_a
    const p1, 0x7f080365

    .line 243
    .line 244
    .line 245
    invoke-virtual {v4, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    goto :goto_4

    .line 250
    :cond_b
    :goto_6
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    instance-of v0, p1, Lׅ/m81;

    .line 255
    .line 256
    if-eqz v0, :cond_c

    .line 257
    .line 258
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 259
    .line 260
    move-object v3, p1

    .line 261
    check-cast v3, Lׅ/m81;

    .line 262
    .line 263
    invoke-direct {v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    const v1, 0x7f0802c0

    .line 279
    .line 280
    .line 281
    invoke-virtual {v4, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    new-instance v3, Lׅ/z2;

    .line 286
    .line 287
    const/16 v6, 0x8

    .line 288
    .line 289
    invoke-direct {v3, p1, v6, v7}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    const v1, 0x7f0801dc

    .line 297
    .line 298
    .line 299
    invoke-virtual {v4, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    new-instance v3, Lׅ/sn;

    .line 304
    .line 305
    invoke-direct {v3, p1, v5}, Lׅ/sn;-><init>(Landroid/app/Activity;I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 313
    .line 314
    .line 315
    :cond_c
    return v2

    .line 316
    :pswitch_2
    check-cast v3, Landroid/content/Context;

    .line 317
    .line 318
    check-cast v4, Lcom/maxmpz/audioplayer/preference/BuyUberPref;

    .line 319
    .line 320
    iget-object p1, v4, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->i:Lׅ/kd;

    .line 321
    .line 322
    iget p1, p1, Lׅ/kd;->B:I

    .line 323
    .line 324
    invoke-static {v3, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    const v0, 0xf0d015c

    .line 329
    .line 330
    .line 331
    const-string v1, "uberpatron"

    .line 332
    .line 333
    invoke-interface {p1, v0, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v4, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v4, v5}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 340
    .line 341
    .line 342
    return v5

    .line 343
    :pswitch_3
    check-cast v4, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;

    .line 344
    .line 345
    check-cast v3, Landroid/content/Context;

    .line 346
    .line 347
    iget-object p1, v4, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;->i:Lׅ/kd;

    .line 348
    .line 349
    iget p1, p1, Lׅ/kd;->B:I

    .line 350
    .line 351
    invoke-static {v3, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    const v1, 0xf0d0160

    .line 356
    .line 357
    .line 358
    invoke-interface {p1, v1, v2, v2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v4, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v4, v5}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 365
    .line 366
    .line 367
    return v5

    .line 368
    nop

    .line 369
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
