.class public final synthetic Lׅ/kk;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/kk;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/kk;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/kk;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/kk;->x:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/kk;->B:I

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const-string v5, ""

    .line 9
    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    iget-object v0, v1, Lׅ/kk;->A:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v9, v0

    .line 19
    check-cast v9, Lׅ/cq1;

    .line 20
    .line 21
    iget-object v0, v1, Lׅ/kk;->X:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 24
    .line 25
    iget-object v2, v1, Lׅ/kk;->x:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 28
    .line 29
    iget-object v3, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v10

    .line 37
    if-eqz v10, :cond_0

    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_0
    sget-object v10, Lׅ/q20;->r0:Lׅ/xx1;

    .line 42
    .line 43
    sget-object v11, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 44
    .line 45
    aget-object v11, v11, v8

    .line 46
    .line 47
    iget-object v10, v10, Lׅ/xx1;->B:[Ljava/lang/String;

    .line 48
    .line 49
    if-nez v10, :cond_1

    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_1
    array-length v11, v10

    .line 54
    div-int/2addr v11, v6

    .line 55
    sub-int/2addr v11, v7

    .line 56
    move-object v13, v10

    .line 57
    const/4 v12, 0x0

    .line 58
    :goto_0
    if-ltz v11, :cond_7

    .line 59
    .line 60
    mul-int/lit8 v14, v11, 0x2

    .line 61
    .line 62
    add-int/lit8 v15, v14, 0x1

    .line 63
    .line 64
    aget-object v15, v10, v15

    .line 65
    .line 66
    aget-object v16, v10, v14

    .line 67
    .line 68
    if-eqz v16, :cond_2

    .line 69
    .line 70
    move-object/from16 v7, v16

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    move-object v7, v5

    .line 74
    :goto_1
    invoke-static {v15, v3}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v15

    .line 78
    if-eqz v15, :cond_6

    .line 79
    .line 80
    const-string v15, "settings/audio_output_device_opts"

    .line 81
    .line 82
    invoke-virtual {v7, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_6

    .line 87
    .line 88
    array-length v7, v10

    .line 89
    if-le v7, v6, :cond_5

    .line 90
    .line 91
    add-int/lit8 v7, v14, 0x2

    .line 92
    .line 93
    if-eqz v13, :cond_4

    .line 94
    .line 95
    if-ltz v14, :cond_3

    .line 96
    .line 97
    array-length v12, v13

    .line 98
    if-gt v7, v12, :cond_3

    .line 99
    .line 100
    if-gt v14, v7, :cond_3

    .line 101
    .line 102
    sub-int v12, v7, v14

    .line 103
    .line 104
    array-length v15, v13

    .line 105
    sub-int/2addr v15, v12

    .line 106
    invoke-static {v13, v15}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    array-length v15, v13

    .line 111
    sub-int/2addr v15, v7

    .line 112
    invoke-static {v13, v7, v12, v14, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 113
    .line 114
    .line 115
    move-object v13, v12

    .line 116
    check-cast v13, [Ljava/lang/String;

    .line 117
    .line 118
    const/4 v12, 0x1

    .line 119
    goto :goto_2

    .line 120
    :cond_3
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 121
    .line 122
    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 123
    .line 124
    .line 125
    throw v0

    .line 126
    :cond_4
    new-instance v0, Ljava/lang/NullPointerException;

    .line 127
    .line 128
    const-string v2, "array"

    .line 129
    .line 130
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v0

    .line 134
    :cond_5
    sget-object v13, Lׅ/kx1;->y:[Ljava/lang/String;

    .line 135
    .line 136
    const/4 v7, 0x1

    .line 137
    goto :goto_3

    .line 138
    :cond_6
    :goto_2
    add-int/lit8 v11, v11, -0x1

    .line 139
    .line 140
    const/4 v7, 0x1

    .line 141
    goto :goto_0

    .line 142
    :cond_7
    move v7, v12

    .line 143
    :goto_3
    if-eqz v7, :cond_8

    .line 144
    .line 145
    invoke-static {v13}, Lׅ/q20;->g([Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    sget-object v3, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 149
    .line 150
    invoke-virtual {v3, v8}, Lׅ/m30;->c(Z)V

    .line 151
    .line 152
    .line 153
    iget-object v3, v9, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 154
    .line 155
    const v5, 0x7f0d015d

    .line 156
    .line 157
    .line 158
    invoke-static {v3, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    const v5, 0x7f0d0644

    .line 163
    .line 164
    .line 165
    invoke-interface {v3, v5, v8, v8, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_8
    :goto_4
    const/4 v3, 0x5

    .line 169
    invoke-static {v9, v3}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 170
    .line 171
    .line 172
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v2, Ljava/lang/String;

    .line 175
    .line 176
    invoke-static {v2}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 181
    .line 182
    move-object v13, v0

    .line 183
    check-cast v13, Ljava/lang/String;

    .line 184
    .line 185
    const/4 v15, 0x0

    .line 186
    const/16 v16, 0x1f4

    .line 187
    .line 188
    const-string v10, "SettingsHelperAudioOutputs2"

    .line 189
    .line 190
    const/4 v11, 0x0

    .line 191
    const/4 v14, 0x1

    .line 192
    invoke-virtual/range {v9 .. v16}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 193
    .line 194
    .line 195
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 196
    .line 197
    return-object v0

    .line 198
    :pswitch_0
    iget-object v0, v1, Lׅ/kk;->A:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v0, Lׅ/bf1;

    .line 201
    .line 202
    iget-object v6, v1, Lׅ/kk;->X:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast v6, Landroid/app/Application;

    .line 205
    .line 206
    iget-object v7, v1, Lׅ/kk;->x:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v7, Lׅ/zp1;

    .line 209
    .line 210
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    iget v9, v7, Lׅ/zp1;->J:I

    .line 215
    .line 216
    iget-object v10, v7, Lׅ/zp1;->L:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    const-string v8, "__RestProvider"

    .line 222
    .line 223
    invoke-virtual {v6, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v11

    .line 227
    const-string v12, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 228
    .line 229
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    check-cast v11, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 233
    .line 234
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    if-nez v11, :cond_9

    .line 239
    .line 240
    move-wide v9, v2

    .line 241
    goto :goto_5

    .line 242
    :cond_9
    invoke-static {v11, v9, v10}, Lׅ/be1;->Z0(Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)J

    .line 243
    .line 244
    .line 245
    move-result-wide v9

    .line 246
    :goto_5
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v6, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-static {v0, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 261
    .line 262
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    if-nez v0, :cond_a

    .line 267
    .line 268
    goto :goto_6

    .line 269
    :cond_a
    cmp-long v6, v9, v2

    .line 270
    .line 271
    if-eqz v6, :cond_b

    .line 272
    .line 273
    const-string v2, "RestEqPresets"

    .line 274
    .line 275
    const-string v3, "SELECT eq_presets.name FROM eq_presets WHERE eq_presets._id=?"

    .line 276
    .line 277
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    filled-new-array {v6}, [Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    :try_start_0
    invoke-static {v0, v2, v3, v6}, Lׅ/i2;->K(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 289
    goto :goto_6

    .line 290
    :catchall_0
    move-exception v0

    .line 291
    invoke-static {v2, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 292
    .line 293
    .line 294
    :cond_b
    :goto_6
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 295
    .line 296
    new-instance v2, Lׅ/gp1;

    .line 297
    .line 298
    invoke-direct {v2, v7, v9, v10, v4}, Lׅ/gp1;-><init>(Lׅ/zp1;JLjava/lang/String;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0, v2}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 302
    .line 303
    .line 304
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 305
    .line 306
    return-object v0

    .line 307
    :pswitch_1
    const-string v7, "uri"

    .line 308
    .line 309
    const-string v9, "milk_preset_containers"

    .line 310
    .line 311
    iget-object v0, v1, Lׅ/kk;->A:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v0, Lׅ/dd0;

    .line 314
    .line 315
    iget-object v10, v1, Lׅ/kk;->X:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v10, Lׅ/sc0;

    .line 318
    .line 319
    iget-object v11, v1, Lׅ/kk;->x:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v11, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 322
    .line 323
    sget-object v12, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 326
    .line 327
    .line 328
    iget-object v12, v10, Lׅ/sc0;->В:[Lׅ/ed0;

    .line 329
    .line 330
    iget-wide v13, v10, Lׅ/sc0;->B:J

    .line 331
    .line 332
    array-length v15, v12

    .line 333
    move-wide/from16 v17, v2

    .line 334
    .line 335
    move-wide/from16 v23, v17

    .line 336
    .line 337
    const/4 v2, 0x0

    .line 338
    :goto_7
    const-string v3, "databases"

    .line 339
    .line 340
    if-ge v2, v15, :cond_1b

    .line 341
    .line 342
    const/16 v25, 0x0

    .line 343
    .line 344
    aget-object v8, v12, v2

    .line 345
    .line 346
    iget-boolean v4, v11, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 347
    .line 348
    if-eqz v4, :cond_c

    .line 349
    .line 350
    iget-object v0, v11, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 351
    .line 352
    new-instance v2, Lׅ/vc0;

    .line 353
    .line 354
    invoke-direct {v2, v11, v6}, Lׅ/vc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 358
    .line 359
    .line 360
    goto/16 :goto_19

    .line 361
    .line 362
    :cond_c
    invoke-static {v8}, Lׅ/dd0;->А(Lׅ/ed0;)Z

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    move-object/from16 v26, v7

    .line 367
    .line 368
    iget-wide v6, v8, Lׅ/ed0;->А:J

    .line 369
    .line 370
    if-eqz v4, :cond_e

    .line 371
    .line 372
    add-long v19, v17, v6

    .line 373
    .line 374
    iget-object v3, v11, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 375
    .line 376
    new-instance v17, Lׅ/yc0;

    .line 377
    .line 378
    move-object/from16 v18, v11

    .line 379
    .line 380
    move-wide/from16 v21, v13

    .line 381
    .line 382
    invoke-direct/range {v17 .. v22}, Lׅ/yc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;JJ)V

    .line 383
    .line 384
    .line 385
    move-object/from16 v4, v17

    .line 386
    .line 387
    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 388
    .line 389
    .line 390
    move/from16 v27, v2

    .line 391
    .line 392
    move-object v6, v5

    .line 393
    move-object/from16 v28, v12

    .line 394
    .line 395
    move/from16 v29, v15

    .line 396
    .line 397
    :cond_d
    move-wide/from16 v17, v19

    .line 398
    .line 399
    goto/16 :goto_d

    .line 400
    .line 401
    :cond_e
    move-wide/from16 v21, v13

    .line 402
    .line 403
    iget-wide v13, v10, Lׅ/sc0;->А:J

    .line 404
    .line 405
    iget-object v4, v0, Lׅ/dd0;->х:[B

    .line 406
    .line 407
    move/from16 v27, v2

    .line 408
    .line 409
    iget-object v2, v0, Lׅ/dd0;->В:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 410
    .line 411
    move-wide/from16 v19, v6

    .line 412
    .line 413
    iget-object v6, v0, Lׅ/dd0;->B:Landroid/net/Uri;

    .line 414
    .line 415
    invoke-virtual {v6}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    const-string v7, "entry"

    .line 420
    .line 421
    invoke-virtual {v6, v7}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 422
    .line 423
    .line 424
    move-result-object v6

    .line 425
    iget v7, v8, Lׅ/ed0;->В:I

    .line 426
    .line 427
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v7

    .line 431
    invoke-virtual {v6, v7}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 432
    .line 433
    .line 434
    move-result-object v6

    .line 435
    const-string v7, "serial"

    .line 436
    .line 437
    invoke-static {v13, v14}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v13

    .line 441
    invoke-virtual {v6, v7, v13}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 442
    .line 443
    .line 444
    move-result-object v6

    .line 445
    invoke-virtual {v6}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 446
    .line 447
    .line 448
    move-result-object v6

    .line 449
    iget-object v7, v8, Lׅ/ed0;->A:Ljava/io/File;

    .line 450
    .line 451
    invoke-virtual {v7}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 452
    .line 453
    .line 454
    move-result-object v13

    .line 455
    if-eqz v13, :cond_1a

    .line 456
    .line 457
    invoke-virtual {v13}, Ljava/io/File;->isDirectory()Z

    .line 458
    .line 459
    .line 460
    move-result v14

    .line 461
    if-nez v14, :cond_10

    .line 462
    .line 463
    invoke-virtual {v13}, Ljava/io/File;->mkdirs()Z

    .line 464
    .line 465
    .line 466
    move-result v14

    .line 467
    if-nez v14, :cond_10

    .line 468
    .line 469
    invoke-virtual {v13}, Ljava/io/File;->isDirectory()Z

    .line 470
    .line 471
    .line 472
    move-result v14

    .line 473
    if-eqz v14, :cond_f

    .line 474
    .line 475
    goto :goto_8

    .line 476
    :cond_f
    new-instance v0, Lׅ/bd0;

    .line 477
    .line 478
    new-instance v3, Ljava/lang/StringBuilder;

    .line 479
    .line 480
    const-string v4, "mkdirs "

    .line 481
    .line 482
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    const/4 v4, 0x1

    .line 493
    new-array v4, v4, [Ljava/lang/Object;

    .line 494
    .line 495
    aput-object v3, v4, v25

    .line 496
    .line 497
    const v3, 0x7f080317

    .line 498
    .line 499
    .line 500
    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    const/4 v3, 0x0

    .line 505
    invoke-direct {v0, v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 506
    .line 507
    .line 508
    throw v0

    .line 509
    :cond_10
    :goto_8
    new-instance v14, Ljava/io/File;

    .line 510
    .line 511
    move-object/from16 v28, v12

    .line 512
    .line 513
    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v12

    .line 517
    move/from16 v29, v15

    .line 518
    .line 519
    const-string v15, ".part"

    .line 520
    .line 521
    invoke-static {v12, v15}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v12

    .line 525
    invoke-direct {v14, v13, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 529
    .line 530
    .line 531
    move-result-object v13

    .line 532
    const-string v15, "r"

    .line 533
    .line 534
    invoke-virtual {v13, v6, v15}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 535
    .line 536
    .line 537
    move-result-object v6
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2

    .line 538
    if-eqz v6, :cond_19

    .line 539
    .line 540
    :try_start_2
    new-instance v13, Ljava/io/FileInputStream;

    .line 541
    .line 542
    invoke-virtual {v6}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 543
    .line 544
    .line 545
    move-result-object v15

    .line 546
    invoke-direct {v13, v15}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_8

    .line 547
    .line 548
    .line 549
    :try_start_3
    new-instance v15, Ljava/io/FileOutputStream;

    .line 550
    .line 551
    invoke-direct {v15, v14}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 552
    .line 553
    .line 554
    const-wide/16 v30, 0x0

    .line 555
    .line 556
    :goto_9
    :try_start_4
    invoke-virtual {v13, v4}, Ljava/io/FileInputStream;->read([B)I

    .line 557
    .line 558
    .line 559
    move-result v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 560
    if-ltz v12, :cond_12

    .line 561
    .line 562
    move-object/from16 v32, v6

    .line 563
    .line 564
    const/4 v6, 0x0

    .line 565
    :try_start_5
    invoke-virtual {v15, v4, v6, v12}, Ljava/io/FileOutputStream;->write([BII)V

    .line 566
    .line 567
    .line 568
    move-object/from16 v33, v4

    .line 569
    .line 570
    move-object v6, v5

    .line 571
    int-to-long v4, v12

    .line 572
    add-long v30, v30, v4

    .line 573
    .line 574
    cmp-long v4, v30, v19

    .line 575
    .line 576
    if-lez v4, :cond_11

    .line 577
    .line 578
    goto :goto_b

    .line 579
    :cond_11
    move-object v5, v6

    .line 580
    move-object/from16 v6, v32

    .line 581
    .line 582
    move-object/from16 v4, v33

    .line 583
    .line 584
    const/16 v25, 0x0

    .line 585
    .line 586
    goto :goto_9

    .line 587
    :catchall_1
    move-exception v0

    .line 588
    :goto_a
    move-object v2, v0

    .line 589
    goto/16 :goto_f

    .line 590
    .line 591
    :cond_12
    move-object/from16 v32, v6

    .line 592
    .line 593
    move-object v6, v5

    .line 594
    :goto_b
    cmp-long v4, v30, v19

    .line 595
    .line 596
    if-nez v4, :cond_14

    .line 597
    .line 598
    const-wide/32 v30, 0x100000

    .line 599
    .line 600
    .line 601
    cmp-long v5, v19, v30

    .line 602
    .line 603
    if-gez v5, :cond_13

    .line 604
    .line 605
    iget-object v5, v8, Lׅ/ed0;->B:Ljava/lang/String;

    .line 606
    .line 607
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v3

    .line 611
    if-eqz v3, :cond_14

    .line 612
    .line 613
    :cond_13
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 614
    .line 615
    .line 616
    move-result-object v3

    .line 617
    invoke-virtual {v3}, Ljava/io/FileDescriptor;->sync()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 618
    .line 619
    .line 620
    :cond_14
    :try_start_6
    invoke-virtual {v15}, Ljava/io/FileOutputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 621
    .line 622
    .line 623
    :try_start_7
    invoke-virtual {v13}, Ljava/io/FileInputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 624
    .line 625
    .line 626
    :try_start_8
    invoke-virtual/range {v32 .. v32}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    .line 627
    .line 628
    .line 629
    goto :goto_c

    .line 630
    :catch_0
    nop

    .line 631
    :goto_c
    if-nez v4, :cond_18

    .line 632
    .line 633
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 634
    .line 635
    .line 636
    move-result v2

    .line 637
    if-eqz v2, :cond_15

    .line 638
    .line 639
    invoke-virtual {v7}, Ljava/io/File;->delete()Z

    .line 640
    .line 641
    .line 642
    :cond_15
    invoke-virtual {v14, v7}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 643
    .line 644
    .line 645
    move-result v2

    .line 646
    if-eqz v2, :cond_17

    .line 647
    .line 648
    add-long v19, v17, v19

    .line 649
    .line 650
    sub-long v2, v19, v23

    .line 651
    .line 652
    const-wide/32 v4, 0x40000

    .line 653
    .line 654
    .line 655
    cmp-long v7, v2, v4

    .line 656
    .line 657
    if-gez v7, :cond_16

    .line 658
    .line 659
    iget-object v2, v10, Lׅ/sc0;->В:[Lׅ/ed0;

    .line 660
    .line 661
    array-length v3, v2

    .line 662
    const/16 v16, 0x1

    .line 663
    .line 664
    add-int/lit8 v3, v3, -0x1

    .line 665
    .line 666
    aget-object v2, v2, v3

    .line 667
    .line 668
    if-ne v8, v2, :cond_d

    .line 669
    .line 670
    :cond_16
    iget-object v2, v11, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 671
    .line 672
    new-instance v17, Lׅ/yc0;

    .line 673
    .line 674
    move-object/from16 v18, v11

    .line 675
    .line 676
    invoke-direct/range {v17 .. v22}, Lׅ/yc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;JJ)V

    .line 677
    .line 678
    .line 679
    move-object/from16 v3, v17

    .line 680
    .line 681
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 682
    .line 683
    .line 684
    move-wide/from16 v17, v19

    .line 685
    .line 686
    move-wide/from16 v23, v17

    .line 687
    .line 688
    :goto_d
    add-int/lit8 v2, v27, 0x1

    .line 689
    .line 690
    move-object v5, v6

    .line 691
    move-wide/from16 v13, v21

    .line 692
    .line 693
    move-object/from16 v7, v26

    .line 694
    .line 695
    move-object/from16 v12, v28

    .line 696
    .line 697
    move/from16 v15, v29

    .line 698
    .line 699
    const/4 v4, 0x0

    .line 700
    const/4 v6, 0x2

    .line 701
    const/4 v8, 0x0

    .line 702
    goto/16 :goto_7

    .line 703
    .line 704
    :cond_17
    new-instance v0, Ljava/io/IOException;

    .line 705
    .line 706
    new-instance v2, Ljava/lang/StringBuilder;

    .line 707
    .line 708
    const-string v3, "rename "

    .line 709
    .line 710
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 714
    .line 715
    .line 716
    const-string v3, " -> "

    .line 717
    .line 718
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 719
    .line 720
    .line 721
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 722
    .line 723
    .line 724
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    throw v0

    .line 732
    :cond_18
    invoke-virtual {v14}, Ljava/io/File;->delete()Z

    .line 733
    .line 734
    .line 735
    new-instance v0, Lׅ/bd0;

    .line 736
    .line 737
    const v3, 0x7f080314

    .line 738
    .line 739
    .line 740
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 741
    .line 742
    .line 743
    move-result-object v2

    .line 744
    const/4 v3, 0x0

    .line 745
    invoke-direct {v0, v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 746
    .line 747
    .line 748
    throw v0

    .line 749
    :catchall_2
    move-exception v0

    .line 750
    goto :goto_11

    .line 751
    :catchall_3
    move-exception v0

    .line 752
    :goto_e
    move-object v2, v0

    .line 753
    goto :goto_10

    .line 754
    :catchall_4
    move-exception v0

    .line 755
    move-object/from16 v32, v6

    .line 756
    .line 757
    goto/16 :goto_a

    .line 758
    .line 759
    :goto_f
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 760
    :catchall_5
    move-exception v0

    .line 761
    :try_start_a
    invoke-static {v15, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 762
    .line 763
    .line 764
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 765
    :catchall_6
    move-exception v0

    .line 766
    move-object/from16 v32, v6

    .line 767
    .line 768
    goto :goto_e

    .line 769
    :goto_10
    :try_start_b
    throw v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 770
    :catchall_7
    move-exception v0

    .line 771
    :try_start_c
    invoke-static {v13, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 772
    .line 773
    .line 774
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 775
    :catchall_8
    move-exception v0

    .line 776
    move-object/from16 v32, v6

    .line 777
    .line 778
    :goto_11
    :try_start_d
    invoke-virtual {v14}, Ljava/io/File;->delete()Z

    .line 779
    .line 780
    .line 781
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 782
    :catchall_9
    move-exception v0

    .line 783
    :try_start_e
    invoke-virtual/range {v32 .. v32}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_1

    .line 784
    .line 785
    .line 786
    :catch_1
    throw v0

    .line 787
    :cond_19
    new-instance v0, Lׅ/bd0;

    .line 788
    .line 789
    const v3, 0x7f080314

    .line 790
    .line 791
    .line 792
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v2

    .line 796
    const/4 v3, 0x0

    .line 797
    invoke-direct {v0, v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 798
    .line 799
    .line 800
    throw v0

    .line 801
    :catch_2
    move-exception v0

    .line 802
    const v3, 0x7f080314

    .line 803
    .line 804
    .line 805
    new-instance v4, Lׅ/bd0;

    .line 806
    .line 807
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    move-result-object v2

    .line 811
    invoke-direct {v4, v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 812
    .line 813
    .line 814
    throw v4

    .line 815
    :cond_1a
    new-instance v0, Ljava/io/IOException;

    .line 816
    .line 817
    new-instance v2, Ljava/lang/StringBuilder;

    .line 818
    .line 819
    const-string v3, "no parent file="

    .line 820
    .line 821
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 822
    .line 823
    .line 824
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 825
    .line 826
    .line 827
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 828
    .line 829
    .line 830
    move-result-object v2

    .line 831
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 832
    .line 833
    .line 834
    throw v0

    .line 835
    :cond_1b
    move-object v6, v5

    .line 836
    move-object/from16 v26, v7

    .line 837
    .line 838
    iget-object v2, v11, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 839
    .line 840
    new-instance v4, Lׅ/vc0;

    .line 841
    .line 842
    const/4 v5, 0x0

    .line 843
    invoke-direct {v4, v11, v5}, Lׅ/vc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 844
    .line 845
    .line 846
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 847
    .line 848
    .line 849
    iget-object v2, v0, Lׅ/dd0;->А:Ljava/io/File;

    .line 850
    .line 851
    const-string v4, "HuaweiMigrationPuller"

    .line 852
    .line 853
    iget-object v5, v0, Lׅ/dd0;->В:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 854
    .line 855
    const-string v7, "verifyAndFixup user_version="

    .line 856
    .line 857
    const-string v8, "verifyAndFixup integrity_check="

    .line 858
    .line 859
    new-instance v12, Ljava/io/File;

    .line 860
    .line 861
    new-instance v13, Ljava/io/File;

    .line 862
    .line 863
    iget-object v14, v0, Lׅ/dd0;->A:Ljava/io/File;

    .line 864
    .line 865
    invoke-direct {v13, v14, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 866
    .line 867
    .line 868
    const-string v0, "folders.db"

    .line 869
    .line 870
    invoke-direct {v12, v13, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v12}, Ljava/io/File;->isFile()Z

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    if-eqz v0, :cond_28

    .line 878
    .line 879
    :try_start_f
    invoke-virtual {v12}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    const/4 v13, 0x0

    .line 884
    const/4 v15, 0x0

    .line 885
    invoke-static {v0, v13, v15}, Landroid/database/sqlite/SQLiteDatabase;->openDatabase(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)Landroid/database/sqlite/SQLiteDatabase;

    .line 886
    .line 887
    .line 888
    move-result-object v3
    :try_end_f
    .catch Landroid/database/SQLException; {:try_start_f .. :try_end_f} :catch_4
    .catchall {:try_start_f .. :try_end_f} :catchall_f

    .line 889
    :try_start_10
    const-string v0, "PRAGMA integrity_check"

    .line 890
    .line 891
    invoke-static {v3, v0, v13}, Landroid/database/DatabaseUtils;->stringForQuery(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v0

    .line 895
    const-string v13, "ok"

    .line 896
    .line 897
    invoke-static {v0, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 898
    .line 899
    .line 900
    move-result v13

    .line 901
    if-eqz v13, :cond_26

    .line 902
    .line 903
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 904
    .line 905
    .line 906
    move-result v0

    .line 907
    if-lez v0, :cond_25

    .line 908
    .line 909
    sget v8, Lׅ/ir;->X:I
    :try_end_10
    .catch Landroid/database/SQLException; {:try_start_10 .. :try_end_10} :catch_3
    .catchall {:try_start_10 .. :try_end_10} :catchall_e

    .line 910
    .line 911
    const/16 v8, 0xfb

    .line 912
    .line 913
    if-gt v0, v8, :cond_25

    .line 914
    .line 915
    :try_start_11
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 916
    .line 917
    .line 918
    goto :goto_12

    .line 919
    :catchall_a
    move-exception v0

    .line 920
    invoke-static {v4, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 921
    .line 922
    .line 923
    :goto_12
    iget-object v0, v10, Lׅ/sc0;->х:Ljava/util/ArrayList;

    .line 924
    .line 925
    new-instance v3, Ljava/lang/StringBuilder;

    .line 926
    .line 927
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 928
    .line 929
    .line 930
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 931
    .line 932
    .line 933
    move-result v4

    .line 934
    const/4 v6, 0x0

    .line 935
    :goto_13
    if-ge v6, v4, :cond_1c

    .line 936
    .line 937
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 938
    .line 939
    .line 940
    move-result-object v7

    .line 941
    add-int/lit8 v6, v6, 0x1

    .line 942
    .line 943
    check-cast v7, Lkotlin/Pair;

    .line 944
    .line 945
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v8

    .line 949
    check-cast v8, Ljava/lang/String;

    .line 950
    .line 951
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 952
    .line 953
    .line 954
    const/16 v8, 0xa

    .line 955
    .line 956
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 957
    .line 958
    .line 959
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    move-result-object v7

    .line 963
    check-cast v7, Ljava/lang/String;

    .line 964
    .line 965
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 966
    .line 967
    .line 968
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 969
    .line 970
    .line 971
    goto :goto_13

    .line 972
    :cond_1c
    new-instance v0, Ljava/io/File;

    .line 973
    .line 974
    const-string v4, "map"

    .line 975
    .line 976
    invoke-direct {v0, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 980
    .line 981
    .line 982
    move-result-object v3

    .line 983
    invoke-static {v0, v3}, Lׅ/th;->m(Ljava/io/File;Ljava/lang/String;)V

    .line 984
    .line 985
    .line 986
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 987
    .line 988
    .line 989
    move-result-object v0

    .line 990
    invoke-static {v2, v0}, Lׅ/th;->b(Ljava/io/File;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 991
    .line 992
    .line 993
    move-result-object v0

    .line 994
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v2

    .line 998
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 999
    .line 1000
    .line 1001
    move-result-wide v3

    .line 1002
    invoke-virtual {v12}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v6

    .line 1006
    const/4 v13, 0x0

    .line 1007
    const/4 v15, 0x0

    .line 1008
    invoke-static {v6, v13, v15}, Landroid/database/sqlite/SQLiteDatabase;->openDatabase(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)Landroid/database/sqlite/SQLiteDatabase;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v6

    .line 1012
    :try_start_12
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_d

    .line 1013
    .line 1014
    .line 1015
    const/4 v7, 0x0

    .line 1016
    :goto_14
    :try_start_13
    sget-object v8, Lׅ/mr;->о:[Ljava/lang/String;

    .line 1017
    .line 1018
    const/16 v12, 0x12

    .line 1019
    .line 1020
    if-ge v7, v12, :cond_1e

    .line 1021
    .line 1022
    aget-object v12, v8, v7

    .line 1023
    .line 1024
    add-int/lit8 v13, v7, 0x1

    .line 1025
    .line 1026
    aget-object v8, v8, v13

    .line 1027
    .line 1028
    add-int/lit8 v7, v7, 0x2

    .line 1029
    .line 1030
    invoke-static {v6, v12, v8}, Lׅ/mr;->j(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v13

    .line 1034
    if-eqz v13, :cond_1d

    .line 1035
    .line 1036
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1037
    .line 1038
    .line 1039
    move-result v13

    .line 1040
    const/4 v15, 0x0

    .line 1041
    :goto_15
    if-ge v15, v13, :cond_1d

    .line 1042
    .line 1043
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v17

    .line 1047
    add-int/lit8 v15, v15, 0x1

    .line 1048
    .line 1049
    check-cast v17, Lkotlin/Pair;

    .line 1050
    .line 1051
    invoke-virtual/range {v17 .. v17}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v18

    .line 1055
    move-object/from16 v19, v0

    .line 1056
    .line 1057
    move-object/from16 v0, v18

    .line 1058
    .line 1059
    check-cast v0, Ljava/lang/String;

    .line 1060
    .line 1061
    invoke-virtual/range {v17 .. v17}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v17

    .line 1065
    move-wide/from16 v20, v3

    .line 1066
    .line 1067
    move-object/from16 v3, v17

    .line 1068
    .line 1069
    check-cast v3, Ljava/lang/String;

    .line 1070
    .line 1071
    invoke-static {v6, v12, v8, v0, v3}, Lׅ/mr;->D(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1072
    .line 1073
    .line 1074
    move-object/from16 v0, v19

    .line 1075
    .line 1076
    move-wide/from16 v3, v20

    .line 1077
    .line 1078
    goto :goto_15

    .line 1079
    :catchall_b
    move-exception v0

    .line 1080
    goto/16 :goto_1a

    .line 1081
    .line 1082
    :cond_1d
    move-object/from16 v19, v0

    .line 1083
    .line 1084
    move-wide/from16 v20, v3

    .line 1085
    .line 1086
    move-object/from16 v0, v19

    .line 1087
    .line 1088
    move-wide/from16 v3, v20

    .line 1089
    .line 1090
    goto :goto_14

    .line 1091
    :cond_1e
    move-wide/from16 v20, v3

    .line 1092
    .line 1093
    move-object/from16 v3, v26

    .line 1094
    .line 1095
    invoke-static {v6, v9, v3}, Lׅ/mr;->j(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)Z

    .line 1096
    .line 1097
    .line 1098
    move-result v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    .line 1099
    const-string v4, "com.maxmpz.audioplayer.huawei"

    .line 1100
    .line 1101
    const-string v7, "apk://"

    .line 1102
    .line 1103
    if-eqz v0, :cond_1f

    .line 1104
    .line 1105
    :try_start_14
    const-string v0, "apk://com.maxmpz.audioplayer.huawei"

    .line 1106
    .line 1107
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1108
    .line 1109
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1110
    .line 1111
    .line 1112
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1113
    .line 1114
    .line 1115
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1116
    .line 1117
    .line 1118
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v8

    .line 1122
    invoke-static {v6, v9, v3, v0, v8}, Lׅ/mr;->D(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1123
    .line 1124
    .line 1125
    const-string v0, "UPDATE milk_preset_containers SET name=? WHERE name=?"

    .line 1126
    .line 1127
    const/4 v3, 0x2

    .line 1128
    new-array v3, v3, [Ljava/lang/Object;

    .line 1129
    .line 1130
    const/16 v25, 0x0

    .line 1131
    .line 1132
    aput-object v2, v3, v25

    .line 1133
    .line 1134
    const/16 v16, 0x1

    .line 1135
    .line 1136
    aput-object v4, v3, v16

    .line 1137
    .line 1138
    invoke-virtual {v6, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1139
    .line 1140
    .line 1141
    :cond_1f
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    .line 1142
    .line 1143
    .line 1144
    :try_start_15
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_d

    .line 1145
    .line 1146
    .line 1147
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1148
    .line 1149
    .line 1150
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 1151
    .line 1152
    .line 1153
    move-result-wide v2

    .line 1154
    sub-long v2, v2, v20

    .line 1155
    .line 1156
    const/16 v0, 0x3e8

    .line 1157
    .line 1158
    int-to-long v8, v0

    .line 1159
    div-long/2addr v2, v8

    .line 1160
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1161
    .line 1162
    const-string v6, "fixDbFile DONE in="

    .line 1163
    .line 1164
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1168
    .line 1169
    .line 1170
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v0

    .line 1174
    const-string v2, "HuaweiMigrationFixups"

    .line 1175
    .line 1176
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1177
    .line 1178
    .line 1179
    sget-object v0, Lׅ/c20;->K:Ljava/io/File;

    .line 1180
    .line 1181
    if-eqz v0, :cond_20

    .line 1182
    .line 1183
    goto :goto_16

    .line 1184
    :cond_20
    const/4 v0, 0x0

    .line 1185
    :goto_16
    if-eqz v0, :cond_21

    .line 1186
    .line 1187
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v0

    .line 1191
    goto :goto_17

    .line 1192
    :cond_21
    const/4 v0, 0x0

    .line 1193
    :goto_17
    if-eqz v0, :cond_24

    .line 1194
    .line 1195
    new-instance v3, Ljava/io/File;

    .line 1196
    .line 1197
    new-instance v6, Ljava/io/File;

    .line 1198
    .line 1199
    new-instance v8, Ljava/io/File;

    .line 1200
    .line 1201
    const-string v9, "files"

    .line 1202
    .line 1203
    invoke-direct {v8, v14, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1204
    .line 1205
    .line 1206
    invoke-direct {v6, v8, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1207
    .line 1208
    .line 1209
    const-string v0, "vis_presets"

    .line 1210
    .line 1211
    invoke-direct {v3, v6, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1212
    .line 1213
    .line 1214
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v5

    .line 1218
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    .line 1219
    .line 1220
    .line 1221
    move-result v6

    .line 1222
    if-nez v6, :cond_22

    .line 1223
    .line 1224
    goto :goto_18

    .line 1225
    :cond_22
    invoke-static {v4}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v4

    .line 1229
    invoke-static {v7, v4}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v4

    .line 1233
    :try_start_16
    new-instance v6, Lׅ/c20;

    .line 1234
    .line 1235
    const/4 v13, 0x0

    .line 1236
    const/4 v15, 0x0

    .line 1237
    invoke-direct {v6, v0, v3, v13, v15}, Lׅ/c20;-><init>(Ljava/lang/String;Ljava/io/File;Lׅ/ot0;Z)V

    .line 1238
    .line 1239
    .line 1240
    invoke-virtual {v6, v4}, Lׅ/l20;->contains(Ljava/lang/String;)Z

    .line 1241
    .line 1242
    .line 1243
    move-result v0

    .line 1244
    if-nez v0, :cond_23

    .line 1245
    .line 1246
    goto :goto_18

    .line 1247
    :cond_23
    invoke-static {v5}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v0

    .line 1251
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1252
    .line 1253
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1254
    .line 1255
    .line 1256
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1257
    .line 1258
    .line 1259
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v0

    .line 1263
    const/4 v15, 0x0

    .line 1264
    invoke-virtual {v6, v4, v15}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 1265
    .line 1266
    .line 1267
    move-result v5

    .line 1268
    invoke-virtual {v6, v0, v5}, Lׅ/l20;->В(Ljava/lang/String;Z)Lׅ/e20;

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v6, v4}, Lׅ/l20;->K(Ljava/lang/String;)Z

    .line 1272
    .line 1273
    .line 1274
    const/4 v4, 0x1

    .line 1275
    invoke-virtual {v6, v4}, Lׅ/c20;->р(Z)Z
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_c

    .line 1276
    .line 1277
    .line 1278
    goto :goto_18

    .line 1279
    :catchall_c
    move-exception v0

    .line 1280
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1281
    .line 1282
    const-string v5, "fixVisPresetsFile file="

    .line 1283
    .line 1284
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1285
    .line 1286
    .line 1287
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v3

    .line 1294
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1295
    .line 1296
    .line 1297
    :cond_24
    :goto_18
    iget-object v0, v11, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 1298
    .line 1299
    new-instance v2, Lׅ/wc0;

    .line 1300
    .line 1301
    const/4 v15, 0x0

    .line 1302
    invoke-direct {v2, v11, v10, v15}, Lׅ/wc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;Lׅ/sc0;I)V

    .line 1303
    .line 1304
    .line 1305
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1306
    .line 1307
    .line 1308
    :goto_19
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1309
    .line 1310
    return-object v0

    .line 1311
    :catchall_d
    move-exception v0

    .line 1312
    goto :goto_1b

    .line 1313
    :goto_1a
    :try_start_17
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 1314
    .line 1315
    .line 1316
    throw v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_d

    .line 1317
    :goto_1b
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 1318
    .line 1319
    .line 1320
    throw v0

    .line 1321
    :catchall_e
    move-exception v0

    .line 1322
    move-object v2, v0

    .line 1323
    goto :goto_1d

    .line 1324
    :catch_3
    move-exception v0

    .line 1325
    goto :goto_1c

    .line 1326
    :cond_25
    :try_start_18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1327
    .line 1328
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1329
    .line 1330
    .line 1331
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1332
    .line 1333
    .line 1334
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v0

    .line 1338
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1339
    .line 1340
    .line 1341
    new-instance v0, Lׅ/bd0;

    .line 1342
    .line 1343
    const v2, 0x7f080318

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v5, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v2

    .line 1350
    const/4 v13, 0x0

    .line 1351
    invoke-direct {v0, v2, v13}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1352
    .line 1353
    .line 1354
    throw v0

    .line 1355
    :cond_26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1356
    .line 1357
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1358
    .line 1359
    .line 1360
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1361
    .line 1362
    .line 1363
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v0

    .line 1367
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1368
    .line 1369
    .line 1370
    new-instance v0, Lׅ/bd0;

    .line 1371
    .line 1372
    const v2, 0x7f080315

    .line 1373
    .line 1374
    .line 1375
    invoke-virtual {v5, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v7

    .line 1379
    const/4 v13, 0x0

    .line 1380
    invoke-direct {v0, v7, v13}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1381
    .line 1382
    .line 1383
    throw v0
    :try_end_18
    .catch Landroid/database/SQLException; {:try_start_18 .. :try_end_18} :catch_3
    .catchall {:try_start_18 .. :try_end_18} :catchall_e

    .line 1384
    :catchall_f
    move-exception v0

    .line 1385
    move-object v2, v0

    .line 1386
    const/4 v3, 0x0

    .line 1387
    goto :goto_1d

    .line 1388
    :catch_4
    move-exception v0

    .line 1389
    const/4 v3, 0x0

    .line 1390
    :goto_1c
    :try_start_19
    new-instance v2, Lׅ/bd0;

    .line 1391
    .line 1392
    const v7, 0x7f080315

    .line 1393
    .line 1394
    .line 1395
    invoke-virtual {v5, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v5

    .line 1399
    invoke-direct {v2, v5, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1400
    .line 1401
    .line 1402
    throw v2
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    .line 1403
    :goto_1d
    if-eqz v3, :cond_27

    .line 1404
    .line 1405
    :try_start_1a
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_10

    .line 1406
    .line 1407
    .line 1408
    goto :goto_1e

    .line 1409
    :catchall_10
    move-exception v0

    .line 1410
    invoke-static {v4, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1411
    .line 1412
    .line 1413
    :cond_27
    :goto_1e
    throw v2

    .line 1414
    :cond_28
    new-instance v0, Lׅ/bd0;

    .line 1415
    .line 1416
    const v2, 0x7f08031a

    .line 1417
    .line 1418
    .line 1419
    invoke-virtual {v5, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v2

    .line 1423
    const/4 v13, 0x0

    .line 1424
    invoke-direct {v0, v2, v13}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1425
    .line 1426
    .line 1427
    throw v0

    .line 1428
    :pswitch_2
    iget-object v0, v1, Lׅ/kk;->A:Ljava/lang/Object;

    .line 1429
    .line 1430
    check-cast v0, Lׅ/wv;

    .line 1431
    .line 1432
    iget-object v2, v1, Lׅ/kk;->X:Ljava/lang/Object;

    .line 1433
    .line 1434
    check-cast v2, Landroid/view/ViewGroup;

    .line 1435
    .line 1436
    iget-object v3, v1, Lׅ/kk;->x:Ljava/lang/Object;

    .line 1437
    .line 1438
    check-cast v3, Lcom/maxmpz/widget/player/DraggableSourceBehavior;

    .line 1439
    .line 1440
    if-eqz v2, :cond_29

    .line 1441
    .line 1442
    iget-object v4, v0, Lׅ/wv;->А:Lׅ/vv;

    .line 1443
    .line 1444
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 1445
    .line 1446
    .line 1447
    :cond_29
    iget-boolean v2, v0, Lׅ/wv;->B:Z

    .line 1448
    .line 1449
    if-nez v2, :cond_2a

    .line 1450
    .line 1451
    iget-object v0, v0, Lׅ/wv;->В:Landroid/view/View;

    .line 1452
    .line 1453
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1454
    .line 1455
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 1456
    .line 1457
    .line 1458
    :cond_2a
    const/4 v15, 0x0

    .line 1459
    iput-boolean v15, v3, Lcom/maxmpz/widget/player/DraggableSourceBehavior;->p:Z

    .line 1460
    .line 1461
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1462
    .line 1463
    return-object v0

    .line 1464
    :pswitch_3
    iget-object v0, v1, Lׅ/kk;->A:Ljava/lang/Object;

    .line 1465
    .line 1466
    check-cast v0, Lokhttp3/CertificatePinner;

    .line 1467
    .line 1468
    iget-object v2, v1, Lׅ/kk;->X:Ljava/lang/Object;

    .line 1469
    .line 1470
    check-cast v2, Lokhttp3/Handshake;

    .line 1471
    .line 1472
    iget-object v3, v1, Lׅ/kk;->x:Ljava/lang/Object;

    .line 1473
    .line 1474
    check-cast v3, Lokhttp3/Address;

    .line 1475
    .line 1476
    invoke-virtual {v0}, Lokhttp3/CertificatePinner;->getCertificateChainCleaner$okhttp()Lׅ/jk;

    .line 1477
    .line 1478
    .line 1479
    move-result-object v0

    .line 1480
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1481
    .line 1482
    .line 1483
    invoke-virtual {v2}, Lokhttp3/Handshake;->peerCertificates()Ljava/util/List;

    .line 1484
    .line 1485
    .line 1486
    move-result-object v2

    .line 1487
    invoke-virtual {v3}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v3

    .line 1491
    invoke-virtual {v3}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v3

    .line 1495
    invoke-virtual {v0, v3, v2}, Lׅ/jk;->В(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v0

    .line 1499
    return-object v0

    .line 1500
    :pswitch_4
    iget-object v0, v1, Lׅ/kk;->A:Ljava/lang/Object;

    .line 1501
    .line 1502
    check-cast v0, Lokhttp3/CertificatePinner;

    .line 1503
    .line 1504
    iget-object v2, v1, Lׅ/kk;->X:Ljava/lang/Object;

    .line 1505
    .line 1506
    check-cast v2, Ljava/util/List;

    .line 1507
    .line 1508
    iget-object v3, v1, Lׅ/kk;->x:Ljava/lang/Object;

    .line 1509
    .line 1510
    check-cast v3, Ljava/lang/String;

    .line 1511
    .line 1512
    iget-object v0, v0, Lokhttp3/CertificatePinner;->B:Lׅ/jk;

    .line 1513
    .line 1514
    if-eqz v0, :cond_2b

    .line 1515
    .line 1516
    invoke-virtual {v0, v3, v2}, Lׅ/jk;->В(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v2

    .line 1520
    :cond_2b
    new-instance v0, Ljava/util/ArrayList;

    .line 1521
    .line 1522
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 1523
    .line 1524
    .line 1525
    move-result v3

    .line 1526
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 1527
    .line 1528
    .line 1529
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v2

    .line 1533
    :goto_1f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1534
    .line 1535
    .line 1536
    move-result v3

    .line 1537
    if-eqz v3, :cond_2c

    .line 1538
    .line 1539
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v3

    .line 1543
    check-cast v3, Ljava/security/cert/Certificate;

    .line 1544
    .line 1545
    const-string v4, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 1546
    .line 1547
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1548
    .line 1549
    .line 1550
    check-cast v3, Ljava/security/cert/X509Certificate;

    .line 1551
    .line 1552
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1553
    .line 1554
    .line 1555
    goto :goto_1f

    .line 1556
    :cond_2c
    return-object v0

    .line 1557
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
