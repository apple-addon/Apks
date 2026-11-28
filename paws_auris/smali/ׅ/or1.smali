.class public final synthetic Lׅ/or1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/qr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/qr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/or1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/or1;->B:Lׅ/qr1;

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
    .locals 10

    .line 1
    iget v0, p0, Lׅ/or1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lׅ/zp1;

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-direct {v2, v0, p1}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lׅ/ka;

    .line 18
    .line 19
    const/16 v0, 0x17

    .line 20
    .line 21
    const/16 v1, 0x17

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/or1;->B:Lׅ/qr1;

    .line 24
    .line 25
    invoke-direct {v3, p1, v1, v0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const v1, 0x7f080638

    .line 31
    .line 32
    .line 33
    invoke-virtual/range {v0 .. v5}, Lׅ/js1;->j(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :pswitch_0
    invoke-virtual {p1}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "deviceId"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const-string v0, "endDeviceName"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-nez v0, :cond_0

    .line 55
    .line 56
    const-string v0, ""

    .line 57
    .line 58
    :cond_0
    const-string v1, "uniqName"

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const/4 v1, 0x0

    .line 65
    if-ltz v4, :cond_1

    .line 66
    .line 67
    const/4 v2, 0x6

    .line 68
    if-ge v4, v2, :cond_1

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_2

    .line 75
    .line 76
    :cond_1
    move-object v2, v1

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-static {v4}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const-string v3, "_"

    .line 83
    .line 84
    invoke-static {v2, v3, v0}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    :goto_0
    invoke-static {v4}, Lׅ/su0;->Н(I)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    const/4 v9, 0x1

    .line 93
    if-eqz v3, :cond_6

    .line 94
    .line 95
    if-eqz v2, :cond_6

    .line 96
    .line 97
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_3

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    if-eqz p1, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_4

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    sget-object v3, Lׅ/l30;->K:Lׅ/l30;

    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    invoke-static {}, Lׅ/l30;->g()Lׅ/y30;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3, v2, p1}, Lׅ/x30;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/u30;

    .line 123
    .line 124
    .line 125
    move-object v3, v1

    .line 126
    iget-object v1, p0, Lׅ/or1;->B:Lׅ/qr1;

    .line 127
    .line 128
    iput-boolean v9, v1, Lׅ/qr1;->z:Z

    .line 129
    .line 130
    invoke-static {v4}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-static {p1, v5, v0}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-static {p1, v5, v3}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    new-instance v3, Ljava/util/ArrayList;

    .line 143
    .line 144
    iget-object p1, p1, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-direct {v3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 147
    .line 148
    .line 149
    new-instance p1, Ljava/util/ArrayList;

    .line 150
    .line 151
    iget-object v0, v0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    const/4 v5, 0x0

    .line 161
    :goto_1
    if-ge v5, v0, :cond_5

    .line 162
    .line 163
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    check-cast v6, Lׅ/ce;

    .line 168
    .line 169
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    check-cast v7, Lׅ/ce;

    .line 174
    .line 175
    invoke-virtual {v7}, Lׅ/ce;->x()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-virtual {v6, v7}, Lׅ/ce;->Х(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    add-int/lit8 v5, v5, 0x1

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_5
    iput-object v2, v1, Lׅ/qr1;->w:Ljava/lang/String;

    .line 186
    .line 187
    const/4 p1, 0x5

    .line 188
    invoke-static {v1, p1}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 189
    .line 190
    .line 191
    const/4 v7, 0x0

    .line 192
    const/16 v8, 0x1f4

    .line 193
    .line 194
    const-string v2, "SettingsHelperAudioOutputs2"

    .line 195
    .line 196
    const/4 v3, 0x0

    .line 197
    const/4 v5, 0x0

    .line 198
    const/4 v6, 0x0

    .line 199
    invoke-virtual/range {v1 .. v8}, Lׅ/rq1;->V(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 200
    .line 201
    .line 202
    :cond_6
    :goto_2
    return v9

    .line 203
    :pswitch_1
    instance-of v0, p1, Lcom/auris/audioplayer/preference/ButtonPref;

    .line 204
    .line 205
    if-eqz v0, :cond_c

    .line 206
    .line 207
    new-instance v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 208
    .line 209
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 210
    .line 211
    .line 212
    move-object v4, p1

    .line 213
    check-cast v4, Lcom/auris/audioplayer/preference/ButtonPref;

    .line 214
    .line 215
    invoke-virtual {v4}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    const-string v0, "profileName"

    .line 220
    .line 221
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    iput-object p1, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 226
    .line 227
    new-instance v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 228
    .line 229
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    const-string v0, "device"

    .line 237
    .line 238
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    iput-object p1, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 243
    .line 244
    iget-object p1, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast p1, Ljava/lang/CharSequence;

    .line 247
    .line 248
    if-eqz p1, :cond_c

    .line 249
    .line 250
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    if-nez p1, :cond_7

    .line 255
    .line 256
    goto/16 :goto_4

    .line 257
    .line 258
    :cond_7
    iget-object p1, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast p1, Ljava/lang/CharSequence;

    .line 261
    .line 262
    if-eqz p1, :cond_c

    .line 263
    .line 264
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    if-nez p1, :cond_8

    .line 269
    .line 270
    goto/16 :goto_4

    .line 271
    .line 272
    :cond_8
    iget-object p1, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast p1, Ljava/lang/String;

    .line 275
    .line 276
    iget-object v0, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v0, Ljava/lang/String;

    .line 279
    .line 280
    invoke-static {p1}, Lׅ/su0;->x(Ljava/lang/String;)I

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    const/4 v1, 0x0

    .line 285
    if-ltz p1, :cond_9

    .line 286
    .line 287
    const/4 v2, 0x6

    .line 288
    if-ge p1, v2, :cond_9

    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-nez v2, :cond_a

    .line 295
    .line 296
    :cond_9
    move-object v3, v1

    .line 297
    goto :goto_3

    .line 298
    :cond_a
    invoke-static {p1}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    const-string v2, "_"

    .line 303
    .line 304
    invoke-static {p1, v2, v0}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    move-object v3, p1

    .line 309
    :goto_3
    if-eqz v3, :cond_c

    .line 310
    .line 311
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 312
    .line 313
    .line 314
    move-result p1

    .line 315
    if-nez p1, :cond_b

    .line 316
    .line 317
    goto :goto_4

    .line 318
    :cond_b
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 319
    .line 320
    iget-object v2, p0, Lׅ/or1;->B:Lׅ/qr1;

    .line 321
    .line 322
    iget-object v0, v2, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 323
    .line 324
    invoke-direct {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 325
    .line 326
    .line 327
    const v0, 0x7f08019b

    .line 328
    .line 329
    .line 330
    invoke-virtual {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    iget-object v0, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 335
    .line 336
    const v7, 0x7f080199

    .line 337
    .line 338
    .line 339
    iget-object v8, v2, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 340
    .line 341
    invoke-virtual {v8, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v7

    .line 345
    new-instance v8, Ljava/lang/StringBuilder;

    .line 346
    .line 347
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    const-string v0, "\n\n"

    .line 354
    .line 355
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-virtual {p1, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    const v0, 0x7f0800f9

    .line 370
    .line 371
    .line 372
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 373
    .line 374
    .line 375
    move-result-object p1

    .line 376
    new-instance v1, Lׅ/pr1;

    .line 377
    .line 378
    invoke-direct/range {v1 .. v6}, Lׅ/pr1;-><init>(Lׅ/qr1;Ljava/lang/String;Lcom/auris/audioplayer/preference/ButtonPref;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 379
    .line 380
    .line 381
    const v0, 0x7f080192

    .line 382
    .line 383
    .line 384
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 389
    .line 390
    .line 391
    :cond_c
    :goto_4
    const/4 p1, 0x1

    .line 392
    return p1

    .line 393
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
