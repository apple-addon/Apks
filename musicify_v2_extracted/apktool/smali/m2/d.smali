.class public final Lm2/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/graphics/Shader;

.field public final b:Landroid/content/res/ColorStateList;

.field public c:I


# direct methods
.method public constructor <init>(Landroid/graphics/Shader;Landroid/content/res/ColorStateList;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm2/d;->a:Landroid/graphics/Shader;

    .line 5
    .line 6
    iput-object p2, p0, Lm2/d;->b:Landroid/content/res/ColorStateList;

    .line 7
    .line 8
    iput p3, p0, Lm2/d;->c:I

    .line 9
    .line 10
    return-void
.end method

.method public static a(ILandroid/content/res/Resources$Theme;Landroid/content/res/Resources;)Lm2/d;
    .locals 29
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "gradient"

    .line 6
    .line 7
    move/from16 v3, p0

    .line 8
    .line 9
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-static {v3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    :goto_0
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const/4 v6, 0x2

    .line 22
    const/4 v7, 0x1

    .line 23
    if-eq v5, v6, :cond_0

    .line 24
    .line 25
    if-eq v5, v7, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-ne v5, v6, :cond_25

    .line 29
    .line 30
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    const/4 v8, 0x0

    .line 38
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    if-nez v9, :cond_2

    .line 43
    .line 44
    const-string v2, "selector"

    .line 45
    .line 46
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-static {v1, v3, v4, v0}, Lm2/c;->b(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Lm2/d;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-direct {v1, v8, v0, v2}, Lm2/d;-><init>(Landroid/graphics/Shader;Landroid/content/res/ColorStateList;I)V

    .line 63
    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_1
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 67
    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, ": unsupported complex color tag "

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_2
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_24

    .line 105
    .line 106
    sget-object v2, Lj2/a;->d:[I

    .line 107
    .line 108
    invoke-static {v1, v0, v4, v2}, Lm2/i;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    const-string v5, "http://schemas.android.com/apk/res/android"

    .line 113
    .line 114
    const-string v9, "startX"

    .line 115
    .line 116
    invoke-interface {v3, v5, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    const/4 v10, 0x0

    .line 121
    if-eqz v9, :cond_3

    .line 122
    .line 123
    move v9, v7

    .line 124
    goto :goto_1

    .line 125
    :cond_3
    move v9, v10

    .line 126
    :goto_1
    const/4 v11, 0x0

    .line 127
    if-nez v9, :cond_4

    .line 128
    .line 129
    move v13, v11

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    const/16 v9, 0x8

    .line 132
    .line 133
    invoke-virtual {v2, v9, v11}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    move v13, v9

    .line 138
    :goto_2
    const-string v9, "startY"

    .line 139
    .line 140
    invoke-interface {v3, v5, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    if-eqz v9, :cond_5

    .line 145
    .line 146
    const/16 v9, 0x9

    .line 147
    .line 148
    invoke-virtual {v2, v9, v11}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    move v14, v9

    .line 153
    goto :goto_3

    .line 154
    :cond_5
    move v14, v11

    .line 155
    :goto_3
    const-string v9, "endX"

    .line 156
    .line 157
    invoke-interface {v3, v5, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    if-eqz v9, :cond_6

    .line 162
    .line 163
    const/16 v9, 0xa

    .line 164
    .line 165
    invoke-virtual {v2, v9, v11}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    move v15, v9

    .line 170
    goto :goto_4

    .line 171
    :cond_6
    move v15, v11

    .line 172
    :goto_4
    const-string v9, "endY"

    .line 173
    .line 174
    invoke-interface {v3, v5, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    if-eqz v9, :cond_7

    .line 179
    .line 180
    const/16 v9, 0xb

    .line 181
    .line 182
    invoke-virtual {v2, v9, v11}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    move/from16 v16, v9

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_7
    move/from16 v16, v11

    .line 190
    .line 191
    :goto_5
    const-string v9, "centerX"

    .line 192
    .line 193
    invoke-interface {v3, v5, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v9

    .line 197
    if-eqz v9, :cond_8

    .line 198
    .line 199
    move v9, v7

    .line 200
    goto :goto_6

    .line 201
    :cond_8
    move v9, v10

    .line 202
    :goto_6
    const/4 v12, 0x3

    .line 203
    if-nez v9, :cond_9

    .line 204
    .line 205
    move v9, v11

    .line 206
    goto :goto_7

    .line 207
    :cond_9
    invoke-virtual {v2, v12, v11}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    :goto_7
    const-string v8, "centerY"

    .line 212
    .line 213
    invoke-interface {v3, v5, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    if-eqz v8, :cond_a

    .line 218
    .line 219
    const/4 v8, 0x4

    .line 220
    invoke-virtual {v2, v8, v11}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    goto :goto_8

    .line 225
    :cond_a
    move v8, v11

    .line 226
    :goto_8
    const-string v12, "type"

    .line 227
    .line 228
    invoke-interface {v3, v5, v12}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    if-eqz v12, :cond_b

    .line 233
    .line 234
    move v12, v7

    .line 235
    goto :goto_9

    .line 236
    :cond_b
    move v12, v10

    .line 237
    :goto_9
    if-nez v12, :cond_c

    .line 238
    .line 239
    move v12, v10

    .line 240
    goto :goto_a

    .line 241
    :cond_c
    invoke-virtual {v2, v6, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 242
    .line 243
    .line 244
    move-result v12

    .line 245
    :goto_a
    const-string v6, "startColor"

    .line 246
    .line 247
    invoke-interface {v3, v5, v6}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    if-eqz v6, :cond_d

    .line 252
    .line 253
    invoke-virtual {v2, v10, v10}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    goto :goto_b

    .line 258
    :cond_d
    move v6, v10

    .line 259
    :goto_b
    const-string v11, "centerColor"

    .line 260
    .line 261
    invoke-interface {v3, v5, v11}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v20

    .line 265
    if-eqz v20, :cond_e

    .line 266
    .line 267
    move/from16 v20, v7

    .line 268
    .line 269
    goto :goto_c

    .line 270
    :cond_e
    move/from16 v20, v10

    .line 271
    .line 272
    :goto_c
    invoke-interface {v3, v5, v11}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    if-eqz v11, :cond_f

    .line 277
    .line 278
    const/4 v11, 0x7

    .line 279
    invoke-virtual {v2, v11, v10}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 280
    .line 281
    .line 282
    move-result v11

    .line 283
    goto :goto_d

    .line 284
    :cond_f
    move v11, v10

    .line 285
    :goto_d
    const-string v7, "endColor"

    .line 286
    .line 287
    invoke-interface {v3, v5, v7}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    if-eqz v7, :cond_10

    .line 292
    .line 293
    const/4 v7, 0x1

    .line 294
    invoke-virtual {v2, v7, v10}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 295
    .line 296
    .line 297
    move-result v22

    .line 298
    move/from16 v7, v22

    .line 299
    .line 300
    goto :goto_e

    .line 301
    :cond_10
    move v7, v10

    .line 302
    :goto_e
    const-string v10, "tileMode"

    .line 303
    .line 304
    invoke-interface {v3, v5, v10}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v10

    .line 308
    if-eqz v10, :cond_11

    .line 309
    .line 310
    const/4 v10, 0x6

    .line 311
    move/from16 v22, v13

    .line 312
    .line 313
    const/4 v13, 0x0

    .line 314
    invoke-virtual {v2, v10, v13}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 315
    .line 316
    .line 317
    move-result v10

    .line 318
    move v13, v10

    .line 319
    goto :goto_f

    .line 320
    :cond_11
    move/from16 v22, v13

    .line 321
    .line 322
    const/4 v13, 0x0

    .line 323
    :goto_f
    const-string v10, "gradientRadius"

    .line 324
    .line 325
    invoke-interface {v3, v5, v10}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    if-eqz v5, :cond_12

    .line 330
    .line 331
    const/4 v5, 0x5

    .line 332
    const/4 v10, 0x0

    .line 333
    invoke-virtual {v2, v5, v10}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 334
    .line 335
    .line 336
    move-result v5

    .line 337
    move v10, v5

    .line 338
    goto :goto_10

    .line 339
    :cond_12
    const/4 v10, 0x0

    .line 340
    :goto_10
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 341
    .line 342
    .line 343
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    const/4 v5, 0x1

    .line 348
    add-int/2addr v2, v5

    .line 349
    new-instance v5, Ljava/util/ArrayList;

    .line 350
    .line 351
    move-object/from16 v23, v3

    .line 352
    .line 353
    const/16 v3, 0x14

    .line 354
    .line 355
    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 356
    .line 357
    .line 358
    move/from16 v24, v10

    .line 359
    .line 360
    new-instance v10, Ljava/util/ArrayList;

    .line 361
    .line 362
    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 363
    .line 364
    .line 365
    :goto_11
    invoke-interface/range {v23 .. v23}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    move/from16 v25, v14

    .line 370
    .line 371
    const/4 v14, 0x1

    .line 372
    if-eq v3, v14, :cond_18

    .line 373
    .line 374
    invoke-interface/range {v23 .. v23}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 375
    .line 376
    .line 377
    move-result v14

    .line 378
    move/from16 v26, v15

    .line 379
    .line 380
    if-ge v14, v2, :cond_13

    .line 381
    .line 382
    const/4 v15, 0x3

    .line 383
    if-eq v3, v15, :cond_19

    .line 384
    .line 385
    :cond_13
    const/4 v15, 0x2

    .line 386
    if-eq v3, v15, :cond_15

    .line 387
    .line 388
    :cond_14
    :goto_12
    move/from16 v14, v25

    .line 389
    .line 390
    move/from16 v15, v26

    .line 391
    .line 392
    goto :goto_11

    .line 393
    :cond_15
    if-gt v14, v2, :cond_14

    .line 394
    .line 395
    invoke-interface/range {v23 .. v23}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    const-string v14, "item"

    .line 400
    .line 401
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v3

    .line 405
    if-nez v3, :cond_16

    .line 406
    .line 407
    goto :goto_12

    .line 408
    :cond_16
    sget-object v3, Lj2/a;->e:[I

    .line 409
    .line 410
    invoke-static {v1, v0, v4, v3}, Lm2/i;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    const/4 v14, 0x0

    .line 415
    invoke-virtual {v3, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 416
    .line 417
    .line 418
    move-result v15

    .line 419
    const/4 v14, 0x1

    .line 420
    invoke-virtual {v3, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 421
    .line 422
    .line 423
    move-result v21

    .line 424
    if-eqz v15, :cond_17

    .line 425
    .line 426
    if-eqz v21, :cond_17

    .line 427
    .line 428
    const/4 v15, 0x0

    .line 429
    invoke-virtual {v3, v15, v15}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 430
    .line 431
    .line 432
    move-result v27

    .line 433
    const/4 v15, 0x0

    .line 434
    invoke-virtual {v3, v14, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 435
    .line 436
    .line 437
    move-result v28

    .line 438
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 439
    .line 440
    .line 441
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    invoke-static/range {v28 .. v28}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 449
    .line 450
    .line 451
    move-result-object v3

    .line 452
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    goto :goto_12

    .line 456
    :cond_17
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 457
    .line 458
    new-instance v1, Ljava/lang/StringBuilder;

    .line 459
    .line 460
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 461
    .line 462
    .line 463
    invoke-interface/range {v23 .. v23}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v2

    .line 467
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    const-string v2, ": <item> tag requires a \'color\' attribute and a \'offset\' attribute!"

    .line 471
    .line 472
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    throw v0

    .line 483
    :cond_18
    move/from16 v26, v15

    .line 484
    .line 485
    :cond_19
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    if-lez v0, :cond_1a

    .line 490
    .line 491
    new-instance v0, Lm2/f;

    .line 492
    .line 493
    invoke-direct {v0, v10, v5}, Lm2/f;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 494
    .line 495
    .line 496
    goto :goto_13

    .line 497
    :cond_1a
    const/4 v0, 0x0

    .line 498
    :goto_13
    if-eqz v0, :cond_1b

    .line 499
    .line 500
    :goto_14
    const/4 v14, 0x1

    .line 501
    goto :goto_15

    .line 502
    :cond_1b
    if-eqz v20, :cond_1c

    .line 503
    .line 504
    new-instance v0, Lm2/f;

    .line 505
    .line 506
    invoke-direct {v0, v6, v11, v7}, Lm2/f;-><init>(III)V

    .line 507
    .line 508
    .line 509
    goto :goto_14

    .line 510
    :cond_1c
    new-instance v0, Lm2/f;

    .line 511
    .line 512
    invoke-direct {v0, v6, v7}, Lm2/f;-><init>(II)V

    .line 513
    .line 514
    .line 515
    goto :goto_14

    .line 516
    :goto_15
    if-eq v12, v14, :cond_20

    .line 517
    .line 518
    const/4 v15, 0x2

    .line 519
    if-eq v12, v15, :cond_1f

    .line 520
    .line 521
    new-instance v12, Landroid/graphics/LinearGradient;

    .line 522
    .line 523
    if-eq v13, v14, :cond_1e

    .line 524
    .line 525
    if-eq v13, v15, :cond_1d

    .line 526
    .line 527
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 528
    .line 529
    :goto_16
    move-object/from16 v19, v1

    .line 530
    .line 531
    goto :goto_17

    .line 532
    :cond_1d
    sget-object v1, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 533
    .line 534
    goto :goto_16

    .line 535
    :cond_1e
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 536
    .line 537
    goto :goto_16

    .line 538
    :goto_17
    iget-object v1, v0, Lm2/f;->a:Ljava/lang/Object;

    .line 539
    .line 540
    move-object/from16 v17, v1

    .line 541
    .line 542
    check-cast v17, [I

    .line 543
    .line 544
    iget-object v0, v0, Lm2/f;->b:Ljava/io/Serializable;

    .line 545
    .line 546
    move-object/from16 v18, v0

    .line 547
    .line 548
    check-cast v18, [F

    .line 549
    .line 550
    move/from16 v13, v22

    .line 551
    .line 552
    move/from16 v14, v25

    .line 553
    .line 554
    move/from16 v15, v26

    .line 555
    .line 556
    invoke-direct/range {v12 .. v19}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 557
    .line 558
    .line 559
    goto :goto_1a

    .line 560
    :cond_1f
    new-instance v12, Landroid/graphics/SweepGradient;

    .line 561
    .line 562
    iget-object v1, v0, Lm2/f;->a:Ljava/lang/Object;

    .line 563
    .line 564
    check-cast v1, [I

    .line 565
    .line 566
    iget-object v0, v0, Lm2/f;->b:Ljava/io/Serializable;

    .line 567
    .line 568
    check-cast v0, [F

    .line 569
    .line 570
    invoke-direct {v12, v9, v8, v1, v0}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 571
    .line 572
    .line 573
    goto :goto_1a

    .line 574
    :cond_20
    const/16 v19, 0x0

    .line 575
    .line 576
    cmpg-float v1, v24, v19

    .line 577
    .line 578
    if-lez v1, :cond_23

    .line 579
    .line 580
    new-instance v17, Landroid/graphics/RadialGradient;

    .line 581
    .line 582
    const/4 v14, 0x1

    .line 583
    if-eq v13, v14, :cond_22

    .line 584
    .line 585
    const/4 v15, 0x2

    .line 586
    if-eq v13, v15, :cond_21

    .line 587
    .line 588
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 589
    .line 590
    :goto_18
    move-object/from16 v23, v1

    .line 591
    .line 592
    goto :goto_19

    .line 593
    :cond_21
    sget-object v1, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 594
    .line 595
    goto :goto_18

    .line 596
    :cond_22
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 597
    .line 598
    goto :goto_18

    .line 599
    :goto_19
    iget-object v1, v0, Lm2/f;->a:Ljava/lang/Object;

    .line 600
    .line 601
    move-object/from16 v21, v1

    .line 602
    .line 603
    check-cast v21, [I

    .line 604
    .line 605
    iget-object v0, v0, Lm2/f;->b:Ljava/io/Serializable;

    .line 606
    .line 607
    move-object/from16 v22, v0

    .line 608
    .line 609
    check-cast v22, [F

    .line 610
    .line 611
    move/from16 v19, v8

    .line 612
    .line 613
    move/from16 v18, v9

    .line 614
    .line 615
    move/from16 v20, v24

    .line 616
    .line 617
    invoke-direct/range {v17 .. v23}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 618
    .line 619
    .line 620
    move-object/from16 v12, v17

    .line 621
    .line 622
    :goto_1a
    new-instance v0, Lm2/d;

    .line 623
    .line 624
    const/4 v1, 0x0

    .line 625
    const/4 v13, 0x0

    .line 626
    invoke-direct {v0, v12, v1, v13}, Lm2/d;-><init>(Landroid/graphics/Shader;Landroid/content/res/ColorStateList;I)V

    .line 627
    .line 628
    .line 629
    return-object v0

    .line 630
    :cond_23
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 631
    .line 632
    const-string v1, "<gradient> tag requires \'gradientRadius\' attribute with radial type"

    .line 633
    .line 634
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    throw v0

    .line 638
    :cond_24
    move-object/from16 v23, v3

    .line 639
    .line 640
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 641
    .line 642
    new-instance v1, Ljava/lang/StringBuilder;

    .line 643
    .line 644
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 645
    .line 646
    .line 647
    invoke-interface/range {v23 .. v23}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    const-string v2, ": invalid gradient color tag "

    .line 655
    .line 656
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v1

    .line 666
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 667
    .line 668
    .line 669
    throw v0

    .line 670
    :cond_25
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 671
    .line 672
    const-string v1, "No start tag found"

    .line 673
    .line 674
    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 675
    .line 676
    .line 677
    throw v0
.end method


# virtual methods
.method public final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lm2/d;->a:Landroid/graphics/Shader;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lm2/d;->b:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method
