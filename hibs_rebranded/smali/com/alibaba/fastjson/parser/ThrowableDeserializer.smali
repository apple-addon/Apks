.class public Lcom/alibaba/fastjson/parser/ThrowableDeserializer;
.super Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/alibaba/fastjson/parser/ParserConfig;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;-><init>(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;Ljava/lang/reflect/Type;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/alibaba/fastjson/parser/DefaultJSONParser;",
            "Ljava/lang/reflect/Type;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    .line 10
    .line 11
    iget v7, v6, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    const/16 v9, 0x8

    .line 15
    .line 16
    if-ne v7, v9, :cond_0

    .line 17
    .line 18
    invoke-virtual {v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 19
    .line 20
    .line 21
    return-object v8

    .line 22
    :cond_0
    iget v10, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I

    .line 23
    .line 24
    const-string v11, "syntax error"

    .line 25
    .line 26
    if-ne v10, v3, :cond_1

    .line 27
    .line 28
    iput v4, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/16 v10, 0xc

    .line 32
    .line 33
    if-ne v7, v10, :cond_1c

    .line 34
    .line 35
    :goto_0
    const-class v7, Ljava/lang/Throwable;

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    instance-of v10, v2, Ljava/lang/Class;

    .line 40
    .line 41
    if-eqz v10, :cond_2

    .line 42
    .line 43
    check-cast v2, Ljava/lang/Class;

    .line 44
    .line 45
    invoke-virtual {v7, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move-object v2, v8

    .line 53
    :goto_1
    move-object v10, v8

    .line 54
    move-object v12, v10

    .line 55
    move-object v13, v12

    .line 56
    move-object v14, v13

    .line 57
    :goto_2
    iget-object v15, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->symbolTable:Lcom/alibaba/fastjson/parser/SymbolTable;

    .line 58
    .line 59
    invoke-virtual {v6, v15}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v15

    .line 63
    const/16 v3, 0xd

    .line 64
    .line 65
    const/16 v5, 0x10

    .line 66
    .line 67
    if-nez v15, :cond_4

    .line 68
    .line 69
    iget v8, v6, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 70
    .line 71
    if-ne v8, v3, :cond_3

    .line 72
    .line 73
    invoke-virtual {v6, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    .line 74
    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    goto/16 :goto_6

    .line 78
    .line 79
    :cond_3
    if-ne v8, v5, :cond_4

    .line 80
    .line 81
    const/4 v3, 0x2

    .line 82
    const/4 v8, 0x0

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    const/16 v8, 0x3a

    .line 85
    .line 86
    invoke-virtual {v6, v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextTokenWithChar(C)V

    .line 87
    .line 88
    .line 89
    const-string v8, "@type"

    .line 90
    .line 91
    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    const/4 v3, 0x4

    .line 96
    if-eqz v8, :cond_6

    .line 97
    .line 98
    iget v2, v6, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 99
    .line 100
    if-ne v2, v3, :cond_5

    .line 101
    .line 102
    invoke-virtual {v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->stringVal()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    .line 107
    .line 108
    iget-object v3, v3, Lcom/alibaba/fastjson/parser/ParserConfig;->defaultClassLoader:Ljava/lang/ClassLoader;

    .line 109
    .line 110
    invoke-static {v2, v3, v4}, Lcom/alibaba/fastjson/util/TypeUtils;->loadClass(Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v6, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    .line 115
    .line 116
    .line 117
    :goto_3
    const/4 v8, 0x0

    .line 118
    goto :goto_5

    .line 119
    :cond_5
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 120
    .line 121
    invoke-direct {v0, v11}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw v0

    .line 125
    :cond_6
    const-string v8, "message"

    .line 126
    .line 127
    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_9

    .line 132
    .line 133
    iget v8, v6, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 134
    .line 135
    if-ne v8, v9, :cond_7

    .line 136
    .line 137
    const/4 v3, 0x0

    .line 138
    goto :goto_4

    .line 139
    :cond_7
    if-ne v8, v3, :cond_8

    .line 140
    .line 141
    invoke-virtual {v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->stringVal()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    :goto_4
    invoke-virtual {v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 146
    .line 147
    .line 148
    move-object v13, v3

    .line 149
    goto :goto_3

    .line 150
    :cond_8
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 151
    .line 152
    invoke-direct {v0, v11}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw v0

    .line 156
    :cond_9
    const-string v3, "cause"

    .line 157
    .line 158
    invoke-virtual {v3, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_a

    .line 163
    .line 164
    const/4 v8, 0x0

    .line 165
    invoke-virtual {v1, v0, v8, v3}, Lcom/alibaba/fastjson/parser/ThrowableDeserializer;->deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Ljava/lang/Throwable;

    .line 170
    .line 171
    move-object v12, v3

    .line 172
    goto :goto_5

    .line 173
    :cond_a
    const/4 v8, 0x0

    .line 174
    const-string v3, "stackTrace"

    .line 175
    .line 176
    invoke-virtual {v3, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-eqz v3, :cond_b

    .line 181
    .line 182
    const-class v3, [Ljava/lang/StackTraceElement;

    .line 183
    .line 184
    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->parseObject(Ljava/lang/Class;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    check-cast v3, [Ljava/lang/StackTraceElement;

    .line 189
    .line 190
    move-object v14, v3

    .line 191
    goto :goto_5

    .line 192
    :cond_b
    if-nez v10, :cond_c

    .line 193
    .line 194
    new-instance v10, Ljava/util/HashMap;

    .line 195
    .line 196
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 197
    .line 198
    .line 199
    :cond_c
    invoke-virtual/range {p1 .. p1}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->parse()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-interface {v10, v15, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    :goto_5
    iget v3, v6, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 207
    .line 208
    const/16 v15, 0xd

    .line 209
    .line 210
    if-ne v3, v15, :cond_1b

    .line 211
    .line 212
    invoke-virtual {v6, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    .line 213
    .line 214
    .line 215
    :goto_6
    if-nez v2, :cond_d

    .line 216
    .line 217
    new-instance v3, Ljava/lang/Exception;

    .line 218
    .line 219
    invoke-direct {v3, v13, v12}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 220
    .line 221
    .line 222
    goto/16 :goto_b

    .line 223
    .line 224
    :cond_d
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Class;->getConstructors()[Ljava/lang/reflect/Constructor;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    array-length v5, v3

    .line 229
    move-object v9, v8

    .line 230
    move-object v11, v9

    .line 231
    move-object v15, v11

    .line 232
    const/4 v6, 0x0

    .line 233
    :goto_7
    if-ge v6, v5, :cond_11

    .line 234
    .line 235
    aget-object v16, v3, v6

    .line 236
    .line 237
    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    array-length v8, v8

    .line 242
    if-nez v8, :cond_f

    .line 243
    .line 244
    move-object/from16 v17, v3

    .line 245
    .line 246
    move-object/from16 v15, v16

    .line 247
    .line 248
    :cond_e
    :goto_8
    const/4 v3, 0x1

    .line 249
    goto :goto_9

    .line 250
    :cond_f
    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    move-result-object v8

    .line 254
    array-length v8, v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 255
    const-class v4, Ljava/lang/String;

    .line 256
    .line 257
    move-object/from16 v17, v3

    .line 258
    .line 259
    const/4 v3, 0x1

    .line 260
    if-ne v8, v3, :cond_10

    .line 261
    .line 262
    :try_start_1
    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    const/4 v8, 0x0

    .line 267
    aget-object v3, v3, v8

    .line 268
    .line 269
    if-ne v3, v4, :cond_10

    .line 270
    .line 271
    move-object/from16 v11, v16

    .line 272
    .line 273
    goto :goto_8

    .line 274
    :catch_0
    move-exception v0

    .line 275
    goto/16 :goto_e

    .line 276
    .line 277
    :cond_10
    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    array-length v3, v3

    .line 282
    const/4 v8, 0x2

    .line 283
    if-ne v3, v8, :cond_e

    .line 284
    .line 285
    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    const/4 v8, 0x0

    .line 290
    aget-object v3, v3, v8

    .line 291
    .line 292
    if-ne v3, v4, :cond_e

    .line 293
    .line 294
    invoke-virtual/range {v16 .. v16}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    const/4 v4, 0x1

    .line 299
    aget-object v3, v3, v4

    .line 300
    .line 301
    if-ne v3, v7, :cond_e

    .line 302
    .line 303
    move-object/from16 v9, v16

    .line 304
    .line 305
    goto :goto_8

    .line 306
    :goto_9
    add-int/2addr v6, v3

    .line 307
    move-object/from16 v3, v17

    .line 308
    .line 309
    const/4 v4, 0x0

    .line 310
    const/4 v8, 0x0

    .line 311
    goto :goto_7

    .line 312
    :cond_11
    if-eqz v9, :cond_12

    .line 313
    .line 314
    const/4 v3, 0x2

    .line 315
    new-array v3, v3, [Ljava/lang/Object;

    .line 316
    .line 317
    const/4 v4, 0x0

    .line 318
    aput-object v13, v3, v4

    .line 319
    .line 320
    const/4 v4, 0x1

    .line 321
    aput-object v12, v3, v4

    .line 322
    .line 323
    invoke-virtual {v9, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    check-cast v3, Ljava/lang/Throwable;

    .line 328
    .line 329
    goto :goto_a

    .line 330
    :cond_12
    if-eqz v11, :cond_13

    .line 331
    .line 332
    const/4 v4, 0x1

    .line 333
    new-array v3, v4, [Ljava/lang/Object;

    .line 334
    .line 335
    const/4 v4, 0x0

    .line 336
    aput-object v13, v3, v4

    .line 337
    .line 338
    invoke-virtual {v11, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    check-cast v3, Ljava/lang/Throwable;

    .line 343
    .line 344
    goto :goto_a

    .line 345
    :cond_13
    if-eqz v15, :cond_14

    .line 346
    .line 347
    const/4 v5, 0x0

    .line 348
    new-array v3, v5, [Ljava/lang/Object;

    .line 349
    .line 350
    invoke-virtual {v15, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    check-cast v3, Ljava/lang/Throwable;

    .line 355
    .line 356
    goto :goto_a

    .line 357
    :cond_14
    const/4 v3, 0x0

    .line 358
    :goto_a
    if-nez v3, :cond_15

    .line 359
    .line 360
    new-instance v3, Ljava/lang/Exception;

    .line 361
    .line 362
    invoke-direct {v3, v13, v12}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 363
    .line 364
    .line 365
    :cond_15
    :goto_b
    if-eqz v14, :cond_16

    .line 366
    .line 367
    invoke-virtual {v3, v14}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 368
    .line 369
    .line 370
    :cond_16
    if-eqz v10, :cond_1a

    .line 371
    .line 372
    if-eqz v2, :cond_18

    .line 373
    .line 374
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    .line 375
    .line 376
    if-ne v2, v4, :cond_17

    .line 377
    .line 378
    move-object v8, v1

    .line 379
    goto :goto_c

    .line 380
    :cond_17
    iget-object v0, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    .line 381
    .line 382
    invoke-virtual {v0, v2}, Lcom/alibaba/fastjson/parser/ParserConfig;->getDeserializer(Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    instance-of v2, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    .line 387
    .line 388
    if-eqz v2, :cond_18

    .line 389
    .line 390
    move-object v8, v0

    .line 391
    check-cast v8, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    .line 392
    .line 393
    goto :goto_c

    .line 394
    :cond_18
    const/4 v8, 0x0

    .line 395
    :goto_c
    if-eqz v8, :cond_1a

    .line 396
    .line 397
    invoke-interface {v10}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    :cond_19
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    if-eqz v2, :cond_1a

    .line 410
    .line 411
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    check-cast v2, Ljava/util/Map$Entry;

    .line 416
    .line 417
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    check-cast v4, Ljava/lang/String;

    .line 422
    .line 423
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-virtual {v8, v4}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 428
    .line 429
    .line 430
    move-result-object v4

    .line 431
    if-eqz v4, :cond_19

    .line 432
    .line 433
    invoke-virtual {v4, v3, v2}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 434
    .line 435
    .line 436
    goto :goto_d

    .line 437
    :cond_1a
    return-object v3

    .line 438
    :goto_e
    new-instance v2, Lcom/alibaba/fastjson/JSONException;

    .line 439
    .line 440
    const-string v3, "create instance error"

    .line 441
    .line 442
    invoke-direct {v2, v3, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 443
    .line 444
    .line 445
    throw v2

    .line 446
    :cond_1b
    const/4 v5, 0x0

    .line 447
    const/4 v3, 0x2

    .line 448
    const/4 v4, 0x0

    .line 449
    goto/16 :goto_2

    .line 450
    .line 451
    :cond_1c
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 452
    .line 453
    invoke-direct {v0, v11}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    throw v0
.end method
