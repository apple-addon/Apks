.class public final synthetic Lׅ/ap1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/bp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/bp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ap1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ap1;->B:Lׅ/bp1;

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
    .locals 13

    .line 1
    iget p1, p0, Lׅ/ap1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const v1, 0x7f080001

    .line 5
    .line 6
    .line 7
    const v2, 0x7f080205

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    iget-object v4, p0, Lׅ/ap1;->B:Lׅ/bp1;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    packed-switch p1, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    new-instance p1, Lׅ/pi1;

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    invoke-direct {p1, v0, v4}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v3, p1, v6}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 25
    .line 26
    .line 27
    return v5

    .line 28
    :pswitch_0
    new-instance p1, Lׅ/ma;

    .line 29
    .line 30
    iget-object v0, v4, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 31
    .line 32
    invoke-direct {p1, v0}, Lׅ/ma;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 36
    .line 37
    iget-object v1, p1, Lׅ/ma;->А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 38
    .line 39
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 40
    .line 41
    .line 42
    const v2, 0x7f080337

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v2, 0x7f080340

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const v3, 0x7f080346

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    new-instance v3, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v2, "\n\n"

    .line 72
    .line 73
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v1, Lׅ/ia;

    .line 92
    .line 93
    invoke-direct {v1, p1, v6}, Lׅ/ia;-><init>(Lׅ/ma;I)V

    .line 94
    .line 95
    .line 96
    const v2, 0x7f080942

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    new-instance v1, Lׅ/l;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnActivityResultListener(Lׅ/s81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    new-instance v1, Lׅ/ja;

    .line 117
    .line 118
    invoke-direct {v1, v6, p1}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    new-instance v1, Lׅ/ia;

    .line 126
    .line 127
    invoke-direct {v1, p1, v5}, Lׅ/ia;-><init>(Lׅ/ma;I)V

    .line 128
    .line 129
    .line 130
    const v2, 0x7f080169

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v6, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iput-object v0, p1, Lׅ/ma;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 142
    .line 143
    return v5

    .line 144
    :pswitch_1
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 145
    .line 146
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 147
    .line 148
    invoke-direct {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 149
    .line 150
    .line 151
    const v4, 0x7f0806c2

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const v4, 0x7f0807b4

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    new-instance v2, Lׅ/sn;

    .line 174
    .line 175
    invoke-direct {v2, p1, v6}, Lׅ/sn;-><init>(Landroid/app/Activity;I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 183
    .line 184
    .line 185
    return v5

    .line 186
    :pswitch_2
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 187
    .line 188
    invoke-static {p1}, Lׅ/ww0;->Н(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    if-nez v1, :cond_0

    .line 193
    .line 194
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 195
    .line 196
    invoke-direct {v1, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 197
    .line 198
    .line 199
    const v4, 0x7f0804f2

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    const v4, 0x7f080498

    .line 207
    .line 208
    .line 209
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    new-array v7, v5, [Ljava/lang/Object;

    .line 214
    .line 215
    const-string v8, "888+"

    .line 216
    .line 217
    aput-object v8, v7, v6

    .line 218
    .line 219
    const v8, 0x7f080139

    .line 220
    .line 221
    .line 222
    invoke-virtual {p1, v8, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    new-array v0, v0, [Ljava/lang/Object;

    .line 227
    .line 228
    aput-object v4, v0, v6

    .line 229
    .line 230
    aput-object v7, v0, v5

    .line 231
    .line 232
    const v4, 0x7f0803b6

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1, v4, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p1, v2, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p1, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 252
    .line 253
    .line 254
    goto :goto_0

    .line 255
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    const-string v0, "__DataAPI"

    .line 260
    .line 261
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    check-cast p1, Lׅ/yq;

    .line 266
    .line 267
    invoke-virtual {p1}, Lׅ/yq;->В()Lׅ/nc;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    new-instance v1, Lׅ/r8;

    .line 272
    .line 273
    const/16 v2, 0x8

    .line 274
    .line 275
    invoke-direct {v1, v2, v4}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v1}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 279
    .line 280
    .line 281
    iget-object p1, p1, Lׅ/yq;->А:Lׅ/e10;

    .line 282
    .line 283
    iget-object p1, p1, Lׅ/e10;->В:Lׅ/gd;

    .line 284
    .line 285
    invoke-virtual {v1, p1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 286
    .line 287
    .line 288
    new-instance v6, Lׅ/kl0;

    .line 289
    .line 290
    const-string p1, "eq_presets._data"

    .line 291
    .line 292
    const-string v0, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 293
    .line 294
    const-string v2, "eq_presets.name"

    .line 295
    .line 296
    const-string v3, "parametric"

    .line 297
    .line 298
    filled-new-array {v2, v3, p1, v0}, [Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    iget-object p1, v4, Lׅ/yq1;->Р:Lׅ/bf1;

    .line 303
    .line 304
    invoke-virtual {p1}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-virtual {p1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    const-string v0, "exportableOnly"

    .line 317
    .line 318
    const-string v2, "1"

    .line 319
    .line 320
    invoke-virtual {p1, v0, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    const/4 v12, -0x1

    .line 329
    const/4 v10, -0x1

    .line 330
    const/4 v9, 0x0

    .line 331
    const/4 v11, 0x0

    .line 332
    invoke-direct/range {v6 .. v12}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 333
    .line 334
    .line 335
    const-string p1, "parametric, eq_presets.name"

    .line 336
    .line 337
    iput-object p1, v6, Lׅ/kl0;->у:Ljava/lang/String;

    .line 338
    .line 339
    invoke-virtual {v1, v6}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 340
    .line 341
    .line 342
    :goto_0
    return v5

    .line 343
    :pswitch_3
    iget-object v7, p0, Lׅ/ap1;->B:Lׅ/bp1;

    .line 344
    .line 345
    iget-object p1, v7, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 346
    .line 347
    const v2, 0x7f0806c3

    .line 348
    .line 349
    .line 350
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    const v2, 0x7f0807b5

    .line 355
    .line 356
    .line 357
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    const v2, 0x7f08021e

    .line 362
    .line 363
    .line 364
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v10

    .line 368
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v11

    .line 372
    new-instance v12, Lׅ/eo1;

    .line 373
    .line 374
    invoke-direct {v12, p1, v0}, Lׅ/eo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 375
    .line 376
    .line 377
    invoke-virtual/range {v7 .. v12}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 378
    .line 379
    .line 380
    return v6

    .line 381
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
