.class public final synthetic Lׅ/s0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/s0;->B:I

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/s0;->X:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lׅ/s0;->A:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/s0;->B:I

    .line 4
    .line 5
    const v2, 0x7f08021e

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/pl2;

    .line 17
    .line 18
    iget v2, v1, Lׅ/s0;->A:I

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lׅ/pl2;->h(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/PlaylistsExportActivity;

    .line 27
    .line 28
    iget v2, v1, Lׅ/s0;->A:I

    .line 29
    .line 30
    sget v3, Lcom/maxmpz/audioplayer/dialogs/PlaylistsExportActivity;->h:I

    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    new-array v3, v4, [Ljava/lang/Object;

    .line 37
    .line 38
    aput-object v2, v3, v5

    .line 39
    .line 40
    const v2, 0x7f080688

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v5, 0x0

    .line 52
    const/16 v9, 0x3e8

    .line 53
    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x1

    .line 56
    invoke-virtual/range {v4 .. v9}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_1
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 61
    .line 62
    move-object v2, v0

    .line 63
    check-cast v2, Lׅ/t01;

    .line 64
    .line 65
    iget v6, v1, Lׅ/s0;->A:I

    .line 66
    .line 67
    iget-boolean v0, v2, Lׅ/t01;->x:Z

    .line 68
    .line 69
    if-nez v0, :cond_20

    .line 70
    .line 71
    iget v0, v2, Lׅ/t01;->y:I

    .line 72
    .line 73
    if-eq v6, v0, :cond_0

    .line 74
    .line 75
    goto/16 :goto_19

    .line 76
    .line 77
    :cond_0
    const-string v0, "PSPipelineThread"

    .line 78
    .line 79
    sget v7, Lׅ/t01;->K:I

    .line 80
    .line 81
    if-lez v7, :cond_1

    .line 82
    .line 83
    new-array v7, v4, [B

    .line 84
    .line 85
    sget v8, Lׅ/t01;->K:I

    .line 86
    .line 87
    const-wide/16 v9, 0x0

    .line 88
    .line 89
    invoke-static {v8, v9, v10, v7}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->pread_byte(IJ[B)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_2

    .line 94
    .line 95
    aget-byte v7, v7, v5

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    const-string v7, "readCrashTransFileByte !crashTransFileFD"

    .line 99
    .line 100
    invoke-static {v0, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    :cond_2
    const/4 v7, 0x0

    .line 104
    :goto_0
    const/4 v8, 0x0

    .line 105
    if-eqz v7, :cond_6

    .line 106
    .line 107
    sget-boolean v9, Lׅ/t01;->Н:Z

    .line 108
    .line 109
    if-nez v9, :cond_6

    .line 110
    .line 111
    new-instance v9, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    const-string v10, "Previous pipeline start failed, reverting to the safe mode. Transaction byte="

    .line 114
    .line 115
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    invoke-static {v0, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    iget-object v0, v2, Lׅ/t01;->B:Lׅ/ul0;

    .line 129
    .line 130
    invoke-virtual {v0, v5, v8}, Lׅ/ul0;->р(ZLׅ/pz0;)Lׅ/pz0;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    iget-boolean v7, v0, Lׅ/pz0;->х:Z

    .line 135
    .line 136
    if-nez v7, :cond_5

    .line 137
    .line 138
    iget v7, v0, Lׅ/pz0;->B:I

    .line 139
    .line 140
    if-ltz v7, :cond_4

    .line 141
    .line 142
    const/4 v9, 0x6

    .line 143
    if-ge v7, v9, :cond_4

    .line 144
    .line 145
    iget-object v9, v0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 146
    .line 147
    if-nez v9, :cond_3

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_3
    iget-object v9, v0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 151
    .line 152
    invoke-static {v7, v8, v9}, Lׅ/z10;->j(ILjava/lang/String;Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    sget-object v7, Lׅ/z10;->Н:Lׅ/z10;

    .line 156
    .line 157
    invoke-virtual {v7, v5}, Lׅ/m30;->c(Z)V

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_4
    :goto_1
    const-string v7, "PSOutputOptsManager"

    .line 162
    .line 163
    new-instance v9, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    const-string v10, "bad outputOpts="

    .line 166
    .line 167
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-static {v7, v9}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    :cond_5
    :goto_2
    iput-boolean v4, v2, Lׅ/t01;->Х:Z

    .line 181
    .line 182
    iget-object v0, v0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 183
    .line 184
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v2, v3, v0}, Lׅ/t01;->А(ILjava/lang/String;)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_6
    if-eqz v7, :cond_7

    .line 191
    .line 192
    new-instance v9, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v10, "ignoring own in-process transaction byte="

    .line 195
    .line 196
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-static {v0, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 207
    .line 208
    .line 209
    :cond_7
    iput-boolean v5, v2, Lׅ/t01;->Х:Z

    .line 210
    .line 211
    :goto_3
    const/4 v7, 0x3

    .line 212
    move-object v9, v8

    .line 213
    const/4 v0, 0x3

    .line 214
    :goto_4
    add-int/lit8 v10, v0, -0x1

    .line 215
    .line 216
    if-lez v0, :cond_1f

    .line 217
    .line 218
    iget-boolean v0, v2, Lׅ/t01;->x:Z

    .line 219
    .line 220
    if-nez v0, :cond_1e

    .line 221
    .line 222
    iget v0, v2, Lׅ/t01;->y:I

    .line 223
    .line 224
    if-eq v6, v0, :cond_8

    .line 225
    .line 226
    goto/16 :goto_17

    .line 227
    .line 228
    :cond_8
    iget-object v0, v2, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 229
    .line 230
    iget-object v9, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 231
    .line 232
    sput-boolean v4, Lׅ/t01;->Н:Z

    .line 233
    .line 234
    :try_start_0
    new-instance v11, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 235
    .line 236
    iget-object v0, v2, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 237
    .line 238
    iget-object v12, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 239
    .line 240
    iget-object v13, v2, Lׅ/t01;->А:Lׅ/g7;

    .line 241
    .line 242
    iget-object v14, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 243
    .line 244
    invoke-virtual {v9}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 245
    .line 246
    .line 247
    move-result-object v15

    .line 248
    iget-object v0, v2, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 249
    .line 250
    iget-object v3, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 251
    .line 252
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H:Lcom/maxmpz/widget/StateBus;

    .line 253
    .line 254
    sget v18, Lׅ/t01;->K:I

    .line 255
    .line 256
    move-object/from16 v17, v0

    .line 257
    .line 258
    move-object/from16 v16, v3

    .line 259
    .line 260
    invoke-direct/range {v11 .. v18}, Lcom/maxmpz/audioplayer/processing/Pipeline2;-><init>(Landroid/content/Context;Lׅ/g7;Lׅ/ju;Landroid/os/Looper;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Lcom/maxmpz/widget/StateBus;I)V
    :try_end_0
    .catch Lׅ/nz0; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 261
    .line 262
    .line 263
    goto :goto_8

    .line 264
    :catchall_0
    move-exception v0

    .line 265
    goto :goto_5

    .line 266
    :catch_0
    move-exception v0

    .line 267
    goto :goto_6

    .line 268
    :goto_5
    const-string v3, "PSPipelineThread"

    .line 269
    .line 270
    const-string v11, "failed to start pipeline"

    .line 271
    .line 272
    invoke-static {v3, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 273
    .line 274
    .line 275
    goto :goto_7

    .line 276
    :goto_6
    const-string v3, "PSPipelineThread"

    .line 277
    .line 278
    const-string v11, "failed to start output"

    .line 279
    .line 280
    invoke-static {v3, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 281
    .line 282
    .line 283
    :goto_7
    move-object v11, v8

    .line 284
    :goto_8
    iget-object v3, v2, Lׅ/t01;->X:Ljava/lang/Object;

    .line 285
    .line 286
    monitor-enter v3

    .line 287
    :try_start_1
    iget-boolean v0, v2, Lׅ/t01;->x:Z

    .line 288
    .line 289
    if-nez v0, :cond_b

    .line 290
    .line 291
    iget v0, v2, Lׅ/t01;->y:I

    .line 292
    .line 293
    if-eq v6, v0, :cond_9

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_9
    if-eqz v11, :cond_a

    .line 297
    .line 298
    iput-object v11, v2, Lׅ/t01;->у:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 299
    .line 300
    goto :goto_9

    .line 301
    :catchall_1
    move-exception v0

    .line 302
    goto/16 :goto_16

    .line 303
    .line 304
    :cond_a
    :goto_9
    const/4 v0, 0x0

    .line 305
    goto :goto_b

    .line 306
    :cond_b
    :goto_a
    const/4 v0, 0x1

    .line 307
    :goto_b
    monitor-exit v3

    .line 308
    if-eqz v0, :cond_c

    .line 309
    .line 310
    const-string v0, "PSPipelineThread"

    .line 311
    .line 312
    new-instance v2, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    const-string v3, "exit requested (destroy or reload) during pipeline build, runId="

    .line 315
    .line 316
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    const-string v3, " pipeline="

    .line 323
    .line 324
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 335
    .line 336
    .line 337
    if-eqz v11, :cond_21

    .line 338
    .line 339
    invoke-virtual {v11, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->b(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->C()I

    .line 343
    .line 344
    .line 345
    goto/16 :goto_1a

    .line 346
    .line 347
    :cond_c
    if-eqz v11, :cond_e

    .line 348
    .line 349
    const/16 v0, 0xa

    .line 350
    .line 351
    invoke-virtual {v9, v0, v6, v5, v11}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->C()I

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    iget-object v3, v2, Lׅ/t01;->X:Ljava/lang/Object;

    .line 363
    .line 364
    monitor-enter v3

    .line 365
    :try_start_2
    iget-object v9, v2, Lׅ/t01;->у:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 366
    .line 367
    if-ne v9, v11, :cond_d

    .line 368
    .line 369
    iput-object v8, v2, Lׅ/t01;->у:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :catchall_2
    move-exception v0

    .line 373
    goto :goto_d

    .line 374
    :cond_d
    :goto_c
    monitor-exit v3

    .line 375
    goto :goto_e

    .line 376
    :goto_d
    monitor-exit v3

    .line 377
    throw v0

    .line 378
    :cond_e
    const/4 v0, 0x0

    .line 379
    :goto_e
    iget-boolean v3, v2, Lׅ/t01;->x:Z

    .line 380
    .line 381
    if-nez v3, :cond_21

    .line 382
    .line 383
    iget v3, v2, Lׅ/t01;->y:I

    .line 384
    .line 385
    if-eq v6, v3, :cond_f

    .line 386
    .line 387
    goto/16 :goto_1a

    .line 388
    .line 389
    :cond_f
    if-nez v0, :cond_10

    .line 390
    .line 391
    if-nez v11, :cond_17

    .line 392
    .line 393
    :cond_10
    if-eqz v11, :cond_11

    .line 394
    .line 395
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    if-nez v3, :cond_12

    .line 400
    .line 401
    :cond_11
    iget-object v3, v2, Lׅ/t01;->A:Lׅ/pz0;

    .line 402
    .line 403
    if-nez v3, :cond_12

    .line 404
    .line 405
    invoke-virtual {v2}, Lׅ/t01;->В()Lׅ/pz0;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    :cond_12
    iget-boolean v9, v3, Lׅ/pz0;->х:Z

    .line 410
    .line 411
    iget-object v12, v2, Lׅ/t01;->A:Lׅ/pz0;

    .line 412
    .line 413
    if-eqz v12, :cond_13

    .line 414
    .line 415
    iget-object v12, v12, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 416
    .line 417
    if-eqz v12, :cond_13

    .line 418
    .line 419
    iget-object v13, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 420
    .line 421
    iget v13, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 422
    .line 423
    iget v12, v12, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 424
    .line 425
    if-ne v13, v12, :cond_13

    .line 426
    .line 427
    const/4 v12, 0x1

    .line 428
    goto :goto_f

    .line 429
    :cond_13
    const/4 v12, 0x0

    .line 430
    :goto_f
    const/4 v13, -0x2

    .line 431
    if-eq v0, v13, :cond_15

    .line 432
    .line 433
    if-nez v11, :cond_14

    .line 434
    .line 435
    goto :goto_10

    .line 436
    :cond_14
    const/4 v13, 0x0

    .line 437
    goto :goto_11

    .line 438
    :cond_15
    :goto_10
    const/4 v13, 0x1

    .line 439
    :goto_11
    const-string v14, "PSPipelineThread"

    .line 440
    .line 441
    new-instance v15, Ljava/lang/StringBuilder;

    .line 442
    .line 443
    const-string v4, "Pipeline failed, pipelineLoopResult="

    .line 444
    .line 445
    invoke-direct {v15, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    const-string v0, " isSafe="

    .line 452
    .line 453
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    const-string v0, " retryPipelines="

    .line 460
    .line 461
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    const-string v0, " usingTargetOutput="

    .line 468
    .line 469
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    invoke-static {v14, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    if-eqz v9, :cond_18

    .line 483
    .line 484
    if-eqz v13, :cond_16

    .line 485
    .line 486
    goto :goto_12

    .line 487
    :cond_16
    invoke-virtual {v2, v7, v8}, Lׅ/t01;->А(ILjava/lang/String;)V

    .line 488
    .line 489
    .line 490
    :cond_17
    move-object v9, v11

    .line 491
    goto/16 :goto_18

    .line 492
    .line 493
    :cond_18
    :goto_12
    iget-object v0, v2, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 494
    .line 495
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 496
    .line 497
    const v4, 0x7f0d0683

    .line 498
    .line 499
    .line 500
    invoke-interface {v0, v4, v5, v5, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 501
    .line 502
    .line 503
    if-eqz v13, :cond_1a

    .line 504
    .line 505
    const/4 v4, 0x1

    .line 506
    iput v4, v2, Lׅ/t01;->х:I

    .line 507
    .line 508
    const-string v0, "PSPipelineThread"

    .line 509
    .line 510
    const-string v9, "failed pipeline loop, trying safe output"

    .line 511
    .line 512
    invoke-static {v0, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 513
    .line 514
    .line 515
    iget-object v0, v2, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 516
    .line 517
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 518
    .line 519
    iget v9, v3, Lׅ/pz0;->B:I

    .line 520
    .line 521
    iget-object v3, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 522
    .line 523
    iget-object v3, v3, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 524
    .line 525
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 526
    .line 527
    .line 528
    if-ne v9, v7, :cond_1b

    .line 529
    .line 530
    const-string v9, "com.maxmpz.audioplayer/output.usbx"

    .line 531
    .line 532
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    if-nez v3, :cond_19

    .line 537
    .line 538
    goto :goto_13

    .line 539
    :cond_19
    iget-object v3, v0, Lׅ/z01;->у:Lׅ/v8;

    .line 540
    .line 541
    new-instance v9, Lׅ/f50;

    .line 542
    .line 543
    const/16 v14, 0x17

    .line 544
    .line 545
    invoke-direct {v9, v14, v0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v3, v9}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 549
    .line 550
    .line 551
    goto :goto_13

    .line 552
    :cond_1a
    const/4 v3, 0x2

    .line 553
    const/4 v4, 0x1

    .line 554
    iput v3, v2, Lׅ/t01;->х:I

    .line 555
    .line 556
    const-string v0, "PSPipelineThread"

    .line 557
    .line 558
    const-string v3, "failed pipeline loop, trying safe opts"

    .line 559
    .line 560
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 561
    .line 562
    .line 563
    :cond_1b
    :goto_13
    if-eqz v12, :cond_1d

    .line 564
    .line 565
    if-eqz v13, :cond_1c

    .line 566
    .line 567
    goto :goto_14

    .line 568
    :cond_1c
    const/4 v3, 0x1

    .line 569
    goto :goto_15

    .line 570
    :cond_1d
    :goto_14
    const/4 v3, 0x2

    .line 571
    :goto_15
    invoke-virtual {v2, v3, v8}, Lׅ/t01;->А(ILjava/lang/String;)V

    .line 572
    .line 573
    .line 574
    move v0, v10

    .line 575
    move-object v9, v11

    .line 576
    const/4 v3, 0x2

    .line 577
    goto/16 :goto_4

    .line 578
    .line 579
    :goto_16
    monitor-exit v3

    .line 580
    throw v0

    .line 581
    :cond_1e
    :goto_17
    const-string v0, "PSPipelineThread"

    .line 582
    .line 583
    new-instance v2, Ljava/lang/StringBuilder;

    .line 584
    .line 585
    const-string v3, "exit requested (destroy or reload) before pipeline attempt, exiting runId="

    .line 586
    .line 587
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 591
    .line 592
    .line 593
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 598
    .line 599
    .line 600
    goto :goto_1a

    .line 601
    :cond_1f
    :goto_18
    if-nez v9, :cond_21

    .line 602
    .line 603
    iget-object v0, v2, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 604
    .line 605
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 606
    .line 607
    const/16 v2, 0x20

    .line 608
    .line 609
    invoke-virtual {v0, v2, v6, v5, v9}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 614
    .line 615
    .line 616
    goto :goto_1a

    .line 617
    :cond_20
    :goto_19
    const-string v0, "PSPipelineThread"

    .line 618
    .line 619
    new-instance v2, Ljava/lang/StringBuilder;

    .line 620
    .line 621
    const-string v3, "exit requested (destroy or reload) before build, exiting runId="

    .line 622
    .line 623
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 627
    .line 628
    .line 629
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 634
    .line 635
    .line 636
    :cond_21
    :goto_1a
    return-void

    .line 637
    :pswitch_2
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 638
    .line 639
    check-cast v0, Landroid/content/Context;

    .line 640
    .line 641
    iget v2, v1, Lׅ/s0;->A:I

    .line 642
    .line 643
    invoke-static {v0, v2}, Lׅ/i01;->В(Landroid/content/Context;I)V

    .line 644
    .line 645
    .line 646
    return-void

    .line 647
    :pswitch_3
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 648
    .line 649
    check-cast v0, Lׅ/xj2;

    .line 650
    .line 651
    iget v3, v1, Lׅ/s0;->A:I

    .line 652
    .line 653
    iget-object v0, v0, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 654
    .line 655
    move-object v7, v0

    .line 656
    check-cast v7, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

    .line 657
    .line 658
    iput-boolean v5, v7, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->n:Z

    .line 659
    .line 660
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 661
    .line 662
    .line 663
    move-result-object v0

    .line 664
    const v4, 0x7f0d0034

    .line 665
    .line 666
    .line 667
    invoke-static {v0, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 668
    .line 669
    .line 670
    move-result-object v6

    .line 671
    if-nez v3, :cond_22

    .line 672
    .line 673
    const/4 v10, 0x0

    .line 674
    const/4 v11, 0x0

    .line 675
    const v8, 0x7f0d00df

    .line 676
    .line 677
    .line 678
    const/4 v9, 0x0

    .line 679
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    :cond_22
    iget-boolean v0, v7, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->r:Z

    .line 683
    .line 684
    if-eqz v0, :cond_23

    .line 685
    .line 686
    const/4 v10, 0x0

    .line 687
    const-string v11, "editTags"

    .line 688
    .line 689
    const v8, 0x7f0d00cd

    .line 690
    .line 691
    .line 692
    const/4 v9, 0x0

    .line 693
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    :cond_23
    invoke-virtual {v7}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 697
    .line 698
    .line 699
    move-result v0

    .line 700
    if-eqz v0, :cond_24

    .line 701
    .line 702
    goto :goto_1c

    .line 703
    :cond_24
    if-nez v3, :cond_25

    .line 704
    .line 705
    iput-boolean v5, v7, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 706
    .line 707
    const/4 v0, -0x1

    .line 708
    invoke-virtual {v7, v0}, Landroid/app/Activity;->setResult(I)V

    .line 709
    .line 710
    .line 711
    invoke-static {v7}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->С(I)V

    .line 716
    .line 717
    .line 718
    goto :goto_1c

    .line 719
    :cond_25
    const-string v0, "EditTagActivity"

    .line 720
    .line 721
    new-instance v2, Ljava/lang/StringBuilder;

    .line 722
    .line 723
    const-string v4, "failed to write tag to "

    .line 724
    .line 725
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 726
    .line 727
    .line 728
    iget-object v4, v7, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 729
    .line 730
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 731
    .line 732
    .line 733
    const-string v4, " type="

    .line 734
    .line 735
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 736
    .line 737
    .line 738
    iget v4, v7, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 739
    .line 740
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 741
    .line 742
    .line 743
    const-string v4, " result="

    .line 744
    .line 745
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 746
    .line 747
    .line 748
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 749
    .line 750
    .line 751
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v2

    .line 755
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 756
    .line 757
    .line 758
    invoke-static {v7}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 763
    .line 764
    .line 765
    const v0, 0x7f0d0234

    .line 766
    .line 767
    .line 768
    invoke-virtual {v7, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 769
    .line 770
    .line 771
    move-result-object v0

    .line 772
    iget-boolean v2, v7, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 773
    .line 774
    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 775
    .line 776
    .line 777
    const/4 v2, 0x2

    .line 778
    if-ne v3, v2, :cond_26

    .line 779
    .line 780
    const v0, 0x7f08023f

    .line 781
    .line 782
    .line 783
    goto :goto_1b

    .line 784
    :cond_26
    const v0, 0x7f080240

    .line 785
    .line 786
    .line 787
    :goto_1b
    invoke-virtual {v7, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object v0

    .line 791
    invoke-virtual {v7, v0}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->p(Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    :goto_1c
    return-void

    .line 795
    :pswitch_4
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 796
    .line 797
    check-cast v0, Lׅ/ma;

    .line 798
    .line 799
    iget v3, v1, Lׅ/s0;->A:I

    .line 800
    .line 801
    iget-boolean v4, v0, Lׅ/na;->B:Z

    .line 802
    .line 803
    if-nez v4, :cond_27

    .line 804
    .line 805
    iget-object v4, v0, Lׅ/ma;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 806
    .line 807
    if-eqz v4, :cond_27

    .line 808
    .line 809
    iget-object v6, v0, Lׅ/na;->В:Landroid/content/Context;

    .line 810
    .line 811
    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 812
    .line 813
    .line 814
    move-result-object v2

    .line 815
    iget-object v0, v0, Lׅ/na;->В:Landroid/content/Context;

    .line 816
    .line 817
    const v6, 0x7f080345

    .line 818
    .line 819
    .line 820
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 825
    .line 826
    .line 827
    move-result-object v3

    .line 828
    invoke-static {v3, v0}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    const/16 v3, 0x7d0

    .line 833
    .line 834
    invoke-virtual {v4, v5, v2, v0, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 835
    .line 836
    .line 837
    :cond_27
    return-void

    .line 838
    :pswitch_5
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 839
    .line 840
    check-cast v0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 841
    .line 842
    iget v2, v1, Lׅ/s0;->A:I

    .line 843
    .line 844
    sget-object v3, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->N:[Ljava/lang/String;

    .line 845
    .line 846
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->C1(I)V

    .line 847
    .line 848
    .line 849
    return-void

    .line 850
    :pswitch_6
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 851
    .line 852
    check-cast v0, Lׅ/u0;

    .line 853
    .line 854
    iget v2, v1, Lׅ/s0;->A:I

    .line 855
    .line 856
    iget-object v0, v0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 857
    .line 858
    check-cast v0, Lׅ/v0;

    .line 859
    .line 860
    iget-object v0, v0, Lׅ/v0;->A:Lׅ/zo1;

    .line 861
    .line 862
    invoke-virtual {v0, v2}, Lׅ/zo1;->c0(I)V

    .line 863
    .line 864
    .line 865
    return-void

    .line 866
    :pswitch_7
    iget-object v0, v1, Lׅ/s0;->X:Ljava/lang/Object;

    .line 867
    .line 868
    check-cast v0, Lׅ/v0;

    .line 869
    .line 870
    iget v2, v1, Lׅ/s0;->A:I

    .line 871
    .line 872
    iget-object v0, v0, Lׅ/v0;->A:Lׅ/zo1;

    .line 873
    .line 874
    invoke-virtual {v0, v2}, Lׅ/zo1;->c0(I)V

    .line 875
    .line 876
    .line 877
    return-void

    .line 878
    nop

    .line 879
    :pswitch_data_0
    .packed-switch 0x0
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
