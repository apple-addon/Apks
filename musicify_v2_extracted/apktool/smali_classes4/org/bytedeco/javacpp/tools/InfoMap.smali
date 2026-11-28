.class public Lorg/bytedeco/javacpp/tools/InfoMap;
.super Ljava/util/HashMap;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Lorg/bytedeco/javacpp/tools/Info;",
        ">;>;"
    }
.end annotation


# static fields
.field static final defaults:Lorg/bytedeco/javacpp/tools/InfoMap;


# instance fields
.field parent:Lorg/bytedeco/javacpp/tools/InfoMap;


# direct methods
.method static constructor <clinit>()V
    .locals 24

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;-><init>(Lorg/bytedeco/javacpp/tools/InfoMap;)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 8
    .line 9
    const-string v2, "basic/containers"

    .line 10
    .line 11
    filled-new-array {v2}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v21, "std::function"

    .line 19
    .line 20
    const-string v22, "std::basic_string"

    .line 21
    .line 22
    const-string v3, "std::array"

    .line 23
    .line 24
    const-string v4, "std::bitset"

    .line 25
    .line 26
    const-string v5, "std::deque"

    .line 27
    .line 28
    const-string v6, "std::list"

    .line 29
    .line 30
    const-string v7, "std::map"

    .line 31
    .line 32
    const-string v8, "std::queue"

    .line 33
    .line 34
    const-string v9, "std::set"

    .line 35
    .line 36
    const-string v10, "std::stack"

    .line 37
    .line 38
    const-string v11, "std::vector"

    .line 39
    .line 40
    const-string v12, "std::valarray"

    .line 41
    .line 42
    const-string v13, "std::pair"

    .line 43
    .line 44
    const-string v14, "std::tuple"

    .line 45
    .line 46
    const-string v15, "std::forward_list"

    .line 47
    .line 48
    const-string v16, "std::priority_queue"

    .line 49
    .line 50
    const-string v17, "std::unordered_map"

    .line 51
    .line 52
    const-string v18, "std::unordered_set"

    .line 53
    .line 54
    const-string v19, "std::optional"

    .line 55
    .line 56
    const-string v20, "std::variant"

    .line 57
    .line 58
    filled-new-array/range {v3 .. v22}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 71
    .line 72
    const-string v2, "basic/types"

    .line 73
    .line 74
    filled-new-array {v2}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v19, "complex"

    .line 82
    .line 83
    const-string v20, "imaginary"

    .line 84
    .line 85
    const-string v3, "signed"

    .line 86
    .line 87
    const-string v4, "unsigned"

    .line 88
    .line 89
    const-string v5, "char"

    .line 90
    .line 91
    const-string v6, "short"

    .line 92
    .line 93
    const-string v7, "int"

    .line 94
    .line 95
    const-string v8, "long"

    .line 96
    .line 97
    const-string v9, "bool"

    .line 98
    .line 99
    const-string v10, "float"

    .line 100
    .line 101
    const-string v11, "double"

    .line 102
    .line 103
    const-string v12, "__int8"

    .line 104
    .line 105
    const-string v13, "__int16"

    .line 106
    .line 107
    const-string v14, "__int32"

    .line 108
    .line 109
    const-string v15, "__int64"

    .line 110
    .line 111
    const-string v16, "_Bool"

    .line 112
    .line 113
    const-string v17, "_Complex"

    .line 114
    .line 115
    const-string v18, "_Imaginary"

    .line 116
    .line 117
    filled-new-array/range {v3 .. v20}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 130
    .line 131
    const-string v2, "noexcept"

    .line 132
    .line 133
    filled-new-array {v2}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string v2, "@NoException(true)"

    .line 141
    .line 142
    filled-new-array {v2}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 155
    .line 156
    const-string v2, "__COUNTER__"

    .line 157
    .line 158
    filled-new-array {v2}, [Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    const-string v2, "#define __COUNTER__ 0"

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->cppText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 176
    .line 177
    const-string v2, "__declspec"

    .line 178
    .line 179
    const-string v3, "static_assert"

    .line 180
    .line 181
    const-string v4, " __attribute__"

    .line 182
    .line 183
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    const/4 v2, 0x0

    .line 191
    new-array v2, v2, [Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 206
    .line 207
    const-string v2, "void"

    .line 208
    .line 209
    filled-new-array {v2}, [Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-direct {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    filled-new-array {v2}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    const-string v2, "Pointer"

    .line 225
    .line 226
    filled-new-array {v2}, [Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 239
    .line 240
    const-string v3, "std::nullptr_t"

    .line 241
    .line 242
    filled-new-array {v3}, [Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-direct {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    filled-new-array {v2}, [Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    const-string v3, "PointerPointer"

    .line 258
    .line 259
    filled-new-array {v3}, [Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 272
    .line 273
    const-string v14, "std::ostringstream"

    .line 274
    .line 275
    const-string v15, "std::stringstream"

    .line 276
    .line 277
    const-string v3, "FILE"

    .line 278
    .line 279
    const-string v4, "time_t"

    .line 280
    .line 281
    const-string v5, "va_list"

    .line 282
    .line 283
    const-string v6, "std::exception"

    .line 284
    .line 285
    const-string v7, "std::istream"

    .line 286
    .line 287
    const-string v8, "std::ostream"

    .line 288
    .line 289
    const-string v9, "std::iostream"

    .line 290
    .line 291
    const-string v10, "std::ifstream"

    .line 292
    .line 293
    const-string v11, "std::ofstream"

    .line 294
    .line 295
    const-string v12, "std::fstream"

    .line 296
    .line 297
    const-string v13, "std::istringstream"

    .line 298
    .line 299
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    invoke-direct {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    filled-new-array {v2}, [Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 323
    .line 324
    const-string v3, "jbyte"

    .line 325
    .line 326
    const-string v4, "signed char"

    .line 327
    .line 328
    const-string v5, "std::int8_t"

    .line 329
    .line 330
    const-string v6, "int8_t"

    .line 331
    .line 332
    const-string v7, "__int8"

    .line 333
    .line 334
    filled-new-array {v5, v6, v7, v3, v4}, [Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-direct {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    const-string v3, "byte"

    .line 342
    .line 343
    filled-new-array {v3}, [Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    const-string v4, "BytePointer"

    .line 352
    .line 353
    const-string v5, "ByteBuffer"

    .line 354
    .line 355
    const-string v6, "byte[]"

    .line 356
    .line 357
    filled-new-array {v4, v5, v6}, [Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 370
    .line 371
    const-string v7, "unsigned char"

    .line 372
    .line 373
    const-string v8, "std::uint8_t"

    .line 374
    .line 375
    const-string v9, "uint8_t"

    .line 376
    .line 377
    const-string v10, "unsigned __int8"

    .line 378
    .line 379
    const-string v11, "char"

    .line 380
    .line 381
    filled-new-array {v8, v9, v10, v11, v7}, [Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v7

    .line 385
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    filled-new-array {v3}, [Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v7

    .line 396
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    filled-new-array {v4, v5, v6}, [Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v5

    .line 404
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 413
    .line 414
    const-string v18, "short int"

    .line 415
    .line 416
    const-string v19, "signed short int"

    .line 417
    .line 418
    const-string v12, "std::int16_t"

    .line 419
    .line 420
    const-string v13, "int16_t"

    .line 421
    .line 422
    const-string v14, "__int16"

    .line 423
    .line 424
    const-string v15, "jshort"

    .line 425
    .line 426
    const-string v16, "short"

    .line 427
    .line 428
    const-string v17, "signed short"

    .line 429
    .line 430
    filled-new-array/range {v12 .. v19}, [Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    const-string v5, "short"

    .line 438
    .line 439
    filled-new-array {v5}, [Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v6

    .line 443
    invoke-virtual {v1, v6}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    const-string v6, "ShortPointer"

    .line 448
    .line 449
    const-string v7, "ShortBuffer"

    .line 450
    .line 451
    const-string v8, "short[]"

    .line 452
    .line 453
    filled-new-array {v6, v7, v8}, [Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v9

    .line 457
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 466
    .line 467
    const-string v9, "unsigned short"

    .line 468
    .line 469
    const-string v10, "unsigned short int"

    .line 470
    .line 471
    const-string v12, "std::uint16_t"

    .line 472
    .line 473
    const-string v13, "uint16_t"

    .line 474
    .line 475
    const-string v14, "unsigned __int16"

    .line 476
    .line 477
    filled-new-array {v12, v13, v14, v9, v10}, [Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v9

    .line 481
    invoke-direct {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    filled-new-array {v5}, [Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v5

    .line 492
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    filled-new-array {v6, v7, v8}, [Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v5

    .line 500
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 509
    .line 510
    const-string v17, "signed int"

    .line 511
    .line 512
    const-string v18, "signed"

    .line 513
    .line 514
    const-string v12, "std::int32_t"

    .line 515
    .line 516
    const-string v13, "int32_t"

    .line 517
    .line 518
    const-string v14, "__int32"

    .line 519
    .line 520
    const-string v15, "jint"

    .line 521
    .line 522
    const-string v16, "int"

    .line 523
    .line 524
    filled-new-array/range {v12 .. v18}, [Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v5

    .line 528
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    const-string v5, "int"

    .line 532
    .line 533
    filled-new-array {v5}, [Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v6

    .line 537
    invoke-virtual {v1, v6}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    const-string v6, "IntPointer"

    .line 542
    .line 543
    const-string v7, "IntBuffer"

    .line 544
    .line 545
    const-string v8, "int[]"

    .line 546
    .line 547
    filled-new-array {v6, v7, v8}, [Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v9

    .line 551
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 560
    .line 561
    const-string v9, "unsigned int"

    .line 562
    .line 563
    const-string v10, "unsigned"

    .line 564
    .line 565
    const-string v12, "std::uint32_t"

    .line 566
    .line 567
    const-string v13, "uint32_t"

    .line 568
    .line 569
    const-string v14, "unsigned __int32"

    .line 570
    .line 571
    filled-new-array {v12, v13, v14, v9, v10}, [Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v9

    .line 575
    invoke-direct {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 579
    .line 580
    .line 581
    move-result-object v1

    .line 582
    filled-new-array {v5}, [Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v9

    .line 586
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    filled-new-array {v6, v7, v8}, [Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v7

    .line 594
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 603
    .line 604
    const-string v7, "long long int"

    .line 605
    .line 606
    const-string v9, "signed long long int"

    .line 607
    .line 608
    const-string v10, "jlong"

    .line 609
    .line 610
    const-string v12, "long long"

    .line 611
    .line 612
    const-string v13, "signed long long"

    .line 613
    .line 614
    filled-new-array {v10, v12, v13, v7, v9}, [Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v7

    .line 618
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    const-string v7, "long"

    .line 622
    .line 623
    filled-new-array {v7}, [Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v9

    .line 627
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 628
    .line 629
    .line 630
    move-result-object v1

    .line 631
    const-string v9, "LongPointer"

    .line 632
    .line 633
    const-string v10, "LongBuffer"

    .line 634
    .line 635
    const-string v12, "long[]"

    .line 636
    .line 637
    filled-new-array {v9, v10, v12}, [Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v13

    .line 641
    invoke-virtual {v1, v13}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 642
    .line 643
    .line 644
    move-result-object v1

    .line 645
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 646
    .line 647
    .line 648
    move-result-object v0

    .line 649
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 650
    .line 651
    const-string v19, "unsigned long long"

    .line 652
    .line 653
    const-string v20, "unsigned long long int"

    .line 654
    .line 655
    const-string v13, "std::int64_t"

    .line 656
    .line 657
    const-string v14, "int64_t"

    .line 658
    .line 659
    const-string v15, "__int64"

    .line 660
    .line 661
    const-string v16, "std::uint64_t"

    .line 662
    .line 663
    const-string v17, "uint64_t"

    .line 664
    .line 665
    const-string v18, "unsigned __int64"

    .line 666
    .line 667
    filled-new-array/range {v13 .. v20}, [Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v13

    .line 671
    invoke-direct {v1, v13}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 675
    .line 676
    .line 677
    move-result-object v1

    .line 678
    filled-new-array {v7}, [Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v13

    .line 682
    invoke-virtual {v1, v13}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 683
    .line 684
    .line 685
    move-result-object v1

    .line 686
    filled-new-array {v9, v10, v12}, [Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v9

    .line 690
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 695
    .line 696
    .line 697
    move-result-object v0

    .line 698
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 699
    .line 700
    const-string v9, "long int"

    .line 701
    .line 702
    const-string v10, "signed long int"

    .line 703
    .line 704
    const-string v12, "signed long"

    .line 705
    .line 706
    filled-new-array {v7, v12, v9, v10}, [Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v9

    .line 710
    invoke-direct {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    filled-new-array {v7}, [Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v9

    .line 717
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 718
    .line 719
    .line 720
    move-result-object v1

    .line 721
    const-string v9, "CLongPointer"

    .line 722
    .line 723
    filled-new-array {v9}, [Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v9

    .line 727
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 728
    .line 729
    .line 730
    move-result-object v1

    .line 731
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 732
    .line 733
    .line 734
    move-result-object v0

    .line 735
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 736
    .line 737
    const-string v9, "unsigned long"

    .line 738
    .line 739
    const-string v10, "unsigned long int"

    .line 740
    .line 741
    filled-new-array {v9, v10}, [Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v9

    .line 745
    invoke-direct {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 749
    .line 750
    .line 751
    move-result-object v1

    .line 752
    filled-new-array {v7}, [Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v9

    .line 756
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 757
    .line 758
    .line 759
    move-result-object v1

    .line 760
    const-string v9, "CLongPointer"

    .line 761
    .line 762
    filled-new-array {v9}, [Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v9

    .line 766
    invoke-virtual {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 771
    .line 772
    .line 773
    move-result-object v0

    .line 774
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 775
    .line 776
    const-string v22, "uintptr_t"

    .line 777
    .line 778
    const-string v23, "off_t"

    .line 779
    .line 780
    const-string v12, "std::size_t"

    .line 781
    .line 782
    const-string v13, "std::ssize_t"

    .line 783
    .line 784
    const-string v14, "std::ptrdiff_t"

    .line 785
    .line 786
    const-string v15, "std::intptr_t"

    .line 787
    .line 788
    const-string v16, "std::uintptr_t"

    .line 789
    .line 790
    const-string v17, "std::off_t"

    .line 791
    .line 792
    const-string v18, "size_t"

    .line 793
    .line 794
    const-string v19, "ssize_t"

    .line 795
    .line 796
    const-string v20, "ptrdiff_t"

    .line 797
    .line 798
    const-string v21, "intptr_t"

    .line 799
    .line 800
    filled-new-array/range {v12 .. v23}, [Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    move-result-object v9

    .line 804
    invoke-direct {v1, v9}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 808
    .line 809
    .line 810
    move-result-object v1

    .line 811
    filled-new-array {v7}, [Ljava/lang/String;

    .line 812
    .line 813
    .line 814
    move-result-object v7

    .line 815
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 816
    .line 817
    .line 818
    move-result-object v1

    .line 819
    const-string v7, "SizeTPointer"

    .line 820
    .line 821
    filled-new-array {v7}, [Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v7

    .line 825
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 826
    .line 827
    .line 828
    move-result-object v1

    .line 829
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 830
    .line 831
    .line 832
    move-result-object v0

    .line 833
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 834
    .line 835
    const-string v7, "float"

    .line 836
    .line 837
    const-string v9, "jfloat"

    .line 838
    .line 839
    filled-new-array {v7, v9}, [Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v7

    .line 843
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    const-string v7, "float"

    .line 847
    .line 848
    filled-new-array {v7}, [Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    move-result-object v7

    .line 852
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 853
    .line 854
    .line 855
    move-result-object v1

    .line 856
    const-string v7, "FloatBuffer"

    .line 857
    .line 858
    const-string v9, "float[]"

    .line 859
    .line 860
    const-string v10, "FloatPointer"

    .line 861
    .line 862
    filled-new-array {v10, v7, v9}, [Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v7

    .line 866
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 867
    .line 868
    .line 869
    move-result-object v1

    .line 870
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 871
    .line 872
    .line 873
    move-result-object v0

    .line 874
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 875
    .line 876
    const-string v7, "jdouble"

    .line 877
    .line 878
    const-string v9, "double"

    .line 879
    .line 880
    filled-new-array {v9, v7}, [Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v7

    .line 884
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 885
    .line 886
    .line 887
    filled-new-array {v9}, [Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object v7

    .line 891
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 892
    .line 893
    .line 894
    move-result-object v1

    .line 895
    const-string v7, "DoubleBuffer"

    .line 896
    .line 897
    const-string v10, "double[]"

    .line 898
    .line 899
    const-string v12, "DoublePointer"

    .line 900
    .line 901
    filled-new-array {v12, v7, v10}, [Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v7

    .line 905
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 906
    .line 907
    .line 908
    move-result-object v1

    .line 909
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 910
    .line 911
    .line 912
    move-result-object v0

    .line 913
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 914
    .line 915
    const-string v7, "long double"

    .line 916
    .line 917
    filled-new-array {v7}, [Ljava/lang/String;

    .line 918
    .line 919
    .line 920
    move-result-object v7

    .line 921
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 922
    .line 923
    .line 924
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 925
    .line 926
    .line 927
    move-result-object v1

    .line 928
    filled-new-array {v9}, [Ljava/lang/String;

    .line 929
    .line 930
    .line 931
    move-result-object v7

    .line 932
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 933
    .line 934
    .line 935
    move-result-object v1

    .line 936
    filled-new-array {v2}, [Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 941
    .line 942
    .line 943
    move-result-object v1

    .line 944
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 945
    .line 946
    .line 947
    move-result-object v0

    .line 948
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 949
    .line 950
    const-string v2, "float complex"

    .line 951
    .line 952
    const-string v7, "float imaginary"

    .line 953
    .line 954
    const-string v9, "std::complex<float>"

    .line 955
    .line 956
    const-string v10, "float _Complex"

    .line 957
    .line 958
    const-string v12, "float _Imaginary"

    .line 959
    .line 960
    filled-new-array {v9, v10, v12, v2, v7}, [Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    move-result-object v2

    .line 964
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 968
    .line 969
    .line 970
    move-result-object v1

    .line 971
    const-string v2, "FloatBuffer"

    .line 972
    .line 973
    const-string v7, "float[]"

    .line 974
    .line 975
    const-string v9, "FloatPointer"

    .line 976
    .line 977
    filled-new-array {v9, v2, v7}, [Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v2

    .line 981
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 982
    .line 983
    .line 984
    move-result-object v1

    .line 985
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 986
    .line 987
    .line 988
    move-result-object v0

    .line 989
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 990
    .line 991
    const-string v2, "double complex"

    .line 992
    .line 993
    const-string v7, "double imaginary"

    .line 994
    .line 995
    const-string v9, "std::complex<double>"

    .line 996
    .line 997
    const-string v10, "double _Complex"

    .line 998
    .line 999
    const-string v12, "double _Imaginary"

    .line 1000
    .line 1001
    filled-new-array {v9, v10, v12, v2, v7}, [Ljava/lang/String;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v2

    .line 1005
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v1

    .line 1012
    const-string v2, "DoubleBuffer"

    .line 1013
    .line 1014
    const-string v7, "double[]"

    .line 1015
    .line 1016
    const-string v9, "DoublePointer"

    .line 1017
    .line 1018
    filled-new-array {v9, v2, v7}, [Ljava/lang/String;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v2

    .line 1022
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v0

    .line 1030
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1031
    .line 1032
    const-string v2, "jboolean"

    .line 1033
    .line 1034
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v2

    .line 1038
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1039
    .line 1040
    .line 1041
    const-string v2, "boolean"

    .line 1042
    .line 1043
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v7

    .line 1047
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v1

    .line 1051
    const-string v7, "BooleanPointer"

    .line 1052
    .line 1053
    const-string v9, "boolean[]"

    .line 1054
    .line 1055
    filled-new-array {v7, v9}, [Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v7

    .line 1059
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v1

    .line 1063
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v0

    .line 1067
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1068
    .line 1069
    const-string v7, "_Bool"

    .line 1070
    .line 1071
    const-string v9, "bool"

    .line 1072
    .line 1073
    filled-new-array {v7, v9}, [Ljava/lang/String;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v7

    .line 1077
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v1

    .line 1084
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v7

    .line 1088
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v1

    .line 1092
    const-string v7, "BoolPointer"

    .line 1093
    .line 1094
    const-string v9, "boolean[]"

    .line 1095
    .line 1096
    filled-new-array {v7, v9}, [Ljava/lang/String;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v7

    .line 1100
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v1

    .line 1104
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v0

    .line 1108
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1109
    .line 1110
    const-string v7, "jchar"

    .line 1111
    .line 1112
    filled-new-array {v7}, [Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v7

    .line 1116
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1117
    .line 1118
    .line 1119
    filled-new-array {v11}, [Ljava/lang/String;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v7

    .line 1123
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v1

    .line 1127
    const-string v7, "char[]"

    .line 1128
    .line 1129
    const-string v9, "CharPointer"

    .line 1130
    .line 1131
    filled-new-array {v9, v7}, [Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v7

    .line 1135
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v1

    .line 1139
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v0

    .line 1143
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1144
    .line 1145
    const-string v7, "std::char16_t"

    .line 1146
    .line 1147
    const-string v10, "char16_t"

    .line 1148
    .line 1149
    filled-new-array {v7, v10}, [Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v7

    .line 1153
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1154
    .line 1155
    .line 1156
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v1

    .line 1160
    filled-new-array {v11}, [Ljava/lang/String;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v7

    .line 1164
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v1

    .line 1168
    const-string v7, "char[]"

    .line 1169
    .line 1170
    filled-new-array {v9, v7}, [Ljava/lang/String;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v7

    .line 1174
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v1

    .line 1178
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v0

    .line 1182
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1183
    .line 1184
    const-string v7, "std::char32_t"

    .line 1185
    .line 1186
    const-string v10, "char32_t"

    .line 1187
    .line 1188
    filled-new-array {v7, v10}, [Ljava/lang/String;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v7

    .line 1192
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1193
    .line 1194
    .line 1195
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v1

    .line 1199
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v7

    .line 1203
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v1

    .line 1207
    filled-new-array {v6, v8}, [Ljava/lang/String;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v7

    .line 1211
    invoke-virtual {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v1

    .line 1215
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v0

    .line 1219
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1220
    .line 1221
    const-string v7, "wchar_t"

    .line 1222
    .line 1223
    const-string v8, "WCHAR"

    .line 1224
    .line 1225
    const-string v10, "std::wchar_t"

    .line 1226
    .line 1227
    filled-new-array {v10, v7, v8}, [Ljava/lang/String;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v7

    .line 1231
    invoke-direct {v1, v7}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1232
    .line 1233
    .line 1234
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->cast()Lorg/bytedeco/javacpp/tools/Info;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v1

    .line 1238
    filled-new-array {v11, v5}, [Ljava/lang/String;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v5

    .line 1242
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v1

    .line 1246
    filled-new-array {v9, v6}, [Ljava/lang/String;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v5

    .line 1250
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v1

    .line 1254
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v0

    .line 1258
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1259
    .line 1260
    const-string v5, "const char"

    .line 1261
    .line 1262
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v5

    .line 1266
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1267
    .line 1268
    .line 1269
    const-string v5, "@Cast(\"const char\") byte"

    .line 1270
    .line 1271
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v5

    .line 1275
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v1

    .line 1279
    const-string v5, "@Cast(\"const char*\") BytePointer"

    .line 1280
    .line 1281
    const-string v7, "String"

    .line 1282
    .line 1283
    filled-new-array {v5, v7}, [Ljava/lang/String;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v5

    .line 1287
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v1

    .line 1291
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v0

    .line 1295
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1296
    .line 1297
    const-string v5, "boost::optional"

    .line 1298
    .line 1299
    const-string v7, "std::optional"

    .line 1300
    .line 1301
    filled-new-array {v5, v7}, [Ljava/lang/String;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v5

    .line 1305
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1306
    .line 1307
    .line 1308
    const-string v5, "@Optional"

    .line 1309
    .line 1310
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v5

    .line 1314
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v1

    .line 1318
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v0

    .line 1322
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1323
    .line 1324
    const-string v5, "boost::shared_ptr"

    .line 1325
    .line 1326
    const-string v7, "std::shared_ptr"

    .line 1327
    .line 1328
    filled-new-array {v5, v7}, [Ljava/lang/String;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v5

    .line 1332
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1333
    .line 1334
    .line 1335
    const-string v5, "@SharedPtr"

    .line 1336
    .line 1337
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v5

    .line 1341
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v1

    .line 1345
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v0

    .line 1349
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1350
    .line 1351
    const-string v5, "boost::movelib::unique_ptr"

    .line 1352
    .line 1353
    const-string v7, "std::unique_ptr"

    .line 1354
    .line 1355
    filled-new-array {v5, v7}, [Ljava/lang/String;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v5

    .line 1359
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1360
    .line 1361
    .line 1362
    const-string v5, "@UniquePtr"

    .line 1363
    .line 1364
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v5

    .line 1368
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v1

    .line 1372
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v0

    .line 1376
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1377
    .line 1378
    const-string v5, "std::string"

    .line 1379
    .line 1380
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v5

    .line 1384
    invoke-direct {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1385
    .line 1386
    .line 1387
    const-string v5, "@StdString"

    .line 1388
    .line 1389
    filled-new-array {v5}, [Ljava/lang/String;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v5

    .line 1393
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v1

    .line 1397
    const-string v5, "String"

    .line 1398
    .line 1399
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v5

    .line 1403
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v1

    .line 1407
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v4

    .line 1411
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v1

    .line 1415
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v0

    .line 1419
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1420
    .line 1421
    const-string v4, "std::u16string"

    .line 1422
    .line 1423
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v4

    .line 1427
    invoke-direct {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1428
    .line 1429
    .line 1430
    const-string v4, "@StdString(\"char16_t\")"

    .line 1431
    .line 1432
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v4

    .line 1436
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v1

    .line 1440
    filled-new-array {v9}, [Ljava/lang/String;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v4

    .line 1444
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v1

    .line 1448
    filled-new-array {v9}, [Ljava/lang/String;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v4

    .line 1452
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v1

    .line 1456
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v0

    .line 1460
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1461
    .line 1462
    const-string v4, "std::u32string"

    .line 1463
    .line 1464
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1465
    .line 1466
    .line 1467
    move-result-object v4

    .line 1468
    invoke-direct {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1469
    .line 1470
    .line 1471
    const-string v4, "@StdString(\"char32_t\")"

    .line 1472
    .line 1473
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v4

    .line 1477
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1478
    .line 1479
    .line 1480
    move-result-object v1

    .line 1481
    filled-new-array {v6}, [Ljava/lang/String;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v4

    .line 1485
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1486
    .line 1487
    .line 1488
    move-result-object v1

    .line 1489
    filled-new-array {v6}, [Ljava/lang/String;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v4

    .line 1493
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v1

    .line 1497
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v0

    .line 1501
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1502
    .line 1503
    const-string v4, "std::wstring"

    .line 1504
    .line 1505
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v4

    .line 1509
    invoke-direct {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1510
    .line 1511
    .line 1512
    const-string v4, "@StdWString"

    .line 1513
    .line 1514
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1515
    .line 1516
    .line 1517
    move-result-object v4

    .line 1518
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v1

    .line 1522
    filled-new-array {v9, v6}, [Ljava/lang/String;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v4

    .line 1526
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v1

    .line 1530
    filled-new-array {v9, v6}, [Ljava/lang/String;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v4

    .line 1534
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v1

    .line 1538
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v0

    .line 1542
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1543
    .line 1544
    const-string v4, "std::vector"

    .line 1545
    .line 1546
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1547
    .line 1548
    .line 1549
    move-result-object v4

    .line 1550
    invoke-direct {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1551
    .line 1552
    .line 1553
    const-string v4, "@StdVector"

    .line 1554
    .line 1555
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v4

    .line 1559
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v1

    .line 1563
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v0

    .line 1567
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1568
    .line 1569
    const-string v4, "abstract"

    .line 1570
    .line 1571
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1572
    .line 1573
    .line 1574
    move-result-object v4

    .line 1575
    invoke-direct {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1576
    .line 1577
    .line 1578
    const-string v4, "_abstract"

    .line 1579
    .line 1580
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v4

    .line 1584
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v1

    .line 1588
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v0

    .line 1592
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1593
    .line 1594
    const-string v4, "assert"

    .line 1595
    .line 1596
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v4

    .line 1600
    invoke-direct {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1601
    .line 1602
    .line 1603
    const-string v4, "_assert"

    .line 1604
    .line 1605
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v4

    .line 1609
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v1

    .line 1613
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1614
    .line 1615
    .line 1616
    move-result-object v0

    .line 1617
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1618
    .line 1619
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v2

    .line 1623
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1624
    .line 1625
    .line 1626
    const-string v2, "_boolean"

    .line 1627
    .line 1628
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1629
    .line 1630
    .line 1631
    move-result-object v2

    .line 1632
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v1

    .line 1636
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v0

    .line 1640
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1641
    .line 1642
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1643
    .line 1644
    .line 1645
    move-result-object v2

    .line 1646
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1647
    .line 1648
    .line 1649
    const-string v2, "_byte"

    .line 1650
    .line 1651
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v2

    .line 1655
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1656
    .line 1657
    .line 1658
    move-result-object v1

    .line 1659
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v0

    .line 1663
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1664
    .line 1665
    const-string v2, "extends"

    .line 1666
    .line 1667
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v2

    .line 1671
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1672
    .line 1673
    .line 1674
    const-string v2, "_extends"

    .line 1675
    .line 1676
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v2

    .line 1680
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v1

    .line 1684
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v0

    .line 1688
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1689
    .line 1690
    const-string v2, "final"

    .line 1691
    .line 1692
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1693
    .line 1694
    .line 1695
    move-result-object v2

    .line 1696
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1697
    .line 1698
    .line 1699
    const-string v2, "_final"

    .line 1700
    .line 1701
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v2

    .line 1705
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v1

    .line 1709
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v0

    .line 1713
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1714
    .line 1715
    const-string v2, "finally"

    .line 1716
    .line 1717
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1718
    .line 1719
    .line 1720
    move-result-object v2

    .line 1721
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1722
    .line 1723
    .line 1724
    const-string v2, "_finally"

    .line 1725
    .line 1726
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1727
    .line 1728
    .line 1729
    move-result-object v2

    .line 1730
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v1

    .line 1734
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1735
    .line 1736
    .line 1737
    move-result-object v0

    .line 1738
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1739
    .line 1740
    const-string v2, "implements"

    .line 1741
    .line 1742
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v2

    .line 1746
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1747
    .line 1748
    .line 1749
    const-string v2, "_implements"

    .line 1750
    .line 1751
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1752
    .line 1753
    .line 1754
    move-result-object v2

    .line 1755
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v1

    .line 1759
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1760
    .line 1761
    .line 1762
    move-result-object v0

    .line 1763
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1764
    .line 1765
    const-string v2, "import"

    .line 1766
    .line 1767
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v2

    .line 1771
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1772
    .line 1773
    .line 1774
    const-string v2, "_import"

    .line 1775
    .line 1776
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v2

    .line 1780
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1781
    .line 1782
    .line 1783
    move-result-object v1

    .line 1784
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1785
    .line 1786
    .line 1787
    move-result-object v0

    .line 1788
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1789
    .line 1790
    const-string v2, "instanceof"

    .line 1791
    .line 1792
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v2

    .line 1796
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1797
    .line 1798
    .line 1799
    const-string v2, "_instanceof"

    .line 1800
    .line 1801
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1802
    .line 1803
    .line 1804
    move-result-object v2

    .line 1805
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1806
    .line 1807
    .line 1808
    move-result-object v1

    .line 1809
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v0

    .line 1813
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1814
    .line 1815
    const-string v2, "interface"

    .line 1816
    .line 1817
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1818
    .line 1819
    .line 1820
    move-result-object v2

    .line 1821
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1822
    .line 1823
    .line 1824
    const-string v2, "_interface"

    .line 1825
    .line 1826
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1827
    .line 1828
    .line 1829
    move-result-object v2

    .line 1830
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1831
    .line 1832
    .line 1833
    move-result-object v1

    .line 1834
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v0

    .line 1838
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1839
    .line 1840
    const-string v2, "native"

    .line 1841
    .line 1842
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1843
    .line 1844
    .line 1845
    move-result-object v2

    .line 1846
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1847
    .line 1848
    .line 1849
    const-string v2, "_native"

    .line 1850
    .line 1851
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1852
    .line 1853
    .line 1854
    move-result-object v2

    .line 1855
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1856
    .line 1857
    .line 1858
    move-result-object v1

    .line 1859
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v0

    .line 1863
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1864
    .line 1865
    const-string v2, "null"

    .line 1866
    .line 1867
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1868
    .line 1869
    .line 1870
    move-result-object v2

    .line 1871
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1872
    .line 1873
    .line 1874
    const-string v2, "_null"

    .line 1875
    .line 1876
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v2

    .line 1880
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1881
    .line 1882
    .line 1883
    move-result-object v1

    .line 1884
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1885
    .line 1886
    .line 1887
    move-result-object v0

    .line 1888
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1889
    .line 1890
    const-string v2, "package"

    .line 1891
    .line 1892
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1893
    .line 1894
    .line 1895
    move-result-object v2

    .line 1896
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1897
    .line 1898
    .line 1899
    const-string v2, "_package"

    .line 1900
    .line 1901
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1902
    .line 1903
    .line 1904
    move-result-object v2

    .line 1905
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1906
    .line 1907
    .line 1908
    move-result-object v1

    .line 1909
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1910
    .line 1911
    .line 1912
    move-result-object v0

    .line 1913
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1914
    .line 1915
    const-string v2, "strictfp"

    .line 1916
    .line 1917
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1918
    .line 1919
    .line 1920
    move-result-object v2

    .line 1921
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1922
    .line 1923
    .line 1924
    const-string v2, "_strictfp"

    .line 1925
    .line 1926
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v2

    .line 1930
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1931
    .line 1932
    .line 1933
    move-result-object v1

    .line 1934
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1935
    .line 1936
    .line 1937
    move-result-object v0

    .line 1938
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1939
    .line 1940
    const-string v2, "super"

    .line 1941
    .line 1942
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v2

    .line 1946
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1947
    .line 1948
    .line 1949
    const-string v2, "_super"

    .line 1950
    .line 1951
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1952
    .line 1953
    .line 1954
    move-result-object v2

    .line 1955
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v1

    .line 1959
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1960
    .line 1961
    .line 1962
    move-result-object v0

    .line 1963
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1964
    .line 1965
    const-string v2, "synchronized"

    .line 1966
    .line 1967
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1968
    .line 1969
    .line 1970
    move-result-object v2

    .line 1971
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1972
    .line 1973
    .line 1974
    const-string v2, "_synchronized"

    .line 1975
    .line 1976
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1977
    .line 1978
    .line 1979
    move-result-object v2

    .line 1980
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1981
    .line 1982
    .line 1983
    move-result-object v1

    .line 1984
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 1985
    .line 1986
    .line 1987
    move-result-object v0

    .line 1988
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 1989
    .line 1990
    const-string v2, "throws"

    .line 1991
    .line 1992
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1993
    .line 1994
    .line 1995
    move-result-object v2

    .line 1996
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 1997
    .line 1998
    .line 1999
    const-string v2, "_throws"

    .line 2000
    .line 2001
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2002
    .line 2003
    .line 2004
    move-result-object v2

    .line 2005
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2006
    .line 2007
    .line 2008
    move-result-object v1

    .line 2009
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2010
    .line 2011
    .line 2012
    move-result-object v0

    .line 2013
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2014
    .line 2015
    const-string v2, "transient"

    .line 2016
    .line 2017
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2018
    .line 2019
    .line 2020
    move-result-object v2

    .line 2021
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2022
    .line 2023
    .line 2024
    const-string v2, "_transient"

    .line 2025
    .line 2026
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2027
    .line 2028
    .line 2029
    move-result-object v2

    .line 2030
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2031
    .line 2032
    .line 2033
    move-result-object v1

    .line 2034
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v0

    .line 2038
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2039
    .line 2040
    const-string v2, "operator ->"

    .line 2041
    .line 2042
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2043
    .line 2044
    .line 2045
    move-result-object v2

    .line 2046
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2047
    .line 2048
    .line 2049
    const-string v2, "access"

    .line 2050
    .line 2051
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2052
    .line 2053
    .line 2054
    move-result-object v2

    .line 2055
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2056
    .line 2057
    .line 2058
    move-result-object v1

    .line 2059
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2060
    .line 2061
    .line 2062
    move-result-object v0

    .line 2063
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2064
    .line 2065
    const-string v2, "operator ()"

    .line 2066
    .line 2067
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v2

    .line 2071
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2072
    .line 2073
    .line 2074
    const-string v2, "apply"

    .line 2075
    .line 2076
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2077
    .line 2078
    .line 2079
    move-result-object v2

    .line 2080
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2081
    .line 2082
    .line 2083
    move-result-object v1

    .line 2084
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2085
    .line 2086
    .line 2087
    move-result-object v0

    .line 2088
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2089
    .line 2090
    const-string v2, "operator []"

    .line 2091
    .line 2092
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2093
    .line 2094
    .line 2095
    move-result-object v2

    .line 2096
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2097
    .line 2098
    .line 2099
    const-string v2, "get"

    .line 2100
    .line 2101
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2102
    .line 2103
    .line 2104
    move-result-object v2

    .line 2105
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2106
    .line 2107
    .line 2108
    move-result-object v1

    .line 2109
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2110
    .line 2111
    .line 2112
    move-result-object v0

    .line 2113
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2114
    .line 2115
    const-string v2, "operator ="

    .line 2116
    .line 2117
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2118
    .line 2119
    .line 2120
    move-result-object v2

    .line 2121
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2122
    .line 2123
    .line 2124
    const-string v2, "put"

    .line 2125
    .line 2126
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2127
    .line 2128
    .line 2129
    move-result-object v2

    .line 2130
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2131
    .line 2132
    .line 2133
    move-result-object v1

    .line 2134
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2135
    .line 2136
    .line 2137
    move-result-object v0

    .line 2138
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2139
    .line 2140
    const-string v2, "operator +"

    .line 2141
    .line 2142
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2143
    .line 2144
    .line 2145
    move-result-object v2

    .line 2146
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2147
    .line 2148
    .line 2149
    const-string v2, "add"

    .line 2150
    .line 2151
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2152
    .line 2153
    .line 2154
    move-result-object v2

    .line 2155
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2156
    .line 2157
    .line 2158
    move-result-object v1

    .line 2159
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2160
    .line 2161
    .line 2162
    move-result-object v0

    .line 2163
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2164
    .line 2165
    const-string v2, "operator -"

    .line 2166
    .line 2167
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2168
    .line 2169
    .line 2170
    move-result-object v2

    .line 2171
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2172
    .line 2173
    .line 2174
    const-string v2, "subtract"

    .line 2175
    .line 2176
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2177
    .line 2178
    .line 2179
    move-result-object v2

    .line 2180
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2181
    .line 2182
    .line 2183
    move-result-object v1

    .line 2184
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2185
    .line 2186
    .line 2187
    move-result-object v0

    .line 2188
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2189
    .line 2190
    const-string v2, "operator *"

    .line 2191
    .line 2192
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2193
    .line 2194
    .line 2195
    move-result-object v2

    .line 2196
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2197
    .line 2198
    .line 2199
    const-string v2, "multiply"

    .line 2200
    .line 2201
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2202
    .line 2203
    .line 2204
    move-result-object v2

    .line 2205
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2206
    .line 2207
    .line 2208
    move-result-object v1

    .line 2209
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2210
    .line 2211
    .line 2212
    move-result-object v0

    .line 2213
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2214
    .line 2215
    const-string v2, "operator /"

    .line 2216
    .line 2217
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2218
    .line 2219
    .line 2220
    move-result-object v2

    .line 2221
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2222
    .line 2223
    .line 2224
    const-string v2, "divide"

    .line 2225
    .line 2226
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v2

    .line 2230
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2231
    .line 2232
    .line 2233
    move-result-object v1

    .line 2234
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2235
    .line 2236
    .line 2237
    move-result-object v0

    .line 2238
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2239
    .line 2240
    const-string v2, "operator %"

    .line 2241
    .line 2242
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2243
    .line 2244
    .line 2245
    move-result-object v2

    .line 2246
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2247
    .line 2248
    .line 2249
    const-string v2, "mod"

    .line 2250
    .line 2251
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2252
    .line 2253
    .line 2254
    move-result-object v2

    .line 2255
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2256
    .line 2257
    .line 2258
    move-result-object v1

    .line 2259
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2260
    .line 2261
    .line 2262
    move-result-object v0

    .line 2263
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2264
    .line 2265
    const-string v2, "operator ++"

    .line 2266
    .line 2267
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2268
    .line 2269
    .line 2270
    move-result-object v2

    .line 2271
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2272
    .line 2273
    .line 2274
    const-string v2, "increment"

    .line 2275
    .line 2276
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2277
    .line 2278
    .line 2279
    move-result-object v2

    .line 2280
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2281
    .line 2282
    .line 2283
    move-result-object v1

    .line 2284
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2285
    .line 2286
    .line 2287
    move-result-object v0

    .line 2288
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2289
    .line 2290
    const-string v2, "operator --"

    .line 2291
    .line 2292
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2293
    .line 2294
    .line 2295
    move-result-object v2

    .line 2296
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2297
    .line 2298
    .line 2299
    const-string v2, "decrement"

    .line 2300
    .line 2301
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2302
    .line 2303
    .line 2304
    move-result-object v2

    .line 2305
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2306
    .line 2307
    .line 2308
    move-result-object v1

    .line 2309
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2310
    .line 2311
    .line 2312
    move-result-object v0

    .line 2313
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2314
    .line 2315
    const-string v2, "operator =="

    .line 2316
    .line 2317
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2318
    .line 2319
    .line 2320
    move-result-object v2

    .line 2321
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2322
    .line 2323
    .line 2324
    const-string v2, "equals"

    .line 2325
    .line 2326
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2327
    .line 2328
    .line 2329
    move-result-object v2

    .line 2330
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2331
    .line 2332
    .line 2333
    move-result-object v1

    .line 2334
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2335
    .line 2336
    .line 2337
    move-result-object v0

    .line 2338
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2339
    .line 2340
    const-string v2, "operator !="

    .line 2341
    .line 2342
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2343
    .line 2344
    .line 2345
    move-result-object v2

    .line 2346
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2347
    .line 2348
    .line 2349
    const-string v2, "notEquals"

    .line 2350
    .line 2351
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2352
    .line 2353
    .line 2354
    move-result-object v2

    .line 2355
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2356
    .line 2357
    .line 2358
    move-result-object v1

    .line 2359
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2360
    .line 2361
    .line 2362
    move-result-object v0

    .line 2363
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2364
    .line 2365
    const-string v2, "operator <"

    .line 2366
    .line 2367
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2368
    .line 2369
    .line 2370
    move-result-object v2

    .line 2371
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2372
    .line 2373
    .line 2374
    const-string v2, "lessThan"

    .line 2375
    .line 2376
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2377
    .line 2378
    .line 2379
    move-result-object v2

    .line 2380
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2381
    .line 2382
    .line 2383
    move-result-object v1

    .line 2384
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2385
    .line 2386
    .line 2387
    move-result-object v0

    .line 2388
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2389
    .line 2390
    const-string v2, "operator >"

    .line 2391
    .line 2392
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2393
    .line 2394
    .line 2395
    move-result-object v2

    .line 2396
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2397
    .line 2398
    .line 2399
    const-string v2, "greaterThan"

    .line 2400
    .line 2401
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2402
    .line 2403
    .line 2404
    move-result-object v2

    .line 2405
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2406
    .line 2407
    .line 2408
    move-result-object v1

    .line 2409
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2410
    .line 2411
    .line 2412
    move-result-object v0

    .line 2413
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2414
    .line 2415
    const-string v2, "operator <="

    .line 2416
    .line 2417
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2418
    .line 2419
    .line 2420
    move-result-object v2

    .line 2421
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2422
    .line 2423
    .line 2424
    const-string v2, "lessThanEquals"

    .line 2425
    .line 2426
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2427
    .line 2428
    .line 2429
    move-result-object v2

    .line 2430
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2431
    .line 2432
    .line 2433
    move-result-object v1

    .line 2434
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2435
    .line 2436
    .line 2437
    move-result-object v0

    .line 2438
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2439
    .line 2440
    const-string v2, "operator >="

    .line 2441
    .line 2442
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2443
    .line 2444
    .line 2445
    move-result-object v2

    .line 2446
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2447
    .line 2448
    .line 2449
    const-string v2, "greaterThanEquals"

    .line 2450
    .line 2451
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2452
    .line 2453
    .line 2454
    move-result-object v2

    .line 2455
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2456
    .line 2457
    .line 2458
    move-result-object v1

    .line 2459
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2460
    .line 2461
    .line 2462
    move-result-object v0

    .line 2463
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2464
    .line 2465
    const-string v2, "operator !"

    .line 2466
    .line 2467
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2468
    .line 2469
    .line 2470
    move-result-object v2

    .line 2471
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2472
    .line 2473
    .line 2474
    const-string v2, "not"

    .line 2475
    .line 2476
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2477
    .line 2478
    .line 2479
    move-result-object v2

    .line 2480
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2481
    .line 2482
    .line 2483
    move-result-object v1

    .line 2484
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2485
    .line 2486
    .line 2487
    move-result-object v0

    .line 2488
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2489
    .line 2490
    const-string v2, "operator &&"

    .line 2491
    .line 2492
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2493
    .line 2494
    .line 2495
    move-result-object v2

    .line 2496
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2497
    .line 2498
    .line 2499
    const-string v2, "and"

    .line 2500
    .line 2501
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2502
    .line 2503
    .line 2504
    move-result-object v2

    .line 2505
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2506
    .line 2507
    .line 2508
    move-result-object v1

    .line 2509
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2510
    .line 2511
    .line 2512
    move-result-object v0

    .line 2513
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2514
    .line 2515
    const-string v2, "operator ||"

    .line 2516
    .line 2517
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2518
    .line 2519
    .line 2520
    move-result-object v2

    .line 2521
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2522
    .line 2523
    .line 2524
    const-string v2, "or"

    .line 2525
    .line 2526
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2527
    .line 2528
    .line 2529
    move-result-object v2

    .line 2530
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2531
    .line 2532
    .line 2533
    move-result-object v1

    .line 2534
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2535
    .line 2536
    .line 2537
    move-result-object v0

    .line 2538
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2539
    .line 2540
    const-string v2, "operator &"

    .line 2541
    .line 2542
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2543
    .line 2544
    .line 2545
    move-result-object v2

    .line 2546
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2547
    .line 2548
    .line 2549
    const-string v2, "and"

    .line 2550
    .line 2551
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2552
    .line 2553
    .line 2554
    move-result-object v2

    .line 2555
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2556
    .line 2557
    .line 2558
    move-result-object v1

    .line 2559
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2560
    .line 2561
    .line 2562
    move-result-object v0

    .line 2563
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2564
    .line 2565
    const-string v2, "operator |"

    .line 2566
    .line 2567
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2568
    .line 2569
    .line 2570
    move-result-object v2

    .line 2571
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2572
    .line 2573
    .line 2574
    const-string v2, "or"

    .line 2575
    .line 2576
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2577
    .line 2578
    .line 2579
    move-result-object v2

    .line 2580
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2581
    .line 2582
    .line 2583
    move-result-object v1

    .line 2584
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2585
    .line 2586
    .line 2587
    move-result-object v0

    .line 2588
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2589
    .line 2590
    const-string v2, "operator ^"

    .line 2591
    .line 2592
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2593
    .line 2594
    .line 2595
    move-result-object v2

    .line 2596
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2597
    .line 2598
    .line 2599
    const-string v2, "xor"

    .line 2600
    .line 2601
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2602
    .line 2603
    .line 2604
    move-result-object v2

    .line 2605
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2606
    .line 2607
    .line 2608
    move-result-object v1

    .line 2609
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2610
    .line 2611
    .line 2612
    move-result-object v0

    .line 2613
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2614
    .line 2615
    const-string v2, "operator ~"

    .line 2616
    .line 2617
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2618
    .line 2619
    .line 2620
    move-result-object v2

    .line 2621
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2622
    .line 2623
    .line 2624
    const-string v2, "not"

    .line 2625
    .line 2626
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2627
    .line 2628
    .line 2629
    move-result-object v2

    .line 2630
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2631
    .line 2632
    .line 2633
    move-result-object v1

    .line 2634
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2635
    .line 2636
    .line 2637
    move-result-object v0

    .line 2638
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2639
    .line 2640
    const-string v2, "operator <<"

    .line 2641
    .line 2642
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2643
    .line 2644
    .line 2645
    move-result-object v2

    .line 2646
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2647
    .line 2648
    .line 2649
    const-string v2, "shiftLeft"

    .line 2650
    .line 2651
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2652
    .line 2653
    .line 2654
    move-result-object v2

    .line 2655
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2656
    .line 2657
    .line 2658
    move-result-object v1

    .line 2659
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2660
    .line 2661
    .line 2662
    move-result-object v0

    .line 2663
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2664
    .line 2665
    const-string v2, "operator >>"

    .line 2666
    .line 2667
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2668
    .line 2669
    .line 2670
    move-result-object v2

    .line 2671
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2672
    .line 2673
    .line 2674
    const-string v2, "shiftRight"

    .line 2675
    .line 2676
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2677
    .line 2678
    .line 2679
    move-result-object v2

    .line 2680
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2681
    .line 2682
    .line 2683
    move-result-object v1

    .line 2684
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2685
    .line 2686
    .line 2687
    move-result-object v0

    .line 2688
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2689
    .line 2690
    const-string v2, "operator +="

    .line 2691
    .line 2692
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2693
    .line 2694
    .line 2695
    move-result-object v2

    .line 2696
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2697
    .line 2698
    .line 2699
    const-string v2, "addPut"

    .line 2700
    .line 2701
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2702
    .line 2703
    .line 2704
    move-result-object v2

    .line 2705
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2706
    .line 2707
    .line 2708
    move-result-object v1

    .line 2709
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2710
    .line 2711
    .line 2712
    move-result-object v0

    .line 2713
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2714
    .line 2715
    const-string v2, "operator -="

    .line 2716
    .line 2717
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2718
    .line 2719
    .line 2720
    move-result-object v2

    .line 2721
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2722
    .line 2723
    .line 2724
    const-string v2, "subtractPut"

    .line 2725
    .line 2726
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2727
    .line 2728
    .line 2729
    move-result-object v2

    .line 2730
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2731
    .line 2732
    .line 2733
    move-result-object v1

    .line 2734
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2735
    .line 2736
    .line 2737
    move-result-object v0

    .line 2738
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2739
    .line 2740
    const-string v2, "operator *="

    .line 2741
    .line 2742
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2743
    .line 2744
    .line 2745
    move-result-object v2

    .line 2746
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2747
    .line 2748
    .line 2749
    const-string v2, "multiplyPut"

    .line 2750
    .line 2751
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2752
    .line 2753
    .line 2754
    move-result-object v2

    .line 2755
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2756
    .line 2757
    .line 2758
    move-result-object v1

    .line 2759
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2760
    .line 2761
    .line 2762
    move-result-object v0

    .line 2763
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2764
    .line 2765
    const-string v2, "operator /="

    .line 2766
    .line 2767
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2768
    .line 2769
    .line 2770
    move-result-object v2

    .line 2771
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2772
    .line 2773
    .line 2774
    const-string v2, "dividePut"

    .line 2775
    .line 2776
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2777
    .line 2778
    .line 2779
    move-result-object v2

    .line 2780
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2781
    .line 2782
    .line 2783
    move-result-object v1

    .line 2784
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2785
    .line 2786
    .line 2787
    move-result-object v0

    .line 2788
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2789
    .line 2790
    const-string v2, "operator %="

    .line 2791
    .line 2792
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2793
    .line 2794
    .line 2795
    move-result-object v2

    .line 2796
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2797
    .line 2798
    .line 2799
    const-string v2, "modPut"

    .line 2800
    .line 2801
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2802
    .line 2803
    .line 2804
    move-result-object v2

    .line 2805
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2806
    .line 2807
    .line 2808
    move-result-object v1

    .line 2809
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2810
    .line 2811
    .line 2812
    move-result-object v0

    .line 2813
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2814
    .line 2815
    const-string v2, "operator &="

    .line 2816
    .line 2817
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2818
    .line 2819
    .line 2820
    move-result-object v2

    .line 2821
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2822
    .line 2823
    .line 2824
    const-string v2, "andPut"

    .line 2825
    .line 2826
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2827
    .line 2828
    .line 2829
    move-result-object v2

    .line 2830
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2831
    .line 2832
    .line 2833
    move-result-object v1

    .line 2834
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2835
    .line 2836
    .line 2837
    move-result-object v0

    .line 2838
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2839
    .line 2840
    const-string v2, "operator |="

    .line 2841
    .line 2842
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2843
    .line 2844
    .line 2845
    move-result-object v2

    .line 2846
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2847
    .line 2848
    .line 2849
    const-string v2, "orPut"

    .line 2850
    .line 2851
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2852
    .line 2853
    .line 2854
    move-result-object v2

    .line 2855
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2856
    .line 2857
    .line 2858
    move-result-object v1

    .line 2859
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2860
    .line 2861
    .line 2862
    move-result-object v0

    .line 2863
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2864
    .line 2865
    const-string v2, "operator ^="

    .line 2866
    .line 2867
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2868
    .line 2869
    .line 2870
    move-result-object v2

    .line 2871
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2872
    .line 2873
    .line 2874
    const-string v2, "xorPut"

    .line 2875
    .line 2876
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2877
    .line 2878
    .line 2879
    move-result-object v2

    .line 2880
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2881
    .line 2882
    .line 2883
    move-result-object v1

    .line 2884
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2885
    .line 2886
    .line 2887
    move-result-object v0

    .line 2888
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2889
    .line 2890
    const-string v2, "operator <<="

    .line 2891
    .line 2892
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2893
    .line 2894
    .line 2895
    move-result-object v2

    .line 2896
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2897
    .line 2898
    .line 2899
    const-string v2, "shiftLeftPut"

    .line 2900
    .line 2901
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2902
    .line 2903
    .line 2904
    move-result-object v2

    .line 2905
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2906
    .line 2907
    .line 2908
    move-result-object v1

    .line 2909
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2910
    .line 2911
    .line 2912
    move-result-object v0

    .line 2913
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2914
    .line 2915
    const-string v2, "operator >>="

    .line 2916
    .line 2917
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2918
    .line 2919
    .line 2920
    move-result-object v2

    .line 2921
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2922
    .line 2923
    .line 2924
    const-string v2, "shiftRightPut"

    .line 2925
    .line 2926
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2927
    .line 2928
    .line 2929
    move-result-object v2

    .line 2930
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2931
    .line 2932
    .line 2933
    move-result-object v1

    .line 2934
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2935
    .line 2936
    .line 2937
    move-result-object v0

    .line 2938
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2939
    .line 2940
    const-string v2, "operator new"

    .line 2941
    .line 2942
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2943
    .line 2944
    .line 2945
    move-result-object v2

    .line 2946
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2947
    .line 2948
    .line 2949
    const-string v2, "_new"

    .line 2950
    .line 2951
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2952
    .line 2953
    .line 2954
    move-result-object v2

    .line 2955
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2956
    .line 2957
    .line 2958
    move-result-object v1

    .line 2959
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2960
    .line 2961
    .line 2962
    move-result-object v0

    .line 2963
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2964
    .line 2965
    const-string v2, "operator delete"

    .line 2966
    .line 2967
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2968
    .line 2969
    .line 2970
    move-result-object v2

    .line 2971
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2972
    .line 2973
    .line 2974
    const-string v2, "_delete"

    .line 2975
    .line 2976
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2977
    .line 2978
    .line 2979
    move-result-object v2

    .line 2980
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2981
    .line 2982
    .line 2983
    move-result-object v1

    .line 2984
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 2985
    .line 2986
    .line 2987
    move-result-object v0

    .line 2988
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 2989
    .line 2990
    const-string v2, "getClass"

    .line 2991
    .line 2992
    filled-new-array {v2}, [Ljava/lang/String;

    .line 2993
    .line 2994
    .line 2995
    move-result-object v2

    .line 2996
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 2997
    .line 2998
    .line 2999
    const-string v2, "_getClass"

    .line 3000
    .line 3001
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3002
    .line 3003
    .line 3004
    move-result-object v2

    .line 3005
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3006
    .line 3007
    .line 3008
    move-result-object v1

    .line 3009
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3010
    .line 3011
    .line 3012
    move-result-object v0

    .line 3013
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3014
    .line 3015
    const-string v2, "notify"

    .line 3016
    .line 3017
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3018
    .line 3019
    .line 3020
    move-result-object v2

    .line 3021
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3022
    .line 3023
    .line 3024
    const-string v2, "_notify"

    .line 3025
    .line 3026
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3027
    .line 3028
    .line 3029
    move-result-object v2

    .line 3030
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3031
    .line 3032
    .line 3033
    move-result-object v1

    .line 3034
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3035
    .line 3036
    .line 3037
    move-result-object v0

    .line 3038
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3039
    .line 3040
    const-string v2, "notifyAll"

    .line 3041
    .line 3042
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3043
    .line 3044
    .line 3045
    move-result-object v2

    .line 3046
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3047
    .line 3048
    .line 3049
    const-string v2, "_notifyAll"

    .line 3050
    .line 3051
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3052
    .line 3053
    .line 3054
    move-result-object v2

    .line 3055
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3056
    .line 3057
    .line 3058
    move-result-object v1

    .line 3059
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3060
    .line 3061
    .line 3062
    move-result-object v0

    .line 3063
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3064
    .line 3065
    const-string v2, "wait"

    .line 3066
    .line 3067
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3068
    .line 3069
    .line 3070
    move-result-object v2

    .line 3071
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3072
    .line 3073
    .line 3074
    const-string v2, "_wait"

    .line 3075
    .line 3076
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3077
    .line 3078
    .line 3079
    move-result-object v2

    .line 3080
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3081
    .line 3082
    .line 3083
    move-result-object v1

    .line 3084
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3085
    .line 3086
    .line 3087
    move-result-object v0

    .line 3088
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3089
    .line 3090
    const-string v2, "allocate"

    .line 3091
    .line 3092
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3093
    .line 3094
    .line 3095
    move-result-object v2

    .line 3096
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3097
    .line 3098
    .line 3099
    const-string v2, "_allocate"

    .line 3100
    .line 3101
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3102
    .line 3103
    .line 3104
    move-result-object v2

    .line 3105
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3106
    .line 3107
    .line 3108
    move-result-object v1

    .line 3109
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3110
    .line 3111
    .line 3112
    move-result-object v0

    .line 3113
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3114
    .line 3115
    const-string v2, "close"

    .line 3116
    .line 3117
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3118
    .line 3119
    .line 3120
    move-result-object v2

    .line 3121
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3122
    .line 3123
    .line 3124
    const-string v2, "_close"

    .line 3125
    .line 3126
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3127
    .line 3128
    .line 3129
    move-result-object v2

    .line 3130
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3131
    .line 3132
    .line 3133
    move-result-object v1

    .line 3134
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3135
    .line 3136
    .line 3137
    move-result-object v0

    .line 3138
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3139
    .line 3140
    const-string v2, "deallocate"

    .line 3141
    .line 3142
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3143
    .line 3144
    .line 3145
    move-result-object v2

    .line 3146
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3147
    .line 3148
    .line 3149
    const-string v2, "_deallocate"

    .line 3150
    .line 3151
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3152
    .line 3153
    .line 3154
    move-result-object v2

    .line 3155
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3156
    .line 3157
    .line 3158
    move-result-object v1

    .line 3159
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3160
    .line 3161
    .line 3162
    move-result-object v0

    .line 3163
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3164
    .line 3165
    const-string v2, "free"

    .line 3166
    .line 3167
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3168
    .line 3169
    .line 3170
    move-result-object v2

    .line 3171
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3172
    .line 3173
    .line 3174
    const-string v2, "_free"

    .line 3175
    .line 3176
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3177
    .line 3178
    .line 3179
    move-result-object v2

    .line 3180
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3181
    .line 3182
    .line 3183
    move-result-object v1

    .line 3184
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3185
    .line 3186
    .line 3187
    move-result-object v0

    .line 3188
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3189
    .line 3190
    const-string v2, "hashCode"

    .line 3191
    .line 3192
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3193
    .line 3194
    .line 3195
    move-result-object v2

    .line 3196
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3197
    .line 3198
    .line 3199
    const-string v2, "_hashCode"

    .line 3200
    .line 3201
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3202
    .line 3203
    .line 3204
    move-result-object v2

    .line 3205
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3206
    .line 3207
    .line 3208
    move-result-object v1

    .line 3209
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3210
    .line 3211
    .line 3212
    move-result-object v0

    .line 3213
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3214
    .line 3215
    const-string v2, "address"

    .line 3216
    .line 3217
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3218
    .line 3219
    .line 3220
    move-result-object v2

    .line 3221
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3222
    .line 3223
    .line 3224
    const-string v2, "_address"

    .line 3225
    .line 3226
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3227
    .line 3228
    .line 3229
    move-result-object v2

    .line 3230
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3231
    .line 3232
    .line 3233
    move-result-object v1

    .line 3234
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3235
    .line 3236
    .line 3237
    move-result-object v0

    .line 3238
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3239
    .line 3240
    const-string v2, "position"

    .line 3241
    .line 3242
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3243
    .line 3244
    .line 3245
    move-result-object v2

    .line 3246
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3247
    .line 3248
    .line 3249
    const-string v2, "_position"

    .line 3250
    .line 3251
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3252
    .line 3253
    .line 3254
    move-result-object v2

    .line 3255
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3256
    .line 3257
    .line 3258
    move-result-object v1

    .line 3259
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3260
    .line 3261
    .line 3262
    move-result-object v0

    .line 3263
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3264
    .line 3265
    const-string v2, "limit"

    .line 3266
    .line 3267
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3268
    .line 3269
    .line 3270
    move-result-object v2

    .line 3271
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3272
    .line 3273
    .line 3274
    const-string v2, "_limit"

    .line 3275
    .line 3276
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3277
    .line 3278
    .line 3279
    move-result-object v2

    .line 3280
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3281
    .line 3282
    .line 3283
    move-result-object v1

    .line 3284
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3285
    .line 3286
    .line 3287
    move-result-object v0

    .line 3288
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3289
    .line 3290
    const-string v2, "capacity"

    .line 3291
    .line 3292
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3293
    .line 3294
    .line 3295
    move-result-object v2

    .line 3296
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3297
    .line 3298
    .line 3299
    const-string v2, "_capacity"

    .line 3300
    .line 3301
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3302
    .line 3303
    .line 3304
    move-result-object v2

    .line 3305
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3306
    .line 3307
    .line 3308
    move-result-object v1

    .line 3309
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3310
    .line 3311
    .line 3312
    move-result-object v0

    .line 3313
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3314
    .line 3315
    const-string v2, "fill"

    .line 3316
    .line 3317
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3318
    .line 3319
    .line 3320
    move-result-object v2

    .line 3321
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3322
    .line 3323
    .line 3324
    const-string v2, "_fill"

    .line 3325
    .line 3326
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3327
    .line 3328
    .line 3329
    move-result-object v2

    .line 3330
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3331
    .line 3332
    .line 3333
    move-result-object v1

    .line 3334
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3335
    .line 3336
    .line 3337
    move-result-object v0

    .line 3338
    new-instance v1, Lorg/bytedeco/javacpp/tools/Info;

    .line 3339
    .line 3340
    const-string v2, "zero"

    .line 3341
    .line 3342
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3343
    .line 3344
    .line 3345
    move-result-object v2

    .line 3346
    invoke-direct {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 3347
    .line 3348
    .line 3349
    const-string v2, "_zero"

    .line 3350
    .line 3351
    filled-new-array {v2}, [Ljava/lang/String;

    .line 3352
    .line 3353
    .line 3354
    move-result-object v2

    .line 3355
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 3356
    .line 3357
    .line 3358
    move-result-object v1

    .line 3359
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3360
    .line 3361
    .line 3362
    move-result-object v0

    .line 3363
    sput-object v0, Lorg/bytedeco/javacpp/tools/InfoMap;->defaults:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3364
    .line 3365
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    sget-object v0, Lorg/bytedeco/javacpp/tools/InfoMap;->defaults:Lorg/bytedeco/javacpp/tools/InfoMap;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/InfoMap;->parent:Lorg/bytedeco/javacpp/tools/InfoMap;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/InfoMap;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/InfoMap;->parent:Lorg/bytedeco/javacpp/tools/InfoMap;

    return-void
.end method


# virtual methods
.method public containsKey(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/InfoMap;->parent:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->containsKey(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public get(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lorg/bytedeco/javacpp/tools/Info;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;Z)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public get(Ljava/lang/String;Z)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/util/List<",
            "Lorg/bytedeco/javacpp/tools/Info;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-super {p0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    .line 4
    invoke-virtual {p0, p1, v2, v0}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-super {p0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    :cond_0
    if-nez v1, :cond_1

    if-eqz p2, :cond_1

    .line 6
    invoke-virtual {p0, p1, v2, v2}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-super {p0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    goto :goto_0

    :cond_1
    move v2, v0

    :goto_0
    if-nez v1, :cond_2

    .line 8
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    :cond_2
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/InfoMap;->parent:Lorg/bytedeco/javacpp/tools/InfoMap;

    if-eqz p0, :cond_4

    .line 10
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;Z)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_4

    .line 11
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_4

    .line 12
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    if-eqz v2, :cond_3

    .line 13
    invoke-virtual {p1, v0, p0}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    return-object p1

    .line 14
    :cond_3
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-object p1

    :cond_4
    return-object v1
.end method

.method public get(ILjava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, p1, p2, v0}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(ILjava/lang/String;Z)Lorg/bytedeco/javacpp/tools/Info;

    move-result-object p0

    return-object p0
.end method

.method public get(ILjava/lang/String;Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 16
    invoke-virtual {p0, p2, p3}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;Z)Ljava/util/List;

    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_0

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/tools/Info;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public getFirst(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lorg/bytedeco/javacpp/tools/InfoMap;->getFirst(Ljava/lang/String;Z)Lorg/bytedeco/javacpp/tools/Info;

    move-result-object p0

    return-object p0
.end method

.method public getFirst(Ljava/lang/String;Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;Z)Ljava/util/List;

    move-result-object p0

    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_0

    const/4 p1, 0x0

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/tools/Info;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public normalize(Ljava/lang/String;ZZ)Ljava/lang/String;
    .locals 10

    .line 1
    if-eqz p1, :cond_e

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_e

    .line 8
    .line 9
    const-string v0, "basic/"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_9

    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz p3, :cond_2

    .line 22
    .line 23
    invoke-static {p1, v1}, Lorg/bytedeco/javacpp/tools/Templates;->splitNamespace(Ljava/lang/String;Z)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    add-int/lit8 v2, p3, -0x1

    .line 32
    .line 33
    add-int/lit8 p3, p3, -0x2

    .line 34
    .line 35
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v3}, Lorg/bytedeco/javacpp/tools/Templates;->strip(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-interface {p1, p3, v3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    check-cast p3, Ljava/lang/String;

    .line 53
    .line 54
    move v3, v1

    .line 55
    :goto_0
    if-ge v3, v2, :cond_1

    .line 56
    .line 57
    const-string v4, "::"

    .line 58
    .line 59
    invoke-static {p3, v4}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-static {p3}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    if-eqz p3, :cond_2

    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_2
    new-instance p3, Lorg/bytedeco/javacpp/tools/Tokenizer;

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    invoke-direct {p3, p1, v2, v0}, Lorg/bytedeco/javacpp/tools/Tokenizer;-><init>(Ljava/lang/String;Ljava/io/File;I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3}, Lorg/bytedeco/javacpp/tools/Tokenizer;->tokenize()[Lorg/bytedeco/javacpp/tools/Token;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    array-length v3, p3

    .line 114
    const-string v4, "basic/types"

    .line 115
    .line 116
    invoke-virtual {p0, v4}, Lorg/bytedeco/javacpp/tools/InfoMap;->getFirst(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-eqz p0, :cond_3

    .line 121
    .line 122
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_3
    new-array p0, v0, [Ljava/lang/String;

    .line 126
    .line 127
    :goto_1
    invoke-static {p0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    move v4, v0

    .line 131
    move v5, v4

    .line 132
    :goto_2
    if-ge v4, v3, :cond_9

    .line 133
    .line 134
    aget-object v6, p3, v4

    .line 135
    .line 136
    sget-object v7, Lorg/bytedeco/javacpp/tools/Token;->CONST:Lorg/bytedeco/javacpp/tools/Token;

    .line 137
    .line 138
    sget-object v8, Lorg/bytedeco/javacpp/tools/Token;->CONSTEXPR:Lorg/bytedeco/javacpp/tools/Token;

    .line 139
    .line 140
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-virtual {v6, v7}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    if-eqz v6, :cond_5

    .line 149
    .line 150
    add-int/lit8 v5, v4, 0x1

    .line 151
    .line 152
    :goto_3
    if-ge v5, v3, :cond_4

    .line 153
    .line 154
    add-int/lit8 v6, v5, -0x1

    .line 155
    .line 156
    aget-object v7, p3, v5

    .line 157
    .line 158
    aput-object v7, p3, v6

    .line 159
    .line 160
    add-int/lit8 v5, v5, 0x1

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_4
    add-int/lit8 v4, v4, -0x1

    .line 164
    .line 165
    add-int/lit8 v3, v3, -0x1

    .line 166
    .line 167
    move v5, v1

    .line 168
    goto :goto_5

    .line 169
    :cond_5
    aget-object v6, p3, v4

    .line 170
    .line 171
    sget-object v7, Lorg/bytedeco/javacpp/tools/Token;->CLASS:Lorg/bytedeco/javacpp/tools/Token;

    .line 172
    .line 173
    sget-object v8, Lorg/bytedeco/javacpp/tools/Token;->STRUCT:Lorg/bytedeco/javacpp/tools/Token;

    .line 174
    .line 175
    sget-object v9, Lorg/bytedeco/javacpp/tools/Token;->UNION:Lorg/bytedeco/javacpp/tools/Token;

    .line 176
    .line 177
    filled-new-array {v7, v8, v9}, [Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {v6, v7}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_7

    .line 186
    .line 187
    aget-object v2, p3, v4

    .line 188
    .line 189
    iget-object v2, v2, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 190
    .line 191
    add-int/lit8 v6, v4, 0x1

    .line 192
    .line 193
    :goto_4
    if-ge v6, v3, :cond_6

    .line 194
    .line 195
    add-int/lit8 v7, v6, -0x1

    .line 196
    .line 197
    aget-object v8, p3, v6

    .line 198
    .line 199
    aput-object v8, p3, v7

    .line 200
    .line 201
    add-int/lit8 v6, v6, 0x1

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_6
    add-int/lit8 v4, v4, -0x1

    .line 205
    .line 206
    add-int/lit8 v3, v3, -0x1

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_7
    aget-object v6, p3, v4

    .line 210
    .line 211
    iget-object v6, v6, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 212
    .line 213
    invoke-static {p0, v6}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-gez v6, :cond_8

    .line 218
    .line 219
    goto :goto_8

    .line 220
    :cond_8
    :goto_5
    add-int/2addr v4, v1

    .line 221
    goto :goto_2

    .line 222
    :cond_9
    invoke-static {p3, v0, v3}, Ljava/util/Arrays;->sort([Ljava/lang/Object;II)V

    .line 223
    .line 224
    .line 225
    new-instance p0, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 228
    .line 229
    .line 230
    if-eqz v5, :cond_a

    .line 231
    .line 232
    const-string p1, "const "

    .line 233
    .line 234
    goto :goto_6

    .line 235
    :cond_a
    const-string p1, ""

    .line 236
    .line 237
    :goto_6
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    aget-object p1, p3, v0

    .line 241
    .line 242
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    move-object p1, p0

    .line 252
    :goto_7
    if-ge v1, v3, :cond_b

    .line 253
    .line 254
    const-string p0, " "

    .line 255
    .line 256
    invoke-static {p1, p0}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    aget-object p1, p3, v1

    .line 261
    .line 262
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    add-int/lit8 v1, v1, 0x1

    .line 272
    .line 273
    goto :goto_7

    .line 274
    :cond_b
    :goto_8
    if-eqz p2, :cond_c

    .line 275
    .line 276
    if-eqz v5, :cond_c

    .line 277
    .line 278
    const-string p0, "const"

    .line 279
    .line 280
    invoke-virtual {p1, p0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 281
    .line 282
    .line 283
    move-result p0

    .line 284
    add-int/lit8 p0, p0, 0x5

    .line 285
    .line 286
    invoke-virtual {p1, p0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    :cond_c
    if-eqz v2, :cond_d

    .line 291
    .line 292
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 293
    .line 294
    .line 295
    move-result p0

    .line 296
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 297
    .line 298
    .line 299
    move-result p2

    .line 300
    add-int/2addr p2, p0

    .line 301
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    :cond_d
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    return-object p0

    .line 310
    :cond_e
    :goto_9
    return-object p1
.end method

.method public put(ILorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;
    .locals 9

    .line 1
    iget-object v0, p2, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-array v0, v1, [Ljava/lang/String;

    const/4 v3, 0x0

    aput-object v3, v0, v2

    :goto_0
    array-length v3, v0

    move v4, v2

    :goto_1
    if-ge v4, v3, :cond_5

    aget-object v5, v0, v4

    .line 2
    invoke-virtual {p0, v5, v2, v2}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v6

    .line 3
    invoke-virtual {p0, v5, v2, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v5

    filled-new-array {v6, v5}, [Ljava/lang/String;

    move-result-object v5

    move v6, v2

    :goto_2
    const/4 v7, 0x2

    if-ge v6, v7, :cond_4

    .line 4
    aget-object v7, v5, v6

    .line 5
    invoke-super {p0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    if-nez v8, :cond_1

    .line 6
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-super {p0, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    :cond_1
    invoke-interface {v8, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3

    const/4 v7, -0x1

    if-eq p1, v7, :cond_2

    .line 8
    invoke-interface {v8, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    goto :goto_3

    .line 9
    :cond_2
    invoke-interface {v8, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    return-object p0
.end method

.method public put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;
    .locals 1

    const/4 v0, -0x1

    .line 10
    invoke-virtual {p0, v0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(ILorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    move-result-object p0

    return-object p0
.end method

.method public putFirst(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(ILorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
