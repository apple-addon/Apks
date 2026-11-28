.class public Lorg/teleal/common/util/URIUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final synthetic $assertionsDisabled:Z

.field public static final ALPHA:Ljava/util/BitSet;

.field public static final ALPHANUM:Ljava/util/BitSet;

.field public static final DIGIT:Ljava/util/BitSet;

.field public static final FRAGMENT:Ljava/util/BitSet;

.field public static final GEN_DELIMS:Ljava/util/BitSet;

.field public static final LOW_ALPHA:Ljava/util/BitSet;

.field public static final PATH_PARAM_NAME:Ljava/util/BitSet;

.field public static final PATH_PARAM_VALUE:Ljava/util/BitSet;

.field public static final PATH_SEGMENT:Ljava/util/BitSet;

.field public static final PCHAR:Ljava/util/BitSet;

.field public static final QUERY:Ljava/util/BitSet;

.field public static final RESERVED:Ljava/util/BitSet;

.field public static final SUB_DELIMS:Ljava/util/BitSet;

.field public static final UNRESERVED:Ljava/util/BitSet;

.field public static final UP_ALPHA:Ljava/util/BitSet;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Ljava/util/BitSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lorg/teleal/common/util/URIUtil;->GEN_DELIMS:Ljava/util/BitSet;

    .line 7
    .line 8
    const/16 v1, 0x3a

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 11
    .line 12
    .line 13
    const/16 v2, 0x2f

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/util/BitSet;->set(I)V

    .line 16
    .line 17
    .line 18
    const/16 v3, 0x3f

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Ljava/util/BitSet;->set(I)V

    .line 21
    .line 22
    .line 23
    const/16 v4, 0x23

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Ljava/util/BitSet;->set(I)V

    .line 26
    .line 27
    .line 28
    const/16 v4, 0x5b

    .line 29
    .line 30
    invoke-virtual {v0, v4}, Ljava/util/BitSet;->set(I)V

    .line 31
    .line 32
    .line 33
    const/16 v4, 0x5d

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Ljava/util/BitSet;->set(I)V

    .line 36
    .line 37
    .line 38
    const/16 v4, 0x40

    .line 39
    .line 40
    invoke-virtual {v0, v4}, Ljava/util/BitSet;->set(I)V

    .line 41
    .line 42
    .line 43
    new-instance v5, Ljava/util/BitSet;

    .line 44
    .line 45
    invoke-direct {v5}, Ljava/util/BitSet;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v5, Lorg/teleal/common/util/URIUtil;->SUB_DELIMS:Ljava/util/BitSet;

    .line 49
    .line 50
    const/16 v6, 0x21

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Ljava/util/BitSet;->set(I)V

    .line 53
    .line 54
    .line 55
    const/16 v6, 0x24

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Ljava/util/BitSet;->set(I)V

    .line 58
    .line 59
    .line 60
    const/16 v6, 0x26

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Ljava/util/BitSet;->set(I)V

    .line 63
    .line 64
    .line 65
    const/16 v7, 0x27

    .line 66
    .line 67
    invoke-virtual {v5, v7}, Ljava/util/BitSet;->set(I)V

    .line 68
    .line 69
    .line 70
    const/16 v7, 0x28

    .line 71
    .line 72
    invoke-virtual {v5, v7}, Ljava/util/BitSet;->set(I)V

    .line 73
    .line 74
    .line 75
    const/16 v7, 0x29

    .line 76
    .line 77
    invoke-virtual {v5, v7}, Ljava/util/BitSet;->set(I)V

    .line 78
    .line 79
    .line 80
    const/16 v7, 0x2a

    .line 81
    .line 82
    invoke-virtual {v5, v7}, Ljava/util/BitSet;->set(I)V

    .line 83
    .line 84
    .line 85
    const/16 v7, 0x2b

    .line 86
    .line 87
    invoke-virtual {v5, v7}, Ljava/util/BitSet;->set(I)V

    .line 88
    .line 89
    .line 90
    const/16 v8, 0x2c

    .line 91
    .line 92
    invoke-virtual {v5, v8}, Ljava/util/BitSet;->set(I)V

    .line 93
    .line 94
    .line 95
    const/16 v8, 0x3b

    .line 96
    .line 97
    invoke-virtual {v5, v8}, Ljava/util/BitSet;->set(I)V

    .line 98
    .line 99
    .line 100
    const/16 v9, 0x3d

    .line 101
    .line 102
    invoke-virtual {v5, v9}, Ljava/util/BitSet;->set(I)V

    .line 103
    .line 104
    .line 105
    new-instance v10, Ljava/util/BitSet;

    .line 106
    .line 107
    invoke-direct {v10}, Ljava/util/BitSet;-><init>()V

    .line 108
    .line 109
    .line 110
    sput-object v10, Lorg/teleal/common/util/URIUtil;->RESERVED:Ljava/util/BitSet;

    .line 111
    .line 112
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v10, v5}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, Ljava/util/BitSet;

    .line 119
    .line 120
    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lorg/teleal/common/util/URIUtil;->LOW_ALPHA:Ljava/util/BitSet;

    .line 124
    .line 125
    const/16 v10, 0x61

    .line 126
    .line 127
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 128
    .line 129
    .line 130
    const/16 v10, 0x62

    .line 131
    .line 132
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 133
    .line 134
    .line 135
    const/16 v10, 0x63

    .line 136
    .line 137
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 138
    .line 139
    .line 140
    const/16 v10, 0x64

    .line 141
    .line 142
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 143
    .line 144
    .line 145
    const/16 v10, 0x65

    .line 146
    .line 147
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 148
    .line 149
    .line 150
    const/16 v10, 0x66

    .line 151
    .line 152
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 153
    .line 154
    .line 155
    const/16 v10, 0x67

    .line 156
    .line 157
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 158
    .line 159
    .line 160
    const/16 v10, 0x68

    .line 161
    .line 162
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 163
    .line 164
    .line 165
    const/16 v10, 0x69

    .line 166
    .line 167
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 168
    .line 169
    .line 170
    const/16 v10, 0x6a

    .line 171
    .line 172
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 173
    .line 174
    .line 175
    const/16 v10, 0x6b

    .line 176
    .line 177
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 178
    .line 179
    .line 180
    const/16 v10, 0x6c

    .line 181
    .line 182
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 183
    .line 184
    .line 185
    const/16 v10, 0x6d

    .line 186
    .line 187
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 188
    .line 189
    .line 190
    const/16 v10, 0x6e

    .line 191
    .line 192
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 193
    .line 194
    .line 195
    const/16 v10, 0x6f

    .line 196
    .line 197
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 198
    .line 199
    .line 200
    const/16 v10, 0x70

    .line 201
    .line 202
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 203
    .line 204
    .line 205
    const/16 v10, 0x71

    .line 206
    .line 207
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 208
    .line 209
    .line 210
    const/16 v10, 0x72

    .line 211
    .line 212
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 213
    .line 214
    .line 215
    const/16 v10, 0x73

    .line 216
    .line 217
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 218
    .line 219
    .line 220
    const/16 v10, 0x74

    .line 221
    .line 222
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 223
    .line 224
    .line 225
    const/16 v10, 0x75

    .line 226
    .line 227
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 228
    .line 229
    .line 230
    const/16 v10, 0x76

    .line 231
    .line 232
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 233
    .line 234
    .line 235
    const/16 v10, 0x77

    .line 236
    .line 237
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 238
    .line 239
    .line 240
    const/16 v10, 0x78

    .line 241
    .line 242
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 243
    .line 244
    .line 245
    const/16 v10, 0x79

    .line 246
    .line 247
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 248
    .line 249
    .line 250
    const/16 v10, 0x7a

    .line 251
    .line 252
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 253
    .line 254
    .line 255
    new-instance v10, Ljava/util/BitSet;

    .line 256
    .line 257
    invoke-direct {v10}, Ljava/util/BitSet;-><init>()V

    .line 258
    .line 259
    .line 260
    sput-object v10, Lorg/teleal/common/util/URIUtil;->UP_ALPHA:Ljava/util/BitSet;

    .line 261
    .line 262
    const/16 v11, 0x41

    .line 263
    .line 264
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 265
    .line 266
    .line 267
    const/16 v11, 0x42

    .line 268
    .line 269
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 270
    .line 271
    .line 272
    const/16 v11, 0x43

    .line 273
    .line 274
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 275
    .line 276
    .line 277
    const/16 v11, 0x44

    .line 278
    .line 279
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 280
    .line 281
    .line 282
    const/16 v11, 0x45

    .line 283
    .line 284
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 285
    .line 286
    .line 287
    const/16 v11, 0x46

    .line 288
    .line 289
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 290
    .line 291
    .line 292
    const/16 v11, 0x47

    .line 293
    .line 294
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 295
    .line 296
    .line 297
    const/16 v11, 0x48

    .line 298
    .line 299
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 300
    .line 301
    .line 302
    const/16 v11, 0x49

    .line 303
    .line 304
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 305
    .line 306
    .line 307
    const/16 v11, 0x4a

    .line 308
    .line 309
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 310
    .line 311
    .line 312
    const/16 v11, 0x4b

    .line 313
    .line 314
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 315
    .line 316
    .line 317
    const/16 v11, 0x4c

    .line 318
    .line 319
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 320
    .line 321
    .line 322
    const/16 v11, 0x4d

    .line 323
    .line 324
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 325
    .line 326
    .line 327
    const/16 v11, 0x4e

    .line 328
    .line 329
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 330
    .line 331
    .line 332
    const/16 v11, 0x4f

    .line 333
    .line 334
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 335
    .line 336
    .line 337
    const/16 v11, 0x50

    .line 338
    .line 339
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 340
    .line 341
    .line 342
    const/16 v11, 0x51

    .line 343
    .line 344
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 345
    .line 346
    .line 347
    const/16 v11, 0x52

    .line 348
    .line 349
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 350
    .line 351
    .line 352
    const/16 v11, 0x53

    .line 353
    .line 354
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 355
    .line 356
    .line 357
    const/16 v11, 0x54

    .line 358
    .line 359
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 360
    .line 361
    .line 362
    const/16 v11, 0x55

    .line 363
    .line 364
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 365
    .line 366
    .line 367
    const/16 v11, 0x56

    .line 368
    .line 369
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 370
    .line 371
    .line 372
    const/16 v11, 0x57

    .line 373
    .line 374
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 375
    .line 376
    .line 377
    const/16 v11, 0x58

    .line 378
    .line 379
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 380
    .line 381
    .line 382
    const/16 v11, 0x59

    .line 383
    .line 384
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 385
    .line 386
    .line 387
    const/16 v11, 0x5a

    .line 388
    .line 389
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->set(I)V

    .line 390
    .line 391
    .line 392
    new-instance v11, Ljava/util/BitSet;

    .line 393
    .line 394
    invoke-direct {v11}, Ljava/util/BitSet;-><init>()V

    .line 395
    .line 396
    .line 397
    sput-object v11, Lorg/teleal/common/util/URIUtil;->ALPHA:Ljava/util/BitSet;

    .line 398
    .line 399
    invoke-virtual {v11, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v11, v10}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 403
    .line 404
    .line 405
    new-instance v0, Ljava/util/BitSet;

    .line 406
    .line 407
    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    .line 408
    .line 409
    .line 410
    sput-object v0, Lorg/teleal/common/util/URIUtil;->DIGIT:Ljava/util/BitSet;

    .line 411
    .line 412
    const/16 v10, 0x30

    .line 413
    .line 414
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 415
    .line 416
    .line 417
    const/16 v10, 0x31

    .line 418
    .line 419
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 420
    .line 421
    .line 422
    const/16 v10, 0x32

    .line 423
    .line 424
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 425
    .line 426
    .line 427
    const/16 v10, 0x33

    .line 428
    .line 429
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 430
    .line 431
    .line 432
    const/16 v10, 0x34

    .line 433
    .line 434
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 435
    .line 436
    .line 437
    const/16 v10, 0x35

    .line 438
    .line 439
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 440
    .line 441
    .line 442
    const/16 v10, 0x36

    .line 443
    .line 444
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 445
    .line 446
    .line 447
    const/16 v10, 0x37

    .line 448
    .line 449
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 450
    .line 451
    .line 452
    const/16 v10, 0x38

    .line 453
    .line 454
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 455
    .line 456
    .line 457
    const/16 v10, 0x39

    .line 458
    .line 459
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->set(I)V

    .line 460
    .line 461
    .line 462
    new-instance v10, Ljava/util/BitSet;

    .line 463
    .line 464
    invoke-direct {v10}, Ljava/util/BitSet;-><init>()V

    .line 465
    .line 466
    .line 467
    sput-object v10, Lorg/teleal/common/util/URIUtil;->ALPHANUM:Ljava/util/BitSet;

    .line 468
    .line 469
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 473
    .line 474
    .line 475
    new-instance v10, Ljava/util/BitSet;

    .line 476
    .line 477
    invoke-direct {v10}, Ljava/util/BitSet;-><init>()V

    .line 478
    .line 479
    .line 480
    sput-object v10, Lorg/teleal/common/util/URIUtil;->UNRESERVED:Ljava/util/BitSet;

    .line 481
    .line 482
    invoke-virtual {v10, v11}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 486
    .line 487
    .line 488
    const/16 v0, 0x2d

    .line 489
    .line 490
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->set(I)V

    .line 491
    .line 492
    .line 493
    const/16 v0, 0x2e

    .line 494
    .line 495
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->set(I)V

    .line 496
    .line 497
    .line 498
    const/16 v0, 0x5f

    .line 499
    .line 500
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->set(I)V

    .line 501
    .line 502
    .line 503
    const/16 v0, 0x7e

    .line 504
    .line 505
    invoke-virtual {v10, v0}, Ljava/util/BitSet;->set(I)V

    .line 506
    .line 507
    .line 508
    new-instance v0, Ljava/util/BitSet;

    .line 509
    .line 510
    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    .line 511
    .line 512
    .line 513
    sput-object v0, Lorg/teleal/common/util/URIUtil;->PCHAR:Ljava/util/BitSet;

    .line 514
    .line 515
    invoke-virtual {v0, v10}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v0, v5}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v0, v4}, Ljava/util/BitSet;->set(I)V

    .line 525
    .line 526
    .line 527
    new-instance v1, Ljava/util/BitSet;

    .line 528
    .line 529
    invoke-direct {v1}, Ljava/util/BitSet;-><init>()V

    .line 530
    .line 531
    .line 532
    sput-object v1, Lorg/teleal/common/util/URIUtil;->PATH_SEGMENT:Ljava/util/BitSet;

    .line 533
    .line 534
    invoke-virtual {v1, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v1, v8}, Ljava/util/BitSet;->clear(I)V

    .line 538
    .line 539
    .line 540
    new-instance v1, Ljava/util/BitSet;

    .line 541
    .line 542
    invoke-direct {v1}, Ljava/util/BitSet;-><init>()V

    .line 543
    .line 544
    .line 545
    sput-object v1, Lorg/teleal/common/util/URIUtil;->PATH_PARAM_NAME:Ljava/util/BitSet;

    .line 546
    .line 547
    invoke-virtual {v1, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v1, v8}, Ljava/util/BitSet;->clear(I)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v1, v9}, Ljava/util/BitSet;->clear(I)V

    .line 554
    .line 555
    .line 556
    new-instance v1, Ljava/util/BitSet;

    .line 557
    .line 558
    invoke-direct {v1}, Ljava/util/BitSet;-><init>()V

    .line 559
    .line 560
    .line 561
    sput-object v1, Lorg/teleal/common/util/URIUtil;->PATH_PARAM_VALUE:Ljava/util/BitSet;

    .line 562
    .line 563
    invoke-virtual {v1, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v1, v8}, Ljava/util/BitSet;->clear(I)V

    .line 567
    .line 568
    .line 569
    new-instance v1, Ljava/util/BitSet;

    .line 570
    .line 571
    invoke-direct {v1}, Ljava/util/BitSet;-><init>()V

    .line 572
    .line 573
    .line 574
    sput-object v1, Lorg/teleal/common/util/URIUtil;->QUERY:Ljava/util/BitSet;

    .line 575
    .line 576
    invoke-virtual {v1, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v1, v2}, Ljava/util/BitSet;->set(I)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v1, v3}, Ljava/util/BitSet;->set(I)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v1, v9}, Ljava/util/BitSet;->clear(I)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v1, v6}, Ljava/util/BitSet;->clear(I)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v1, v7}, Ljava/util/BitSet;->clear(I)V

    .line 592
    .line 593
    .line 594
    new-instance v1, Ljava/util/BitSet;

    .line 595
    .line 596
    invoke-direct {v1}, Ljava/util/BitSet;-><init>()V

    .line 597
    .line 598
    .line 599
    sput-object v1, Lorg/teleal/common/util/URIUtil;->FRAGMENT:Ljava/util/BitSet;

    .line 600
    .line 601
    invoke-virtual {v1, v0}, Ljava/util/BitSet;->or(Ljava/util/BitSet;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v1, v2}, Ljava/util/BitSet;->set(I)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v1, v3}, Ljava/util/BitSet;->set(I)V

    .line 608
    .line 609
    .line 610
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

.method public static assertRelativeURI(Ljava/lang/String;Ljava/net/URI;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/net/URI;->isAbsolute()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p0, " URI must be relative, without scheme and authority"

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public static createAbsoluteURI(Ljava/net/URI;Ljava/lang/String;)Ljava/net/URI;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0

    return-object p0
.end method

.method public static createAbsoluteURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    if-nez p0, :cond_1

    .line 2
    invoke-virtual {p1}, Ljava/net/URI;->isAbsolute()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Base URI is null and given URI is not absolute"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    if-nez p0, :cond_2

    .line 4
    invoke-virtual {p1}, Ljava/net/URI;->isAbsolute()Z

    move-result v0

    if-eqz v0, :cond_2

    return-object p1

    .line 5
    :cond_2
    invoke-virtual {p0}, Ljava/net/URI;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_3

    .line 6
    :try_start_0
    new-instance v0, Ljava/net/URI;

    invoke-virtual {p0}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Ljava/net/URI;->getAuthority()Ljava/lang/String;

    move-result-object v3

    const-string v4, "/"

    invoke-virtual {p0}, Ljava/net/URI;->getQuery()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Ljava/net/URI;->getFragment()Ljava/lang/String;

    move-result-object v6

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Ljava/net/URI;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object p0, v0

    goto :goto_1

    :catch_0
    move-exception p0

    .line 7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw p1

    .line 8
    :cond_3
    :goto_1
    invoke-virtual {p0, p1}, Ljava/net/URI;->resolve(Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0

    return-object p0
.end method

.method public static createAbsoluteURL(Ljava/net/InetAddress;ILjava/net/URI;)Ljava/net/URL;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 13
    :try_start_0
    instance-of v0, p0, Ljava/net/Inet6Address;

    if-eqz v0, :cond_0

    .line 14
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "http://["

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "]:"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-static {v0, p2}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURL(Ljava/net/URL;Ljava/net/URI;)Ljava/net/URL;

    move-result-object p0

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    .line 15
    :cond_0
    instance-of v0, p0, Ljava/net/Inet4Address;

    if-eqz v0, :cond_1

    .line 16
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "http://"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ":"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-static {v0, p2}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURL(Ljava/net/URL;Ljava/net/URI;)Ljava/net/URL;

    move-result-object p0

    return-object p0

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "InetAddress is neither IPv4 nor IPv6: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :goto_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Address, port, and URI can not be converted to URL"

    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static createAbsoluteURL(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URL;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 11
    :try_start_0
    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0

    invoke-virtual {p0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Absolute URI can not be converted to URL"

    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static createAbsoluteURL(Ljava/net/URL;Ljava/lang/String;)Ljava/net/URL;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object p1

    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURL(Ljava/net/URL;Ljava/net/URI;)Ljava/net/URL;

    move-result-object p0

    return-object p0
.end method

.method public static createAbsoluteURL(Ljava/net/URL;Ljava/net/URI;)Ljava/net/URL;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    if-nez p0, :cond_1

    .line 2
    invoke-virtual {p1}, Ljava/net/URI;->isAbsolute()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Base URL is null and given URI is not absolute"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    if-nez p0, :cond_2

    .line 4
    invoke-virtual {p1}, Ljava/net/URI;->isAbsolute()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 5
    :try_start_0
    invoke-virtual {p1}, Ljava/net/URI;->toURL()Ljava/net/URL;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    .line 6
    :catch_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Base URL was null and given URI can\'t be converted to URL"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 7
    :cond_2
    :try_start_1
    invoke-virtual {p0}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object p0

    .line 8
    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createAbsoluteURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object p0

    :catch_1
    move-exception p0

    .line 10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Base URL is not an URI, or can\'t create absolute URI (null?), or absolute URI can not be converted to URL"

    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static createRelativePathURI(Ljava/net/URI;)Ljava/net/URI;
    .locals 3

    .line 1
    const-string v0, "Given"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lorg/teleal/common/util/URIUtil;->assertRelativeURI(Ljava/lang/String;Ljava/net/URI;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/net/URI;->normalize()Ljava/net/URI;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    const-string v0, "../"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, -0x1

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    add-int/lit8 v0, v0, 0x3

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    :goto_1
    const-string v0, "/"

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-static {p0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public static createRelativeURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/net/URI;->relativize(Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0

    return-object p0
.end method

.method public static createRelativeURI(Ljava/net/URI;Ljava/net/URL;)Ljava/net/URI;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 4
    :try_start_0
    invoke-virtual {p1}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object p1

    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createRelativeURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Can\'t convert full URL to URI"

    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static createRelativeURI(Ljava/net/URL;Ljava/net/URI;)Ljava/net/URI;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 6
    :try_start_0
    invoke-virtual {p0}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object p0

    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createRelativeURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Can\'t convert base URL to URI"

    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static createRelativeURI(Ljava/net/URL;Ljava/net/URL;)Ljava/net/URI;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object p0

    invoke-virtual {p1}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object p1

    invoke-static {p0, p1}, Lorg/teleal/common/util/URIUtil;->createRelativeURI(Ljava/net/URI;Ljava/net/URI;)Ljava/net/URI;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Can\'t convert base or full URL to URI"

    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static encodePart(Ljava/lang/String;Ljava/lang/String;Ljava/util/BitSet;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    mul-int/lit8 v3, v3, 0x3

    .line 14
    .line 15
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    array-length v3, p0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v3, :cond_3

    .line 25
    .line 26
    aget-char v5, p0, v4

    .line 27
    .line 28
    invoke-virtual {p2, v5}, Ljava/util/BitSet;->get(I)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_1
    invoke-static {v5}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v5, p1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    array-length v6, v5

    .line 47
    const/4 v7, 0x0

    .line 48
    :goto_1
    if-ge v7, v6, :cond_2

    .line 49
    .line 50
    aget-byte v8, v5, v7

    .line 51
    .line 52
    and-int/lit16 v8, v8, 0xff

    .line 53
    .line 54
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    new-array v9, v1, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v8, v9, v0

    .line 61
    .line 62
    const-string v8, "%%%1$02X"

    .line 63
    .line 64
    invoke-static {v8, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    add-int/2addr v7, v1

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    :goto_2
    add-int/2addr v4, v1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method public static encodePathParamName(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "UTF-8"

    .line 2
    .line 3
    sget-object v1, Lorg/teleal/common/util/URIUtil;->PATH_PARAM_NAME:Ljava/util/BitSet;

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Lorg/teleal/common/util/URIUtil;->encodePart(Ljava/lang/String;Ljava/lang/String;Ljava/util/BitSet;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public static encodePathParamValue(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "UTF-8"

    .line 2
    .line 3
    sget-object v1, Lorg/teleal/common/util/URIUtil;->PATH_PARAM_VALUE:Ljava/util/BitSet;

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Lorg/teleal/common/util/URIUtil;->encodePart(Ljava/lang/String;Ljava/lang/String;Ljava/util/BitSet;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public static encodePathSegment(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "UTF-8"

    .line 2
    .line 3
    sget-object v1, Lorg/teleal/common/util/URIUtil;->PATH_SEGMENT:Ljava/util/BitSet;

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Lorg/teleal/common/util/URIUtil;->encodePart(Ljava/lang/String;Ljava/lang/String;Ljava/util/BitSet;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public static encodeQueryNameOrValue(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "UTF-8"

    .line 2
    .line 3
    sget-object v1, Lorg/teleal/common/util/URIUtil;->QUERY:Ljava/util/BitSet;

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Lorg/teleal/common/util/URIUtil;->encodePart(Ljava/lang/String;Ljava/lang/String;Ljava/util/BitSet;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public static encodeQueryNameOrValueNoParen(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    :try_start_0
    const-string v1, "UTF-8"

    .line 4
    .line 5
    sget-object v2, Lorg/teleal/common/util/URIUtil;->QUERY:Ljava/util/BitSet;

    .line 6
    .line 7
    invoke-static {p0, v1, v2}, Lorg/teleal/common/util/URIUtil;->encodePart(Ljava/lang/String;Ljava/lang/String;Ljava/util/BitSet;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, "("

    .line 12
    .line 13
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, ")"

    .line 18
    .line 19
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    new-instance v0, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public static isAbsoluteURI(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/net/URI;->isAbsolute()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static percentDecode(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    :try_start_0
    const-string v0, "UTF-8"

    .line 7
    .line 8
    invoke-static {p0, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p0

    .line 13
    :catch_0
    move-exception p0

    .line 14
    new-instance v0, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static percentEncode(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    :try_start_0
    const-string v0, "UTF-8"

    .line 7
    .line 8
    invoke-static {p0, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p0

    .line 13
    :catch_0
    move-exception p0

    .line 14
    new-instance v0, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static toURI(Ljava/net/URL;)Ljava/net/URI;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public static toURL(Ljava/net/URI;)Ljava/net/URL;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method
