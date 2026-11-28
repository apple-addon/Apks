.class public final Lׅ/aj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokhttp3/Interceptor;


# static fields
.field public static final В:Lׅ/aj;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/aj;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/aj;->В:Lׅ/aj;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 24

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "close"

    .line 4
    .line 5
    const-string v2, "chain"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/fa1;

    .line 11
    .line 12
    iget-object v3, v0, Lׅ/fa1;->A:Lׅ/v00;

    .line 13
    .line 14
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v9, v3, Lׅ/v00;->A:Lׅ/x00;

    .line 18
    .line 19
    iget-object v10, v3, Lׅ/v00;->B:Lokhttp3/EventListener;

    .line 20
    .line 21
    iget-object v2, v3, Lׅ/v00;->В:Lׅ/ca1;

    .line 22
    .line 23
    iget-object v11, v0, Lׅ/fa1;->х:Lokhttp3/Request;

    .line 24
    .line 25
    invoke-virtual {v11}, Lokhttp3/Request;->body()Lokhttp3/RequestBody;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v12

    .line 33
    invoke-virtual {v11}, Lokhttp3/Request;->method()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v4}, Lׅ/pl2;->q(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/4 v14, 0x0

    .line 42
    const/4 v15, 0x1

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v4, 0x0

    .line 50
    :goto_0
    const-string v5, "Connection"

    .line 51
    .line 52
    invoke-virtual {v11, v5}, Lokhttp3/Request;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    const-string v7, "upgrade"

    .line 57
    .line 58
    invoke-static {v7, v6}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v16

    .line 62
    const/4 v6, 0x0

    .line 63
    :try_start_0
    invoke-virtual {v10, v2}, Lokhttp3/EventListener;->requestHeadersStart(Lokhttp3/Call;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v9, v11}, Lׅ/x00;->А(Lokhttp3/Request;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v10, v2, v11}, Lokhttp3/EventListener;->requestHeadersEnd(Lokhttp3/Call;Lokhttp3/Request;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_a

    .line 70
    .line 71
    .line 72
    if-eqz v4, :cond_6

    .line 73
    .line 74
    :try_start_1
    const-string v4, "100-continue"

    .line 75
    .line 76
    const-string v8, "Expect"

    .line 77
    .line 78
    invoke-virtual {v11, v8}, Lokhttp3/Request;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-static {v4, v8}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v4
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_6

    .line 86
    if-eqz v4, :cond_1

    .line 87
    .line 88
    :try_start_2
    invoke-interface {v9}, Lׅ/x00;->х()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 89
    .line 90
    .line 91
    :try_start_3
    invoke-virtual {v3, v15}, Lׅ/v00;->х(Z)Lokhttp3/Response$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object v4
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 95
    :try_start_4
    invoke-virtual {v10, v2}, Lokhttp3/EventListener;->responseHeadersStart(Lokhttp3/Call;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 96
    .line 97
    .line 98
    move-object/from16 v17, v4

    .line 99
    .line 100
    const/16 v18, 0x0

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :catch_0
    move-exception v0

    .line 104
    move-object/from16 v17, v4

    .line 105
    .line 106
    move-object/from16 v23, v5

    .line 107
    .line 108
    move-object v15, v6

    .line 109
    :goto_1
    move-object/from16 v22, v7

    .line 110
    .line 111
    const/16 v18, 0x1

    .line 112
    .line 113
    :goto_2
    move-object v6, v0

    .line 114
    goto/16 :goto_a

    .line 115
    .line 116
    :catch_1
    move-exception v0

    .line 117
    move-object/from16 v23, v5

    .line 118
    .line 119
    move-object v15, v6

    .line 120
    move-object/from16 v17, v15

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :catch_2
    move-exception v0

    .line 124
    :try_start_5
    invoke-virtual {v10, v2, v0}, Lokhttp3/EventListener;->requestFailed(Lokhttp3/Call;Ljava/io/IOException;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3, v0}, Lׅ/v00;->Х(Ljava/io/IOException;)V

    .line 128
    .line 129
    .line 130
    throw v0
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 131
    :cond_1
    move-object/from16 v17, v6

    .line 132
    .line 133
    const/16 v18, 0x1

    .line 134
    .line 135
    :goto_3
    if-nez v17, :cond_3

    .line 136
    .line 137
    :try_start_6
    invoke-virtual {v0}, Lokhttp3/RequestBody;->isDuplex()Z

    .line 138
    .line 139
    .line 140
    move-result v4
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    .line 141
    if-eqz v4, :cond_2

    .line 142
    .line 143
    :try_start_7
    invoke-interface {v9}, Lׅ/x00;->х()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 144
    .line 145
    .line 146
    :try_start_8
    invoke-virtual {v3, v11, v15}, Lׅ/v00;->B(Lokhttp3/Request;Z)Lׅ/t00;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-static {v4}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v0, v4}, Lokhttp3/RequestBody;->writeTo(Lokio/BufferedSink;)V

    .line 155
    .line 156
    .line 157
    :goto_4
    move-object/from16 v23, v5

    .line 158
    .line 159
    move-object v15, v6

    .line 160
    move-object/from16 v22, v7

    .line 161
    .line 162
    goto :goto_6

    .line 163
    :catch_3
    move-exception v0

    .line 164
    move-object/from16 v23, v5

    .line 165
    .line 166
    move-object v15, v6

    .line 167
    move-object/from16 v22, v7

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :catch_4
    move-exception v0

    .line 171
    invoke-virtual {v10, v2, v0}, Lokhttp3/EventListener;->requestFailed(Lokhttp3/Call;Ljava/io/IOException;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v0}, Lׅ/v00;->Х(Ljava/io/IOException;)V

    .line 175
    .line 176
    .line 177
    throw v0

    .line 178
    :cond_2
    invoke-virtual {v3, v11, v14}, Lׅ/v00;->B(Lokhttp3/Request;Z)Lׅ/t00;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-static {v4}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v0, v4}, Lokhttp3/RequestBody;->writeTo(Lokio/BufferedSink;)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v4}, Lokio/Sink;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_3
    move-object v4, v6

    .line 194
    const/4 v6, 0x0

    .line 195
    move-object v8, v7

    .line 196
    const/4 v7, 0x0

    .line 197
    move-object/from16 v19, v8

    .line 198
    .line 199
    const/4 v8, 0x0

    .line 200
    move-object/from16 v20, v4

    .line 201
    .line 202
    const/4 v4, 0x1

    .line 203
    move-object/from16 v21, v5

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    move-object/from16 v22, v19

    .line 207
    .line 208
    move-object/from16 v15, v20

    .line 209
    .line 210
    move-object/from16 v23, v21

    .line 211
    .line 212
    :try_start_9
    invoke-virtual/range {v2 .. v8}, Lׅ/ca1;->Х(Lׅ/v00;ZZZZLjava/io/IOException;)Ljava/io/IOException;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, Lׅ/v00;->А()Lׅ/da1;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    iget-object v4, v4, Lׅ/da1;->К:Lׅ/ac0;

    .line 220
    .line 221
    if-eqz v4, :cond_4

    .line 222
    .line 223
    const/4 v4, 0x1

    .line 224
    goto :goto_5

    .line 225
    :cond_4
    const/4 v4, 0x0

    .line 226
    :goto_5
    if-nez v4, :cond_5

    .line 227
    .line 228
    invoke-interface {v9}, Lׅ/x00;->y()Lׅ/w00;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    invoke-interface {v4}, Lׅ/w00;->x()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_5

    .line 233
    .line 234
    .line 235
    :cond_5
    :goto_6
    move-object/from16 v6, v17

    .line 236
    .line 237
    goto :goto_8

    .line 238
    :catch_5
    move-exception v0

    .line 239
    goto :goto_2

    .line 240
    :catch_6
    move-exception v0

    .line 241
    move-object/from16 v23, v5

    .line 242
    .line 243
    move-object v15, v6

    .line 244
    move-object/from16 v22, v7

    .line 245
    .line 246
    :goto_7
    move-object v6, v0

    .line 247
    move-object/from16 v17, v15

    .line 248
    .line 249
    const/16 v18, 0x1

    .line 250
    .line 251
    goto :goto_a

    .line 252
    :cond_6
    move-object/from16 v23, v5

    .line 253
    .line 254
    move-object v15, v6

    .line 255
    move-object/from16 v22, v7

    .line 256
    .line 257
    const/4 v6, 0x0

    .line 258
    const/4 v7, 0x0

    .line 259
    const/4 v8, 0x0

    .line 260
    const/4 v4, 0x1

    .line 261
    const/4 v5, 0x0

    .line 262
    :try_start_a
    invoke-virtual/range {v2 .. v8}, Lׅ/ca1;->Х(Lׅ/v00;ZZZZLjava/io/IOException;)Ljava/io/IOException;
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_9

    .line 263
    .line 264
    .line 265
    move-object v6, v15

    .line 266
    const/16 v18, 0x1

    .line 267
    .line 268
    :goto_8
    if-eqz v0, :cond_7

    .line 269
    .line 270
    :try_start_b
    invoke-virtual {v0}, Lokhttp3/RequestBody;->isDuplex()Z

    .line 271
    .line 272
    .line 273
    move-result v0
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_7

    .line 274
    if-nez v0, :cond_8

    .line 275
    .line 276
    goto :goto_9

    .line 277
    :catch_7
    move-exception v0

    .line 278
    move-object/from16 v17, v6

    .line 279
    .line 280
    goto/16 :goto_2

    .line 281
    .line 282
    :cond_7
    :goto_9
    :try_start_c
    invoke-interface {v9}, Lׅ/x00;->B()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_8

    .line 283
    .line 284
    .line 285
    :cond_8
    move-object v4, v15

    .line 286
    goto :goto_b

    .line 287
    :catch_8
    move-exception v0

    .line 288
    :try_start_d
    invoke-virtual {v10, v2, v0}, Lokhttp3/EventListener;->requestFailed(Lokhttp3/Call;Ljava/io/IOException;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v3, v0}, Lׅ/v00;->Х(Ljava/io/IOException;)V

    .line 292
    .line 293
    .line 294
    throw v0
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_7

    .line 295
    :catch_9
    move-exception v0

    .line 296
    goto :goto_7

    .line 297
    :catch_a
    move-exception v0

    .line 298
    move-object/from16 v23, v5

    .line 299
    .line 300
    move-object v15, v6

    .line 301
    move-object/from16 v22, v7

    .line 302
    .line 303
    :try_start_e
    invoke-virtual {v10, v2, v0}, Lokhttp3/EventListener;->requestFailed(Lokhttp3/Call;Ljava/io/IOException;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v3, v0}, Lׅ/v00;->Х(Ljava/io/IOException;)V

    .line 307
    .line 308
    .line 309
    throw v0
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_9

    .line 310
    :goto_a
    instance-of v0, v6, Lׅ/wn;

    .line 311
    .line 312
    if-nez v0, :cond_1b

    .line 313
    .line 314
    iget-boolean v0, v3, Lׅ/v00;->Х:Z

    .line 315
    .line 316
    if-eqz v0, :cond_1a

    .line 317
    .line 318
    move-object v4, v6

    .line 319
    move-object/from16 v6, v17

    .line 320
    .line 321
    :goto_b
    if-nez v6, :cond_9

    .line 322
    .line 323
    :try_start_f
    invoke-virtual {v3, v14}, Lׅ/v00;->х(Z)Lokhttp3/Response$Builder;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    if-eqz v18, :cond_9

    .line 331
    .line 332
    invoke-virtual {v10, v2}, Lokhttp3/EventListener;->responseHeadersStart(Lokhttp3/Call;)V

    .line 333
    .line 334
    .line 335
    const/16 v18, 0x0

    .line 336
    .line 337
    goto :goto_c

    .line 338
    :catch_b
    move-exception v0

    .line 339
    goto/16 :goto_14

    .line 340
    .line 341
    :cond_9
    :goto_c
    invoke-virtual {v6, v11}, Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-virtual {v3}, Lׅ/v00;->А()Lׅ/da1;

    .line 346
    .line 347
    .line 348
    move-result-object v5

    .line 349
    iget-object v5, v5, Lׅ/da1;->Х:Lokhttp3/Handshake;

    .line 350
    .line 351
    invoke-virtual {v0, v5}, Lokhttp3/Response$Builder;->handshake(Lokhttp3/Handshake;)Lokhttp3/Response$Builder;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v0, v12, v13}, Lokhttp3/Response$Builder;->sentRequestAtMillis(J)Lokhttp3/Response$Builder;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 360
    .line 361
    .line 362
    move-result-wide v5

    .line 363
    invoke-virtual {v0, v5, v6}, Lokhttp3/Response$Builder;->receivedResponseAtMillis(J)Lokhttp3/Response$Builder;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-virtual {v0}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    invoke-virtual {v0}, Lokhttp3/Response;->code()I

    .line 372
    .line 373
    .line 374
    move-result v5

    .line 375
    :goto_d
    const/16 v6, 0x64

    .line 376
    .line 377
    if-ne v5, v6, :cond_a

    .line 378
    .line 379
    goto :goto_e

    .line 380
    :cond_a
    const/16 v6, 0x66

    .line 381
    .line 382
    if-gt v6, v5, :cond_c

    .line 383
    .line 384
    const/16 v6, 0xc8

    .line 385
    .line 386
    if-ge v5, v6, :cond_c

    .line 387
    .line 388
    :goto_e
    invoke-virtual {v3, v14}, Lׅ/v00;->х(Z)Lokhttp3/Response$Builder;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    if-eqz v18, :cond_b

    .line 396
    .line 397
    invoke-virtual {v10, v2}, Lokhttp3/EventListener;->responseHeadersStart(Lokhttp3/Call;)V

    .line 398
    .line 399
    .line 400
    :cond_b
    invoke-virtual {v0, v11}, Lokhttp3/Response$Builder;->request(Lokhttp3/Request;)Lokhttp3/Response$Builder;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-virtual {v3}, Lׅ/v00;->А()Lׅ/da1;

    .line 405
    .line 406
    .line 407
    move-result-object v5

    .line 408
    iget-object v5, v5, Lׅ/da1;->Х:Lokhttp3/Handshake;

    .line 409
    .line 410
    invoke-virtual {v0, v5}, Lokhttp3/Response$Builder;->handshake(Lokhttp3/Handshake;)Lokhttp3/Response$Builder;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-virtual {v0, v12, v13}, Lokhttp3/Response$Builder;->sentRequestAtMillis(J)Lokhttp3/Response$Builder;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 419
    .line 420
    .line 421
    move-result-wide v5

    .line 422
    invoke-virtual {v0, v5, v6}, Lokhttp3/Response$Builder;->receivedResponseAtMillis(J)Lokhttp3/Response$Builder;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    invoke-virtual {v0}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-virtual {v0}, Lokhttp3/Response;->code()I

    .line 431
    .line 432
    .line 433
    move-result v5

    .line 434
    goto :goto_d

    .line 435
    :cond_c
    invoke-virtual {v10, v2, v0}, Lokhttp3/EventListener;->responseHeadersEnd(Lokhttp3/Call;Lokhttp3/Response;)V

    .line 436
    .line 437
    .line 438
    const/16 v2, 0x65

    .line 439
    .line 440
    if-ne v5, v2, :cond_d

    .line 441
    .line 442
    const/4 v2, 0x1

    .line 443
    goto :goto_f

    .line 444
    :cond_d
    const/4 v2, 0x0

    .line 445
    :goto_f
    if-eqz v2, :cond_10

    .line 446
    .line 447
    invoke-virtual {v3}, Lׅ/v00;->А()Lׅ/da1;

    .line 448
    .line 449
    .line 450
    move-result-object v6

    .line 451
    iget-object v6, v6, Lׅ/da1;->К:Lׅ/ac0;

    .line 452
    .line 453
    if-eqz v6, :cond_e

    .line 454
    .line 455
    const/4 v6, 0x1

    .line 456
    goto :goto_10

    .line 457
    :cond_e
    const/4 v6, 0x0

    .line 458
    :goto_10
    if-nez v6, :cond_f

    .line 459
    .line 460
    goto :goto_11

    .line 461
    :cond_f
    new-instance v0, Ljava/net/ProtocolException;

    .line 462
    .line 463
    const-string v1, "Unexpected 101 code on HTTP/2 connection"

    .line 464
    .line 465
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw v0

    .line 469
    :cond_10
    :goto_11
    const/4 v6, 0x2

    .line 470
    if-eqz v2, :cond_11

    .line 471
    .line 472
    move-object/from16 v2, v23

    .line 473
    .line 474
    invoke-static {v0, v2, v15, v6, v15}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    move-object/from16 v8, v22

    .line 479
    .line 480
    invoke-static {v8, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 481
    .line 482
    .line 483
    move-result v7

    .line 484
    if-eqz v7, :cond_12

    .line 485
    .line 486
    const/4 v14, 0x1

    .line 487
    goto :goto_12

    .line 488
    :cond_11
    move-object/from16 v2, v23

    .line 489
    .line 490
    :cond_12
    :goto_12
    if-eqz v16, :cond_13

    .line 491
    .line 492
    if-eqz v14, :cond_13

    .line 493
    .line 494
    invoke-virtual {v0}, Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;

    .line 495
    .line 496
    .line 497
    move-result-object v7

    .line 498
    new-instance v8, Lׅ/s42;

    .line 499
    .line 500
    invoke-virtual {v0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 501
    .line 502
    .line 503
    move-result-object v10

    .line 504
    invoke-virtual {v10}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    .line 505
    .line 506
    .line 507
    move-result-object v10

    .line 508
    invoke-virtual {v0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 513
    .line 514
    .line 515
    move-result-wide v11

    .line 516
    invoke-direct {v8, v10, v11, v12}, Lׅ/s42;-><init>(Lokhttp3/MediaType;J)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v7, v8}, Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-virtual {v3}, Lׅ/v00;->X()Lׅ/ls0;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    invoke-virtual {v0, v3}, Lokhttp3/Response$Builder;->socket(Lokio/Socket;)Lokhttp3/Response$Builder;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-virtual {v0}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    goto :goto_13

    .line 536
    :cond_13
    invoke-virtual {v3, v0}, Lׅ/v00;->A(Lokhttp3/Response;)Lׅ/ga1;

    .line 537
    .line 538
    .line 539
    move-result-object v7

    .line 540
    invoke-virtual {v0}, Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    invoke-virtual {v0, v7}, Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    new-instance v8, Lׅ/zi;

    .line 549
    .line 550
    invoke-direct {v8, v3, v7}, Lׅ/zi;-><init>(Lׅ/v00;Lׅ/ga1;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v0, v8}, Lokhttp3/Response$Builder;->trailers(Lokhttp3/TrailersSource;)Lokhttp3/Response$Builder;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-virtual {v0}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    :goto_13
    invoke-virtual {v0}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    invoke-virtual {v3, v2}, Lokhttp3/Request;->header(Ljava/lang/String;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v3

    .line 569
    invoke-static {v1, v3}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    if-nez v3, :cond_14

    .line 574
    .line 575
    invoke-static {v0, v2, v15, v6, v15}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v2

    .line 579
    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    if-eqz v1, :cond_15

    .line 584
    .line 585
    :cond_14
    invoke-interface {v9}, Lׅ/x00;->y()Lׅ/w00;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    invoke-interface {v1}, Lׅ/w00;->x()V

    .line 590
    .line 591
    .line 592
    :cond_15
    const/16 v1, 0xcc

    .line 593
    .line 594
    if-eq v5, v1, :cond_16

    .line 595
    .line 596
    const/16 v1, 0xcd

    .line 597
    .line 598
    if-ne v5, v1, :cond_17

    .line 599
    .line 600
    :cond_16
    invoke-virtual {v0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 601
    .line 602
    .line 603
    move-result-object v1

    .line 604
    invoke-virtual {v1}, Lokhttp3/ResponseBody;->contentLength()J

    .line 605
    .line 606
    .line 607
    move-result-wide v1

    .line 608
    const-wide/16 v6, 0x0

    .line 609
    .line 610
    cmp-long v3, v1, v6

    .line 611
    .line 612
    if-gtz v3, :cond_18

    .line 613
    .line 614
    :cond_17
    return-object v0

    .line 615
    :cond_18
    new-instance v1, Ljava/net/ProtocolException;

    .line 616
    .line 617
    new-instance v2, Ljava/lang/StringBuilder;

    .line 618
    .line 619
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 620
    .line 621
    .line 622
    const-string v3, "HTTP "

    .line 623
    .line 624
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    const-string v3, " had non-zero Content-Length: "

    .line 631
    .line 632
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 640
    .line 641
    .line 642
    move-result-wide v5

    .line 643
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    throw v1
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_b

    .line 654
    :goto_14
    if-eqz v4, :cond_19

    .line 655
    .line 656
    invoke-static {v4, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 657
    .line 658
    .line 659
    throw v4

    .line 660
    :cond_19
    throw v0

    .line 661
    :cond_1a
    throw v6

    .line 662
    :cond_1b
    throw v6
.end method
