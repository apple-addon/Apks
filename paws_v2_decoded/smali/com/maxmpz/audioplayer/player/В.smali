.class public final Lcom/maxmpz/audioplayer/player/В;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static В(Lcom/maxmpz/audioplayer/processing/Pipeline2;Lׅ/z01;)Lׅ/oz0;
    .locals 23

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 8
    .line 9
    iget v2, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 10
    .line 11
    iget v1, v1, Lׅ/pz0;->B:I

    .line 12
    .line 13
    iget v3, v0, Lׅ/m31;->x:I

    .line 14
    .line 15
    iget v0, v0, Lׅ/m31;->y:I

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    if-gez v3, :cond_0

    .line 19
    .line 20
    const/4 v6, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v6, 0x0

    .line 23
    :goto_0
    packed-switch v0, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    goto :goto_1

    .line 28
    :pswitch_0
    const/4 v7, 0x1

    .line 29
    :goto_1
    if-eqz v7, :cond_1

    .line 30
    .line 31
    if-nez v6, :cond_26

    .line 32
    .line 33
    :cond_1
    const/4 v8, 0x0

    .line 34
    invoke-static {v2, v1, v8}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 35
    .line 36
    .line 37
    move-result-wide v8

    .line 38
    const-wide/high16 v10, -0x8000000000000000L

    .line 39
    .line 40
    and-long/2addr v10, v8

    .line 41
    const-wide/16 v12, 0x0

    .line 42
    .line 43
    const/4 v14, -0x1

    .line 44
    const/4 v15, 0x2

    .line 45
    const/4 v2, 0x3

    .line 46
    cmp-long v16, v10, v12

    .line 47
    .line 48
    if-eqz v16, :cond_a

    .line 49
    .line 50
    const v10, -0x7fffffff

    .line 51
    .line 52
    .line 53
    move-object/from16 v11, p0

    .line 54
    .line 55
    invoke-virtual {v11, v10, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H(II)I

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    if-lez v10, :cond_a

    .line 60
    .line 61
    invoke-static {v10, v5}, Lׅ/w9;->B(IZ)I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    if-lez v11, :cond_2

    .line 66
    .line 67
    const/4 v6, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    move v11, v3

    .line 70
    :goto_2
    invoke-static {v10, v5}, Lׅ/w9;->В(IZ)I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    if-eqz v10, :cond_8

    .line 75
    .line 76
    const v16, 0xffffff

    .line 77
    .line 78
    .line 79
    and-int v10, v10, v16

    .line 80
    .line 81
    if-eq v10, v5, :cond_7

    .line 82
    .line 83
    if-eq v10, v2, :cond_6

    .line 84
    .line 85
    const/16 v16, 0x0

    .line 86
    .line 87
    const/4 v4, 0x4

    .line 88
    if-eq v10, v4, :cond_5

    .line 89
    .line 90
    const/4 v4, 0x5

    .line 91
    if-eq v10, v4, :cond_4

    .line 92
    .line 93
    const/4 v4, 0x6

    .line 94
    if-eq v10, v4, :cond_3

    .line 95
    .line 96
    const/4 v4, -0x1

    .line 97
    goto :goto_3

    .line 98
    :cond_3
    const/16 v4, 0x14

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    const/4 v4, 0x3

    .line 102
    goto :goto_3

    .line 103
    :cond_5
    const/16 v4, 0x15

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_6
    const/16 v16, 0x0

    .line 107
    .line 108
    const/4 v4, 0x2

    .line 109
    goto :goto_3

    .line 110
    :cond_7
    const/16 v16, 0x0

    .line 111
    .line 112
    const/4 v4, 0x1

    .line 113
    :goto_3
    if-eq v4, v14, :cond_9

    .line 114
    .line 115
    const/4 v7, 0x1

    .line 116
    goto :goto_4

    .line 117
    :cond_8
    const/16 v16, 0x0

    .line 118
    .line 119
    :cond_9
    move v4, v0

    .line 120
    goto :goto_4

    .line 121
    :cond_a
    const/16 v16, 0x0

    .line 122
    .line 123
    move v4, v0

    .line 124
    move v11, v3

    .line 125
    :goto_4
    const-wide/high16 v17, 0x2000000000000000L

    .line 126
    .line 127
    and-long v8, v8, v17

    .line 128
    .line 129
    cmp-long v10, v8, v12

    .line 130
    .line 131
    if-eqz v10, :cond_b

    .line 132
    .line 133
    const/4 v8, 0x1

    .line 134
    goto :goto_5

    .line 135
    :cond_b
    const/4 v8, 0x0

    .line 136
    :goto_5
    if-eqz v6, :cond_d

    .line 137
    .line 138
    if-nez v7, :cond_c

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :cond_c
    move/from16 v21, v0

    .line 142
    .line 143
    goto/16 :goto_f

    .line 144
    .line 145
    :cond_d
    :goto_6
    if-eqz v8, :cond_c

    .line 146
    .line 147
    move-object/from16 v10, p1

    .line 148
    .line 149
    iget-object v10, v10, Lׅ/z01;->Р:Lׅ/ka1;

    .line 150
    .line 151
    iget-object v10, v10, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v10, Lׅ/mz0;

    .line 154
    .line 155
    new-array v12, v15, [Z

    .line 156
    .line 157
    aput-boolean v6, v12, v16

    .line 158
    .line 159
    aput-boolean v7, v12, v5

    .line 160
    .line 161
    new-array v13, v15, [I

    .line 162
    .line 163
    aput v11, v13, v16

    .line 164
    .line 165
    aput v4, v13, v5

    .line 166
    .line 167
    sget-object v17, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 168
    .line 169
    invoke-virtual/range {v17 .. v17}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->В()J

    .line 170
    .line 171
    .line 172
    move-result-wide v17

    .line 173
    const-wide/high16 v19, -0x100000000000000L

    .line 174
    .line 175
    and-long v17, v17, v19

    .line 176
    .line 177
    const-wide/high16 v19, 0x100000000000000L

    .line 178
    .line 179
    cmp-long v21, v17, v19

    .line 180
    .line 181
    if-nez v21, :cond_13

    .line 182
    .line 183
    aget v10, v13, v16

    .line 184
    .line 185
    aget v14, v13, v5

    .line 186
    .line 187
    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 188
    .line 189
    const/16 v9, 0x1a

    .line 190
    .line 191
    if-lt v15, v9, :cond_11

    .line 192
    .line 193
    if-eq v1, v2, :cond_e

    .line 194
    .line 195
    if-eqz v1, :cond_e

    .line 196
    .line 197
    if-ne v1, v5, :cond_11

    .line 198
    .line 199
    :cond_e
    invoke-static {v14}, Lׅ/yn1;->K(I)I

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    const/16 v9, 0x20

    .line 204
    .line 205
    const v15, 0x2ee00

    .line 206
    .line 207
    .line 208
    if-lt v2, v9, :cond_f

    .line 209
    .line 210
    if-le v10, v15, :cond_f

    .line 211
    .line 212
    const v2, 0x5dc00

    .line 213
    .line 214
    .line 215
    const v10, 0x5dc00

    .line 216
    .line 217
    .line 218
    goto :goto_7

    .line 219
    :cond_f
    const v2, 0xbb80

    .line 220
    .line 221
    .line 222
    if-le v10, v2, :cond_10

    .line 223
    .line 224
    const v10, 0x2ee00

    .line 225
    .line 226
    .line 227
    goto :goto_7

    .line 228
    :cond_10
    const v10, 0xbb80

    .line 229
    .line 230
    .line 231
    :goto_7
    aput-boolean v5, v12, v16

    .line 232
    .line 233
    aput-boolean v5, v12, v5

    .line 234
    .line 235
    :cond_11
    aput v10, v13, v16

    .line 236
    .line 237
    aput v14, v13, v5

    .line 238
    .line 239
    :cond_12
    move/from16 v21, v0

    .line 240
    .line 241
    const/4 v2, 0x1

    .line 242
    goto/16 :goto_e

    .line 243
    .line 244
    :cond_13
    if-ne v1, v2, :cond_12

    .line 245
    .line 246
    if-eqz v10, :cond_12

    .line 247
    .line 248
    aget v9, v13, v16

    .line 249
    .line 250
    aget v15, v13, v5

    .line 251
    .line 252
    if-ne v1, v2, :cond_1b

    .line 253
    .line 254
    iget-object v2, v10, Lׅ/mz0;->у:[I

    .line 255
    .line 256
    const/high16 v18, -0x80000000

    .line 257
    .line 258
    if-eqz v2, :cond_16

    .line 259
    .line 260
    array-length v14, v2

    .line 261
    move/from16 v21, v0

    .line 262
    .line 263
    const/high16 v0, -0x80000000

    .line 264
    .line 265
    const/4 v5, 0x0

    .line 266
    const/16 v19, -0x1

    .line 267
    .line 268
    :goto_8
    if-ge v5, v14, :cond_15

    .line 269
    .line 270
    aget v22, v2, v5

    .line 271
    .line 272
    move-object/from16 p1, v2

    .line 273
    .line 274
    invoke-static/range {v22 .. v22}, Lׅ/yn1;->K(I)I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-le v2, v0, :cond_14

    .line 279
    .line 280
    move v0, v2

    .line 281
    move/from16 v19, v22

    .line 282
    .line 283
    :cond_14
    add-int/lit8 v5, v5, 0x1

    .line 284
    .line 285
    move-object/from16 v2, p1

    .line 286
    .line 287
    goto :goto_8

    .line 288
    :cond_15
    move/from16 v14, v19

    .line 289
    .line 290
    goto :goto_9

    .line 291
    :cond_16
    move/from16 v21, v0

    .line 292
    .line 293
    const/high16 v0, -0x80000000

    .line 294
    .line 295
    const/4 v14, -0x1

    .line 296
    :goto_9
    iget-object v2, v10, Lׅ/mz0;->y:[I

    .line 297
    .line 298
    if-eqz v2, :cond_19

    .line 299
    .line 300
    array-length v5, v2

    .line 301
    move-object/from16 v19, v2

    .line 302
    .line 303
    const/4 v2, 0x0

    .line 304
    const/high16 v10, -0x80000000

    .line 305
    .line 306
    :goto_a
    if-ge v2, v5, :cond_18

    .line 307
    .line 308
    move/from16 v18, v2

    .line 309
    .line 310
    aget v2, v19, v18

    .line 311
    .line 312
    if-le v2, v10, :cond_17

    .line 313
    .line 314
    move v10, v2

    .line 315
    :cond_17
    add-int/lit8 v2, v18, 0x1

    .line 316
    .line 317
    goto :goto_a

    .line 318
    :cond_18
    :goto_b
    const/4 v2, 0x1

    .line 319
    goto :goto_c

    .line 320
    :cond_19
    const/high16 v10, -0x80000000

    .line 321
    .line 322
    goto :goto_b

    .line 323
    :goto_c
    if-gt v2, v10, :cond_1a

    .line 324
    .line 325
    if-ge v10, v9, :cond_1a

    .line 326
    .line 327
    aput-boolean v2, v12, v16

    .line 328
    .line 329
    move v9, v10

    .line 330
    :cond_1a
    if-lez v0, :cond_1c

    .line 331
    .line 332
    invoke-static {v15}, Lׅ/yn1;->K(I)I

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    if-le v5, v0, :cond_1c

    .line 337
    .line 338
    aput-boolean v2, v12, v2

    .line 339
    .line 340
    move v15, v14

    .line 341
    goto :goto_d

    .line 342
    :cond_1b
    move/from16 v21, v0

    .line 343
    .line 344
    const/4 v2, 0x1

    .line 345
    :cond_1c
    :goto_d
    aput v9, v13, v16

    .line 346
    .line 347
    aput v15, v13, v2

    .line 348
    .line 349
    :goto_e
    if-nez v6, :cond_1d

    .line 350
    .line 351
    aget v11, v13, v16

    .line 352
    .line 353
    aget-boolean v6, v12, v16

    .line 354
    .line 355
    :cond_1d
    if-nez v7, :cond_1e

    .line 356
    .line 357
    aget v4, v13, v2

    .line 358
    .line 359
    aget-boolean v7, v12, v2

    .line 360
    .line 361
    :cond_1e
    :goto_f
    const/4 v0, 0x2

    .line 362
    if-ne v1, v0, :cond_21

    .line 363
    .line 364
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 365
    .line 366
    const/16 v1, 0x19

    .line 367
    .line 368
    if-gt v0, v1, :cond_21

    .line 369
    .line 370
    const v0, 0xac44

    .line 371
    .line 372
    .line 373
    if-gt v11, v0, :cond_1f

    .line 374
    .line 375
    const/4 v2, 0x1

    .line 376
    goto :goto_10

    .line 377
    :cond_1f
    const v2, 0xbb80

    .line 378
    .line 379
    .line 380
    if-ne v11, v2, :cond_20

    .line 381
    .line 382
    const/4 v2, 0x1

    .line 383
    if-le v4, v2, :cond_20

    .line 384
    .line 385
    const/16 v2, 0x14

    .line 386
    .line 387
    goto :goto_10

    .line 388
    :cond_20
    move v2, v4

    .line 389
    :goto_10
    invoke-static {v2}, Lׅ/yn1;->c(I)Z

    .line 390
    .line 391
    .line 392
    move-result v7

    .line 393
    move v4, v2

    .line 394
    :cond_21
    if-eqz v6, :cond_23

    .line 395
    .line 396
    invoke-static {v11}, Lׅ/pl2;->b(I)Z

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    if-nez v0, :cond_22

    .line 401
    .line 402
    goto :goto_11

    .line 403
    :cond_22
    move v3, v11

    .line 404
    goto :goto_12

    .line 405
    :cond_23
    :goto_11
    xor-int/lit8 v0, v8, 0x1

    .line 406
    .line 407
    move v7, v0

    .line 408
    :goto_12
    if-eqz v7, :cond_24

    .line 409
    .line 410
    invoke-static {v4}, Lׅ/yn1;->c(I)Z

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    if-nez v0, :cond_25

    .line 415
    .line 416
    :cond_24
    const/16 v20, 0x1

    .line 417
    .line 418
    goto :goto_13

    .line 419
    :cond_25
    move v0, v4

    .line 420
    goto :goto_14

    .line 421
    :goto_13
    xor-int/lit8 v7, v8, 0x1

    .line 422
    .line 423
    move/from16 v0, v21

    .line 424
    .line 425
    :cond_26
    :goto_14
    new-instance v1, Lׅ/rz0;

    .line 426
    .line 427
    invoke-direct {v1, v3, v0, v6, v7}, Lׅ/rz0;-><init>(IIZZ)V

    .line 428
    .line 429
    .line 430
    invoke-static {v0}, Lׅ/yn1;->К(I)I

    .line 431
    .line 432
    .line 433
    move-result v0

    .line 434
    new-instance v2, Lׅ/oz0;

    .line 435
    .line 436
    invoke-direct {v2, v1, v0}, Lׅ/oz0;-><init>(Lׅ/rz0;I)V

    .line 437
    .line 438
    .line 439
    return-object v2

    .line 440
    nop

    .line 441
    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
