.class public final LVi/Q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LVi/h;

.field public static final b:LVi/h;

.field public static final c:LVi/h;

.field public static final d:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v0, LVi/h;

    .line 2
    .line 3
    sget-object v1, LVi/k;->NULLABLE:LVi/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LVi/h;-><init>(LVi/k;Z)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LVi/Q;->a:LVi/h;

    .line 10
    .line 11
    new-instance v0, LVi/h;

    .line 12
    .line 13
    sget-object v1, LVi/k;->NOT_NULL:LVi/k;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, LVi/h;-><init>(LVi/k;Z)V

    .line 16
    .line 17
    .line 18
    sput-object v0, LVi/Q;->b:LVi/h;

    .line 19
    .line 20
    new-instance v0, LVi/h;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v0, v1, v2}, LVi/h;-><init>(LVi/k;Z)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LVi/Q;->c:LVi/h;

    .line 27
    .line 28
    const-string v0, "java/lang/"

    .line 29
    .line 30
    const-string v1, "Object"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "java/util/function/"

    .line 37
    .line 38
    const-string v3, "Predicate"

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v4, "Function"

    .line 45
    .line 46
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const-string v5, "Consumer"

    .line 51
    .line 52
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    const-string v6, "BiFunction"

    .line 57
    .line 58
    invoke-virtual {v2, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    const-string v7, "BiConsumer"

    .line 63
    .line 64
    invoke-virtual {v2, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    const-string v8, "UnaryOperator"

    .line 69
    .line 70
    invoke-virtual {v2, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    const-string v9, "java/util/"

    .line 75
    .line 76
    const-string v10, "stream/Stream"

    .line 77
    .line 78
    invoke-virtual {v9, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    const-string v11, "Optional"

    .line 83
    .line 84
    invoke-virtual {v9, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    new-instance v12, LVi/Z;

    .line 89
    .line 90
    invoke-direct {v12}, LVi/Z;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v13, "Iterator"

    .line 94
    .line 95
    invoke-virtual {v9, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    new-instance v14, LVi/Z$a;

    .line 100
    .line 101
    invoke-direct {v14, v12, v13}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    new-instance v13, LVi/m;

    .line 105
    .line 106
    invoke-direct {v13, v5}, LVi/m;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string v15, "forEachRemaining"

    .line 110
    .line 111
    move-object/from16 v16, v2

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    invoke-virtual {v14, v15, v2, v13}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 115
    .line 116
    .line 117
    const-string v13, "Iterable"

    .line 118
    .line 119
    invoke-virtual {v0, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    new-instance v14, LVi/Z$a;

    .line 124
    .line 125
    invoke-direct {v14, v12, v13}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    new-instance v13, LVi/v;

    .line 129
    .line 130
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v15, "spliterator"

    .line 134
    .line 135
    invoke-virtual {v14, v15, v2, v13}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 136
    .line 137
    .line 138
    const-string v13, "Collection"

    .line 139
    .line 140
    invoke-virtual {v9, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    new-instance v14, LVi/Z$a;

    .line 145
    .line 146
    invoke-direct {v14, v12, v13}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    new-instance v13, LEi/G;

    .line 150
    .line 151
    const/4 v15, 0x2

    .line 152
    invoke-direct {v13, v3, v15}, LEi/G;-><init>(Ljava/lang/Object;I)V

    .line 153
    .line 154
    .line 155
    const-string v15, "removeIf"

    .line 156
    .line 157
    invoke-virtual {v14, v15, v2, v13}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 158
    .line 159
    .line 160
    new-instance v13, LRi/G;

    .line 161
    .line 162
    const/4 v15, 0x1

    .line 163
    invoke-direct {v13, v10, v15}, LRi/G;-><init>(Ljava/lang/Object;I)V

    .line 164
    .line 165
    .line 166
    const-string v15, "stream"

    .line 167
    .line 168
    invoke-virtual {v14, v15, v2, v13}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 169
    .line 170
    .line 171
    new-instance v13, LVi/L;

    .line 172
    .line 173
    invoke-direct {v13, v10}, LVi/L;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const-string v10, "parallelStream"

    .line 177
    .line 178
    invoke-virtual {v14, v10, v2, v13}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 179
    .line 180
    .line 181
    const-string v10, "List"

    .line 182
    .line 183
    invoke-virtual {v9, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    new-instance v13, LVi/Z$a;

    .line 188
    .line 189
    invoke-direct {v13, v12, v10}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    new-instance v10, LVi/M;

    .line 193
    .line 194
    invoke-direct {v10, v8}, LVi/M;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    const-string v8, "replaceAll"

    .line 198
    .line 199
    invoke-virtual {v13, v8, v2, v10}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 200
    .line 201
    .line 202
    new-instance v10, LVi/N;

    .line 203
    .line 204
    const/4 v14, 0x0

    .line 205
    invoke-direct {v10, v1, v14}, LVi/N;-><init>(Ljava/lang/Object;I)V

    .line 206
    .line 207
    .line 208
    const-string v14, "addFirst"

    .line 209
    .line 210
    const-string v15, "2.1"

    .line 211
    .line 212
    invoke-virtual {v13, v14, v15, v10}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 213
    .line 214
    .line 215
    new-instance v10, LRi/O;

    .line 216
    .line 217
    const/4 v2, 0x1

    .line 218
    invoke-direct {v10, v1, v2}, LRi/O;-><init>(Ljava/lang/Comparable;I)V

    .line 219
    .line 220
    .line 221
    const-string v2, "addLast"

    .line 222
    .line 223
    invoke-virtual {v13, v2, v15, v10}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 224
    .line 225
    .line 226
    new-instance v10, LVi/O;

    .line 227
    .line 228
    invoke-direct {v10, v1}, LVi/O;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    move-object/from16 v17, v3

    .line 232
    .line 233
    const-string v3, "removeFirst"

    .line 234
    .line 235
    invoke-virtual {v13, v3, v15, v10}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 236
    .line 237
    .line 238
    new-instance v10, LVi/P;

    .line 239
    .line 240
    invoke-direct {v10, v1}, LVi/P;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    move-object/from16 v18, v0

    .line 244
    .line 245
    const-string v0, "removeLast"

    .line 246
    .line 247
    invoke-virtual {v13, v0, v15, v10}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 248
    .line 249
    .line 250
    const-string v10, "LinkedList"

    .line 251
    .line 252
    invoke-virtual {v9, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    new-instance v13, LVi/Z$a;

    .line 257
    .line 258
    invoke-direct {v13, v12, v10}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    new-instance v10, LVi/n;

    .line 262
    .line 263
    move-object/from16 v19, v5

    .line 264
    .line 265
    const/4 v5, 0x0

    .line 266
    invoke-direct {v10, v1, v5}, LVi/n;-><init>(Ljava/lang/Object;I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v13, v14, v15, v10}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 270
    .line 271
    .line 272
    new-instance v5, LVi/o;

    .line 273
    .line 274
    invoke-direct {v5, v1}, LVi/o;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v13, v2, v15, v5}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 278
    .line 279
    .line 280
    new-instance v5, LVi/p;

    .line 281
    .line 282
    const/4 v10, 0x0

    .line 283
    invoke-direct {v5, v1, v10}, LVi/p;-><init>(Ljava/lang/Object;I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v13, v3, v15, v5}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 287
    .line 288
    .line 289
    new-instance v5, LKi/n;

    .line 290
    .line 291
    const/4 v10, 0x1

    .line 292
    invoke-direct {v5, v1, v10}, LKi/n;-><init>(Ljava/lang/Object;I)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v13, v0, v15, v5}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 296
    .line 297
    .line 298
    const-string v5, "LinkedHashSet"

    .line 299
    .line 300
    invoke-virtual {v9, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    new-instance v10, LVi/Z$a;

    .line 305
    .line 306
    invoke-direct {v10, v12, v5}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    new-instance v5, LVi/q;

    .line 310
    .line 311
    invoke-direct {v5, v1}, LVi/q;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    const-string v13, "2.2"

    .line 315
    .line 316
    invoke-virtual {v10, v14, v13, v5}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 317
    .line 318
    .line 319
    new-instance v5, LVi/r;

    .line 320
    .line 321
    invoke-direct {v5, v1}, LVi/r;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v10, v2, v13, v5}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 325
    .line 326
    .line 327
    new-instance v2, LRi/k;

    .line 328
    .line 329
    const/4 v5, 0x1

    .line 330
    invoke-direct {v2, v1, v5}, LRi/k;-><init>(Ljava/lang/Object;I)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v10, v3, v13, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 334
    .line 335
    .line 336
    new-instance v2, LVi/s;

    .line 337
    .line 338
    const/4 v3, 0x0

    .line 339
    invoke-direct {v2, v1, v3}, LVi/s;-><init>(Ljava/lang/Object;I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v10, v0, v13, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 343
    .line 344
    .line 345
    new-instance v0, LVi/t;

    .line 346
    .line 347
    const/4 v2, 0x0

    .line 348
    invoke-direct {v0, v1, v2}, LVi/t;-><init>(Ljava/lang/Object;I)V

    .line 349
    .line 350
    .line 351
    const-string v2, "getFirst"

    .line 352
    .line 353
    invoke-virtual {v10, v2, v13, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 354
    .line 355
    .line 356
    new-instance v0, LVi/u;

    .line 357
    .line 358
    const/4 v2, 0x0

    .line 359
    invoke-direct {v0, v1, v2}, LVi/u;-><init>(Ljava/lang/Object;I)V

    .line 360
    .line 361
    .line 362
    const-string v2, "getLast"

    .line 363
    .line 364
    invoke-virtual {v10, v2, v13, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 365
    .line 366
    .line 367
    const-string v0, "Map"

    .line 368
    .line 369
    invoke-virtual {v9, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    new-instance v2, LVi/Z$a;

    .line 374
    .line 375
    invoke-direct {v2, v12, v0}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    new-instance v0, LBi/l;

    .line 379
    .line 380
    const/4 v3, 0x1

    .line 381
    invoke-direct {v0, v7, v3}, LBi/l;-><init>(Ljava/lang/Object;I)V

    .line 382
    .line 383
    .line 384
    const-string v3, "forEach"

    .line 385
    .line 386
    const/4 v5, 0x0

    .line 387
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 388
    .line 389
    .line 390
    new-instance v0, LQi/e;

    .line 391
    .line 392
    const/4 v3, 0x1

    .line 393
    invoke-direct {v0, v1, v3}, LQi/e;-><init>(Ljava/lang/Object;I)V

    .line 394
    .line 395
    .line 396
    const-string v3, "putIfAbsent"

    .line 397
    .line 398
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 399
    .line 400
    .line 401
    new-instance v0, LVi/w;

    .line 402
    .line 403
    invoke-direct {v0, v1}, LVi/w;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    const-string v3, "replace"

    .line 407
    .line 408
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 409
    .line 410
    .line 411
    new-instance v0, LVi/x;

    .line 412
    .line 413
    invoke-direct {v0, v1}, LVi/x;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 417
    .line 418
    .line 419
    new-instance v0, LVi/y;

    .line 420
    .line 421
    const/4 v3, 0x0

    .line 422
    invoke-direct {v0, v6, v3}, LVi/y;-><init>(Ljava/lang/Object;I)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v2, v8, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 426
    .line 427
    .line 428
    new-instance v0, LVi/z;

    .line 429
    .line 430
    invoke-direct {v0, v1, v6}, LVi/z;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    const-string v3, "compute"

    .line 434
    .line 435
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 436
    .line 437
    .line 438
    new-instance v0, LVi/A;

    .line 439
    .line 440
    invoke-direct {v0, v1, v4}, LVi/A;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    const-string v3, "computeIfAbsent"

    .line 444
    .line 445
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 446
    .line 447
    .line 448
    new-instance v0, LVi/B;

    .line 449
    .line 450
    invoke-direct {v0, v1, v6}, LVi/B;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    const-string v3, "computeIfPresent"

    .line 454
    .line 455
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 456
    .line 457
    .line 458
    new-instance v0, LVi/C;

    .line 459
    .line 460
    invoke-direct {v0, v1, v6}, LVi/C;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    const-string v3, "merge"

    .line 464
    .line 465
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 466
    .line 467
    .line 468
    const-string v0, "LinkedHashMap"

    .line 469
    .line 470
    invoke-virtual {v9, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    new-instance v2, LVi/Z$a;

    .line 475
    .line 476
    invoke-direct {v2, v12, v0}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    new-instance v0, LEi/F;

    .line 480
    .line 481
    const/4 v3, 0x1

    .line 482
    invoke-direct {v0, v1, v3}, LEi/F;-><init>(Ljava/lang/Object;I)V

    .line 483
    .line 484
    .line 485
    const-string v3, "putFirst"

    .line 486
    .line 487
    invoke-virtual {v2, v3, v13, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 488
    .line 489
    .line 490
    new-instance v0, LHi/h;

    .line 491
    .line 492
    const/4 v3, 0x1

    .line 493
    invoke-direct {v0, v1, v3}, LHi/h;-><init>(Ljava/lang/Object;I)V

    .line 494
    .line 495
    .line 496
    const-string v3, "putLast"

    .line 497
    .line 498
    invoke-virtual {v2, v3, v13, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 499
    .line 500
    .line 501
    new-instance v0, LVi/Z$a;

    .line 502
    .line 503
    invoke-direct {v0, v12, v11}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    new-instance v2, LEi/L;

    .line 507
    .line 508
    const/4 v3, 0x1

    .line 509
    invoke-direct {v2, v11, v3}, LEi/L;-><init>(Ljava/lang/Object;I)V

    .line 510
    .line 511
    .line 512
    const-string v3, "empty"

    .line 513
    .line 514
    const/4 v5, 0x0

    .line 515
    invoke-virtual {v0, v3, v5, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 516
    .line 517
    .line 518
    new-instance v2, LVi/D;

    .line 519
    .line 520
    invoke-direct {v2, v1, v11}, LVi/D;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    const-string v3, "of"

    .line 524
    .line 525
    invoke-virtual {v0, v3, v5, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 526
    .line 527
    .line 528
    new-instance v2, LRi/B;

    .line 529
    .line 530
    const/4 v3, 0x1

    .line 531
    invoke-direct {v2, v1, v3, v11}, LRi/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    const-string v3, "ofNullable"

    .line 535
    .line 536
    invoke-virtual {v0, v3, v5, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 537
    .line 538
    .line 539
    new-instance v2, LVi/E;

    .line 540
    .line 541
    const/4 v3, 0x0

    .line 542
    invoke-direct {v2, v1, v3}, LVi/E;-><init>(Ljava/lang/Object;I)V

    .line 543
    .line 544
    .line 545
    const-string v3, "get"

    .line 546
    .line 547
    invoke-virtual {v0, v3, v5, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 548
    .line 549
    .line 550
    new-instance v2, LVi/F;

    .line 551
    .line 552
    const/4 v8, 0x0

    .line 553
    move-object/from16 v9, v19

    .line 554
    .line 555
    invoke-direct {v2, v9, v8}, LVi/F;-><init>(Ljava/lang/Object;I)V

    .line 556
    .line 557
    .line 558
    const-string v8, "ifPresent"

    .line 559
    .line 560
    invoke-virtual {v0, v8, v5, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 561
    .line 562
    .line 563
    const-string v0, "ref/Reference"

    .line 564
    .line 565
    move-object/from16 v2, v18

    .line 566
    .line 567
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    new-instance v2, LVi/Z$a;

    .line 572
    .line 573
    invoke-direct {v2, v12, v0}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    new-instance v0, LVi/G;

    .line 577
    .line 578
    const/4 v8, 0x0

    .line 579
    invoke-direct {v0, v1, v8}, LVi/G;-><init>(Ljava/lang/Object;I)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 583
    .line 584
    .line 585
    new-instance v0, LVi/Z$a;

    .line 586
    .line 587
    move-object/from16 v2, v17

    .line 588
    .line 589
    invoke-direct {v0, v12, v2}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    new-instance v2, LVi/H;

    .line 593
    .line 594
    const/4 v8, 0x0

    .line 595
    invoke-direct {v2, v1, v8}, LVi/H;-><init>(Ljava/lang/Object;I)V

    .line 596
    .line 597
    .line 598
    const-string v8, "test"

    .line 599
    .line 600
    invoke-virtual {v0, v8, v5, v2}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 601
    .line 602
    .line 603
    const-string v0, "BiPredicate"

    .line 604
    .line 605
    move-object/from16 v2, v16

    .line 606
    .line 607
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    new-instance v10, LVi/Z$a;

    .line 612
    .line 613
    invoke-direct {v10, v12, v0}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    new-instance v0, LRi/F;

    .line 617
    .line 618
    const/4 v11, 0x2

    .line 619
    invoke-direct {v0, v1, v11}, LRi/F;-><init>(Ljava/lang/Object;I)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v10, v8, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 623
    .line 624
    .line 625
    new-instance v0, LVi/Z$a;

    .line 626
    .line 627
    invoke-direct {v0, v12, v9}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    new-instance v8, LHi/L;

    .line 631
    .line 632
    const/4 v9, 0x2

    .line 633
    invoke-direct {v8, v1, v9}, LHi/L;-><init>(Ljava/lang/Object;I)V

    .line 634
    .line 635
    .line 636
    const-string v9, "accept"

    .line 637
    .line 638
    invoke-virtual {v0, v9, v5, v8}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 639
    .line 640
    .line 641
    new-instance v0, LVi/Z$a;

    .line 642
    .line 643
    invoke-direct {v0, v12, v7}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    new-instance v7, LVi/I;

    .line 647
    .line 648
    invoke-direct {v7, v1}, LVi/I;-><init>(Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v0, v9, v5, v7}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 652
    .line 653
    .line 654
    new-instance v0, LVi/Z$a;

    .line 655
    .line 656
    invoke-direct {v0, v12, v4}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 657
    .line 658
    .line 659
    new-instance v4, LVi/J;

    .line 660
    .line 661
    const/4 v7, 0x0

    .line 662
    invoke-direct {v4, v1, v7}, LVi/J;-><init>(Ljava/lang/Object;I)V

    .line 663
    .line 664
    .line 665
    const-string v7, "apply"

    .line 666
    .line 667
    invoke-virtual {v0, v7, v5, v4}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 668
    .line 669
    .line 670
    new-instance v0, LVi/Z$a;

    .line 671
    .line 672
    invoke-direct {v0, v12, v6}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 673
    .line 674
    .line 675
    new-instance v4, LVi/K;

    .line 676
    .line 677
    const/4 v6, 0x0

    .line 678
    invoke-direct {v4, v1, v6}, LVi/K;-><init>(Ljava/lang/Object;I)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v0, v7, v5, v4}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 682
    .line 683
    .line 684
    const-string v0, "Supplier"

    .line 685
    .line 686
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    new-instance v2, LVi/Z$a;

    .line 691
    .line 692
    invoke-direct {v2, v12, v0}, LVi/Z$a;-><init>(LVi/Z;Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    new-instance v0, LRi/J;

    .line 696
    .line 697
    const/4 v4, 0x1

    .line 698
    invoke-direct {v0, v1, v4}, LRi/J;-><init>(Ljava/lang/Object;I)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v2, v3, v5, v0}, LVi/Z$a;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;)V

    .line 702
    .line 703
    .line 704
    iget-object v0, v12, LVi/Z;->a:Ljava/util/LinkedHashMap;

    .line 705
    .line 706
    sput-object v0, LVi/Q;->d:Ljava/util/LinkedHashMap;

    .line 707
    .line 708
    return-void
.end method
