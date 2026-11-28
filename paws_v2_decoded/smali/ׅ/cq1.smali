.class public final Lׅ/cq1;
.super Lׅ/dp1;
.source "_"


# instance fields
.field public D:Ljava/lang/String;

.field public E:Z

.field public final F:Lׅ/aq1;

.field public final G:Lׅ/aq1;

.field public final z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160003

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/dp1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "__NativePluginManager"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.plugin.NativePluginManager"

    .line 20
    .line 21
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 25
    .line 26
    iput-object p1, p0, Lׅ/cq1;->z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 27
    .line 28
    new-instance p1, Lׅ/aq1;

    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-direct {p1, p0, p2}, Lׅ/aq1;-><init>(Lׅ/cq1;I)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lׅ/cq1;->F:Lׅ/aq1;

    .line 35
    .line 36
    new-instance p1, Lׅ/aq1;

    .line 37
    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-direct {p1, p0, p2}, Lׅ/aq1;-><init>(Lׅ/cq1;I)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lׅ/cq1;->G:Lׅ/aq1;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final S()V
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, 0x7f0d00b5

    .line 4
    .line 5
    .line 6
    iget-object v2, v0, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v3, 0x7f0d00bb

    .line 13
    .line 14
    .line 15
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const v5, 0x7f0d00bd

    .line 24
    .line 25
    .line 26
    invoke-interface {v2, v5}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-eqz v5, :cond_2

    .line 31
    .line 32
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const v6, 0x7f0d02d9

    .line 40
    .line 41
    .line 42
    invoke-interface {v2, v6}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    if-eqz v6, :cond_2

    .line 47
    .line 48
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const-string v7, " / "

    .line 56
    .line 57
    invoke-static {v5, v7, v6}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_0
    move-object v6, v5

    .line 63
    :goto_1
    iget-object v7, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 64
    .line 65
    invoke-virtual {v7}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    const/4 v8, 0x1

    .line 70
    sub-int/2addr v7, v8

    .line 71
    :goto_2
    const-string v9, "profile_"

    .line 72
    .line 73
    const/4 v10, -0x1

    .line 74
    if-ge v10, v7, :cond_4

    .line 75
    .line 76
    iget-object v10, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 77
    .line 78
    invoke-virtual {v10, v7}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    instance-of v11, v10, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 83
    .line 84
    if-eqz v11, :cond_3

    .line 85
    .line 86
    move-object v11, v10

    .line 87
    check-cast v11, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 88
    .line 89
    invoke-virtual {v11}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    invoke-static {v11, v9}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    if-eqz v9, :cond_3

    .line 98
    .line 99
    iget-object v9, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 100
    .line 101
    invoke-virtual {v9, v10}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 102
    .line 103
    .line 104
    :cond_3
    add-int/lit8 v7, v7, -0x1

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    new-instance v7, Lׅ/cx;

    .line 108
    .line 109
    invoke-direct {v7}, Lׅ/cx;-><init>()V

    .line 110
    .line 111
    .line 112
    const/4 v11, 0x6

    .line 113
    const-string v12, "_"

    .line 114
    .line 115
    const/4 v13, 0x0

    .line 116
    if-eqz v5, :cond_9

    .line 117
    .line 118
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    if-nez v14, :cond_5

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_5
    if-ltz v3, :cond_6

    .line 126
    .line 127
    if-ge v3, v11, :cond_6

    .line 128
    .line 129
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 130
    .line 131
    .line 132
    move-result v14

    .line 133
    if-nez v14, :cond_7

    .line 134
    .line 135
    :cond_6
    move-object v14, v13

    .line 136
    goto :goto_3

    .line 137
    :cond_7
    invoke-static {v3}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v14

    .line 141
    invoke-static {v14, v12, v5}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    :goto_3
    if-eqz v14, :cond_9

    .line 146
    .line 147
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result v15

    .line 151
    if-nez v15, :cond_8

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_8
    sget-object v15, Lׅ/z10;->Н:Lׅ/z10;

    .line 155
    .line 156
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    invoke-virtual {v15, v14, v13}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    goto :goto_5

    .line 168
    :cond_9
    :goto_4
    move-object v14, v13

    .line 169
    :goto_5
    iget-object v15, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 170
    .line 171
    invoke-virtual {v15}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 172
    .line 173
    .line 174
    move-result v15

    .line 175
    const/4 v10, 0x0

    .line 176
    :goto_6
    const-string v11, "uniqName"

    .line 177
    .line 178
    const-string v8, "device"

    .line 179
    .line 180
    const-string v13, "deviceId"

    .line 181
    .line 182
    move-object/from16 v19, v14

    .line 183
    .line 184
    const-string v14, "audio_output_device_opts?device="

    .line 185
    .line 186
    move-object/from16 v20, v4

    .line 187
    .line 188
    iget-object v4, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 189
    .line 190
    move-object/from16 v21, v9

    .line 191
    .line 192
    iget-object v9, v0, Lׅ/cq1;->z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 193
    .line 194
    if-ge v10, v15, :cond_14

    .line 195
    .line 196
    move/from16 v22, v15

    .line 197
    .line 198
    iget-object v15, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 199
    .line 200
    invoke-virtual {v15, v10}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 201
    .line 202
    .line 203
    move-result-object v15

    .line 204
    move/from16 v23, v10

    .line 205
    .line 206
    instance-of v10, v15, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 207
    .line 208
    if-eqz v10, :cond_13

    .line 209
    .line 210
    check-cast v15, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 211
    .line 212
    invoke-virtual {v15}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    move-object/from16 v24, v11

    .line 217
    .line 218
    const-string v11, "output_"

    .line 219
    .line 220
    invoke-static {v10, v11}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result v11

    .line 224
    if-eqz v11, :cond_13

    .line 225
    .line 226
    const/4 v11, 0x7

    .line 227
    invoke-virtual {v10, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v10

    .line 231
    invoke-static {v10}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    if-nez v11, :cond_a

    .line 236
    .line 237
    sget-object v25, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 238
    .line 239
    invoke-virtual/range {v25 .. v25}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 240
    .line 241
    .line 242
    move-result v25

    .line 243
    if-eqz v25, :cond_a

    .line 244
    .line 245
    move-object/from16 v25, v8

    .line 246
    .line 247
    invoke-static {v4, v11}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    invoke-virtual {v15, v8}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v11}, Lׅ/f11;->K(I)I

    .line 255
    .line 256
    .line 257
    move-result v8

    .line 258
    invoke-virtual {v15, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 259
    .line 260
    .line 261
    :goto_7
    move-object/from16 v26, v10

    .line 262
    .line 263
    move-object/from16 v27, v13

    .line 264
    .line 265
    const/4 v8, 0x0

    .line 266
    const/4 v10, 0x1

    .line 267
    goto :goto_8

    .line 268
    :cond_a
    move-object/from16 v25, v8

    .line 269
    .line 270
    goto :goto_7

    .line 271
    :goto_8
    invoke-static {v8, v11, v10}, Lׅ/z10;->g(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v13

    .line 275
    invoke-static/range {v26 .. v26}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    new-instance v10, Ljava/lang/StringBuilder;

    .line 280
    .line 281
    invoke-direct {v10, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    invoke-virtual {v15, v8}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    new-instance v8, Lׅ/dw1;

    .line 295
    .line 296
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 297
    .line 298
    .line 299
    if-ne v3, v11, :cond_c

    .line 300
    .line 301
    if-nez v19, :cond_c

    .line 302
    .line 303
    invoke-static {v4, v8, v1, v2}, Lׅ/ww0;->K(Landroid/content/Context;Lׅ/dw1;Ljava/lang/String;Lcom/maxmpz/widget/StateBus;)V

    .line 304
    .line 305
    .line 306
    if-eqz v5, :cond_e

    .line 307
    .line 308
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    if-eqz v4, :cond_b

    .line 313
    .line 314
    goto :goto_a

    .line 315
    :cond_b
    const-string v4, "\n"

    .line 316
    .line 317
    invoke-virtual {v8, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v8, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 321
    .line 322
    .line 323
    goto :goto_a

    .line 324
    :cond_c
    invoke-virtual {v9, v13}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    if-nez v4, :cond_d

    .line 329
    .line 330
    const/4 v4, 0x0

    .line 331
    goto :goto_9

    .line 332
    :cond_d
    iget v4, v4, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 333
    .line 334
    invoke-virtual {v9, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    :goto_9
    if-eqz v4, :cond_e

    .line 339
    .line 340
    iget-object v4, v4, Lׅ/b51;->X:Ljava/lang/String;

    .line 341
    .line 342
    new-instance v9, Landroid/text/style/StyleSpan;

    .line 343
    .line 344
    const/4 v10, 0x1

    .line 345
    invoke-direct {v9, v10}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, v4, v9}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    :cond_e
    :goto_a
    sget-object v4, Lׅ/ww0;->X:[Ljava/lang/Integer;

    .line 352
    .line 353
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    .line 355
    .line 356
    move-result-object v9

    .line 357
    invoke-static {v4, v9}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v4

    .line 361
    if-eqz v4, :cond_12

    .line 362
    .line 363
    invoke-virtual {v7, v11}, Lׅ/cx;->В(I)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v15}, Landroid/preference/Preference;->getOrder()I

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    invoke-virtual {v7, v4}, Lׅ/cx;->В(I)V

    .line 371
    .line 372
    .line 373
    if-ne v3, v11, :cond_12

    .line 374
    .line 375
    if-eqz v5, :cond_12

    .line 376
    .line 377
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    if-eqz v4, :cond_f

    .line 382
    .line 383
    goto :goto_d

    .line 384
    :cond_f
    if-ltz v11, :cond_10

    .line 385
    .line 386
    const/4 v4, 0x6

    .line 387
    if-ge v11, v4, :cond_10

    .line 388
    .line 389
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 390
    .line 391
    .line 392
    move-result v4

    .line 393
    if-nez v4, :cond_11

    .line 394
    .line 395
    :cond_10
    const/4 v4, 0x0

    .line 396
    goto :goto_b

    .line 397
    :cond_11
    invoke-static {v11}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    invoke-static {v4, v12, v5}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v4

    .line 405
    :goto_b
    sget-object v9, Lׅ/z10;->Н:Lׅ/z10;

    .line 406
    .line 407
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 408
    .line 409
    .line 410
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 411
    .line 412
    .line 413
    move-result-object v9

    .line 414
    invoke-virtual {v9, v4}, Lׅ/l20;->contains(Ljava/lang/String;)Z

    .line 415
    .line 416
    .line 417
    move-result v4

    .line 418
    if-nez v4, :cond_12

    .line 419
    .line 420
    const v4, 0x7f020527

    .line 421
    .line 422
    .line 423
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIcon(I)V

    .line 424
    .line 425
    .line 426
    iget-object v4, v0, Lׅ/cq1;->G:Lׅ/aq1;

    .line 427
    .line 428
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setOnClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v15}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 432
    .line 433
    .line 434
    move-result-object v4

    .line 435
    move-object/from16 v10, v27

    .line 436
    .line 437
    invoke-virtual {v4, v10, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 438
    .line 439
    .line 440
    const-string v9, "endDeviceName"

    .line 441
    .line 442
    invoke-virtual {v4, v9, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    move-object/from16 v11, v25

    .line 446
    .line 447
    move-object/from16 v9, v26

    .line 448
    .line 449
    invoke-virtual {v4, v11, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    move-object/from16 v9, v24

    .line 453
    .line 454
    invoke-virtual {v4, v9, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    :goto_c
    const/high16 v4, 0x3fa00000    # 1.25f

    .line 458
    .line 459
    goto :goto_e

    .line 460
    :cond_12
    :goto_d
    const/4 v4, 0x0

    .line 461
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIcon(I)V

    .line 462
    .line 463
    .line 464
    const/4 v4, 0x0

    .line 465
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setOnClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v15}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    invoke-virtual {v4}, Landroid/os/Bundle;->clear()V

    .line 473
    .line 474
    .line 475
    goto :goto_c

    .line 476
    :goto_e
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummaryLineSpacingMultiplier(F)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v15, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 480
    .line 481
    .line 482
    iget-boolean v4, v0, Lׅ/no1;->m:Z

    .line 483
    .line 484
    if-eqz v4, :cond_13

    .line 485
    .line 486
    invoke-virtual {v15}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 487
    .line 488
    .line 489
    :cond_13
    add-int/lit8 v10, v23, 0x1

    .line 490
    .line 491
    move-object/from16 v14, v19

    .line 492
    .line 493
    move-object/from16 v4, v20

    .line 494
    .line 495
    move-object/from16 v9, v21

    .line 496
    .line 497
    move/from16 v15, v22

    .line 498
    .line 499
    const/4 v8, 0x1

    .line 500
    const/4 v13, 0x0

    .line 501
    goto/16 :goto_6

    .line 502
    .line 503
    :cond_14
    move-object v10, v11

    .line 504
    move-object v11, v8

    .line 505
    move-object v8, v10

    .line 506
    move-object v10, v13

    .line 507
    sget-object v3, Lׅ/z10;->Н:Lׅ/z10;

    .line 508
    .line 509
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 510
    .line 511
    .line 512
    invoke-static {}, Lׅ/z10;->i()Ljava/util/ArrayList;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    iget v6, v7, Lׅ/cx;->B:I

    .line 517
    .line 518
    const/4 v13, 0x0

    .line 519
    invoke-static {v13, v6}, Lkotlin/text/CharsKt;->у(II)Lkotlin/ranges/IntRange;

    .line 520
    .line 521
    .line 522
    move-result-object v6

    .line 523
    const/4 v13, 0x2

    .line 524
    invoke-static {v6, v13}, Lkotlin/text/CharsKt;->x(Lkotlin/ranges/IntRange;I)Lkotlin/ranges/IntProgression;

    .line 525
    .line 526
    .line 527
    move-result-object v6

    .line 528
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->getFirst()I

    .line 529
    .line 530
    .line 531
    move-result v15

    .line 532
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->getLast()I

    .line 533
    .line 534
    .line 535
    move-result v13

    .line 536
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->getStep()I

    .line 537
    .line 538
    .line 539
    move-result v6

    .line 540
    if-lez v6, :cond_15

    .line 541
    .line 542
    if-le v15, v13, :cond_16

    .line 543
    .line 544
    :cond_15
    if-gez v6, :cond_25

    .line 545
    .line 546
    if-gt v13, v15, :cond_25

    .line 547
    .line 548
    :cond_16
    move/from16 v22, v6

    .line 549
    .line 550
    :goto_f
    invoke-virtual {v7, v15}, Lׅ/cx;->B(I)I

    .line 551
    .line 552
    .line 553
    move-result v6

    .line 554
    move/from16 v23, v13

    .line 555
    .line 556
    add-int/lit8 v13, v15, 0x1

    .line 557
    .line 558
    invoke-virtual {v7, v13}, Lׅ/cx;->B(I)I

    .line 559
    .line 560
    .line 561
    move-result v13

    .line 562
    move-object/from16 v24, v7

    .line 563
    .line 564
    invoke-static {v6}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v7

    .line 568
    move/from16 v25, v15

    .line 569
    .line 570
    invoke-static {v7, v12}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v15

    .line 574
    move-object/from16 v26, v12

    .line 575
    .line 576
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 577
    .line 578
    .line 579
    move-result v12

    .line 580
    move-object/from16 v28, v8

    .line 581
    .line 582
    const/4 v8, 0x0

    .line 583
    const/16 v27, 0x0

    .line 584
    .line 585
    :goto_10
    if-ge v8, v12, :cond_18

    .line 586
    .line 587
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v29

    .line 591
    add-int/lit8 v8, v8, 0x1

    .line 592
    .line 593
    move/from16 v30, v8

    .line 594
    .line 595
    move-object/from16 v8, v29

    .line 596
    .line 597
    check-cast v8, Ljava/lang/String;

    .line 598
    .line 599
    invoke-static {v8, v15}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 600
    .line 601
    .line 602
    move-result v8

    .line 603
    if-eqz v8, :cond_17

    .line 604
    .line 605
    goto :goto_11

    .line 606
    :cond_17
    add-int/lit8 v27, v27, 0x1

    .line 607
    .line 608
    move/from16 v8, v30

    .line 609
    .line 610
    goto :goto_10

    .line 611
    :cond_18
    const/16 v27, -0x1

    .line 612
    .line 613
    :goto_11
    move/from16 v8, v27

    .line 614
    .line 615
    if-ltz v8, :cond_24

    .line 616
    .line 617
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 618
    .line 619
    .line 620
    move-result v12

    .line 621
    if-ge v8, v12, :cond_24

    .line 622
    .line 623
    add-int/lit8 v27, v8, 0x1

    .line 624
    .line 625
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v8

    .line 629
    check-cast v8, Ljava/lang/String;

    .line 630
    .line 631
    invoke-static {v8, v15}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 632
    .line 633
    .line 634
    move-result v12

    .line 635
    if-nez v12, :cond_19

    .line 636
    .line 637
    move-object/from16 v29, v3

    .line 638
    .line 639
    move-object v3, v11

    .line 640
    move-object/from16 v34, v14

    .line 641
    .line 642
    move-object/from16 v13, v20

    .line 643
    .line 644
    move/from16 v6, v23

    .line 645
    .line 646
    move/from16 v7, v25

    .line 647
    .line 648
    move-object/from16 v15, v28

    .line 649
    .line 650
    const/high16 v8, 0x3fa00000    # 1.25f

    .line 651
    .line 652
    move-object/from16 v20, v1

    .line 653
    .line 654
    const/4 v1, 0x1

    .line 655
    goto/16 :goto_18

    .line 656
    .line 657
    :cond_19
    const/16 v12, 0x5f

    .line 658
    .line 659
    move-object/from16 v29, v3

    .line 660
    .line 661
    move-object/from16 v16, v15

    .line 662
    .line 663
    const/4 v3, 0x6

    .line 664
    const/4 v15, 0x0

    .line 665
    invoke-static {v8, v12, v15, v3}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 666
    .line 667
    .line 668
    move-result v12

    .line 669
    if-lez v12, :cond_1b

    .line 670
    .line 671
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 672
    .line 673
    .line 674
    move-result v17

    .line 675
    const/16 v18, 0x1

    .line 676
    .line 677
    add-int/lit8 v3, v17, -0x1

    .line 678
    .line 679
    if-ne v12, v3, :cond_1a

    .line 680
    .line 681
    goto :goto_12

    .line 682
    :cond_1a
    invoke-virtual {v8, v15, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v3

    .line 686
    invoke-static {v3}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 687
    .line 688
    .line 689
    move-result v3

    .line 690
    if-gez v3, :cond_1c

    .line 691
    .line 692
    :cond_1b
    :goto_12
    const/4 v3, 0x0

    .line 693
    goto :goto_13

    .line 694
    :cond_1c
    add-int/lit8 v12, v12, 0x1

    .line 695
    .line 696
    invoke-virtual {v8, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v3

    .line 700
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 701
    .line 702
    .line 703
    move-result v12

    .line 704
    if-eqz v12, :cond_1d

    .line 705
    .line 706
    goto :goto_12

    .line 707
    :cond_1d
    :goto_13
    if-eqz v3, :cond_1e

    .line 708
    .line 709
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 710
    .line 711
    .line 712
    move-result v12

    .line 713
    if-nez v12, :cond_1f

    .line 714
    .line 715
    :cond_1e
    move-object v3, v11

    .line 716
    move/from16 v32, v13

    .line 717
    .line 718
    move-object/from16 v34, v14

    .line 719
    .line 720
    move-object/from16 v13, v20

    .line 721
    .line 722
    move-object/from16 v15, v28

    .line 723
    .line 724
    const/high16 v8, 0x3fa00000    # 1.25f

    .line 725
    .line 726
    move-object/from16 v20, v1

    .line 727
    .line 728
    const/4 v1, 0x1

    .line 729
    goto/16 :goto_17

    .line 730
    .line 731
    :cond_1f
    sget-object v12, Lׅ/z10;->Н:Lׅ/z10;

    .line 732
    .line 733
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 734
    .line 735
    .line 736
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 737
    .line 738
    .line 739
    move-result-object v12

    .line 740
    const/4 v15, 0x0

    .line 741
    invoke-virtual {v12, v8, v15}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v12

    .line 745
    move-object/from16 v31, v11

    .line 746
    .line 747
    new-instance v11, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 748
    .line 749
    invoke-direct {v11, v4, v15}, Lcom/maxmpz/audioplayer/preference/ButtonPref;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 750
    .line 751
    .line 752
    invoke-virtual {v11, v13}, Landroid/preference/Preference;->setOrder(I)V

    .line 753
    .line 754
    .line 755
    invoke-virtual {v11, v3}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 756
    .line 757
    .line 758
    new-instance v15, Ljava/lang/StringBuilder;

    .line 759
    .line 760
    move/from16 v32, v13

    .line 761
    .line 762
    move-object/from16 v13, v21

    .line 763
    .line 764
    invoke-direct {v15, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 765
    .line 766
    .line 767
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 768
    .line 769
    .line 770
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 771
    .line 772
    .line 773
    move-result-object v15

    .line 774
    invoke-virtual {v11, v15}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 775
    .line 776
    .line 777
    invoke-static {v6}, Lׅ/f11;->K(I)I

    .line 778
    .line 779
    .line 780
    move-result v15

    .line 781
    invoke-virtual {v11, v15}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 782
    .line 783
    .line 784
    const/4 v15, 0x1

    .line 785
    invoke-virtual {v11, v15}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlignedHorCenter(Z)V

    .line 786
    .line 787
    .line 788
    invoke-static {v7}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v15

    .line 792
    invoke-static {v3}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v13

    .line 796
    move-object/from16 v33, v8

    .line 797
    .line 798
    new-instance v8, Ljava/lang/StringBuilder;

    .line 799
    .line 800
    invoke-direct {v8, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 801
    .line 802
    .line 803
    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 804
    .line 805
    .line 806
    const-string v15, "&profileName="

    .line 807
    .line 808
    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 809
    .line 810
    .line 811
    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 812
    .line 813
    .line 814
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 815
    .line 816
    .line 817
    move-result-object v8

    .line 818
    invoke-virtual {v11, v8}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 819
    .line 820
    .line 821
    new-instance v8, Lׅ/dw1;

    .line 822
    .line 823
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 824
    .line 825
    .line 826
    const v13, 0x7f0804b9

    .line 827
    .line 828
    .line 829
    invoke-virtual {v4, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v13

    .line 833
    new-instance v15, Landroid/text/style/StyleSpan;

    .line 834
    .line 835
    move-object/from16 v34, v14

    .line 836
    .line 837
    const/4 v14, 0x1

    .line 838
    invoke-direct {v15, v14}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v8, v13, v15}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 842
    .line 843
    .line 844
    const/16 v13, 0xa

    .line 845
    .line 846
    invoke-virtual {v8, v13}, Lׅ/dw1;->В(C)V

    .line 847
    .line 848
    .line 849
    move-object/from16 v13, v20

    .line 850
    .line 851
    if-eqz v20, :cond_21

    .line 852
    .line 853
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 854
    .line 855
    .line 856
    move-result v14

    .line 857
    if-eqz v14, :cond_21

    .line 858
    .line 859
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v14

    .line 863
    if-eqz v14, :cond_21

    .line 864
    .line 865
    invoke-static {v4, v8, v1, v2}, Lׅ/ww0;->K(Landroid/content/Context;Lׅ/dw1;Ljava/lang/String;Lcom/maxmpz/widget/StateBus;)V

    .line 866
    .line 867
    .line 868
    :cond_20
    move-object/from16 v20, v1

    .line 869
    .line 870
    const/4 v1, 0x1

    .line 871
    goto :goto_15

    .line 872
    :cond_21
    invoke-virtual {v9, v12}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 873
    .line 874
    .line 875
    move-result-object v14

    .line 876
    if-nez v14, :cond_22

    .line 877
    .line 878
    const/4 v14, 0x0

    .line 879
    goto :goto_14

    .line 880
    :cond_22
    iget v14, v14, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 881
    .line 882
    invoke-virtual {v9, v14}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 883
    .line 884
    .line 885
    move-result-object v14

    .line 886
    :goto_14
    if-eqz v14, :cond_20

    .line 887
    .line 888
    iget-object v14, v14, Lׅ/b51;->X:Ljava/lang/String;

    .line 889
    .line 890
    new-instance v15, Landroid/text/style/StyleSpan;

    .line 891
    .line 892
    move-object/from16 v20, v1

    .line 893
    .line 894
    const/4 v1, 0x1

    .line 895
    invoke-direct {v15, v1}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 896
    .line 897
    .line 898
    invoke-virtual {v8, v14, v15}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 899
    .line 900
    .line 901
    :goto_15
    invoke-virtual {v11, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 902
    .line 903
    .line 904
    const/high16 v8, 0x3fa00000    # 1.25f

    .line 905
    .line 906
    invoke-virtual {v11, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummaryLineSpacingMultiplier(F)V

    .line 907
    .line 908
    .line 909
    const v14, 0x7f020073

    .line 910
    .line 911
    .line 912
    invoke-virtual {v11, v14}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIcon(I)V

    .line 913
    .line 914
    .line 915
    iget-object v14, v0, Lׅ/cq1;->F:Lׅ/aq1;

    .line 916
    .line 917
    invoke-virtual {v11, v14}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setOnClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v11}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    .line 921
    .line 922
    .line 923
    move-result-object v14

    .line 924
    invoke-virtual {v14, v10, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 925
    .line 926
    .line 927
    const-string v15, "profileName"

    .line 928
    .line 929
    invoke-virtual {v14, v15, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 930
    .line 931
    .line 932
    move-object/from16 v3, v31

    .line 933
    .line 934
    invoke-virtual {v14, v3, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 935
    .line 936
    .line 937
    move-object/from16 v15, v28

    .line 938
    .line 939
    invoke-virtual {v14, v15, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    iget-object v12, v0, Lׅ/cq1;->D:Ljava/lang/String;

    .line 943
    .line 944
    move-object/from16 v14, v33

    .line 945
    .line 946
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 947
    .line 948
    .line 949
    move-result v12

    .line 950
    if-eqz v12, :cond_23

    .line 951
    .line 952
    iget-boolean v12, v0, Lׅ/no1;->m:Z

    .line 953
    .line 954
    if-eqz v12, :cond_23

    .line 955
    .line 956
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateAppearanceOnceOnBind()V

    .line 957
    .line 958
    .line 959
    goto :goto_16

    .line 960
    :cond_23
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->cancelNextAnimateOnBind()V

    .line 961
    .line 962
    .line 963
    :goto_16
    iget-object v12, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 964
    .line 965
    invoke-virtual {v12, v11}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 966
    .line 967
    .line 968
    :goto_17
    move-object v11, v3

    .line 969
    move-object/from16 v28, v15

    .line 970
    .line 971
    move-object/from16 v15, v16

    .line 972
    .line 973
    move-object/from16 v1, v20

    .line 974
    .line 975
    move-object/from16 v3, v29

    .line 976
    .line 977
    move-object/from16 v14, v34

    .line 978
    .line 979
    move-object/from16 v20, v13

    .line 980
    .line 981
    move/from16 v13, v32

    .line 982
    .line 983
    goto/16 :goto_11

    .line 984
    .line 985
    :cond_24
    move-object/from16 v29, v3

    .line 986
    .line 987
    move-object v3, v11

    .line 988
    move-object/from16 v34, v14

    .line 989
    .line 990
    move-object/from16 v13, v20

    .line 991
    .line 992
    move-object/from16 v15, v28

    .line 993
    .line 994
    const/high16 v8, 0x3fa00000    # 1.25f

    .line 995
    .line 996
    move-object/from16 v20, v1

    .line 997
    .line 998
    const/4 v1, 0x1

    .line 999
    move/from16 v6, v23

    .line 1000
    .line 1001
    move/from16 v7, v25

    .line 1002
    .line 1003
    :goto_18
    if-eq v7, v6, :cond_25

    .line 1004
    .line 1005
    add-int v7, v7, v22

    .line 1006
    .line 1007
    move-object v11, v3

    .line 1008
    move-object v8, v15

    .line 1009
    move-object/from16 v1, v20

    .line 1010
    .line 1011
    move-object/from16 v12, v26

    .line 1012
    .line 1013
    move-object/from16 v3, v29

    .line 1014
    .line 1015
    move-object/from16 v14, v34

    .line 1016
    .line 1017
    move v15, v7

    .line 1018
    move-object/from16 v20, v13

    .line 1019
    .line 1020
    move-object/from16 v7, v24

    .line 1021
    .line 1022
    move v13, v6

    .line 1023
    goto/16 :goto_f

    .line 1024
    .line 1025
    :cond_25
    const/4 v15, 0x0

    .line 1026
    iput-object v15, v0, Lׅ/cq1;->D:Ljava/lang/String;

    .line 1027
    .line 1028
    const-string v1, "restore_defaults"

    .line 1029
    .line 1030
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1031
    .line 1032
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v1

    .line 1036
    new-instance v2, Lׅ/aq1;

    .line 1037
    .line 1038
    const/4 v3, 0x2

    .line 1039
    invoke-direct {v2, v0, v3}, Lׅ/aq1;-><init>(Lׅ/cq1;I)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v0}, Lׅ/yq1;->К()Z

    .line 1046
    .line 1047
    .line 1048
    return-void
.end method

.method public final V()V
    .locals 0

    .line 1
    return-void
.end method

.method public final d()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/cq1;->E:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lׅ/cq1;->E:Z

    .line 7
    .line 8
    sget-object v1, Lׅ/z10;->Н:Lׅ/z10;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lׅ/m30;->c(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    const v2, 0x7f0d0037

    .line 16
    .line 17
    .line 18
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const v2, 0x7f0d03ca

    .line 23
    .line 24
    .line 25
    iget v3, p0, Lׅ/yq1;->A:I

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-interface {v1, v2, v3, v0, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-super {p0}, Lׅ/dp1;->d()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
