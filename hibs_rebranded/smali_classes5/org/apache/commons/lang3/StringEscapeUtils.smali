.class public Lorg/apache/commons/lang3/StringEscapeUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/apache/commons/lang3/StringEscapeUtils$CsvUnescaper;,
        Lorg/apache/commons/lang3/StringEscapeUtils$CsvEscaper;
    }
.end annotation


# static fields
.field public static final ESCAPE_CSV:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_ECMASCRIPT:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_HTML3:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_HTML4:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_JAVA:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_JSON:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_XML:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ESCAPE_XML10:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final ESCAPE_XML11:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_CSV:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_ECMASCRIPT:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_HTML3:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_HTML4:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_JAVA:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_JSON:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

.field public static final UNESCAPE_XML:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    .line 1
    new-instance v0, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 2
    .line 3
    const-string v1, "\""

    .line 4
    .line 5
    const-string v2, "\\\""

    .line 6
    .line 7
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v4, "\\"

    .line 12
    .line 13
    const-string v5, "\\\\"

    .line 14
    .line 15
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    const/4 v7, 0x2

    .line 20
    new-array v8, v7, [[Ljava/lang/String;

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    aput-object v3, v8, v9

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    aput-object v6, v8, v3

    .line 27
    .line 28
    invoke-direct {v0, v8}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    new-instance v6, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 32
    .line 33
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->JAVA_CTRL_CHARS_ESCAPE()[[Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-direct {v6, v8}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    new-array v8, v3, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 41
    .line 42
    aput-object v6, v8, v9

    .line 43
    .line 44
    invoke-virtual {v0, v8}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->with([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/16 v6, 0x20

    .line 49
    .line 50
    const/16 v8, 0x7f

    .line 51
    .line 52
    invoke-static {v6, v8}, Lorg/apache/commons/lang3/text/translate/JavaUnicodeEscaper;->outsideOf(II)Lorg/apache/commons/lang3/text/translate/JavaUnicodeEscaper;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    new-array v11, v3, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 57
    .line 58
    aput-object v10, v11, v9

    .line 59
    .line 60
    invoke-virtual {v0, v11}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->with([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_JAVA:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 65
    .line 66
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 67
    .line 68
    new-instance v10, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 69
    .line 70
    const-string v11, "\'"

    .line 71
    .line 72
    const-string v12, "\\\'"

    .line 73
    .line 74
    filled-new-array {v11, v12}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v13

    .line 78
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v14

    .line 82
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v15

    .line 86
    const-string v6, "/"

    .line 87
    .line 88
    const-string v8, "\\/"

    .line 89
    .line 90
    filled-new-array {v6, v8}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v16

    .line 94
    const/4 v7, 0x4

    .line 95
    move-object/from16 v18, v11

    .line 96
    .line 97
    new-array v11, v7, [[Ljava/lang/String;

    .line 98
    .line 99
    aput-object v13, v11, v9

    .line 100
    .line 101
    aput-object v14, v11, v3

    .line 102
    .line 103
    const/4 v13, 0x2

    .line 104
    aput-object v15, v11, v13

    .line 105
    .line 106
    const/4 v14, 0x3

    .line 107
    aput-object v16, v11, v14

    .line 108
    .line 109
    invoke-direct {v10, v11}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    new-instance v11, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 113
    .line 114
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->JAVA_CTRL_CHARS_ESCAPE()[[Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v15

    .line 118
    invoke-direct {v11, v15}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    const/16 v7, 0x7f

    .line 122
    .line 123
    const/16 v15, 0x20

    .line 124
    .line 125
    invoke-static {v15, v7}, Lorg/apache/commons/lang3/text/translate/JavaUnicodeEscaper;->outsideOf(II)Lorg/apache/commons/lang3/text/translate/JavaUnicodeEscaper;

    .line 126
    .line 127
    .line 128
    move-result-object v17

    .line 129
    new-array v7, v14, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 130
    .line 131
    aput-object v10, v7, v9

    .line 132
    .line 133
    aput-object v11, v7, v3

    .line 134
    .line 135
    aput-object v17, v7, v13

    .line 136
    .line 137
    invoke-direct {v0, v7}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 138
    .line 139
    .line 140
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_ECMASCRIPT:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 141
    .line 142
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 143
    .line 144
    new-instance v7, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 145
    .line 146
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    filled-new-array {v6, v8}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    new-array v8, v14, [[Ljava/lang/String;

    .line 159
    .line 160
    aput-object v10, v8, v9

    .line 161
    .line 162
    aput-object v11, v8, v3

    .line 163
    .line 164
    aput-object v6, v8, v13

    .line 165
    .line 166
    invoke-direct {v7, v8}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    new-instance v6, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 170
    .line 171
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->JAVA_CTRL_CHARS_ESCAPE()[[Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    invoke-direct {v6, v8}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 176
    .line 177
    .line 178
    const/16 v8, 0x20

    .line 179
    .line 180
    const/16 v10, 0x7f

    .line 181
    .line 182
    invoke-static {v8, v10}, Lorg/apache/commons/lang3/text/translate/JavaUnicodeEscaper;->outsideOf(II)Lorg/apache/commons/lang3/text/translate/JavaUnicodeEscaper;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    new-array v10, v14, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 187
    .line 188
    aput-object v7, v10, v9

    .line 189
    .line 190
    aput-object v6, v10, v3

    .line 191
    .line 192
    aput-object v8, v10, v13

    .line 193
    .line 194
    invoke-direct {v0, v10}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 195
    .line 196
    .line 197
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_JSON:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 198
    .line 199
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 200
    .line 201
    new-instance v6, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 202
    .line 203
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_ESCAPE()[[Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    invoke-direct {v6, v7}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    new-instance v7, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 211
    .line 212
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->APOS_ESCAPE()[[Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    invoke-direct {v7, v8}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    new-array v8, v13, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 220
    .line 221
    aput-object v6, v8, v9

    .line 222
    .line 223
    aput-object v7, v8, v3

    .line 224
    .line 225
    invoke-direct {v0, v8}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 226
    .line 227
    .line 228
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_XML:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 229
    .line 230
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 231
    .line 232
    new-instance v6, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 233
    .line 234
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_ESCAPE()[[Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-direct {v6, v7}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 239
    .line 240
    .line 241
    new-instance v7, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 242
    .line 243
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->APOS_ESCAPE()[[Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v8

    .line 247
    invoke-direct {v7, v8}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    new-instance v8, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 251
    .line 252
    const-string v10, "\u0000"

    .line 253
    .line 254
    const-string v11, ""

    .line 255
    .line 256
    filled-new-array {v10, v11}, [Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    const-string v15, "\u0001"

    .line 261
    .line 262
    filled-new-array {v15, v11}, [Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    const-string v14, "\u0002"

    .line 267
    .line 268
    filled-new-array {v14, v11}, [Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v14

    .line 272
    const-string v3, "\u0003"

    .line 273
    .line 274
    filled-new-array {v3, v11}, [Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    const-string v9, "\u0004"

    .line 279
    .line 280
    filled-new-array {v9, v11}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v9

    .line 284
    move-object/from16 v20, v12

    .line 285
    .line 286
    const-string v12, "\u0005"

    .line 287
    .line 288
    filled-new-array {v12, v11}, [Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    move-object/from16 v21, v1

    .line 293
    .line 294
    const-string v1, "\u0006"

    .line 295
    .line 296
    filled-new-array {v1, v11}, [Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    move-object/from16 v22, v2

    .line 301
    .line 302
    const-string v2, "\u0007"

    .line 303
    .line 304
    filled-new-array {v2, v11}, [Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    move-object/from16 v23, v4

    .line 309
    .line 310
    const-string v4, "\u0008"

    .line 311
    .line 312
    filled-new-array {v4, v11}, [Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    move-object/from16 v24, v5

    .line 317
    .line 318
    const-string v5, "\u000b"

    .line 319
    .line 320
    filled-new-array {v5, v11}, [Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v25

    .line 324
    move-object/from16 v26, v5

    .line 325
    .line 326
    const-string v5, "\u000c"

    .line 327
    .line 328
    filled-new-array {v5, v11}, [Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v27

    .line 332
    move-object/from16 v28, v5

    .line 333
    .line 334
    const-string v5, "\u000e"

    .line 335
    .line 336
    filled-new-array {v5, v11}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    move-object/from16 v29, v10

    .line 341
    .line 342
    const-string v10, "\u000f"

    .line 343
    .line 344
    filled-new-array {v10, v11}, [Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v10

    .line 348
    move-object/from16 v30, v0

    .line 349
    .line 350
    const-string v0, "\u0010"

    .line 351
    .line 352
    filled-new-array {v0, v11}, [Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    move-object/from16 v31, v7

    .line 357
    .line 358
    const-string v7, "\u0011"

    .line 359
    .line 360
    filled-new-array {v7, v11}, [Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v7

    .line 364
    move-object/from16 v32, v6

    .line 365
    .line 366
    const-string v6, "\u0012"

    .line 367
    .line 368
    filled-new-array {v6, v11}, [Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    move-object/from16 v33, v8

    .line 373
    .line 374
    const-string v8, "\u0013"

    .line 375
    .line 376
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v8

    .line 380
    move-object/from16 v34, v8

    .line 381
    .line 382
    const-string v8, "\u0014"

    .line 383
    .line 384
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v8

    .line 388
    move-object/from16 v35, v8

    .line 389
    .line 390
    const-string v8, "\u0015"

    .line 391
    .line 392
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v8

    .line 396
    move-object/from16 v36, v8

    .line 397
    .line 398
    const-string v8, "\u0016"

    .line 399
    .line 400
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    move-object/from16 v37, v8

    .line 405
    .line 406
    const-string v8, "\u0017"

    .line 407
    .line 408
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v8

    .line 412
    move-object/from16 v38, v8

    .line 413
    .line 414
    const-string v8, "\u0018"

    .line 415
    .line 416
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v8

    .line 420
    move-object/from16 v39, v8

    .line 421
    .line 422
    const-string v8, "\u0019"

    .line 423
    .line 424
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v8

    .line 428
    move-object/from16 v40, v8

    .line 429
    .line 430
    const-string v8, "\u001a"

    .line 431
    .line 432
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v8

    .line 436
    move-object/from16 v41, v8

    .line 437
    .line 438
    const-string v8, "\u001b"

    .line 439
    .line 440
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    move-object/from16 v42, v8

    .line 445
    .line 446
    const-string v8, "\u001c"

    .line 447
    .line 448
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v8

    .line 452
    move-object/from16 v43, v8

    .line 453
    .line 454
    const-string v8, "\u001d"

    .line 455
    .line 456
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v8

    .line 460
    move-object/from16 v44, v8

    .line 461
    .line 462
    const-string v8, "\u001e"

    .line 463
    .line 464
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v8

    .line 468
    move-object/from16 v45, v8

    .line 469
    .line 470
    const-string v8, "\u001f"

    .line 471
    .line 472
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v8

    .line 476
    move-object/from16 v46, v8

    .line 477
    .line 478
    const-string v8, "\ufffe"

    .line 479
    .line 480
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v47

    .line 484
    move-object/from16 v48, v8

    .line 485
    .line 486
    const-string v8, "\uffff"

    .line 487
    .line 488
    filled-new-array {v8, v11}, [Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v49

    .line 492
    move-object/from16 v50, v8

    .line 493
    .line 494
    const/16 v8, 0x1f

    .line 495
    .line 496
    move-object/from16 v51, v11

    .line 497
    .line 498
    new-array v11, v8, [[Ljava/lang/String;

    .line 499
    .line 500
    const/16 v19, 0x0

    .line 501
    .line 502
    aput-object v13, v11, v19

    .line 503
    .line 504
    const/4 v13, 0x1

    .line 505
    aput-object v15, v11, v13

    .line 506
    .line 507
    const/4 v13, 0x2

    .line 508
    aput-object v14, v11, v13

    .line 509
    .line 510
    const/4 v13, 0x3

    .line 511
    aput-object v3, v11, v13

    .line 512
    .line 513
    const/4 v3, 0x4

    .line 514
    aput-object v9, v11, v3

    .line 515
    .line 516
    const/4 v3, 0x5

    .line 517
    aput-object v12, v11, v3

    .line 518
    .line 519
    const/4 v9, 0x6

    .line 520
    aput-object v1, v11, v9

    .line 521
    .line 522
    const/4 v1, 0x7

    .line 523
    aput-object v2, v11, v1

    .line 524
    .line 525
    const/16 v2, 0x8

    .line 526
    .line 527
    aput-object v4, v11, v2

    .line 528
    .line 529
    const/16 v4, 0x9

    .line 530
    .line 531
    aput-object v25, v11, v4

    .line 532
    .line 533
    const/16 v4, 0xa

    .line 534
    .line 535
    aput-object v27, v11, v4

    .line 536
    .line 537
    const/16 v4, 0xb

    .line 538
    .line 539
    aput-object v5, v11, v4

    .line 540
    .line 541
    const/16 v4, 0xc

    .line 542
    .line 543
    aput-object v10, v11, v4

    .line 544
    .line 545
    const/16 v4, 0xd

    .line 546
    .line 547
    aput-object v0, v11, v4

    .line 548
    .line 549
    const/16 v0, 0xe

    .line 550
    .line 551
    aput-object v7, v11, v0

    .line 552
    .line 553
    const/16 v4, 0xf

    .line 554
    .line 555
    aput-object v6, v11, v4

    .line 556
    .line 557
    const/16 v4, 0x10

    .line 558
    .line 559
    aput-object v34, v11, v4

    .line 560
    .line 561
    const/16 v4, 0x11

    .line 562
    .line 563
    aput-object v35, v11, v4

    .line 564
    .line 565
    const/16 v4, 0x12

    .line 566
    .line 567
    aput-object v36, v11, v4

    .line 568
    .line 569
    const/16 v4, 0x13

    .line 570
    .line 571
    aput-object v37, v11, v4

    .line 572
    .line 573
    const/16 v4, 0x14

    .line 574
    .line 575
    aput-object v38, v11, v4

    .line 576
    .line 577
    const/16 v4, 0x15

    .line 578
    .line 579
    aput-object v39, v11, v4

    .line 580
    .line 581
    const/16 v4, 0x16

    .line 582
    .line 583
    aput-object v40, v11, v4

    .line 584
    .line 585
    const/16 v4, 0x17

    .line 586
    .line 587
    aput-object v41, v11, v4

    .line 588
    .line 589
    const/16 v4, 0x18

    .line 590
    .line 591
    aput-object v42, v11, v4

    .line 592
    .line 593
    const/16 v4, 0x19

    .line 594
    .line 595
    aput-object v43, v11, v4

    .line 596
    .line 597
    const/16 v4, 0x1a

    .line 598
    .line 599
    aput-object v44, v11, v4

    .line 600
    .line 601
    const/16 v4, 0x1b

    .line 602
    .line 603
    aput-object v45, v11, v4

    .line 604
    .line 605
    const/16 v4, 0x1c

    .line 606
    .line 607
    aput-object v46, v11, v4

    .line 608
    .line 609
    const/16 v4, 0x1d

    .line 610
    .line 611
    aput-object v47, v11, v4

    .line 612
    .line 613
    const/16 v4, 0x1e

    .line 614
    .line 615
    aput-object v49, v11, v4

    .line 616
    .line 617
    move-object/from16 v4, v33

    .line 618
    .line 619
    invoke-direct {v4, v11}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 620
    .line 621
    .line 622
    const/16 v5, 0x84

    .line 623
    .line 624
    const/16 v6, 0x7f

    .line 625
    .line 626
    invoke-static {v6, v5}, Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;->between(II)Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;

    .line 627
    .line 628
    .line 629
    move-result-object v7

    .line 630
    const/16 v6, 0x86

    .line 631
    .line 632
    const/16 v10, 0x9f

    .line 633
    .line 634
    invoke-static {v6, v10}, Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;->between(II)Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;

    .line 635
    .line 636
    .line 637
    move-result-object v11

    .line 638
    new-instance v12, Lorg/apache/commons/lang3/text/translate/UnicodeUnpairedSurrogateRemover;

    .line 639
    .line 640
    invoke-direct {v12}, Lorg/apache/commons/lang3/text/translate/UnicodeUnpairedSurrogateRemover;-><init>()V

    .line 641
    .line 642
    .line 643
    new-array v13, v9, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 644
    .line 645
    const/4 v14, 0x0

    .line 646
    aput-object v32, v13, v14

    .line 647
    .line 648
    const/4 v14, 0x1

    .line 649
    aput-object v31, v13, v14

    .line 650
    .line 651
    const/4 v14, 0x2

    .line 652
    aput-object v4, v13, v14

    .line 653
    .line 654
    const/4 v4, 0x3

    .line 655
    aput-object v7, v13, v4

    .line 656
    .line 657
    const/4 v4, 0x4

    .line 658
    aput-object v11, v13, v4

    .line 659
    .line 660
    aput-object v12, v13, v3

    .line 661
    .line 662
    move-object/from16 v4, v30

    .line 663
    .line 664
    invoke-direct {v4, v13}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 665
    .line 666
    .line 667
    sput-object v4, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_XML10:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 668
    .line 669
    new-instance v4, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 670
    .line 671
    new-instance v7, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 672
    .line 673
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_ESCAPE()[[Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v11

    .line 677
    invoke-direct {v7, v11}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 678
    .line 679
    .line 680
    new-instance v11, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 681
    .line 682
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->APOS_ESCAPE()[[Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v12

    .line 686
    invoke-direct {v11, v12}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 687
    .line 688
    .line 689
    new-instance v12, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 690
    .line 691
    move-object/from16 v13, v29

    .line 692
    .line 693
    move-object/from16 v14, v51

    .line 694
    .line 695
    filled-new-array {v13, v14}, [Ljava/lang/String;

    .line 696
    .line 697
    .line 698
    move-result-object v13

    .line 699
    const-string v15, "&#11;"

    .line 700
    .line 701
    move-object/from16 v1, v26

    .line 702
    .line 703
    filled-new-array {v1, v15}, [Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v1

    .line 707
    const-string v15, "&#12;"

    .line 708
    .line 709
    move-object/from16 v9, v28

    .line 710
    .line 711
    filled-new-array {v9, v15}, [Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v9

    .line 715
    move-object/from16 v15, v48

    .line 716
    .line 717
    filled-new-array {v15, v14}, [Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v15

    .line 721
    move-object/from16 v6, v50

    .line 722
    .line 723
    filled-new-array {v6, v14}, [Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v6

    .line 727
    new-array v10, v3, [[Ljava/lang/String;

    .line 728
    .line 729
    const/16 v19, 0x0

    .line 730
    .line 731
    aput-object v13, v10, v19

    .line 732
    .line 733
    const/4 v13, 0x1

    .line 734
    aput-object v1, v10, v13

    .line 735
    .line 736
    const/4 v1, 0x2

    .line 737
    aput-object v9, v10, v1

    .line 738
    .line 739
    const/4 v1, 0x3

    .line 740
    aput-object v15, v10, v1

    .line 741
    .line 742
    const/4 v1, 0x4

    .line 743
    aput-object v6, v10, v1

    .line 744
    .line 745
    invoke-direct {v12, v10}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 746
    .line 747
    .line 748
    invoke-static {v13, v2}, Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;->between(II)Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;

    .line 749
    .line 750
    .line 751
    move-result-object v1

    .line 752
    invoke-static {v0, v8}, Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;->between(II)Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    const/16 v6, 0x7f

    .line 757
    .line 758
    invoke-static {v6, v5}, Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;->between(II)Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;

    .line 759
    .line 760
    .line 761
    move-result-object v5

    .line 762
    const/16 v6, 0x86

    .line 763
    .line 764
    const/16 v8, 0x9f

    .line 765
    .line 766
    invoke-static {v6, v8}, Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;->between(II)Lorg/apache/commons/lang3/text/translate/NumericEntityEscaper;

    .line 767
    .line 768
    .line 769
    move-result-object v6

    .line 770
    new-instance v8, Lorg/apache/commons/lang3/text/translate/UnicodeUnpairedSurrogateRemover;

    .line 771
    .line 772
    invoke-direct {v8}, Lorg/apache/commons/lang3/text/translate/UnicodeUnpairedSurrogateRemover;-><init>()V

    .line 773
    .line 774
    .line 775
    new-array v2, v2, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 776
    .line 777
    const/4 v9, 0x0

    .line 778
    aput-object v7, v2, v9

    .line 779
    .line 780
    aput-object v11, v2, v13

    .line 781
    .line 782
    const/4 v7, 0x2

    .line 783
    aput-object v12, v2, v7

    .line 784
    .line 785
    const/4 v7, 0x3

    .line 786
    aput-object v1, v2, v7

    .line 787
    .line 788
    const/4 v1, 0x4

    .line 789
    aput-object v0, v2, v1

    .line 790
    .line 791
    aput-object v5, v2, v3

    .line 792
    .line 793
    const/4 v0, 0x6

    .line 794
    aput-object v6, v2, v0

    .line 795
    .line 796
    const/4 v0, 0x7

    .line 797
    aput-object v8, v2, v0

    .line 798
    .line 799
    invoke-direct {v4, v2}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 800
    .line 801
    .line 802
    sput-object v4, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_XML11:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 803
    .line 804
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 805
    .line 806
    new-instance v1, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 807
    .line 808
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_ESCAPE()[[Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v2

    .line 812
    invoke-direct {v1, v2}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 813
    .line 814
    .line 815
    new-instance v2, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 816
    .line 817
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->ISO8859_1_ESCAPE()[[Ljava/lang/String;

    .line 818
    .line 819
    .line 820
    move-result-object v3

    .line 821
    invoke-direct {v2, v3}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 822
    .line 823
    .line 824
    const/4 v3, 0x2

    .line 825
    new-array v4, v3, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 826
    .line 827
    const/4 v3, 0x0

    .line 828
    aput-object v1, v4, v3

    .line 829
    .line 830
    const/4 v1, 0x1

    .line 831
    aput-object v2, v4, v1

    .line 832
    .line 833
    invoke-direct {v0, v4}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 834
    .line 835
    .line 836
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_HTML3:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 837
    .line 838
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 839
    .line 840
    new-instance v1, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 841
    .line 842
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_ESCAPE()[[Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v2

    .line 846
    invoke-direct {v1, v2}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 847
    .line 848
    .line 849
    new-instance v2, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 850
    .line 851
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->ISO8859_1_ESCAPE()[[Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v3

    .line 855
    invoke-direct {v2, v3}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 856
    .line 857
    .line 858
    new-instance v3, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 859
    .line 860
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->HTML40_EXTENDED_ESCAPE()[[Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v4

    .line 864
    invoke-direct {v3, v4}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 865
    .line 866
    .line 867
    const/4 v4, 0x3

    .line 868
    new-array v5, v4, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 869
    .line 870
    const/4 v4, 0x0

    .line 871
    aput-object v1, v5, v4

    .line 872
    .line 873
    const/4 v1, 0x1

    .line 874
    aput-object v2, v5, v1

    .line 875
    .line 876
    const/4 v1, 0x2

    .line 877
    aput-object v3, v5, v1

    .line 878
    .line 879
    invoke-direct {v0, v5}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 880
    .line 881
    .line 882
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_HTML4:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 883
    .line 884
    new-instance v0, Lorg/apache/commons/lang3/StringEscapeUtils$CsvEscaper;

    .line 885
    .line 886
    invoke-direct {v0}, Lorg/apache/commons/lang3/StringEscapeUtils$CsvEscaper;-><init>()V

    .line 887
    .line 888
    .line 889
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_CSV:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 890
    .line 891
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 892
    .line 893
    new-instance v1, Lorg/apache/commons/lang3/text/translate/OctalUnescaper;

    .line 894
    .line 895
    invoke-direct {v1}, Lorg/apache/commons/lang3/text/translate/OctalUnescaper;-><init>()V

    .line 896
    .line 897
    .line 898
    new-instance v2, Lorg/apache/commons/lang3/text/translate/UnicodeUnescaper;

    .line 899
    .line 900
    invoke-direct {v2}, Lorg/apache/commons/lang3/text/translate/UnicodeUnescaper;-><init>()V

    .line 901
    .line 902
    .line 903
    new-instance v3, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 904
    .line 905
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->JAVA_CTRL_CHARS_UNESCAPE()[[Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v4

    .line 909
    invoke-direct {v3, v4}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 910
    .line 911
    .line 912
    new-instance v4, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 913
    .line 914
    move-object/from16 v5, v23

    .line 915
    .line 916
    move-object/from16 v6, v24

    .line 917
    .line 918
    filled-new-array {v6, v5}, [Ljava/lang/String;

    .line 919
    .line 920
    .line 921
    move-result-object v6

    .line 922
    move-object/from16 v7, v21

    .line 923
    .line 924
    move-object/from16 v8, v22

    .line 925
    .line 926
    filled-new-array {v8, v7}, [Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object v7

    .line 930
    move-object/from16 v8, v18

    .line 931
    .line 932
    move-object/from16 v9, v20

    .line 933
    .line 934
    filled-new-array {v9, v8}, [Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v8

    .line 938
    filled-new-array {v5, v14}, [Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v5

    .line 942
    const/4 v9, 0x4

    .line 943
    new-array v10, v9, [[Ljava/lang/String;

    .line 944
    .line 945
    const/4 v11, 0x0

    .line 946
    aput-object v6, v10, v11

    .line 947
    .line 948
    const/4 v6, 0x1

    .line 949
    aput-object v7, v10, v6

    .line 950
    .line 951
    const/4 v7, 0x2

    .line 952
    aput-object v8, v10, v7

    .line 953
    .line 954
    const/4 v8, 0x3

    .line 955
    aput-object v5, v10, v8

    .line 956
    .line 957
    invoke-direct {v4, v10}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 958
    .line 959
    .line 960
    new-array v5, v9, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 961
    .line 962
    aput-object v1, v5, v11

    .line 963
    .line 964
    aput-object v2, v5, v6

    .line 965
    .line 966
    aput-object v3, v5, v7

    .line 967
    .line 968
    aput-object v4, v5, v8

    .line 969
    .line 970
    invoke-direct {v0, v5}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 971
    .line 972
    .line 973
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_JAVA:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 974
    .line 975
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_ECMASCRIPT:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 976
    .line 977
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_JSON:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 978
    .line 979
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 980
    .line 981
    new-instance v1, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 982
    .line 983
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_UNESCAPE()[[Ljava/lang/String;

    .line 984
    .line 985
    .line 986
    move-result-object v2

    .line 987
    invoke-direct {v1, v2}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 988
    .line 989
    .line 990
    new-instance v2, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 991
    .line 992
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->ISO8859_1_UNESCAPE()[[Ljava/lang/String;

    .line 993
    .line 994
    .line 995
    move-result-object v3

    .line 996
    invoke-direct {v2, v3}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 997
    .line 998
    .line 999
    new-instance v3, Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper;

    .line 1000
    .line 1001
    const/4 v4, 0x0

    .line 1002
    new-array v5, v4, [Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper$OPTION;

    .line 1003
    .line 1004
    invoke-direct {v3, v5}, Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper;-><init>([Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper$OPTION;)V

    .line 1005
    .line 1006
    .line 1007
    const/4 v5, 0x3

    .line 1008
    new-array v6, v5, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1009
    .line 1010
    aput-object v1, v6, v4

    .line 1011
    .line 1012
    const/4 v1, 0x1

    .line 1013
    aput-object v2, v6, v1

    .line 1014
    .line 1015
    const/4 v1, 0x2

    .line 1016
    aput-object v3, v6, v1

    .line 1017
    .line 1018
    invoke-direct {v0, v6}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 1019
    .line 1020
    .line 1021
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_HTML3:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1022
    .line 1023
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 1024
    .line 1025
    new-instance v1, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 1026
    .line 1027
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_UNESCAPE()[[Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v2

    .line 1031
    invoke-direct {v1, v2}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 1032
    .line 1033
    .line 1034
    new-instance v2, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 1035
    .line 1036
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->ISO8859_1_UNESCAPE()[[Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v3

    .line 1040
    invoke-direct {v2, v3}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 1041
    .line 1042
    .line 1043
    new-instance v3, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 1044
    .line 1045
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->HTML40_EXTENDED_UNESCAPE()[[Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v4

    .line 1049
    invoke-direct {v3, v4}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 1050
    .line 1051
    .line 1052
    new-instance v4, Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper;

    .line 1053
    .line 1054
    const/4 v5, 0x0

    .line 1055
    new-array v6, v5, [Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper$OPTION;

    .line 1056
    .line 1057
    invoke-direct {v4, v6}, Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper;-><init>([Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper$OPTION;)V

    .line 1058
    .line 1059
    .line 1060
    const/4 v6, 0x4

    .line 1061
    new-array v6, v6, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1062
    .line 1063
    aput-object v1, v6, v5

    .line 1064
    .line 1065
    const/4 v1, 0x1

    .line 1066
    aput-object v2, v6, v1

    .line 1067
    .line 1068
    const/4 v1, 0x2

    .line 1069
    aput-object v3, v6, v1

    .line 1070
    .line 1071
    const/4 v1, 0x3

    .line 1072
    aput-object v4, v6, v1

    .line 1073
    .line 1074
    invoke-direct {v0, v6}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 1075
    .line 1076
    .line 1077
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_HTML4:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1078
    .line 1079
    new-instance v0, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;

    .line 1080
    .line 1081
    new-instance v1, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 1082
    .line 1083
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->BASIC_UNESCAPE()[[Ljava/lang/String;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v2

    .line 1087
    invoke-direct {v1, v2}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 1088
    .line 1089
    .line 1090
    new-instance v2, Lorg/apache/commons/lang3/text/translate/LookupTranslator;

    .line 1091
    .line 1092
    invoke-static {}, Lorg/apache/commons/lang3/text/translate/EntityArrays;->APOS_UNESCAPE()[[Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v3

    .line 1096
    invoke-direct {v2, v3}, Lorg/apache/commons/lang3/text/translate/LookupTranslator;-><init>([[Ljava/lang/CharSequence;)V

    .line 1097
    .line 1098
    .line 1099
    new-instance v3, Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper;

    .line 1100
    .line 1101
    const/4 v4, 0x0

    .line 1102
    new-array v5, v4, [Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper$OPTION;

    .line 1103
    .line 1104
    invoke-direct {v3, v5}, Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper;-><init>([Lorg/apache/commons/lang3/text/translate/NumericEntityUnescaper$OPTION;)V

    .line 1105
    .line 1106
    .line 1107
    const/4 v5, 0x3

    .line 1108
    new-array v5, v5, [Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1109
    .line 1110
    aput-object v1, v5, v4

    .line 1111
    .line 1112
    const/4 v1, 0x1

    .line 1113
    aput-object v2, v5, v1

    .line 1114
    .line 1115
    const/4 v1, 0x2

    .line 1116
    aput-object v3, v5, v1

    .line 1117
    .line 1118
    invoke-direct {v0, v5}, Lorg/apache/commons/lang3/text/translate/AggregateTranslator;-><init>([Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;)V

    .line 1119
    .line 1120
    .line 1121
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_XML:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1122
    .line 1123
    new-instance v0, Lorg/apache/commons/lang3/StringEscapeUtils$CsvUnescaper;

    .line 1124
    .line 1125
    invoke-direct {v0}, Lorg/apache/commons/lang3/StringEscapeUtils$CsvUnescaper;-><init>()V

    .line 1126
    .line 1127
    .line 1128
    sput-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_CSV:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 1129
    .line 1130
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

.method public static final escapeCsv(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_CSV:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final escapeEcmaScript(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_ECMASCRIPT:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final escapeHtml3(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_HTML3:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final escapeHtml4(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_HTML4:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final escapeJava(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_JAVA:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final escapeJson(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_JSON:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final escapeXml(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_XML:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static escapeXml10(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_XML10:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static escapeXml11(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->ESCAPE_XML11:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeCsv(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_CSV:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeEcmaScript(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_ECMASCRIPT:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeHtml3(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_HTML3:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeHtml4(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_HTML4:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeJava(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_JAVA:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeJson(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_JSON:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final unescapeXml(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/commons/lang3/StringEscapeUtils;->UNESCAPE_XML:Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lorg/apache/commons/lang3/text/translate/CharSequenceTranslator;->translate(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
