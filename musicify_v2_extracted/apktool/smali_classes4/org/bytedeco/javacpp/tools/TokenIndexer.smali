.class Lorg/bytedeco/javacpp/tools/TokenIndexer;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field array:[Lorg/bytedeco/javacpp/tools/Token;

.field counter:I

.field index:I

.field infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

.field final isCFile:Z

.field raw:Z


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/tools/InfoMap;[Lorg/bytedeco/javacpp/tools/Token;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->raw:Z

    .line 6
    .line 7
    iput v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->index:I

    .line 8
    .line 9
    iput v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->counter:I

    .line 10
    .line 11
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 12
    .line 13
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 14
    .line 15
    iput-boolean p3, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->isCFile:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public expand([Lorg/bytedeco/javacpp/tools/Token;ILjava/util/HashSet;)[Lorg/bytedeco/javacpp/tools/Token;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/bytedeco/javacpp/tools/Token;",
            "I",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)[",
            "Lorg/bytedeco/javacpp/tools/Token;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    array-length v4, v1

    .line 10
    if-ge v2, v4, :cond_25

    .line 11
    .line 12
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 13
    .line 14
    aget-object v5, v1, v2

    .line 15
    .line 16
    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v4, v5}, Lorg/bytedeco/javacpp/tools/InfoMap;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_25

    .line 23
    .line 24
    aget-object v4, v1, v2

    .line 25
    .line 26
    iget-object v4, v4, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_25

    .line 33
    .line 34
    aget-object v4, v1, v2

    .line 35
    .line 36
    iget-object v4, v4, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 42
    .line 43
    aget-object v5, v1, v2

    .line 44
    .line 45
    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const/4 v6, 0x0

    .line 56
    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_1

    .line 61
    .line 62
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    check-cast v7, Lorg/bytedeco/javacpp/tools/Info;

    .line 67
    .line 68
    if-eqz v7, :cond_0

    .line 69
    .line 70
    iget-object v8, v7, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v8, :cond_0

    .line 73
    .line 74
    move-object v6, v7

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    if-eqz v6, :cond_25

    .line 77
    .line 78
    iget-object v4, v6, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v4, :cond_25

    .line 81
    .line 82
    :try_start_0
    new-instance v7, Lorg/bytedeco/javacpp/tools/Tokenizer;

    .line 83
    .line 84
    aget-object v8, v1, v2

    .line 85
    .line 86
    iget-object v9, v8, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 87
    .line 88
    iget v8, v8, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    .line 89
    .line 90
    invoke-direct {v7, v4, v9, v8}, Lorg/bytedeco/javacpp/tools/Tokenizer;-><init>(Ljava/lang/String;Ljava/io/File;I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const/16 v8, 0x23

    .line 98
    .line 99
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-virtual {v4, v8}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_25

    .line 112
    .line 113
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    sget-object v8, Lorg/bytedeco/javacpp/tools/Token;->DEFINE:Lorg/bytedeco/javacpp/tools/Token;

    .line 118
    .line 119
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    invoke-virtual {v4, v8}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-eqz v4, :cond_25

    .line 128
    .line 129
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    iget-object v8, v6, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    .line 134
    .line 135
    const/4 v9, 0x0

    .line 136
    aget-object v8, v8, v9

    .line 137
    .line 138
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-virtual {v4, v8}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-nez v4, :cond_2

    .line 147
    .line 148
    goto/16 :goto_12

    .line 149
    .line 150
    :cond_2
    new-instance v4, Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 153
    .line 154
    .line 155
    move v8, v9

    .line 156
    :goto_1
    if-ge v8, v2, :cond_3

    .line 157
    .line 158
    aget-object v10, v1, v8

    .line 159
    .line 160
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    add-int/lit8 v8, v8, 0x1

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    new-instance v8, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    iget-object v6, v6, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    .line 176
    .line 177
    aget-object v6, v6, v9

    .line 178
    .line 179
    const-string v11, "__COUNTER__"

    .line 180
    .line 181
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_4

    .line 186
    .line 187
    iget v6, v0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->counter:I

    .line 188
    .line 189
    add-int/lit8 v11, v6, 0x1

    .line 190
    .line 191
    iput v11, v0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->counter:I

    .line 192
    .line 193
    invoke-static {v6}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    iput-object v6, v10, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 198
    .line 199
    :cond_4
    aget-object v6, v1, v2

    .line 200
    .line 201
    iget-object v6, v6, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 202
    .line 203
    const/16 v11, 0x28

    .line 204
    .line 205
    invoke-static {v11}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 206
    .line 207
    .line 208
    move-result-object v12

    .line 209
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v12

    .line 213
    invoke-virtual {v10, v12}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    if-eqz v12, :cond_17

    .line 218
    .line 219
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    move v12, v9

    .line 224
    :goto_2
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/tools/Token;->isEmpty()Z

    .line 225
    .line 226
    .line 227
    move-result v15

    .line 228
    const/16 v16, 0x29

    .line 229
    .line 230
    if-nez v15, :cond_8

    .line 231
    .line 232
    const/4 v15, 0x5

    .line 233
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 234
    .line 235
    .line 236
    move-result-object v15

    .line 237
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v15

    .line 241
    invoke-virtual {v10, v15}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v15

    .line 245
    if-eqz v15, :cond_5

    .line 246
    .line 247
    iget-object v10, v10, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_5
    const-string v15, "..."

    .line 254
    .line 255
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v15

    .line 259
    invoke-virtual {v10, v15}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v15

    .line 263
    if-eqz v15, :cond_6

    .line 264
    .line 265
    const-string v10, "__VA_ARGS__"

    .line 266
    .line 267
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    const/4 v12, 0x1

    .line 271
    goto :goto_3

    .line 272
    :cond_6
    invoke-static/range {v16 .. v16}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 273
    .line 274
    .line 275
    move-result-object v15

    .line 276
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v15

    .line 280
    invoke-virtual {v10, v15}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v10

    .line 284
    if-eqz v10, :cond_7

    .line 285
    .line 286
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 287
    .line 288
    .line 289
    move-result-object v10

    .line 290
    goto :goto_4

    .line 291
    :cond_7
    :goto_3
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 292
    .line 293
    .line 294
    move-result-object v10

    .line 295
    goto :goto_2

    .line 296
    :cond_8
    :goto_4
    add-int/lit8 v15, v2, 0x1

    .line 297
    .line 298
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 299
    .line 300
    .line 301
    move-result v17

    .line 302
    if-lez v17, :cond_9

    .line 303
    .line 304
    array-length v5, v1

    .line 305
    if-ge v15, v5, :cond_25

    .line 306
    .line 307
    aget-object v5, v1, v15

    .line 308
    .line 309
    invoke-static {v11}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 310
    .line 311
    .line 312
    move-result-object v18

    .line 313
    move/from16 v19, v11

    .line 314
    .line 315
    filled-new-array/range {v18 .. v18}, [Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v11

    .line 319
    invoke-virtual {v5, v11}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    if-nez v5, :cond_a

    .line 324
    .line 325
    goto/16 :goto_12

    .line 326
    .line 327
    :cond_9
    move/from16 v19, v11

    .line 328
    .line 329
    :cond_a
    new-instance v5, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    aget-object v6, v1, v15

    .line 338
    .line 339
    iget-object v6, v6, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 340
    .line 341
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    aget-object v6, v1, v15

    .line 345
    .line 346
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v5

    .line 353
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 354
    .line 355
    .line 356
    move-result v6

    .line 357
    new-array v11, v6, [Ljava/util/List;

    .line 358
    .line 359
    add-int/lit8 v15, v2, 0x2

    .line 360
    .line 361
    move v13, v9

    .line 362
    move/from16 v18, v13

    .line 363
    .line 364
    const/16 v20, 0x2c

    .line 365
    .line 366
    const/16 v21, 0x1

    .line 367
    .line 368
    :goto_5
    array-length v14, v1

    .line 369
    if-ge v15, v14, :cond_13

    .line 370
    .line 371
    aget-object v14, v1, v15

    .line 372
    .line 373
    new-instance v9, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    iget-object v5, v14, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 382
    .line 383
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v5

    .line 393
    if-nez v18, :cond_b

    .line 394
    .line 395
    invoke-static/range {v16 .. v16}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 396
    .line 397
    .line 398
    move-result-object v9

    .line 399
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v9

    .line 403
    invoke-virtual {v14, v9}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v9

    .line 407
    if-eqz v9, :cond_b

    .line 408
    .line 409
    goto/16 :goto_8

    .line 410
    .line 411
    :cond_b
    if-nez v18, :cond_d

    .line 412
    .line 413
    invoke-static/range {v20 .. v20}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 414
    .line 415
    .line 416
    move-result-object v9

    .line 417
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v9

    .line 421
    invoke-virtual {v14, v9}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v9

    .line 425
    if-eqz v9, :cond_d

    .line 426
    .line 427
    if-eqz v12, :cond_c

    .line 428
    .line 429
    add-int/lit8 v9, v13, 0x1

    .line 430
    .line 431
    if-ge v9, v6, :cond_d

    .line 432
    .line 433
    :cond_c
    add-int/lit8 v13, v13, 0x1

    .line 434
    .line 435
    move-object/from16 v23, v5

    .line 436
    .line 437
    goto :goto_7

    .line 438
    :cond_d
    invoke-static/range {v19 .. v19}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 439
    .line 440
    .line 441
    move-result-object v9

    .line 442
    const/16 v22, 0x5b

    .line 443
    .line 444
    invoke-static/range {v22 .. v22}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    const/16 v22, 0x7b

    .line 449
    .line 450
    move-object/from16 v23, v5

    .line 451
    .line 452
    invoke-static/range {v22 .. v22}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    filled-new-array {v9, v2, v5}, [Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v2

    .line 460
    invoke-virtual {v14, v2}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    move-result v2

    .line 464
    if-eqz v2, :cond_e

    .line 465
    .line 466
    add-int/lit8 v18, v18, 0x1

    .line 467
    .line 468
    goto :goto_6

    .line 469
    :cond_e
    invoke-static/range {v16 .. v16}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    const/16 v5, 0x5d

    .line 474
    .line 475
    invoke-static {v5}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    const/16 v9, 0x7d

    .line 480
    .line 481
    invoke-static {v9}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 482
    .line 483
    .line 484
    move-result-object v9

    .line 485
    filled-new-array {v2, v5, v9}, [Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-virtual {v14, v2}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v2

    .line 493
    if-eqz v2, :cond_f

    .line 494
    .line 495
    add-int/lit8 v18, v18, -0x1

    .line 496
    .line 497
    goto :goto_6

    .line 498
    :cond_f
    const-string v2, "]]"

    .line 499
    .line 500
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    invoke-virtual {v14, v2}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v2

    .line 508
    if-eqz v2, :cond_10

    .line 509
    .line 510
    add-int/lit8 v18, v18, -0x2

    .line 511
    .line 512
    :cond_10
    :goto_6
    if-ge v13, v6, :cond_12

    .line 513
    .line 514
    aget-object v2, v11, v13

    .line 515
    .line 516
    if-nez v2, :cond_11

    .line 517
    .line 518
    new-instance v2, Ljava/util/ArrayList;

    .line 519
    .line 520
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 521
    .line 522
    .line 523
    aput-object v2, v11, v13

    .line 524
    .line 525
    :cond_11
    aget-object v2, v11, v13

    .line 526
    .line 527
    invoke-interface {v2, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    :cond_12
    :goto_7
    add-int/lit8 v15, v15, 0x1

    .line 531
    .line 532
    move/from16 v2, p2

    .line 533
    .line 534
    move-object/from16 v5, v23

    .line 535
    .line 536
    const/4 v9, 0x0

    .line 537
    goto/16 :goto_5

    .line 538
    .line 539
    :cond_13
    :goto_8
    const/4 v2, 0x0

    .line 540
    :goto_9
    if-ge v2, v6, :cond_16

    .line 541
    .line 542
    aget-object v9, v11, v2

    .line 543
    .line 544
    if-nez v9, :cond_15

    .line 545
    .line 546
    const/4 v12, 0x0

    .line 547
    new-array v9, v12, [Lorg/bytedeco/javacpp/tools/Token;

    .line 548
    .line 549
    invoke-static {v9}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 550
    .line 551
    .line 552
    move-result-object v9

    .line 553
    aput-object v9, v11, v2

    .line 554
    .line 555
    :cond_14
    const/4 v12, 0x0

    .line 556
    goto :goto_a

    .line 557
    :cond_15
    iget-object v12, v0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 558
    .line 559
    const/4 v13, 0x0

    .line 560
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v9

    .line 564
    check-cast v9, Lorg/bytedeco/javacpp/tools/Token;

    .line 565
    .line 566
    iget-object v9, v9, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 567
    .line 568
    invoke-virtual {v12, v9}, Lorg/bytedeco/javacpp/tools/InfoMap;->containsKey(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v9

    .line 572
    if-eqz v9, :cond_14

    .line 573
    .line 574
    aget-object v9, v11, v2

    .line 575
    .line 576
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 577
    .line 578
    .line 579
    move-result v12

    .line 580
    new-array v12, v12, [Lorg/bytedeco/javacpp/tools/Token;

    .line 581
    .line 582
    invoke-interface {v9, v12}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v9

    .line 586
    check-cast v9, [Lorg/bytedeco/javacpp/tools/Token;

    .line 587
    .line 588
    const/4 v12, 0x0

    .line 589
    invoke-virtual {v0, v9, v12, v3}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->expand([Lorg/bytedeco/javacpp/tools/Token;ILjava/util/HashSet;)[Lorg/bytedeco/javacpp/tools/Token;

    .line 590
    .line 591
    .line 592
    move-result-object v9

    .line 593
    invoke-static {v9}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    aput-object v9, v11, v2

    .line 598
    .line 599
    :goto_a
    add-int/lit8 v2, v2, 0x1

    .line 600
    .line 601
    goto :goto_9

    .line 602
    :cond_16
    const/4 v12, 0x0

    .line 603
    move-object v6, v5

    .line 604
    goto :goto_b

    .line 605
    :cond_17
    move v12, v9

    .line 606
    const/16 v20, 0x2c

    .line 607
    .line 608
    const/16 v21, 0x1

    .line 609
    .line 610
    move/from16 v15, p2

    .line 611
    .line 612
    const/4 v11, 0x0

    .line 613
    :goto_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 614
    .line 615
    .line 616
    move-result v2

    .line 617
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 618
    .line 619
    invoke-virtual {v0, v6}, Lorg/bytedeco/javacpp/tools/InfoMap;->getFirst(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    :goto_c
    if-eqz v0, :cond_18

    .line 624
    .line 625
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    .line 626
    .line 627
    if-nez v3, :cond_1e

    .line 628
    .line 629
    :cond_18
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/tools/Token;->isEmpty()Z

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    if-nez v3, :cond_1e

    .line 634
    .line 635
    move v3, v12

    .line 636
    :goto_d
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 637
    .line 638
    .line 639
    move-result v5

    .line 640
    if-ge v3, v5, :cond_1b

    .line 641
    .line 642
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v5

    .line 646
    check-cast v5, Ljava/lang/String;

    .line 647
    .line 648
    iget-object v6, v10, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 649
    .line 650
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v5

    .line 654
    if-eqz v5, :cond_1a

    .line 655
    .line 656
    iget-object v5, v10, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 657
    .line 658
    aget-object v3, v11, v3

    .line 659
    .line 660
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 661
    .line 662
    .line 663
    move-result-object v3

    .line 664
    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 665
    .line 666
    .line 667
    move-result v6

    .line 668
    if-eqz v6, :cond_1d

    .line 669
    .line 670
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v6

    .line 674
    check-cast v6, Lorg/bytedeco/javacpp/tools/Token;

    .line 675
    .line 676
    new-instance v9, Lorg/bytedeco/javacpp/tools/Token;

    .line 677
    .line 678
    invoke-direct {v9, v6}, Lorg/bytedeco/javacpp/tools/Token;-><init>(Lorg/bytedeco/javacpp/tools/Token;)V

    .line 679
    .line 680
    .line 681
    if-eqz v5, :cond_19

    .line 682
    .line 683
    new-instance v6, Ljava/lang/StringBuilder;

    .line 684
    .line 685
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 686
    .line 687
    .line 688
    iget-object v10, v9, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 689
    .line 690
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v5

    .line 700
    iput-object v5, v9, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 701
    .line 702
    :cond_19
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    const/4 v5, 0x0

    .line 706
    goto :goto_e

    .line 707
    :cond_1a
    add-int/lit8 v3, v3, 0x1

    .line 708
    .line 709
    goto :goto_d

    .line 710
    :cond_1b
    iget v3, v10, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 711
    .line 712
    const/4 v5, -0x1

    .line 713
    if-ne v3, v5, :cond_1c

    .line 714
    .line 715
    const/4 v3, 0x4

    .line 716
    iput v3, v10, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 717
    .line 718
    :cond_1c
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 719
    .line 720
    .line 721
    :cond_1d
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Tokenizer;->nextToken()Lorg/bytedeco/javacpp/tools/Token;

    .line 722
    .line 723
    .line 724
    move-result-object v10

    .line 725
    goto :goto_c

    .line 726
    :cond_1e
    move v3, v2

    .line 727
    :goto_f
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 728
    .line 729
    .line 730
    move-result v5

    .line 731
    if-ge v3, v5, :cond_21

    .line 732
    .line 733
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v5

    .line 737
    check-cast v5, Lorg/bytedeco/javacpp/tools/Token;

    .line 738
    .line 739
    const-string v6, "##"

    .line 740
    .line 741
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v6

    .line 745
    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    move-result v5

    .line 749
    if-eqz v5, :cond_20

    .line 750
    .line 751
    if-lez v3, :cond_1f

    .line 752
    .line 753
    add-int/lit8 v5, v3, 0x1

    .line 754
    .line 755
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 756
    .line 757
    .line 758
    move-result v6

    .line 759
    if-ge v5, v6, :cond_1f

    .line 760
    .line 761
    add-int/lit8 v6, v3, -0x1

    .line 762
    .line 763
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v7

    .line 767
    check-cast v7, Lorg/bytedeco/javacpp/tools/Token;

    .line 768
    .line 769
    invoke-static/range {v20 .. v20}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 770
    .line 771
    .line 772
    move-result-object v8

    .line 773
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 774
    .line 775
    .line 776
    move-result-object v8

    .line 777
    invoke-virtual {v7, v8}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 778
    .line 779
    .line 780
    move-result v7

    .line 781
    if-nez v7, :cond_1f

    .line 782
    .line 783
    new-instance v7, Ljava/lang/StringBuilder;

    .line 784
    .line 785
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v6

    .line 792
    check-cast v6, Lorg/bytedeco/javacpp/tools/Token;

    .line 793
    .line 794
    iget-object v8, v6, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 795
    .line 796
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 797
    .line 798
    .line 799
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    check-cast v5, Lorg/bytedeco/javacpp/tools/Token;

    .line 804
    .line 805
    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 806
    .line 807
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v5

    .line 814
    iput-object v5, v6, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 815
    .line 816
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    add-int/lit8 v3, v3, -0x1

    .line 823
    .line 824
    goto :goto_10

    .line 825
    :cond_1f
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 826
    .line 827
    .line 828
    :cond_20
    :goto_10
    add-int/lit8 v3, v3, 0x1

    .line 829
    .line 830
    goto :goto_f

    .line 831
    :cond_21
    add-int/lit8 v15, v15, 0x1

    .line 832
    .line 833
    :goto_11
    array-length v3, v1

    .line 834
    if-ge v15, v3, :cond_22

    .line 835
    .line 836
    aget-object v3, v1, v15

    .line 837
    .line 838
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 839
    .line 840
    .line 841
    add-int/lit8 v15, v15, 0x1

    .line 842
    .line 843
    goto :goto_11

    .line 844
    :cond_22
    if-eqz v0, :cond_23

    .line 845
    .line 846
    iget-boolean v0, v0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    .line 847
    .line 848
    if-nez v0, :cond_24

    .line 849
    .line 850
    :cond_23
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 851
    .line 852
    .line 853
    move-result v0

    .line 854
    if-ge v2, v0, :cond_24

    .line 855
    .line 856
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    check-cast v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 861
    .line 862
    aget-object v1, v1, p2

    .line 863
    .line 864
    iget-object v1, v1, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 865
    .line 866
    iput-object v1, v0, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 867
    .line 868
    :cond_24
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 869
    .line 870
    .line 871
    move-result v0

    .line 872
    new-array v0, v0, [Lorg/bytedeco/javacpp/tools/Token;

    .line 873
    .line 874
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    check-cast v0, [Lorg/bytedeco/javacpp/tools/Token;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 879
    .line 880
    return-object v0

    .line 881
    :catch_0
    move-exception v0

    .line 882
    new-instance v1, Ljava/lang/RuntimeException;

    .line 883
    .line 884
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 885
    .line 886
    .line 887
    throw v1

    .line 888
    :cond_25
    :goto_12
    return-object v1
.end method

.method public filter([Lorg/bytedeco/javacpp/tools/Token;I)[Lorg/bytedeco/javacpp/tools/Token;
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    array-length v3, v0

    .line 8
    if-ge v2, v3, :cond_18

    .line 9
    .line 10
    aget-object v3, v0, v1

    .line 11
    .line 12
    const/16 v4, 0x23

    .line 13
    .line 14
    invoke-static {v4}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {v3, v5}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_18

    .line 27
    .line 28
    aget-object v2, v0, v2

    .line 29
    .line 30
    sget-object v3, Lorg/bytedeco/javacpp/tools/Token;->IF:Lorg/bytedeco/javacpp/tools/Token;

    .line 31
    .line 32
    sget-object v5, Lorg/bytedeco/javacpp/tools/Token;->IFDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 33
    .line 34
    sget-object v6, Lorg/bytedeco/javacpp/tools/Token;->IFNDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 35
    .line 36
    filled-new-array {v3, v5, v6}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_18

    .line 45
    .line 46
    new-instance v2, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    :goto_0
    if-ge v5, v1, :cond_0

    .line 53
    .line 54
    aget-object v6, v0, v5

    .line 55
    .line 56
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    add-int/lit8 v5, v5, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const/4 v6, 0x1

    .line 63
    move v8, v6

    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    const/4 v10, 0x0

    .line 67
    :goto_1
    array-length v11, v0

    .line 68
    if-ge v1, v11, :cond_16

    .line 69
    .line 70
    aget-object v11, v0, v1

    .line 71
    .line 72
    iget-object v11, v11, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 73
    .line 74
    const/16 v12, 0xa

    .line 75
    .line 76
    invoke-virtual {v11, v12}, Ljava/lang/String;->lastIndexOf(I)I

    .line 77
    .line 78
    .line 79
    move-result v13

    .line 80
    add-int/2addr v13, v6

    .line 81
    aget-object v14, v0, v1

    .line 82
    .line 83
    invoke-static {v4}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 84
    .line 85
    .line 86
    move-result-object v15

    .line 87
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v15

    .line 91
    invoke-virtual {v14, v15}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    if-eqz v14, :cond_3

    .line 96
    .line 97
    add-int/lit8 v14, v1, 0x1

    .line 98
    .line 99
    aget-object v15, v0, v14

    .line 100
    .line 101
    sget-object v4, Lorg/bytedeco/javacpp/tools/Token;->IF:Lorg/bytedeco/javacpp/tools/Token;

    .line 102
    .line 103
    sget-object v5, Lorg/bytedeco/javacpp/tools/Token;->IFDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 104
    .line 105
    sget-object v12, Lorg/bytedeco/javacpp/tools/Token;->IFNDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 106
    .line 107
    filled-new-array {v4, v5, v12}, [Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v15, v3}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_1

    .line 116
    .line 117
    add-int/lit8 v7, v7, 0x1

    .line 118
    .line 119
    :cond_1
    if-ne v7, v6, :cond_2

    .line 120
    .line 121
    aget-object v3, v0, v14

    .line 122
    .line 123
    sget-object v19, Lorg/bytedeco/javacpp/tools/Token;->ELIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 124
    .line 125
    sget-object v20, Lorg/bytedeco/javacpp/tools/Token;->ELSE:Lorg/bytedeco/javacpp/tools/Token;

    .line 126
    .line 127
    sget-object v21, Lorg/bytedeco/javacpp/tools/Token;->ENDIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 128
    .line 129
    move-object/from16 v16, v4

    .line 130
    .line 131
    move-object/from16 v17, v5

    .line 132
    .line 133
    move-object/from16 v18, v12

    .line 134
    .line 135
    filled-new-array/range {v16 .. v21}, [Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_2

    .line 144
    .line 145
    aget-object v3, v0, v14

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_2
    const/4 v3, 0x0

    .line 149
    :goto_2
    aget-object v4, v0, v14

    .line 150
    .line 151
    sget-object v5, Lorg/bytedeco/javacpp/tools/Token;->ENDIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 152
    .line 153
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {v4, v5}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_4

    .line 162
    .line 163
    add-int/lit8 v7, v7, -0x1

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_3
    const/4 v3, 0x0

    .line 167
    :cond_4
    :goto_3
    if-eqz v3, :cond_11

    .line 168
    .line 169
    add-int/lit8 v1, v1, 0x2

    .line 170
    .line 171
    new-instance v4, Lorg/bytedeco/javacpp/tools/Token;

    .line 172
    .line 173
    invoke-direct {v4}, Lorg/bytedeco/javacpp/tools/Token;-><init>()V

    .line 174
    .line 175
    .line 176
    const/4 v5, 0x4

    .line 177
    iput v5, v4, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 178
    .line 179
    const/4 v12, 0x0

    .line 180
    invoke-virtual {v11, v12, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v14

    .line 184
    iput-object v14, v4, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 185
    .line 186
    new-instance v14, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    const-string v15, "// "

    .line 189
    .line 190
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v11, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v11

    .line 197
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v11, "#"

    .line 201
    .line 202
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    iget-object v11, v3, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v11

    .line 217
    iput-object v11, v4, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    const-string v11, ""

    .line 223
    .line 224
    :goto_4
    array-length v13, v0

    .line 225
    if-ge v1, v13, :cond_8

    .line 226
    .line 227
    aget-object v13, v0, v1

    .line 228
    .line 229
    iget-object v13, v13, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 230
    .line 231
    const/16 v14, 0xa

    .line 232
    .line 233
    invoke-virtual {v13, v14}, Ljava/lang/String;->indexOf(I)I

    .line 234
    .line 235
    .line 236
    move-result v13

    .line 237
    if-ltz v13, :cond_5

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_5
    aget-object v13, v0, v1

    .line 241
    .line 242
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object v15

    .line 246
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v15

    .line 250
    invoke-virtual {v13, v15}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v13

    .line 254
    if-nez v13, :cond_6

    .line 255
    .line 256
    invoke-static {v11}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    move-result-object v11

    .line 260
    aget-object v13, v0, v1

    .line 261
    .line 262
    iget-object v13, v13, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    aget-object v13, v0, v1

    .line 268
    .line 269
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    :cond_6
    new-instance v13, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 279
    .line 280
    .line 281
    iget-object v15, v4, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 282
    .line 283
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    aget-object v15, v0, v1

    .line 287
    .line 288
    const-string v5, "\n"

    .line 289
    .line 290
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    invoke-virtual {v15, v6}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v6

    .line 298
    const-string v15, "\n// "

    .line 299
    .line 300
    if-eqz v6, :cond_7

    .line 301
    .line 302
    goto :goto_5

    .line 303
    :cond_7
    new-instance v6, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 306
    .line 307
    .line 308
    aget-object v12, v0, v1

    .line 309
    .line 310
    iget-object v12, v12, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 311
    .line 312
    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    aget-object v12, v0, v1

    .line 316
    .line 317
    invoke-virtual {v12}, Lorg/bytedeco/javacpp/tools/Token;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v12

    .line 321
    invoke-virtual {v12, v5, v15}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v15

    .line 332
    :goto_5
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    iput-object v5, v4, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 340
    .line 341
    add-int/lit8 v1, v1, 0x1

    .line 342
    .line 343
    const/4 v5, 0x4

    .line 344
    const/4 v6, 0x1

    .line 345
    const/4 v12, 0x0

    .line 346
    goto :goto_4

    .line 347
    :cond_8
    :goto_6
    sget-object v4, Lorg/bytedeco/javacpp/tools/Token;->IF:Lorg/bytedeco/javacpp/tools/Token;

    .line 348
    .line 349
    sget-object v5, Lorg/bytedeco/javacpp/tools/Token;->IFDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 350
    .line 351
    sget-object v6, Lorg/bytedeco/javacpp/tools/Token;->IFNDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 352
    .line 353
    sget-object v12, Lorg/bytedeco/javacpp/tools/Token;->ELIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 354
    .line 355
    filled-new-array {v4, v5, v6, v12}, [Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    if-eqz v4, :cond_f

    .line 364
    .line 365
    if-eqz v10, :cond_a

    .line 366
    .line 367
    if-nez v9, :cond_9

    .line 368
    .line 369
    goto :goto_8

    .line 370
    :cond_9
    const/4 v8, 0x0

    .line 371
    :goto_7
    move-object/from16 v4, p0

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_a
    :goto_8
    const/4 v8, 0x1

    .line 375
    goto :goto_7

    .line 376
    :goto_9
    iget-object v5, v4, Lorg/bytedeco/javacpp/tools/TokenIndexer;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 377
    .line 378
    invoke-virtual {v5, v11}, Lorg/bytedeco/javacpp/tools/InfoMap;->getFirst(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    if-eqz v10, :cond_e

    .line 383
    .line 384
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v5

    .line 388
    invoke-virtual {v3, v5}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v3

    .line 392
    if-eqz v3, :cond_d

    .line 393
    .line 394
    iget-boolean v3, v10, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    .line 395
    .line 396
    if-nez v3, :cond_c

    .line 397
    .line 398
    :cond_b
    :goto_a
    const/4 v8, 0x1

    .line 399
    goto :goto_b

    .line 400
    :cond_c
    const/4 v8, 0x0

    .line 401
    goto :goto_b

    .line 402
    :cond_d
    iget-boolean v3, v10, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    .line 403
    .line 404
    move v8, v3

    .line 405
    goto :goto_b

    .line 406
    :cond_e
    :try_start_0
    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-static {v3}, Ljava/lang/Integer;->decode(Ljava/lang/String;)Ljava/lang/Integer;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 415
    .line 416
    .line 417
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 418
    if-eqz v3, :cond_c

    .line 419
    .line 420
    goto :goto_a

    .line 421
    :cond_f
    move-object/from16 v4, p0

    .line 422
    .line 423
    sget-object v5, Lorg/bytedeco/javacpp/tools/Token;->ELSE:Lorg/bytedeco/javacpp/tools/Token;

    .line 424
    .line 425
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v5

    .line 429
    invoke-virtual {v3, v5}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    if-eqz v5, :cond_10

    .line 434
    .line 435
    if-eqz v10, :cond_b

    .line 436
    .line 437
    if-nez v8, :cond_c

    .line 438
    .line 439
    goto :goto_a

    .line 440
    :cond_10
    sget-object v5, Lorg/bytedeco/javacpp/tools/Token;->ENDIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 441
    .line 442
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    invoke-virtual {v3, v5}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    move-result v3

    .line 450
    if-eqz v3, :cond_13

    .line 451
    .line 452
    if-nez v7, :cond_13

    .line 453
    .line 454
    goto :goto_e

    .line 455
    :cond_11
    move-object/from16 v4, p0

    .line 456
    .line 457
    if-eqz v8, :cond_12

    .line 458
    .line 459
    add-int/lit8 v3, v1, 0x1

    .line 460
    .line 461
    aget-object v1, v0, v1

    .line 462
    .line 463
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move v1, v3

    .line 467
    goto :goto_b

    .line 468
    :cond_12
    add-int/lit8 v1, v1, 0x1

    .line 469
    .line 470
    :catch_0
    :cond_13
    :goto_b
    if-nez v8, :cond_15

    .line 471
    .line 472
    if-eqz v9, :cond_14

    .line 473
    .line 474
    goto :goto_c

    .line 475
    :cond_14
    const/4 v9, 0x0

    .line 476
    goto :goto_d

    .line 477
    :cond_15
    :goto_c
    const/4 v9, 0x1

    .line 478
    :goto_d
    const/16 v4, 0x23

    .line 479
    .line 480
    const/4 v6, 0x1

    .line 481
    goto/16 :goto_1

    .line 482
    .line 483
    :cond_16
    :goto_e
    array-length v3, v0

    .line 484
    if-ge v1, v3, :cond_17

    .line 485
    .line 486
    aget-object v3, v0, v1

    .line 487
    .line 488
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    add-int/lit8 v1, v1, 0x1

    .line 492
    .line 493
    goto :goto_e

    .line 494
    :cond_17
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    new-array v0, v0, [Lorg/bytedeco/javacpp/tools/Token;

    .line 499
    .line 500
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    check-cast v0, [Lorg/bytedeco/javacpp/tools/Token;

    .line 505
    .line 506
    :cond_18
    return-object v0
.end method

.method public get()Lorg/bytedeco/javacpp/tools/Token;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->get(I)Lorg/bytedeco/javacpp/tools/Token;

    move-result-object p0

    return-object p0
.end method

.method public get(I)Lorg/bytedeco/javacpp/tools/Token;
    .locals 2

    .line 2
    iget-boolean v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->raw:Z

    if-eqz v0, :cond_0

    iget v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->index:I

    add-int/2addr v0, p1

    goto :goto_0

    :cond_0
    iget v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->index:I

    invoke-virtual {p0, v0, p1}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->preprocess(II)I

    move-result v0

    .line 3
    :goto_0
    iget-object p1, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    array-length v1, p1

    if-ge v0, v1, :cond_1

    aget-object p0, p1, v0

    return-object p0

    .line 4
    :cond_1
    array-length v0, p1

    add-int/lit8 v0, v0, -0x1

    aget-object p1, p1, v0

    sget-object v0, Lorg/bytedeco/javacpp/tools/Token;->EOF:Lorg/bytedeco/javacpp/tools/Token;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    array-length p1, p0

    add-int/lit8 p1, p1, -0x1

    aget-object p0, p0, p1

    return-object p0

    :cond_2
    return-object v0
.end method

.method public next()Lorg/bytedeco/javacpp/tools/Token;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->raw:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->index:I

    .line 7
    .line 8
    add-int/2addr v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->index:I

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->preprocess(II)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    iput v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->index:I

    .line 17
    .line 18
    iget-object v2, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 19
    .line 20
    array-length v3, v2

    .line 21
    if-ge v0, v3, :cond_1

    .line 22
    .line 23
    aget-object p0, v2, v0

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    array-length v0, v2

    .line 27
    sub-int/2addr v0, v1

    .line 28
    aget-object v0, v2, v0

    .line 29
    .line 30
    sget-object v2, Lorg/bytedeco/javacpp/tools/Token;->EOF:Lorg/bytedeco/javacpp/tools/Token;

    .line 31
    .line 32
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 43
    .line 44
    array-length v0, p0

    .line 45
    sub-int/2addr v0, v1

    .line 46
    aget-object p0, p0, v0

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_2
    return-object v2
.end method

.method public preprocess(II)I
    .locals 4

    .line 1
    :goto_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-ge p1, v0, :cond_2

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    move-object v2, v1

    .line 13
    :goto_1
    iget-object v3, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 14
    .line 15
    if-eq v2, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v3, p1}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->filter([Lorg/bytedeco/javacpp/tools/Token;I)[Lorg/bytedeco/javacpp/tools/Token;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 22
    .line 23
    invoke-virtual {p0, v2, p1, v0}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->expand([Lorg/bytedeco/javacpp/tools/Token;ILjava/util/HashSet;)[Lorg/bytedeco/javacpp/tools/Token;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 28
    .line 29
    move-object v2, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    aget-object v0, v3, p1

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    add-int/lit8 p2, p2, -0x1

    .line 49
    .line 50
    if-gez p2, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    :goto_2
    new-instance p2, Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 59
    .line 60
    .line 61
    :goto_3
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 62
    .line 63
    if-eq v1, v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0, v0, p1}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->filter([Lorg/bytedeco/javacpp/tools/Token;I)[Lorg/bytedeco/javacpp/tools/Token;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 70
    .line 71
    invoke-virtual {p0, v1, p1, p2}, Lorg/bytedeco/javacpp/tools/TokenIndexer;->expand([Lorg/bytedeco/javacpp/tools/Token;ILjava/util/HashSet;)[Lorg/bytedeco/javacpp/tools/Token;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/TokenIndexer;->array:[Lorg/bytedeco/javacpp/tools/Token;

    .line 76
    .line 77
    move-object v1, v0

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    return p1
.end method
