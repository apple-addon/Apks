.class public Ll9/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll9/t;


# instance fields
.field public a:Ll9/i;

.field public b:Ljava/lang/String;

.field public c:Ljava/util/Properties;

.field public d:Z

.field public e:Ljava/io/PrintStream;

.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ll9/i;Ljava/lang/String;Ljava/util/Properties;ZLjava/io/PrintStream;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll9/k;->a:Ll9/i;

    .line 5
    .line 6
    iput-object p2, p0, Ll9/k;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ll9/k;->c:Ljava/util/Properties;

    .line 9
    .line 10
    iput-boolean p4, p0, Ll9/k;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Ll9/k;->e:Ljava/io/PrintStream;

    .line 13
    .line 14
    iput-object p6, p0, Ll9/k;->f:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic b(Ll9/k;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ll9/k;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Ll9/k;)Ljava/io/PrintStream;
    .locals 0

    .line 1
    iget-object p0, p0, Ll9/k;->e:Ljava/io/PrintStream;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v8, 0x1

    .line 6
    iget-object v9, v1, Ll9/k;->a:Ll9/i;

    .line 7
    .line 8
    monitor-enter v9

    .line 9
    :try_start_0
    new-instance v10, Ljava/util/Vector;

    .line 10
    .line 11
    invoke-direct {v10}, Ljava/util/Vector;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-boolean v2, v1, Ll9/k;->d:Z

    .line 15
    .line 16
    const/4 v11, 0x0

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 20
    .line 21
    const-string v3, "IMAP SASL DEBUG: Mechanisms:"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    array-length v3, v0

    .line 28
    if-lt v2, v3, :cond_0

    .line 29
    .line 30
    iget-object v2, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/io/PrintStream;->println()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto/16 :goto_8

    .line 38
    .line 39
    :cond_0
    iget-object v3, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 40
    .line 41
    new-instance v4, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v5, " "

    .line 44
    .line 45
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    aget-object v5, v0, v2

    .line 49
    .line 50
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    add-int/2addr v2, v8

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    :goto_1
    new-instance v7, Ll9/k$a;

    .line 63
    .line 64
    move-object/from16 v2, p2

    .line 65
    .line 66
    move-object/from16 v3, p4

    .line 67
    .line 68
    move-object/from16 v4, p5

    .line 69
    .line 70
    invoke-direct {v7, v1, v3, v4, v2}, Ll9/k$a;-><init>(Ll9/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    .line 73
    :try_start_1
    iget-object v4, v1, Ll9/k;->b:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v5, v1, Ll9/k;->f:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v6, v1, Ll9/k;->c:Ljava/util/Properties;

    .line 78
    .line 79
    move-object/from16 v2, p1

    .line 80
    .line 81
    move-object/from16 v3, p3

    .line 82
    .line 83
    invoke-static/range {v2 .. v7}, Ljavax/security/sasl/Sasl;->createSaslClient([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljavax/security/auth/callback/CallbackHandler;)Ljavax/security/sasl/SaslClient;

    .line 84
    .line 85
    .line 86
    move-result-object v2
    :try_end_1
    .catch Ljavax/security/sasl/SaslException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    if-nez v2, :cond_3

    .line 88
    .line 89
    :try_start_2
    iget-boolean v0, v1, Ll9/k;->d:Z

    .line 90
    .line 91
    if-eqz v0, :cond_2

    .line 92
    .line 93
    iget-object v0, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 94
    .line 95
    const-string v2, "IMAP SASL DEBUG: No SASL support"

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    monitor-exit v9

    .line 101
    return v11

    .line 102
    :cond_3
    iget-boolean v0, v1, Ll9/k;->d:Z

    .line 103
    .line 104
    if-eqz v0, :cond_4

    .line 105
    .line 106
    iget-object v0, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 107
    .line 108
    new-instance v3, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v4, "IMAP SASL DEBUG: SASL client "

    .line 111
    .line 112
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v2}, Ljavax/security/sasl/SaslClient;->getMechanismName()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 127
    .line 128
    .line 129
    :cond_4
    :try_start_3
    iget-object v0, v1, Ll9/k;->a:Ll9/i;

    .line 130
    .line 131
    new-instance v3, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    const-string v4, "AUTHENTICATE "

    .line 134
    .line 135
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v2}, Ljavax/security/sasl/SaslClient;->getMechanismName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    const/4 v4, 0x0

    .line 150
    invoke-virtual {v0, v3, v4}, Lj9/k;->q(Ljava/lang/String;Lj9/b;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    :try_start_4
    iget-object v0, v1, Ll9/k;->a:Ll9/i;

    .line 155
    .line 156
    invoke-virtual {v0}, Ll9/i;->c0()Ljava/io/OutputStream;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    new-instance v6, Ljava/io/ByteArrayOutputStream;

    .line 161
    .line 162
    invoke-direct {v6}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 163
    .line 164
    .line 165
    const/4 v0, 0x2

    .line 166
    new-array v7, v0, [B

    .line 167
    .line 168
    fill-array-data v7, :array_0

    .line 169
    .line 170
    .line 171
    invoke-interface {v2}, Ljavax/security/sasl/SaslClient;->getMechanismName()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const-string v12, "XGWTRUSTEDAPP"

    .line 176
    .line 177
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    move-object v13, v4

    .line 182
    const/4 v0, 0x0

    .line 183
    :goto_2
    if-eqz v0, :cond_8

    .line 184
    .line 185
    invoke-interface {v2}, Ljavax/security/sasl/SaslClient;->isComplete()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_7

    .line 190
    .line 191
    const-string v0, "javax.security.sasl.qop"

    .line 192
    .line 193
    invoke-interface {v2, v0}, Ljavax/security/sasl/SaslClient;->getNegotiatedProperty(Ljava/lang/String;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, Ljava/lang/String;

    .line 198
    .line 199
    if-eqz v0, :cond_7

    .line 200
    .line 201
    const-string v2, "auth-int"

    .line 202
    .line 203
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    if-nez v2, :cond_5

    .line 208
    .line 209
    const-string v2, "auth-conf"

    .line 210
    .line 211
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_7

    .line 216
    .line 217
    :cond_5
    iget-boolean v0, v1, Ll9/k;->d:Z

    .line 218
    .line 219
    if-eqz v0, :cond_6

    .line 220
    .line 221
    iget-object v0, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 222
    .line 223
    const-string v2, "IMAP SASL DEBUG: Mechanism requires integrity or confidentiality"

    .line 224
    .line 225
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    :cond_6
    monitor-exit v9

    .line 229
    return v11

    .line 230
    :cond_7
    invoke-virtual {v10}, Ljava/util/Vector;->size()I

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    new-array v0, v0, [Lj9/m;

    .line 235
    .line 236
    invoke-virtual {v10, v0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    iget-object v2, v1, Ll9/k;->a:Ll9/i;

    .line 240
    .line 241
    invoke-virtual {v2, v0}, Lj9/k;->j([Lj9/m;)V

    .line 242
    .line 243
    .line 244
    iget-object v0, v1, Ll9/k;->a:Ll9/i;

    .line 245
    .line 246
    invoke-virtual {v0, v13}, Lj9/k;->h(Lj9/m;)V

    .line 247
    .line 248
    .line 249
    iget-object v0, v1, Ll9/k;->a:Ll9/i;

    .line 250
    .line 251
    invoke-virtual {v0, v13}, Ll9/i;->I0(Lj9/m;)V

    .line 252
    .line 253
    .line 254
    monitor-exit v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 255
    return v8

    .line 256
    :cond_8
    :try_start_5
    iget-object v13, v1, Ll9/k;->a:Ll9/i;

    .line 257
    .line 258
    invoke-virtual {v13}, Ll9/i;->l()Lj9/m;

    .line 259
    .line 260
    .line 261
    move-result-object v13

    .line 262
    invoke-virtual {v13}, Lj9/m;->g()Z

    .line 263
    .line 264
    .line 265
    move-result v14

    .line 266
    if-eqz v14, :cond_10

    .line 267
    .line 268
    invoke-interface {v2}, Ljavax/security/sasl/SaslClient;->isComplete()Z

    .line 269
    .line 270
    .line 271
    move-result v14

    .line 272
    if-nez v14, :cond_b

    .line 273
    .line 274
    invoke-virtual {v13}, Lj9/m;->t()Lj9/e;

    .line 275
    .line 276
    .line 277
    move-result-object v14

    .line 278
    invoke-virtual {v14}, Lj9/e;->c()[B

    .line 279
    .line 280
    .line 281
    move-result-object v14

    .line 282
    array-length v15, v14

    .line 283
    if-lez v15, :cond_9

    .line 284
    .line 285
    invoke-static {v14}, Lcom/sun/mail/util/BASE64DecoderStream;->decode([B)[B

    .line 286
    .line 287
    .line 288
    move-result-object v14

    .line 289
    goto :goto_3

    .line 290
    :catch_0
    move-exception v0

    .line 291
    goto/16 :goto_7

    .line 292
    .line 293
    :cond_9
    :goto_3
    iget-boolean v15, v1, Ll9/k;->d:Z

    .line 294
    .line 295
    if-eqz v15, :cond_a

    .line 296
    .line 297
    iget-object v15, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 298
    .line 299
    new-instance v4, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    const-string v8, "IMAP SASL DEBUG: challenge: "

    .line 302
    .line 303
    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    array-length v8, v14

    .line 307
    invoke-static {v14, v11, v8}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v8

    .line 311
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    const-string v8, " :"

    .line 315
    .line 316
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    invoke-virtual {v15, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    :cond_a
    invoke-interface {v2, v14}, Ljavax/security/sasl/SaslClient;->evaluateChallenge([B)[B

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    goto :goto_4

    .line 331
    :cond_b
    const/4 v4, 0x0

    .line 332
    :goto_4
    if-nez v4, :cond_d

    .line 333
    .line 334
    iget-boolean v4, v1, Ll9/k;->d:Z

    .line 335
    .line 336
    if-eqz v4, :cond_c

    .line 337
    .line 338
    iget-object v4, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 339
    .line 340
    const-string v8, "IMAP SASL DEBUG: no response"

    .line 341
    .line 342
    invoke-virtual {v4, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    :cond_c
    invoke-virtual {v5, v7}, Ljava/io/OutputStream;->write([B)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v5}, Ljava/io/OutputStream;->flush()V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 352
    .line 353
    .line 354
    goto :goto_6

    .line 355
    :cond_d
    iget-boolean v8, v1, Ll9/k;->d:Z

    .line 356
    .line 357
    if-eqz v8, :cond_e

    .line 358
    .line 359
    iget-object v8, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 360
    .line 361
    new-instance v14, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    const-string v15, "IMAP SASL DEBUG: response: "

    .line 364
    .line 365
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    array-length v15, v4

    .line 369
    invoke-static {v4, v11, v15}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v15

    .line 373
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const-string v15, " :"

    .line 377
    .line 378
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v14

    .line 385
    invoke-virtual {v8, v14}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    :cond_e
    invoke-static {v4}, Lcom/sun/mail/util/BASE64EncoderStream;->encode([B)[B

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    if-eqz v12, :cond_f

    .line 393
    .line 394
    const-string v8, "XGWTRUSTEDAPP "

    .line 395
    .line 396
    invoke-virtual {v8}, Ljava/lang/String;->getBytes()[B

    .line 397
    .line 398
    .line 399
    move-result-object v8

    .line 400
    invoke-virtual {v6, v8}, Ljava/io/OutputStream;->write([B)V

    .line 401
    .line 402
    .line 403
    :cond_f
    invoke-virtual {v6, v4}, Ljava/io/OutputStream;->write([B)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v6, v7}, Ljava/io/OutputStream;->write([B)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 410
    .line 411
    .line 412
    move-result-object v4

    .line 413
    invoke-virtual {v5, v4}, Ljava/io/OutputStream;->write([B)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v5}, Ljava/io/OutputStream;->flush()V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 420
    .line 421
    .line 422
    goto :goto_6

    .line 423
    :cond_10
    invoke-virtual {v13}, Lj9/m;->k()Z

    .line 424
    .line 425
    .line 426
    move-result v4

    .line 427
    if-eqz v4, :cond_11

    .line 428
    .line 429
    invoke-virtual {v13}, Lj9/m;->c()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v4

    .line 437
    if-eqz v4, :cond_11

    .line 438
    .line 439
    :goto_5
    const/4 v0, 0x1

    .line 440
    :goto_6
    const/4 v4, 0x0

    .line 441
    const/4 v8, 0x1

    .line 442
    goto/16 :goto_2

    .line 443
    .line 444
    :cond_11
    invoke-virtual {v13}, Lj9/m;->f()Z

    .line 445
    .line 446
    .line 447
    move-result v4

    .line 448
    if-eqz v4, :cond_12

    .line 449
    .line 450
    goto :goto_5

    .line 451
    :cond_12
    invoke-virtual {v10, v13}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 452
    .line 453
    .line 454
    goto :goto_6

    .line 455
    :goto_7
    :try_start_6
    iget-boolean v4, v1, Ll9/k;->d:Z

    .line 456
    .line 457
    if-eqz v4, :cond_13

    .line 458
    .line 459
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 460
    .line 461
    .line 462
    :cond_13
    invoke-static {v0}, Lj9/m;->a(Ljava/lang/Exception;)Lj9/m;

    .line 463
    .line 464
    .line 465
    move-result-object v13

    .line 466
    goto :goto_5

    .line 467
    :catch_1
    move-exception v0

    .line 468
    iget-boolean v2, v1, Ll9/k;->d:Z

    .line 469
    .line 470
    if-eqz v2, :cond_14

    .line 471
    .line 472
    iget-object v2, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 473
    .line 474
    new-instance v3, Ljava/lang/StringBuilder;

    .line 475
    .line 476
    const-string v4, "IMAP SASL DEBUG: AUTHENTICATE Exception: "

    .line 477
    .line 478
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    :cond_14
    monitor-exit v9

    .line 492
    return v11

    .line 493
    :catch_2
    move-exception v0

    .line 494
    iget-boolean v2, v1, Ll9/k;->d:Z

    .line 495
    .line 496
    if-eqz v2, :cond_15

    .line 497
    .line 498
    iget-object v2, v1, Ll9/k;->e:Ljava/io/PrintStream;

    .line 499
    .line 500
    new-instance v3, Ljava/lang/StringBuilder;

    .line 501
    .line 502
    const-string v4, "IMAP SASL DEBUG: Failed to create SASL client: "

    .line 503
    .line 504
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    :cond_15
    monitor-exit v9

    .line 518
    return v11

    .line 519
    :goto_8
    monitor-exit v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 520
    throw v0

    :array_0
    .array-data 1
        0xdt
        0xat
    .end array-data
.end method
