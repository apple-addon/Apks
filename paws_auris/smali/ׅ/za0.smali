.class public final Lׅ/za0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Ljava/util/HashMap;

.field public final А:Ljava/lang/String;

.field public final В:Ljava/util/HashMap;

.field public х:Lׅ/mz;


# direct methods
.method public constructor <init>()V
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Lׅ/za0;->В:Ljava/util/HashMap;

    .line 12
    .line 13
    new-instance v2, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, v0, Lׅ/za0;->B:Ljava/util/HashMap;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, v0, Lׅ/za0;->х:Lׅ/mz;

    .line 22
    .line 23
    const-string v3, "http://www.w3.org/1999/xhtml"

    .line 24
    .line 25
    iput-object v3, v0, Lׅ/za0;->А:Ljava/lang/String;

    .line 26
    .line 27
    const-string v3, "html"

    .line 28
    .line 29
    iput-object v3, v0, Lׅ/za0;->A:Ljava/lang/String;

    .line 30
    .line 31
    const/high16 v4, 0x40000000    # 2.0f

    .line 32
    .line 33
    const-string v5, "<pcdata>"

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-virtual {v0, v5, v6, v4, v6}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 37
    .line 38
    .line 39
    const-string v4, "<root>"

    .line 40
    .line 41
    const/high16 v7, -0x80000000

    .line 42
    .line 43
    invoke-virtual {v0, v4, v7, v6, v6}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 44
    .line 45
    .line 46
    const v8, 0x40008000    # 2.0078125f

    .line 47
    .line 48
    .line 49
    const/16 v9, 0x1000

    .line 50
    .line 51
    const-string v10, "a"

    .line 52
    .line 53
    invoke-virtual {v0, v10, v8, v9, v6}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 54
    .line 55
    .line 56
    const-string v8, "b"

    .line 57
    .line 58
    const v9, 0x40001000    # 2.0009766f

    .line 59
    .line 60
    .line 61
    const v11, 0x9000

    .line 62
    .line 63
    .line 64
    const/4 v12, 0x1

    .line 65
    invoke-virtual {v0, v8, v9, v11, v12}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 66
    .line 67
    .line 68
    const-string v13, "big"

    .line 69
    .line 70
    invoke-virtual {v0, v13, v9, v11, v12}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 71
    .line 72
    .line 73
    const-string v14, "blockquote"

    .line 74
    .line 75
    const v15, 0x40001004    # 2.0009775f

    .line 76
    .line 77
    .line 78
    const/4 v2, 0x4

    .line 79
    invoke-virtual {v0, v14, v15, v2, v6}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 80
    .line 81
    .line 82
    const/16 v7, 0x810

    .line 83
    .line 84
    const-string v2, "body"

    .line 85
    .line 86
    invoke-virtual {v0, v2, v15, v7, v6}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 87
    .line 88
    .line 89
    const-string v7, "br"

    .line 90
    .line 91
    invoke-virtual {v0, v7, v6, v11, v6}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 92
    .line 93
    .line 94
    const-string v6, "code"

    .line 95
    .line 96
    invoke-virtual {v0, v6, v9, v11, v12}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 97
    .line 98
    .line 99
    const-string v9, "dd"

    .line 100
    .line 101
    const/16 v11, 0x80

    .line 102
    .line 103
    const/4 v12, 0x0

    .line 104
    invoke-virtual {v0, v9, v15, v11, v12}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 105
    .line 106
    .line 107
    const/16 v11, 0x100c

    .line 108
    .line 109
    const-string v12, "del"

    .line 110
    .line 111
    move-object/from16 v20, v1

    .line 112
    .line 113
    const/4 v1, 0x1

    .line 114
    invoke-virtual {v0, v12, v15, v11, v1}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 115
    .line 116
    .line 117
    const-string v11, "dfn"

    .line 118
    .line 119
    move-object/from16 v17, v12

    .line 120
    .line 121
    const v12, 0x9000

    .line 122
    .line 123
    .line 124
    const v15, 0x40001000    # 2.0009766f

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v11, v15, v12, v1}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 128
    .line 129
    .line 130
    const-string v1, "dir"

    .line 131
    .line 132
    const/16 v12, 0x4000

    .line 133
    .line 134
    move-object/from16 v19, v11

    .line 135
    .line 136
    const/4 v11, 0x4

    .line 137
    const/4 v15, 0x0

    .line 138
    invoke-virtual {v0, v1, v12, v11, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 139
    .line 140
    .line 141
    const-string v12, "div"

    .line 142
    .line 143
    move-object/from16 v23, v1

    .line 144
    .line 145
    const v1, 0x40001004    # 2.0009775f

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v12, v1, v11, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 149
    .line 150
    .line 151
    const-string v1, "dl"

    .line 152
    .line 153
    move-object/from16 v24, v12

    .line 154
    .line 155
    const/16 v12, 0x80

    .line 156
    .line 157
    invoke-virtual {v0, v1, v12, v11, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 158
    .line 159
    .line 160
    const-string v11, "dt"

    .line 161
    .line 162
    move-object/from16 v25, v1

    .line 163
    .line 164
    const v1, 0x40001000    # 2.0009766f

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 168
    .line 169
    .line 170
    const-string v12, "font"

    .line 171
    .line 172
    move-object/from16 v22, v11

    .line 173
    .line 174
    const v11, 0x9000

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v12, v1, v11, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 178
    .line 179
    .line 180
    const-string v11, "h1"

    .line 181
    .line 182
    move-object/from16 v26, v12

    .line 183
    .line 184
    const/4 v12, 0x4

    .line 185
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 186
    .line 187
    .line 188
    move-object/from16 v27, v11

    .line 189
    .line 190
    const-string v11, "h2"

    .line 191
    .line 192
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 193
    .line 194
    .line 195
    move-object/from16 v28, v11

    .line 196
    .line 197
    const-string v11, "h3"

    .line 198
    .line 199
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 200
    .line 201
    .line 202
    move-object/from16 v29, v11

    .line 203
    .line 204
    const-string v11, "h4"

    .line 205
    .line 206
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 207
    .line 208
    .line 209
    move-object/from16 v30, v11

    .line 210
    .line 211
    const-string v11, "h5"

    .line 212
    .line 213
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 214
    .line 215
    .line 216
    move-object/from16 v31, v11

    .line 217
    .line 218
    const-string v11, "h6"

    .line 219
    .line 220
    invoke-virtual {v0, v11, v1, v12, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 221
    .line 222
    .line 223
    const-string v1, "head"

    .line 224
    .line 225
    const/16 v12, 0x400

    .line 226
    .line 227
    move-object/from16 v32, v11

    .line 228
    .line 229
    const/16 v11, 0x800

    .line 230
    .line 231
    invoke-virtual {v0, v1, v12, v11, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 232
    .line 233
    .line 234
    const-string v12, "hr"

    .line 235
    .line 236
    move-object/from16 v33, v1

    .line 237
    .line 238
    const/4 v1, 0x4

    .line 239
    invoke-virtual {v0, v12, v15, v1, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 240
    .line 241
    .line 242
    const/high16 v1, -0x80000000

    .line 243
    .line 244
    invoke-virtual {v0, v3, v11, v1, v15}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 245
    .line 246
    .line 247
    const-string v1, "i"

    .line 248
    .line 249
    move-object/from16 v16, v12

    .line 250
    .line 251
    const v11, 0x40001000    # 2.0009766f

    .line 252
    .line 253
    .line 254
    const/4 v12, 0x1

    .line 255
    const v15, 0x9000

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v1, v11, v15, v12}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 259
    .line 260
    .line 261
    const-string v12, "img"

    .line 262
    .line 263
    const/4 v11, 0x0

    .line 264
    invoke-virtual {v0, v12, v11, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 265
    .line 266
    .line 267
    const-string v15, "li"

    .line 268
    .line 269
    move-object/from16 v21, v1

    .line 270
    .line 271
    move-object/from16 v34, v12

    .line 272
    .line 273
    const/16 v1, 0x4000

    .line 274
    .line 275
    const v12, 0x40001004    # 2.0009775f

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v15, v12, v1, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 279
    .line 280
    .line 281
    const-string v12, "nobr"

    .line 282
    .line 283
    move-object/from16 v18, v15

    .line 284
    .line 285
    const v1, 0x40001000    # 2.0009766f

    .line 286
    .line 287
    .line 288
    const v15, 0x9000

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v12, v1, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 292
    .line 293
    .line 294
    const-string v15, "ol"

    .line 295
    .line 296
    move-object/from16 v36, v12

    .line 297
    .line 298
    const/4 v1, 0x4

    .line 299
    const/16 v12, 0x4000

    .line 300
    .line 301
    invoke-virtual {v0, v15, v12, v1, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 302
    .line 303
    .line 304
    const v12, 0x40101000

    .line 305
    .line 306
    .line 307
    const v1, 0x40004

    .line 308
    .line 309
    .line 310
    move-object/from16 v37, v15

    .line 311
    .line 312
    const-string v15, "p"

    .line 313
    .line 314
    invoke-virtual {v0, v15, v12, v1, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 315
    .line 316
    .line 317
    const-string v1, "pre"

    .line 318
    .line 319
    move-object/from16 v35, v15

    .line 320
    .line 321
    const v12, 0x40001000    # 2.0009766f

    .line 322
    .line 323
    .line 324
    const/4 v15, 0x4

    .line 325
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 326
    .line 327
    .line 328
    const-string v1, "s"

    .line 329
    .line 330
    const/4 v11, 0x1

    .line 331
    const v15, 0x9000

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 335
    .line 336
    .line 337
    const-string v1, "small"

    .line 338
    .line 339
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 340
    .line 341
    .line 342
    const-string v1, "span"

    .line 343
    .line 344
    const/4 v11, 0x0

    .line 345
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 346
    .line 347
    .line 348
    const-string v1, "strike"

    .line 349
    .line 350
    const/4 v11, 0x1

    .line 351
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 352
    .line 353
    .line 354
    const-string v1, "strong"

    .line 355
    .line 356
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 357
    .line 358
    .line 359
    const-string v1, "sub"

    .line 360
    .line 361
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 362
    .line 363
    .line 364
    const-string v1, "sup"

    .line 365
    .line 366
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 367
    .line 368
    .line 369
    const-string v1, "u"

    .line 370
    .line 371
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 372
    .line 373
    .line 374
    const-string v1, "ul"

    .line 375
    .line 376
    const/4 v11, 0x0

    .line 377
    const/16 v12, 0x4000

    .line 378
    .line 379
    const/4 v15, 0x4

    .line 380
    invoke-virtual {v0, v1, v12, v15, v11}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0, v5, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0, v3, v4}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v0, v10, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v0, v8, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v0, v13, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0, v14, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v2, v3}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v7, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0, v6, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    move-object/from16 v4, v25

    .line 411
    .line 412
    invoke-virtual {v0, v9, v4}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    move-object/from16 v5, v17

    .line 416
    .line 417
    invoke-virtual {v0, v5, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    move-object/from16 v5, v19

    .line 421
    .line 422
    invoke-virtual {v0, v5, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    move-object/from16 v5, v23

    .line 426
    .line 427
    invoke-virtual {v0, v5, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v5, v24

    .line 431
    .line 432
    invoke-virtual {v0, v5, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    move-object/from16 v5, v22

    .line 439
    .line 440
    invoke-virtual {v0, v5, v4}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    move-object/from16 v4, v26

    .line 444
    .line 445
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    move-object/from16 v4, v27

    .line 449
    .line 450
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    move-object/from16 v4, v28

    .line 454
    .line 455
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v4, v29

    .line 459
    .line 460
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    move-object/from16 v4, v30

    .line 464
    .line 465
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    move-object/from16 v4, v31

    .line 469
    .line 470
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    move-object/from16 v4, v32

    .line 474
    .line 475
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    move-object/from16 v4, v33

    .line 479
    .line 480
    invoke-virtual {v0, v4, v3}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    move-object/from16 v3, v16

    .line 484
    .line 485
    invoke-virtual {v0, v3, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    move-object/from16 v3, v21

    .line 489
    .line 490
    invoke-virtual {v0, v3, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    move-object/from16 v3, v34

    .line 494
    .line 495
    invoke-virtual {v0, v3, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    move-object/from16 v4, v18

    .line 499
    .line 500
    invoke-virtual {v0, v4, v1}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    move-object/from16 v4, v36

    .line 504
    .line 505
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    move-object/from16 v4, v37

    .line 509
    .line 510
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    move-object/from16 v4, v35

    .line 514
    .line 515
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    const-string v4, "pre"

    .line 519
    .line 520
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    const-string v4, "s"

    .line 524
    .line 525
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    const-string v4, "small"

    .line 529
    .line 530
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    const-string v4, "span"

    .line 534
    .line 535
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    const-string v4, "strike"

    .line 539
    .line 540
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    const-string v4, "strong"

    .line 544
    .line 545
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    const-string v4, "sub"

    .line 549
    .line 550
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    const-string v4, "sup"

    .line 554
    .line 555
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    const-string v4, "u"

    .line 559
    .line 560
    invoke-virtual {v0, v4, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v0, v1, v2}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v0, v3}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    .line 567
    .line 568
    .line 569
    move-result-object v1

    .line 570
    if-eqz v1, :cond_0

    .line 571
    .line 572
    iget-object v2, v1, Lׅ/mz;->X:Lׅ/v9;

    .line 573
    .line 574
    const-string v3, "align"

    .line 575
    .line 576
    const-string v4, "NMTOKEN"

    .line 577
    .line 578
    const/4 v5, 0x0

    .line 579
    invoke-virtual {v1, v2, v3, v4, v5}, Lׅ/mz;->А(Lׅ/v9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    const/16 v1, 0x26

    .line 583
    .line 584
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    const-string v2, "amp"

    .line 589
    .line 590
    move-object/from16 v3, v20

    .line 591
    .line 592
    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    const/16 v1, 0x3e

    .line 596
    .line 597
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    const-string v2, "gt"

    .line 602
    .line 603
    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    const/16 v1, 0x3c

    .line 607
    .line 608
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    const-string v2, "lt"

    .line 613
    .line 614
    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    const/16 v1, 0xa0

    .line 618
    .line 619
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    const-string v2, "nbsp"

    .line 624
    .line 625
    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    const/16 v1, 0x22

    .line 629
    .line 630
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 631
    .line 632
    .line 633
    move-result-object v1

    .line 634
    const-string v2, "quot"

    .line 635
    .line 636
    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    return-void

    .line 640
    :cond_0
    new-instance v1, Ljava/lang/Error;

    .line 641
    .line 642
    const-string v2, "Attribute align specified for unknown element type img"

    .line 643
    .line 644
    invoke-direct {v1, v2}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    throw v1
.end method


# virtual methods
.method public final B(Ljava/lang/String;)Lׅ/mz;
    .locals 1

    .line 1
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lׅ/za0;->B:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lׅ/mz;

    .line 14
    .line 15
    return-object p1
.end method

.method public final А(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iput-object v1, v0, Lׅ/mz;->x:Lׅ/mz;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/Error;

    .line 17
    .line 18
    const-string v1, "No parent "

    .line 19
    .line 20
    const-string v2, " for child "

    .line 21
    .line 22
    invoke-static {v1, p2, v2, p1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/Error;

    .line 31
    .line 32
    const-string v1, "No child "

    .line 33
    .line 34
    const-string v2, " for parent "

    .line 35
    .line 36
    invoke-static {v1, p1, v2, p2}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {v0, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method public final В(Ljava/lang/String;III)V
    .locals 1

    .line 1
    new-instance v0, Lׅ/mz;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lׅ/mz;->В:Ljava/lang/String;

    .line 7
    .line 8
    iput p2, v0, Lׅ/mz;->A:I

    .line 9
    .line 10
    iput p3, v0, Lׅ/mz;->х:I

    .line 11
    .line 12
    iput p4, v0, Lׅ/mz;->Х:I

    .line 13
    .line 14
    new-instance p2, Lׅ/v9;

    .line 15
    .line 16
    invoke-direct {p2}, Lׅ/v9;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, v0, Lׅ/mz;->X:Lׅ/v9;

    .line 20
    .line 21
    iput-object p0, v0, Lׅ/mz;->y:Lׅ/za0;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-virtual {v0, p1, p2}, Lׅ/mz;->В(Ljava/lang/String;Z)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iput-object p2, v0, Lׅ/mz;->B:Ljava/lang/String;

    .line 29
    .line 30
    const/16 p2, 0x3a

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Ljava/lang/String;->indexOf(I)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    const/4 p4, -0x1

    .line 37
    if-ne p2, p4, :cond_0

    .line 38
    .line 39
    move-object p2, p1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Ljava/lang/String;->intern()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    :goto_0
    iput-object p2, v0, Lׅ/mz;->А:Ljava/lang/String;

    .line 52
    .line 53
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p2, p0, Lׅ/za0;->B:Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    const/high16 p1, -0x80000000

    .line 65
    .line 66
    if-ne p3, p1, :cond_1

    .line 67
    .line 68
    iput-object v0, p0, Lׅ/za0;->х:Lׅ/mz;

    .line 69
    .line 70
    :cond_1
    return-void
.end method
