.class public final Lׅ/u01;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static A(Ljava/nio/ByteBuffer;Lׅ/j30;Lcom/auris/audioplayer/plugin/NativePluginInfo;III)J
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lׅ/j30;->H:Lׅ/ti0;

    .line 11
    .line 12
    iget v2, v2, Lׅ/qg0;->А:I

    .line 13
    .line 14
    iget-object v3, v1, Lׅ/j30;->Р:Lׅ/ti0;

    .line 15
    .line 16
    iget v3, v3, Lׅ/qg0;->А:I

    .line 17
    .line 18
    iget-object v4, v1, Lׅ/j30;->P:Lׅ/ti0;

    .line 19
    .line 20
    iget v4, v4, Lׅ/qg0;->А:I

    .line 21
    .line 22
    iget-object v5, v1, Lׅ/j30;->p:Lׅ/qi0;

    .line 23
    .line 24
    iget-boolean v5, v5, Lׅ/ih;->А:Z

    .line 25
    .line 26
    iget-object v6, v1, Lׅ/j30;->О:Lׅ/qi0;

    .line 27
    .line 28
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 29
    .line 30
    iget-object v7, v1, Lׅ/j30;->O:Lׅ/qi0;

    .line 31
    .line 32
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 33
    .line 34
    iget-object v8, v1, Lׅ/j30;->о:Lׅ/qi0;

    .line 35
    .line 36
    iget-boolean v8, v8, Lׅ/ih;->А:Z

    .line 37
    .line 38
    iget-object v9, v1, Lׅ/j30;->o:Lׅ/qi0;

    .line 39
    .line 40
    iget-boolean v9, v9, Lׅ/ih;->А:Z

    .line 41
    .line 42
    iget-object v10, v1, Lׅ/j30;->С:Lׅ/qi0;

    .line 43
    .line 44
    iget-boolean v10, v10, Lׅ/ih;->А:Z

    .line 45
    .line 46
    sget-object v11, Lׅ/b40;->J1:Lׅ/xu1;

    .line 47
    .line 48
    iget-boolean v11, v11, Lׅ/ih;->А:Z

    .line 49
    .line 50
    iget-object v12, v1, Lׅ/j30;->c:Lׅ/ti0;

    .line 51
    .line 52
    iget v12, v12, Lׅ/qg0;->А:I

    .line 53
    .line 54
    iget-object v13, v1, Lׅ/j30;->с:Lׅ/ti0;

    .line 55
    .line 56
    iget v13, v13, Lׅ/qg0;->А:I

    .line 57
    .line 58
    iget-object v14, v1, Lׅ/j30;->р:Lׅ/ti0;

    .line 59
    .line 60
    iget v14, v14, Lׅ/qg0;->А:I

    .line 61
    .line 62
    iget-object v15, v1, Lׅ/j30;->b:Lׅ/ti0;

    .line 63
    .line 64
    iget v15, v15, Lׅ/qg0;->А:I

    .line 65
    .line 66
    move/from16 v16, v5

    .line 67
    .line 68
    iget-object v5, v1, Lׅ/j30;->d:Lׅ/ti0;

    .line 69
    .line 70
    iget v5, v5, Lׅ/qg0;->А:I

    .line 71
    .line 72
    const v17, 0x3ff03ff0

    .line 73
    .line 74
    .line 75
    and-int v5, v5, v17

    .line 76
    .line 77
    move/from16 v17, v6

    .line 78
    .line 79
    iget-object v6, v1, Lׅ/j30;->i:Lׅ/ti0;

    .line 80
    .line 81
    iget v6, v6, Lׅ/qg0;->А:I

    .line 82
    .line 83
    move/from16 v18, v7

    .line 84
    .line 85
    sget-object v7, Lׅ/b40;->Н:Lׅ/xu1;

    .line 86
    .line 87
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 88
    .line 89
    if-eqz v7, :cond_0

    .line 90
    .line 91
    if-nez v16, :cond_0

    .line 92
    .line 93
    const-wide/16 v19, 0x10

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    const-wide/16 v19, 0x0

    .line 97
    .line 98
    :goto_0
    if-eqz v9, :cond_1

    .line 99
    .line 100
    const-wide/16 v21, 0x80

    .line 101
    .line 102
    or-long v19, v19, v21

    .line 103
    .line 104
    :cond_1
    if-eqz v17, :cond_2

    .line 105
    .line 106
    const-wide/16 v16, 0x20

    .line 107
    .line 108
    or-long v19, v19, v16

    .line 109
    .line 110
    :cond_2
    if-eqz v18, :cond_3

    .line 111
    .line 112
    const-wide/16 v16, 0x40

    .line 113
    .line 114
    or-long v19, v19, v16

    .line 115
    .line 116
    :cond_3
    sget-object v7, Lׅ/b40;->e:Lׅ/av1;

    .line 117
    .line 118
    iget v7, v7, Lׅ/qg0;->А:I

    .line 119
    .line 120
    if-eqz v7, :cond_4

    .line 121
    .line 122
    const-wide/16 v16, 0x1000

    .line 123
    .line 124
    or-long v19, v19, v16

    .line 125
    .line 126
    :cond_4
    iget-object v7, v1, Lׅ/j30;->j:Lׅ/qi0;

    .line 127
    .line 128
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 129
    .line 130
    if-eqz v7, :cond_5

    .line 131
    .line 132
    const-wide/32 v16, 0x10000

    .line 133
    .line 134
    .line 135
    or-long v19, v19, v16

    .line 136
    .line 137
    :cond_5
    iget-object v7, v1, Lׅ/j30;->k:Lׅ/qi0;

    .line 138
    .line 139
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 140
    .line 141
    if-eqz v7, :cond_6

    .line 142
    .line 143
    const-wide v16, 0x100000000L

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    or-long v19, v19, v16

    .line 149
    .line 150
    :cond_6
    iget-object v7, v1, Lׅ/j30;->m:Lׅ/qi0;

    .line 151
    .line 152
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 153
    .line 154
    if-eqz v7, :cond_7

    .line 155
    .line 156
    const-wide/32 v16, 0x20000

    .line 157
    .line 158
    .line 159
    or-long v19, v19, v16

    .line 160
    .line 161
    :cond_7
    iget-object v7, v1, Lׅ/j30;->n:Lׅ/qi0;

    .line 162
    .line 163
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 164
    .line 165
    if-eqz v7, :cond_8

    .line 166
    .line 167
    const-wide/32 v16, 0x80000

    .line 168
    .line 169
    .line 170
    or-long v19, v19, v16

    .line 171
    .line 172
    :cond_8
    iget-object v7, v1, Lׅ/j30;->q:Lׅ/ti0;

    .line 173
    .line 174
    iget v7, v7, Lׅ/qg0;->А:I

    .line 175
    .line 176
    const/4 v9, 0x1

    .line 177
    if-ne v7, v9, :cond_9

    .line 178
    .line 179
    const-wide/32 v16, 0x40000

    .line 180
    .line 181
    .line 182
    or-long v19, v19, v16

    .line 183
    .line 184
    :cond_9
    const/4 v7, -0x2

    .line 185
    const/16 v16, 0x0

    .line 186
    .line 187
    if-eq v12, v7, :cond_a

    .line 188
    .line 189
    if-nez v12, :cond_b

    .line 190
    .line 191
    sget-object v7, Lׅ/l30;->K:Lׅ/l30;

    .line 192
    .line 193
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    sget-object v7, Lׅ/l30;->o:Lׅ/xu1;

    .line 197
    .line 198
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 199
    .line 200
    if-eqz v7, :cond_b

    .line 201
    .line 202
    :cond_a
    const-wide/32 v17, 0x800000

    .line 203
    .line 204
    .line 205
    or-long v19, v19, v17

    .line 206
    .line 207
    const/4 v12, 0x0

    .line 208
    :cond_b
    const/4 v7, -0x3

    .line 209
    if-ne v12, v7, :cond_d

    .line 210
    .line 211
    if-lez p4, :cond_c

    .line 212
    .line 213
    move/from16 v12, p4

    .line 214
    .line 215
    goto :goto_1

    .line 216
    :cond_c
    const/4 v12, 0x0

    .line 217
    :cond_d
    :goto_1
    const/16 v17, -0x1

    .line 218
    .line 219
    if-ne v13, v7, :cond_f

    .line 220
    .line 221
    if-lez p5, :cond_e

    .line 222
    .line 223
    invoke-static/range {p5 .. p5}, Lׅ/cy0;->o(I)I

    .line 224
    .line 225
    .line 226
    move-result v13

    .line 227
    goto :goto_2

    .line 228
    :cond_e
    const/4 v13, -0x1

    .line 229
    :cond_f
    :goto_2
    if-gez v13, :cond_10

    .line 230
    .line 231
    const/4 v13, -0x1

    .line 232
    :cond_10
    if-gez v12, :cond_11

    .line 233
    .line 234
    const/4 v12, 0x0

    .line 235
    :cond_11
    iget-object v7, v1, Lׅ/j30;->e:Lׅ/ti0;

    .line 236
    .line 237
    iget v7, v7, Lׅ/qg0;->А:I

    .line 238
    .line 239
    if-eq v7, v9, :cond_12

    .line 240
    .line 241
    if-nez v7, :cond_13

    .line 242
    .line 243
    sget-object v7, Lׅ/l30;->K:Lׅ/l30;

    .line 244
    .line 245
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    sget-object v7, Lׅ/l30;->C:Lׅ/xu1;

    .line 249
    .line 250
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 251
    .line 252
    if-eqz v7, :cond_13

    .line 253
    .line 254
    :cond_12
    const-wide/32 v16, 0x2000000

    .line 255
    .line 256
    .line 257
    or-long v19, v19, v16

    .line 258
    .line 259
    :cond_13
    iget-object v7, v1, Lׅ/j30;->f:Lׅ/ti0;

    .line 260
    .line 261
    iget v7, v7, Lׅ/qg0;->А:I

    .line 262
    .line 263
    if-eq v7, v9, :cond_14

    .line 264
    .line 265
    if-nez v7, :cond_15

    .line 266
    .line 267
    sget-object v7, Lׅ/l30;->K:Lׅ/l30;

    .line 268
    .line 269
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    sget-object v7, Lׅ/l30;->С:Lׅ/xu1;

    .line 273
    .line 274
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 275
    .line 276
    if-eqz v7, :cond_15

    .line 277
    .line 278
    :cond_14
    const-wide/32 v16, 0x4000000

    .line 279
    .line 280
    .line 281
    or-long v19, v19, v16

    .line 282
    .line 283
    :cond_15
    iget-object v7, v1, Lׅ/j30;->g:Lׅ/ti0;

    .line 284
    .line 285
    iget v7, v7, Lׅ/qg0;->А:I

    .line 286
    .line 287
    if-eq v7, v9, :cond_16

    .line 288
    .line 289
    if-nez v7, :cond_17

    .line 290
    .line 291
    sget-object v7, Lׅ/l30;->K:Lׅ/l30;

    .line 292
    .line 293
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    sget-object v7, Lׅ/l30;->c:Lׅ/xu1;

    .line 297
    .line 298
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 299
    .line 300
    if-eqz v7, :cond_17

    .line 301
    .line 302
    :cond_16
    const-wide/32 v16, 0x8000000

    .line 303
    .line 304
    .line 305
    or-long v19, v19, v16

    .line 306
    .line 307
    :cond_17
    iget-object v7, v1, Lׅ/j30;->h:Lׅ/qi0;

    .line 308
    .line 309
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 310
    .line 311
    if-eqz v7, :cond_18

    .line 312
    .line 313
    const-wide/32 v16, 0x20000000

    .line 314
    .line 315
    .line 316
    or-long v19, v19, v16

    .line 317
    .line 318
    :cond_18
    if-eqz v8, :cond_19

    .line 319
    .line 320
    const-wide/16 v7, 0x2000

    .line 321
    .line 322
    or-long v19, v19, v7

    .line 323
    .line 324
    :cond_19
    if-eqz v10, :cond_1a

    .line 325
    .line 326
    const-wide/32 v7, 0x100000

    .line 327
    .line 328
    .line 329
    or-long v19, v19, v7

    .line 330
    .line 331
    :cond_1a
    if-eqz v11, :cond_1b

    .line 332
    .line 333
    const-wide/32 v7, 0x200000

    .line 334
    .line 335
    .line 336
    or-long v19, v19, v7

    .line 337
    .line 338
    :cond_1b
    iget-object v7, v1, Lׅ/j30;->r:Lׅ/qi0;

    .line 339
    .line 340
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 341
    .line 342
    if-eqz v7, :cond_1c

    .line 343
    .line 344
    const-wide v7, 0x80000000L

    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    or-long v19, v19, v7

    .line 350
    .line 351
    :cond_1c
    iget-object v7, v1, Lׅ/j30;->s:Lׅ/qi0;

    .line 352
    .line 353
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 354
    .line 355
    if-eqz v7, :cond_1d

    .line 356
    .line 357
    const-wide/16 v7, 0x2

    .line 358
    .line 359
    or-long v19, v19, v7

    .line 360
    .line 361
    :cond_1d
    iget-object v7, v1, Lׅ/j30;->u:Lׅ/qi0;

    .line 362
    .line 363
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 364
    .line 365
    if-eqz v7, :cond_1e

    .line 366
    .line 367
    const-wide/32 v7, 0x40000000

    .line 368
    .line 369
    .line 370
    or-long v19, v19, v7

    .line 371
    .line 372
    :cond_1e
    iget-object v7, v1, Lׅ/j30;->v:Lׅ/qi0;

    .line 373
    .line 374
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 375
    .line 376
    if-eqz v7, :cond_1f

    .line 377
    .line 378
    const-wide/32 v7, 0x10000000

    .line 379
    .line 380
    .line 381
    or-long v19, v19, v7

    .line 382
    .line 383
    :cond_1f
    iget-object v1, v1, Lׅ/j30;->w:Lׅ/qi0;

    .line 384
    .line 385
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 386
    .line 387
    if-eqz v1, :cond_20

    .line 388
    .line 389
    const-wide/32 v7, 0x1000000

    .line 390
    .line 391
    .line 392
    or-long v19, v19, v7

    .line 393
    .line 394
    :cond_20
    move-wide/from16 v7, v19

    .line 395
    .line 396
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 397
    .line 398
    .line 399
    move-object/from16 v1, p2

    .line 400
    .line 401
    iget v1, v1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 402
    .line 403
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 404
    .line 405
    .line 406
    move/from16 v1, p3

    .line 407
    .line 408
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 418
    .line 419
    .line 420
    const/4 v1, 0x3

    .line 421
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v0, v7, v8}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0, v14}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0, v12}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v0, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 434
    .line 435
    .line 436
    invoke-virtual {v0, v15}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v6}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 443
    .line 444
    .line 445
    return-wide v7
.end method

.method public static B(Lׅ/j30;Ljava/lang/String;I)V
    .locals 1

    .line 1
    sget-boolean v0, Lׅ/s41;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    const-string p2, "com.auris.audioplayer/output.usbx"

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iget-object p0, p0, Lׅ/j30;->l:Lׅ/qi0;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lׅ/ih;->у(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static final H(Ljava/lang/String;Z)Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/4 v3, 0x6

    .line 5
    const/4 v4, 0x0

    .line 6
    if-ge v1, v3, :cond_3

    .line 7
    .line 8
    const-string v3, "com.auris.audioplayer/output.cc"

    .line 9
    .line 10
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    const/4 v6, 0x5

    .line 15
    if-nez v5, :cond_0

    .line 16
    .line 17
    if-ne v1, v6, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    if-ne v1, v6, :cond_2

    .line 26
    .line 27
    :cond_1
    invoke-static {p0, v4, v1, p1}, Lׅ/u01;->Р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    or-int/2addr v2, v3

    .line 32
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    sget-object v1, Lׅ/l30;->K:Lׅ/l30;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lׅ/l30;->h()Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {}, Lׅ/l30;->g()Lׅ/y30;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    :cond_4
    :goto_1
    if-ge v0, v5, :cond_5

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    check-cast v6, Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v3, v6, v4}, Lׅ/x30;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-static {v7, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_4

    .line 71
    .line 72
    invoke-static {v6}, Lׅ/u01;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-static {v7}, Lׅ/su0;->x(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    invoke-static {v6}, Lׅ/u01;->у(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-static {p0, v6, v7, p1}, Lׅ/u01;->Р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    or-int/2addr v2, v6

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    return v2
.end method

.method public static K(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x6

    .line 5
    invoke-static {p0, v0, v1, v2}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    const/16 v4, 0x5f

    .line 13
    .line 14
    invoke-static {p0, v4, v0, v3}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v5, 0x0

    .line 19
    if-le v3, v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    add-int/lit8 v6, v6, -0x2

    .line 26
    .line 27
    if-ge v3, v6, :cond_1

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    add-int/lit8 p1, p1, -0x1

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-ne p1, v4, :cond_1

    .line 42
    .line 43
    :cond_0
    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object p0, v5

    .line 49
    :goto_0
    if-eqz p0, :cond_3

    .line 50
    .line 51
    sget-object p1, Lׅ/uh;->х:[Ljava/lang/String;

    .line 52
    .line 53
    :goto_1
    if-ge v1, v2, :cond_3

    .line 54
    .line 55
    aget-object v0, p1, v1

    .line 56
    .line 57
    invoke-static {v0, p0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    if-le v3, v4, :cond_2

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    sub-int/2addr v3, v4

    .line 84
    add-int/lit8 v3, v3, -0x1

    .line 85
    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    const/16 v4, 0x2e

    .line 91
    .line 92
    if-ne v3, v4, :cond_2

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    return-object v5
.end method

.method public static P(Lׅ/j30;Z)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/j30;->o:Lׅ/qi0;

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/j30;->d:Lׅ/ti0;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/j30;->r:Lׅ/qi0;

    .line 8
    .line 9
    iget-object v4, v0, Lׅ/j30;->i:Lׅ/ti0;

    .line 10
    .line 11
    iget-object v5, v0, Lׅ/j30;->р:Lׅ/ti0;

    .line 12
    .line 13
    iget-object v6, v0, Lׅ/j30;->Н:Lׅ/ti0;

    .line 14
    .line 15
    iget-object v7, v0, Lׅ/j30;->P:Lׅ/ti0;

    .line 16
    .line 17
    iget-object v8, v0, Lׅ/j30;->Р:Lׅ/ti0;

    .line 18
    .line 19
    iget-object v9, v0, Lׅ/j30;->H:Lׅ/ti0;

    .line 20
    .line 21
    const/high16 v10, 0x100000

    .line 22
    .line 23
    invoke-static {v10}, Lׅ/u31;->j(I)I

    .line 24
    .line 25
    .line 26
    move-result v10

    .line 27
    iget-object v11, v0, Lׅ/j30;->K:Ljava/lang/String;

    .line 28
    .line 29
    const/4 v12, 0x1

    .line 30
    invoke-static {v11, v12}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v13

    .line 34
    invoke-static {v11, v12}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 35
    .line 36
    .line 37
    move-result v11

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0, v12}, Lׅ/y40;->К(Z)Ljava/util/LinkedHashMap;

    .line 41
    .line 42
    .line 43
    move-result-object v14

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v14, 0x0

    .line 46
    :goto_0
    invoke-virtual {v0}, Lׅ/y40;->А()Z

    .line 47
    .line 48
    .line 49
    const-string v15, "com.auris.audioplayer/output.athd"

    .line 50
    .line 51
    invoke-virtual {v15, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v15

    .line 55
    const-string v12, "com.auris.audioplayer/output.at"

    .line 56
    .line 57
    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v12

    .line 61
    move/from16 p1, v12

    .line 62
    .line 63
    const-string v12, "com.auris.audioplayer/output.cc"

    .line 64
    .line 65
    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    move/from16 v17, v12

    .line 70
    .line 71
    sget-object v12, Lׅ/o01;->X:Lׅ/o01;

    .line 72
    .line 73
    invoke-virtual {v12, v11, v13}, Lׅ/o01;->B(ILjava/lang/String;)Lׅ/o01;

    .line 74
    .line 75
    .line 76
    move-result-object v12

    .line 77
    move/from16 v18, v15

    .line 78
    .line 79
    iget v15, v12, Lׅ/o01;->B:I

    .line 80
    .line 81
    invoke-virtual {v9, v15}, Lׅ/qg0;->у(I)V

    .line 82
    .line 83
    .line 84
    iget v15, v12, Lׅ/o01;->А:I

    .line 85
    .line 86
    invoke-virtual {v8, v15}, Lׅ/qg0;->у(I)V

    .line 87
    .line 88
    .line 89
    iget v15, v12, Lׅ/o01;->A:I

    .line 90
    .line 91
    invoke-virtual {v7, v15}, Lׅ/qg0;->у(I)V

    .line 92
    .line 93
    .line 94
    iget v15, v12, Lׅ/o01;->В:I

    .line 95
    .line 96
    invoke-virtual {v6, v15}, Lׅ/qg0;->у(I)V

    .line 97
    .line 98
    .line 99
    iget v12, v12, Lׅ/o01;->х:I

    .line 100
    .line 101
    invoke-virtual {v5, v12}, Lׅ/qg0;->у(I)V

    .line 102
    .line 103
    .line 104
    const/4 v12, 0x0

    .line 105
    if-eqz v18, :cond_1

    .line 106
    .line 107
    invoke-virtual {v4, v10}, Lׅ/qg0;->у(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, v12}, Lׅ/ih;->у(Z)V

    .line 111
    .line 112
    .line 113
    const v15, 0x5500ff0

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, v15}, Lׅ/qg0;->у(I)V

    .line 117
    .line 118
    .line 119
    :cond_1
    const-string v15, "com.auris.audioplayer/output.usbx"

    .line 120
    .line 121
    invoke-virtual {v15, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v15

    .line 125
    if-eqz v15, :cond_2

    .line 126
    .line 127
    invoke-virtual {v4, v10}, Lׅ/qg0;->у(I)V

    .line 128
    .line 129
    .line 130
    const/4 v4, 0x1

    .line 131
    invoke-virtual {v3, v4}, Lׅ/ih;->у(Z)V

    .line 132
    .line 133
    .line 134
    const v3, 0xff00ff0

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, v3}, Lׅ/qg0;->у(I)V

    .line 138
    .line 139
    .line 140
    invoke-static {v0, v13, v11}, Lׅ/u01;->B(Lׅ/j30;Ljava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    :cond_2
    const/16 v2, 0x19

    .line 144
    .line 145
    const/16 v3, 0x18

    .line 146
    .line 147
    const/4 v10, 0x3

    .line 148
    const/16 v13, 0x1c

    .line 149
    .line 150
    if-eqz v17, :cond_4

    .line 151
    .line 152
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 153
    .line 154
    if-lt v4, v13, :cond_3

    .line 155
    .line 156
    sget-boolean v4, Lׅ/s41;->В:Z

    .line 157
    .line 158
    if-eqz v4, :cond_3

    .line 159
    .line 160
    const/16 v4, 0x708

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_3
    const/16 v4, 0x5dc

    .line 164
    .line 165
    :goto_1
    const/16 v15, 0x1f4

    .line 166
    .line 167
    invoke-virtual {v5, v15}, Lׅ/qg0;->у(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v9, v4}, Lׅ/qg0;->у(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v12}, Lׅ/ih;->у(Z)V

    .line 174
    .line 175
    .line 176
    const/4 v4, 0x1

    .line 177
    invoke-virtual {v0, v4}, Lׅ/j30;->d(Z)V

    .line 178
    .line 179
    .line 180
    iget-object v5, v0, Lׅ/j30;->O:Lׅ/qi0;

    .line 181
    .line 182
    invoke-virtual {v5, v4}, Lׅ/ih;->у(Z)V

    .line 183
    .line 184
    .line 185
    iget-object v5, v0, Lׅ/j30;->С:Lׅ/qi0;

    .line 186
    .line 187
    invoke-virtual {v5, v4}, Lׅ/ih;->у(Z)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v8, v4}, Lׅ/qg0;->у(I)V

    .line 191
    .line 192
    .line 193
    const/4 v4, -0x1

    .line 194
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v4}, Lׅ/qg0;->у(I)V

    .line 198
    .line 199
    .line 200
    const/4 v4, 0x1

    .line 201
    const/4 v5, 0x0

    .line 202
    const/4 v6, 0x1

    .line 203
    goto :goto_8

    .line 204
    :cond_4
    if-eqz p1, :cond_c

    .line 205
    .line 206
    if-ne v11, v10, :cond_6

    .line 207
    .line 208
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 209
    .line 210
    const/16 v5, 0x17

    .line 211
    .line 212
    if-lt v4, v5, :cond_6

    .line 213
    .line 214
    if-ge v4, v13, :cond_6

    .line 215
    .line 216
    sget-boolean v5, Lׅ/s41;->В:Z

    .line 217
    .line 218
    if-eqz v5, :cond_5

    .line 219
    .line 220
    if-lt v4, v3, :cond_5

    .line 221
    .line 222
    if-le v4, v2, :cond_6

    .line 223
    .line 224
    :cond_5
    const/4 v4, 0x1

    .line 225
    :goto_2
    const/4 v5, 0x2

    .line 226
    goto :goto_3

    .line 227
    :cond_6
    const/4 v4, 0x0

    .line 228
    goto :goto_2

    .line 229
    :goto_3
    if-ne v11, v5, :cond_9

    .line 230
    .line 231
    sget-boolean v5, Lׅ/s41;->y:Z

    .line 232
    .line 233
    if-eqz v5, :cond_8

    .line 234
    .line 235
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 236
    .line 237
    const/16 v6, 0x1a

    .line 238
    .line 239
    if-eq v5, v6, :cond_7

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_7
    :goto_4
    const/4 v5, 0x2

    .line 243
    goto :goto_6

    .line 244
    :cond_8
    :goto_5
    sget-boolean v5, Lׅ/s41;->B:Z

    .line 245
    .line 246
    if-eqz v5, :cond_7

    .line 247
    .line 248
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 249
    .line 250
    if-lt v5, v3, :cond_7

    .line 251
    .line 252
    if-lt v5, v13, :cond_a

    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_9
    :goto_6
    if-ne v11, v5, :cond_b

    .line 256
    .line 257
    sget-boolean v5, Lׅ/s41;->р:Z

    .line 258
    .line 259
    if-eqz v5, :cond_b

    .line 260
    .line 261
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 262
    .line 263
    const/16 v6, 0x1a

    .line 264
    .line 265
    if-ne v5, v6, :cond_b

    .line 266
    .line 267
    :cond_a
    const/4 v4, 0x0

    .line 268
    const/4 v5, 0x1

    .line 269
    :goto_7
    const/4 v6, 0x0

    .line 270
    goto :goto_8

    .line 271
    :cond_b
    move v5, v4

    .line 272
    const/4 v4, 0x0

    .line 273
    goto :goto_7

    .line 274
    :cond_c
    const/4 v4, 0x0

    .line 275
    const/4 v5, 0x0

    .line 276
    goto :goto_7

    .line 277
    :goto_8
    sget-object v7, Lcom/auris/audioplayer/player/AudioPlatform;->B:Lcom/auris/audioplayer/player/AudioPlatform$Companion;

    .line 278
    .line 279
    invoke-virtual {v7}, Lcom/auris/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 280
    .line 281
    .line 282
    move-result v7

    .line 283
    if-eqz v7, :cond_e

    .line 284
    .line 285
    if-eqz v11, :cond_d

    .line 286
    .line 287
    if-ne v11, v10, :cond_e

    .line 288
    .line 289
    :cond_d
    const/4 v5, 0x0

    .line 290
    const/4 v6, 0x1

    .line 291
    :cond_e
    invoke-virtual {v1, v5}, Lׅ/ih;->у(Z)V

    .line 292
    .line 293
    .line 294
    if-eqz v18, :cond_10

    .line 295
    .line 296
    sget-boolean v1, Lׅ/s41;->В:Z

    .line 297
    .line 298
    if-eqz v1, :cond_10

    .line 299
    .line 300
    const/4 v5, 0x2

    .line 301
    if-eq v11, v5, :cond_10

    .line 302
    .line 303
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 304
    .line 305
    if-eq v1, v3, :cond_f

    .line 306
    .line 307
    if-ne v1, v2, :cond_10

    .line 308
    .line 309
    :cond_f
    const/4 v6, 0x1

    .line 310
    :cond_10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 311
    .line 312
    if-ne v1, v13, :cond_11

    .line 313
    .line 314
    if-eqz v18, :cond_11

    .line 315
    .line 316
    if-nez v11, :cond_11

    .line 317
    .line 318
    sget-object v2, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 319
    .line 320
    const-string v3, "mt"

    .line 321
    .line 322
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    if-eqz v2, :cond_11

    .line 327
    .line 328
    const v2, 0x17700

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0, v2}, Lׅ/j30;->e(I)V

    .line 332
    .line 333
    .line 334
    :cond_11
    sget-boolean v2, Lׅ/s41;->В:Z

    .line 335
    .line 336
    if-eqz v2, :cond_12

    .line 337
    .line 338
    const/16 v3, 0x1a

    .line 339
    .line 340
    if-ne v1, v3, :cond_12

    .line 341
    .line 342
    if-eqz v18, :cond_12

    .line 343
    .line 344
    const/4 v5, 0x2

    .line 345
    if-ne v11, v5, :cond_12

    .line 346
    .line 347
    const/4 v6, 0x1

    .line 348
    :cond_12
    if-eqz v18, :cond_15

    .line 349
    .line 350
    const/16 v3, 0x1d

    .line 351
    .line 352
    if-lt v1, v3, :cond_15

    .line 353
    .line 354
    const/16 v3, 0x1e

    .line 355
    .line 356
    if-gt v1, v3, :cond_15

    .line 357
    .line 358
    if-eqz v11, :cond_13

    .line 359
    .line 360
    if-eq v11, v10, :cond_13

    .line 361
    .line 362
    const/4 v5, 0x2

    .line 363
    if-ne v11, v5, :cond_15

    .line 364
    .line 365
    :cond_13
    sget-boolean v3, Lׅ/s41;->р:Z

    .line 366
    .line 367
    if-nez v3, :cond_14

    .line 368
    .line 369
    sget-boolean v3, Lׅ/s41;->А:Z

    .line 370
    .line 371
    if-eqz v3, :cond_15

    .line 372
    .line 373
    :cond_14
    if-nez v2, :cond_15

    .line 374
    .line 375
    sget-boolean v3, Lׅ/s41;->A:Z

    .line 376
    .line 377
    if-nez v3, :cond_15

    .line 378
    .line 379
    :goto_9
    const/4 v3, 0x1

    .line 380
    goto :goto_c

    .line 381
    :cond_15
    const v3, 0xbb80

    .line 382
    .line 383
    .line 384
    if-lt v1, v13, :cond_1a

    .line 385
    .line 386
    if-eqz v18, :cond_18

    .line 387
    .line 388
    if-eqz v2, :cond_17

    .line 389
    .line 390
    const/4 v5, 0x2

    .line 391
    if-eq v11, v5, :cond_16

    .line 392
    .line 393
    if-eq v11, v10, :cond_16

    .line 394
    .line 395
    invoke-virtual {v0, v3}, Lׅ/j30;->e(I)V

    .line 396
    .line 397
    .line 398
    :cond_16
    const/4 v3, 0x1

    .line 399
    if-ne v11, v3, :cond_18

    .line 400
    .line 401
    invoke-virtual {v0, v3}, Lׅ/j30;->d(Z)V

    .line 402
    .line 403
    .line 404
    const/16 v16, 0x1

    .line 405
    .line 406
    :goto_a
    const/4 v3, 0x1

    .line 407
    goto :goto_b

    .line 408
    :cond_17
    sget-boolean v5, Lׅ/s41;->у:Z

    .line 409
    .line 410
    if-eqz v5, :cond_18

    .line 411
    .line 412
    const/4 v5, 0x2

    .line 413
    if-eq v11, v5, :cond_18

    .line 414
    .line 415
    if-eq v11, v10, :cond_18

    .line 416
    .line 417
    invoke-virtual {v0, v3}, Lׅ/j30;->e(I)V

    .line 418
    .line 419
    .line 420
    :cond_18
    move/from16 v16, v6

    .line 421
    .line 422
    goto :goto_a

    .line 423
    :goto_b
    if-eq v11, v3, :cond_19

    .line 424
    .line 425
    const/4 v5, 0x4

    .line 426
    if-eq v11, v5, :cond_19

    .line 427
    .line 428
    move/from16 v3, v16

    .line 429
    .line 430
    goto :goto_c

    .line 431
    :cond_19
    invoke-virtual {v0, v3}, Lׅ/j30;->d(Z)V

    .line 432
    .line 433
    .line 434
    goto :goto_9

    .line 435
    :cond_1a
    const/16 v5, 0x1a

    .line 436
    .line 437
    if-lt v1, v5, :cond_1b

    .line 438
    .line 439
    sget-boolean v5, Lׅ/s41;->y:Z

    .line 440
    .line 441
    if-eqz v5, :cond_1b

    .line 442
    .line 443
    const-string v5, "LM-G710"

    .line 444
    .line 445
    sget-object v7, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 446
    .line 447
    invoke-static {v5, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 448
    .line 449
    .line 450
    move-result v5

    .line 451
    if-eqz v5, :cond_1b

    .line 452
    .line 453
    if-nez v11, :cond_1b

    .line 454
    .line 455
    invoke-virtual {v0, v3}, Lׅ/j30;->e(I)V

    .line 456
    .line 457
    .line 458
    :cond_1b
    move v3, v6

    .line 459
    :goto_c
    if-nez v11, :cond_1c

    .line 460
    .line 461
    sget-boolean v5, Lׅ/s41;->B:Z

    .line 462
    .line 463
    if-eqz v5, :cond_1c

    .line 464
    .line 465
    if-eqz v18, :cond_1c

    .line 466
    .line 467
    iget-object v5, v0, Lׅ/j30;->C:Lׅ/qi0;

    .line 468
    .line 469
    const/4 v6, 0x1

    .line 470
    invoke-virtual {v5, v6}, Lׅ/ih;->у(Z)V

    .line 471
    .line 472
    .line 473
    :cond_1c
    if-eqz v11, :cond_1d

    .line 474
    .line 475
    const/4 v5, 0x2

    .line 476
    if-ne v11, v5, :cond_1e

    .line 477
    .line 478
    :cond_1d
    if-eqz v18, :cond_1e

    .line 479
    .line 480
    sget-boolean v5, Lׅ/w9;->А:Z

    .line 481
    .line 482
    if-eqz v5, :cond_1e

    .line 483
    .line 484
    if-nez v2, :cond_1e

    .line 485
    .line 486
    const/4 v4, 0x1

    .line 487
    :cond_1e
    if-ne v1, v13, :cond_1f

    .line 488
    .line 489
    if-eqz v18, :cond_1f

    .line 490
    .line 491
    sget-boolean v1, Lׅ/s41;->A:Z

    .line 492
    .line 493
    if-nez v1, :cond_1f

    .line 494
    .line 495
    sget-boolean v1, Lׅ/s41;->Х:Z

    .line 496
    .line 497
    if-nez v1, :cond_1f

    .line 498
    .line 499
    if-nez v2, :cond_1f

    .line 500
    .line 501
    sget-boolean v1, Lׅ/s41;->А:Z

    .line 502
    .line 503
    if-nez v1, :cond_1f

    .line 504
    .line 505
    const/4 v4, 0x1

    .line 506
    :cond_1f
    iget-object v1, v0, Lׅ/j30;->о:Lׅ/qi0;

    .line 507
    .line 508
    invoke-virtual {v1, v4}, Lׅ/ih;->у(Z)V

    .line 509
    .line 510
    .line 511
    iget-object v1, v0, Lׅ/j30;->p:Lׅ/qi0;

    .line 512
    .line 513
    invoke-virtual {v1, v3}, Lׅ/ih;->у(Z)V

    .line 514
    .line 515
    .line 516
    if-eqz v14, :cond_20

    .line 517
    .line 518
    invoke-virtual {v0, v12}, Lׅ/y40;->К(Z)Ljava/util/LinkedHashMap;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-virtual {v14, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v0

    .line 526
    const/16 v16, 0x1

    .line 527
    .line 528
    xor-int/lit8 v0, v0, 0x1

    .line 529
    .line 530
    return v0

    .line 531
    :cond_20
    const/16 v16, 0x1

    .line 532
    .line 533
    return v16
.end method

.method public static X(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lׅ/uh;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "_"

    .line 6
    .line 7
    invoke-static {p0, v0, p1, v0}, Lׅ/su0;->о(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lׅ/uh;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p2, "\u001f"

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "_"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static y(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x6

    .line 2
    const/16 v1, 0x5f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p0, v1, v2, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    if-lt v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lׅ/su0;->x(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-gez v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-object v1

    .line 45
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public static А(Lׅ/j30;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/j30;->K:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/j30;->H:Lׅ/ti0;

    .line 4
    .line 5
    iget v1, v1, Lׅ/qg0;->А:I

    .line 6
    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/j30;->Р:Lׅ/ti0;

    .line 10
    .line 11
    iget v1, v1, Lׅ/qg0;->А:I

    .line 12
    .line 13
    if-gtz v1, :cond_6

    .line 14
    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v0, v1}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x6

    .line 30
    if-ge v4, v6, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/16 v4, 0x1f

    .line 34
    .line 35
    invoke-static {v0, v4, v5, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-lez v4, :cond_4

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    add-int/lit8 v6, v6, -0x4

    .line 46
    .line 47
    if-lt v4, v6, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    sub-int/2addr v6, v1

    .line 55
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    const/16 v6, 0x5f

    .line 60
    .line 61
    if-eq v1, v6, :cond_3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-virtual {v0, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    :cond_4
    :goto_0
    if-eqz v2, :cond_6

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_5

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_5
    const/16 v0, 0xff

    .line 77
    .line 78
    if-eq v3, v0, :cond_6

    .line 79
    .line 80
    invoke-static {p0, v5}, Lׅ/u01;->P(Lׅ/j30;Z)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    :goto_1
    return-void
.end method

.method public static final В()Z
    .locals 8

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/16 v1, 0x24

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "HONOR"

    .line 14
    .line 15
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :goto_0
    return v2

    .line 24
    :cond_1
    const/4 v0, 0x1

    .line 25
    invoke-static {v0}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    :cond_2
    :goto_1
    if-ge v4, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    check-cast v5, Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {v5, v0}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    const-string v7, "com.auris.audioplayer/output.athd"

    .line 49
    .line 50
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    invoke-static {v5}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    iget-object v5, v5, Lׅ/j30;->с:Lׅ/ti0;

    .line 61
    .line 62
    iget v6, v5, Lׅ/qg0;->А:I

    .line 63
    .line 64
    const/4 v7, 0x2

    .line 65
    if-ne v6, v7, :cond_2

    .line 66
    .line 67
    const/4 v2, -0x1

    .line 68
    invoke-virtual {v5, v2}, Lׅ/qg0;->у(I)V

    .line 69
    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    return v2
.end method

.method public static К(Ljava/lang/String;Z)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v2, 0x5f

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eq p1, v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    const/4 v0, 0x6

    .line 24
    const/16 v3, 0x1f

    .line 25
    .line 26
    invoke-static {p0, v3, p1, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    add-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    invoke-static {p0, v2, p1, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-le v0, p1, :cond_4

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    add-int/lit8 p1, p1, -0x1

    .line 43
    .line 44
    if-lt v0, p1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    add-int/lit8 p1, v0, 0x1

    .line 48
    .line 49
    invoke-static {p0, v2, p1, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-gt v1, v0, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {p0, p1, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lׅ/su0;->x(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    invoke-static {p0}, Lׅ/su0;->H(I)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    return p0

    .line 71
    :cond_4
    :goto_0
    const/16 p0, 0xff

    .line 72
    .line 73
    return p0
.end method

.method public static final Н(Z)Z
    .locals 7

    .line 1
    sget-object v0, Lׅ/uh;->х:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x6

    .line 8
    if-ge v2, v5, :cond_2

    .line 9
    .line 10
    aget-object v5, v0, v2

    .line 11
    .line 12
    invoke-static {v5, p0}, Lׅ/u01;->H(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-nez v5, :cond_1

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    const/4 v3, 0x1

    .line 24
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    const/4 p0, 0x0

    .line 28
    const/4 v0, 0x0

    .line 29
    :goto_3
    if-ge p0, v5, :cond_5

    .line 30
    .line 31
    invoke-static {p0}, Lׅ/u01;->Х(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-static {p0, v2, v6}, Lׅ/l30;->i(ILjava/lang/String;Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_4

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    goto :goto_4

    .line 45
    :cond_3
    const/4 v0, 0x0

    .line 46
    goto :goto_5

    .line 47
    :cond_4
    :goto_4
    const/4 v0, 0x1

    .line 48
    :goto_5
    add-int/lit8 p0, p0, 0x1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_5
    if-nez v0, :cond_7

    .line 52
    .line 53
    if-eqz v3, :cond_6

    .line 54
    .line 55
    goto :goto_6

    .line 56
    :cond_6
    return v1

    .line 57
    :cond_7
    :goto_6
    return v4
.end method

.method public static final Р(Ljava/lang/String;Ljava/lang/String;IZ)Z
    .locals 1

    .line 1
    if-ltz p2, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    if-lt p2, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-static {p2}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p0, p2, p1}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0, p3}, Lׅ/u01;->P(Lׅ/j30;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const-string p0, "bad deviceId="

    .line 21
    .line 22
    invoke-static {p2, p0}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "OutputPrefs"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public static Х(I)Ljava/lang/String;
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    const-string v2, "mt"

    .line 6
    .line 7
    const/16 v3, 0x1c

    .line 8
    .line 9
    if-ge v0, v3, :cond_0

    .line 10
    .line 11
    sget-object v4, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v4, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-nez v4, :cond_4

    .line 18
    .line 19
    :cond_0
    if-ne v0, v3, :cond_1

    .line 20
    .line 21
    sget-boolean v3, Lׅ/s41;->у:Z

    .line 22
    .line 23
    if-nez v3, :cond_4

    .line 24
    .line 25
    :cond_1
    sget-boolean v3, Lׅ/s41;->Х:Z

    .line 26
    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    const-string v3, "Mi A1"

    .line 30
    .line 31
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_4

    .line 38
    .line 39
    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v3, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_4

    .line 46
    .line 47
    :cond_2
    sget-boolean v2, Lׅ/s41;->х:Z

    .line 48
    .line 49
    if-nez v2, :cond_4

    .line 50
    .line 51
    if-eq v0, v1, :cond_4

    .line 52
    .line 53
    const/16 v2, 0x1b

    .line 54
    .line 55
    if-eq v0, v2, :cond_4

    .line 56
    .line 57
    invoke-static {}, Lׅ/vs;->B()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_4

    .line 62
    .line 63
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 64
    .line 65
    const-string v3, "Shanling"

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    const-string v3, "ONIX"

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const/4 v2, 0x0

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    :goto_0
    const/4 v2, 0x1

    .line 85
    :goto_1
    const/4 v3, 0x5

    .line 86
    if-ne v3, p0, :cond_5

    .line 87
    .line 88
    const-string p0, "com.auris.audioplayer/output.cc"

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_5
    if-nez v2, :cond_8

    .line 92
    .line 93
    const/4 v2, 0x3

    .line 94
    if-ne p0, v2, :cond_6

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_6
    const/4 v2, 0x2

    .line 98
    if-ne p0, v2, :cond_7

    .line 99
    .line 100
    if-lt v0, v1, :cond_7

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_7
    const-string p0, "com.auris.audioplayer/output.osl"

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_8
    :goto_2
    const-string p0, "com.auris.audioplayer/output.at"

    .line 107
    .line 108
    return-object p0
.end method

.method public static у(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x6

    .line 2
    const/16 v1, 0x5f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p0, v1, v2, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lׅ/su0;->x(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-gez v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-object p0

    .line 45
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public static х(Z)Ljava/util/ArrayList;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lׅ/uh;->х:[Ljava/lang/String;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    const/4 v4, 0x6

    .line 11
    if-ge v3, v4, :cond_3

    .line 12
    .line 13
    aget-object v5, v1, v3

    .line 14
    .line 15
    const-string v6, "com.auris.audioplayer/output.cc"

    .line 16
    .line 17
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    if-eqz v6, :cond_0

    .line 22
    .line 23
    const-string v4, "chromecast"

    .line 24
    .line 25
    invoke-static {v5, v4}, Lׅ/u01;->X(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_0
    const/4 v6, 0x0

    .line 34
    :goto_1
    if-ge v6, v4, :cond_2

    .line 35
    .line 36
    const/4 v7, 0x5

    .line 37
    if-eq v6, v7, :cond_1

    .line 38
    .line 39
    invoke-static {v6}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    invoke-static {v5, v7}, Lׅ/u01;->X(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    if-eqz p0, :cond_8

    .line 57
    .line 58
    sget-object p0, Lׅ/l30;->K:Lׅ/l30;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lׅ/l30;->h()Ljava/util/ArrayList;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {}, Lׅ/l30;->g()Lׅ/y30;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    :cond_4
    :goto_3
    if-ge v2, v3, :cond_8

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    check-cast v4, Ljava/lang/String;

    .line 84
    .line 85
    const/4 v5, 0x0

    .line 86
    invoke-virtual {v1, v4, v5}, Lׅ/x30;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {v4}, Lׅ/u01;->у(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-static {v4}, Lׅ/u01;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v5, :cond_4

    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-nez v7, :cond_5

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_5
    if-eqz v6, :cond_4

    .line 108
    .line 109
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-nez v7, :cond_6

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    if-eqz v4, :cond_4

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-nez v7, :cond_7

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_7
    invoke-static {v5, v4, v6}, Lׅ/u01;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_8
    return-object v0
.end method
