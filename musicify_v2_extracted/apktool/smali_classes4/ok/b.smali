.class public final Lok/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "Connection"

    .line 4
    .line 5
    const-string v2, "close"

    .line 6
    .line 7
    const-string v3, "HTTP "

    .line 8
    .line 9
    iget-object v4, v0, Lok/f;->d:Lnk/c;

    .line 10
    .line 11
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v5, v4, Lnk/c;->b:Ljk/p;

    .line 15
    .line 16
    iget-object v6, v4, Lnk/c;->a:Lnk/e;

    .line 17
    .line 18
    iget-object v7, v4, Lnk/c;->d:Lok/d;

    .line 19
    .line 20
    iget-object v8, v4, Lnk/c;->f:Lnk/g;

    .line 21
    .line 22
    iget-object v9, v0, Lok/f;->e:Ljk/A;

    .line 23
    .line 24
    iget-object v0, v9, Ljk/A;->d:Ljk/C;

    .line 25
    .line 26
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 27
    .line 28
    .line 29
    move-result-wide v10

    .line 30
    const/4 v14, 0x1

    .line 31
    :try_start_0
    invoke-virtual {v5, v6}, Ljk/p;->requestHeadersStart(Ljk/e;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v7, v9}, Lok/d;->d(Ljk/A;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, v6, v9}, Ljk/p;->requestHeadersEnd(Ljk/e;Ljk/A;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_b

    .line 38
    .line 39
    .line 40
    :try_start_1
    iget-object v15, v9, Ljk/A;->b:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v15}, LG4/L;->d(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v15
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_a

    .line 46
    if-eqz v15, :cond_4

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    :try_start_2
    const-string v15, "100-continue"

    .line 51
    .line 52
    const-string v12, "Expect"
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 53
    .line 54
    :try_start_3
    iget-object v13, v9, Ljk/A;->c:Ljk/t;

    .line 55
    .line 56
    invoke-virtual {v13, v12}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    invoke-virtual {v15, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v12
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_6

    .line 64
    if-eqz v12, :cond_0

    .line 65
    .line 66
    :try_start_4
    invoke-interface {v7}, Lok/d;->g()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 67
    .line 68
    .line 69
    :try_start_5
    invoke-virtual {v4, v14}, Lnk/c;->c(Z)Ljk/D$a;

    .line 70
    .line 71
    .line 72
    move-result-object v12
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 73
    :try_start_6
    invoke-virtual {v5, v6}, Ljk/p;->responseHeadersStart(Ljk/e;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    .line 74
    .line 75
    .line 76
    move-object v13, v12

    .line 77
    const/4 v12, 0x0

    .line 78
    goto :goto_2

    .line 79
    :catch_0
    move-exception v0

    .line 80
    move-object/from16 v17, v7

    .line 81
    .line 82
    :goto_0
    const/4 v7, 0x0

    .line 83
    goto/16 :goto_8

    .line 84
    .line 85
    :catch_1
    move-exception v0

    .line 86
    :goto_1
    move-object/from16 v17, v7

    .line 87
    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v12, 0x0

    .line 90
    goto/16 :goto_8

    .line 91
    .line 92
    :catch_2
    move-exception v0

    .line 93
    :try_start_7
    invoke-virtual {v5, v6, v0}, Ljk/p;->requestFailed(Ljk/e;Ljava/io/IOException;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, v0}, Lnk/c;->d(Ljava/io/IOException;)V

    .line 97
    .line 98
    .line 99
    throw v0
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1

    .line 100
    :cond_0
    move v12, v14

    .line 101
    const/4 v13, 0x0

    .line 102
    :goto_2
    if-nez v13, :cond_1

    .line 103
    .line 104
    :try_start_8
    iget-object v14, v9, Ljk/A;->d:Ljk/C;

    .line 105
    .line 106
    invoke-static {v14}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v14}, Ljk/C;->a()J

    .line 110
    .line 111
    .line 112
    move-result-wide v14

    .line 113
    invoke-virtual {v5, v6}, Ljk/p;->requestBodyStart(Ljk/e;)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_5

    .line 114
    .line 115
    .line 116
    move/from16 v16, v12

    .line 117
    .line 118
    :try_start_9
    invoke-interface {v7, v9, v14, v15}, Lok/d;->e(Ljk/A;J)Lwk/G;

    .line 119
    .line 120
    .line 121
    move-result-object v12
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    .line 122
    move-object/from16 v17, v7

    .line 123
    .line 124
    :try_start_a
    new-instance v7, Lnk/c$a;

    .line 125
    .line 126
    invoke-direct {v7, v4, v12, v14, v15}, Lnk/c$a;-><init>(Lnk/c;Lwk/G;J)V

    .line 127
    .line 128
    .line 129
    invoke-static {v7}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    invoke-virtual {v0, v7}, Ljk/C;->c(Lwk/g;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v7}, Lwk/B;->close()V

    .line 137
    .line 138
    .line 139
    goto :goto_5

    .line 140
    :goto_3
    move-object v12, v13

    .line 141
    move/from16 v14, v16

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :catch_3
    move-exception v0

    .line 145
    goto :goto_3

    .line 146
    :catch_4
    move-exception v0

    .line 147
    move-object/from16 v17, v7

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :catch_5
    move-exception v0

    .line 151
    move-object/from16 v17, v7

    .line 152
    .line 153
    move/from16 v16, v12

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_1
    move-object/from16 v17, v7

    .line 157
    .line 158
    move/from16 v16, v12

    .line 159
    .line 160
    const/4 v7, 0x0

    .line 161
    const/4 v12, 0x0

    .line 162
    invoke-virtual {v6, v4, v14, v12, v7}, Lnk/e;->g(Lnk/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 163
    .line 164
    .line 165
    iget-object v0, v8, Lnk/g;->g:Lqk/f;

    .line 166
    .line 167
    if-eqz v0, :cond_2

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_2
    const/4 v14, 0x0

    .line 171
    :goto_4
    if-nez v14, :cond_3

    .line 172
    .line 173
    invoke-interface/range {v17 .. v17}, Lok/d;->b()Lnk/g;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v0}, Lnk/g;->k()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_3

    .line 178
    .line 179
    .line 180
    :cond_3
    :goto_5
    move-object v12, v13

    .line 181
    move/from16 v14, v16

    .line 182
    .line 183
    const/4 v7, 0x0

    .line 184
    goto :goto_6

    .line 185
    :catch_6
    move-exception v0

    .line 186
    goto :goto_1

    .line 187
    :cond_4
    move-object/from16 v17, v7

    .line 188
    .line 189
    const/4 v7, 0x0

    .line 190
    const/4 v12, 0x0

    .line 191
    :try_start_b
    invoke-virtual {v6, v4, v14, v12, v7}, Lnk/e;->g(Lnk/c;ZZLjava/io/IOException;)Ljava/io/IOException;
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_9

    .line 192
    .line 193
    .line 194
    move-object v12, v7

    .line 195
    :goto_6
    :try_start_c
    invoke-interface/range {v17 .. v17}, Lok/d;->a()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_7

    .line 196
    .line 197
    .line 198
    move-object v0, v12

    .line 199
    move-object v12, v7

    .line 200
    goto :goto_9

    .line 201
    :catch_7
    move-exception v0

    .line 202
    :try_start_d
    invoke-virtual {v5, v6, v0}, Ljk/p;->requestFailed(Ljk/e;Ljava/io/IOException;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v0}, Lnk/c;->d(Ljava/io/IOException;)V

    .line 206
    .line 207
    .line 208
    throw v0
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_8

    .line 209
    :catch_8
    move-exception v0

    .line 210
    goto :goto_8

    .line 211
    :catch_9
    move-exception v0

    .line 212
    :goto_7
    move-object v12, v7

    .line 213
    goto :goto_8

    .line 214
    :catch_a
    move-exception v0

    .line 215
    move-object/from16 v17, v7

    .line 216
    .line 217
    const/4 v7, 0x0

    .line 218
    goto :goto_7

    .line 219
    :catch_b
    move-exception v0

    .line 220
    move-object/from16 v17, v7

    .line 221
    .line 222
    const/4 v7, 0x0

    .line 223
    :try_start_e
    invoke-virtual {v5, v6, v0}, Ljk/p;->requestFailed(Ljk/e;Ljava/io/IOException;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v0}, Lnk/c;->d(Ljava/io/IOException;)V

    .line 227
    .line 228
    .line 229
    throw v0
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_9

    .line 230
    :goto_8
    instance-of v13, v0, Lqk/a;

    .line 231
    .line 232
    if-nez v13, :cond_11

    .line 233
    .line 234
    iget-boolean v13, v4, Lnk/c;->e:Z

    .line 235
    .line 236
    if-eqz v13, :cond_10

    .line 237
    .line 238
    move-object/from16 v18, v12

    .line 239
    .line 240
    move-object v12, v0

    .line 241
    move-object/from16 v0, v18

    .line 242
    .line 243
    :goto_9
    if-nez v0, :cond_5

    .line 244
    .line 245
    const/4 v13, 0x0

    .line 246
    :try_start_f
    invoke-virtual {v4, v13}, Lnk/c;->c(Z)Ljk/D$a;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    if-eqz v14, :cond_5

    .line 254
    .line 255
    invoke-virtual {v5, v6}, Ljk/p;->responseHeadersStart(Ljk/e;)V

    .line 256
    .line 257
    .line 258
    const/4 v14, 0x0

    .line 259
    goto :goto_a

    .line 260
    :catch_c
    move-exception v0

    .line 261
    goto/16 :goto_f

    .line 262
    .line 263
    :cond_5
    :goto_a
    iput-object v9, v0, Ljk/D$a;->a:Ljk/A;

    .line 264
    .line 265
    iget-object v13, v8, Lnk/g;->e:Ljk/s;

    .line 266
    .line 267
    iput-object v13, v0, Ljk/D$a;->e:Ljk/s;

    .line 268
    .line 269
    iput-wide v10, v0, Ljk/D$a;->k:J

    .line 270
    .line 271
    move-object v13, v8

    .line 272
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 273
    .line 274
    .line 275
    move-result-wide v7

    .line 276
    iput-wide v7, v0, Ljk/D$a;->l:J

    .line 277
    .line 278
    invoke-virtual {v0}, Ljk/D$a;->a()Ljk/D;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    iget v7, v0, Ljk/D;->d:I

    .line 283
    .line 284
    const/16 v8, 0x64

    .line 285
    .line 286
    if-ne v7, v8, :cond_6

    .line 287
    .line 288
    :goto_b
    const/4 v7, 0x0

    .line 289
    goto :goto_c

    .line 290
    :cond_6
    const/16 v8, 0x66

    .line 291
    .line 292
    if-gt v8, v7, :cond_8

    .line 293
    .line 294
    const/16 v8, 0xc8

    .line 295
    .line 296
    if-ge v7, v8, :cond_8

    .line 297
    .line 298
    goto :goto_b

    .line 299
    :goto_c
    invoke-virtual {v4, v7}, Lnk/c;->c(Z)Ljk/D$a;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    if-eqz v14, :cond_7

    .line 307
    .line 308
    invoke-virtual {v5, v6}, Ljk/p;->responseHeadersStart(Ljk/e;)V

    .line 309
    .line 310
    .line 311
    :cond_7
    iput-object v9, v0, Ljk/D$a;->a:Ljk/A;

    .line 312
    .line 313
    iget-object v7, v13, Lnk/g;->e:Ljk/s;

    .line 314
    .line 315
    iput-object v7, v0, Ljk/D$a;->e:Ljk/s;

    .line 316
    .line 317
    iput-wide v10, v0, Ljk/D$a;->k:J

    .line 318
    .line 319
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 320
    .line 321
    .line 322
    move-result-wide v7

    .line 323
    iput-wide v7, v0, Ljk/D$a;->l:J

    .line 324
    .line 325
    invoke-virtual {v0}, Ljk/D$a;->a()Ljk/D;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    iget v7, v0, Ljk/D;->d:I

    .line 330
    .line 331
    :cond_8
    invoke-virtual {v5, v6, v0}, Ljk/p;->responseHeadersEnd(Ljk/e;Ljk/D;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0}, Ljk/D;->h()Ljk/D$a;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    invoke-virtual {v4, v0}, Lnk/c;->b(Ljk/D;)Lok/g;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    iput-object v0, v5, Ljk/D$a;->g:Ljk/F;

    .line 343
    .line 344
    invoke-virtual {v5}, Ljk/D$a;->a()Ljk/D;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    iget-object v4, v0, Ljk/D;->a:Ljk/A;

    .line 349
    .line 350
    iget-object v4, v4, Ljk/A;->c:Ljk/t;

    .line 351
    .line 352
    invoke-virtual {v4, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 357
    .line 358
    .line 359
    move-result v4

    .line 360
    if-nez v4, :cond_9

    .line 361
    .line 362
    invoke-static {v1, v0}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-eqz v1, :cond_a

    .line 371
    .line 372
    :cond_9
    invoke-interface/range {v17 .. v17}, Lok/d;->b()Lnk/g;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    invoke-virtual {v1}, Lnk/g;->k()V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_c

    .line 377
    .line 378
    .line 379
    :cond_a
    const/16 v1, 0xcc

    .line 380
    .line 381
    if-eq v7, v1, :cond_b

    .line 382
    .line 383
    const/16 v1, 0xcd

    .line 384
    .line 385
    if-ne v7, v1, :cond_e

    .line 386
    .line 387
    :cond_b
    iget-object v1, v0, Ljk/D;->g:Ljk/F;

    .line 388
    .line 389
    if-eqz v1, :cond_c

    .line 390
    .line 391
    :try_start_10
    invoke-virtual {v1}, Ljk/F;->b()J

    .line 392
    .line 393
    .line 394
    move-result-wide v4

    .line 395
    goto :goto_d

    .line 396
    :cond_c
    const-wide/16 v4, -0x1

    .line 397
    .line 398
    :goto_d
    const-wide/16 v8, 0x0

    .line 399
    .line 400
    cmp-long v2, v4, v8

    .line 401
    .line 402
    if-lez v2, :cond_e

    .line 403
    .line 404
    new-instance v0, Ljava/net/ProtocolException;

    .line 405
    .line 406
    new-instance v2, Ljava/lang/StringBuilder;

    .line 407
    .line 408
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    const-string v3, " had non-zero Content-Length: "

    .line 415
    .line 416
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    if-eqz v1, :cond_d

    .line 420
    .line 421
    invoke-virtual {v1}, Ljk/F;->b()J

    .line 422
    .line 423
    .line 424
    move-result-wide v3

    .line 425
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    goto :goto_e

    .line 430
    :cond_d
    const/4 v1, 0x0

    .line 431
    :goto_e
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v1

    .line 438
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v0
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_c

    .line 442
    :cond_e
    return-object v0

    .line 443
    :goto_f
    if-eqz v12, :cond_f

    .line 444
    .line 445
    invoke-static {v12, v0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 446
    .line 447
    .line 448
    throw v12

    .line 449
    :cond_f
    throw v0

    .line 450
    :cond_10
    throw v0

    .line 451
    :cond_11
    throw v0
.end method
