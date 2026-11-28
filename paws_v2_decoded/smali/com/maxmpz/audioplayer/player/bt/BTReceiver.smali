.class public final Lcom/maxmpz/audioplayer/player/bt/BTReceiver;
.super Landroid/content/BroadcastReceiver;
.source "_"


# static fields
.field public static A:Landroid/bluetooth/BluetoothDevice;

.field public static volatile B:Lׅ/mz0;

.field public static А:J

.field public static В:Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 17

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    invoke-virtual {v2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_10

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const v4, -0x6874ac1f

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x1

    .line 22
    const/4 v7, 0x0

    .line 23
    const/16 v8, 0x1a

    .line 24
    .line 25
    if-eq v3, v4, :cond_9

    .line 26
    .line 27
    const v4, -0x32fde36c

    .line 28
    .line 29
    .line 30
    const/4 v9, -0x1

    .line 31
    if-eq v3, v4, :cond_7

    .line 32
    .line 33
    const v4, 0x4a286686    # 2759073.5f

    .line 34
    .line 35
    .line 36
    if-eq v3, v4, :cond_1

    .line 37
    .line 38
    goto/16 :goto_10

    .line 39
    .line 40
    :cond_1
    const-string v3, "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED"

    .line 41
    .line 42
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1c

    .line 47
    .line 48
    :try_start_0
    const-string v0, "android.bluetooth.profile.extra.STATE"

    .line 49
    .line 50
    invoke-virtual {v2, v0, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const-string v3, "android.bluetooth.profile.extra.PREVIOUS_STATE"

    .line 55
    .line 56
    invoke-virtual {v2, v3, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    if-lt v4, v8, :cond_2

    .line 63
    .line 64
    const-string v9, "android.bluetooth.device.extra.DEVICE"

    .line 65
    .line 66
    invoke-virtual {v2, v9}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Landroid/bluetooth/BluetoothDevice;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catch_0
    move-exception v0

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    move-object v2, v7

    .line 76
    :goto_0
    const/4 v9, 0x2

    .line 77
    if-ne v0, v9, :cond_3

    .line 78
    .line 79
    const/4 v9, 0x4

    .line 80
    if-eq v3, v9, :cond_3

    .line 81
    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    move-result-wide v9

    .line 86
    sput-wide v9, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->А:J

    .line 87
    .line 88
    if-lt v4, v8, :cond_5

    .line 89
    .line 90
    if-eqz v2, :cond_5

    .line 91
    .line 92
    sget-object v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 93
    .line 94
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_5

    .line 99
    .line 100
    sget-object v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->В:Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 101
    .line 102
    invoke-static {v1, v2, v0}, Lׅ/fk1;->h(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;)Lׅ/mz0;

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    if-nez v0, :cond_1c

    .line 107
    .line 108
    if-eq v3, v6, :cond_1c

    .line 109
    .line 110
    if-lt v4, v8, :cond_4

    .line 111
    .line 112
    if-eqz v2, :cond_4

    .line 113
    .line 114
    sget-object v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 115
    .line 116
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    invoke-static {v1, v7, v7}, Lׅ/fk1;->h(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;)Lׅ/mz0;

    .line 123
    .line 124
    .line 125
    :cond_4
    const/4 v5, 0x1

    .line 126
    :cond_5
    :goto_1
    const-string v4, "BTReceiver"
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    .line 128
    if-eqz v2, :cond_6

    .line 129
    .line 130
    :try_start_1
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    :catchall_0
    :cond_6
    const/4 v6, 0x0

    .line 135
    move v2, v5

    .line 136
    move-object v5, v7

    .line 137
    const/4 v7, 0x0

    .line 138
    const/4 v3, 0x2

    .line 139
    :try_start_2
    invoke-static/range {v1 .. v7}, Lׅ/ra0;->р(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ZZ)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 140
    .line 141
    .line 142
    goto/16 :goto_10

    .line 143
    .line 144
    :goto_2
    const-string v1, "BTReceiver"

    .line 145
    .line 146
    const-string v2, ""

    .line 147
    .line 148
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 149
    .line 150
    .line 151
    goto/16 :goto_10

    .line 152
    .line 153
    :cond_7
    const-string v3, "android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED"

    .line 154
    .line 155
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-nez v0, :cond_8

    .line 160
    .line 161
    goto/16 :goto_10

    .line 162
    .line 163
    :cond_8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 164
    .line 165
    if-lt v0, v8, :cond_1c

    .line 166
    .line 167
    :try_start_3
    const-string v3, "android.bluetooth.profile.extra.STATE"

    .line 168
    .line 169
    invoke-virtual {v2, v3, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    const/16 v4, 0xa

    .line 174
    .line 175
    if-ne v3, v4, :cond_1c

    .line 176
    .line 177
    const-string v3, "android.bluetooth.device.extra.DEVICE"

    .line 178
    .line 179
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Landroid/bluetooth/BluetoothDevice;

    .line 184
    .line 185
    if-eqz v2, :cond_1c

    .line 186
    .line 187
    if-lt v0, v8, :cond_1c

    .line 188
    .line 189
    sget-object v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 190
    .line 191
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_1c

    .line 196
    .line 197
    sget-object v0, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->В:Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 198
    .line 199
    invoke-static {v1, v2, v0}, Lׅ/fk1;->h(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;)Lׅ/mz0;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 200
    .line 201
    .line 202
    goto/16 :goto_10

    .line 203
    .line 204
    :catch_1
    move-exception v0

    .line 205
    const-string v1, "BTReceiver"

    .line 206
    .line 207
    const-string v2, ""

    .line 208
    .line 209
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 210
    .line 211
    .line 212
    goto/16 :goto_10

    .line 213
    .line 214
    :cond_9
    const-string v3, "android.bluetooth.a2dp.profile.action.CODEC_CONFIG_CHANGED"

    .line 215
    .line 216
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-nez v0, :cond_a

    .line 221
    .line 222
    goto/16 :goto_10

    .line 223
    .line 224
    :cond_a
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 225
    .line 226
    if-lt v0, v8, :cond_1c

    .line 227
    .line 228
    :try_start_4
    const-string v0, "android.bluetooth.device.extra.DEVICE"

    .line 229
    .line 230
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Landroid/bluetooth/BluetoothDevice;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 235
    .line 236
    move-object v3, v0

    .line 237
    goto :goto_3

    .line 238
    :catchall_1
    move-exception v0

    .line 239
    const-string v3, "BTReceiver"

    .line 240
    .line 241
    const-string v4, ""

    .line 242
    .line 243
    invoke-static {v3, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 244
    .line 245
    .line 246
    move-object v3, v7

    .line 247
    :goto_3
    :try_start_5
    const-string v0, "android.bluetooth.codec.extra.CODEC_STATUS"

    .line 248
    .line 249
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    if-nez v0, :cond_b

    .line 254
    .line 255
    const-string v0, "android.bluetooth.extra.CODEC_STATUS"

    .line 256
    .line 257
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    goto :goto_4

    .line 262
    :catchall_2
    move-exception v0

    .line 263
    goto :goto_5

    .line 264
    :cond_b
    :goto_4
    invoke-static {v0}, Lׅ/s11;->А(Ljava/lang/Object;)Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 265
    .line 266
    .line 267
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 268
    goto :goto_6

    .line 269
    :goto_5
    const-string v2, "BTReceiver"

    .line 270
    .line 271
    const-string v4, ""

    .line 272
    .line 273
    invoke-static {v2, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 274
    .line 275
    .line 276
    move-object v0, v7

    .line 277
    :goto_6
    sget-object v2, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->В:Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 278
    .line 279
    if-eqz v0, :cond_c

    .line 280
    .line 281
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    if-nez v4, :cond_c

    .line 286
    .line 287
    const/4 v4, 0x1

    .line 288
    goto :goto_7

    .line 289
    :cond_c
    const/4 v4, 0x0

    .line 290
    :goto_7
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 291
    .line 292
    if-lt v9, v8, :cond_d

    .line 293
    .line 294
    if-eqz v3, :cond_d

    .line 295
    .line 296
    sget-object v8, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 297
    .line 298
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    if-nez v8, :cond_d

    .line 303
    .line 304
    const/4 v8, 0x1

    .line 305
    goto :goto_8

    .line 306
    :cond_d
    const/4 v8, 0x0

    .line 307
    :goto_8
    if-eqz v0, :cond_1c

    .line 308
    .line 309
    if-nez v4, :cond_e

    .line 310
    .line 311
    if-eqz v8, :cond_1c

    .line 312
    .line 313
    :cond_e
    invoke-static {v1, v3, v0}, Lׅ/fk1;->h(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;)Lׅ/mz0;

    .line 314
    .line 315
    .line 316
    move-result-object v8

    .line 317
    sget-object v9, Lׅ/kx;->B:Lׅ/kx;

    .line 318
    .line 319
    if-eqz v3, :cond_f

    .line 320
    .line 321
    :try_start_6
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 325
    goto :goto_9

    .line 326
    :catchall_3
    :cond_f
    move-object v3, v7

    .line 327
    :goto_9
    monitor-enter v9

    .line 328
    :try_start_7
    sget-object v10, Lׅ/kx;->A:Lׅ/qb;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 329
    .line 330
    if-nez v10, :cond_10

    .line 331
    .line 332
    monitor-exit v9

    .line 333
    goto/16 :goto_e

    .line 334
    .line 335
    :cond_10
    :try_start_8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 336
    .line 337
    .line 338
    move-result-wide v11

    .line 339
    iget-wide v13, v10, Lׅ/qb;->х:J

    .line 340
    .line 341
    sub-long/2addr v11, v13

    .line 342
    const-wide/16 v13, 0x1388

    .line 343
    .line 344
    cmp-long v15, v11, v13

    .line 345
    .line 346
    if-lez v15, :cond_11

    .line 347
    .line 348
    const/4 v11, 0x1

    .line 349
    goto :goto_a

    .line 350
    :cond_11
    const/4 v11, 0x0

    .line 351
    :goto_a
    if-eqz v11, :cond_13

    .line 352
    .line 353
    sget-object v3, Lׅ/kx;->A:Lׅ/qb;

    .line 354
    .line 355
    if-ne v3, v10, :cond_12

    .line 356
    .line 357
    sput-object v7, Lׅ/kx;->A:Lׅ/qb;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 358
    .line 359
    goto :goto_b

    .line 360
    :catchall_4
    move-exception v0

    .line 361
    goto/16 :goto_f

    .line 362
    .line 363
    :cond_12
    :goto_b
    monitor-exit v9

    .line 364
    goto :goto_e

    .line 365
    :cond_13
    :try_start_9
    iget-boolean v7, v10, Lׅ/qb;->Х:Z

    .line 366
    .line 367
    if-eqz v7, :cond_1a

    .line 368
    .line 369
    iget-boolean v7, v10, Lׅ/qb;->X:Z

    .line 370
    .line 371
    if-eqz v7, :cond_14

    .line 372
    .line 373
    goto :goto_d

    .line 374
    :cond_14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 375
    .line 376
    .line 377
    move-result-wide v11

    .line 378
    iget-wide v13, v10, Lׅ/qb;->х:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 379
    .line 380
    sub-long/2addr v11, v13

    .line 381
    const-wide/16 v13, 0xbb8

    .line 382
    .line 383
    cmp-long v7, v11, v13

    .line 384
    .line 385
    if-lez v7, :cond_15

    .line 386
    .line 387
    monitor-exit v9

    .line 388
    goto :goto_e

    .line 389
    :cond_15
    :try_start_a
    iget v7, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 390
    .line 391
    iget v11, v10, Lׅ/qb;->B:I

    .line 392
    .line 393
    if-ne v7, v11, :cond_19

    .line 394
    .line 395
    iget v7, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 396
    .line 397
    iget v11, v10, Lׅ/qb;->А:I

    .line 398
    .line 399
    and-int/2addr v7, v11

    .line 400
    if-eqz v7, :cond_19

    .line 401
    .line 402
    iget v7, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 403
    .line 404
    iget v11, v10, Lׅ/qb;->A:I

    .line 405
    .line 406
    if-eq v7, v11, :cond_16

    .line 407
    .line 408
    goto :goto_c

    .line 409
    :cond_16
    iget-object v7, v10, Lׅ/qb;->В:Ljava/lang/String;

    .line 410
    .line 411
    if-eqz v7, :cond_18

    .line 412
    .line 413
    if-eqz v3, :cond_17

    .line 414
    .line 415
    invoke-static {v3, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 416
    .line 417
    .line 418
    move-result v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 419
    if-nez v3, :cond_18

    .line 420
    .line 421
    :cond_17
    monitor-exit v9

    .line 422
    goto :goto_e

    .line 423
    :cond_18
    :try_start_b
    iput-boolean v6, v10, Lׅ/qb;->X:Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 424
    .line 425
    monitor-exit v9

    .line 426
    const/4 v5, 0x1

    .line 427
    goto :goto_e

    .line 428
    :cond_19
    :goto_c
    monitor-exit v9

    .line 429
    goto :goto_e

    .line 430
    :cond_1a
    :goto_d
    monitor-exit v9

    .line 431
    :goto_e
    if-eqz v4, :cond_1c

    .line 432
    .line 433
    if-nez v5, :cond_1c

    .line 434
    .line 435
    if-eqz v8, :cond_1c

    .line 436
    .line 437
    if-eqz v2, :cond_1b

    .line 438
    .line 439
    iget v3, v2, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 440
    .line 441
    iget v4, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 442
    .line 443
    if-ne v3, v4, :cond_1b

    .line 444
    .line 445
    iget v2, v2, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 446
    .line 447
    iget v0, v0, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 448
    .line 449
    if-eq v2, v0, :cond_1c

    .line 450
    .line 451
    :cond_1b
    iget v15, v8, Lׅ/mz0;->Х:I

    .line 452
    .line 453
    iget v0, v8, Lׅ/mz0;->x:I

    .line 454
    .line 455
    new-instance v9, Lׅ/lz0;

    .line 456
    .line 457
    const-string v10, "BTReceiver codec change"

    .line 458
    .line 459
    const/4 v13, 0x0

    .line 460
    const/4 v14, 0x0

    .line 461
    const/4 v11, 0x0

    .line 462
    const/4 v12, 0x2

    .line 463
    move/from16 v16, v0

    .line 464
    .line 465
    invoke-direct/range {v9 .. v16}, Lׅ/lz0;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZII)V

    .line 466
    .line 467
    .line 468
    const v0, 0x7f0d0034

    .line 469
    .line 470
    .line 471
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 472
    .line 473
    .line 474
    move-result-object v7

    .line 475
    sget-object v0, Lׅ/p20;->w0:Lׅ/mt1;

    .line 476
    .line 477
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 478
    .line 479
    xor-int/2addr v0, v6

    .line 480
    or-int/lit16 v10, v0, 0x1000

    .line 481
    .line 482
    const/4 v11, 0x0

    .line 483
    move-object v12, v9

    .line 484
    const v9, 0x7f0d00d2

    .line 485
    .line 486
    .line 487
    move-object/from16 v8, p0

    .line 488
    .line 489
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    goto :goto_10

    .line 493
    :goto_f
    :try_start_c
    monitor-exit v9
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 494
    throw v0

    .line 495
    :cond_1c
    :goto_10
    return-void
.end method
