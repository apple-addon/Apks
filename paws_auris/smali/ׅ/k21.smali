.class public final Lׅ/k21;
.super Lׅ/ou;
.source "_"


# virtual methods
.method public final B(Landroid/os/Message;Lcom/auris/audioplayer/player/PlayerServiceCore;)V
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget v2, v0, Landroid/os/Message;->what:I

    .line 6
    .line 7
    const/high16 v3, 0x50000

    .line 8
    .line 9
    const/high16 v4, 0x40000

    .line 10
    .line 11
    const/16 v5, 0xf

    .line 12
    .line 13
    const/4 v6, -0x1

    .line 14
    const/4 v7, 0x2

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x1

    .line 17
    const/4 v10, 0x0

    .line 18
    packed-switch v2, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    :pswitch_0
    goto/16 :goto_1e

    .line 22
    .line 23
    :pswitch_1
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->С()V

    .line 24
    .line 25
    .line 26
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 27
    .line 28
    iput-boolean v10, v0, Lׅ/v11;->K:Z

    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_2
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 32
    .line 33
    iget-boolean v1, v0, Lׅ/f11;->Н:Z

    .line 34
    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    sget-boolean v1, Lׅ/f11;->H:Z

    .line 38
    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-void

    .line 43
    :cond_1
    :goto_0
    iget-object v0, v0, Lׅ/f11;->x:Lׅ/ky0;

    .line 44
    .line 45
    invoke-interface {v0}, Lׅ/ky0;->B()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_3
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    instance-of v2, v0, Landroid/support/v4/media/MediaMetadataCompat;

    .line 57
    .line 58
    if-eqz v2, :cond_61

    .line 59
    .line 60
    :cond_2
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 61
    .line 62
    check-cast v0, Landroid/support/v4/media/MediaMetadataCompat;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 69
    .line 70
    invoke-virtual {v1}, Lׅ/p21;->Х()Lׅ/z22;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v4, v2, Lׅ/p11;->X:Lׅ/ft0;

    .line 75
    .line 76
    if-nez v4, :cond_3

    .line 77
    .line 78
    goto/16 :goto_1e

    .line 79
    .line 80
    :cond_3
    :try_start_0
    invoke-virtual {v4, v0}, Lׅ/ft0;->F(Landroid/support/v4/media/MediaMetadataCompat;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    const-string v4, "PSMediaSessionHelper"

    .line 86
    .line 87
    const-string v5, ""

    .line 88
    .line 89
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 90
    .line 91
    .line 92
    :goto_1
    invoke-virtual {v2, v3, v1, v9, v10}, Lׅ/p11;->Х(ILׅ/z22;ZZ)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_1e

    .line 96
    .line 97
    :pswitch_4
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 98
    .line 99
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 100
    .line 101
    invoke-virtual {v1, v0}, Lׅ/v11;->x(I)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_5
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 106
    .line 107
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 108
    .line 109
    invoke-virtual {v1, v8, v4, v0}, Lׅ/p21;->B(Lׅ/r21;II)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_6
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 114
    .line 115
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 116
    .line 117
    invoke-virtual {v1, v0}, Lׅ/p21;->C(I)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_7
    invoke-virtual {v1, v10}, Lcom/auris/audioplayer/player/PlayerServiceCore;->y(Z)V

    .line 122
    .line 123
    .line 124
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 125
    .line 126
    invoke-virtual {v0, v9, v10}, Lׅ/wv;->x(ZZ)V

    .line 127
    .line 128
    .line 129
    const-string v0, "PlayerServiceCore"

    .line 130
    .line 131
    const-string v1, "UNDUCK"

    .line 132
    .line 133
    const-string v2, "afterFocus"

    .line 134
    .line 135
    invoke-static {v9, v0, v1, v2}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :pswitch_8
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->b:Lׅ/g11;

    .line 140
    .line 141
    invoke-virtual {v0, v8}, Lׅ/g11;->В(Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :pswitch_9
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 146
    .line 147
    iget v1, v0, Lׅ/p21;->H:I

    .line 148
    .line 149
    iput v10, v0, Lׅ/p21;->H:I

    .line 150
    .line 151
    iget-object v2, v0, Lׅ/p21;->у:Lׅ/r21;

    .line 152
    .line 153
    if-eqz v2, :cond_61

    .line 154
    .line 155
    iget-object v3, v0, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 156
    .line 157
    invoke-virtual {v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v2, v1, v10}, Lׅ/p21;->B(Lׅ/r21;II)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :pswitch_a
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 165
    .line 166
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 167
    .line 168
    if-ne v0, v9, :cond_4

    .line 169
    .line 170
    const/4 v0, 0x1

    .line 171
    goto :goto_2

    .line 172
    :cond_4
    const/4 v0, 0x0

    .line 173
    :goto_2
    iput-boolean v0, v1, Lׅ/an;->А:Z

    .line 174
    .line 175
    iput v10, v1, Lׅ/an;->B:I

    .line 176
    .line 177
    iget-object v2, v1, Lׅ/an;->х:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v2, Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 180
    .line 181
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-ne v2, v9, :cond_6

    .line 186
    .line 187
    iput-boolean v9, v1, Lׅ/an;->A:Z

    .line 188
    .line 189
    if-eqz v0, :cond_5

    .line 190
    .line 191
    goto/16 :goto_1e

    .line 192
    .line 193
    :cond_5
    iget-object v0, v1, Lׅ/an;->х:Ljava/lang/Object;

    .line 194
    .line 195
    move-object v1, v0

    .line 196
    check-cast v1, Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 197
    .line 198
    const/4 v6, 0x0

    .line 199
    const-string v4, "handleOnSleepTimer"

    .line 200
    .line 201
    const/4 v2, 0x2

    .line 202
    const/4 v3, 0x0

    .line 203
    const/4 v5, 0x1

    .line 204
    invoke-virtual/range {v1 .. v6}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_6
    iput-boolean v10, v1, Lׅ/an;->A:Z

    .line 209
    .line 210
    iget-object v0, v1, Lׅ/an;->X:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast v0, Lcom/auris/widget/StateBus;

    .line 213
    .line 214
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    const v1, 0x7f0d009c

    .line 219
    .line 220
    .line 221
    invoke-interface {v0, v1, v10, v10, v8}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :pswitch_b
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 226
    .line 227
    const-string v1, "PSAudioFocusHelper"

    .line 228
    .line 229
    iget-object v2, v0, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 230
    .line 231
    invoke-virtual {v0}, Lׅ/c11;->А()Z

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    if-eqz v3, :cond_7

    .line 236
    .line 237
    goto/16 :goto_1e

    .line 238
    .line 239
    :cond_7
    iget-boolean v3, v0, Lׅ/c11;->X:Z

    .line 240
    .line 241
    iget-boolean v4, v0, Lׅ/c11;->y:Z

    .line 242
    .line 243
    iget-object v5, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 244
    .line 245
    invoke-virtual {v5, v9, v9}, Lׅ/wv;->x(ZZ)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    if-eq v5, v9, :cond_a

    .line 253
    .line 254
    if-eqz v3, :cond_8

    .line 255
    .line 256
    sget-object v6, Lׅ/b40;->w0:Lׅ/xu1;

    .line 257
    .line 258
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 259
    .line 260
    if-nez v6, :cond_9

    .line 261
    .line 262
    :cond_8
    if-eqz v4, :cond_a

    .line 263
    .line 264
    sget-object v6, Lׅ/b40;->h0:Lׅ/xu1;

    .line 265
    .line 266
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 267
    .line 268
    if-eqz v6, :cond_a

    .line 269
    .line 270
    sget-object v6, Lׅ/b40;->z2:Lׅ/xu1;

    .line 271
    .line 272
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 273
    .line 274
    if-eqz v6, :cond_a

    .line 275
    .line 276
    :cond_9
    const-string v3, "RESUME"

    .line 277
    .line 278
    const-string v4, "after call or audio focus"

    .line 279
    .line 280
    invoke-static {v9, v1, v3, v4}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    const-string v1, "handleResumeAfterPhoneOrFocus"

    .line 284
    .line 285
    invoke-virtual {v2, v9, v10, v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->с(ZZLjava/lang/String;)Z

    .line 286
    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_a
    const-string v2, "IGNORE"

    .line 290
    .line 291
    sget-object v6, Lׅ/b40;->w0:Lׅ/xu1;

    .line 292
    .line 293
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 294
    .line 295
    sget-object v7, Lׅ/b40;->h0:Lׅ/xu1;

    .line 296
    .line 297
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 298
    .line 299
    sget-object v8, Lׅ/b40;->z2:Lׅ/xu1;

    .line 300
    .line 301
    iget-boolean v8, v8, Lׅ/ih;->А:Z

    .line 302
    .line 303
    new-instance v11, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    const-string v12, "after call or audio focus playState="

    .line 306
    .line 307
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const-string v5, " wasPausedByPhone="

    .line 314
    .line 315
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    const-string v3, " wasPausedByFocusChange="

    .line 322
    .line 323
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    const-string v3, "  resume_after_call="

    .line 330
    .line 331
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    const-string v3, " af_short="

    .line 338
    .line 339
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    const-string v3, " resume_on_focus="

    .line 346
    .line 347
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-static {v9, v1, v2, v3}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    :goto_3
    iput-boolean v10, v0, Lׅ/c11;->X:Z

    .line 361
    .line 362
    iput-boolean v10, v0, Lׅ/c11;->y:Z

    .line 363
    .line 364
    return-void

    .line 365
    :pswitch_c
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 366
    .line 367
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 368
    .line 369
    const-string v2, "PSAudioFocusHelper"

    .line 370
    .line 371
    iget-object v3, v1, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 372
    .line 373
    iget-boolean v4, v1, Lׅ/c11;->х:Z

    .line 374
    .line 375
    if-eqz v4, :cond_b

    .line 376
    .line 377
    goto/16 :goto_1e

    .line 378
    .line 379
    :cond_b
    iget-object v4, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 380
    .line 381
    const/16 v5, 0x1c

    .line 382
    .line 383
    invoke-virtual {v4, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 384
    .line 385
    .line 386
    if-eqz v0, :cond_e

    .line 387
    .line 388
    if-eq v0, v9, :cond_c

    .line 389
    .line 390
    if-eq v0, v7, :cond_c

    .line 391
    .line 392
    goto/16 :goto_1e

    .line 393
    .line 394
    :cond_c
    iget-object v0, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 395
    .line 396
    const/16 v4, 0x14

    .line 397
    .line 398
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 399
    .line 400
    .line 401
    iput-boolean v9, v1, Lׅ/c11;->x:Z

    .line 402
    .line 403
    const-string v0, "call ring/offhook"

    .line 404
    .line 405
    const-string v4, ""

    .line 406
    .line 407
    invoke-static {v9, v2, v0, v4}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    if-ne v0, v9, :cond_d

    .line 415
    .line 416
    invoke-virtual {v1}, Lׅ/c11;->х()V

    .line 417
    .line 418
    .line 419
    return-void

    .line 420
    :cond_d
    iget-boolean v0, v1, Lׅ/c11;->y:Z

    .line 421
    .line 422
    if-eqz v0, :cond_61

    .line 423
    .line 424
    iput-boolean v10, v1, Lׅ/c11;->y:Z

    .line 425
    .line 426
    iput-boolean v9, v1, Lׅ/c11;->X:Z

    .line 427
    .line 428
    return-void

    .line 429
    :cond_e
    iget-boolean v0, v1, Lׅ/c11;->x:Z

    .line 430
    .line 431
    if-eqz v0, :cond_61

    .line 432
    .line 433
    iput-boolean v10, v1, Lׅ/c11;->x:Z

    .line 434
    .line 435
    const-string v0, "call idle"

    .line 436
    .line 437
    iget-boolean v4, v1, Lׅ/c11;->X:Z

    .line 438
    .line 439
    new-instance v5, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    const-string v6, "wasPausedByPhone="

    .line 442
    .line 443
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    invoke-static {v9, v2, v0, v4}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    iget-object v0, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 457
    .line 458
    invoke-virtual {v0, v9, v9}, Lׅ/wv;->x(ZZ)V

    .line 459
    .line 460
    .line 461
    iget-boolean v0, v1, Lׅ/c11;->X:Z

    .line 462
    .line 463
    if-eqz v0, :cond_61

    .line 464
    .line 465
    invoke-virtual {v1}, Lׅ/c11;->X()V

    .line 466
    .line 467
    .line 468
    return-void

    .line 469
    :pswitch_d
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->j:Lׅ/c11;

    .line 470
    .line 471
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 472
    .line 473
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 474
    .line 475
    if-ne v0, v9, :cond_f

    .line 476
    .line 477
    const/4 v0, 0x1

    .line 478
    goto :goto_4

    .line 479
    :cond_f
    const/4 v0, 0x0

    .line 480
    :goto_4
    const-string v3, "ignoreShortAudioFocus"

    .line 481
    .line 482
    const-string v4, "PSAudioFocusHelper"

    .line 483
    .line 484
    iget-object v5, v1, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 485
    .line 486
    invoke-virtual {v5}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 487
    .line 488
    .line 489
    move-result v7

    .line 490
    invoke-virtual {v1}, Lׅ/c11;->А()Z

    .line 491
    .line 492
    .line 493
    move-result v8

    .line 494
    const/4 v11, -0x3

    .line 495
    const/16 v12, 0x18

    .line 496
    .line 497
    if-eq v2, v11, :cond_1a

    .line 498
    .line 499
    const/4 v11, -0x2

    .line 500
    if-eq v2, v11, :cond_19

    .line 501
    .line 502
    if-eq v2, v6, :cond_15

    .line 503
    .line 504
    if-eq v2, v9, :cond_10

    .line 505
    .line 506
    goto/16 :goto_1e

    .line 507
    .line 508
    :cond_10
    const-string v0, " wasPausedByFocusChange="

    .line 509
    .line 510
    const-string v2, "AUDIOFOCUS_GAIN"

    .line 511
    .line 512
    iget-boolean v6, v1, Lׅ/c11;->х:Z

    .line 513
    .line 514
    if-eqz v6, :cond_11

    .line 515
    .line 516
    invoke-static {v9, v4, v2, v3}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    return-void

    .line 520
    :cond_11
    iget-object v3, v5, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 521
    .line 522
    invoke-virtual {v3, v9, v10}, Lׅ/wv;->x(ZZ)V

    .line 523
    .line 524
    .line 525
    iget-boolean v3, v1, Lׅ/c11;->X:Z

    .line 526
    .line 527
    if-eqz v3, :cond_12

    .line 528
    .line 529
    sget-object v6, Lׅ/b40;->w0:Lׅ/xu1;

    .line 530
    .line 531
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 532
    .line 533
    if-nez v6, :cond_13

    .line 534
    .line 535
    :cond_12
    iget-boolean v6, v1, Lׅ/c11;->y:Z

    .line 536
    .line 537
    if-eqz v6, :cond_14

    .line 538
    .line 539
    sget-object v8, Lׅ/b40;->h0:Lׅ/xu1;

    .line 540
    .line 541
    iget-boolean v8, v8, Lׅ/ih;->А:Z

    .line 542
    .line 543
    if-eqz v8, :cond_14

    .line 544
    .line 545
    :cond_13
    iget-boolean v5, v1, Lׅ/c11;->y:Z

    .line 546
    .line 547
    new-instance v6, Ljava/lang/StringBuilder;

    .line 548
    .line 549
    const-string v7, "=>resume wasPausedByPhone="

    .line 550
    .line 551
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-static {v9, v4, v2, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    invoke-virtual {v1}, Lׅ/c11;->X()V

    .line 571
    .line 572
    .line 573
    return-void

    .line 574
    :cond_14
    if-ne v7, v9, :cond_61

    .line 575
    .line 576
    new-instance v1, Ljava/lang/StringBuilder;

    .line 577
    .line 578
    const-string v7, "=>unduck wasPausedByPhone="

    .line 579
    .line 580
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 587
    .line 588
    .line 589
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    invoke-static {v9, v4, v2, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    iget-object v0, v5, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 600
    .line 601
    sget v1, Lׅ/d11;->A:I

    .line 602
    .line 603
    int-to-long v1, v1

    .line 604
    invoke-virtual {v0, v12, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 605
    .line 606
    .line 607
    return-void

    .line 608
    :cond_15
    const-string v0, "AUDIOFOCUS_LOSS"

    .line 609
    .line 610
    if-ne v7, v9, :cond_18

    .line 611
    .line 612
    if-eqz v8, :cond_16

    .line 613
    .line 614
    const-string v2, "inPhone"

    .line 615
    .line 616
    invoke-static {v9, v4, v0, v2}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v1}, Lׅ/c11;->х()V

    .line 620
    .line 621
    .line 622
    return-void

    .line 623
    :cond_16
    sget-object v2, Lׅ/b40;->g0:Lׅ/xu1;

    .line 624
    .line 625
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 626
    .line 627
    if-eqz v2, :cond_17

    .line 628
    .line 629
    const-string v2, "pausePlaying af_permanent"

    .line 630
    .line 631
    invoke-static {v9, v4, v0, v2}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    iget-object v10, v1, Lׅ/c11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 635
    .line 636
    const/4 v15, 0x0

    .line 637
    const-string v13, "AUDIOFOCUS_LOSS"

    .line 638
    .line 639
    const/4 v11, 0x4

    .line 640
    const/4 v12, 0x0

    .line 641
    const/4 v14, 0x1

    .line 642
    invoke-virtual/range {v10 .. v15}, Lcom/auris/audioplayer/player/PlayerServiceCore;->o(IILjava/lang/String;ZZ)V

    .line 643
    .line 644
    .line 645
    return-void

    .line 646
    :cond_17
    iget-object v1, v5, Lcom/auris/audioplayer/player/PlayerServiceCore;->С:Lׅ/wv;

    .line 647
    .line 648
    invoke-virtual {v1, v9, v10}, Lׅ/wv;->x(ZZ)V

    .line 649
    .line 650
    .line 651
    const-string v1, "IGNORE !inPhone && !af_permanent"

    .line 652
    .line 653
    invoke-static {v9, v4, v0, v1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 654
    .line 655
    .line 656
    return-void

    .line 657
    :cond_18
    const-string v1, "IGNORE !playing"

    .line 658
    .line 659
    invoke-static {v9, v4, v0, v1}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    return-void

    .line 663
    :cond_19
    invoke-virtual {v1, v2, v7, v0, v8}, Lׅ/c11;->B(IIZZ)V

    .line 664
    .line 665
    .line 666
    return-void

    .line 667
    :cond_1a
    const-string v6, "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK"

    .line 668
    .line 669
    iget-boolean v10, v1, Lׅ/c11;->х:Z

    .line 670
    .line 671
    if-eqz v10, :cond_1b

    .line 672
    .line 673
    invoke-static {v9, v4, v6, v3}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    return-void

    .line 677
    :cond_1b
    sget-object v3, Lׅ/b40;->h0:Lׅ/xu1;

    .line 678
    .line 679
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 680
    .line 681
    if-eqz v3, :cond_1c

    .line 682
    .line 683
    sget-object v3, Lׅ/b40;->i0:Lׅ/xu1;

    .line 684
    .line 685
    iget-boolean v3, v3, Lׅ/ih;->А:Z

    .line 686
    .line 687
    if-eqz v3, :cond_1c

    .line 688
    .line 689
    if-ne v7, v9, :cond_1c

    .line 690
    .line 691
    iget-boolean v3, v1, Lׅ/c11;->Х:Z

    .line 692
    .line 693
    if-nez v3, :cond_1c

    .line 694
    .line 695
    iget-object v0, v5, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 696
    .line 697
    invoke-virtual {v0, v12}, Landroid/os/Handler;->removeMessages(I)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v5, v9}, Lcom/auris/audioplayer/player/PlayerServiceCore;->y(Z)V

    .line 701
    .line 702
    .line 703
    const-string v0, "duckPlaying"

    .line 704
    .line 705
    invoke-static {v9, v4, v6, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    return-void

    .line 709
    :cond_1c
    invoke-virtual {v1, v2, v7, v0, v8}, Lׅ/c11;->B(IIZZ)V

    .line 710
    .line 711
    .line 712
    return-void

    .line 713
    :pswitch_e
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 714
    .line 715
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 716
    .line 717
    .line 718
    return-void

    .line 719
    :pswitch_f
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 720
    .line 721
    iget-boolean v0, v0, Lׅ/f11;->Н:Z

    .line 722
    .line 723
    if-nez v0, :cond_61

    .line 724
    .line 725
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->х()V

    .line 726
    .line 727
    .line 728
    return-void

    .line 729
    :pswitch_10
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 730
    .line 731
    iget-boolean v0, v0, Lׅ/f11;->Н:Z

    .line 732
    .line 733
    if-eqz v0, :cond_1d

    .line 734
    .line 735
    goto/16 :goto_1e

    .line 736
    .line 737
    :cond_1d
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 738
    .line 739
    monitor-enter v2

    .line 740
    :try_start_1
    iget-boolean v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->s:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 741
    .line 742
    if-eqz v0, :cond_1e

    .line 743
    .line 744
    monitor-exit v2

    .line 745
    return-void

    .line 746
    :cond_1e
    monitor-exit v2

    .line 747
    sget-object v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->I:Lׅ/kc0;

    .line 748
    .line 749
    monitor-enter v2

    .line 750
    :try_start_2
    sget-object v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->J:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 751
    .line 752
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 753
    .line 754
    .line 755
    move-result v0

    .line 756
    if-eqz v0, :cond_1f

    .line 757
    .line 758
    sput-object v8, Lcom/auris/audioplayer/player/PlayerServiceCore;->J:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 759
    .line 760
    goto :goto_5

    .line 761
    :catchall_1
    move-exception v0

    .line 762
    goto :goto_6

    .line 763
    :cond_1f
    :goto_5
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 764
    .line 765
    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 766
    .line 767
    .line 768
    monitor-exit v2

    .line 769
    return-void

    .line 770
    :goto_6
    monitor-exit v2

    .line 771
    throw v0

    .line 772
    :catchall_2
    move-exception v0

    .line 773
    monitor-exit v2

    .line 774
    throw v0

    .line 775
    :pswitch_11
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->P()V

    .line 776
    .line 777
    .line 778
    return-void

    .line 779
    :pswitch_12
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 780
    .line 781
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 782
    .line 783
    check-cast v0, Ljava/lang/String;

    .line 784
    .line 785
    invoke-virtual {v1, v10}, Lׅ/p21;->x(Z)V

    .line 786
    .line 787
    .line 788
    return-void

    .line 789
    :pswitch_13
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 790
    .line 791
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 792
    .line 793
    check-cast v0, Ljava/lang/String;

    .line 794
    .line 795
    invoke-virtual {v1, v9}, Lׅ/p21;->x(Z)V

    .line 796
    .line 797
    .line 798
    return-void

    .line 799
    :pswitch_14
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->O()V

    .line 800
    .line 801
    .line 802
    return-void

    .line 803
    :pswitch_15
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 804
    .line 805
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.processing.Pipeline2"

    .line 806
    .line 807
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 808
    .line 809
    .line 810
    check-cast v0, Lcom/auris/audioplayer/processing/Pipeline2;

    .line 811
    .line 812
    invoke-virtual {v1, v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->р(Lcom/auris/audioplayer/processing/Pipeline2;)V

    .line 813
    .line 814
    .line 815
    return-void

    .line 816
    :pswitch_16
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 817
    .line 818
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 819
    .line 820
    const-string v3, "null cannot be cast to non-null type kotlin.String"

    .line 821
    .line 822
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    check-cast v0, Ljava/lang/String;

    .line 826
    .line 827
    const-string v3, "Pipeline"

    .line 828
    .line 829
    if-ltz v2, :cond_22

    .line 830
    .line 831
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 832
    .line 833
    invoke-virtual {v4, v2}, Lcom/auris/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/e61;

    .line 834
    .line 835
    .line 836
    move-result-object v2

    .line 837
    if-eqz v2, :cond_22

    .line 838
    .line 839
    iget-object v3, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 840
    .line 841
    iget v4, v2, Lׅ/e61;->y:I

    .line 842
    .line 843
    if-eqz v4, :cond_21

    .line 844
    .line 845
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v2

    .line 849
    if-eqz v2, :cond_20

    .line 850
    .line 851
    :goto_7
    move-object v3, v2

    .line 852
    goto :goto_8

    .line 853
    :cond_20
    const-string v2, ""

    .line 854
    .line 855
    goto :goto_7

    .line 856
    :cond_21
    invoke-virtual {v2, v3}, Lׅ/e61;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v2

    .line 860
    goto :goto_7

    .line 861
    :cond_22
    :goto_8
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 862
    .line 863
    const v4, 0x7f080203

    .line 864
    .line 865
    .line 866
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 867
    .line 868
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v1

    .line 872
    invoke-static {v3, v1}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v1

    .line 876
    const/16 v3, 0x1388

    .line 877
    .line 878
    invoke-static {v2, v10, v1, v0, v3}, Lׅ/u12;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 879
    .line 880
    .line 881
    return-void

    .line 882
    :pswitch_17
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 883
    .line 884
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 885
    .line 886
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.player.PipelineInfo"

    .line 887
    .line 888
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 889
    .line 890
    .line 891
    check-cast v0, Lׅ/p41;

    .line 892
    .line 893
    invoke-virtual {v1, v0}, Lׅ/v11;->K(Lׅ/p41;)V

    .line 894
    .line 895
    .line 896
    return-void

    .line 897
    :pswitch_18
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 898
    .line 899
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 900
    .line 901
    iget-object v2, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 902
    .line 903
    invoke-virtual {v1}, Lׅ/p21;->Н()V

    .line 904
    .line 905
    .line 906
    iget-object v4, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 907
    .line 908
    if-eqz v4, :cond_23

    .line 909
    .line 910
    invoke-virtual {v1, v4, v10, v3}, Lׅ/p21;->х(Lׅ/r21;ZI)Z

    .line 911
    .line 912
    .line 913
    :cond_23
    const/16 v3, 0x8

    .line 914
    .line 915
    const/16 v4, 0x20

    .line 916
    .line 917
    if-eq v0, v3, :cond_26

    .line 918
    .line 919
    if-eq v0, v4, :cond_26

    .line 920
    .line 921
    if-eq v0, v9, :cond_25

    .line 922
    .line 923
    const/4 v2, 0x4

    .line 924
    if-eq v0, v2, :cond_24

    .line 925
    .line 926
    goto/16 :goto_1e

    .line 927
    .line 928
    :cond_24
    invoke-static {v1, v9, v9, v7}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 929
    .line 930
    .line 931
    return-void

    .line 932
    :cond_25
    invoke-static {v1, v9, v9, v7}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 933
    .line 934
    .line 935
    return-void

    .line 936
    :cond_26
    const-string v3, "PSTrackManager"

    .line 937
    .line 938
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 939
    .line 940
    .line 941
    move-result-object v5

    .line 942
    invoke-static {v0, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 943
    .line 944
    .line 945
    move-result-object v5

    .line 946
    const-string v11, "handleOnPipelineStopped => PENDING_END_DSP_FAILURE/PENDING_END_OUTPUT_FAILURE pendingEnd=0x"

    .line 947
    .line 948
    invoke-static {v11, v5, v3}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 949
    .line 950
    .line 951
    if-ne v0, v4, :cond_2c

    .line 952
    .line 953
    iget-object v0, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 954
    .line 955
    iget-object v3, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->y:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 956
    .line 957
    iget-object v4, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 958
    .line 959
    iget-object v4, v4, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 960
    .line 961
    if-eqz v4, :cond_27

    .line 962
    .line 963
    invoke-virtual {v4}, Lcom/auris/audioplayer/processing/Pipeline2;->О()Lׅ/p41;

    .line 964
    .line 965
    .line 966
    move-result-object v4

    .line 967
    iget-object v4, v4, Lׅ/p41;->Н:Lׅ/t01;

    .line 968
    .line 969
    iget-object v4, v4, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 970
    .line 971
    iget v4, v4, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 972
    .line 973
    goto :goto_9

    .line 974
    :cond_27
    const/4 v4, -0x1

    .line 975
    :goto_9
    if-eq v4, v6, :cond_2a

    .line 976
    .line 977
    invoke-virtual {v3, v4}, Lcom/auris/audioplayer/plugin/NativePluginManager;->A(I)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 978
    .line 979
    .line 980
    move-result-object v4

    .line 981
    if-eqz v4, :cond_2a

    .line 982
    .line 983
    iget v4, v4, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 984
    .line 985
    invoke-virtual {v3, v4}, Lcom/auris/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/e61;

    .line 986
    .line 987
    .line 988
    move-result-object v3

    .line 989
    if-eqz v3, :cond_2a

    .line 990
    .line 991
    iget-object v4, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 992
    .line 993
    iget v5, v3, Lׅ/e61;->y:I

    .line 994
    .line 995
    if-eqz v5, :cond_29

    .line 996
    .line 997
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v3

    .line 1001
    if-eqz v3, :cond_28

    .line 1002
    .line 1003
    :goto_a
    move-object v8, v3

    .line 1004
    goto :goto_b

    .line 1005
    :cond_28
    const-string v3, ""

    .line 1006
    .line 1007
    goto :goto_a

    .line 1008
    :cond_29
    invoke-virtual {v3, v4}, Lׅ/e61;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v3

    .line 1012
    goto :goto_a

    .line 1013
    :cond_2a
    :goto_b
    if-nez v8, :cond_2b

    .line 1014
    .line 1015
    const v3, 0x7f080987

    .line 1016
    .line 1017
    .line 1018
    iget-object v4, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 1019
    .line 1020
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v8

    .line 1024
    :cond_2b
    new-array v3, v9, [Ljava/lang/Object;

    .line 1025
    .line 1026
    aput-object v8, v3, v10

    .line 1027
    .line 1028
    const v4, 0x7f08042c

    .line 1029
    .line 1030
    .line 1031
    invoke-virtual {v0, v4, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v8

    .line 1035
    :cond_2c
    iget-object v0, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1036
    .line 1037
    const v3, 0x7f0d015d

    .line 1038
    .line 1039
    .line 1040
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v0

    .line 1044
    iget-object v2, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1045
    .line 1046
    const v3, 0x7f080208

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v2

    .line 1053
    new-array v3, v7, [Ljava/lang/CharSequence;

    .line 1054
    .line 1055
    aput-object v2, v3, v10

    .line 1056
    .line 1057
    aput-object v8, v3, v9

    .line 1058
    .line 1059
    const v2, 0x7f0d0056

    .line 1060
    .line 1061
    .line 1062
    invoke-interface {v0, v2, v10, v10, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1063
    .line 1064
    .line 1065
    const/4 v0, 0x6

    .line 1066
    invoke-static {v1, v9, v10, v0}, Lׅ/p21;->X(Lׅ/p21;ZZI)V

    .line 1067
    .line 1068
    .line 1069
    return-void

    .line 1070
    :pswitch_19
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1071
    .line 1072
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1073
    .line 1074
    const-string v6, "null cannot be cast to non-null type com.auris.audioplayer.player.PSTrackSession"

    .line 1075
    .line 1076
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1077
    .line 1078
    .line 1079
    check-cast v2, Lׅ/r21;

    .line 1080
    .line 1081
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1082
    .line 1083
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1084
    .line 1085
    .line 1086
    const/high16 v6, 0xf0000

    .line 1087
    .line 1088
    and-int/2addr v6, v0

    .line 1089
    and-int/2addr v0, v5

    .line 1090
    invoke-virtual {v2, v8, v10}, Lׅ/r21;->B(Landroid/os/ParcelFileDescriptor;I)V

    .line 1091
    .line 1092
    .line 1093
    iget-object v5, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 1094
    .line 1095
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1096
    .line 1097
    .line 1098
    move-result v5

    .line 1099
    if-eqz v5, :cond_2f

    .line 1100
    .line 1101
    if-eq v6, v4, :cond_2e

    .line 1102
    .line 1103
    if-eq v6, v3, :cond_2d

    .line 1104
    .line 1105
    goto/16 :goto_1e

    .line 1106
    .line 1107
    :cond_2d
    invoke-virtual {v1, v2, v10, v0}, Lׅ/p21;->х(Lׅ/r21;ZI)Z

    .line 1108
    .line 1109
    .line 1110
    return-void

    .line 1111
    :cond_2e
    invoke-virtual {v1, v2, v10, v0}, Lׅ/p21;->х(Lׅ/r21;ZI)Z

    .line 1112
    .line 1113
    .line 1114
    move-result v0

    .line 1115
    if-eqz v0, :cond_61

    .line 1116
    .line 1117
    iput v6, v1, Lׅ/p21;->H:I

    .line 1118
    .line 1119
    iget-object v0, v1, Lׅ/p21;->А:Lׅ/k21;

    .line 1120
    .line 1121
    const/16 v1, 0x16

    .line 1122
    .line 1123
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v1

    .line 1127
    const-wide/16 v2, 0x1f4

    .line 1128
    .line 1129
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1130
    .line 1131
    .line 1132
    return-void

    .line 1133
    :cond_2f
    iget-object v0, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 1134
    .line 1135
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1136
    .line 1137
    .line 1138
    move-result v0

    .line 1139
    if-eqz v0, :cond_32

    .line 1140
    .line 1141
    invoke-virtual {v1}, Lׅ/p21;->Н()V

    .line 1142
    .line 1143
    .line 1144
    iget-object v0, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 1145
    .line 1146
    if-nez v0, :cond_31

    .line 1147
    .line 1148
    const/high16 v0, 0x20000

    .line 1149
    .line 1150
    if-eq v6, v0, :cond_30

    .line 1151
    .line 1152
    goto :goto_c

    .line 1153
    :cond_30
    invoke-virtual {v1, v2, v6, v10}, Lׅ/p21;->B(Lׅ/r21;II)V

    .line 1154
    .line 1155
    .line 1156
    return-void

    .line 1157
    :cond_31
    :goto_c
    if-ne v6, v4, :cond_61

    .line 1158
    .line 1159
    invoke-virtual {v1, v2, v6, v10}, Lׅ/p21;->B(Lׅ/r21;II)V

    .line 1160
    .line 1161
    .line 1162
    return-void

    .line 1163
    :cond_32
    invoke-virtual {v2}, Lׅ/r21;->В()V

    .line 1164
    .line 1165
    .line 1166
    return-void

    .line 1167
    :pswitch_1a
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1168
    .line 1169
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1170
    .line 1171
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.player.PSTrackSession"

    .line 1172
    .line 1173
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1174
    .line 1175
    .line 1176
    check-cast v2, Lׅ/r21;

    .line 1177
    .line 1178
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1179
    .line 1180
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1181
    .line 1182
    .line 1183
    iget-object v3, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 1184
    .line 1185
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1186
    .line 1187
    .line 1188
    move-result v3

    .line 1189
    if-nez v3, :cond_33

    .line 1190
    .line 1191
    iget-object v3, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 1192
    .line 1193
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1194
    .line 1195
    .line 1196
    move-result v3

    .line 1197
    if-nez v3, :cond_33

    .line 1198
    .line 1199
    iget-object v3, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 1200
    .line 1201
    if-eqz v3, :cond_33

    .line 1202
    .line 1203
    goto/16 :goto_1e

    .line 1204
    .line 1205
    :cond_33
    invoke-virtual {v1}, Lׅ/p21;->Н()V

    .line 1206
    .line 1207
    .line 1208
    and-int/lit8 v3, v0, 0xf

    .line 1209
    .line 1210
    if-eq v3, v9, :cond_34

    .line 1211
    .line 1212
    if-ne v3, v7, :cond_61

    .line 1213
    .line 1214
    :cond_34
    iget-object v3, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 1215
    .line 1216
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1217
    .line 1218
    .line 1219
    move-result v3

    .line 1220
    if-nez v3, :cond_35

    .line 1221
    .line 1222
    iget-object v3, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 1223
    .line 1224
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1225
    .line 1226
    .line 1227
    move-result v3

    .line 1228
    if-nez v3, :cond_36

    .line 1229
    .line 1230
    :cond_35
    iget-object v3, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 1231
    .line 1232
    if-eqz v3, :cond_36

    .line 1233
    .line 1234
    goto/16 :goto_1e

    .line 1235
    .line 1236
    :cond_36
    and-int/lit8 v0, v0, -0x10

    .line 1237
    .line 1238
    invoke-virtual {v1, v2, v0, v10}, Lׅ/p21;->B(Lׅ/r21;II)V

    .line 1239
    .line 1240
    .line 1241
    return-void

    .line 1242
    :pswitch_1b
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1243
    .line 1244
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1245
    .line 1246
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.processing.Pipeline2"

    .line 1247
    .line 1248
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1249
    .line 1250
    .line 1251
    check-cast v0, Lcom/auris/audioplayer/processing/Pipeline2;

    .line 1252
    .line 1253
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1254
    .line 1255
    .line 1256
    const/high16 v0, 0x200000

    .line 1257
    .line 1258
    and-int/2addr v0, v2

    .line 1259
    if-eqz v0, :cond_37

    .line 1260
    .line 1261
    const/4 v0, 0x1

    .line 1262
    goto :goto_d

    .line 1263
    :cond_37
    const/4 v0, 0x0

    .line 1264
    :goto_d
    const/high16 v3, 0x400000

    .line 1265
    .line 1266
    and-int/2addr v2, v3

    .line 1267
    if-eqz v2, :cond_38

    .line 1268
    .line 1269
    const/4 v2, 0x1

    .line 1270
    goto :goto_e

    .line 1271
    :cond_38
    const/4 v2, 0x0

    .line 1272
    :goto_e
    if-eqz v0, :cond_39

    .line 1273
    .line 1274
    const/4 v3, 0x2

    .line 1275
    goto :goto_f

    .line 1276
    :cond_39
    const/4 v3, 0x1

    .line 1277
    :goto_f
    if-eqz v0, :cond_3a

    .line 1278
    .line 1279
    if-nez v2, :cond_3a

    .line 1280
    .line 1281
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->m:Lׅ/t11;

    .line 1282
    .line 1283
    if-eqz v4, :cond_3a

    .line 1284
    .line 1285
    iget-object v4, v4, Lׅ/t11;->х:Lׅ/x8;

    .line 1286
    .line 1287
    invoke-virtual {v4, v9}, Landroid/os/Handler;->removeMessages(I)V

    .line 1288
    .line 1289
    .line 1290
    :cond_3a
    if-nez v0, :cond_3b

    .line 1291
    .line 1292
    if-eqz v2, :cond_3c

    .line 1293
    .line 1294
    :cond_3b
    if-eqz v0, :cond_4a

    .line 1295
    .line 1296
    if-eqz v2, :cond_4a

    .line 1297
    .line 1298
    :cond_3c
    const/16 v4, 0x17

    .line 1299
    .line 1300
    if-eqz v0, :cond_3f

    .line 1301
    .line 1302
    iget-object v11, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 1303
    .line 1304
    iget-boolean v12, v11, Lׅ/o21;->К:Z

    .line 1305
    .line 1306
    if-nez v12, :cond_3e

    .line 1307
    .line 1308
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1309
    .line 1310
    if-ge v12, v4, :cond_3d

    .line 1311
    .line 1312
    goto :goto_10

    .line 1313
    :cond_3d
    iget-object v4, v11, Lׅ/o21;->А:Lׅ/n21;

    .line 1314
    .line 1315
    if-eqz v4, :cond_42

    .line 1316
    .line 1317
    invoke-virtual {v4}, Lׅ/n21;->Х()V

    .line 1318
    .line 1319
    .line 1320
    goto :goto_11

    .line 1321
    :cond_3e
    :goto_10
    invoke-virtual {v11}, Lׅ/o21;->А()V

    .line 1322
    .line 1323
    .line 1324
    goto :goto_11

    .line 1325
    :cond_3f
    iget-object v11, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->g:Lׅ/o21;

    .line 1326
    .line 1327
    iget-boolean v12, v11, Lׅ/o21;->у:Z

    .line 1328
    .line 1329
    if-eqz v12, :cond_42

    .line 1330
    .line 1331
    iget-boolean v12, v11, Lׅ/o21;->K:Z

    .line 1332
    .line 1333
    if-nez v12, :cond_42

    .line 1334
    .line 1335
    iget-boolean v12, v11, Lׅ/o21;->Н:Z

    .line 1336
    .line 1337
    if-nez v12, :cond_42

    .line 1338
    .line 1339
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1340
    .line 1341
    if-ge v12, v4, :cond_40

    .line 1342
    .line 1343
    goto :goto_11

    .line 1344
    :cond_40
    invoke-virtual {v11}, Lׅ/o21;->B()Lׅ/n21;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v4

    .line 1348
    if-eqz v4, :cond_42

    .line 1349
    .line 1350
    iget-boolean v11, v4, Lׅ/n21;->х:Z

    .line 1351
    .line 1352
    if-eqz v11, :cond_41

    .line 1353
    .line 1354
    goto :goto_11

    .line 1355
    :cond_41
    iput-boolean v9, v4, Lׅ/n21;->х:Z

    .line 1356
    .line 1357
    invoke-virtual {v4}, Lׅ/n21;->B()V

    .line 1358
    .line 1359
    .line 1360
    :cond_42
    :goto_11
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1361
    .line 1362
    iget-object v11, v4, Lׅ/p21;->у:Lׅ/r21;

    .line 1363
    .line 1364
    if-eqz v11, :cond_43

    .line 1365
    .line 1366
    iget-object v4, v11, Lׅ/r21;->В:Lׅ/z22;

    .line 1367
    .line 1368
    goto :goto_12

    .line 1369
    :cond_43
    iget-object v4, v4, Lׅ/p21;->y:Lׅ/r21;

    .line 1370
    .line 1371
    if-eqz v4, :cond_44

    .line 1372
    .line 1373
    iget-object v4, v4, Lׅ/r21;->В:Lׅ/z22;

    .line 1374
    .line 1375
    goto :goto_12

    .line 1376
    :cond_44
    move-object v4, v8

    .line 1377
    :goto_12
    if-nez v0, :cond_45

    .line 1378
    .line 1379
    if-eqz v4, :cond_45

    .line 1380
    .line 1381
    iget-object v11, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 1382
    .line 1383
    iget-object v12, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->о:Lׅ/h11;

    .line 1384
    .line 1385
    iget-object v13, v11, Lׅ/f11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 1386
    .line 1387
    iget-object v13, v13, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 1388
    .line 1389
    invoke-virtual {v13, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 1390
    .line 1391
    .line 1392
    iget-object v5, v11, Lׅ/f11;->x:Lׅ/ky0;

    .line 1393
    .line 1394
    invoke-interface {v5, v4}, Lׅ/ky0;->у(Lׅ/z22;)V

    .line 1395
    .line 1396
    .line 1397
    sput-boolean v9, Lׅ/f11;->H:Z

    .line 1398
    .line 1399
    iput-boolean v9, v11, Lׅ/f11;->Н:Z

    .line 1400
    .line 1401
    invoke-virtual {v11}, Lׅ/f11;->X()V

    .line 1402
    .line 1403
    .line 1404
    invoke-virtual {v12, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 1405
    .line 1406
    .line 1407
    :cond_45
    iget-object v5, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 1408
    .line 1409
    const v9, 0x7f0d0097

    .line 1410
    .line 1411
    .line 1412
    invoke-interface {v5, v9, v3, v10, v8}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1413
    .line 1414
    .line 1415
    if-nez v4, :cond_46

    .line 1416
    .line 1417
    goto :goto_13

    .line 1418
    :cond_46
    iget-object v5, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 1419
    .line 1420
    invoke-virtual {v5, v4}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 1421
    .line 1422
    .line 1423
    move-result v6

    .line 1424
    :goto_13
    iget-object v5, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 1425
    .line 1426
    if-eqz v5, :cond_47

    .line 1427
    .line 1428
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->у()I

    .line 1429
    .line 1430
    .line 1431
    move-result v9

    .line 1432
    invoke-virtual {v5, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 1433
    .line 1434
    .line 1435
    invoke-virtual {v5, v7, v3, v6, v4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v4

    .line 1439
    int-to-long v6, v9

    .line 1440
    invoke-virtual {v5, v4, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1441
    .line 1442
    .line 1443
    :cond_47
    if-eqz v0, :cond_48

    .line 1444
    .line 1445
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->f:Lׅ/f11;

    .line 1446
    .line 1447
    invoke-virtual {v4, v10}, Lׅ/f11;->B(Z)V

    .line 1448
    .line 1449
    .line 1450
    goto :goto_14

    .line 1451
    :cond_48
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->с:Lׅ/an;

    .line 1452
    .line 1453
    iget v5, v4, Lׅ/an;->B:I

    .line 1454
    .line 1455
    if-eqz v5, :cond_49

    .line 1456
    .line 1457
    iget-boolean v6, v4, Lׅ/an;->А:Z

    .line 1458
    .line 1459
    invoke-virtual {v4, v5, v6}, Lׅ/an;->B(IZ)V

    .line 1460
    .line 1461
    .line 1462
    :cond_49
    :goto_14
    invoke-static {}, Lׅ/yu0;->g()Z

    .line 1463
    .line 1464
    .line 1465
    move-result v4

    .line 1466
    if-eqz v4, :cond_4c

    .line 1467
    .line 1468
    xor-int/lit8 v4, v0, 0x1

    .line 1469
    .line 1470
    iget-object v5, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1471
    .line 1472
    invoke-static {v5, v4}, Lׅ/yu0;->z(Landroid/content/Context;Z)V

    .line 1473
    .line 1474
    .line 1475
    goto :goto_15

    .line 1476
    :cond_4a
    if-eqz v0, :cond_4b

    .line 1477
    .line 1478
    if-nez v2, :cond_4b

    .line 1479
    .line 1480
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 1481
    .line 1482
    if-eqz v4, :cond_4b

    .line 1483
    .line 1484
    invoke-virtual {v1}, Lcom/auris/audioplayer/player/PlayerServiceCore;->у()I

    .line 1485
    .line 1486
    .line 1487
    move-result v5

    .line 1488
    const/16 v6, 0xc

    .line 1489
    .line 1490
    invoke-virtual {v4, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v4, v6, v10, v10, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v6

    .line 1497
    int-to-long v11, v5

    .line 1498
    invoke-virtual {v4, v6, v11, v12}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1499
    .line 1500
    .line 1501
    :cond_4b
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 1502
    .line 1503
    const v5, 0x7f0d0098

    .line 1504
    .line 1505
    .line 1506
    invoke-interface {v4, v5, v3, v10, v8}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1507
    .line 1508
    .line 1509
    :cond_4c
    :goto_15
    if-nez v2, :cond_4d

    .line 1510
    .line 1511
    iget-object v4, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 1512
    .line 1513
    invoke-virtual {v4, v3, v8, v10, v10}, Lׅ/p11;->Х(ILׅ/z22;ZZ)V

    .line 1514
    .line 1515
    .line 1516
    :cond_4d
    iget-object v11, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1517
    .line 1518
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1519
    .line 1520
    .line 1521
    if-nez v0, :cond_4e

    .line 1522
    .line 1523
    if-eqz v2, :cond_4f

    .line 1524
    .line 1525
    :cond_4e
    if-eqz v0, :cond_50

    .line 1526
    .line 1527
    if-eqz v2, :cond_50

    .line 1528
    .line 1529
    :cond_4f
    invoke-virtual {v11, v10, v10}, Lׅ/p21;->o(IZ)V

    .line 1530
    .line 1531
    .line 1532
    :cond_50
    if-eqz v0, :cond_51

    .line 1533
    .line 1534
    if-eqz v2, :cond_51

    .line 1535
    .line 1536
    iget-boolean v2, v11, Lׅ/p21;->Р:Z

    .line 1537
    .line 1538
    if-eqz v2, :cond_51

    .line 1539
    .line 1540
    iput-boolean v10, v11, Lׅ/p21;->Р:Z

    .line 1541
    .line 1542
    const/16 v16, 0x0

    .line 1543
    .line 1544
    const-string v17, "onPausedResumed"

    .line 1545
    .line 1546
    const/4 v12, 0x1

    .line 1547
    const/4 v13, 0x2

    .line 1548
    const/4 v14, 0x0

    .line 1549
    const/16 v15, 0x4800

    .line 1550
    .line 1551
    invoke-virtual/range {v11 .. v17}, Lׅ/p21;->О(IIIIILjava/lang/String;)I

    .line 1552
    .line 1553
    .line 1554
    goto :goto_16

    .line 1555
    :cond_51
    if-nez v0, :cond_52

    .line 1556
    .line 1557
    iput-boolean v10, v11, Lׅ/p21;->Р:Z

    .line 1558
    .line 1559
    :cond_52
    :goto_16
    if-nez v0, :cond_61

    .line 1560
    .line 1561
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 1562
    .line 1563
    iget-object v1, v0, Lׅ/v11;->х:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 1564
    .line 1565
    if-eqz v1, :cond_61

    .line 1566
    .line 1567
    invoke-virtual {v0, v1, v10}, Lׅ/v11;->у(Lcom/auris/audioplayer/processing/Pipeline2;I)Z

    .line 1568
    .line 1569
    .line 1570
    return-void

    .line 1571
    :pswitch_1c
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 1572
    .line 1573
    invoke-virtual {v0, v8}, Lׅ/v11;->х(Lׅ/z22;)I

    .line 1574
    .line 1575
    .line 1576
    move-result v0

    .line 1577
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->P:Lcom/auris/widget/MsgBus;

    .line 1578
    .line 1579
    const v3, 0x7f0d0099

    .line 1580
    .line 1581
    .line 1582
    invoke-interface {v2, v3, v0, v10, v8}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1583
    .line 1584
    .line 1585
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->k:Lׅ/g30;

    .line 1586
    .line 1587
    if-eqz v2, :cond_54

    .line 1588
    .line 1589
    iget-wide v3, v2, Lׅ/g30;->r:J

    .line 1590
    .line 1591
    const-wide/16 v5, 0x0

    .line 1592
    .line 1593
    cmp-long v11, v3, v5

    .line 1594
    .line 1595
    if-eqz v11, :cond_53

    .line 1596
    .line 1597
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1598
    .line 1599
    .line 1600
    move-result-wide v3

    .line 1601
    iget-wide v5, v2, Lׅ/g30;->r:J

    .line 1602
    .line 1603
    sub-long/2addr v3, v5

    .line 1604
    const-wide/16 v5, 0x64

    .line 1605
    .line 1606
    cmp-long v11, v3, v5

    .line 1607
    .line 1608
    if-lez v11, :cond_54

    .line 1609
    .line 1610
    :cond_53
    invoke-static {v1, v0}, Lׅ/g30;->К(Lcom/auris/audioplayer/player/PlayerServiceCore;I)V

    .line 1611
    .line 1612
    .line 1613
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1614
    .line 1615
    .line 1616
    move-result-wide v3

    .line 1617
    iput-wide v3, v2, Lׅ/g30;->r:J

    .line 1618
    .line 1619
    :cond_54
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->h:Lׅ/p11;

    .line 1620
    .line 1621
    iget-object v3, v2, Lׅ/p11;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 1622
    .line 1623
    invoke-virtual {v3}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 1624
    .line 1625
    .line 1626
    move-result v4

    .line 1627
    :try_start_3
    iget-object v5, v2, Lׅ/p11;->X:Lׅ/ft0;

    .line 1628
    .line 1629
    if-eqz v5, :cond_57

    .line 1630
    .line 1631
    invoke-virtual {v2, v8, v10}, Lׅ/p11;->B(Lׅ/z22;Z)Landroid/support/v4/media/session/х;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v6

    .line 1635
    if-eqz v4, :cond_56

    .line 1636
    .line 1637
    if-eq v4, v9, :cond_55

    .line 1638
    .line 1639
    goto :goto_17

    .line 1640
    :cond_55
    const/4 v7, 0x3

    .line 1641
    :cond_56
    :goto_17
    int-to-long v11, v0

    .line 1642
    invoke-virtual {v2}, Lׅ/p11;->A()F

    .line 1643
    .line 1644
    .line 1645
    move-result v0

    .line 1646
    invoke-virtual {v6, v7, v11, v12, v0}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 1647
    .line 1648
    .line 1649
    invoke-virtual {v6}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 1650
    .line 1651
    .line 1652
    move-result-object v0

    .line 1653
    iput-object v0, v2, Lׅ/p11;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 1654
    .line 1655
    invoke-virtual {v5, v0}, Lׅ/ft0;->G(Landroid/support/v4/media/session/PlaybackStateCompat;)V

    .line 1656
    .line 1657
    .line 1658
    iget-object v0, v3, Lcom/auris/audioplayer/player/PlayerServiceCore;->O:Lׅ/k21;

    .line 1659
    .line 1660
    const/16 v2, 0x1f

    .line 1661
    .line 1662
    invoke-virtual {v0, v2, v10, v10, v8}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v2

    .line 1666
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 1667
    .line 1668
    .line 1669
    goto :goto_18

    .line 1670
    :catchall_3
    move-exception v0

    .line 1671
    const-string v2, "PSMediaSessionHelper"

    .line 1672
    .line 1673
    const-string v3, ""

    .line 1674
    .line 1675
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1676
    .line 1677
    .line 1678
    :cond_57
    :goto_18
    iget-object v0, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1679
    .line 1680
    invoke-virtual {v0, v10, v10}, Lׅ/p21;->o(IZ)V

    .line 1681
    .line 1682
    .line 1683
    goto/16 :goto_1e

    .line 1684
    .line 1685
    :pswitch_1d
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->e:Lׅ/p21;

    .line 1686
    .line 1687
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1688
    .line 1689
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.player.PSTrackSession"

    .line 1690
    .line 1691
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1692
    .line 1693
    .line 1694
    check-cast v2, Lׅ/r21;

    .line 1695
    .line 1696
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 1697
    .line 1698
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1699
    .line 1700
    iput-boolean v10, v1, Lׅ/p21;->p:Z

    .line 1701
    .line 1702
    iget-object v4, v1, Lׅ/p21;->у:Lׅ/r21;

    .line 1703
    .line 1704
    if-eqz v4, :cond_58

    .line 1705
    .line 1706
    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1707
    .line 1708
    .line 1709
    move-result v6

    .line 1710
    if-eqz v6, :cond_58

    .line 1711
    .line 1712
    iget v6, v4, Lׅ/r21;->A:I

    .line 1713
    .line 1714
    if-ne v6, v7, :cond_58

    .line 1715
    .line 1716
    move-object v6, v4

    .line 1717
    goto :goto_19

    .line 1718
    :cond_58
    iget-object v6, v1, Lׅ/p21;->y:Lׅ/r21;

    .line 1719
    .line 1720
    if-nez v6, :cond_59

    .line 1721
    .line 1722
    goto/16 :goto_1e

    .line 1723
    .line 1724
    :cond_59
    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1725
    .line 1726
    .line 1727
    move-result v2

    .line 1728
    if-nez v2, :cond_5a

    .line 1729
    .line 1730
    goto/16 :goto_1e

    .line 1731
    .line 1732
    :cond_5a
    :goto_19
    iget-object v2, v6, Lׅ/r21;->В:Lׅ/z22;

    .line 1733
    .line 1734
    invoke-virtual {v1, v2}, Lׅ/p21;->b(Lׅ/z22;)V

    .line 1735
    .line 1736
    .line 1737
    iput v0, v2, Lׅ/z22;->c0:I

    .line 1738
    .line 1739
    iput v10, v1, Lׅ/p21;->K:I

    .line 1740
    .line 1741
    iget-object v0, v1, Lׅ/p21;->x:Lׅ/z11;

    .line 1742
    .line 1743
    if-eqz v0, :cond_5c

    .line 1744
    .line 1745
    const-string v11, ""

    .line 1746
    .line 1747
    const-string v12, "RNPUpdater"

    .line 1748
    .line 1749
    iget-object v13, v2, Lׅ/z22;->Y:Lׅ/tf1;

    .line 1750
    .line 1751
    invoke-virtual {v13}, Lׅ/uf1;->s1()Z

    .line 1752
    .line 1753
    .line 1754
    move-result v13

    .line 1755
    if-eqz v13, :cond_5b

    .line 1756
    .line 1757
    goto :goto_1b

    .line 1758
    :cond_5b
    :try_start_4
    iget-object v0, v0, Lׅ/z11;->Х:Ljava/lang/Object;

    .line 1759
    .line 1760
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 1761
    .line 1762
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1763
    .line 1764
    .line 1765
    move-result-wide v13

    .line 1766
    invoke-virtual {v0, v9, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1767
    .line 1768
    .line 1769
    iget-wide v13, v2, Lׅ/z22;->В:J

    .line 1770
    .line 1771
    invoke-virtual {v0, v7, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 1772
    .line 1773
    .line 1774
    :try_start_5
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteDiskIOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 1775
    .line 1776
    .line 1777
    goto :goto_1b

    .line 1778
    :catchall_4
    move-exception v0

    .line 1779
    goto :goto_1a

    .line 1780
    :catch_0
    move-exception v0

    .line 1781
    :try_start_6
    invoke-static {v12, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1782
    .line 1783
    .line 1784
    goto :goto_1b

    .line 1785
    :goto_1a
    invoke-static {v12, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1786
    .line 1787
    .line 1788
    :cond_5c
    :goto_1b
    iget-object v0, v2, Lׅ/z22;->r:[F

    .line 1789
    .line 1790
    if-eqz v0, :cond_5d

    .line 1791
    .line 1792
    const/4 v0, 0x1

    .line 1793
    goto :goto_1c

    .line 1794
    :cond_5d
    const/4 v0, 0x0

    .line 1795
    :goto_1c
    invoke-virtual {v2}, Lׅ/z22;->Р()Z

    .line 1796
    .line 1797
    .line 1798
    move-result v7

    .line 1799
    if-eqz v7, :cond_5f

    .line 1800
    .line 1801
    if-nez v0, :cond_5f

    .line 1802
    .line 1803
    iget-object v0, v1, Lׅ/p21;->В:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 1804
    .line 1805
    iget-object v7, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->Р:Lcom/auris/widget/StateBus;

    .line 1806
    .line 1807
    const v11, 0x7f0d015f

    .line 1808
    .line 1809
    .line 1810
    invoke-interface {v7, v11}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 1811
    .line 1812
    .line 1813
    move-result v7

    .line 1814
    if-lez v7, :cond_5e

    .line 1815
    .line 1816
    invoke-virtual {v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->K()Lׅ/sl1;

    .line 1817
    .line 1818
    .line 1819
    move-result-object v7

    .line 1820
    iget-object v11, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 1821
    .line 1822
    iget-object v12, v2, Lׅ/z22;->у:Ljava/lang/String;

    .line 1823
    .line 1824
    const-string v13, "r"

    .line 1825
    .line 1826
    invoke-virtual {v7, v11, v12, v13, v8}, Lׅ/sl1;->Р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 1827
    .line 1828
    .line 1829
    move-result-object v7

    .line 1830
    iget-object v0, v0, Lcom/auris/audioplayer/player/PlayerServiceCore;->l:Lׅ/z11;

    .line 1831
    .line 1832
    if-eqz v0, :cond_5f

    .line 1833
    .line 1834
    invoke-virtual {v0, v2, v7}, Lׅ/z11;->В(Lׅ/z22;Landroid/os/ParcelFileDescriptor;)V

    .line 1835
    .line 1836
    .line 1837
    goto :goto_1d

    .line 1838
    :cond_5e
    iput-boolean v9, v1, Lׅ/p21;->p:Z

    .line 1839
    .line 1840
    :cond_5f
    :goto_1d
    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1841
    .line 1842
    .line 1843
    move-result v0

    .line 1844
    if-eqz v0, :cond_60

    .line 1845
    .line 1846
    invoke-virtual {v1, v10}, Lׅ/p21;->K(I)Z

    .line 1847
    .line 1848
    .line 1849
    goto :goto_1e

    .line 1850
    :cond_60
    and-int/lit8 v0, v3, 0xf

    .line 1851
    .line 1852
    invoke-virtual {v1, v6, v9, v0}, Lׅ/p21;->х(Lׅ/r21;ZI)Z

    .line 1853
    .line 1854
    .line 1855
    :cond_61
    :goto_1e
    return-void

    .line 1856
    nop

    .line 1857
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_0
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
        :pswitch_0
        :pswitch_d
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
