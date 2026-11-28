.class public final Lׅ/h11;
.super Lׅ/bt;
.source "_"


# direct methods
.method public static B(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 2
    .line 3
    iget v0, p0, Landroid/os/Message;->arg1:I

    .line 4
    .line 5
    iget-boolean v1, p1, Lׅ/t01;->x:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget p1, p1, Lׅ/t01;->y:I

    .line 10
    .line 11
    if-ne v0, p1, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    iget p1, p0, Landroid/os/Message;->what:I

    .line 16
    .line 17
    iget p0, p0, Landroid/os/Message;->arg1:I

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v1, "handleMessage REJECTED stale pipeline run msg.what="

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p1, " runId="

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string p1, "PSServiceHandler"

    .line 42
    .line 43
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    return p0
.end method


# virtual methods
.method public final В(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 20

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
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    const/high16 v6, 0x40000

    .line 12
    .line 13
    const/4 v7, -0x1

    .line 14
    const/16 v8, 0xf

    .line 15
    .line 16
    const/4 v9, 0x2

    .line 17
    const/4 v10, 0x0

    .line 18
    const/4 v11, 0x1

    .line 19
    const/4 v12, 0x0

    .line 20
    packed-switch v2, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    :pswitch_0
    goto/16 :goto_1e

    .line 24
    .line 25
    :pswitch_1
    invoke-static/range {p1 .. p2}, Lׅ/h11;->B(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_63

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с()V

    .line 32
    .line 33
    .line 34
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 35
    .line 36
    iput-boolean v12, v0, Lׅ/s01;->K:Z

    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_2
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 40
    .line 41
    iget-boolean v1, v0, Lׅ/c01;->Н:Z

    .line 42
    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    sget-boolean v1, Lׅ/c01;->H:Z

    .line 46
    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-void

    .line 51
    :cond_1
    :goto_0
    iget-object v0, v0, Lׅ/c01;->x:Lׅ/ex0;

    .line 52
    .line 53
    invoke-interface {v0}, Lׅ/ex0;->В()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_3
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    instance-of v2, v0, Landroid/support/v4/media/MediaMetadataCompat;

    .line 65
    .line 66
    if-eqz v2, :cond_63

    .line 67
    .line 68
    :cond_2
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 69
    .line 70
    check-cast v0, Landroid/support/v4/media/MediaMetadataCompat;

    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 77
    .line 78
    invoke-virtual {v1}, Lׅ/o11;->Х()Lׅ/m22;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v4, v2, Lׅ/m01;->X:Lׅ/ls0;

    .line 83
    .line 84
    if-nez v4, :cond_3

    .line 85
    .line 86
    goto/16 :goto_1e

    .line 87
    .line 88
    :cond_3
    :try_start_0
    invoke-virtual {v4, v0}, Lׅ/ls0;->S(Landroid/support/v4/media/MediaMetadataCompat;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    const-string v4, "PSMediaSessionHelper"

    .line 94
    .line 95
    const-string v5, ""

    .line 96
    .line 97
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 98
    .line 99
    .line 100
    :goto_1
    invoke-virtual {v2, v3, v1, v11, v12}, Lׅ/m01;->Х(ILׅ/m22;ZZ)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_1e

    .line 104
    .line 105
    :pswitch_4
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 106
    .line 107
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 108
    .line 109
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 110
    .line 111
    invoke-virtual {v1, v2, v0}, Lׅ/s01;->x(II)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :pswitch_5
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 116
    .line 117
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 118
    .line 119
    invoke-virtual {v1, v10, v6, v0}, Lׅ/o11;->B(Lׅ/q11;II)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_6
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 124
    .line 125
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 126
    .line 127
    invoke-virtual {v1, v0}, Lׅ/o11;->C(I)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :pswitch_7
    invoke-virtual {v1, v12}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->у(Z)V

    .line 132
    .line 133
    .line 134
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 135
    .line 136
    invoke-virtual {v0, v11, v12, v12}, Lׅ/ju;->у(ZZZ)V

    .line 137
    .line 138
    .line 139
    const-string v0, "PlayerServiceCore"

    .line 140
    .line 141
    const-string v1, "UNDUCK"

    .line 142
    .line 143
    const-string v2, "afterFocus"

    .line 144
    .line 145
    invoke-static {v11, v0, v1, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :pswitch_8
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b:Lׅ/d01;

    .line 150
    .line 151
    invoke-virtual {v0, v10}, Lׅ/d01;->В(Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :pswitch_9
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 156
    .line 157
    iget v1, v0, Lׅ/o11;->H:I

    .line 158
    .line 159
    iput v12, v0, Lׅ/o11;->H:I

    .line 160
    .line 161
    iget-object v2, v0, Lׅ/o11;->у:Lׅ/q11;

    .line 162
    .line 163
    if-eqz v2, :cond_63

    .line 164
    .line 165
    iget-object v3, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 166
    .line 167
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v2, v1, v12}, Lׅ/o11;->B(Lׅ/q11;II)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :pswitch_a
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 175
    .line 176
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 177
    .line 178
    if-ne v0, v11, :cond_4

    .line 179
    .line 180
    const/4 v0, 0x1

    .line 181
    goto :goto_2

    .line 182
    :cond_4
    const/4 v0, 0x0

    .line 183
    :goto_2
    iput-boolean v0, v1, Lׅ/jm;->А:Z

    .line 184
    .line 185
    iput v12, v1, Lׅ/jm;->B:I

    .line 186
    .line 187
    iget-object v2, v1, Lׅ/jm;->х:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 190
    .line 191
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-ne v2, v11, :cond_6

    .line 196
    .line 197
    iput-boolean v11, v1, Lׅ/jm;->A:Z

    .line 198
    .line 199
    if-eqz v0, :cond_5

    .line 200
    .line 201
    goto/16 :goto_1e

    .line 202
    .line 203
    :cond_5
    iget-object v0, v1, Lׅ/jm;->х:Ljava/lang/Object;

    .line 204
    .line 205
    move-object v1, v0

    .line 206
    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 207
    .line 208
    const/4 v6, 0x0

    .line 209
    const-string v4, "handleOnSleepTimer"

    .line 210
    .line 211
    const/4 v2, 0x2

    .line 212
    const/4 v3, 0x0

    .line 213
    const/4 v5, 0x1

    .line 214
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_6
    iput-boolean v12, v1, Lׅ/jm;->A:Z

    .line 219
    .line 220
    iget-object v0, v1, Lׅ/jm;->X:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v0, Lcom/maxmpz/widget/StateBus;

    .line 223
    .line 224
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    const v1, 0x7f0d009c

    .line 229
    .line 230
    .line 231
    invoke-interface {v0, v1, v12, v12, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :pswitch_b
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 236
    .line 237
    const-string v1, "PSAudioFocusHelper"

    .line 238
    .line 239
    iget-object v2, v0, Lׅ/zz0;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 240
    .line 241
    invoke-virtual {v0}, Lׅ/zz0;->А()Z

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    if-eqz v3, :cond_7

    .line 246
    .line 247
    goto/16 :goto_1e

    .line 248
    .line 249
    :cond_7
    iget-boolean v3, v0, Lׅ/zz0;->X:Z

    .line 250
    .line 251
    iget-boolean v4, v0, Lׅ/zz0;->y:Z

    .line 252
    .line 253
    iget-object v5, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 254
    .line 255
    invoke-virtual {v5, v11, v11, v12}, Lׅ/ju;->у(ZZZ)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-eq v5, v11, :cond_a

    .line 263
    .line 264
    if-eqz v3, :cond_8

    .line 265
    .line 266
    sget-object v6, Lׅ/p20;->x0:Lׅ/mt1;

    .line 267
    .line 268
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 269
    .line 270
    if-nez v6, :cond_9

    .line 271
    .line 272
    :cond_8
    if-eqz v4, :cond_a

    .line 273
    .line 274
    sget-object v6, Lׅ/p20;->i0:Lׅ/mt1;

    .line 275
    .line 276
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 277
    .line 278
    if-eqz v6, :cond_a

    .line 279
    .line 280
    sget-object v6, Lׅ/p20;->A2:Lׅ/mt1;

    .line 281
    .line 282
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 283
    .line 284
    if-eqz v6, :cond_a

    .line 285
    .line 286
    :cond_9
    const-string v3, "RESUME"

    .line 287
    .line 288
    const-string v4, "after call or audio focus"

    .line 289
    .line 290
    invoke-static {v11, v1, v3, v4}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    const-string v1, "handleResumeAfterPhoneOrFocus"

    .line 294
    .line 295
    invoke-virtual {v2, v11, v12, v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    goto :goto_3

    .line 299
    :cond_a
    const-string v2, "IGNORE"

    .line 300
    .line 301
    sget-object v6, Lׅ/p20;->x0:Lׅ/mt1;

    .line 302
    .line 303
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 304
    .line 305
    sget-object v7, Lׅ/p20;->i0:Lׅ/mt1;

    .line 306
    .line 307
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 308
    .line 309
    sget-object v8, Lׅ/p20;->A2:Lׅ/mt1;

    .line 310
    .line 311
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 312
    .line 313
    new-instance v9, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    const-string v10, "after call or audio focus playState="

    .line 316
    .line 317
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    const-string v5, " wasPausedByPhone="

    .line 324
    .line 325
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    const-string v3, " wasPausedByFocusChange="

    .line 332
    .line 333
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    const-string v3, "  resume_after_call="

    .line 340
    .line 341
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    const-string v3, " af_short="

    .line 348
    .line 349
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    const-string v3, " resume_on_focus="

    .line 356
    .line 357
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-static {v11, v1, v2, v3}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    :goto_3
    iput-boolean v12, v0, Lׅ/zz0;->X:Z

    .line 371
    .line 372
    iput-boolean v12, v0, Lׅ/zz0;->y:Z

    .line 373
    .line 374
    return-void

    .line 375
    :pswitch_c
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 376
    .line 377
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 378
    .line 379
    const-string v2, "PSAudioFocusHelper"

    .line 380
    .line 381
    iget-object v3, v1, Lׅ/zz0;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 382
    .line 383
    iget-boolean v4, v1, Lׅ/zz0;->х:Z

    .line 384
    .line 385
    if-eqz v4, :cond_b

    .line 386
    .line 387
    goto/16 :goto_1e

    .line 388
    .line 389
    :cond_b
    iget-object v4, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 390
    .line 391
    const/16 v5, 0x1c

    .line 392
    .line 393
    invoke-virtual {v4, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 394
    .line 395
    .line 396
    if-eqz v0, :cond_e

    .line 397
    .line 398
    if-eq v0, v11, :cond_c

    .line 399
    .line 400
    if-eq v0, v9, :cond_c

    .line 401
    .line 402
    goto/16 :goto_1e

    .line 403
    .line 404
    :cond_c
    iget-object v0, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 405
    .line 406
    const/16 v4, 0x14

    .line 407
    .line 408
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 409
    .line 410
    .line 411
    iput-boolean v11, v1, Lׅ/zz0;->x:Z

    .line 412
    .line 413
    const-string v0, "call ring/offhook"

    .line 414
    .line 415
    const-string v4, ""

    .line 416
    .line 417
    invoke-static {v11, v2, v0, v4}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    if-ne v0, v11, :cond_d

    .line 425
    .line 426
    invoke-virtual {v1}, Lׅ/zz0;->х()V

    .line 427
    .line 428
    .line 429
    return-void

    .line 430
    :cond_d
    iget-boolean v0, v1, Lׅ/zz0;->y:Z

    .line 431
    .line 432
    if-eqz v0, :cond_63

    .line 433
    .line 434
    iput-boolean v12, v1, Lׅ/zz0;->y:Z

    .line 435
    .line 436
    iput-boolean v11, v1, Lׅ/zz0;->X:Z

    .line 437
    .line 438
    return-void

    .line 439
    :cond_e
    iget-boolean v0, v1, Lׅ/zz0;->x:Z

    .line 440
    .line 441
    if-eqz v0, :cond_63

    .line 442
    .line 443
    iput-boolean v12, v1, Lׅ/zz0;->x:Z

    .line 444
    .line 445
    const-string v0, "call idle"

    .line 446
    .line 447
    iget-boolean v4, v1, Lׅ/zz0;->X:Z

    .line 448
    .line 449
    new-instance v5, Ljava/lang/StringBuilder;

    .line 450
    .line 451
    const-string v6, "wasPausedByPhone="

    .line 452
    .line 453
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    invoke-static {v11, v2, v0, v4}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    iget-object v0, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 467
    .line 468
    invoke-virtual {v0, v11, v11, v12}, Lׅ/ju;->у(ZZZ)V

    .line 469
    .line 470
    .line 471
    iget-boolean v0, v1, Lׅ/zz0;->X:Z

    .line 472
    .line 473
    if-eqz v0, :cond_63

    .line 474
    .line 475
    invoke-virtual {v1}, Lׅ/zz0;->X()V

    .line 476
    .line 477
    .line 478
    return-void

    .line 479
    :pswitch_d
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 480
    .line 481
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 482
    .line 483
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 484
    .line 485
    if-ne v0, v11, :cond_f

    .line 486
    .line 487
    const/4 v0, 0x1

    .line 488
    goto :goto_4

    .line 489
    :cond_f
    const/4 v0, 0x0

    .line 490
    :goto_4
    const-string v3, "ignoreShortAudioFocus"

    .line 491
    .line 492
    const-string v4, "PSAudioFocusHelper"

    .line 493
    .line 494
    iget-object v5, v1, Lׅ/zz0;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 495
    .line 496
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 497
    .line 498
    .line 499
    move-result v6

    .line 500
    invoke-virtual {v1}, Lׅ/zz0;->А()Z

    .line 501
    .line 502
    .line 503
    move-result v8

    .line 504
    const/4 v9, -0x3

    .line 505
    const/16 v10, 0x18

    .line 506
    .line 507
    if-eq v2, v9, :cond_1a

    .line 508
    .line 509
    const/4 v9, -0x2

    .line 510
    if-eq v2, v9, :cond_19

    .line 511
    .line 512
    if-eq v2, v7, :cond_15

    .line 513
    .line 514
    if-eq v2, v11, :cond_10

    .line 515
    .line 516
    goto/16 :goto_1e

    .line 517
    .line 518
    :cond_10
    const-string v0, " wasPausedByFocusChange="

    .line 519
    .line 520
    const-string v2, "AUDIOFOCUS_GAIN"

    .line 521
    .line 522
    iget-boolean v7, v1, Lׅ/zz0;->х:Z

    .line 523
    .line 524
    if-eqz v7, :cond_11

    .line 525
    .line 526
    invoke-static {v11, v4, v2, v3}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    return-void

    .line 530
    :cond_11
    iget-object v3, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 531
    .line 532
    invoke-virtual {v3, v11, v12, v12}, Lׅ/ju;->у(ZZZ)V

    .line 533
    .line 534
    .line 535
    iget-boolean v3, v1, Lׅ/zz0;->X:Z

    .line 536
    .line 537
    if-eqz v3, :cond_12

    .line 538
    .line 539
    sget-object v7, Lׅ/p20;->x0:Lׅ/mt1;

    .line 540
    .line 541
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 542
    .line 543
    if-nez v7, :cond_13

    .line 544
    .line 545
    :cond_12
    iget-boolean v7, v1, Lׅ/zz0;->y:Z

    .line 546
    .line 547
    if-eqz v7, :cond_14

    .line 548
    .line 549
    sget-object v8, Lׅ/p20;->i0:Lׅ/mt1;

    .line 550
    .line 551
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 552
    .line 553
    if-eqz v8, :cond_14

    .line 554
    .line 555
    :cond_13
    iget-boolean v5, v1, Lׅ/zz0;->y:Z

    .line 556
    .line 557
    new-instance v6, Ljava/lang/StringBuilder;

    .line 558
    .line 559
    const-string v7, "=>resume wasPausedByPhone="

    .line 560
    .line 561
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    invoke-static {v11, v4, v2, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v1}, Lׅ/zz0;->X()V

    .line 581
    .line 582
    .line 583
    return-void

    .line 584
    :cond_14
    if-ne v6, v11, :cond_63

    .line 585
    .line 586
    new-instance v1, Ljava/lang/StringBuilder;

    .line 587
    .line 588
    const-string v6, "=>unduck wasPausedByPhone="

    .line 589
    .line 590
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 594
    .line 595
    .line 596
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 600
    .line 601
    .line 602
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    invoke-static {v11, v4, v2, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    iget-object v0, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 610
    .line 611
    sget v1, Lׅ/a01;->A:I

    .line 612
    .line 613
    int-to-long v1, v1

    .line 614
    invoke-virtual {v0, v10, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 615
    .line 616
    .line 617
    return-void

    .line 618
    :cond_15
    const-string v0, "AUDIOFOCUS_LOSS"

    .line 619
    .line 620
    if-ne v6, v11, :cond_18

    .line 621
    .line 622
    if-eqz v8, :cond_16

    .line 623
    .line 624
    const-string v2, "inPhone"

    .line 625
    .line 626
    invoke-static {v11, v4, v0, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v1}, Lׅ/zz0;->х()V

    .line 630
    .line 631
    .line 632
    return-void

    .line 633
    :cond_16
    sget-object v2, Lׅ/p20;->h0:Lׅ/mt1;

    .line 634
    .line 635
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 636
    .line 637
    if-eqz v2, :cond_17

    .line 638
    .line 639
    const-string v2, "pausePlaying af_permanent"

    .line 640
    .line 641
    invoke-static {v11, v4, v0, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    iget-object v5, v1, Lׅ/zz0;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 645
    .line 646
    const/4 v10, 0x0

    .line 647
    const-string v8, "AUDIOFOCUS_LOSS"

    .line 648
    .line 649
    const/4 v6, 0x4

    .line 650
    const/4 v7, 0x0

    .line 651
    const/4 v9, 0x1

    .line 652
    invoke-virtual/range {v5 .. v10}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 653
    .line 654
    .line 655
    return-void

    .line 656
    :cond_17
    iget-object v1, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 657
    .line 658
    invoke-virtual {v1, v11, v12, v12}, Lׅ/ju;->у(ZZZ)V

    .line 659
    .line 660
    .line 661
    const-string v1, "IGNORE !inPhone && !af_permanent"

    .line 662
    .line 663
    invoke-static {v11, v4, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    return-void

    .line 667
    :cond_18
    const-string v1, "IGNORE !playing"

    .line 668
    .line 669
    invoke-static {v11, v4, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    return-void

    .line 673
    :cond_19
    invoke-virtual {v1, v2, v6, v0, v8}, Lׅ/zz0;->B(IIZZ)V

    .line 674
    .line 675
    .line 676
    return-void

    .line 677
    :cond_1a
    const-string v7, "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK"

    .line 678
    .line 679
    iget-boolean v9, v1, Lׅ/zz0;->х:Z

    .line 680
    .line 681
    if-eqz v9, :cond_1b

    .line 682
    .line 683
    invoke-static {v11, v4, v7, v3}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    return-void

    .line 687
    :cond_1b
    sget-object v3, Lׅ/p20;->i0:Lׅ/mt1;

    .line 688
    .line 689
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 690
    .line 691
    if-eqz v3, :cond_1c

    .line 692
    .line 693
    sget-object v3, Lׅ/p20;->j0:Lׅ/mt1;

    .line 694
    .line 695
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 696
    .line 697
    if-eqz v3, :cond_1c

    .line 698
    .line 699
    if-ne v6, v11, :cond_1c

    .line 700
    .line 701
    iget-boolean v3, v1, Lׅ/zz0;->Х:Z

    .line 702
    .line 703
    if-nez v3, :cond_1c

    .line 704
    .line 705
    iget-object v0, v5, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 706
    .line 707
    invoke-virtual {v0, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v5, v11}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->у(Z)V

    .line 711
    .line 712
    .line 713
    const-string v0, "duckPlaying"

    .line 714
    .line 715
    invoke-static {v11, v4, v7, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 716
    .line 717
    .line 718
    return-void

    .line 719
    :cond_1c
    invoke-virtual {v1, v2, v6, v0, v8}, Lׅ/zz0;->B(IIZZ)V

    .line 720
    .line 721
    .line 722
    return-void

    .line 723
    :pswitch_e
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 724
    .line 725
    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 726
    .line 727
    .line 728
    return-void

    .line 729
    :pswitch_f
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 730
    .line 731
    iget-boolean v0, v0, Lׅ/c01;->Н:Z

    .line 732
    .line 733
    if-nez v0, :cond_63

    .line 734
    .line 735
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->х()V

    .line 736
    .line 737
    .line 738
    return-void

    .line 739
    :pswitch_10
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 740
    .line 741
    iget-boolean v0, v0, Lׅ/c01;->Н:Z

    .line 742
    .line 743
    if-eqz v0, :cond_1d

    .line 744
    .line 745
    goto/16 :goto_1e

    .line 746
    .line 747
    :cond_1d
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 748
    .line 749
    monitor-enter v2

    .line 750
    :try_start_1
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->s:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 751
    .line 752
    if-eqz v0, :cond_1e

    .line 753
    .line 754
    monitor-exit v2

    .line 755
    return-void

    .line 756
    :cond_1e
    monitor-exit v2

    .line 757
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f()J

    .line 758
    .line 759
    .line 760
    move-result-wide v2

    .line 761
    cmp-long v0, v2, v4

    .line 762
    .line 763
    if-lez v0, :cond_1f

    .line 764
    .line 765
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 766
    .line 767
    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 768
    .line 769
    .line 770
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 771
    .line 772
    invoke-virtual {v0, v8, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 773
    .line 774
    .line 775
    return-void

    .line 776
    :cond_1f
    sget-object v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->J:Lׅ/ta0;

    .line 777
    .line 778
    monitor-enter v2

    .line 779
    :try_start_2
    sget-object v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 780
    .line 781
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 782
    .line 783
    .line 784
    move-result v0

    .line 785
    if-eqz v0, :cond_20

    .line 786
    .line 787
    sput-object v10, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 788
    .line 789
    goto :goto_5

    .line 790
    :catchall_1
    move-exception v0

    .line 791
    goto :goto_6

    .line 792
    :cond_20
    :goto_5
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 793
    .line 794
    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 795
    .line 796
    .line 797
    monitor-exit v2

    .line 798
    return-void

    .line 799
    :goto_6
    monitor-exit v2

    .line 800
    throw v0

    .line 801
    :catchall_2
    move-exception v0

    .line 802
    monitor-exit v2

    .line 803
    throw v0

    .line 804
    :pswitch_11
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->р()V

    .line 805
    .line 806
    .line 807
    return-void

    .line 808
    :pswitch_12
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 809
    .line 810
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 811
    .line 812
    check-cast v0, Ljava/lang/String;

    .line 813
    .line 814
    invoke-virtual {v1, v12}, Lׅ/o11;->x(Z)V

    .line 815
    .line 816
    .line 817
    return-void

    .line 818
    :pswitch_13
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 819
    .line 820
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 821
    .line 822
    check-cast v0, Ljava/lang/String;

    .line 823
    .line 824
    invoke-virtual {v1, v11}, Lׅ/o11;->x(Z)V

    .line 825
    .line 826
    .line 827
    return-void

    .line 828
    :pswitch_14
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->о()V

    .line 829
    .line 830
    .line 831
    return-void

    .line 832
    :pswitch_15
    invoke-static/range {p1 .. p2}, Lׅ/h11;->B(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)Z

    .line 833
    .line 834
    .line 835
    move-result v2

    .line 836
    if-eqz v2, :cond_63

    .line 837
    .line 838
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 839
    .line 840
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.processing.Pipeline2"

    .line 841
    .line 842
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 843
    .line 844
    .line 845
    check-cast v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 846
    .line 847
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->p(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V

    .line 848
    .line 849
    .line 850
    return-void

    .line 851
    :pswitch_16
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 852
    .line 853
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 854
    .line 855
    const-string v3, "null cannot be cast to non-null type kotlin.String"

    .line 856
    .line 857
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 858
    .line 859
    .line 860
    check-cast v0, Ljava/lang/String;

    .line 861
    .line 862
    const-string v3, "Pipeline"

    .line 863
    .line 864
    if-ltz v2, :cond_23

    .line 865
    .line 866
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 867
    .line 868
    invoke-virtual {v4, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 869
    .line 870
    .line 871
    move-result-object v2

    .line 872
    if-eqz v2, :cond_23

    .line 873
    .line 874
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 875
    .line 876
    iget v4, v2, Lׅ/b51;->y:I

    .line 877
    .line 878
    if-eqz v4, :cond_22

    .line 879
    .line 880
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    if-eqz v2, :cond_21

    .line 885
    .line 886
    :goto_7
    move-object v3, v2

    .line 887
    goto :goto_8

    .line 888
    :cond_21
    const-string v2, ""

    .line 889
    .line 890
    goto :goto_7

    .line 891
    :cond_22
    invoke-virtual {v2, v3}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v2

    .line 895
    goto :goto_7

    .line 896
    :cond_23
    :goto_8
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 897
    .line 898
    const v4, 0x7f080271

    .line 899
    .line 900
    .line 901
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 902
    .line 903
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 904
    .line 905
    .line 906
    move-result-object v1

    .line 907
    invoke-static {v3, v1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v1

    .line 911
    const/16 v3, 0x1388

    .line 912
    .line 913
    invoke-static {v2, v12, v1, v0, v3}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 914
    .line 915
    .line 916
    return-void

    .line 917
    :pswitch_17
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 918
    .line 919
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 920
    .line 921
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.player.PipelineInfo"

    .line 922
    .line 923
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    check-cast v0, Lׅ/m31;

    .line 927
    .line 928
    invoke-virtual {v1, v0}, Lׅ/s01;->Н(Lׅ/m31;)V

    .line 929
    .line 930
    .line 931
    return-void

    .line 932
    :pswitch_18
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 933
    .line 934
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 935
    .line 936
    iget-object v2, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 937
    .line 938
    invoke-virtual {v1}, Lׅ/o11;->Н()V

    .line 939
    .line 940
    .line 941
    iget-object v4, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 942
    .line 943
    if-eqz v4, :cond_24

    .line 944
    .line 945
    invoke-virtual {v1, v4, v12, v3}, Lׅ/o11;->х(Lׅ/q11;ZI)Z

    .line 946
    .line 947
    .line 948
    :cond_24
    const/16 v3, 0x8

    .line 949
    .line 950
    const/16 v4, 0x20

    .line 951
    .line 952
    if-eq v0, v3, :cond_27

    .line 953
    .line 954
    if-eq v0, v4, :cond_27

    .line 955
    .line 956
    if-eq v0, v11, :cond_26

    .line 957
    .line 958
    const/4 v2, 0x4

    .line 959
    if-eq v0, v2, :cond_25

    .line 960
    .line 961
    goto/16 :goto_1e

    .line 962
    .line 963
    :cond_25
    invoke-static {v1, v11, v11, v9}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 964
    .line 965
    .line 966
    return-void

    .line 967
    :cond_26
    invoke-static {v1, v11, v11, v9}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 968
    .line 969
    .line 970
    return-void

    .line 971
    :cond_27
    const-string v3, "PSTrackManager"

    .line 972
    .line 973
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 974
    .line 975
    .line 976
    move-result-object v5

    .line 977
    invoke-static {v0, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v5

    .line 981
    const-string v6, "handleOnPipelineStopped => PENDING_END_DSP_FAILURE/PENDING_END_OUTPUT_FAILURE pendingEnd=0x"

    .line 982
    .line 983
    invoke-static {v6, v5, v3}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 984
    .line 985
    .line 986
    if-ne v0, v4, :cond_2d

    .line 987
    .line 988
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 989
    .line 990
    iget-object v3, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 991
    .line 992
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 993
    .line 994
    iget-object v4, v4, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 995
    .line 996
    if-eqz v4, :cond_28

    .line 997
    .line 998
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 999
    .line 1000
    .line 1001
    move-result-object v4

    .line 1002
    iget-object v4, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1003
    .line 1004
    iget-object v4, v4, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 1005
    .line 1006
    iget v4, v4, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 1007
    .line 1008
    goto :goto_9

    .line 1009
    :cond_28
    const/4 v4, -0x1

    .line 1010
    :goto_9
    if-eq v4, v7, :cond_2b

    .line 1011
    .line 1012
    invoke-virtual {v3, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v4

    .line 1016
    if-eqz v4, :cond_2b

    .line 1017
    .line 1018
    iget v4, v4, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 1019
    .line 1020
    invoke-virtual {v3, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v3

    .line 1024
    if-eqz v3, :cond_2b

    .line 1025
    .line 1026
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1027
    .line 1028
    iget v5, v3, Lׅ/b51;->y:I

    .line 1029
    .line 1030
    if-eqz v5, :cond_2a

    .line 1031
    .line 1032
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v3

    .line 1036
    if-eqz v3, :cond_29

    .line 1037
    .line 1038
    :goto_a
    move-object v10, v3

    .line 1039
    goto :goto_b

    .line 1040
    :cond_29
    const-string v3, ""

    .line 1041
    .line 1042
    goto :goto_a

    .line 1043
    :cond_2a
    invoke-virtual {v3, v4}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v3

    .line 1047
    goto :goto_a

    .line 1048
    :cond_2b
    :goto_b
    if-nez v10, :cond_2c

    .line 1049
    .line 1050
    const v3, 0x7f080a51

    .line 1051
    .line 1052
    .line 1053
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 1054
    .line 1055
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v10

    .line 1059
    :cond_2c
    new-array v3, v11, [Ljava/lang/Object;

    .line 1060
    .line 1061
    aput-object v10, v3, v12

    .line 1062
    .line 1063
    const v4, 0x7f0804b6

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v0, v4, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v10

    .line 1070
    :cond_2d
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1071
    .line 1072
    const v3, 0x7f0d015d

    .line 1073
    .line 1074
    .line 1075
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v0

    .line 1079
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1080
    .line 1081
    const v3, 0x7f080275

    .line 1082
    .line 1083
    .line 1084
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v2

    .line 1088
    new-array v3, v9, [Ljava/lang/CharSequence;

    .line 1089
    .line 1090
    aput-object v2, v3, v12

    .line 1091
    .line 1092
    aput-object v10, v3, v11

    .line 1093
    .line 1094
    const v2, 0x7f0d0056

    .line 1095
    .line 1096
    .line 1097
    invoke-interface {v0, v2, v12, v12, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1098
    .line 1099
    .line 1100
    const/4 v0, 0x6

    .line 1101
    invoke-static {v1, v11, v12, v0}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 1102
    .line 1103
    .line 1104
    return-void

    .line 1105
    :pswitch_19
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1106
    .line 1107
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1108
    .line 1109
    const-string v4, "null cannot be cast to non-null type com.maxmpz.audioplayer.player.PSTrackSession"

    .line 1110
    .line 1111
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1112
    .line 1113
    .line 1114
    check-cast v2, Lׅ/q11;

    .line 1115
    .line 1116
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1117
    .line 1118
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1119
    .line 1120
    .line 1121
    const/high16 v4, 0xf0000

    .line 1122
    .line 1123
    and-int/2addr v4, v0

    .line 1124
    and-int/2addr v0, v8

    .line 1125
    invoke-virtual {v2, v10, v12}, Lׅ/q11;->B(Landroid/os/ParcelFileDescriptor;I)V

    .line 1126
    .line 1127
    .line 1128
    iget-object v5, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 1129
    .line 1130
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1131
    .line 1132
    .line 1133
    move-result v5

    .line 1134
    if-eqz v5, :cond_30

    .line 1135
    .line 1136
    if-eq v4, v6, :cond_2f

    .line 1137
    .line 1138
    if-eq v4, v3, :cond_2e

    .line 1139
    .line 1140
    goto/16 :goto_1e

    .line 1141
    .line 1142
    :cond_2e
    invoke-virtual {v1, v2, v12, v0}, Lׅ/o11;->х(Lׅ/q11;ZI)Z

    .line 1143
    .line 1144
    .line 1145
    return-void

    .line 1146
    :cond_2f
    invoke-virtual {v1, v2, v12, v0}, Lׅ/o11;->х(Lׅ/q11;ZI)Z

    .line 1147
    .line 1148
    .line 1149
    move-result v0

    .line 1150
    if-eqz v0, :cond_63

    .line 1151
    .line 1152
    iput v4, v1, Lׅ/o11;->H:I

    .line 1153
    .line 1154
    iget-object v0, v1, Lׅ/o11;->А:Lׅ/h11;

    .line 1155
    .line 1156
    const/16 v1, 0x16

    .line 1157
    .line 1158
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v1

    .line 1162
    const-wide/16 v2, 0x1f4

    .line 1163
    .line 1164
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1165
    .line 1166
    .line 1167
    return-void

    .line 1168
    :cond_30
    iget-object v0, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 1169
    .line 1170
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1171
    .line 1172
    .line 1173
    move-result v0

    .line 1174
    if-eqz v0, :cond_33

    .line 1175
    .line 1176
    invoke-virtual {v1}, Lׅ/o11;->Н()V

    .line 1177
    .line 1178
    .line 1179
    iget-object v0, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 1180
    .line 1181
    if-nez v0, :cond_32

    .line 1182
    .line 1183
    const/high16 v0, 0x20000

    .line 1184
    .line 1185
    if-eq v4, v0, :cond_31

    .line 1186
    .line 1187
    goto :goto_c

    .line 1188
    :cond_31
    invoke-virtual {v1, v2, v4, v12}, Lׅ/o11;->B(Lׅ/q11;II)V

    .line 1189
    .line 1190
    .line 1191
    return-void

    .line 1192
    :cond_32
    :goto_c
    if-ne v4, v6, :cond_63

    .line 1193
    .line 1194
    invoke-virtual {v1, v2, v4, v12}, Lׅ/o11;->B(Lׅ/q11;II)V

    .line 1195
    .line 1196
    .line 1197
    return-void

    .line 1198
    :cond_33
    invoke-virtual {v2}, Lׅ/q11;->В()V

    .line 1199
    .line 1200
    .line 1201
    return-void

    .line 1202
    :pswitch_1a
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1203
    .line 1204
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1205
    .line 1206
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.player.PSTrackSession"

    .line 1207
    .line 1208
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1209
    .line 1210
    .line 1211
    check-cast v2, Lׅ/q11;

    .line 1212
    .line 1213
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1214
    .line 1215
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1216
    .line 1217
    .line 1218
    iget-object v3, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 1219
    .line 1220
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1221
    .line 1222
    .line 1223
    move-result v3

    .line 1224
    if-nez v3, :cond_34

    .line 1225
    .line 1226
    iget-object v3, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 1227
    .line 1228
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1229
    .line 1230
    .line 1231
    move-result v3

    .line 1232
    if-nez v3, :cond_34

    .line 1233
    .line 1234
    iget-object v3, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 1235
    .line 1236
    if-eqz v3, :cond_34

    .line 1237
    .line 1238
    goto/16 :goto_1e

    .line 1239
    .line 1240
    :cond_34
    invoke-virtual {v1}, Lׅ/o11;->Н()V

    .line 1241
    .line 1242
    .line 1243
    and-int/lit8 v3, v0, 0xf

    .line 1244
    .line 1245
    if-eq v3, v11, :cond_35

    .line 1246
    .line 1247
    if-ne v3, v9, :cond_63

    .line 1248
    .line 1249
    :cond_35
    iget-object v3, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 1250
    .line 1251
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1252
    .line 1253
    .line 1254
    move-result v3

    .line 1255
    if-nez v3, :cond_36

    .line 1256
    .line 1257
    iget-object v3, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 1258
    .line 1259
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1260
    .line 1261
    .line 1262
    move-result v3

    .line 1263
    if-nez v3, :cond_37

    .line 1264
    .line 1265
    :cond_36
    iget-object v3, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 1266
    .line 1267
    if-eqz v3, :cond_37

    .line 1268
    .line 1269
    goto/16 :goto_1e

    .line 1270
    .line 1271
    :cond_37
    and-int/lit8 v0, v0, -0x10

    .line 1272
    .line 1273
    invoke-virtual {v1, v2, v0, v12}, Lׅ/o11;->B(Lׅ/q11;II)V

    .line 1274
    .line 1275
    .line 1276
    return-void

    .line 1277
    :pswitch_1b
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1278
    .line 1279
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1280
    .line 1281
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.processing.Pipeline2"

    .line 1282
    .line 1283
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1284
    .line 1285
    .line 1286
    check-cast v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 1287
    .line 1288
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1289
    .line 1290
    .line 1291
    const/high16 v0, 0x200000

    .line 1292
    .line 1293
    and-int/2addr v0, v2

    .line 1294
    if-eqz v0, :cond_38

    .line 1295
    .line 1296
    const/4 v0, 0x1

    .line 1297
    goto :goto_d

    .line 1298
    :cond_38
    const/4 v0, 0x0

    .line 1299
    :goto_d
    const/high16 v3, 0x400000

    .line 1300
    .line 1301
    and-int/2addr v2, v3

    .line 1302
    if-eqz v2, :cond_39

    .line 1303
    .line 1304
    const/4 v2, 0x1

    .line 1305
    goto :goto_e

    .line 1306
    :cond_39
    const/4 v2, 0x0

    .line 1307
    :goto_e
    if-eqz v0, :cond_3a

    .line 1308
    .line 1309
    const/4 v3, 0x2

    .line 1310
    goto :goto_f

    .line 1311
    :cond_3a
    const/4 v3, 0x1

    .line 1312
    :goto_f
    if-eqz v0, :cond_3b

    .line 1313
    .line 1314
    if-nez v2, :cond_3b

    .line 1315
    .line 1316
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 1317
    .line 1318
    if-eqz v4, :cond_3b

    .line 1319
    .line 1320
    iget-object v4, v4, Lׅ/q01;->х:Lׅ/v8;

    .line 1321
    .line 1322
    invoke-virtual {v4, v11}, Landroid/os/Handler;->removeMessages(I)V

    .line 1323
    .line 1324
    .line 1325
    :cond_3b
    if-nez v0, :cond_3c

    .line 1326
    .line 1327
    if-eqz v2, :cond_3d

    .line 1328
    .line 1329
    :cond_3c
    if-eqz v0, :cond_4b

    .line 1330
    .line 1331
    if-eqz v2, :cond_4b

    .line 1332
    .line 1333
    :cond_3d
    const/16 v4, 0x17

    .line 1334
    .line 1335
    if-eqz v0, :cond_40

    .line 1336
    .line 1337
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 1338
    .line 1339
    iget-boolean v6, v5, Lׅ/n11;->К:Z

    .line 1340
    .line 1341
    if-nez v6, :cond_3f

    .line 1342
    .line 1343
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1344
    .line 1345
    if-ge v6, v4, :cond_3e

    .line 1346
    .line 1347
    goto :goto_10

    .line 1348
    :cond_3e
    iget-object v4, v5, Lׅ/n11;->А:Lׅ/m11;

    .line 1349
    .line 1350
    if-eqz v4, :cond_43

    .line 1351
    .line 1352
    invoke-virtual {v4}, Lׅ/m11;->Х()V

    .line 1353
    .line 1354
    .line 1355
    goto :goto_11

    .line 1356
    :cond_3f
    :goto_10
    invoke-virtual {v5}, Lׅ/n11;->А()V

    .line 1357
    .line 1358
    .line 1359
    goto :goto_11

    .line 1360
    :cond_40
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 1361
    .line 1362
    iget-boolean v6, v5, Lׅ/n11;->у:Z

    .line 1363
    .line 1364
    if-eqz v6, :cond_43

    .line 1365
    .line 1366
    iget-boolean v6, v5, Lׅ/n11;->K:Z

    .line 1367
    .line 1368
    if-nez v6, :cond_43

    .line 1369
    .line 1370
    iget-boolean v6, v5, Lׅ/n11;->Н:Z

    .line 1371
    .line 1372
    if-nez v6, :cond_43

    .line 1373
    .line 1374
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1375
    .line 1376
    if-ge v6, v4, :cond_41

    .line 1377
    .line 1378
    goto :goto_11

    .line 1379
    :cond_41
    invoke-virtual {v5}, Lׅ/n11;->B()Lׅ/m11;

    .line 1380
    .line 1381
    .line 1382
    move-result-object v4

    .line 1383
    if-eqz v4, :cond_43

    .line 1384
    .line 1385
    iget-boolean v5, v4, Lׅ/m11;->х:Z

    .line 1386
    .line 1387
    if-eqz v5, :cond_42

    .line 1388
    .line 1389
    goto :goto_11

    .line 1390
    :cond_42
    iput-boolean v11, v4, Lׅ/m11;->х:Z

    .line 1391
    .line 1392
    invoke-virtual {v4}, Lׅ/m11;->B()V

    .line 1393
    .line 1394
    .line 1395
    :cond_43
    :goto_11
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1396
    .line 1397
    iget-object v5, v4, Lׅ/o11;->у:Lׅ/q11;

    .line 1398
    .line 1399
    if-eqz v5, :cond_44

    .line 1400
    .line 1401
    iget-object v4, v5, Lׅ/q11;->В:Lׅ/m22;

    .line 1402
    .line 1403
    goto :goto_12

    .line 1404
    :cond_44
    iget-object v4, v4, Lׅ/o11;->y:Lׅ/q11;

    .line 1405
    .line 1406
    if-eqz v4, :cond_45

    .line 1407
    .line 1408
    iget-object v4, v4, Lׅ/q11;->В:Lׅ/m22;

    .line 1409
    .line 1410
    goto :goto_12

    .line 1411
    :cond_45
    move-object v4, v10

    .line 1412
    :goto_12
    if-nez v0, :cond_46

    .line 1413
    .line 1414
    if-eqz v4, :cond_46

    .line 1415
    .line 1416
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 1417
    .line 1418
    iget-object v6, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->о:Lׅ/e01;

    .line 1419
    .line 1420
    iget-object v13, v5, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1421
    .line 1422
    iget-object v13, v13, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 1423
    .line 1424
    invoke-virtual {v13, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 1425
    .line 1426
    .line 1427
    iget-object v8, v5, Lׅ/c01;->x:Lׅ/ex0;

    .line 1428
    .line 1429
    invoke-interface {v8, v4}, Lׅ/ex0;->х(Lׅ/m22;)V

    .line 1430
    .line 1431
    .line 1432
    sput-boolean v11, Lׅ/c01;->H:Z

    .line 1433
    .line 1434
    iput-boolean v11, v5, Lׅ/c01;->Н:Z

    .line 1435
    .line 1436
    invoke-virtual {v5}, Lׅ/c01;->X()V

    .line 1437
    .line 1438
    .line 1439
    invoke-virtual {v6, v9}, Landroid/os/Handler;->removeMessages(I)V

    .line 1440
    .line 1441
    .line 1442
    :cond_46
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 1443
    .line 1444
    const v6, 0x7f0d0097

    .line 1445
    .line 1446
    .line 1447
    invoke-interface {v5, v6, v3, v12, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1448
    .line 1449
    .line 1450
    if-nez v4, :cond_47

    .line 1451
    .line 1452
    goto :goto_13

    .line 1453
    :cond_47
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1454
    .line 1455
    invoke-virtual {v5, v4}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 1456
    .line 1457
    .line 1458
    move-result v7

    .line 1459
    :goto_13
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1460
    .line 1461
    if-eqz v5, :cond_48

    .line 1462
    .line 1463
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

    .line 1464
    .line 1465
    .line 1466
    move-result v6

    .line 1467
    invoke-virtual {v5, v9}, Landroid/os/Handler;->removeMessages(I)V

    .line 1468
    .line 1469
    .line 1470
    invoke-virtual {v5, v9, v3, v7, v4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v4

    .line 1474
    int-to-long v6, v6

    .line 1475
    invoke-virtual {v5, v4, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1476
    .line 1477
    .line 1478
    :cond_48
    if-eqz v0, :cond_49

    .line 1479
    .line 1480
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 1481
    .line 1482
    invoke-virtual {v4, v12}, Lׅ/c01;->B(Z)V

    .line 1483
    .line 1484
    .line 1485
    goto :goto_14

    .line 1486
    :cond_49
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 1487
    .line 1488
    iget v5, v4, Lׅ/jm;->B:I

    .line 1489
    .line 1490
    if-eqz v5, :cond_4a

    .line 1491
    .line 1492
    iget-boolean v6, v4, Lׅ/jm;->А:Z

    .line 1493
    .line 1494
    invoke-virtual {v4, v5, v6}, Lׅ/jm;->B(IZ)V

    .line 1495
    .line 1496
    .line 1497
    :cond_4a
    :goto_14
    invoke-static {}, Lׅ/s21;->m()Z

    .line 1498
    .line 1499
    .line 1500
    move-result v4

    .line 1501
    if-eqz v4, :cond_4d

    .line 1502
    .line 1503
    xor-int/lit8 v4, v0, 0x1

    .line 1504
    .line 1505
    iget-object v5, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1506
    .line 1507
    invoke-static {v5, v4}, Lׅ/s21;->R(Landroid/content/Context;Z)V

    .line 1508
    .line 1509
    .line 1510
    goto :goto_15

    .line 1511
    :cond_4b
    if-eqz v0, :cond_4c

    .line 1512
    .line 1513
    if-nez v2, :cond_4c

    .line 1514
    .line 1515
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1516
    .line 1517
    if-eqz v4, :cond_4c

    .line 1518
    .line 1519
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

    .line 1520
    .line 1521
    .line 1522
    move-result v5

    .line 1523
    const/16 v6, 0xc

    .line 1524
    .line 1525
    invoke-virtual {v4, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 1526
    .line 1527
    .line 1528
    invoke-virtual {v4, v6, v12, v12, v10}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v6

    .line 1532
    int-to-long v7, v5

    .line 1533
    invoke-virtual {v4, v6, v7, v8}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1534
    .line 1535
    .line 1536
    :cond_4c
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 1537
    .line 1538
    const v5, 0x7f0d0098

    .line 1539
    .line 1540
    .line 1541
    invoke-interface {v4, v5, v3, v12, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1542
    .line 1543
    .line 1544
    :cond_4d
    :goto_15
    if-nez v2, :cond_4e

    .line 1545
    .line 1546
    iget-object v4, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1547
    .line 1548
    invoke-virtual {v4, v3, v10, v12, v12}, Lׅ/m01;->Х(ILׅ/m22;ZZ)V

    .line 1549
    .line 1550
    .line 1551
    :cond_4e
    iget-object v13, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1552
    .line 1553
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1554
    .line 1555
    .line 1556
    if-nez v0, :cond_4f

    .line 1557
    .line 1558
    if-eqz v2, :cond_50

    .line 1559
    .line 1560
    :cond_4f
    if-eqz v0, :cond_51

    .line 1561
    .line 1562
    if-eqz v2, :cond_51

    .line 1563
    .line 1564
    :cond_50
    invoke-virtual {v13, v12, v12}, Lׅ/o11;->o(IZ)V

    .line 1565
    .line 1566
    .line 1567
    :cond_51
    if-eqz v0, :cond_52

    .line 1568
    .line 1569
    if-eqz v2, :cond_52

    .line 1570
    .line 1571
    iget-boolean v2, v13, Lׅ/o11;->Р:Z

    .line 1572
    .line 1573
    if-eqz v2, :cond_52

    .line 1574
    .line 1575
    iput-boolean v12, v13, Lׅ/o11;->Р:Z

    .line 1576
    .line 1577
    const/16 v18, 0x0

    .line 1578
    .line 1579
    const-string v19, "onPausedResumed"

    .line 1580
    .line 1581
    const/4 v14, 0x1

    .line 1582
    const/4 v15, 0x2

    .line 1583
    const/16 v16, 0x0

    .line 1584
    .line 1585
    const/16 v17, 0x4800

    .line 1586
    .line 1587
    invoke-virtual/range {v13 .. v19}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 1588
    .line 1589
    .line 1590
    goto :goto_16

    .line 1591
    :cond_52
    if-nez v0, :cond_53

    .line 1592
    .line 1593
    iput-boolean v12, v13, Lׅ/o11;->Р:Z

    .line 1594
    .line 1595
    iget-object v2, v13, Lׅ/o11;->у:Lׅ/q11;

    .line 1596
    .line 1597
    if-eqz v2, :cond_53

    .line 1598
    .line 1599
    iget v2, v2, Lׅ/q11;->A:I

    .line 1600
    .line 1601
    if-ne v2, v9, :cond_53

    .line 1602
    .line 1603
    iget-object v2, v13, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1604
    .line 1605
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 1606
    .line 1607
    .line 1608
    :cond_53
    :goto_16
    if-nez v0, :cond_63

    .line 1609
    .line 1610
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1611
    .line 1612
    iget-object v1, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 1613
    .line 1614
    if-eqz v1, :cond_63

    .line 1615
    .line 1616
    invoke-virtual {v0, v1, v12}, Lׅ/s01;->у(Lcom/maxmpz/audioplayer/processing/Pipeline2;I)Z

    .line 1617
    .line 1618
    .line 1619
    return-void

    .line 1620
    :pswitch_1c
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1621
    .line 1622
    invoke-virtual {v0, v10}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 1623
    .line 1624
    .line 1625
    move-result v0

    .line 1626
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 1627
    .line 1628
    const v3, 0x7f0d0099

    .line 1629
    .line 1630
    .line 1631
    invoke-interface {v2, v3, v0, v12, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1632
    .line 1633
    .line 1634
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1635
    .line 1636
    if-eqz v2, :cond_55

    .line 1637
    .line 1638
    iget-wide v6, v2, Lׅ/u10;->r:J

    .line 1639
    .line 1640
    cmp-long v3, v6, v4

    .line 1641
    .line 1642
    if-eqz v3, :cond_54

    .line 1643
    .line 1644
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1645
    .line 1646
    .line 1647
    move-result-wide v3

    .line 1648
    iget-wide v5, v2, Lׅ/u10;->r:J

    .line 1649
    .line 1650
    sub-long/2addr v3, v5

    .line 1651
    const-wide/16 v5, 0x64

    .line 1652
    .line 1653
    cmp-long v7, v3, v5

    .line 1654
    .line 1655
    if-lez v7, :cond_55

    .line 1656
    .line 1657
    :cond_54
    invoke-static {v1, v0}, Lׅ/u10;->К(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V

    .line 1658
    .line 1659
    .line 1660
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1661
    .line 1662
    .line 1663
    move-result-wide v3

    .line 1664
    iput-wide v3, v2, Lׅ/u10;->r:J

    .line 1665
    .line 1666
    :cond_55
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1667
    .line 1668
    iget-object v3, v2, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1669
    .line 1670
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1671
    .line 1672
    .line 1673
    move-result v4

    .line 1674
    :try_start_3
    iget-object v5, v2, Lׅ/m01;->X:Lׅ/ls0;

    .line 1675
    .line 1676
    if-eqz v5, :cond_58

    .line 1677
    .line 1678
    invoke-virtual {v2, v10, v12}, Lׅ/m01;->B(Lׅ/m22;Z)Landroid/support/v4/media/session/х;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v6

    .line 1682
    if-eqz v4, :cond_57

    .line 1683
    .line 1684
    if-eq v4, v11, :cond_56

    .line 1685
    .line 1686
    goto :goto_17

    .line 1687
    :cond_56
    const/4 v9, 0x3

    .line 1688
    :cond_57
    :goto_17
    int-to-long v7, v0

    .line 1689
    invoke-virtual {v2}, Lׅ/m01;->A()F

    .line 1690
    .line 1691
    .line 1692
    move-result v0

    .line 1693
    invoke-virtual {v6, v9, v7, v8, v0}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 1694
    .line 1695
    .line 1696
    invoke-virtual {v6}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 1697
    .line 1698
    .line 1699
    move-result-object v0

    .line 1700
    iput-object v0, v2, Lׅ/m01;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 1701
    .line 1702
    invoke-virtual {v5, v0}, Lׅ/ls0;->T(Landroid/support/v4/media/session/PlaybackStateCompat;)V

    .line 1703
    .line 1704
    .line 1705
    iget-object v0, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 1706
    .line 1707
    const/16 v2, 0x1f

    .line 1708
    .line 1709
    invoke-virtual {v0, v2, v12, v12, v10}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v2

    .line 1713
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 1714
    .line 1715
    .line 1716
    goto :goto_18

    .line 1717
    :catchall_3
    move-exception v0

    .line 1718
    const-string v2, "PSMediaSessionHelper"

    .line 1719
    .line 1720
    const-string v3, ""

    .line 1721
    .line 1722
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1723
    .line 1724
    .line 1725
    :cond_58
    :goto_18
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1726
    .line 1727
    invoke-virtual {v0, v12, v12}, Lׅ/o11;->o(IZ)V

    .line 1728
    .line 1729
    .line 1730
    goto/16 :goto_1e

    .line 1731
    .line 1732
    :pswitch_1d
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1733
    .line 1734
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1735
    .line 1736
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.player.PSTrackSession"

    .line 1737
    .line 1738
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1739
    .line 1740
    .line 1741
    check-cast v2, Lׅ/q11;

    .line 1742
    .line 1743
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 1744
    .line 1745
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1746
    .line 1747
    iget-object v4, v1, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1748
    .line 1749
    iput-boolean v12, v1, Lׅ/o11;->p:Z

    .line 1750
    .line 1751
    iget-object v5, v1, Lׅ/o11;->у:Lׅ/q11;

    .line 1752
    .line 1753
    if-eqz v5, :cond_59

    .line 1754
    .line 1755
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1756
    .line 1757
    .line 1758
    move-result v6

    .line 1759
    if-eqz v6, :cond_59

    .line 1760
    .line 1761
    iget v6, v5, Lׅ/q11;->A:I

    .line 1762
    .line 1763
    if-ne v6, v9, :cond_59

    .line 1764
    .line 1765
    move-object v6, v5

    .line 1766
    goto :goto_19

    .line 1767
    :cond_59
    iget-object v6, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 1768
    .line 1769
    if-nez v6, :cond_5a

    .line 1770
    .line 1771
    goto/16 :goto_1e

    .line 1772
    .line 1773
    :cond_5a
    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1774
    .line 1775
    .line 1776
    move-result v2

    .line 1777
    if-nez v2, :cond_5b

    .line 1778
    .line 1779
    goto/16 :goto_1e

    .line 1780
    .line 1781
    :cond_5b
    :goto_19
    iget-object v2, v6, Lׅ/q11;->В:Lׅ/m22;

    .line 1782
    .line 1783
    invoke-virtual {v1, v2}, Lׅ/o11;->b(Lׅ/m22;)V

    .line 1784
    .line 1785
    .line 1786
    iput v0, v2, Lׅ/m22;->d0:I

    .line 1787
    .line 1788
    iput v12, v1, Lׅ/o11;->K:I

    .line 1789
    .line 1790
    and-int/2addr v3, v8

    .line 1791
    if-ne v3, v11, :cond_5c

    .line 1792
    .line 1793
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 1794
    .line 1795
    .line 1796
    :cond_5c
    iget-object v0, v1, Lׅ/o11;->x:Lׅ/w01;

    .line 1797
    .line 1798
    if-eqz v0, :cond_5e

    .line 1799
    .line 1800
    const-string v7, ""

    .line 1801
    .line 1802
    const-string v8, "RNPUpdater"

    .line 1803
    .line 1804
    iget-object v13, v2, Lׅ/m22;->Z:Lׅ/ie1;

    .line 1805
    .line 1806
    invoke-virtual {v13}, Lׅ/je1;->t1()Z

    .line 1807
    .line 1808
    .line 1809
    move-result v13

    .line 1810
    if-eqz v13, :cond_5d

    .line 1811
    .line 1812
    goto :goto_1b

    .line 1813
    :cond_5d
    :try_start_4
    iget-object v0, v0, Lׅ/w01;->Х:Ljava/lang/Object;

    .line 1814
    .line 1815
    check-cast v0, Landroid/database/sqlite/SQLiteStatement;

    .line 1816
    .line 1817
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1818
    .line 1819
    .line 1820
    move-result-wide v13

    .line 1821
    invoke-virtual {v0, v11, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 1822
    .line 1823
    .line 1824
    iget-wide v13, v2, Lׅ/m22;->В:J

    .line 1825
    .line 1826
    invoke-virtual {v0, v9, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 1827
    .line 1828
    .line 1829
    :try_start_5
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteDiskIOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 1830
    .line 1831
    .line 1832
    goto :goto_1b

    .line 1833
    :catchall_4
    move-exception v0

    .line 1834
    goto :goto_1a

    .line 1835
    :catch_0
    move-exception v0

    .line 1836
    :try_start_6
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1837
    .line 1838
    .line 1839
    goto :goto_1b

    .line 1840
    :goto_1a
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1841
    .line 1842
    .line 1843
    :cond_5e
    :goto_1b
    iget-object v0, v2, Lׅ/m22;->s:[F

    .line 1844
    .line 1845
    if-eqz v0, :cond_5f

    .line 1846
    .line 1847
    const/4 v0, 0x1

    .line 1848
    goto :goto_1c

    .line 1849
    :cond_5f
    const/4 v0, 0x0

    .line 1850
    :goto_1c
    invoke-virtual {v2}, Lׅ/m22;->Р()Z

    .line 1851
    .line 1852
    .line 1853
    move-result v7

    .line 1854
    if-eqz v7, :cond_61

    .line 1855
    .line 1856
    if-nez v0, :cond_61

    .line 1857
    .line 1858
    iget-object v0, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р:Lcom/maxmpz/widget/StateBus;

    .line 1859
    .line 1860
    const v7, 0x7f0d015f

    .line 1861
    .line 1862
    .line 1863
    invoke-interface {v0, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1864
    .line 1865
    .line 1866
    move-result v0

    .line 1867
    if-lez v0, :cond_60

    .line 1868
    .line 1869
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 1870
    .line 1871
    .line 1872
    move-result-object v0

    .line 1873
    iget-object v7, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 1874
    .line 1875
    iget-object v8, v2, Lׅ/m22;->у:Ljava/lang/String;

    .line 1876
    .line 1877
    const-string v9, "r"

    .line 1878
    .line 1879
    invoke-virtual {v0, v7, v8, v9, v10}, Lׅ/gk1;->р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 1880
    .line 1881
    .line 1882
    move-result-object v0

    .line 1883
    iget-object v4, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->l:Lׅ/w01;

    .line 1884
    .line 1885
    if-eqz v4, :cond_61

    .line 1886
    .line 1887
    invoke-virtual {v4, v2, v0}, Lׅ/w01;->В(Lׅ/m22;Landroid/os/ParcelFileDescriptor;)V

    .line 1888
    .line 1889
    .line 1890
    goto :goto_1d

    .line 1891
    :cond_60
    iput-boolean v11, v1, Lׅ/o11;->p:Z

    .line 1892
    .line 1893
    :cond_61
    :goto_1d
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1894
    .line 1895
    .line 1896
    move-result v0

    .line 1897
    if-eqz v0, :cond_62

    .line 1898
    .line 1899
    invoke-virtual {v1, v12, v10}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 1900
    .line 1901
    .line 1902
    goto :goto_1e

    .line 1903
    :cond_62
    invoke-virtual {v1, v6, v11, v3}, Lׅ/o11;->х(Lׅ/q11;ZI)Z

    .line 1904
    .line 1905
    .line 1906
    :cond_63
    :goto_1e
    return-void

    .line 1907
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
