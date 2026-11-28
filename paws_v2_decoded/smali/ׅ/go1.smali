.class public Lׅ/go1;
.super Landroid/preference/PreferenceFragment;
.source "_"

# interfaces
.implements Lׅ/xq1;


# instance fields
.field public B:Lׅ/yq1;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/preference/PreferenceFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static В(Ljava/util/ArrayList;Landroid/preference/PreferenceGroup;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Landroid/preference/PreferenceGroup;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    check-cast v2, Landroid/preference/PreferenceGroup;

    .line 20
    .line 21
    invoke-static {p0, v2}, Lׅ/go1;->В(Ljava/util/ArrayList;Landroid/preference/PreferenceGroup;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    invoke-super/range {p0 .. p1}, Landroid/preference/PreferenceFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/preference/PreferenceFragment;->getPreferenceManager()Landroid/preference/PreferenceManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "global"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceManager;->setSharedPreferencesName(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Landroid/app/Fragment;->setHasOptionsMenu(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v3, "target"

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const/4 v4, 0x2

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    if-nez v3, :cond_4

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v7, -0x1

    .line 44
    sparse-switch v3, :sswitch_data_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :sswitch_0
    const-string v3, "audio_outputs"

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 v7, 0x3

    .line 58
    goto :goto_0

    .line 59
    :sswitch_1
    const-string v3, "ui_tweaks_player"

    .line 60
    .line 61
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v7, 0x2

    .line 69
    goto :goto_0

    .line 70
    :sswitch_2
    const-string v3, "audio_output"

    .line 71
    .line 72
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-nez v3, :cond_2

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const/4 v7, 0x1

    .line 80
    goto :goto_0

    .line 81
    :sswitch_3
    const-string v3, "audio_output_plugins"

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-nez v3, :cond_3

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    const/4 v7, 0x0

    .line 91
    :goto_0
    packed-switch v7, :pswitch_data_0

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :pswitch_0
    const-string v1, "ui_player"

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :pswitch_1
    const-string v1, "audio_outputs2"

    .line 99
    .line 100
    :goto_1
    invoke-virtual {p0}, Landroid/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {p0}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    check-cast v7, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 113
    .line 114
    invoke-virtual {v7}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Х()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    const-string v8, "xml"

    .line 119
    .line 120
    invoke-virtual {v3, v1, v8, v7}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    move v3, v1

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    const/4 v3, 0x0

    .line 127
    :goto_2
    if-eqz v3, :cond_33

    .line 128
    .line 129
    invoke-virtual {p0}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 134
    .line 135
    const/4 v7, 0x0

    .line 136
    const/4 v8, 0x2

    .line 137
    const v4, 0x7f160026

    .line 138
    .line 139
    .line 140
    if-ne v3, v4, :cond_5

    .line 141
    .line 142
    :try_start_0
    new-instance v0, Lׅ/fs1;

    .line 143
    .line 144
    invoke-direct {v0, v1, p0, v3}, Lׅ/fs1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 145
    .line 146
    .line 147
    :goto_3
    move-object v7, v0

    .line 148
    goto/16 :goto_7

    .line 149
    .line 150
    :catchall_0
    move-exception v0

    .line 151
    goto/16 :goto_8

    .line 152
    .line 153
    :cond_5
    const v9, 0x7f160014

    .line 154
    .line 155
    .line 156
    if-ne v3, v9, :cond_6

    .line 157
    .line 158
    new-instance v0, Lׅ/cr1;

    .line 159
    .line 160
    invoke-direct {v0, v1, p0, v3, v4}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_6
    const v10, 0x7f160002

    .line 165
    .line 166
    .line 167
    if-ne v3, v10, :cond_7

    .line 168
    .line 169
    new-instance v0, Lׅ/lo1;

    .line 170
    .line 171
    const/4 v5, 0x0

    .line 172
    move-object v2, p0

    .line 173
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 174
    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_7
    const v2, 0x7f16000f

    .line 178
    .line 179
    .line 180
    if-ne v3, v2, :cond_8

    .line 181
    .line 182
    new-instance v0, Lׅ/lo1;

    .line 183
    .line 184
    const/4 v5, 0x6

    .line 185
    move-object v2, p0

    .line 186
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_8
    const v10, 0x7f160013

    .line 191
    .line 192
    .line 193
    if-ne v3, v10, :cond_9

    .line 194
    .line 195
    new-instance v0, Lׅ/ar1;

    .line 196
    .line 197
    invoke-direct {v0, v1, p0, v3, v4}, Lׅ/no1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 198
    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_9
    const v10, 0x7f160026

    .line 202
    .line 203
    .line 204
    const v4, 0x7f16002f

    .line 205
    .line 206
    .line 207
    if-ne v3, v4, :cond_a

    .line 208
    .line 209
    new-instance v0, Lׅ/lo1;

    .line 210
    .line 211
    const/16 v5, 0x11

    .line 212
    .line 213
    const v4, 0x7f160026

    .line 214
    .line 215
    .line 216
    move-object v2, p0

    .line 217
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 218
    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_a
    const v2, 0x7f160035

    .line 222
    .line 223
    .line 224
    if-ne v3, v2, :cond_b

    .line 225
    .line 226
    :try_start_1
    new-instance v0, Lׅ/lo1;

    .line 227
    .line 228
    const/16 v5, 0x12

    .line 229
    .line 230
    move-object v2, p0

    .line 231
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 232
    .line 233
    .line 234
    move-object v4, v1

    .line 235
    :goto_4
    move-object v7, v0

    .line 236
    move-object v1, v4

    .line 237
    goto/16 :goto_7

    .line 238
    .line 239
    :catchall_1
    move-exception v0

    .line 240
    move-object v4, v1

    .line 241
    goto/16 :goto_8

    .line 242
    .line 243
    :cond_b
    move-object v4, v1

    .line 244
    const v11, 0x7f16002f

    .line 245
    .line 246
    .line 247
    const v12, 0x7f160036

    .line 248
    .line 249
    .line 250
    if-ne v3, v12, :cond_c

    .line 251
    .line 252
    :try_start_2
    new-instance v0, Lׅ/gq1;

    .line 253
    .line 254
    invoke-direct {v0, v4, p0, v3, v2}, Lׅ/gq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 255
    .line 256
    .line 257
    iput-object v7, v0, Lׅ/gq1;->n:Ljava/lang/Object;

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :goto_5
    move-object v1, v4

    .line 261
    goto/16 :goto_8

    .line 262
    .line 263
    :catchall_2
    move-exception v0

    .line 264
    goto :goto_5

    .line 265
    :cond_c
    const v2, 0x7f160030

    .line 266
    .line 267
    .line 268
    if-ne v3, v2, :cond_d

    .line 269
    .line 270
    new-instance v0, Lׅ/ks1;

    .line 271
    .line 272
    invoke-direct {v0, v4, p0, v3, v11}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_d
    const v2, 0x7f160034

    .line 277
    .line 278
    .line 279
    if-ne v3, v2, :cond_e

    .line 280
    .line 281
    new-instance v0, Lׅ/lo1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 282
    .line 283
    const/16 v5, 0x14

    .line 284
    .line 285
    move-object v2, p0

    .line 286
    move-object v1, v4

    .line 287
    const v4, 0x7f16002f

    .line 288
    .line 289
    .line 290
    :try_start_3
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 291
    .line 292
    .line 293
    goto/16 :goto_3

    .line 294
    .line 295
    :cond_e
    move-object v1, v4

    .line 296
    const v4, 0x7f16002f

    .line 297
    .line 298
    .line 299
    const v11, 0x7f160031

    .line 300
    .line 301
    .line 302
    if-ne v3, v11, :cond_f

    .line 303
    .line 304
    new-instance v4, Lׅ/ko1;

    .line 305
    .line 306
    invoke-direct {v4, v1, p0, v3, v0}, Lׅ/ko1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 307
    .line 308
    .line 309
    :goto_6
    move-object v7, v4

    .line 310
    goto/16 :goto_7

    .line 311
    .line 312
    :cond_f
    const v11, 0x7f160033

    .line 313
    .line 314
    .line 315
    if-ne v3, v11, :cond_10

    .line 316
    .line 317
    new-instance v0, Lׅ/lo1;

    .line 318
    .line 319
    const/16 v5, 0x13

    .line 320
    .line 321
    move-object v2, p0

    .line 322
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 323
    .line 324
    .line 325
    goto/16 :goto_3

    .line 326
    .line 327
    :cond_10
    const v4, 0x7f160032

    .line 328
    .line 329
    .line 330
    if-ne v3, v4, :cond_11

    .line 331
    .line 332
    new-instance v0, Lׅ/ko1;

    .line 333
    .line 334
    invoke-direct {v0, v1, p0, v3, v8}, Lׅ/ko1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_3

    .line 338
    .line 339
    :cond_11
    const v4, 0x7f160038

    .line 340
    .line 341
    .line 342
    if-ne v3, v4, :cond_12

    .line 343
    .line 344
    new-instance v4, Lׅ/hq1;

    .line 345
    .line 346
    invoke-direct {v4, v1, p0, v3, v0}, Lׅ/hq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 347
    .line 348
    .line 349
    goto :goto_6

    .line 350
    :cond_12
    const v0, 0x7f16001d

    .line 351
    .line 352
    .line 353
    if-ne v3, v0, :cond_13

    .line 354
    .line 355
    new-instance v0, Lׅ/vr1;

    .line 356
    .line 357
    invoke-direct {v0, v1, p0, v3, v10}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 358
    .line 359
    .line 360
    goto/16 :goto_3

    .line 361
    .line 362
    :cond_13
    const v0, 0x7f160001

    .line 363
    .line 364
    .line 365
    if-ne v3, v0, :cond_14

    .line 366
    .line 367
    new-instance v0, Lׅ/ko1;

    .line 368
    .line 369
    invoke-direct {v0, v1, p0, v3, v5}, Lׅ/ko1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_3

    .line 373
    .line 374
    :cond_14
    const/high16 v0, 0x7f160000

    .line 375
    .line 376
    if-ne v3, v0, :cond_15

    .line 377
    .line 378
    new-instance v0, Lׅ/jo1;

    .line 379
    .line 380
    invoke-direct {v0, v1, p0, v3}, Lׅ/jo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 381
    .line 382
    .line 383
    goto/16 :goto_3

    .line 384
    .line 385
    :cond_15
    const v4, 0x7f160003

    .line 386
    .line 387
    .line 388
    if-ne v3, v4, :cond_16

    .line 389
    .line 390
    new-instance v0, Lׅ/lo1;

    .line 391
    .line 392
    const/4 v5, 0x1

    .line 393
    const v4, 0x7f160026

    .line 394
    .line 395
    .line 396
    move-object v2, p0

    .line 397
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 398
    .line 399
    .line 400
    goto/16 :goto_3

    .line 401
    .line 402
    :cond_16
    const v0, 0x7f160012

    .line 403
    .line 404
    .line 405
    if-ne v3, v0, :cond_17

    .line 406
    .line 407
    new-instance v0, Lׅ/lo1;

    .line 408
    .line 409
    const/4 v5, 0x7

    .line 410
    move-object v2, p0

    .line 411
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 412
    .line 413
    .line 414
    goto/16 :goto_3

    .line 415
    .line 416
    :cond_17
    const v0, 0x7f160007

    .line 417
    .line 418
    .line 419
    if-ne v3, v0, :cond_18

    .line 420
    .line 421
    new-instance v0, Lׅ/lo1;

    .line 422
    .line 423
    const/4 v5, 0x2

    .line 424
    move-object v2, p0

    .line 425
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 426
    .line 427
    .line 428
    goto/16 :goto_3

    .line 429
    .line 430
    :cond_18
    const v0, 0x7f160005

    .line 431
    .line 432
    .line 433
    if-ne v3, v0, :cond_19

    .line 434
    .line 435
    new-instance v0, Lׅ/zo1;

    .line 436
    .line 437
    invoke-direct {v0, v1, p0, v3}, Lׅ/zo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 438
    .line 439
    .line 440
    goto/16 :goto_3

    .line 441
    .line 442
    :cond_19
    const v0, 0x7f16000d

    .line 443
    .line 444
    .line 445
    const-string v8, "__NativePluginManager"

    .line 446
    .line 447
    if-ne v3, v0, :cond_1a

    .line 448
    .line 449
    :try_start_4
    new-instance v0, Lׅ/lo1;

    .line 450
    .line 451
    const/4 v5, 0x5

    .line 452
    move-object v2, p0

    .line 453
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 454
    .line 455
    .line 456
    iget-object v2, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 457
    .line 458
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    invoke-virtual {v2, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 467
    .line 468
    goto/16 :goto_3

    .line 469
    .line 470
    :cond_1a
    const v0, 0x7f160023

    .line 471
    .line 472
    .line 473
    if-ne v3, v0, :cond_1b

    .line 474
    .line 475
    new-instance v0, Lׅ/lo1;

    .line 476
    .line 477
    const/16 v5, 0xe

    .line 478
    .line 479
    move-object v2, p0

    .line 480
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 481
    .line 482
    .line 483
    goto/16 :goto_3

    .line 484
    .line 485
    :cond_1b
    const v0, 0x7f16000c

    .line 486
    .line 487
    .line 488
    if-ne v3, v0, :cond_1c

    .line 489
    .line 490
    new-instance v0, Lׅ/lo1;

    .line 491
    .line 492
    const/16 v5, 0xd

    .line 493
    .line 494
    move-object v2, p0

    .line 495
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 496
    .line 497
    .line 498
    goto/16 :goto_3

    .line 499
    .line 500
    :cond_1c
    const v0, 0x7f160006

    .line 501
    .line 502
    .line 503
    if-ne v3, v0, :cond_1d

    .line 504
    .line 505
    new-instance v0, Lׅ/bp1;

    .line 506
    .line 507
    invoke-direct {v0, v1, p0, v3, v4}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 508
    .line 509
    .line 510
    goto/16 :goto_3

    .line 511
    .line 512
    :cond_1d
    const v4, 0x7f16001f

    .line 513
    .line 514
    .line 515
    if-ne v3, v4, :cond_1e

    .line 516
    .line 517
    const v4, 0x7f160006

    .line 518
    .line 519
    .line 520
    new-instance v0, Lׅ/lo1;

    .line 521
    .line 522
    const/4 v5, 0x4

    .line 523
    move-object v2, p0

    .line 524
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 525
    .line 526
    .line 527
    goto/16 :goto_3

    .line 528
    .line 529
    :cond_1e
    const v0, 0x7f160020

    .line 530
    .line 531
    .line 532
    if-ne v3, v0, :cond_1f

    .line 533
    .line 534
    new-instance v0, Lׅ/gq1;

    .line 535
    .line 536
    invoke-direct {v0, v1, p0, v3}, Lׅ/gq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 537
    .line 538
    .line 539
    goto/16 :goto_3

    .line 540
    .line 541
    :cond_1f
    const v4, 0x7f160009

    .line 542
    .line 543
    .line 544
    if-ne v3, v4, :cond_20

    .line 545
    .line 546
    new-instance v0, Lׅ/cq1;

    .line 547
    .line 548
    invoke-direct {v0, v1, p0, v3}, Lׅ/cq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 549
    .line 550
    .line 551
    goto/16 :goto_3

    .line 552
    .line 553
    :cond_20
    const v0, 0x7f160008

    .line 554
    .line 555
    .line 556
    if-ne v3, v0, :cond_21

    .line 557
    .line 558
    new-instance v0, Lׅ/zp1;

    .line 559
    .line 560
    invoke-direct {v0, v1, p0, v3}, Lׅ/zp1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_3

    .line 564
    .line 565
    :cond_21
    const v0, 0x7f16000a

    .line 566
    .line 567
    .line 568
    if-ne v3, v0, :cond_22

    .line 569
    .line 570
    new-instance v0, Lׅ/lo1;

    .line 571
    .line 572
    const/4 v5, 0x3

    .line 573
    move-object v2, p0

    .line 574
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 575
    .line 576
    .line 577
    iget-object v4, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 578
    .line 579
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 580
    .line 581
    .line 582
    move-result-object v4

    .line 583
    invoke-virtual {v4, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    check-cast v4, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 588
    .line 589
    goto/16 :goto_3

    .line 590
    .line 591
    :cond_22
    const v0, 0x7f160004

    .line 592
    .line 593
    .line 594
    if-ne v3, v0, :cond_23

    .line 595
    .line 596
    new-instance v0, Lׅ/so1;

    .line 597
    .line 598
    invoke-direct {v0, v1, p0, v3}, Lׅ/so1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 599
    .line 600
    .line 601
    goto/16 :goto_3

    .line 602
    .line 603
    :cond_23
    const v0, 0x7f160015

    .line 604
    .line 605
    .line 606
    if-ne v3, v0, :cond_24

    .line 607
    .line 608
    new-instance v0, Lׅ/fr1;

    .line 609
    .line 610
    invoke-direct {v0, v1, p0, v3, v10}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 611
    .line 612
    .line 613
    goto/16 :goto_3

    .line 614
    .line 615
    :cond_24
    const v4, 0x7f160016

    .line 616
    .line 617
    .line 618
    if-ne v3, v4, :cond_25

    .line 619
    .line 620
    new-instance v0, Lׅ/lr1;

    .line 621
    .line 622
    invoke-direct {v0, v1, p0, v3}, Lׅ/lr1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 623
    .line 624
    .line 625
    goto/16 :goto_3

    .line 626
    .line 627
    :cond_25
    const v0, 0x7f160017

    .line 628
    .line 629
    .line 630
    if-ne v3, v0, :cond_26

    .line 631
    .line 632
    new-instance v0, Lׅ/lo1;

    .line 633
    .line 634
    const/16 v5, 0x8

    .line 635
    .line 636
    move-object v2, p0

    .line 637
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 638
    .line 639
    .line 640
    goto/16 :goto_3

    .line 641
    .line 642
    :cond_26
    const v0, 0x7f16001b

    .line 643
    .line 644
    .line 645
    if-ne v3, v0, :cond_27

    .line 646
    .line 647
    new-instance v0, Lׅ/lo1;

    .line 648
    .line 649
    const/16 v5, 0xb

    .line 650
    .line 651
    move-object v2, p0

    .line 652
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 653
    .line 654
    .line 655
    goto/16 :goto_3

    .line 656
    .line 657
    :cond_27
    const v0, 0x7f160019

    .line 658
    .line 659
    .line 660
    if-ne v3, v0, :cond_28

    .line 661
    .line 662
    new-instance v0, Lׅ/lo1;

    .line 663
    .line 664
    const/16 v5, 0x9

    .line 665
    .line 666
    move-object v2, p0

    .line 667
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 668
    .line 669
    .line 670
    goto/16 :goto_3

    .line 671
    .line 672
    :cond_28
    const v0, 0x7f160018

    .line 673
    .line 674
    .line 675
    if-ne v3, v0, :cond_29

    .line 676
    .line 677
    new-instance v0, Lׅ/qr1;

    .line 678
    .line 679
    invoke-direct {v0, v1, p0, v3, v4}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 680
    .line 681
    .line 682
    goto/16 :goto_3

    .line 683
    .line 684
    :cond_29
    const v0, 0x7f16001c

    .line 685
    .line 686
    .line 687
    if-ne v3, v0, :cond_2a

    .line 688
    .line 689
    new-instance v0, Lׅ/lo1;

    .line 690
    .line 691
    const/16 v5, 0xc

    .line 692
    .line 693
    move-object v2, p0

    .line 694
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 695
    .line 696
    .line 697
    goto/16 :goto_3

    .line 698
    .line 699
    :cond_2a
    const v0, 0x7f16001a

    .line 700
    .line 701
    .line 702
    if-ne v3, v0, :cond_2b

    .line 703
    .line 704
    new-instance v0, Lׅ/lo1;

    .line 705
    .line 706
    const/16 v5, 0xa

    .line 707
    .line 708
    move-object v2, p0

    .line 709
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 710
    .line 711
    .line 712
    goto/16 :goto_3

    .line 713
    .line 714
    :cond_2b
    const v0, 0x7f16001e

    .line 715
    .line 716
    .line 717
    if-ne v3, v0, :cond_2c

    .line 718
    .line 719
    new-instance v0, Lׅ/cs1;

    .line 720
    .line 721
    invoke-direct {v0, v1, p0, v3}, Lׅ/cs1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 722
    .line 723
    .line 724
    goto/16 :goto_3

    .line 725
    .line 726
    :cond_2c
    const v0, 0x7f16002e

    .line 727
    .line 728
    .line 729
    if-ne v3, v0, :cond_2d

    .line 730
    .line 731
    new-instance v0, Lׅ/lo1;

    .line 732
    .line 733
    const/16 v5, 0x10

    .line 734
    .line 735
    const v4, 0x7f160014

    .line 736
    .line 737
    .line 738
    move-object v2, p0

    .line 739
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 740
    .line 741
    .line 742
    goto/16 :goto_3

    .line 743
    .line 744
    :cond_2d
    const v0, 0x7f160011

    .line 745
    .line 746
    .line 747
    if-ne v3, v0, :cond_2e

    .line 748
    .line 749
    new-instance v0, Lׅ/zq1;

    .line 750
    .line 751
    invoke-direct {v0, v1, p0, v3}, Lׅ/zq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V

    .line 752
    .line 753
    .line 754
    goto/16 :goto_3

    .line 755
    .line 756
    :cond_2e
    const v0, 0x7f16000b

    .line 757
    .line 758
    .line 759
    if-ne v3, v0, :cond_2f

    .line 760
    .line 761
    new-instance v0, Lׅ/hq1;

    .line 762
    .line 763
    invoke-direct {v0, v1, p0, v3, v5}, Lׅ/hq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 764
    .line 765
    .line 766
    goto/16 :goto_3

    .line 767
    .line 768
    :cond_2f
    const v0, 0x7f16002d

    .line 769
    .line 770
    .line 771
    if-ne v3, v0, :cond_30

    .line 772
    .line 773
    new-instance v0, Lׅ/hs1;

    .line 774
    .line 775
    invoke-direct {v0, v1, p0, v3, v6}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 776
    .line 777
    .line 778
    goto/16 :goto_3

    .line 779
    .line 780
    :cond_30
    const v0, 0x7f160027

    .line 781
    .line 782
    .line 783
    if-ne v3, v0, :cond_31

    .line 784
    .line 785
    new-instance v0, Lׅ/lo1;

    .line 786
    .line 787
    const/16 v5, 0xf

    .line 788
    .line 789
    const/4 v4, 0x0

    .line 790
    move-object v2, p0

    .line 791
    invoke-direct/range {v0 .. v5}, Lׅ/lo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V

    .line 792
    .line 793
    .line 794
    goto/16 :goto_3

    .line 795
    .line 796
    :goto_7
    invoke-virtual {v7}, Lׅ/yq1;->z()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 797
    .line 798
    .line 799
    goto :goto_9

    .line 800
    :goto_8
    const-string v4, "SettingsHelperFactory"

    .line 801
    .line 802
    const-string v5, ""

    .line 803
    .line 804
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 805
    .line 806
    .line 807
    :cond_31
    :goto_9
    if-nez v7, :cond_32

    .line 808
    .line 809
    new-instance v0, Ljava/lang/StringBuilder;

    .line 810
    .line 811
    const-string v4, "!SettingsHelper id="

    .line 812
    .line 813
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 814
    .line 815
    .line 816
    invoke-static {v1, v3}, Lcom/maxmpz/utils/AUtils;->h(Landroid/content/Context;I)Ljava/lang/String;

    .line 817
    .line 818
    .line 819
    move-result-object v3

    .line 820
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 821
    .line 822
    .line 823
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    new-instance v3, Ljava/lang/Exception;

    .line 828
    .line 829
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 830
    .line 831
    .line 832
    const-string v4, "SettingsFragment"

    .line 833
    .line 834
    invoke-static {v4, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 835
    .line 836
    .line 837
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 838
    .line 839
    .line 840
    return-void

    .line 841
    :cond_32
    iput-object v7, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 842
    .line 843
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 844
    .line 845
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 846
    .line 847
    .line 848
    iput-object v0, v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->О:Ljava/lang/ref/WeakReference;

    .line 849
    .line 850
    :cond_33
    return-void

    .line 851
    :sswitch_data_0
    .sparse-switch
        -0x61186e15 -> :sswitch_3
        -0x5c456276 -> :sswitch_2
        -0x3d97d852 -> :sswitch_1
        -0x2c66ebd7 -> :sswitch_0
    .end sparse-switch

    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/preference/PreferenceFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lׅ/yq1;->o(Landroid/view/Menu;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/yq1;->C()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/preference/PreferenceFragment;->getPreferenceScreen()Landroid/preference/PreferenceScreen;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v0}, Lׅ/go1;->В(Ljava/util/ArrayList;Landroid/preference/PreferenceGroup;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    :goto_0
    if-ltz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Landroid/preference/PreferenceGroup;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroid/preference/PreferenceGroup;->removeAll()V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v0, v0, -0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-super {p0}, Landroid/preference/PreferenceFragment;->onDestroy()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/yq1;->С(Landroid/view/MenuItem;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-super {p0, p1}, Landroid/preference/PreferenceFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/yq1;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroid/preference/PreferenceFragment;->onPause()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/yq1;->a()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceFragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/yq1;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/yq1;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroid/preference/PreferenceFragment;->onStop()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/preference/PreferenceFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lׅ/go1;->B:Lׅ/yq1;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const p2, 0x102000a

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/widget/ListView;

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
