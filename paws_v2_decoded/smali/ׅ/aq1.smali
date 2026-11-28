.class public final synthetic Lׅ/aq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/cq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/aq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/aq1;->B:Lׅ/cq1;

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
    iget v0, p0, Lׅ/aq1;->В:I

    .line 2
    .line 3
    const-string v1, "_"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x6

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Lׅ/pi1;

    .line 17
    .line 18
    invoke-direct {v7, v4, p1}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v8, Lׅ/ka;

    .line 22
    .line 23
    const/16 v0, 0x1b

    .line 24
    .line 25
    iget-object v5, p0, Lׅ/aq1;->B:Lׅ/cq1;

    .line 26
    .line 27
    invoke-direct {v8, p1, v0, v5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const v6, 0x7f0806ca

    .line 33
    .line 34
    .line 35
    invoke-virtual/range {v5 .. v10}, Lׅ/yq1;->m(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 36
    .line 37
    .line 38
    return v3

    .line 39
    :pswitch_0
    invoke-virtual {p1}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v0, "deviceId"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    const-string v0, "endDeviceName"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    const-string v0, ""

    .line 58
    .line 59
    :cond_0
    const-string v5, "uniqName"

    .line 60
    .line 61
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ltz v8, :cond_1

    .line 66
    .line 67
    if-ge v8, v4, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    :cond_1
    move-object v1, v2

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    invoke-static {v8}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-static {v4, v1, v0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    :goto_0
    invoke-static {v8}, Lׅ/cz0;->y(I)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_6

    .line 90
    .line 91
    if-eqz v1, :cond_6

    .line 92
    .line 93
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_3
    if-eqz p1, :cond_6

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_4

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    sget-object v4, Lׅ/z10;->Н:Lׅ/z10;

    .line 110
    .line 111
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v4, v1, p1}, Lׅ/l20;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/i20;

    .line 119
    .line 120
    .line 121
    iget-object v5, p0, Lׅ/aq1;->B:Lׅ/cq1;

    .line 122
    .line 123
    iput-boolean v3, v5, Lׅ/cq1;->E:Z

    .line 124
    .line 125
    invoke-static {v8}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-static {p1, v4, v0}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-static {p1, v4, v2}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    new-instance v2, Ljava/util/ArrayList;

    .line 138
    .line 139
    iget-object p1, p1, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-direct {v2, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 142
    .line 143
    .line 144
    new-instance p1, Ljava/util/ArrayList;

    .line 145
    .line 146
    iget-object v0, v0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    const/4 v4, 0x0

    .line 156
    :goto_1
    if-ge v4, v0, :cond_5

    .line 157
    .line 158
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    check-cast v6, Lׅ/ce;

    .line 163
    .line 164
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    check-cast v7, Lׅ/ce;

    .line 169
    .line 170
    invoke-virtual {v7}, Lׅ/ce;->x()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    invoke-virtual {v6, v7}, Lׅ/ce;->Х(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    add-int/lit8 v4, v4, 0x1

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_5
    iput-object v1, v5, Lׅ/cq1;->D:Ljava/lang/String;

    .line 181
    .line 182
    const/4 p1, 0x5

    .line 183
    invoke-static {v5, p1}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 184
    .line 185
    .line 186
    const/4 v11, 0x0

    .line 187
    const/16 v12, 0x1f4

    .line 188
    .line 189
    const-string v6, "SettingsHelperAudioOutputs2"

    .line 190
    .line 191
    const/4 v7, 0x0

    .line 192
    const/4 v9, 0x0

    .line 193
    const/4 v10, 0x0

    .line 194
    invoke-virtual/range {v5 .. v12}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 195
    .line 196
    .line 197
    :cond_6
    :goto_2
    return v3

    .line 198
    :pswitch_1
    instance-of v0, p1, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 199
    .line 200
    if-eqz v0, :cond_c

    .line 201
    .line 202
    new-instance v9, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 203
    .line 204
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 205
    .line 206
    .line 207
    move-object v8, p1

    .line 208
    check-cast v8, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 209
    .line 210
    invoke-virtual {v8}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    const-string v0, "profileName"

    .line 215
    .line 216
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    iput-object p1, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 221
    .line 222
    new-instance v10, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 223
    .line 224
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v8}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    const-string v0, "device"

    .line 232
    .line 233
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    iput-object p1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 238
    .line 239
    iget-object p1, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast p1, Ljava/lang/CharSequence;

    .line 242
    .line 243
    if-eqz p1, :cond_c

    .line 244
    .line 245
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    if-nez p1, :cond_7

    .line 250
    .line 251
    goto/16 :goto_4

    .line 252
    .line 253
    :cond_7
    iget-object p1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast p1, Ljava/lang/CharSequence;

    .line 256
    .line 257
    if-eqz p1, :cond_c

    .line 258
    .line 259
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    if-nez p1, :cond_8

    .line 264
    .line 265
    goto/16 :goto_4

    .line 266
    .line 267
    :cond_8
    iget-object p1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast p1, Ljava/lang/String;

    .line 270
    .line 271
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast v0, Ljava/lang/String;

    .line 274
    .line 275
    invoke-static {p1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    if-ltz p1, :cond_9

    .line 280
    .line 281
    if-ge p1, v4, :cond_9

    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 284
    .line 285
    .line 286
    move-result v4

    .line 287
    if-nez v4, :cond_a

    .line 288
    .line 289
    :cond_9
    move-object v7, v2

    .line 290
    goto :goto_3

    .line 291
    :cond_a
    invoke-static {p1}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-static {p1, v1, v0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    move-object v7, p1

    .line 300
    :goto_3
    if-eqz v7, :cond_c

    .line 301
    .line 302
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-nez p1, :cond_b

    .line 307
    .line 308
    goto :goto_4

    .line 309
    :cond_b
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 310
    .line 311
    iget-object v6, p0, Lׅ/aq1;->B:Lׅ/cq1;

    .line 312
    .line 313
    iget-object v0, v6, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 314
    .line 315
    invoke-direct {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 316
    .line 317
    .line 318
    const v0, 0x7f080201

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    iget-object v0, v9, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 326
    .line 327
    const v1, 0x7f0801ff

    .line 328
    .line 329
    .line 330
    iget-object v4, v6, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 331
    .line 332
    invoke-virtual {v4, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    new-instance v4, Ljava/lang/StringBuilder;

    .line 337
    .line 338
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    const-string v0, "\n\n"

    .line 345
    .line 346
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    const v0, 0x7f080169

    .line 361
    .line 362
    .line 363
    invoke-virtual {p1, v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    new-instance v5, Lׅ/bq1;

    .line 368
    .line 369
    invoke-direct/range {v5 .. v10}, Lׅ/bq1;-><init>(Lׅ/cq1;Ljava/lang/String;Lcom/maxmpz/audioplayer/preference/ButtonPref;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 370
    .line 371
    .line 372
    const v0, 0x7f0801f8

    .line 373
    .line 374
    .line 375
    invoke-virtual {p1, v0, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 376
    .line 377
    .line 378
    move-result-object p1

    .line 379
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 380
    .line 381
    .line 382
    :cond_c
    :goto_4
    return v3

    .line 383
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
