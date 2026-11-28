.class public final LF3/p;
.super LF3/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/p$b;,
        LF3/p$a;
    }
.end annotation


# instance fields
.field public final e:I

.field public final f:I

.field public final g:Ljava/lang/String;

.field public final h:LE8/h;

.field public final i:LE8/h;

.field public j:LF3/n;

.field public k:Ljava/net/HttpURLConnection;

.field public l:Ljava/io/InputStream;

.field public m:Z

.field public n:I

.field public o:J

.field public p:J


# direct methods
.method public constructor <init>(Ljava/lang/String;IILE8/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, LF3/b;-><init>(Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LF3/p;->g:Ljava/lang/String;

    .line 6
    .line 7
    iput p2, p0, LF3/p;->e:I

    .line 8
    .line 9
    iput p3, p0, LF3/p;->f:I

    .line 10
    .line 11
    iput-object p4, p0, LF3/p;->h:LE8/h;

    .line 12
    .line 13
    new-instance p1, LE8/h;

    .line 14
    .line 15
    invoke-direct {p1}, LE8/h;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LF3/p;->i:LE8/h;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final b(LF3/n;)J
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LF3/u;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iput-object v0, v1, LF3/p;->j:LF3/n;

    .line 6
    .line 7
    const-wide/16 v12, 0x0

    .line 8
    .line 9
    iput-wide v12, v1, LF3/p;->p:J

    .line 10
    .line 11
    iput-wide v12, v1, LF3/p;->o:J

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p1}, LF3/b;->e(LF3/n;)V

    .line 14
    .line 15
    .line 16
    const/4 v14, 0x1

    .line 17
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v4, 0x24

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Thread;->getId()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    long-to-int v2, v2

    .line 30
    invoke-static {v2}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    .line 31
    .line 32
    .line 33
    new-instance v2, Ljava/net/URL;

    .line 34
    .line 35
    iget-object v3, v0, LF3/n;->a:Landroid/net/Uri;

    .line 36
    .line 37
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v2, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v3, v0, LF3/n;->i:I

    .line 45
    .line 46
    and-int/2addr v3, v14

    .line 47
    if-ne v3, v14, :cond_0

    .line 48
    .line 49
    move v9, v14

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 v3, 0x0

    .line 52
    move v9, v3

    .line 53
    :goto_0
    iget-object v11, v0, LF3/n;->e:Ljava/util/Map;

    .line 54
    .line 55
    iget v3, v0, LF3/n;->c:I

    .line 56
    .line 57
    iget-object v4, v0, LF3/n;->d:[B

    .line 58
    .line 59
    iget-wide v5, v0, LF3/n;->f:J

    .line 60
    .line 61
    iget-wide v7, v0, LF3/n;->g:J

    .line 62
    .line 63
    const/4 v10, 0x1

    .line 64
    invoke-virtual/range {v1 .. v11}, LF3/p;->h(Ljava/net/URL;I[BJJZZLjava/util/Map;)Ljava/net/HttpURLConnection;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iput-object v2, v1, LF3/p;->k:Ljava/net/HttpURLConnection;

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    iput v3, v1, LF3/p;->n:I

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getResponseMessage()Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5

    .line 77
    .line 78
    .line 79
    iget v3, v1, LF3/p;->n:I

    .line 80
    .line 81
    const-string v4, "Content-Range"

    .line 82
    .line 83
    const/16 v5, 0xc8

    .line 84
    .line 85
    const-wide/16 v6, -0x1

    .line 86
    .line 87
    iget-wide v8, v0, LF3/n;->f:J

    .line 88
    .line 89
    iget-wide v10, v0, LF3/n;->g:J

    .line 90
    .line 91
    if-lt v3, v5, :cond_1

    .line 92
    .line 93
    const/16 v15, 0x12b

    .line 94
    .line 95
    if-le v3, v15, :cond_2

    .line 96
    .line 97
    :cond_1
    move-wide/from16 v16, v6

    .line 98
    .line 99
    move-wide/from16 v18, v12

    .line 100
    .line 101
    goto/16 :goto_9

    .line 102
    .line 103
    :cond_2
    invoke-virtual {v2}, Ljava/net/URLConnection;->getContentType()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    iget v3, v1, LF3/p;->n:I

    .line 107
    .line 108
    if-ne v3, v5, :cond_3

    .line 109
    .line 110
    cmp-long v3, v8, v12

    .line 111
    .line 112
    if-eqz v3, :cond_3

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_3
    move-wide v8, v12

    .line 116
    :goto_1
    const-string v3, "Content-Encoding"

    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    const-string v5, "gzip"

    .line 123
    .line 124
    invoke-virtual {v5, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-nez v3, :cond_9

    .line 129
    .line 130
    cmp-long v5, v10, v6

    .line 131
    .line 132
    if-eqz v5, :cond_4

    .line 133
    .line 134
    iput-wide v10, v1, LF3/p;->o:J

    .line 135
    .line 136
    goto/16 :goto_6

    .line 137
    .line 138
    :cond_4
    const-string v5, "Content-Length"

    .line 139
    .line 140
    invoke-virtual {v2, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v2, v4}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    sget-object v10, LF3/x;->a:Ljava/util/regex/Pattern;

    .line 149
    .line 150
    const-string v10, "Inconsistent headers ["

    .line 151
    .line 152
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    const-string v15, "]"

    .line 157
    .line 158
    if-nez v11, :cond_5

    .line 159
    .line 160
    :try_start_1
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 161
    .line 162
    .line 163
    move-result-wide v16
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 164
    move-wide/from16 v22, v16

    .line 165
    .line 166
    move-wide/from16 v16, v6

    .line 167
    .line 168
    move-wide/from16 v6, v22

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :catch_0
    new-instance v11, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    move-wide/from16 v16, v6

    .line 174
    .line 175
    const-string v6, "Unexpected Content-Length ["

    .line 176
    .line 177
    invoke-direct {v11, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    invoke-static {v6}, LC3/x;->d(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_5
    move-wide/from16 v16, v6

    .line 195
    .line 196
    :goto_2
    move-wide/from16 v6, v16

    .line 197
    .line 198
    :goto_3
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 199
    .line 200
    .line 201
    move-result v11

    .line 202
    if-nez v11, :cond_7

    .line 203
    .line 204
    sget-object v11, LF3/x;->a:Ljava/util/regex/Pattern;

    .line 205
    .line 206
    invoke-virtual {v11, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->matches()Z

    .line 211
    .line 212
    .line 213
    move-result v18

    .line 214
    if-eqz v18, :cond_7

    .line 215
    .line 216
    move-wide/from16 v18, v12

    .line 217
    .line 218
    const/4 v12, 0x2

    .line 219
    :try_start_2
    invoke-virtual {v11, v12}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v12

    .line 223
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    invoke-static {v12}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 227
    .line 228
    .line 229
    move-result-wide v12

    .line 230
    invoke-virtual {v11, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    invoke-static {v11}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 238
    .line 239
    .line 240
    move-result-wide v20

    .line 241
    sub-long v12, v12, v20

    .line 242
    .line 243
    const-wide/16 v20, 0x1

    .line 244
    .line 245
    add-long v12, v12, v20

    .line 246
    .line 247
    cmp-long v11, v6, v18

    .line 248
    .line 249
    if-gez v11, :cond_6

    .line 250
    .line 251
    move-wide v6, v12

    .line 252
    goto :goto_4

    .line 253
    :cond_6
    cmp-long v11, v6, v12

    .line 254
    .line 255
    if-eqz v11, :cond_7

    .line 256
    .line 257
    new-instance v11, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    invoke-direct {v11, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    const-string v5, "] ["

    .line 266
    .line 267
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    invoke-static {v5}, LC3/x;->g(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v6, v7, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 284
    .line 285
    .line 286
    move-result-wide v6
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    .line 287
    goto :goto_4

    .line 288
    :catch_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    const-string v10, "Unexpected Content-Range ["

    .line 291
    .line 292
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    invoke-static {v4}, LC3/x;->d(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    :cond_7
    :goto_4
    cmp-long v4, v6, v16

    .line 309
    .line 310
    if-eqz v4, :cond_8

    .line 311
    .line 312
    sub-long/2addr v6, v8

    .line 313
    goto :goto_5

    .line 314
    :cond_8
    move-wide/from16 v6, v16

    .line 315
    .line 316
    :goto_5
    iput-wide v6, v1, LF3/p;->o:J

    .line 317
    .line 318
    goto :goto_6

    .line 319
    :cond_9
    iput-wide v10, v1, LF3/p;->o:J

    .line 320
    .line 321
    :goto_6
    const/16 v4, 0x7d0

    .line 322
    .line 323
    :try_start_3
    invoke-virtual {v2}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    iput-object v2, v1, LF3/p;->l:Ljava/io/InputStream;

    .line 328
    .line 329
    if-eqz v3, :cond_a

    .line 330
    .line 331
    new-instance v2, Ljava/util/zip/GZIPInputStream;

    .line 332
    .line 333
    iget-object v3, v1, LF3/p;->l:Ljava/io/InputStream;

    .line 334
    .line 335
    invoke-direct {v2, v3}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 336
    .line 337
    .line 338
    iput-object v2, v1, LF3/p;->l:Ljava/io/InputStream;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 339
    .line 340
    goto :goto_7

    .line 341
    :catch_2
    move-exception v0

    .line 342
    goto :goto_8

    .line 343
    :cond_a
    :goto_7
    iput-boolean v14, v1, LF3/p;->m:Z

    .line 344
    .line 345
    invoke-virtual/range {p0 .. p1}, LF3/b;->f(LF3/n;)V

    .line 346
    .line 347
    .line 348
    :try_start_4
    invoke-virtual {v1, v8, v9}, LF3/p;->i(J)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 349
    .line 350
    .line 351
    iget-wide v0, v1, LF3/p;->o:J

    .line 352
    .line 353
    return-wide v0

    .line 354
    :catch_3
    move-exception v0

    .line 355
    invoke-virtual {v1}, LF3/p;->g()V

    .line 356
    .line 357
    .line 358
    instance-of v1, v0, LF3/u;

    .line 359
    .line 360
    if-eqz v1, :cond_b

    .line 361
    .line 362
    check-cast v0, LF3/u;

    .line 363
    .line 364
    throw v0

    .line 365
    :cond_b
    new-instance v1, LF3/u;

    .line 366
    .line 367
    invoke-direct {v1, v4, v14, v0}, LF3/u;-><init>(IILjava/io/IOException;)V

    .line 368
    .line 369
    .line 370
    throw v1

    .line 371
    :goto_8
    invoke-virtual {v1}, LF3/p;->g()V

    .line 372
    .line 373
    .line 374
    new-instance v1, LF3/u;

    .line 375
    .line 376
    invoke-direct {v1, v4, v14, v0}, LF3/u;-><init>(IILjava/io/IOException;)V

    .line 377
    .line 378
    .line 379
    throw v1

    .line 380
    :goto_9
    invoke-virtual {v2}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    iget v5, v1, LF3/p;->n:I

    .line 385
    .line 386
    const/16 v6, 0x1a0

    .line 387
    .line 388
    if-ne v5, v6, :cond_f

    .line 389
    .line 390
    invoke-virtual {v2, v4}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    sget-object v5, LF3/x;->a:Ljava/util/regex/Pattern;

    .line 395
    .line 396
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    if-eqz v5, :cond_d

    .line 401
    .line 402
    :cond_c
    move-wide/from16 v4, v16

    .line 403
    .line 404
    goto :goto_a

    .line 405
    :cond_d
    sget-object v5, LF3/x;->b:Ljava/util/regex/Pattern;

    .line 406
    .line 407
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 408
    .line 409
    .line 410
    move-result-object v4

    .line 411
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    if-eqz v5, :cond_c

    .line 416
    .line 417
    invoke-virtual {v4, v14}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 422
    .line 423
    .line 424
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 425
    .line 426
    .line 427
    move-result-wide v4

    .line 428
    :goto_a
    cmp-long v4, v8, v4

    .line 429
    .line 430
    if-nez v4, :cond_f

    .line 431
    .line 432
    iput-boolean v14, v1, LF3/p;->m:Z

    .line 433
    .line 434
    invoke-virtual/range {p0 .. p1}, LF3/b;->f(LF3/n;)V

    .line 435
    .line 436
    .line 437
    cmp-long v0, v10, v16

    .line 438
    .line 439
    if-eqz v0, :cond_e

    .line 440
    .line 441
    return-wide v10

    .line 442
    :cond_e
    return-wide v18

    .line 443
    :cond_f
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    if-eqz v0, :cond_10

    .line 448
    .line 449
    :try_start_5
    invoke-static {v0}, LVf/b;->b(Ljava/io/InputStream;)[B

    .line 450
    .line 451
    .line 452
    goto :goto_b

    .line 453
    :cond_10
    sget v0, LC3/d0;->a:I
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 454
    .line 455
    goto :goto_b

    .line 456
    :catch_4
    sget v0, LC3/d0;->a:I

    .line 457
    .line 458
    :goto_b
    invoke-virtual {v1}, LF3/p;->g()V

    .line 459
    .line 460
    .line 461
    iget v0, v1, LF3/p;->n:I

    .line 462
    .line 463
    if-ne v0, v6, :cond_11

    .line 464
    .line 465
    new-instance v0, LF3/k;

    .line 466
    .line 467
    const/16 v2, 0x7d8

    .line 468
    .line 469
    invoke-direct {v0, v2}, LF3/k;-><init>(I)V

    .line 470
    .line 471
    .line 472
    goto :goto_c

    .line 473
    :cond_11
    const/4 v0, 0x0

    .line 474
    :goto_c
    new-instance v2, LF3/w;

    .line 475
    .line 476
    iget v1, v1, LF3/p;->n:I

    .line 477
    .line 478
    invoke-direct {v2, v1, v0, v3}, LF3/w;-><init>(ILF3/k;Ljava/util/Map;)V

    .line 479
    .line 480
    .line 481
    throw v2

    .line 482
    :catch_5
    move-exception v0

    .line 483
    invoke-virtual {v1}, LF3/p;->g()V

    .line 484
    .line 485
    .line 486
    invoke-static {v14, v0}, LF3/u;->a(ILjava/io/IOException;)LF3/u;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    throw v0
.end method

.method public final close()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LF3/u;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, LF3/p;->l:Ljava/io/InputStream;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    :try_start_1
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v2

    .line 12
    goto :goto_1

    .line 13
    :catch_0
    move-exception v2

    .line 14
    :try_start_2
    new-instance v3, LF3/u;

    .line 15
    .line 16
    sget v4, LC3/d0;->a:I

    .line 17
    .line 18
    const/16 v4, 0x7d0

    .line 19
    .line 20
    const/4 v5, 0x3

    .line 21
    invoke-direct {v3, v4, v5, v2}, LF3/u;-><init>(IILjava/io/IOException;)V

    .line 22
    .line 23
    .line 24
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    :cond_0
    :goto_0
    iput-object v1, p0, LF3/p;->l:Ljava/io/InputStream;

    .line 26
    .line 27
    invoke-virtual {p0}, LF3/p;->g()V

    .line 28
    .line 29
    .line 30
    iget-boolean v2, p0, LF3/p;->m:Z

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iput-boolean v0, p0, LF3/p;->m:Z

    .line 35
    .line 36
    invoke-virtual {p0}, LF3/b;->d()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iput-object v1, p0, LF3/p;->k:Ljava/net/HttpURLConnection;

    .line 40
    .line 41
    iput-object v1, p0, LF3/p;->j:LF3/n;

    .line 42
    .line 43
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :goto_1
    iput-object v1, p0, LF3/p;->l:Ljava/io/InputStream;

    .line 48
    .line 49
    invoke-virtual {p0}, LF3/p;->g()V

    .line 50
    .line 51
    .line 52
    iget-boolean v3, p0, LF3/p;->m:Z

    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    iput-boolean v0, p0, LF3/p;->m:Z

    .line 57
    .line 58
    invoke-virtual {p0}, LF3/b;->d()V

    .line 59
    .line 60
    .line 61
    :cond_2
    iput-object v1, p0, LF3/p;->k:Ljava/net/HttpURLConnection;

    .line 62
    .line 63
    iput-object v1, p0, LF3/p;->j:LF3/n;

    .line 64
    .line 65
    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    .line 66
    .line 67
    .line 68
    throw v2
.end method

.method public final g()V
    .locals 1

    .line 1
    iget-object p0, p0, LF3/p;->k:Ljava/net/HttpURLConnection;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catch_0
    move-exception p0

    .line 10
    const-string v0, "Unexpected error while disconnecting"

    .line 11
    .line 12
    invoke-static {v0, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final getResponseHeaders()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LF3/p;->k:Ljava/net/HttpURLConnection;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, LUf/m0;->g:LUf/m0;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, LF3/p$b;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LF3/p$b;-><init>(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/p;->k:Ljava/net/HttpURLConnection;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object p0, p0, LF3/p;->j:LF3/n;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, LF3/n;->a:Landroid/net/Uri;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final h(Ljava/net/URL;I[BJJZZLjava/util/Map;)Ljava/net/HttpURLConnection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "I[BJJZZ",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/net/HttpURLConnection;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 6
    .line 7
    iget v0, p0, LF3/p;->e:I

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 10
    .line 11
    .line 12
    iget v0, p0, LF3/p;->f:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LF3/p;->h:LE8/h;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, LE8/h;->a()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v1, p0, LF3/p;->i:LE8/h;

    .line 34
    .line 35
    invoke-virtual {v1}, LE8/h;->a()Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p10}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object p10

    .line 49
    invoke-interface {p10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p10

    .line 53
    :goto_0
    invoke-interface {p10}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-interface {p10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/util/Map$Entry;

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p1, v1, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    sget-object p10, LF3/x;->a:Ljava/util/regex/Pattern;

    .line 82
    .line 83
    const-wide/16 v0, 0x0

    .line 84
    .line 85
    cmp-long p10, p4, v0

    .line 86
    .line 87
    const-wide/16 v0, -0x1

    .line 88
    .line 89
    if-nez p10, :cond_2

    .line 90
    .line 91
    cmp-long p10, p6, v0

    .line 92
    .line 93
    if-nez p10, :cond_2

    .line 94
    .line 95
    const/4 p4, 0x0

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    const-string p10, "bytes="

    .line 98
    .line 99
    const-string v2, "-"

    .line 100
    .line 101
    invoke-static {p4, p5, p10, v2}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    move-result-object p10

    .line 105
    cmp-long v0, p6, v0

    .line 106
    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    add-long/2addr p4, p6

    .line 110
    const-wide/16 p6, 0x1

    .line 111
    .line 112
    sub-long/2addr p4, p6

    .line 113
    invoke-virtual {p10, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    :cond_3
    invoke-virtual {p10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p4

    .line 120
    :goto_1
    if-eqz p4, :cond_4

    .line 121
    .line 122
    const-string p5, "Range"

    .line 123
    .line 124
    invoke-virtual {p1, p5, p4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    iget-object p0, p0, LF3/p;->g:Ljava/lang/String;

    .line 128
    .line 129
    if-eqz p0, :cond_5

    .line 130
    .line 131
    const-string p4, "User-Agent"

    .line 132
    .line 133
    invoke-virtual {p1, p4, p0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    if-eqz p8, :cond_6

    .line 137
    .line 138
    const-string p0, "gzip"

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    const-string p0, "identity"

    .line 142
    .line 143
    :goto_2
    const-string p4, "Accept-Encoding"

    .line 144
    .line 145
    invoke-virtual {p1, p4, p0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, p9}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 149
    .line 150
    .line 151
    const/4 p0, 0x1

    .line 152
    if-eqz p3, :cond_7

    .line 153
    .line 154
    move p4, p0

    .line 155
    goto :goto_3

    .line 156
    :cond_7
    const/4 p4, 0x0

    .line 157
    :goto_3
    invoke-virtual {p1, p4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 158
    .line 159
    .line 160
    sget p4, LF3/n;->j:I

    .line 161
    .line 162
    if-eq p2, p0, :cond_a

    .line 163
    .line 164
    const/4 p0, 0x2

    .line 165
    if-eq p2, p0, :cond_9

    .line 166
    .line 167
    const/4 p0, 0x3

    .line 168
    if-ne p2, p0, :cond_8

    .line 169
    .line 170
    const-string p0, "HEAD"

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 174
    .line 175
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 176
    .line 177
    .line 178
    throw p0

    .line 179
    :cond_9
    const-string p0, "POST"

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_a
    const-string p0, "GET"

    .line 183
    .line 184
    :goto_4
    invoke-virtual {p1, p0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    if-eqz p3, :cond_b

    .line 188
    .line 189
    array-length p0, p3

    .line 190
    invoke-virtual {p1, p0}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/net/URLConnection;->connect()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-virtual {p0, p3}, Ljava/io/OutputStream;->write([B)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 204
    .line 205
    .line 206
    return-object p1

    .line 207
    :cond_b
    invoke-virtual {p1}, Ljava/net/URLConnection;->connect()V

    .line 208
    .line 209
    .line 210
    return-object p1
.end method

.method public final i(J)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/16 v2, 0x1000

    .line 9
    .line 10
    new-array v3, v2, [B

    .line 11
    .line 12
    :goto_0
    cmp-long v4, p1, v0

    .line 13
    .line 14
    if-lez v4, :cond_3

    .line 15
    .line 16
    int-to-long v4, v2

    .line 17
    invoke-static {p1, p2, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    long-to-int v4, v4

    .line 22
    iget-object v5, p0, LF3/p;->l:Ljava/io/InputStream;

    .line 23
    .line 24
    sget v6, LC3/d0;->a:I

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    invoke-virtual {v5, v3, v6, v4}, Ljava/io/InputStream;->read([BII)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v5}, Ljava/lang/Thread;->isInterrupted()Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-nez v5, :cond_2

    .line 40
    .line 41
    const/4 v5, -0x1

    .line 42
    if-eq v4, v5, :cond_1

    .line 43
    .line 44
    int-to-long v5, v4

    .line 45
    sub-long/2addr p1, v5

    .line 46
    invoke-virtual {p0, v4}, LF3/b;->c(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance p0, LF3/u;

    .line 51
    .line 52
    invoke-direct {p0}, LF3/u;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    new-instance p0, LF3/u;

    .line 57
    .line 58
    new-instance p1, Ljava/io/InterruptedIOException;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/io/InterruptedIOException;-><init>()V

    .line 61
    .line 62
    .line 63
    const/16 p2, 0x7d0

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    invoke-direct {p0, p2, v0, p1}, LF3/u;-><init>(IILjava/io/IOException;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_3
    :goto_1
    return-void
.end method

.method public final read([BII)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LF3/u;
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    :try_start_0
    iget-wide v0, p0, LF3/p;->o:J

    .line 6
    .line 7
    const-wide/16 v2, -0x1

    .line 8
    .line 9
    cmp-long v2, v0, v2

    .line 10
    .line 11
    const/4 v3, -0x1

    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    iget-wide v4, p0, LF3/p;->p:J

    .line 15
    .line 16
    sub-long/2addr v0, v4

    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    cmp-long v2, v0, v4

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    int-to-long v4, p3

    .line 25
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    long-to-int p3, v0

    .line 30
    :cond_2
    iget-object v0, p0, LF3/p;->l:Ljava/io/InputStream;

    .line 31
    .line 32
    sget v1, LC3/d0;->a:I

    .line 33
    .line 34
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-ne p1, v3, :cond_3

    .line 39
    .line 40
    :goto_0
    return v3

    .line 41
    :cond_3
    iget-wide p2, p0, LF3/p;->p:J

    .line 42
    .line 43
    int-to-long v0, p1

    .line 44
    add-long/2addr p2, v0

    .line 45
    iput-wide p2, p0, LF3/p;->p:J

    .line 46
    .line 47
    invoke-virtual {p0, p1}, LF3/b;->c(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    return p1

    .line 51
    :catch_0
    move-exception p0

    .line 52
    sget p1, LC3/d0;->a:I

    .line 53
    .line 54
    const/4 p1, 0x2

    .line 55
    invoke-static {p1, p0}, LF3/u;->a(ILjava/io/IOException;)LF3/u;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    throw p0
.end method
