.class public LTb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/servlet/Filter;


# static fields
.field public static g:LYb/f;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LTb/c;->g:LYb/f;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Ljavax/servlet/FilterConfig;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public b(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;Z)LXb/v;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    const-string v4, "NtlmHttpFilter: "

    .line 8
    .line 9
    const-string v0, "Authorization"

    .line 10
    .line 11
    invoke-interface {v2, v0}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-boolean v5, v1, LTb/c;->d:Z

    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    if-eqz v5, :cond_1

    .line 19
    .line 20
    iget-boolean v5, v1, LTb/c;->e:Z

    .line 21
    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/ServletRequest;->isSecure()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    :cond_0
    const/4 v5, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v5, 0x0

    .line 33
    :goto_0
    const-string v9, "\""

    .line 34
    .line 35
    const-string v10, "Basic realm=\""

    .line 36
    .line 37
    const-string v11, "NTLM"

    .line 38
    .line 39
    const-string v12, "NtlmHttpAuth"

    .line 40
    .line 41
    const-string v13, "WWW-Authenticate"

    .line 42
    .line 43
    const/4 v14, 0x0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    const-string v15, "NTLM "

    .line 47
    .line 48
    invoke-virtual {v0, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v16

    .line 52
    if-nez v16, :cond_3

    .line 53
    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    const-string v8, "Basic "

    .line 57
    .line 58
    invoke-virtual {v0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v4, 0x0

    .line 66
    goto/16 :goto_a

    .line 67
    .line 68
    :cond_3
    :goto_1
    invoke-virtual {v0, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-eqz v8, :cond_7

    .line 73
    .line 74
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-boolean v8, v1, LTb/c;->c:Z

    .line 79
    .line 80
    const-string v15, "NtlmHttpChal"

    .line 81
    .line 82
    if-eqz v8, :cond_5

    .line 83
    .line 84
    invoke-interface {v0, v15}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    check-cast v8, LXb/t;

    .line 89
    .line 90
    if-nez v8, :cond_4

    .line 91
    .line 92
    invoke-static {}, LXb/q0;->c()LXb/t;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    invoke-interface {v0, v15, v8}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    iget-object v7, v8, LXb/t;->b:LPb/b;

    .line 100
    .line 101
    iget-object v8, v8, LXb/t;->a:[B

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    iget-object v7, v1, LTb/c;->b:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v7, v6}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-static {v7}, LXb/q0;->a(LPb/b;)[B

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    :goto_2
    invoke-static {v2, v3, v8}, LTb/g;->a(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LXb/v;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    if-nez v8, :cond_6

    .line 119
    .line 120
    return-object v14

    .line 121
    :cond_6
    invoke-interface {v0, v15}, Ljavax/servlet/http/HttpSession;->removeAttribute(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_7
    new-instance v7, Ljava/lang/String;

    .line 126
    .line 127
    const/4 v8, 0x6

    .line 128
    invoke-virtual {v0, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {v0}, LYb/a;->a(Ljava/lang/String;)[B

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    const-string v8, "US-ASCII"

    .line 137
    .line 138
    invoke-direct {v7, v0, v8}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const/16 v0, 0x3a

    .line 142
    .line 143
    invoke-virtual {v7, v0}, Ljava/lang/String;->indexOf(I)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    const/4 v8, -0x1

    .line 148
    if-eq v0, v8, :cond_8

    .line 149
    .line 150
    const/4 v15, 0x0

    .line 151
    invoke-virtual {v7, v15, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v17

    .line 155
    move-object/from16 v15, v17

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_8
    move-object v15, v7

    .line 159
    :goto_3
    if-eq v0, v8, :cond_9

    .line 160
    .line 161
    add-int/2addr v0, v6

    .line 162
    invoke-virtual {v7, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    goto :goto_4

    .line 167
    :cond_9
    const-string v0, ""

    .line 168
    .line 169
    :goto_4
    const/16 v7, 0x5c

    .line 170
    .line 171
    invoke-virtual {v15, v7}, Ljava/lang/String;->indexOf(I)I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-ne v7, v8, :cond_a

    .line 176
    .line 177
    const/16 v7, 0x2f

    .line 178
    .line 179
    invoke-virtual {v15, v7}, Ljava/lang/String;->indexOf(I)I

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    :cond_a
    if-eq v7, v8, :cond_b

    .line 184
    .line 185
    const/4 v14, 0x0

    .line 186
    invoke-virtual {v15, v14, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v18

    .line 190
    move-object/from16 v14, v18

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_b
    iget-object v14, v1, LTb/c;->a:Ljava/lang/String;

    .line 194
    .line 195
    :goto_5
    if-eq v7, v8, :cond_c

    .line 196
    .line 197
    add-int/2addr v7, v6

    .line 198
    invoke-virtual {v15, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v15

    .line 202
    :cond_c
    new-instance v8, LXb/v;

    .line 203
    .line 204
    invoke-direct {v8, v14, v15, v0}, LXb/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    iget-object v0, v1, LTb/c;->b:Ljava/lang/String;

    .line 208
    .line 209
    invoke-static {v0, v6}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    :goto_6
    :try_start_0
    invoke-static {v7, v8}, LXb/q0;->h(LPb/b;LXb/v;)V

    .line 214
    .line 215
    .line 216
    sget v0, LYb/f;->b:I

    .line 217
    .line 218
    const/4 v14, 0x2

    .line 219
    if-le v0, v14, :cond_d

    .line 220
    .line 221
    sget-object v0, LTb/c;->g:LYb/f;

    .line 222
    .line 223
    new-instance v14, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v15, " successfully authenticated against "

    .line 235
    .line 236
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    invoke-virtual {v0, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catch LXb/A; {:try_start_0 .. :try_end_0} :catch_0

    .line 247
    .line 248
    .line 249
    goto :goto_7

    .line 250
    :catch_0
    move-exception v0

    .line 251
    goto :goto_8

    .line 252
    :cond_d
    :goto_7
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-interface {v0, v12, v8}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    move-object v14, v8

    .line 260
    goto/16 :goto_c

    .line 261
    .line 262
    :goto_8
    sget v7, LYb/f;->b:I

    .line 263
    .line 264
    if-le v7, v6, :cond_e

    .line 265
    .line 266
    sget-object v6, LTb/c;->g:LYb/f;

    .line 267
    .line 268
    new-instance v7, Ljava/lang/StringBuilder;

    .line 269
    .line 270
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v8}, LXb/v;->getName()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    const-string v4, ": 0x"

    .line 284
    .line 285
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    const/16 v8, 0x8

    .line 293
    .line 294
    invoke-static {v4, v8}, LYb/e;->d(II)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    const-string v4, ": "

    .line 302
    .line 303
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    invoke-virtual {v6, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :cond_e
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    const v4, -0x3ffffffb    # -2.0000012f

    .line 321
    .line 322
    .line 323
    if-ne v0, v4, :cond_f

    .line 324
    .line 325
    const/4 v4, 0x0

    .line 326
    invoke-interface {v2, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    if-eqz v0, :cond_f

    .line 331
    .line 332
    invoke-interface {v0, v12}, Ljavax/servlet/http/HttpSession;->removeAttribute(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    :cond_f
    invoke-interface {v3, v13, v11}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    if-eqz v5, :cond_10

    .line 339
    .line 340
    new-instance v0, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    iget-object v2, v1, LTb/c;->f:Ljava/lang/String;

    .line 349
    .line 350
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-interface {v3, v13, v0}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    :cond_10
    const/16 v2, 0x191

    .line 364
    .line 365
    invoke-interface {v3, v2}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 366
    .line 367
    .line 368
    const/4 v4, 0x0

    .line 369
    invoke-interface {v3, v4}, Ljavax/servlet/ServletResponse;->setContentLength(I)V

    .line 370
    .line 371
    .line 372
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 373
    .line 374
    .line 375
    :goto_9
    const/4 v2, 0x0

    .line 376
    return-object v2

    .line 377
    :goto_a
    if-nez p3, :cond_14

    .line 378
    .line 379
    invoke-interface {v2, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    if-eqz v0, :cond_12

    .line 384
    .line 385
    invoke-interface {v0, v12}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    check-cast v0, LXb/v;

    .line 390
    .line 391
    if-nez v0, :cond_11

    .line 392
    .line 393
    goto :goto_b

    .line 394
    :cond_11
    move-object v14, v0

    .line 395
    goto :goto_c

    .line 396
    :cond_12
    :goto_b
    invoke-interface {v3, v13, v11}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    if-eqz v5, :cond_13

    .line 400
    .line 401
    new-instance v0, Ljava/lang/StringBuilder;

    .line 402
    .line 403
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    iget-object v2, v1, LTb/c;->f:Ljava/lang/String;

    .line 410
    .line 411
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-interface {v3, v13, v0}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    :cond_13
    const/16 v2, 0x191

    .line 425
    .line 426
    invoke-interface {v3, v2}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 427
    .line 428
    .line 429
    const/4 v2, 0x0

    .line 430
    invoke-interface {v3, v2}, Ljavax/servlet/ServletResponse;->setContentLength(I)V

    .line 431
    .line 432
    .line 433
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 434
    .line 435
    .line 436
    goto :goto_9

    .line 437
    :cond_14
    const/4 v2, 0x0

    .line 438
    move-object v14, v2

    .line 439
    :goto_c
    return-object v14
.end method

.method public c(Ljavax/servlet/FilterConfig;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LTb/c;->init(Ljavax/servlet/FilterConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception p1

    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public destroy()V
    .locals 0

    .line 1
    return-void
.end method

.method public doFilter(Ljavax/servlet/ServletRequest;Ljavax/servlet/ServletResponse;Ljavax/servlet/FilterChain;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljavax/servlet/http/HttpServletRequest;

    .line 2
    .line 3
    move-object v0, p2

    .line 4
    check-cast v0, Ljavax/servlet/http/HttpServletResponse;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, p1, v0, v1}, LTb/c;->b(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;Z)LXb/v;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v1, LTb/d;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0}, LTb/d;-><init>(Ljavax/servlet/http/HttpServletRequest;Ljava/security/Principal;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, v1, p2}, Ljavax/servlet/FilterChain;->doFilter(Ljavax/servlet/ServletRequest;Ljavax/servlet/ServletResponse;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public init(Ljavax/servlet/FilterConfig;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    const-string v0, "jcifs.smb.client.soTimeout"

    .line 2
    .line 3
    const-string v1, "1800000"

    .line 4
    .line 5
    invoke-static {v0, v1}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v0, "jcifs.netbios.cachePolicy"

    .line 9
    .line 10
    const-string v1, "1200"

    .line 11
    .line 12
    invoke-static {v0, v1}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string v0, "jcifs.smb.lmCompatibility"

    .line 16
    .line 17
    const-string v1, "0"

    .line 18
    .line 19
    invoke-static {v0, v1}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const-string v0, "jcifs.smb.client.useExtendedSecurity"

    .line 23
    .line 24
    const-string v1, "false"

    .line 25
    .line 26
    invoke-static {v0, v1}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Ljavax/servlet/FilterConfig;->getInitParameterNames()Ljava/util/Enumeration;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    const-string v2, "jcifs."

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    invoke-interface {p1, v1}, Ljavax/servlet/FilterConfig;->getInitParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v1, v2}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const-string p1, "jcifs.smb.client.domain"

    .line 62
    .line 63
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, LTb/c;->a:Ljava/lang/String;

    .line 68
    .line 69
    const-string p1, "jcifs.http.domainController"

    .line 70
    .line 71
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, LTb/c;->b:Ljava/lang/String;

    .line 76
    .line 77
    if-nez p1, :cond_2

    .line 78
    .line 79
    iget-object p1, p0, LTb/c;->a:Ljava/lang/String;

    .line 80
    .line 81
    iput-object p1, p0, LTb/c;->b:Ljava/lang/String;

    .line 82
    .line 83
    const-string p1, "jcifs.http.loadBalance"

    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    invoke-static {p1, v0}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    iput-boolean p1, p0, LTb/c;->c:Z

    .line 91
    .line 92
    :cond_2
    const-string p1, "jcifs.http.enableBasic"

    .line 93
    .line 94
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iput-boolean p1, p0, LTb/c;->d:Z

    .line 107
    .line 108
    const-string p1, "jcifs.http.insecureBasic"

    .line 109
    .line 110
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    iput-boolean p1, p0, LTb/c;->e:Z

    .line 123
    .line 124
    const-string p1, "jcifs.http.basicRealm"

    .line 125
    .line 126
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iput-object p1, p0, LTb/c;->f:Ljava/lang/String;

    .line 131
    .line 132
    if-nez p1, :cond_3

    .line 133
    .line 134
    const-string p1, "jCIFS"

    .line 135
    .line 136
    iput-object p1, p0, LTb/c;->f:Ljava/lang/String;

    .line 137
    .line 138
    :cond_3
    const-string p1, "jcifs.util.loglevel"

    .line 139
    .line 140
    const/4 v0, -0x1

    .line 141
    invoke-static {p1, v0}, LPb/a;->f(Ljava/lang/String;I)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eq p1, v0, :cond_4

    .line 146
    .line 147
    invoke-static {p1}, LYb/f;->f(I)V

    .line 148
    .line 149
    .line 150
    :cond_4
    sget p1, LYb/f;->b:I

    .line 151
    .line 152
    const/4 v0, 0x2

    .line 153
    if-le p1, v0, :cond_5

    .line 154
    .line 155
    :try_start_0
    sget-object p1, LTb/c;->g:LYb/f;

    .line 156
    .line 157
    const-string v0, "JCIFS PROPERTIES"

    .line 158
    .line 159
    invoke-static {p1, v0}, LPb/a;->p(Ljava/io/OutputStream;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 160
    .line 161
    .line 162
    :catch_0
    :cond_5
    return-void
.end method
