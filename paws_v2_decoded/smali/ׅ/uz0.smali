.class public final Lׅ/uz0;
.super Lׅ/bt;
.source "_"


# instance fields
.field public X:Lkotlin/collections/ArrayDeque;

.field public x:Z


# virtual methods
.method public final dispatchMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/bt;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-boolean v0, p0, Lׅ/uz0;->x:Z

    .line 7
    .line 8
    if-nez v0, :cond_4

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/uz0;->X:Lkotlin/collections/ArrayDeque;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    :goto_0
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/os/Message;

    .line 25
    .line 26
    invoke-super {p0, v1}, Landroid/os/Handler;->dispatchMessage(Landroid/os/Message;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/os/Message;->recycle()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lׅ/uz0;->X:Lkotlin/collections/ArrayDeque;

    .line 35
    .line 36
    :cond_2
    iget v0, p1, Landroid/os/Message;->what:I

    .line 37
    .line 38
    const/4 v1, -0x1

    .line 39
    if-ne v0, v1, :cond_3

    .line 40
    .line 41
    :goto_1
    return-void

    .line 42
    :cond_3
    invoke-super {p0, p1}, Landroid/os/Handler;->dispatchMessage(Landroid/os/Message;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_4
    iget-object v0, p0, Lׅ/uz0;->X:Lkotlin/collections/ArrayDeque;

    .line 47
    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    new-instance v0, Lkotlin/collections/ArrayDeque;

    .line 51
    .line 52
    invoke-direct {v0}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lׅ/uz0;->X:Lkotlin/collections/ArrayDeque;

    .line 56
    .line 57
    :cond_5
    invoke-static {p1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v0, p1}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final В(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 29

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    iget v0, v1, Landroid/os/Message;->what:I

    .line 6
    .line 7
    iget-object v3, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eq v0, v6, :cond_b0

    .line 13
    .line 14
    const v7, 0x7f0d03d9

    .line 15
    .line 16
    .line 17
    if-ne v0, v7, :cond_0

    .line 18
    .line 19
    goto/16 :goto_29

    .line 20
    .line 21
    :cond_0
    if-ne v0, v4, :cond_1

    .line 22
    .line 23
    instance-of v0, v3, Landroid/content/Intent;

    .line 24
    .line 25
    if-eqz v0, :cond_b7

    .line 26
    .line 27
    check-cast v3, Landroid/content/Intent;

    .line 28
    .line 29
    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v2, v0, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c(Ljava/lang/String;Landroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    const v7, 0x7f0d037f

    .line 38
    .line 39
    .line 40
    if-ne v0, v7, :cond_2

    .line 41
    .line 42
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 43
    .line 44
    iput-boolean v5, v0, Lׅ/zz0;->X:Z

    .line 45
    .line 46
    iput-boolean v5, v0, Lׅ/zz0;->y:Z

    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    const/4 v7, -0x1

    .line 50
    const-wide/16 v8, 0x1f4

    .line 51
    .line 52
    const v10, 0x7f0d00ca

    .line 53
    .line 54
    .line 55
    const/4 v11, 0x0

    .line 56
    if-ne v0, v10, :cond_b

    .line 57
    .line 58
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 59
    .line 60
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 61
    .line 62
    iget-object v5, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 63
    .line 64
    iget-object v12, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 65
    .line 66
    iget-boolean v13, v12, Lׅ/s01;->A:Z

    .line 67
    .line 68
    if-eqz v13, :cond_3

    .line 69
    .line 70
    iget-object v12, v12, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move-object v12, v11

    .line 74
    :goto_0
    if-nez v12, :cond_4

    .line 75
    .line 76
    iget-boolean v12, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z

    .line 77
    .line 78
    if-nez v12, :cond_4

    .line 79
    .line 80
    invoke-virtual {v5, v10, v0, v1, v3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v5, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, v0, v8, v9}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_4
    iget-object v12, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 92
    .line 93
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    const-string v2, "PSTrackManager"

    .line 97
    .line 98
    if-ne v0, v6, :cond_5

    .line 99
    .line 100
    const/4 v15, 0x2

    .line 101
    goto :goto_1

    .line 102
    :cond_5
    const/4 v15, 0x1

    .line 103
    :goto_1
    instance-of v0, v3, Landroid/net/Uri;

    .line 104
    .line 105
    if-eqz v0, :cond_6

    .line 106
    .line 107
    check-cast v3, Landroid/net/Uri;

    .line 108
    .line 109
    move-object v13, v3

    .line 110
    :goto_2
    move-object/from16 v18, v11

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_6
    instance-of v0, v3, Landroid/content/Intent;

    .line 114
    .line 115
    if-eqz v0, :cond_8

    .line 116
    .line 117
    move-object v11, v3

    .line 118
    check-cast v11, Landroid/content/Intent;

    .line 119
    .line 120
    invoke-virtual {v11}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-nez v0, :cond_7

    .line 125
    .line 126
    invoke-static {v11}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    const-string v4, "FAIL cmd_play_uri intent="

    .line 131
    .line 132
    invoke-static {v4, v3}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-static {v2, v3}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_7
    move-object v13, v0

    .line 140
    goto :goto_2

    .line 141
    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    const-string v4, "FAIL cmd_play_uri obj="

    .line 144
    .line 145
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-static {v2, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    move-object v13, v11

    .line 159
    move-object/from16 v18, v13

    .line 160
    .line 161
    :goto_3
    if-eqz v13, :cond_a

    .line 162
    .line 163
    const-string v0, "shf"

    .line 164
    .line 165
    invoke-static {v13, v0}, Lׅ/yy1;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eq v0, v7, :cond_9

    .line 170
    .line 171
    if-eqz v0, :cond_9

    .line 172
    .line 173
    const/4 v14, 0x1

    .line 174
    goto :goto_4

    .line 175
    :cond_9
    sget-object v0, Lׅ/p20;->W:Lׅ/mt1;

    .line 176
    .line 177
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 178
    .line 179
    xor-int/2addr v6, v0

    .line 180
    move v14, v6

    .line 181
    :goto_4
    const/16 v16, 0x0

    .line 182
    .line 183
    const-string v19, "handleCmdPlayerPlayUri"

    .line 184
    .line 185
    move/from16 v17, v1

    .line 186
    .line 187
    invoke-virtual/range {v12 .. v19}, Lׅ/o11;->H(Landroid/net/Uri;ZIIILandroid/content/Intent;Ljava/lang/String;)I

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_a
    const-string v0, "FAIL cmd_play_uri !uri"

    .line 192
    .line 193
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_b
    const v10, 0x7f0d00cb

    .line 198
    .line 199
    .line 200
    if-ne v0, v10, :cond_12

    .line 201
    .line 202
    iget-object v12, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 203
    .line 204
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 205
    .line 206
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 207
    .line 208
    if-ne v1, v6, :cond_c

    .line 209
    .line 210
    const/4 v1, 0x1

    .line 211
    goto :goto_5

    .line 212
    :cond_c
    const/4 v1, 0x0

    .line 213
    :goto_5
    iget-object v2, v12, Lׅ/o11;->X:Lׅ/eh1;

    .line 214
    .line 215
    if-nez v2, :cond_d

    .line 216
    .line 217
    goto/16 :goto_2d

    .line 218
    .line 219
    :cond_d
    if-eqz v1, :cond_e

    .line 220
    .line 221
    const/4 v14, 0x1

    .line 222
    goto :goto_6

    .line 223
    :cond_e
    iget-object v1, v12, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 224
    .line 225
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    move v14, v1

    .line 230
    :goto_6
    iget-object v1, v12, Lׅ/o11;->у:Lׅ/q11;

    .line 231
    .line 232
    if-eqz v1, :cond_f

    .line 233
    .line 234
    iget-object v11, v1, Lׅ/q11;->В:Lׅ/m22;

    .line 235
    .line 236
    :cond_f
    if-eqz v11, :cond_11

    .line 237
    .line 238
    iget v1, v11, Lׅ/m22;->y:I

    .line 239
    .line 240
    if-le v0, v1, :cond_10

    .line 241
    .line 242
    const/16 v16, 0x1

    .line 243
    .line 244
    goto :goto_7

    .line 245
    :cond_10
    if-ge v0, v1, :cond_11

    .line 246
    .line 247
    const/16 v16, 0x2

    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_11
    const/16 v16, 0x0

    .line 251
    .line 252
    :goto_7
    invoke-virtual {v2, v0}, Lׅ/eh1;->toPos(I)I

    .line 253
    .line 254
    .line 255
    move-result v13

    .line 256
    const/16 v17, 0x0

    .line 257
    .line 258
    const-string v18, "playTrackByPos"

    .line 259
    .line 260
    const/4 v15, 0x0

    .line 261
    invoke-virtual/range {v12 .. v18}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 262
    .line 263
    .line 264
    return-void

    .line 265
    :cond_12
    const v10, 0x7f0d00cc

    .line 266
    .line 267
    .line 268
    const/4 v12, 0x7

    .line 269
    if-ne v0, v10, :cond_18

    .line 270
    .line 271
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 272
    .line 273
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 274
    .line 275
    instance-of v7, v3, Ljava/lang/String;

    .line 276
    .line 277
    if-eqz v7, :cond_13

    .line 278
    .line 279
    move-object v11, v3

    .line 280
    check-cast v11, Ljava/lang/String;

    .line 281
    .line 282
    :cond_13
    if-nez v11, :cond_14

    .line 283
    .line 284
    const-string v11, ""

    .line 285
    .line 286
    :cond_14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    if-eq v0, v6, :cond_15

    .line 290
    .line 291
    and-int/lit8 v0, v1, 0x10

    .line 292
    .line 293
    if-eqz v0, :cond_16

    .line 294
    .line 295
    :cond_15
    const/4 v5, 0x1

    .line 296
    :cond_16
    and-int/lit8 v3, v1, 0x7

    .line 297
    .line 298
    if-eqz v5, :cond_17

    .line 299
    .line 300
    const/4 v4, 0x5

    .line 301
    :cond_17
    const/4 v5, 0x1

    .line 302
    const/4 v6, 0x0

    .line 303
    move-object v1, v2

    .line 304
    move v2, v4

    .line 305
    move-object v4, v11

    .line 306
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :cond_18
    const v10, 0x7f0d037e

    .line 311
    .line 312
    .line 313
    if-ne v0, v10, :cond_1a

    .line 314
    .line 315
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 316
    .line 317
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 318
    .line 319
    if-ne v1, v6, :cond_19

    .line 320
    .line 321
    goto :goto_8

    .line 322
    :cond_19
    const/4 v6, 0x0

    .line 323
    :goto_8
    invoke-virtual {v0}, Lׅ/c01;->Х()V

    .line 324
    .line 325
    .line 326
    if-eqz v6, :cond_b7

    .line 327
    .line 328
    iget-object v0, v0, Lׅ/c01;->A:Lׅ/m01;

    .line 329
    .line 330
    iget-object v0, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 331
    .line 332
    if-eqz v0, :cond_b7

    .line 333
    .line 334
    invoke-virtual {v0, v5}, Lׅ/ls0;->N(Z)V

    .line 335
    .line 336
    .line 337
    return-void

    .line 338
    :cond_1a
    const v10, 0x7f0d00ce

    .line 339
    .line 340
    .line 341
    if-ne v0, v10, :cond_1e

    .line 342
    .line 343
    iget v0, v1, Landroid/os/Message;->arg2:I

    .line 344
    .line 345
    instance-of v1, v3, Ljava/lang/String;

    .line 346
    .line 347
    if-eqz v1, :cond_1b

    .line 348
    .line 349
    new-instance v1, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    const-string v4, "cmd_player_toggle_playing "

    .line 352
    .line 353
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    :goto_9
    move-object v4, v1

    .line 364
    goto :goto_a

    .line 365
    :cond_1b
    const-string v1, "cmd_player_toggle_playing"

    .line 366
    .line 367
    goto :goto_9

    .line 368
    :goto_a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    sget-boolean v1, Lׅ/s8;->А:Z

    .line 372
    .line 373
    if-nez v1, :cond_b7

    .line 374
    .line 375
    sget-boolean v1, Lׅ/s8;->A:Z

    .line 376
    .line 377
    if-eqz v1, :cond_1c

    .line 378
    .line 379
    goto/16 :goto_2d

    .line 380
    .line 381
    :cond_1c
    and-int/lit8 v3, v0, 0x7

    .line 382
    .line 383
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 384
    .line 385
    .line 386
    move-result v0

    .line 387
    if-ne v0, v6, :cond_1d

    .line 388
    .line 389
    const/4 v5, 0x1

    .line 390
    const/4 v6, 0x0

    .line 391
    const/4 v2, 0x2

    .line 392
    move-object/from16 v1, p2

    .line 393
    .line 394
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 395
    .line 396
    .line 397
    return-void

    .line 398
    :cond_1d
    invoke-virtual {v2, v5, v5, v4}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z

    .line 399
    .line 400
    .line 401
    return-void

    .line 402
    :cond_1e
    const v10, 0x7f0d00cd

    .line 403
    .line 404
    .line 405
    if-ne v0, v10, :cond_22

    .line 406
    .line 407
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 408
    .line 409
    if-ne v0, v6, :cond_1f

    .line 410
    .line 411
    goto :goto_b

    .line 412
    :cond_1f
    const/4 v6, 0x0

    .line 413
    :goto_b
    instance-of v0, v3, Ljava/lang/String;

    .line 414
    .line 415
    if-eqz v0, :cond_20

    .line 416
    .line 417
    move-object v11, v3

    .line 418
    check-cast v11, Ljava/lang/String;

    .line 419
    .line 420
    :cond_20
    if-nez v11, :cond_21

    .line 421
    .line 422
    const-string v11, ""

    .line 423
    .line 424
    :cond_21
    invoke-virtual {v2, v5, v6, v11}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->b(ZZLjava/lang/String;)Z

    .line 425
    .line 426
    .line 427
    return-void

    .line 428
    :cond_22
    const v10, 0x7f0d00d3

    .line 429
    .line 430
    .line 431
    if-ne v0, v10, :cond_24

    .line 432
    .line 433
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 434
    .line 435
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 436
    .line 437
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 438
    .line 439
    if-ne v1, v6, :cond_23

    .line 440
    .line 441
    const/4 v5, 0x1

    .line 442
    :cond_23
    invoke-virtual {v0, v2, v5}, Lׅ/s01;->P(IZ)V

    .line 443
    .line 444
    .line 445
    return-void

    .line 446
    :cond_24
    const v10, 0x7f0d0226

    .line 447
    .line 448
    .line 449
    const/16 v14, 0x1388

    .line 450
    .line 451
    const/16 v15, 0xbb8

    .line 452
    .line 453
    if-ne v0, v10, :cond_27

    .line 454
    .line 455
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 456
    .line 457
    if-ne v0, v6, :cond_25

    .line 458
    .line 459
    const/4 v5, 0x1

    .line 460
    :cond_25
    iget v0, v1, Landroid/os/Message;->arg2:I

    .line 461
    .line 462
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 463
    .line 464
    .line 465
    if-ge v0, v15, :cond_26

    .line 466
    .line 467
    const/16 v13, 0x1388

    .line 468
    .line 469
    goto :goto_c

    .line 470
    :cond_26
    const/16 v13, 0x4e20

    .line 471
    .line 472
    :goto_c
    invoke-virtual {v2, v13, v5, v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O(IZZ)V

    .line 473
    .line 474
    .line 475
    return-void

    .line 476
    :cond_27
    const v10, 0x7f0d0316

    .line 477
    .line 478
    .line 479
    if-ne v0, v10, :cond_29

    .line 480
    .line 481
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 482
    .line 483
    if-ne v0, v6, :cond_28

    .line 484
    .line 485
    const/4 v5, 0x1

    .line 486
    :cond_28
    iget v0, v1, Landroid/os/Message;->arg2:I

    .line 487
    .line 488
    invoke-virtual {v2, v0, v5, v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O(IZZ)V

    .line 489
    .line 490
    .line 491
    return-void

    .line 492
    :cond_29
    const v10, 0x7f0d037c

    .line 493
    .line 494
    .line 495
    if-ne v0, v10, :cond_2a

    .line 496
    .line 497
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 498
    .line 499
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 500
    .line 501
    invoke-virtual {v2, v0, v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A(II)V

    .line 502
    .line 503
    .line 504
    return-void

    .line 505
    :cond_2a
    const v10, 0x7f0d037d

    .line 506
    .line 507
    .line 508
    const-wide/16 v12, 0x0

    .line 509
    .line 510
    const/4 v4, 0x3

    .line 511
    if-ne v0, v10, :cond_2b

    .line 512
    .line 513
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 514
    .line 515
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 516
    .line 517
    .line 518
    iput-wide v12, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 519
    .line 520
    return-void

    .line 521
    :cond_2b
    const v10, 0x7f0d00cf

    .line 522
    .line 523
    .line 524
    if-ne v0, v10, :cond_2c

    .line 525
    .line 526
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 527
    .line 528
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 529
    .line 530
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 531
    .line 532
    or-int/2addr v1, v2

    .line 533
    invoke-virtual {v0, v1}, Lׅ/o11;->P(I)V

    .line 534
    .line 535
    .line 536
    return-void

    .line 537
    :cond_2c
    const v10, 0x7f0d00d0

    .line 538
    .line 539
    .line 540
    if-ne v0, v10, :cond_2f

    .line 541
    .line 542
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 543
    .line 544
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 545
    .line 546
    if-ne v2, v6, :cond_2d

    .line 547
    .line 548
    const/4 v5, 0x1

    .line 549
    :cond_2d
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 550
    .line 551
    const/high16 v2, 0x20000000

    .line 552
    .line 553
    and-int/2addr v2, v1

    .line 554
    if-eqz v2, :cond_2e

    .line 555
    .line 556
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 557
    .line 558
    .line 559
    sget-object v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 560
    .line 561
    iget-object v2, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 562
    .line 563
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 564
    .line 565
    invoke-static {v2, v4}, Lׅ/i01;->B(Landroid/content/Context;I)V

    .line 566
    .line 567
    .line 568
    const v2, -0x20000001

    .line 569
    .line 570
    .line 571
    and-int/2addr v1, v2

    .line 572
    :cond_2e
    invoke-virtual {v0, v7, v1, v5}, Lׅ/o11;->р(IIZ)Z

    .line 573
    .line 574
    .line 575
    return-void

    .line 576
    :cond_2f
    const v10, 0x7f0d00d1

    .line 577
    .line 578
    .line 579
    if-ne v0, v10, :cond_33

    .line 580
    .line 581
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 582
    .line 583
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 584
    .line 585
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v1

    .line 589
    iget-object v2, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 590
    .line 591
    if-nez v2, :cond_30

    .line 592
    .line 593
    goto/16 :goto_2d

    .line 594
    .line 595
    :cond_30
    invoke-virtual {v2}, Lׅ/eh1;->getNPSerial()I

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    invoke-virtual {v2, v1}, Lׅ/eh1;->onQueueUpdated(Z)I

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    sget v4, Lׅ/eh1;->QUEUE_UPDATED_NEXT:I

    .line 604
    .line 605
    if-ne v1, v4, :cond_31

    .line 606
    .line 607
    invoke-virtual {v0, v5}, Lׅ/o11;->P(I)V

    .line 608
    .line 609
    .line 610
    return-void

    .line 611
    :cond_31
    sget v4, Lׅ/eh1;->QUEUE_UPDATED_LOAD_NP:I

    .line 612
    .line 613
    if-ne v1, v4, :cond_32

    .line 614
    .line 615
    iget-object v1, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 616
    .line 617
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 618
    .line 619
    .line 620
    move-result v21

    .line 621
    const/16 v24, 0x0

    .line 622
    .line 623
    const-string v25, "onQueueUpdated"

    .line 624
    .line 625
    const/16 v20, 0x1

    .line 626
    .line 627
    const/16 v22, 0x0

    .line 628
    .line 629
    const/16 v23, 0x0

    .line 630
    .line 631
    move-object/from16 v19, v0

    .line 632
    .line 633
    invoke-virtual/range {v19 .. v25}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 634
    .line 635
    .line 636
    return-void

    .line 637
    :cond_32
    invoke-virtual {v2}, Lׅ/eh1;->getNPSerial()I

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    if-eq v3, v1, :cond_b7

    .line 642
    .line 643
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    iget-object v2, v0, Lׅ/o11;->у:Lׅ/q11;

    .line 648
    .line 649
    if-eqz v1, :cond_b7

    .line 650
    .line 651
    if-eqz v2, :cond_b7

    .line 652
    .line 653
    invoke-virtual {v0, v5, v11}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 654
    .line 655
    .line 656
    return-void

    .line 657
    :cond_33
    const v10, 0x7f0d00d2

    .line 658
    .line 659
    .line 660
    if-ne v0, v10, :cond_3c

    .line 661
    .line 662
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 663
    .line 664
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 665
    .line 666
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 667
    .line 668
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 669
    .line 670
    .line 671
    if-lez v1, :cond_34

    .line 672
    .line 673
    iget-object v0, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 674
    .line 675
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 676
    .line 677
    invoke-virtual {v0, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v0, v10, v2, v5, v3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 681
    .line 682
    .line 683
    move-result-object v2

    .line 684
    int-to-long v3, v1

    .line 685
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 686
    .line 687
    .line 688
    return-void

    .line 689
    :cond_34
    if-eqz v3, :cond_36

    .line 690
    .line 691
    instance-of v1, v3, Lׅ/lz0;

    .line 692
    .line 693
    if-nez v1, :cond_36

    .line 694
    .line 695
    instance-of v1, v3, Ljava/lang/String;

    .line 696
    .line 697
    if-eqz v1, :cond_35

    .line 698
    .line 699
    goto :goto_d

    .line 700
    :cond_35
    const-string v0, "PSPipelineManager"

    .line 701
    .line 702
    new-instance v1, Ljava/lang/StringBuilder;

    .line 703
    .line 704
    const-string v2, "cmd_player_reload_pipeline bad obj="

    .line 705
    .line 706
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 710
    .line 711
    .line 712
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v1

    .line 716
    invoke-static {v0, v1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    return-void

    .line 720
    :cond_36
    :goto_d
    const-string v1, "cmd"

    .line 721
    .line 722
    instance-of v4, v3, Ljava/lang/String;

    .line 723
    .line 724
    if-eqz v4, :cond_37

    .line 725
    .line 726
    move-object v1, v3

    .line 727
    check-cast v1, Ljava/lang/String;

    .line 728
    .line 729
    :cond_37
    move-object/from16 v20, v1

    .line 730
    .line 731
    and-int/lit8 v1, v2, 0x1

    .line 732
    .line 733
    if-eqz v1, :cond_38

    .line 734
    .line 735
    const/16 v22, 0x1

    .line 736
    .line 737
    goto :goto_e

    .line 738
    :cond_38
    const/16 v22, 0x0

    .line 739
    .line 740
    :goto_e
    and-int/lit16 v1, v2, 0x1000

    .line 741
    .line 742
    if-eqz v1, :cond_39

    .line 743
    .line 744
    const/16 v23, 0x1

    .line 745
    .line 746
    goto :goto_f

    .line 747
    :cond_39
    const/16 v23, 0x0

    .line 748
    .line 749
    :goto_f
    and-int/lit16 v1, v2, 0x2000

    .line 750
    .line 751
    if-eqz v1, :cond_3a

    .line 752
    .line 753
    const/16 v24, 0x1

    .line 754
    .line 755
    goto :goto_10

    .line 756
    :cond_3a
    const/16 v24, 0x0

    .line 757
    .line 758
    :goto_10
    instance-of v1, v3, Lׅ/lz0;

    .line 759
    .line 760
    if-eqz v1, :cond_3b

    .line 761
    .line 762
    move-object v11, v3

    .line 763
    check-cast v11, Lׅ/lz0;

    .line 764
    .line 765
    :cond_3b
    move-object/from16 v19, v0

    .line 766
    .line 767
    move-object/from16 v21, v11

    .line 768
    .line 769
    invoke-virtual/range {v19 .. v24}, Lׅ/s01;->Р(Ljava/lang/String;Lׅ/lz0;ZZZ)V

    .line 770
    .line 771
    .line 772
    return-void

    .line 773
    :cond_3c
    const v10, 0x7f0d00d4

    .line 774
    .line 775
    .line 776
    const/16 v19, -0x1

    .line 777
    .line 778
    const/high16 v7, -0x80000000

    .line 779
    .line 780
    if-ne v0, v10, :cond_3d

    .line 781
    .line 782
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 783
    .line 784
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 785
    .line 786
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 787
    .line 788
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 789
    .line 790
    if-eqz v0, :cond_b7

    .line 791
    .line 792
    invoke-virtual {v0, v2, v1, v7, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->v(IIII)V

    .line 793
    .line 794
    .line 795
    return-void

    .line 796
    :cond_3d
    const v10, 0x7f0d00d5

    .line 797
    .line 798
    .line 799
    if-ne v0, v10, :cond_3e

    .line 800
    .line 801
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 802
    .line 803
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 804
    .line 805
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 806
    .line 807
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 808
    .line 809
    if-eqz v0, :cond_b7

    .line 810
    .line 811
    invoke-virtual {v0, v7, v7, v2, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->v(IIII)V

    .line 812
    .line 813
    .line 814
    return-void

    .line 815
    :cond_3e
    const v7, 0x7f0d038b

    .line 816
    .line 817
    .line 818
    if-ne v0, v7, :cond_3f

    .line 819
    .line 820
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 821
    .line 822
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 823
    .line 824
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 825
    .line 826
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 827
    .line 828
    if-eqz v0, :cond_b7

    .line 829
    .line 830
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->z(II)V

    .line 831
    .line 832
    .line 833
    return-void

    .line 834
    :cond_3f
    const v7, 0x7f0d00d6

    .line 835
    .line 836
    .line 837
    if-ne v0, v7, :cond_40

    .line 838
    .line 839
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 840
    .line 841
    invoke-virtual {v0, v5}, Lׅ/s01;->В(Z)V

    .line 842
    .line 843
    .line 844
    return-void

    .line 845
    :cond_40
    const v7, 0x7f0d00d9

    .line 846
    .line 847
    .line 848
    if-ne v0, v7, :cond_41

    .line 849
    .line 850
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 851
    .line 852
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 853
    .line 854
    invoke-virtual {v0, v1}, Lׅ/o11;->a(I)V

    .line 855
    .line 856
    .line 857
    return-void

    .line 858
    :cond_41
    const v7, 0x7f0d00d8

    .line 859
    .line 860
    .line 861
    if-ne v0, v7, :cond_42

    .line 862
    .line 863
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 864
    .line 865
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 866
    .line 867
    invoke-virtual {v0, v1}, Lׅ/o11;->с(I)V

    .line 868
    .line 869
    .line 870
    return-void

    .line 871
    :cond_42
    const v7, 0x7f0d00da

    .line 872
    .line 873
    .line 874
    if-ne v0, v7, :cond_43

    .line 875
    .line 876
    invoke-virtual {v2, v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e(Z)V

    .line 877
    .line 878
    .line 879
    return-void

    .line 880
    :cond_43
    const v7, 0x7f0d00db

    .line 881
    .line 882
    .line 883
    const v10, 0x7f0d0056

    .line 884
    .line 885
    .line 886
    move-wide/from16 v20, v12

    .line 887
    .line 888
    const v12, 0x7f0d015d

    .line 889
    .line 890
    .line 891
    if-ne v0, v7, :cond_45

    .line 892
    .line 893
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 894
    .line 895
    iget-object v1, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 896
    .line 897
    iget-object v2, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 898
    .line 899
    if-nez v2, :cond_44

    .line 900
    .line 901
    goto/16 :goto_2d

    .line 902
    .line 903
    :cond_44
    invoke-virtual {v2}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 904
    .line 905
    .line 906
    move-result v3

    .line 907
    if-eqz v3, :cond_b7

    .line 908
    .line 909
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 910
    .line 911
    .line 912
    move-result v24

    .line 913
    invoke-virtual {v2}, Lׅ/eh1;->lastCategory()I

    .line 914
    .line 915
    .line 916
    move-result v23

    .line 917
    const/16 v27, 0x0

    .line 918
    .line 919
    const-string v28, "playLastCategory"

    .line 920
    .line 921
    const/16 v25, 0x0

    .line 922
    .line 923
    const/16 v26, 0x1

    .line 924
    .line 925
    move-object/from16 v22, v0

    .line 926
    .line 927
    invoke-virtual/range {v22 .. v28}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 928
    .line 929
    .line 930
    move-result v0

    .line 931
    if-eqz v0, :cond_b7

    .line 932
    .line 933
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 934
    .line 935
    invoke-static {v0, v12}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 936
    .line 937
    .line 938
    move-result-object v0

    .line 939
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 940
    .line 941
    const v2, 0x7f08035b

    .line 942
    .line 943
    .line 944
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v1

    .line 948
    new-array v2, v6, [Ljava/lang/CharSequence;

    .line 949
    .line 950
    aput-object v1, v2, v5

    .line 951
    .line 952
    invoke-interface {v0, v10, v5, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 953
    .line 954
    .line 955
    return-void

    .line 956
    :cond_45
    const v7, 0x7f0d00dc

    .line 957
    .line 958
    .line 959
    if-ne v0, v7, :cond_47

    .line 960
    .line 961
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 962
    .line 963
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 964
    .line 965
    if-ne v1, v6, :cond_46

    .line 966
    .line 967
    const/16 v5, 0x1000

    .line 968
    .line 969
    :cond_46
    invoke-virtual {v0, v5}, Lׅ/o11;->Р(I)V

    .line 970
    .line 971
    .line 972
    return-void

    .line 973
    :cond_47
    const v7, 0x7f0d00dd

    .line 974
    .line 975
    .line 976
    if-ne v0, v7, :cond_49

    .line 977
    .line 978
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 979
    .line 980
    iget-object v1, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 981
    .line 982
    if-nez v1, :cond_48

    .line 983
    .line 984
    goto/16 :goto_2d

    .line 985
    .line 986
    :cond_48
    invoke-virtual {v1}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 987
    .line 988
    .line 989
    move-result v2

    .line 990
    if-eqz v2, :cond_b7

    .line 991
    .line 992
    invoke-virtual {v1}, Lׅ/eh1;->prevCategory()I

    .line 993
    .line 994
    .line 995
    move-result v23

    .line 996
    const/16 v27, 0x0

    .line 997
    .line 998
    const-string v28, "playPrevCategory"

    .line 999
    .line 1000
    const/16 v24, -0x1

    .line 1001
    .line 1002
    const/16 v25, 0x0

    .line 1003
    .line 1004
    const/16 v26, 0x4

    .line 1005
    .line 1006
    move-object/from16 v22, v0

    .line 1007
    .line 1008
    invoke-virtual/range {v22 .. v28}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 1009
    .line 1010
    .line 1011
    return-void

    .line 1012
    :cond_49
    const v7, 0x7f0d00de

    .line 1013
    .line 1014
    .line 1015
    if-ne v0, v7, :cond_4b

    .line 1016
    .line 1017
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1018
    .line 1019
    iget-object v1, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1020
    .line 1021
    iget-object v2, v0, Lׅ/o11;->X:Lׅ/eh1;

    .line 1022
    .line 1023
    if-nez v2, :cond_4a

    .line 1024
    .line 1025
    goto/16 :goto_2d

    .line 1026
    .line 1027
    :cond_4a
    invoke-virtual {v2}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 1028
    .line 1029
    .line 1030
    move-result v3

    .line 1031
    if-eqz v3, :cond_b7

    .line 1032
    .line 1033
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1034
    .line 1035
    .line 1036
    move-result v24

    .line 1037
    invoke-virtual {v2}, Lׅ/eh1;->firstCategory()I

    .line 1038
    .line 1039
    .line 1040
    move-result v23

    .line 1041
    const/16 v27, 0x0

    .line 1042
    .line 1043
    const-string v28, "playFirstCategory"

    .line 1044
    .line 1045
    const/16 v25, 0x0

    .line 1046
    .line 1047
    const/16 v26, 0x2

    .line 1048
    .line 1049
    move-object/from16 v22, v0

    .line 1050
    .line 1051
    invoke-virtual/range {v22 .. v28}, Lׅ/o11;->О(IIIIILjava/lang/String;)I

    .line 1052
    .line 1053
    .line 1054
    move-result v0

    .line 1055
    if-eqz v0, :cond_b7

    .line 1056
    .line 1057
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1058
    .line 1059
    invoke-static {v0, v12}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1064
    .line 1065
    const v2, 0x7f08035a

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v1

    .line 1072
    new-array v2, v6, [Ljava/lang/CharSequence;

    .line 1073
    .line 1074
    aput-object v1, v2, v5

    .line 1075
    .line 1076
    invoke-interface {v0, v10, v5, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1077
    .line 1078
    .line 1079
    return-void

    .line 1080
    :cond_4b
    const v7, 0x7f0d0044

    .line 1081
    .line 1082
    .line 1083
    if-ne v0, v7, :cond_4f

    .line 1084
    .line 1085
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1086
    .line 1087
    if-eqz v0, :cond_4c

    .line 1088
    .line 1089
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

    .line 1090
    .line 1091
    .line 1092
    move-result v1

    .line 1093
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v0, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v3

    .line 1100
    int-to-long v7, v1

    .line 1101
    invoke-virtual {v0, v3, v7, v8}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1102
    .line 1103
    .line 1104
    :cond_4c
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 1105
    .line 1106
    iget-object v1, v0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1107
    .line 1108
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1109
    .line 1110
    .line 1111
    move-result v1

    .line 1112
    if-eq v1, v6, :cond_4d

    .line 1113
    .line 1114
    goto :goto_11

    .line 1115
    :cond_4d
    const/4 v6, 0x0

    .line 1116
    :goto_11
    iget-object v1, v0, Lׅ/c01;->А:Lׅ/o11;

    .line 1117
    .line 1118
    invoke-virtual {v1}, Lׅ/o11;->Х()Lׅ/m22;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v1

    .line 1122
    if-eqz v1, :cond_b7

    .line 1123
    .line 1124
    iget-boolean v2, v0, Lׅ/c01;->Н:Z

    .line 1125
    .line 1126
    if-nez v2, :cond_4e

    .line 1127
    .line 1128
    sget-boolean v2, Lׅ/c01;->H:Z

    .line 1129
    .line 1130
    if-eqz v2, :cond_b7

    .line 1131
    .line 1132
    :cond_4e
    iget-object v0, v0, Lׅ/c01;->x:Lׅ/ex0;

    .line 1133
    .line 1134
    invoke-interface {v0, v1, v6, v5}, Lׅ/ex0;->А(Lׅ/m22;ZZ)V

    .line 1135
    .line 1136
    .line 1137
    return-void

    .line 1138
    :cond_4f
    const v7, 0x7f0d0043

    .line 1139
    .line 1140
    .line 1141
    if-ne v0, v7, :cond_50

    .line 1142
    .line 1143
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v0

    .line 1147
    iput-object v11, v0, Lׅ/gk1;->A:Lׅ/bx;

    .line 1148
    .line 1149
    iput v5, v0, Lׅ/gk1;->X:I

    .line 1150
    .line 1151
    return-void

    .line 1152
    :cond_50
    if-ne v0, v4, :cond_55

    .line 1153
    .line 1154
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 1155
    .line 1156
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 1157
    .line 1158
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1159
    .line 1160
    .line 1161
    if-ne v0, v6, :cond_51

    .line 1162
    .line 1163
    const/4 v5, 0x1

    .line 1164
    :cond_51
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1165
    .line 1166
    .line 1167
    move-result-wide v7

    .line 1168
    iget-wide v9, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->u:J

    .line 1169
    .line 1170
    sub-long/2addr v7, v9

    .line 1171
    long-to-int v3, v7

    .line 1172
    if-gtz v1, :cond_52

    .line 1173
    .line 1174
    const/4 v7, 0x1

    .line 1175
    goto :goto_12

    .line 1176
    :cond_52
    move v7, v1

    .line 1177
    :goto_12
    if-ge v3, v15, :cond_53

    .line 1178
    .line 1179
    mul-int/lit16 v13, v7, 0x1388

    .line 1180
    .line 1181
    goto :goto_13

    .line 1182
    :cond_53
    const/16 v13, 0x4e20

    .line 1183
    .line 1184
    :goto_13
    invoke-virtual {v2, v13, v5, v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O(IZZ)V

    .line 1185
    .line 1186
    .line 1187
    iget-object v3, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1188
    .line 1189
    iget-object v3, v3, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 1190
    .line 1191
    if-eqz v3, :cond_54

    .line 1192
    .line 1193
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v3

    .line 1197
    iget-wide v5, v3, Lׅ/m31;->В:J

    .line 1198
    .line 1199
    const-wide/16 v7, 0x8

    .line 1200
    .line 1201
    and-long/2addr v5, v7

    .line 1202
    cmp-long v3, v5, v20

    .line 1203
    .line 1204
    if-eqz v3, :cond_54

    .line 1205
    .line 1206
    const/16 v3, 0x2ee

    .line 1207
    .line 1208
    goto :goto_14

    .line 1209
    :cond_54
    const/16 v3, 0xfa

    .line 1210
    .line 1211
    :goto_14
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 1212
    .line 1213
    invoke-virtual {v2, v4, v0, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v0

    .line 1217
    int-to-long v3, v3

    .line 1218
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1219
    .line 1220
    .line 1221
    return-void

    .line 1222
    :cond_55
    const v7, 0x7f0d0227

    .line 1223
    .line 1224
    .line 1225
    if-ne v0, v7, :cond_5a

    .line 1226
    .line 1227
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d()V

    .line 1228
    .line 1229
    .line 1230
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1231
    .line 1232
    iget-boolean v1, v0, Lׅ/o11;->p:Z

    .line 1233
    .line 1234
    if-eqz v1, :cond_56

    .line 1235
    .line 1236
    iput-boolean v5, v0, Lׅ/o11;->p:Z

    .line 1237
    .line 1238
    :cond_56
    if-eqz v1, :cond_57

    .line 1239
    .line 1240
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v1

    .line 1244
    if-eqz v1, :cond_57

    .line 1245
    .line 1246
    iget-object v3, v1, Lׅ/m22;->s:[F

    .line 1247
    .line 1248
    if-nez v3, :cond_57

    .line 1249
    .line 1250
    invoke-virtual {v1}, Lׅ/m22;->Р()Z

    .line 1251
    .line 1252
    .line 1253
    move-result v3

    .line 1254
    if-eqz v3, :cond_57

    .line 1255
    .line 1256
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Н()Lׅ/gk1;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v3

    .line 1260
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 1261
    .line 1262
    iget-object v6, v1, Lׅ/m22;->у:Ljava/lang/String;

    .line 1263
    .line 1264
    const-string v7, "r"

    .line 1265
    .line 1266
    invoke-virtual {v3, v4, v6, v7, v11}, Lׅ/gk1;->р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v3

    .line 1270
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->l:Lׅ/w01;

    .line 1271
    .line 1272
    if-eqz v4, :cond_57

    .line 1273
    .line 1274
    invoke-virtual {v4, v1, v3}, Lׅ/w01;->В(Lׅ/m22;Landroid/os/ParcelFileDescriptor;)V

    .line 1275
    .line 1276
    .line 1277
    :cond_57
    iget-object v1, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->n:Lׅ/f01;

    .line 1278
    .line 1279
    if-eqz v1, :cond_59

    .line 1280
    .line 1281
    iget-boolean v3, v1, Lׅ/f01;->X:Z

    .line 1282
    .line 1283
    if-eqz v3, :cond_58

    .line 1284
    .line 1285
    iget-object v3, v1, Lׅ/f01;->B:Lcom/maxmpz/widget/StateBus;

    .line 1286
    .line 1287
    const v4, 0x7f0d015f

    .line 1288
    .line 1289
    .line 1290
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1291
    .line 1292
    .line 1293
    move-result v3

    .line 1294
    if-lez v3, :cond_59

    .line 1295
    .line 1296
    iget-object v3, v1, Lׅ/f01;->A:Landroid/os/Handler;

    .line 1297
    .line 1298
    invoke-virtual {v3, v1, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1299
    .line 1300
    .line 1301
    :cond_58
    iput-object v11, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->n:Lׅ/f01;

    .line 1302
    .line 1303
    :cond_59
    invoke-virtual {v0, v5, v5}, Lׅ/o11;->o(IZ)V

    .line 1304
    .line 1305
    .line 1306
    return-void

    .line 1307
    :cond_5a
    const v7, 0x7f0d00df

    .line 1308
    .line 1309
    .line 1310
    if-ne v0, v7, :cond_5b

    .line 1311
    .line 1312
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1313
    .line 1314
    const-string v1, "API request"

    .line 1315
    .line 1316
    invoke-virtual {v0, v6, v5, v6, v1}, Lׅ/o11;->O(ZZZLjava/lang/String;)V

    .line 1317
    .line 1318
    .line 1319
    return-void

    .line 1320
    :cond_5b
    const v7, 0x7f0d00e4

    .line 1321
    .line 1322
    .line 1323
    if-ne v0, v7, :cond_5d

    .line 1324
    .line 1325
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->с:Lׅ/jm;

    .line 1326
    .line 1327
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 1328
    .line 1329
    iget v1, v1, Landroid/os/Message;->arg2:I

    .line 1330
    .line 1331
    if-ne v1, v6, :cond_5c

    .line 1332
    .line 1333
    const/4 v5, 0x1

    .line 1334
    :cond_5c
    invoke-virtual {v0, v2, v5}, Lׅ/jm;->B(IZ)V

    .line 1335
    .line 1336
    .line 1337
    return-void

    .line 1338
    :cond_5d
    const v7, 0x7f0d048d

    .line 1339
    .line 1340
    .line 1341
    if-ne v0, v7, :cond_5e

    .line 1342
    .line 1343
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1344
    .line 1345
    invoke-virtual {v0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v0

    .line 1349
    if-eqz v0, :cond_b7

    .line 1350
    .line 1351
    iget-object v1, v0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 1352
    .line 1353
    monitor-enter v1

    .line 1354
    :try_start_0
    invoke-virtual {v0}, Lׅ/t11;->E()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1355
    .line 1356
    .line 1357
    monitor-exit v1

    .line 1358
    return-void

    .line 1359
    :catchall_0
    move-exception v0

    .line 1360
    monitor-exit v1

    .line 1361
    throw v0

    .line 1362
    :cond_5e
    const v7, 0x7f0d0049

    .line 1363
    .line 1364
    .line 1365
    if-ne v0, v7, :cond_5f

    .line 1366
    .line 1367
    iget v0, v1, Landroid/os/Message;->arg1:I

    .line 1368
    .line 1369
    invoke-virtual {v2, v0, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P(ILjava/lang/Object;)V

    .line 1370
    .line 1371
    .line 1372
    return-void

    .line 1373
    :cond_5f
    const v7, 0x7f0d00e0

    .line 1374
    .line 1375
    .line 1376
    if-ne v0, v7, :cond_62

    .line 1377
    .line 1378
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 1379
    .line 1380
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 1381
    .line 1382
    if-ne v1, v6, :cond_60

    .line 1383
    .line 1384
    invoke-virtual {v0}, Lׅ/c01;->В()V

    .line 1385
    .line 1386
    .line 1387
    :cond_60
    iget-object v1, v0, Lׅ/c01;->A:Lׅ/m01;

    .line 1388
    .line 1389
    invoke-virtual {v1}, Lׅ/m01;->X()V

    .line 1390
    .line 1391
    .line 1392
    iget-object v1, v0, Lׅ/c01;->А:Lׅ/o11;

    .line 1393
    .line 1394
    invoke-virtual {v1}, Lׅ/o11;->Х()Lׅ/m22;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v1

    .line 1398
    if-eqz v1, :cond_b7

    .line 1399
    .line 1400
    iget-object v2, v0, Lׅ/c01;->x:Lׅ/ex0;

    .line 1401
    .line 1402
    iget-object v3, v0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1403
    .line 1404
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1405
    .line 1406
    .line 1407
    move-result v3

    .line 1408
    if-eq v3, v6, :cond_61

    .line 1409
    .line 1410
    const/4 v5, 0x1

    .line 1411
    :cond_61
    iget-boolean v0, v0, Lׅ/c01;->Н:Z

    .line 1412
    .line 1413
    invoke-interface {v2, v1, v5, v0}, Lׅ/ex0;->A(Lׅ/m22;ZZ)V

    .line 1414
    .line 1415
    .line 1416
    return-void

    .line 1417
    :cond_62
    const v7, 0x7f0d0206

    .line 1418
    .line 1419
    .line 1420
    if-ne v0, v7, :cond_63

    .line 1421
    .line 1422
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1423
    .line 1424
    invoke-virtual {v0}, Lׅ/m01;->X()V

    .line 1425
    .line 1426
    .line 1427
    return-void

    .line 1428
    :cond_63
    const v7, 0x7f0d0222

    .line 1429
    .line 1430
    .line 1431
    const/16 v10, 0xb

    .line 1432
    .line 1433
    if-ne v0, v7, :cond_64

    .line 1434
    .line 1435
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1436
    .line 1437
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v1

    .line 1441
    if-eqz v1, :cond_b7

    .line 1442
    .line 1443
    iget-object v0, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1444
    .line 1445
    iget-object v2, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1446
    .line 1447
    if-eqz v2, :cond_b7

    .line 1448
    .line 1449
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

    .line 1450
    .line 1451
    .line 1452
    move-result v3

    .line 1453
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1454
    .line 1455
    invoke-virtual {v0, v1}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 1456
    .line 1457
    .line 1458
    move-result v0

    .line 1459
    invoke-virtual {v2, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 1460
    .line 1461
    .line 1462
    invoke-virtual {v2, v10, v5, v0, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1463
    .line 1464
    .line 1465
    move-result-object v0

    .line 1466
    int-to-long v3, v3

    .line 1467
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1468
    .line 1469
    .line 1470
    return-void

    .line 1471
    :cond_64
    const v7, 0x7f0d0317

    .line 1472
    .line 1473
    .line 1474
    if-ne v0, v7, :cond_65

    .line 1475
    .line 1476
    iget-object v1, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1477
    .line 1478
    iget-object v0, v1, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1479
    .line 1480
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1481
    .line 1482
    .line 1483
    move-result v2

    .line 1484
    iget-object v3, v1, Lׅ/m01;->X:Lׅ/ls0;

    .line 1485
    .line 1486
    if-eq v2, v6, :cond_b7

    .line 1487
    .line 1488
    if-eqz v3, :cond_b7

    .line 1489
    .line 1490
    :try_start_1
    invoke-virtual {v1, v11, v5}, Lׅ/m01;->B(Lׅ/m22;Z)Landroid/support/v4/media/session/х;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v2

    .line 1494
    invoke-virtual {v1}, Lׅ/m01;->A()F

    .line 1495
    .line 1496
    .line 1497
    move-result v4

    .line 1498
    move-wide/from16 v10, v20

    .line 1499
    .line 1500
    const/4 v5, 0x7

    .line 1501
    invoke-virtual {v2, v5, v10, v11, v4}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 1502
    .line 1503
    .line 1504
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 1505
    .line 1506
    const v4, 0x7f08048e

    .line 1507
    .line 1508
    .line 1509
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v0

    .line 1513
    iput v6, v2, Landroid/support/v4/media/session/х;->Х:I

    .line 1514
    .line 1515
    iput-object v0, v2, Landroid/support/v4/media/session/х;->X:Ljava/lang/CharSequence;

    .line 1516
    .line 1517
    invoke-virtual {v2}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 1518
    .line 1519
    .line 1520
    move-result-object v0

    .line 1521
    iput-object v0, v1, Lׅ/m01;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 1522
    .line 1523
    invoke-virtual {v3, v0}, Lׅ/ls0;->T(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 1524
    .line 1525
    .line 1526
    goto :goto_15

    .line 1527
    :catchall_1
    move-exception v0

    .line 1528
    const-string v2, "PSMediaSessionHelper"

    .line 1529
    .line 1530
    const-string v3, ""

    .line 1531
    .line 1532
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1533
    .line 1534
    .line 1535
    :goto_15
    iget-object v0, v1, Lׅ/m01;->A:Lׅ/h11;

    .line 1536
    .line 1537
    new-instance v2, Lׅ/f50;

    .line 1538
    .line 1539
    const/16 v3, 0x15

    .line 1540
    .line 1541
    invoke-direct {v2, v3, v1}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 1542
    .line 1543
    .line 1544
    invoke-virtual {v0, v2, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1545
    .line 1546
    .line 1547
    goto/16 :goto_2d

    .line 1548
    .line 1549
    :cond_65
    const v7, 0x7f0d022f

    .line 1550
    .line 1551
    .line 1552
    if-ne v0, v7, :cond_67

    .line 1553
    .line 1554
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1555
    .line 1556
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 1557
    .line 1558
    instance-of v2, v3, Ljava/lang/Long;

    .line 1559
    .line 1560
    if-eqz v2, :cond_66

    .line 1561
    .line 1562
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 1563
    .line 1564
    .line 1565
    move-result-object v2

    .line 1566
    if-eqz v2, :cond_b7

    .line 1567
    .line 1568
    iget-wide v6, v2, Lׅ/m22;->В:J

    .line 1569
    .line 1570
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v4

    .line 1574
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1575
    .line 1576
    .line 1577
    move-result v3

    .line 1578
    if-eqz v3, :cond_b7

    .line 1579
    .line 1580
    iget v3, v2, Lׅ/m22;->c:I

    .line 1581
    .line 1582
    if-eq v3, v1, :cond_b7

    .line 1583
    .line 1584
    iput v1, v2, Lׅ/m22;->c:I

    .line 1585
    .line 1586
    invoke-virtual {v0, v5, v11}, Lׅ/o11;->K(ILjava/lang/String;)Z

    .line 1587
    .line 1588
    .line 1589
    iget-object v0, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1590
    .line 1591
    iget-object v1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1592
    .line 1593
    if-eqz v1, :cond_b7

    .line 1594
    .line 1595
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->К()I

    .line 1596
    .line 1597
    .line 1598
    move-result v3

    .line 1599
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1600
    .line 1601
    invoke-virtual {v0, v2}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 1602
    .line 1603
    .line 1604
    move-result v0

    .line 1605
    invoke-virtual {v1, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 1606
    .line 1607
    .line 1608
    invoke-virtual {v1, v10, v5, v0, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v0

    .line 1612
    int-to-long v2, v3

    .line 1613
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1614
    .line 1615
    .line 1616
    return-void

    .line 1617
    :cond_66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1618
    .line 1619
    .line 1620
    return-void

    .line 1621
    :cond_67
    const v7, 0x7f0d0310

    .line 1622
    .line 1623
    .line 1624
    if-ne v0, v7, :cond_69

    .line 1625
    .line 1626
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1627
    .line 1628
    iget-object v1, v0, Lׅ/m01;->K:Lׅ/n01;

    .line 1629
    .line 1630
    if-nez v1, :cond_68

    .line 1631
    .line 1632
    iget-object v1, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 1633
    .line 1634
    iget-object v2, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1635
    .line 1636
    iget-object v3, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->k:Lׅ/u10;

    .line 1637
    .line 1638
    if-eqz v3, :cond_68

    .line 1639
    .line 1640
    if-eqz v1, :cond_68

    .line 1641
    .line 1642
    new-instance v4, Lׅ/n01;

    .line 1643
    .line 1644
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 1645
    .line 1646
    .line 1647
    move-result-object v3

    .line 1648
    invoke-direct {v4, v2, v3, v1}, Lׅ/n01;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/os/Looper;Lׅ/ls0;)V

    .line 1649
    .line 1650
    .line 1651
    iput-object v4, v0, Lׅ/m01;->K:Lׅ/n01;

    .line 1652
    .line 1653
    :cond_68
    iget-object v0, v0, Lׅ/m01;->K:Lׅ/n01;

    .line 1654
    .line 1655
    if-eqz v0, :cond_b7

    .line 1656
    .line 1657
    const/4 v1, 0x2

    .line 1658
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 1659
    .line 1660
    .line 1661
    return-void

    .line 1662
    :cond_69
    const v7, 0x7f0d0313

    .line 1663
    .line 1664
    .line 1665
    const/4 v8, 0x4

    .line 1666
    if-ne v0, v7, :cond_6a

    .line 1667
    .line 1668
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1669
    .line 1670
    iget-object v0, v0, Lׅ/m01;->А:Lׅ/uz0;

    .line 1671
    .line 1672
    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 1673
    .line 1674
    .line 1675
    invoke-virtual {v0, v8}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 1676
    .line 1677
    .line 1678
    move-result-object v1

    .line 1679
    const-wide/16 v2, 0x20

    .line 1680
    .line 1681
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1682
    .line 1683
    .line 1684
    return-void

    .line 1685
    :cond_6a
    if-ne v0, v8, :cond_6b

    .line 1686
    .line 1687
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1688
    .line 1689
    iget-object v1, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1690
    .line 1691
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1692
    .line 1693
    .line 1694
    move-result v2

    .line 1695
    if-ne v2, v6, :cond_b7

    .line 1696
    .line 1697
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1698
    .line 1699
    invoke-virtual {v1}, Lׅ/o11;->Х()Lׅ/m22;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v1

    .line 1703
    invoke-virtual {v0, v2, v1, v6, v5}, Lׅ/m01;->Х(ILׅ/m22;ZZ)V

    .line 1704
    .line 1705
    .line 1706
    return-void

    .line 1707
    :cond_6b
    const v7, 0x7f0d03d8

    .line 1708
    .line 1709
    .line 1710
    if-ne v0, v7, :cond_6e

    .line 1711
    .line 1712
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1713
    .line 1714
    iget-object v1, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 1715
    .line 1716
    if-nez v1, :cond_6c

    .line 1717
    .line 1718
    goto :goto_16

    .line 1719
    :cond_6c
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v3

    .line 1723
    iget-object v3, v3, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1724
    .line 1725
    iget v3, v3, Lׅ/pz0;->B:I

    .line 1726
    .line 1727
    const/4 v4, 0x2

    .line 1728
    if-ne v3, v4, :cond_6d

    .line 1729
    .line 1730
    const/16 v3, 0x1f4

    .line 1731
    .line 1732
    invoke-virtual {v0, v1, v3}, Lׅ/s01;->у(Lcom/maxmpz/audioplayer/processing/Pipeline2;I)Z

    .line 1733
    .line 1734
    .line 1735
    :cond_6d
    :goto_16
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 1736
    .line 1737
    invoke-virtual {v0, v6, v5, v5}, Lׅ/ju;->у(ZZZ)V

    .line 1738
    .line 1739
    .line 1740
    return-void

    .line 1741
    :cond_6e
    const v7, 0x7f0d03c4

    .line 1742
    .line 1743
    .line 1744
    if-ne v0, v7, :cond_71

    .line 1745
    .line 1746
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1747
    .line 1748
    .line 1749
    instance-of v0, v3, Ljava/lang/String;

    .line 1750
    .line 1751
    if-eqz v0, :cond_6f

    .line 1752
    .line 1753
    check-cast v3, Ljava/lang/String;

    .line 1754
    .line 1755
    goto :goto_17

    .line 1756
    :cond_6f
    move-object v3, v11

    .line 1757
    :goto_17
    if-nez v3, :cond_70

    .line 1758
    .line 1759
    const-string v3, ""

    .line 1760
    .line 1761
    :cond_70
    const-string v0, "SHUTDOWN"

    .line 1762
    .line 1763
    invoke-static {v6, v3, v0, v11}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1764
    .line 1765
    .line 1766
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 1767
    .line 1768
    const/4 v1, 0x2

    .line 1769
    invoke-virtual {v0, v1, v6}, Lׅ/o11;->o(IZ)V

    .line 1770
    .line 1771
    .line 1772
    invoke-static {v0, v5, v6, v1}, Lׅ/o11;->X(Lׅ/o11;ZZI)V

    .line 1773
    .line 1774
    .line 1775
    return-void

    .line 1776
    :cond_71
    const v7, 0x7f0d048f

    .line 1777
    .line 1778
    .line 1779
    if-ne v0, v7, :cond_73

    .line 1780
    .line 1781
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 1782
    .line 1783
    iget-object v1, v0, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 1784
    .line 1785
    if-eqz v1, :cond_b7

    .line 1786
    .line 1787
    iget-object v2, v0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1788
    .line 1789
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1790
    .line 1791
    .line 1792
    move-result v2

    .line 1793
    if-ne v2, v6, :cond_72

    .line 1794
    .line 1795
    invoke-virtual {v0}, Lׅ/c01;->X()V

    .line 1796
    .line 1797
    .line 1798
    goto/16 :goto_2d

    .line 1799
    .line 1800
    :cond_72
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 1801
    .line 1802
    .line 1803
    move-result v0

    .line 1804
    if-eqz v0, :cond_b7

    .line 1805
    .line 1806
    :try_start_2
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 1807
    .line 1808
    .line 1809
    goto/16 :goto_2d

    .line 1810
    .line 1811
    :catchall_2
    move-exception v0

    .line 1812
    const-string v1, "PSForegroundHelper"

    .line 1813
    .line 1814
    const-string v2, ""

    .line 1815
    .line 1816
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1817
    .line 1818
    .line 1819
    goto/16 :goto_2d

    .line 1820
    .line 1821
    :cond_73
    const v7, 0x7f0d048b

    .line 1822
    .line 1823
    .line 1824
    if-ne v0, v7, :cond_78

    .line 1825
    .line 1826
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 1827
    .line 1828
    sget-object v1, Lׅ/p20;->z0:Lׅ/mt1;

    .line 1829
    .line 1830
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 1831
    .line 1832
    if-eqz v1, :cond_75

    .line 1833
    .line 1834
    iget-object v1, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 1835
    .line 1836
    if-eqz v1, :cond_74

    .line 1837
    .line 1838
    invoke-virtual {v1, v5}, Lׅ/ls0;->N(Z)V

    .line 1839
    .line 1840
    .line 1841
    :cond_74
    iget-object v0, v0, Lׅ/m01;->X:Lׅ/ls0;

    .line 1842
    .line 1843
    if-eqz v0, :cond_75

    .line 1844
    .line 1845
    invoke-virtual {v0, v6}, Lׅ/ls0;->N(Z)V

    .line 1846
    .line 1847
    .line 1848
    :cond_75
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1849
    .line 1850
    invoke-static {}, Lׅ/s21;->m()Z

    .line 1851
    .line 1852
    .line 1853
    move-result v1

    .line 1854
    if-eqz v1, :cond_77

    .line 1855
    .line 1856
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1857
    .line 1858
    .line 1859
    move-result v1

    .line 1860
    if-eq v1, v6, :cond_76

    .line 1861
    .line 1862
    const/4 v5, 0x1

    .line 1863
    :cond_76
    invoke-static {}, Lׅ/s21;->m()Z

    .line 1864
    .line 1865
    .line 1866
    move-result v1

    .line 1867
    if-eqz v1, :cond_b7

    .line 1868
    .line 1869
    xor-int/lit8 v1, v5, 0x1

    .line 1870
    .line 1871
    invoke-static {v0, v1}, Lׅ/s21;->R(Landroid/content/Context;Z)V

    .line 1872
    .line 1873
    .line 1874
    return-void

    .line 1875
    :cond_77
    invoke-static {v0, v5}, Lׅ/s21;->R(Landroid/content/Context;Z)V

    .line 1876
    .line 1877
    .line 1878
    return-void

    .line 1879
    :cond_78
    const v7, 0x7f0d048c

    .line 1880
    .line 1881
    .line 1882
    if-ne v0, v7, :cond_7b

    .line 1883
    .line 1884
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 1885
    .line 1886
    invoke-static {}, Lׅ/s21;->m()Z

    .line 1887
    .line 1888
    .line 1889
    move-result v1

    .line 1890
    if-eqz v1, :cond_7a

    .line 1891
    .line 1892
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 1893
    .line 1894
    .line 1895
    move-result v1

    .line 1896
    if-eq v1, v6, :cond_79

    .line 1897
    .line 1898
    const/4 v5, 0x1

    .line 1899
    :cond_79
    invoke-static {}, Lׅ/s21;->m()Z

    .line 1900
    .line 1901
    .line 1902
    move-result v1

    .line 1903
    if-eqz v1, :cond_b7

    .line 1904
    .line 1905
    xor-int/lit8 v1, v5, 0x1

    .line 1906
    .line 1907
    invoke-static {v0, v1}, Lׅ/s21;->R(Landroid/content/Context;Z)V

    .line 1908
    .line 1909
    .line 1910
    return-void

    .line 1911
    :cond_7a
    invoke-static {v0, v5}, Lׅ/s21;->R(Landroid/content/Context;Z)V

    .line 1912
    .line 1913
    .line 1914
    return-void

    .line 1915
    :cond_7b
    const v7, 0x7f0d0508

    .line 1916
    .line 1917
    .line 1918
    if-ne v0, v7, :cond_7d

    .line 1919
    .line 1920
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->i:Lׅ/h01;

    .line 1921
    .line 1922
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1923
    .line 1924
    .line 1925
    sget-object v1, Lׅ/p20;->F0:Lׅ/mt1;

    .line 1926
    .line 1927
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 1928
    .line 1929
    if-eqz v1, :cond_7c

    .line 1930
    .line 1931
    invoke-virtual {v0}, Lׅ/in0;->В()V

    .line 1932
    .line 1933
    .line 1934
    return-void

    .line 1935
    :cond_7c
    invoke-virtual {v0}, Lׅ/in0;->B()V

    .line 1936
    .line 1937
    .line 1938
    return-void

    .line 1939
    :cond_7d
    const v7, 0x7f0d0485

    .line 1940
    .line 1941
    .line 1942
    if-ne v0, v7, :cond_7e

    .line 1943
    .line 1944
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1945
    .line 1946
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 1947
    .line 1948
    invoke-virtual {v0, v1, v5}, Lׅ/s01;->x(II)V

    .line 1949
    .line 1950
    .line 1951
    return-void

    .line 1952
    :cond_7e
    const v7, 0x7f0d03c5

    .line 1953
    .line 1954
    .line 1955
    if-ne v0, v7, :cond_7f

    .line 1956
    .line 1957
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->H()V

    .line 1958
    .line 1959
    .line 1960
    return-void

    .line 1961
    :cond_7f
    const v7, 0x7f0d050c

    .line 1962
    .line 1963
    .line 1964
    if-ne v0, v7, :cond_80

    .line 1965
    .line 1966
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->Р(Ljava/lang/Object;)V

    .line 1967
    .line 1968
    .line 1969
    return-void

    .line 1970
    :cond_80
    const v7, 0x7f0d052d

    .line 1971
    .line 1972
    .line 1973
    if-ne v0, v7, :cond_93

    .line 1974
    .line 1975
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 1976
    .line 1977
    const-string v1, "cmd_player_remove_notif"

    .line 1978
    .line 1979
    const-string v7, "headset event"

    .line 1980
    .line 1981
    iget-object v8, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 1982
    .line 1983
    instance-of v9, v3, Lׅ/mu;

    .line 1984
    .line 1985
    if-eqz v9, :cond_81

    .line 1986
    .line 1987
    check-cast v3, Lׅ/mu;

    .line 1988
    .line 1989
    goto :goto_18

    .line 1990
    :cond_81
    move-object v3, v11

    .line 1991
    :goto_18
    if-nez v3, :cond_82

    .line 1992
    .line 1993
    goto/16 :goto_2d

    .line 1994
    .line 1995
    :cond_82
    iget-object v9, v3, Lׅ/mu;->Х:Ljava/lang/String;

    .line 1996
    .line 1997
    iget v10, v3, Lׅ/mu;->А:I

    .line 1998
    .line 1999
    iget-boolean v12, v3, Lׅ/mu;->х:Z

    .line 2000
    .line 2001
    iget-object v13, v3, Lׅ/mu;->В:Ljava/lang/String;

    .line 2002
    .line 2003
    sget-boolean v14, Lׅ/b11;->х:Z

    .line 2004
    .line 2005
    if-eqz v14, :cond_84

    .line 2006
    .line 2007
    if-nez v12, :cond_84

    .line 2008
    .line 2009
    iget-object v14, v8, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2010
    .line 2011
    if-eqz v14, :cond_83

    .line 2012
    .line 2013
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 2014
    .line 2015
    .line 2016
    move-result-object v14

    .line 2017
    goto :goto_19

    .line 2018
    :cond_83
    move-object v14, v11

    .line 2019
    :goto_19
    sget-object v15, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 2020
    .line 2021
    if-eqz v14, :cond_84

    .line 2022
    .line 2023
    iget-object v15, v14, Lׅ/m31;->Н:Lׅ/pz0;

    .line 2024
    .line 2025
    iget v15, v15, Lׅ/pz0;->B:I

    .line 2026
    .line 2027
    if-ne v15, v4, :cond_84

    .line 2028
    .line 2029
    iget-wide v14, v14, Lׅ/m31;->р:J

    .line 2030
    .line 2031
    const-wide/high16 v16, 0x2000000000000000L

    .line 2032
    .line 2033
    and-long v14, v14, v16

    .line 2034
    .line 2035
    const-wide/16 v20, 0x0

    .line 2036
    .line 2037
    cmp-long v16, v14, v20

    .line 2038
    .line 2039
    if-nez v16, :cond_84

    .line 2040
    .line 2041
    iget-object v14, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 2042
    .line 2043
    invoke-static {v14}, Lׅ/f11;->Х(Lcom/maxmpz/audioplayer/player/PlayerService;)Lׅ/i52;

    .line 2044
    .line 2045
    .line 2046
    move-result-object v14

    .line 2047
    if-eqz v14, :cond_84

    .line 2048
    .line 2049
    const-string v0, "IGNORE exclusive usb output owns attached device"

    .line 2050
    .line 2051
    invoke-static {v6, v13, v7, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2052
    .line 2053
    .line 2054
    goto/16 :goto_2d

    .line 2055
    .line 2056
    :cond_84
    iget-wide v14, v3, Lׅ/mu;->B:J

    .line 2057
    .line 2058
    iput-wide v14, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->w:J

    .line 2059
    .line 2060
    iget-object v8, v8, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2061
    .line 2062
    if-eqz v8, :cond_85

    .line 2063
    .line 2064
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v8

    .line 2068
    goto :goto_1a

    .line 2069
    :cond_85
    move-object v8, v11

    .line 2070
    :goto_1a
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 2071
    .line 2072
    .line 2073
    move-result v14

    .line 2074
    if-eqz v8, :cond_86

    .line 2075
    .line 2076
    iget-object v8, v8, Lׅ/m31;->Н:Lׅ/pz0;

    .line 2077
    .line 2078
    if-eqz v8, :cond_86

    .line 2079
    .line 2080
    iget v8, v8, Lׅ/pz0;->B:I

    .line 2081
    .line 2082
    goto :goto_1b

    .line 2083
    :cond_86
    const/16 v8, 0xff

    .line 2084
    .line 2085
    :goto_1b
    iget-object v15, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x:Landroid/media/AudioManager;

    .line 2086
    .line 2087
    :try_start_3
    invoke-virtual {v15}, Landroid/media/AudioManager;->getMode()I

    .line 2088
    .line 2089
    .line 2090
    move-result v15
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 2091
    goto :goto_1c

    .line 2092
    :catchall_3
    nop

    .line 2093
    const/4 v15, 0x0

    .line 2094
    :goto_1c
    new-instance v4, Ljava/lang/StringBuilder;

    .line 2095
    .line 2096
    const-string v11, "disconnection sourceDevice="

    .line 2097
    .line 2098
    invoke-direct {v4, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2099
    .line 2100
    .line 2101
    invoke-static {v10}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 2102
    .line 2103
    .line 2104
    move-result-object v11

    .line 2105
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2106
    .line 2107
    .line 2108
    const-string v11, " am mode="

    .line 2109
    .line 2110
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2111
    .line 2112
    .line 2113
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2114
    .line 2115
    .line 2116
    if-eqz v9, :cond_88

    .line 2117
    .line 2118
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 2119
    .line 2120
    .line 2121
    move-result v11

    .line 2122
    if-nez v11, :cond_87

    .line 2123
    .line 2124
    goto :goto_1d

    .line 2125
    :cond_87
    const/16 v11, 0x20

    .line 2126
    .line 2127
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2128
    .line 2129
    .line 2130
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2131
    .line 2132
    .line 2133
    :cond_88
    :goto_1d
    const-string v9, " no_keep_notif_on_dscn="

    .line 2134
    .line 2135
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2136
    .line 2137
    .line 2138
    sget-object v9, Lׅ/p20;->Q:Lׅ/mt1;

    .line 2139
    .line 2140
    iget-boolean v11, v9, Lׅ/hh;->А:Z

    .line 2141
    .line 2142
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2143
    .line 2144
    .line 2145
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2146
    .line 2147
    .line 2148
    move-result-object v11

    .line 2149
    invoke-static {v6, v13, v7, v11}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2150
    .line 2151
    .line 2152
    sget v7, Lׅ/a01;->В:I

    .line 2153
    .line 2154
    packed-switch v15, :pswitch_data_0

    .line 2155
    .line 2156
    .line 2157
    goto :goto_1e

    .line 2158
    :pswitch_0
    const-string v7, " CALL mode="

    .line 2159
    .line 2160
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2161
    .line 2162
    .line 2163
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2164
    .line 2165
    .line 2166
    if-eqz v14, :cond_89

    .line 2167
    .line 2168
    const-string v7, "cmd_player_dont_resume_after_call"

    .line 2169
    .line 2170
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2171
    .line 2172
    .line 2173
    move-result-object v11

    .line 2174
    invoke-static {v6, v13, v7, v11}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2175
    .line 2176
    .line 2177
    iget-object v7, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 2178
    .line 2179
    iput-boolean v5, v7, Lׅ/zz0;->X:Z

    .line 2180
    .line 2181
    iput-boolean v5, v7, Lׅ/zz0;->y:Z

    .line 2182
    .line 2183
    :cond_89
    iget-boolean v7, v9, Lׅ/hh;->А:Z

    .line 2184
    .line 2185
    if-eqz v7, :cond_8a

    .line 2186
    .line 2187
    const/4 v7, 0x2

    .line 2188
    if-ne v14, v7, :cond_8a

    .line 2189
    .line 2190
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2191
    .line 2192
    .line 2193
    move-result-object v4

    .line 2194
    invoke-static {v6, v13, v1, v4}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2195
    .line 2196
    .line 2197
    invoke-virtual {v0}, Lׅ/c01;->Х()V

    .line 2198
    .line 2199
    .line 2200
    :cond_8a
    if-nez v12, :cond_8b

    .line 2201
    .line 2202
    goto/16 :goto_2d

    .line 2203
    .line 2204
    :cond_8b
    :goto_1e
    if-eq v14, v6, :cond_8e

    .line 2205
    .line 2206
    if-eqz v12, :cond_8c

    .line 2207
    .line 2208
    goto :goto_1f

    .line 2209
    :cond_8c
    sget-object v4, Lׅ/p20;->w0:Lׅ/mt1;

    .line 2210
    .line 2211
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 2212
    .line 2213
    if-eqz v4, :cond_8d

    .line 2214
    .line 2215
    invoke-static {v3, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o(Lׅ/mu;I)Z

    .line 2216
    .line 2217
    .line 2218
    move-result v3

    .line 2219
    if-nez v3, :cond_8d

    .line 2220
    .line 2221
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 2222
    .line 2223
    .line 2224
    :cond_8d
    iget-boolean v2, v9, Lׅ/hh;->А:Z

    .line 2225
    .line 2226
    if-eqz v2, :cond_b7

    .line 2227
    .line 2228
    const/4 v2, 0x0

    .line 2229
    invoke-static {v6, v13, v1, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2230
    .line 2231
    .line 2232
    invoke-virtual {v0}, Lׅ/c01;->Х()V

    .line 2233
    .line 2234
    .line 2235
    goto/16 :goto_2d

    .line 2236
    .line 2237
    :cond_8e
    :goto_1f
    sget-object v0, Lׅ/p20;->w0:Lׅ/mt1;

    .line 2238
    .line 2239
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 2240
    .line 2241
    if-nez v0, :cond_8f

    .line 2242
    .line 2243
    if-eqz v12, :cond_b7

    .line 2244
    .line 2245
    :cond_8f
    invoke-static {v3, v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o(Lׅ/mu;I)Z

    .line 2246
    .line 2247
    .line 2248
    move-result v0

    .line 2249
    if-eqz v0, :cond_91

    .line 2250
    .line 2251
    const/4 v1, 0x2

    .line 2252
    if-ne v10, v1, :cond_90

    .line 2253
    .line 2254
    const/4 v5, 0x1

    .line 2255
    :cond_90
    const-string v0, "cmd_player_pause_playing"

    .line 2256
    .line 2257
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2258
    .line 2259
    const-string v2, "IGNORE as outputDevice="

    .line 2260
    .line 2261
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2262
    .line 2263
    .line 2264
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2265
    .line 2266
    .line 2267
    const-string v2, " isBT="

    .line 2268
    .line 2269
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2270
    .line 2271
    .line 2272
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2273
    .line 2274
    .line 2275
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2276
    .line 2277
    .line 2278
    move-result-object v1

    .line 2279
    invoke-static {v6, v13, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2280
    .line 2281
    .line 2282
    goto/16 :goto_2d

    .line 2283
    .line 2284
    :cond_91
    sget-object v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->K:Lׅ/fd;

    .line 2285
    .line 2286
    const/4 v1, 0x2

    .line 2287
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 2288
    .line 2289
    .line 2290
    invoke-virtual {v0, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 2291
    .line 2292
    .line 2293
    const/4 v1, 0x3

    .line 2294
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 2295
    .line 2296
    .line 2297
    const-string v0, "pausePlaying"

    .line 2298
    .line 2299
    const/4 v1, 0x0

    .line 2300
    invoke-static {v6, v13, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2301
    .line 2302
    .line 2303
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 2304
    .line 2305
    .line 2306
    iget-boolean v0, v9, Lׅ/hh;->А:Z

    .line 2307
    .line 2308
    if-eqz v0, :cond_92

    .line 2309
    .line 2310
    const/4 v3, 0x2

    .line 2311
    goto :goto_20

    .line 2312
    :cond_92
    const/4 v3, 0x0

    .line 2313
    :goto_20
    const-string v0, " pause_on_headset"

    .line 2314
    .line 2315
    invoke-virtual {v13, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 2316
    .line 2317
    .line 2318
    move-result-object v4

    .line 2319
    const/4 v2, 0x5

    .line 2320
    const/4 v5, 0x1

    .line 2321
    const/4 v6, 0x0

    .line 2322
    move-object/from16 v1, p2

    .line 2323
    .line 2324
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 2325
    .line 2326
    .line 2327
    goto/16 :goto_2d

    .line 2328
    .line 2329
    :cond_93
    const v3, 0x7f0d052f

    .line 2330
    .line 2331
    .line 2332
    if-ne v0, v3, :cond_94

    .line 2333
    .line 2334
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 2335
    .line 2336
    invoke-virtual {v0}, Lׅ/o11;->y()V

    .line 2337
    .line 2338
    .line 2339
    return-void

    .line 2340
    :cond_94
    const v3, 0x7f0d0531

    .line 2341
    .line 2342
    .line 2343
    if-ne v0, v3, :cond_95

    .line 2344
    .line 2345
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 2346
    .line 2347
    invoke-virtual {v0}, Lׅ/o11;->у()V

    .line 2348
    .line 2349
    .line 2350
    return-void

    .line 2351
    :cond_95
    const v3, 0x7f0d050f

    .line 2352
    .line 2353
    .line 2354
    if-ne v0, v3, :cond_97

    .line 2355
    .line 2356
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 2357
    .line 2358
    iget v1, v1, Landroid/os/Message;->arg1:I

    .line 2359
    .line 2360
    invoke-virtual {v0}, Lׅ/o11;->Х()Lׅ/m22;

    .line 2361
    .line 2362
    .line 2363
    move-result-object v2

    .line 2364
    if-nez v2, :cond_96

    .line 2365
    .line 2366
    goto/16 :goto_2d

    .line 2367
    .line 2368
    :cond_96
    iget-object v0, v0, Lׅ/o11;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2369
    .line 2370
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 2371
    .line 2372
    const v3, 0x7f0d0037

    .line 2373
    .line 2374
    .line 2375
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2376
    .line 2377
    .line 2378
    move-result-object v0

    .line 2379
    iget-wide v2, v2, Lׅ/m22;->В:J

    .line 2380
    .line 2381
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2382
    .line 2383
    .line 2384
    move-result-object v2

    .line 2385
    const v3, 0x7f0d0022

    .line 2386
    .line 2387
    .line 2388
    invoke-interface {v0, v3, v1, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2389
    .line 2390
    .line 2391
    return-void

    .line 2392
    :cond_97
    const v3, 0x7f0d053e

    .line 2393
    .line 2394
    .line 2395
    if-ne v0, v3, :cond_9a

    .line 2396
    .line 2397
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 2398
    .line 2399
    iget-object v0, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2400
    .line 2401
    if-eqz v0, :cond_99

    .line 2402
    .line 2403
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 2404
    .line 2405
    .line 2406
    move-result-object v1

    .line 2407
    iget-object v1, v1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 2408
    .line 2409
    iget-object v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 2410
    .line 2411
    const-string v3, "com.maxmpz.audioplayer/output.usbx"

    .line 2412
    .line 2413
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2414
    .line 2415
    .line 2416
    move-result v1

    .line 2417
    if-eqz v1, :cond_99

    .line 2418
    .line 2419
    iget-object v1, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 2420
    .line 2421
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 2422
    .line 2423
    .line 2424
    move-result-object v3

    .line 2425
    iget-object v3, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 2426
    .line 2427
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    .line 2428
    .line 2429
    .line 2430
    move-result-object v1

    .line 2431
    check-cast v1, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;

    .line 2432
    .line 2433
    if-eqz v1, :cond_99

    .line 2434
    .line 2435
    iget-boolean v3, v1, Lcom/maxmpz/audioplayer/output/usbx/UsbxPluginService;->y:Z

    .line 2436
    .line 2437
    if-nez v3, :cond_98

    .line 2438
    .line 2439
    const/4 v0, 0x0

    .line 2440
    goto :goto_21

    .line 2441
    :cond_98
    iget v1, v1, Lׅ/jg0;->A:I

    .line 2442
    .line 2443
    const/16 v3, 0x11

    .line 2444
    .line 2445
    invoke-virtual {v0, v1, v3, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С(III)Z

    .line 2446
    .line 2447
    .line 2448
    move-result v0

    .line 2449
    :goto_21
    if-eqz v0, :cond_99

    .line 2450
    .line 2451
    goto/16 :goto_2d

    .line 2452
    .line 2453
    :cond_99
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 2454
    .line 2455
    const v1, 0x7f0d0676

    .line 2456
    .line 2457
    .line 2458
    const/4 v2, 0x0

    .line 2459
    invoke-interface {v0, v1, v5, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2460
    .line 2461
    .line 2462
    return-void

    .line 2463
    :cond_9a
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->m:Lׅ/q01;

    .line 2464
    .line 2465
    if-eqz v0, :cond_ae

    .line 2466
    .line 2467
    iget-object v3, v0, Lׅ/q01;->В:Lcom/maxmpz/widget/MsgBus;

    .line 2468
    .line 2469
    const-string v4, "PSMilkHelper"

    .line 2470
    .line 2471
    iget-object v7, v0, Lׅ/q01;->B:Lׅ/gu0;

    .line 2472
    .line 2473
    iget v8, v1, Landroid/os/Message;->what:I

    .line 2474
    .line 2475
    const v9, 0x7f0d00e7

    .line 2476
    .line 2477
    .line 2478
    if-ne v8, v9, :cond_9b

    .line 2479
    .line 2480
    iget-object v3, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2481
    .line 2482
    instance-of v4, v3, Ljava/lang/Long;

    .line 2483
    .line 2484
    if-eqz v4, :cond_ac

    .line 2485
    .line 2486
    iget v4, v1, Landroid/os/Message;->arg1:I

    .line 2487
    .line 2488
    check-cast v3, Ljava/lang/Long;

    .line 2489
    .line 2490
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 2491
    .line 2492
    .line 2493
    move-result-wide v7

    .line 2494
    invoke-virtual {v0, v4, v7, v8}, Lׅ/q01;->х(IJ)V

    .line 2495
    .line 2496
    .line 2497
    goto/16 :goto_27

    .line 2498
    .line 2499
    :cond_9b
    const v9, 0x7f0d00e6

    .line 2500
    .line 2501
    .line 2502
    if-ne v8, v9, :cond_9d

    .line 2503
    .line 2504
    iget-object v3, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2505
    .line 2506
    instance-of v7, v3, Landroid/net/Uri;

    .line 2507
    .line 2508
    if-eqz v7, :cond_9c

    .line 2509
    .line 2510
    check-cast v3, Landroid/net/Uri;

    .line 2511
    .line 2512
    invoke-virtual {v0, v6, v3}, Lׅ/q01;->B(ZLandroid/net/Uri;)Z

    .line 2513
    .line 2514
    .line 2515
    goto/16 :goto_27

    .line 2516
    .line 2517
    :cond_9c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2518
    .line 2519
    const-string v7, "cmd_load_milk_uri bad Uri="

    .line 2520
    .line 2521
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2522
    .line 2523
    .line 2524
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2525
    .line 2526
    .line 2527
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2528
    .line 2529
    .line 2530
    move-result-object v0

    .line 2531
    invoke-static {v4, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 2532
    .line 2533
    .line 2534
    goto/16 :goto_27

    .line 2535
    .line 2536
    :cond_9d
    const v9, 0x7f0d00e8

    .line 2537
    .line 2538
    .line 2539
    if-ne v8, v9, :cond_9e

    .line 2540
    .line 2541
    invoke-virtual {v0, v5}, Lׅ/q01;->А(Z)V

    .line 2542
    .line 2543
    .line 2544
    goto/16 :goto_27

    .line 2545
    .line 2546
    :cond_9e
    const v9, 0x7f0d00e9

    .line 2547
    .line 2548
    .line 2549
    const v10, 0x7f0d0095

    .line 2550
    .line 2551
    .line 2552
    if-ne v8, v9, :cond_a3

    .line 2553
    .line 2554
    :try_start_4
    iget-object v8, v7, Lׅ/gu0;->X:Landroid/database/Cursor;

    .line 2555
    .line 2556
    if-nez v8, :cond_9f

    .line 2557
    .line 2558
    goto :goto_24

    .line 2559
    :cond_9f
    invoke-interface {v8}, Landroid/database/Cursor;->getPosition()I

    .line 2560
    .line 2561
    .line 2562
    move-result v9

    .line 2563
    invoke-interface {v8}, Landroid/database/Cursor;->moveToPrevious()Z

    .line 2564
    .line 2565
    .line 2566
    move-result v11

    .line 2567
    if-eqz v11, :cond_a0

    .line 2568
    .line 2569
    const/4 v9, 0x1

    .line 2570
    goto :goto_22

    .line 2571
    :cond_a0
    invoke-interface {v8, v9}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 2572
    .line 2573
    .line 2574
    const/4 v9, -0x6

    .line 2575
    :goto_22
    if-ge v9, v6, :cond_a2

    .line 2576
    .line 2577
    invoke-interface {v8}, Landroid/database/Cursor;->moveToLast()Z

    .line 2578
    .line 2579
    .line 2580
    move-result v8

    .line 2581
    if-eqz v8, :cond_a1

    .line 2582
    .line 2583
    const/4 v9, 0x1

    .line 2584
    goto :goto_23

    .line 2585
    :cond_a1
    const/4 v9, -0x1

    .line 2586
    :cond_a2
    :goto_23
    invoke-virtual {v7, v9}, Lׅ/gu0;->y(I)V

    .line 2587
    .line 2588
    .line 2589
    move/from16 v19, v9

    .line 2590
    .line 2591
    :goto_24
    if-lez v19, :cond_ac

    .line 2592
    .line 2593
    iput-boolean v6, v0, Lׅ/q01;->А:Z

    .line 2594
    .line 2595
    iget-object v0, v7, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 2596
    .line 2597
    if-eqz v0, :cond_ac

    .line 2598
    .line 2599
    invoke-interface {v3, v10, v5, v5, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 2600
    .line 2601
    .line 2602
    goto/16 :goto_27

    .line 2603
    .line 2604
    :catchall_4
    move-exception v0

    .line 2605
    const-string v3, ""

    .line 2606
    .line 2607
    invoke-static {v4, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2608
    .line 2609
    .line 2610
    goto/16 :goto_27

    .line 2611
    .line 2612
    :cond_a3
    const v4, 0x7f0d00ea

    .line 2613
    .line 2614
    .line 2615
    if-ne v8, v4, :cond_a4

    .line 2616
    .line 2617
    iget v4, v1, Landroid/os/Message;->arg1:I

    .line 2618
    .line 2619
    invoke-virtual {v7, v4}, Lׅ/gu0;->Х(I)Z

    .line 2620
    .line 2621
    .line 2622
    move-result v4

    .line 2623
    if-eqz v4, :cond_ac

    .line 2624
    .line 2625
    iput-boolean v6, v0, Lׅ/q01;->А:Z

    .line 2626
    .line 2627
    invoke-virtual {v0}, Lׅ/q01;->x()V

    .line 2628
    .line 2629
    .line 2630
    iget-object v4, v7, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 2631
    .line 2632
    invoke-interface {v3, v10, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2633
    .line 2634
    .line 2635
    invoke-virtual {v0, v6}, Lׅ/q01;->X(Z)V

    .line 2636
    .line 2637
    .line 2638
    goto/16 :goto_27

    .line 2639
    .line 2640
    :cond_a4
    const v4, 0x7f0d00ec

    .line 2641
    .line 2642
    .line 2643
    if-ne v8, v4, :cond_a8

    .line 2644
    .line 2645
    iget v3, v1, Landroid/os/Message;->arg1:I

    .line 2646
    .line 2647
    iget v4, v1, Landroid/os/Message;->arg2:I

    .line 2648
    .line 2649
    if-eqz v3, :cond_a5

    .line 2650
    .line 2651
    const/4 v3, 0x1

    .line 2652
    goto :goto_25

    .line 2653
    :cond_a5
    const/4 v3, 0x0

    .line 2654
    :goto_25
    if-eqz v4, :cond_a7

    .line 2655
    .line 2656
    if-eqz v3, :cond_a6

    .line 2657
    .line 2658
    iget v4, v0, Lׅ/q01;->A:I

    .line 2659
    .line 2660
    add-int/2addr v4, v6

    .line 2661
    iput v4, v0, Lׅ/q01;->A:I

    .line 2662
    .line 2663
    :cond_a6
    if-eqz v3, :cond_ac

    .line 2664
    .line 2665
    invoke-virtual {v0}, Lׅ/q01;->x()V

    .line 2666
    .line 2667
    .line 2668
    goto/16 :goto_27

    .line 2669
    .line 2670
    :cond_a7
    if-eqz v3, :cond_ac

    .line 2671
    .line 2672
    iget v3, v0, Lׅ/q01;->A:I

    .line 2673
    .line 2674
    add-int/lit8 v3, v3, -0x1

    .line 2675
    .line 2676
    iput v3, v0, Lׅ/q01;->A:I

    .line 2677
    .line 2678
    if-nez v3, :cond_ac

    .line 2679
    .line 2680
    iget-object v0, v0, Lׅ/q01;->х:Lׅ/v8;

    .line 2681
    .line 2682
    invoke-virtual {v0, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 2683
    .line 2684
    .line 2685
    goto :goto_27

    .line 2686
    :cond_a8
    const v4, 0x7f0d00eb

    .line 2687
    .line 2688
    .line 2689
    if-ne v8, v4, :cond_a9

    .line 2690
    .line 2691
    iget v4, v1, Landroid/os/Message;->arg1:I

    .line 2692
    .line 2693
    sget-object v8, Lׅ/pl2;->х:Lׅ/wt0;

    .line 2694
    .line 2695
    invoke-interface {v8}, Lׅ/wt0;->B()I

    .line 2696
    .line 2697
    .line 2698
    move-result v8

    .line 2699
    if-eq v8, v4, :cond_ac

    .line 2700
    .line 2701
    sget-object v8, Lׅ/pl2;->х:Lׅ/wt0;

    .line 2702
    .line 2703
    invoke-interface {v8, v4}, Lׅ/wt0;->В(I)V

    .line 2704
    .line 2705
    .line 2706
    invoke-virtual {v7, v5}, Lׅ/gu0;->х(Z)Z

    .line 2707
    .line 2708
    .line 2709
    move-result v4

    .line 2710
    if-eqz v4, :cond_ac

    .line 2711
    .line 2712
    iput-boolean v6, v0, Lׅ/q01;->А:Z

    .line 2713
    .line 2714
    iget-object v4, v7, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 2715
    .line 2716
    invoke-interface {v3, v10, v5, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2717
    .line 2718
    .line 2719
    invoke-virtual {v0, v6}, Lׅ/q01;->X(Z)V

    .line 2720
    .line 2721
    .line 2722
    goto :goto_27

    .line 2723
    :cond_a9
    const v4, 0x7f0d004a

    .line 2724
    .line 2725
    .line 2726
    if-ne v8, v4, :cond_aa

    .line 2727
    .line 2728
    invoke-virtual {v7, v6}, Lׅ/gu0;->х(Z)Z

    .line 2729
    .line 2730
    .line 2731
    move-result v4

    .line 2732
    if-eqz v4, :cond_ac

    .line 2733
    .line 2734
    iput-boolean v6, v0, Lׅ/q01;->А:Z

    .line 2735
    .line 2736
    iget-object v0, v7, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 2737
    .line 2738
    invoke-interface {v3, v10, v5, v5, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2739
    .line 2740
    .line 2741
    goto :goto_27

    .line 2742
    :cond_aa
    const v4, 0x7f0d04e5

    .line 2743
    .line 2744
    .line 2745
    if-ne v8, v4, :cond_ad

    .line 2746
    .line 2747
    invoke-virtual {v7, v6}, Lׅ/gu0;->х(Z)Z

    .line 2748
    .line 2749
    .line 2750
    move-result v4

    .line 2751
    if-eqz v4, :cond_ab

    .line 2752
    .line 2753
    iput-boolean v6, v0, Lׅ/q01;->А:Z

    .line 2754
    .line 2755
    goto :goto_26

    .line 2756
    :cond_ab
    sget-object v4, Lׅ/cu0;->x:Lׅ/cu0;

    .line 2757
    .line 2758
    sget-object v4, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 2759
    .line 2760
    invoke-virtual {v4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2761
    .line 2762
    .line 2763
    move-result-object v4

    .line 2764
    const-string v8, "1"

    .line 2765
    .line 2766
    invoke-virtual {v4, v8}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2767
    .line 2768
    .line 2769
    move-result-object v4

    .line 2770
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2771
    .line 2772
    .line 2773
    move-result-object v4

    .line 2774
    invoke-virtual {v0, v6, v4}, Lׅ/q01;->B(ZLandroid/net/Uri;)Z

    .line 2775
    .line 2776
    .line 2777
    :goto_26
    iget-object v0, v7, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 2778
    .line 2779
    invoke-interface {v3, v10, v5, v5, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2780
    .line 2781
    .line 2782
    :cond_ac
    :goto_27
    const/4 v0, 0x1

    .line 2783
    goto :goto_28

    .line 2784
    :cond_ad
    const/4 v0, 0x0

    .line 2785
    :goto_28
    if-ne v0, v6, :cond_ae

    .line 2786
    .line 2787
    const/4 v5, 0x1

    .line 2788
    :cond_ae
    if-nez v5, :cond_af

    .line 2789
    .line 2790
    :try_start_5
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 2791
    .line 2792
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2793
    .line 2794
    .line 2795
    move-result-object v0

    .line 2796
    iget v1, v1, Landroid/os/Message;->what:I

    .line 2797
    .line 2798
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 2799
    .line 2800
    .line 2801
    :catchall_5
    :cond_af
    return-void

    .line 2802
    :cond_b0
    :goto_29
    instance-of v0, v3, Landroid/content/Intent;

    .line 2803
    .line 2804
    if-eqz v0, :cond_b8

    .line 2805
    .line 2806
    check-cast v3, Landroid/content/Intent;

    .line 2807
    .line 2808
    iget-object v1, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 2809
    .line 2810
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 2811
    .line 2812
    iget-object v0, v0, Lׅ/c01;->у:Landroid/os/PowerManager$WakeLock;

    .line 2813
    .line 2814
    if-eqz v0, :cond_b1

    .line 2815
    .line 2816
    const-wide/16 v7, 0x3e8

    .line 2817
    .line 2818
    :try_start_6
    invoke-virtual {v0, v7, v8}, Landroid/os/PowerManager$WakeLock;->acquire(J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 2819
    .line 2820
    .line 2821
    goto :goto_2a

    .line 2822
    :catchall_6
    move-exception v0

    .line 2823
    const-string v4, "PSForegroundHelper"

    .line 2824
    .line 2825
    const-string v7, ""

    .line 2826
    .line 2827
    invoke-static {v4, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2828
    .line 2829
    .line 2830
    :cond_b1
    :goto_2a
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 2831
    .line 2832
    const/16 v4, 0xf

    .line 2833
    .line 2834
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 2835
    .line 2836
    .line 2837
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->х()V

    .line 2838
    .line 2839
    .line 2840
    const-string v0, "delay"

    .line 2841
    .line 2842
    invoke-virtual {v3, v0, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 2843
    .line 2844
    .line 2845
    move-result v0

    .line 2846
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 2847
    .line 2848
    iget-object v7, v1, Lׅ/o11;->y:Lׅ/q11;

    .line 2849
    .line 2850
    if-eqz v7, :cond_b2

    .line 2851
    .line 2852
    goto :goto_2b

    .line 2853
    :cond_b2
    const/4 v6, 0x0

    .line 2854
    :goto_2b
    if-eqz v6, :cond_b3

    .line 2855
    .line 2856
    const-string v0, "PlayerServiceCore"

    .line 2857
    .line 2858
    const-string v1, "MSG_START_COMMAND => delayed as mPending"

    .line 2859
    .line 2860
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2861
    .line 2862
    .line 2863
    const/4 v1, 0x2

    .line 2864
    invoke-virtual {v4, v1, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 2865
    .line 2866
    .line 2867
    move-result-object v0

    .line 2868
    const-wide/16 v1, 0x64

    .line 2869
    .line 2870
    invoke-virtual {v4, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 2871
    .line 2872
    .line 2873
    goto :goto_2d

    .line 2874
    :cond_b3
    iget-boolean v1, v1, Lׅ/o11;->Н:Z

    .line 2875
    .line 2876
    if-eqz v1, :cond_b4

    .line 2877
    .line 2878
    if-lez v0, :cond_b5

    .line 2879
    .line 2880
    :cond_b4
    const/4 v7, 0x2

    .line 2881
    goto :goto_2c

    .line 2882
    :cond_b5
    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2883
    .line 2884
    .line 2885
    move-result-object v0

    .line 2886
    invoke-virtual {v2, v0, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c(Ljava/lang/String;Landroid/content/Intent;)V

    .line 2887
    .line 2888
    .line 2889
    goto :goto_2d

    .line 2890
    :goto_2c
    invoke-virtual {v4, v7, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 2891
    .line 2892
    .line 2893
    move-result-object v2

    .line 2894
    if-nez v1, :cond_b6

    .line 2895
    .line 2896
    const/16 v5, 0xc8

    .line 2897
    .line 2898
    :cond_b6
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 2899
    .line 2900
    .line 2901
    move-result v0

    .line 2902
    int-to-long v0, v0

    .line 2903
    invoke-virtual {v4, v2, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 2904
    .line 2905
    .line 2906
    :cond_b7
    :goto_2d
    return-void

    .line 2907
    :cond_b8
    const-string v0, "PSAPIHandler"

    .line 2908
    .line 2909
    const-string v1, "MSG_API_START_COMMAND !intent"

    .line 2910
    .line 2911
    invoke-static {v0, v1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 2912
    .line 2913
    .line 2914
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
