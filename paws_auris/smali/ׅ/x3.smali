.class public final Lׅ/x3;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public B:Ljava/lang/ref/WeakReference;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/x3;->В:I

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/vc1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/x3;->В:I

    .line 2
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lׅ/x3;->B:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/x3;->В:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    packed-switch v2, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, Lׅ/x3;->B:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lׅ/vc1;

    .line 18
    .line 19
    if-eqz v2, :cond_15

    .line 20
    .line 21
    iget-object v4, v2, Lׅ/vc1;->x:Landroid/util/SparseArray;

    .line 22
    .line 23
    iget-object v5, v2, Lׅ/vc1;->y:Lׅ/ad1;

    .line 24
    .line 25
    iget-object v6, v5, Lׅ/ad1;->К:Ljava/util/ArrayList;

    .line 26
    .line 27
    iget v7, v1, Landroid/os/Message;->what:I

    .line 28
    .line 29
    iget v8, v1, Landroid/os/Message;->arg1:I

    .line 30
    .line 31
    iget v9, v1, Landroid/os/Message;->arg2:I

    .line 32
    .line 33
    iget-object v10, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/os/Message;->peekData()Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v11, 0x0

    .line 40
    packed-switch v7, :pswitch_data_1

    .line 41
    .line 42
    .line 43
    goto/16 :goto_8

    .line 44
    .line 45
    :pswitch_0
    iget-object v1, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 46
    .line 47
    if-ne v1, v2, :cond_13

    .line 48
    .line 49
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    :cond_0
    if-ge v11, v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    add-int/lit8 v11, v11, 0x1

    .line 60
    .line 61
    check-cast v2, Lׅ/wc1;

    .line 62
    .line 63
    invoke-interface {v2}, Lׅ/wc1;->В()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-ne v4, v9, :cond_0

    .line 68
    .line 69
    move-object v12, v2

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const/4 v12, 0x0

    .line 72
    :goto_0
    iget-object v1, v5, Lׅ/ad1;->P:Lׅ/X;

    .line 73
    .line 74
    if-eqz v1, :cond_2

    .line 75
    .line 76
    instance-of v2, v12, Lׅ/ds0;

    .line 77
    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    move-object v2, v12

    .line 81
    check-cast v2, Lׅ/ds0;

    .line 82
    .line 83
    iget-object v1, v1, Lׅ/X;->A:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v1, Lׅ/bd1;

    .line 86
    .line 87
    iget-object v1, v1, Lׅ/bd1;->B:Lׅ/aa0;

    .line 88
    .line 89
    iget-object v4, v1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 90
    .line 91
    if-ne v4, v2, :cond_2

    .line 92
    .line 93
    invoke-virtual {v1}, Lׅ/aa0;->А()Lׅ/ns0;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    const/4 v4, 0x2

    .line 98
    invoke-virtual {v1, v2, v4, v3}, Lׅ/aa0;->y(Lׅ/ns0;IZ)V

    .line 99
    .line 100
    .line 101
    :cond_2
    if-eqz v12, :cond_13

    .line 102
    .line 103
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    invoke-interface {v12}, Lׅ/wc1;->B()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Lׅ/ad1;->K()V

    .line 110
    .line 111
    .line 112
    goto/16 :goto_8

    .line 113
    .line 114
    :pswitch_1
    if-eqz v10, :cond_3

    .line 115
    .line 116
    instance-of v1, v10, Landroid/os/Bundle;

    .line 117
    .line 118
    if-eqz v1, :cond_13

    .line 119
    .line 120
    :cond_3
    check-cast v10, Landroid/os/Bundle;

    .line 121
    .line 122
    iget v1, v2, Lׅ/vc1;->Х:I

    .line 123
    .line 124
    if-eqz v1, :cond_13

    .line 125
    .line 126
    const-string v1, "groupRoute"

    .line 127
    .line 128
    invoke-virtual {v10, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Landroid/os/Bundle;

    .line 133
    .line 134
    if-eqz v1, :cond_4

    .line 135
    .line 136
    new-instance v4, Lׅ/yr0;

    .line 137
    .line 138
    invoke-direct {v4, v1}, Lׅ/yr0;-><init>(Landroid/os/Bundle;)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    const/4 v4, 0x0

    .line 143
    :goto_1
    const-string v1, "dynamicRoutes"

    .line 144
    .line 145
    invoke-virtual {v10, v1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    new-instance v7, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 155
    .line 156
    .line 157
    move-result v8

    .line 158
    const/4 v10, 0x0

    .line 159
    :goto_2
    if-ge v10, v8, :cond_7

    .line 160
    .line 161
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v13

    .line 165
    add-int/lit8 v10, v10, 0x1

    .line 166
    .line 167
    check-cast v13, Landroid/os/Bundle;

    .line 168
    .line 169
    if-nez v13, :cond_5

    .line 170
    .line 171
    const/4 v12, 0x0

    .line 172
    goto :goto_4

    .line 173
    :cond_5
    const-string v14, "mrDescriptor"

    .line 174
    .line 175
    invoke-virtual {v13, v14}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    if-eqz v14, :cond_6

    .line 180
    .line 181
    new-instance v15, Lׅ/yr0;

    .line 182
    .line 183
    invoke-direct {v15, v14}, Lׅ/yr0;-><init>(Landroid/os/Bundle;)V

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    const/4 v15, 0x0

    .line 188
    :goto_3
    const-string v14, "selectionState"

    .line 189
    .line 190
    invoke-virtual {v13, v14, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 191
    .line 192
    .line 193
    move-result v14

    .line 194
    const-string v12, "isUnselectable"

    .line 195
    .line 196
    invoke-virtual {v13, v12, v11}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 197
    .line 198
    .line 199
    const-string v12, "isGroupable"

    .line 200
    .line 201
    invoke-virtual {v13, v12, v11}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 202
    .line 203
    .line 204
    const-string v12, "isTransferable"

    .line 205
    .line 206
    invoke-virtual {v13, v12, v11}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 207
    .line 208
    .line 209
    new-instance v12, Lׅ/bs0;

    .line 210
    .line 211
    invoke-direct {v12, v15, v14}, Lׅ/bs0;-><init>(Lׅ/yr0;I)V

    .line 212
    .line 213
    .line 214
    :goto_4
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_7
    iget-object v1, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 219
    .line 220
    if-ne v1, v2, :cond_15

    .line 221
    .line 222
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    :cond_8
    if-ge v11, v1, :cond_9

    .line 227
    .line 228
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    add-int/lit8 v11, v11, 0x1

    .line 233
    .line 234
    check-cast v2, Lׅ/wc1;

    .line 235
    .line 236
    invoke-interface {v2}, Lׅ/wc1;->В()I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-ne v3, v9, :cond_8

    .line 241
    .line 242
    move-object v12, v2

    .line 243
    goto :goto_5

    .line 244
    :cond_9
    const/4 v12, 0x0

    .line 245
    :goto_5
    instance-of v1, v12, Lׅ/yc1;

    .line 246
    .line 247
    if-eqz v1, :cond_15

    .line 248
    .line 249
    check-cast v12, Lׅ/yc1;

    .line 250
    .line 251
    invoke-virtual {v12, v4, v7}, Lׅ/cs0;->у(Lׅ/yr0;Ljava/util/ArrayList;)V

    .line 252
    .line 253
    .line 254
    goto/16 :goto_9

    .line 255
    .line 256
    :pswitch_2
    instance-of v1, v10, Landroid/os/Bundle;

    .line 257
    .line 258
    if-eqz v1, :cond_b

    .line 259
    .line 260
    check-cast v10, Landroid/os/Bundle;

    .line 261
    .line 262
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    check-cast v1, Lׅ/xc1;

    .line 267
    .line 268
    const-string v2, "routeId"

    .line 269
    .line 270
    invoke-virtual {v10, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_a

    .line 275
    .line 276
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->remove(I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1, v10}, Lׅ/xc1;->B(Landroid/os/Bundle;)V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_8

    .line 283
    .line 284
    :cond_a
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    const-string v1, "DynamicGroupRouteController is created without valid route id."

    .line 288
    .line 289
    invoke-static {v1, v10}, Lׅ/xc1;->В(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 290
    .line 291
    .line 292
    goto/16 :goto_8

    .line 293
    .line 294
    :cond_b
    const-string v1, "MediaRouteProviderProxy"

    .line 295
    .line 296
    const-string v2, "No further information on the dynamic group controller"

    .line 297
    .line 298
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 299
    .line 300
    .line 301
    goto/16 :goto_8

    .line 302
    .line 303
    :pswitch_3
    if-eqz v10, :cond_c

    .line 304
    .line 305
    instance-of v1, v10, Landroid/os/Bundle;

    .line 306
    .line 307
    if-eqz v1, :cond_13

    .line 308
    .line 309
    :cond_c
    check-cast v10, Landroid/os/Bundle;

    .line 310
    .line 311
    iget v1, v2, Lׅ/vc1;->Х:I

    .line 312
    .line 313
    if-eqz v1, :cond_13

    .line 314
    .line 315
    invoke-static {v10}, Lׅ/gs0;->В(Landroid/os/Bundle;)Lׅ/gs0;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    iget-object v3, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 320
    .line 321
    if-ne v3, v2, :cond_15

    .line 322
    .line 323
    invoke-virtual {v5, v1}, Lׅ/fs0;->Х(Lׅ/gs0;)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_9

    .line 327
    .line 328
    :pswitch_4
    if-eqz v10, :cond_d

    .line 329
    .line 330
    instance-of v2, v10, Landroid/os/Bundle;

    .line 331
    .line 332
    if-eqz v2, :cond_13

    .line 333
    .line 334
    :cond_d
    if-nez v1, :cond_e

    .line 335
    .line 336
    const/4 v12, 0x0

    .line 337
    goto :goto_6

    .line 338
    :cond_e
    const-string v2, "error"

    .line 339
    .line 340
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v12

    .line 344
    :goto_6
    check-cast v10, Landroid/os/Bundle;

    .line 345
    .line 346
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    check-cast v1, Lׅ/xc1;

    .line 351
    .line 352
    if-eqz v1, :cond_13

    .line 353
    .line 354
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->remove(I)V

    .line 355
    .line 356
    .line 357
    invoke-static {v12, v10}, Lׅ/xc1;->В(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 358
    .line 359
    .line 360
    goto/16 :goto_9

    .line 361
    .line 362
    :pswitch_5
    if-eqz v10, :cond_f

    .line 363
    .line 364
    instance-of v1, v10, Landroid/os/Bundle;

    .line 365
    .line 366
    if-eqz v1, :cond_13

    .line 367
    .line 368
    :cond_f
    check-cast v10, Landroid/os/Bundle;

    .line 369
    .line 370
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    check-cast v1, Lׅ/xc1;

    .line 375
    .line 376
    if-eqz v1, :cond_13

    .line 377
    .line 378
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->remove(I)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v1, v10}, Lׅ/xc1;->B(Landroid/os/Bundle;)V

    .line 382
    .line 383
    .line 384
    goto/16 :goto_9

    .line 385
    .line 386
    :pswitch_6
    if-eqz v10, :cond_10

    .line 387
    .line 388
    instance-of v1, v10, Landroid/os/Bundle;

    .line 389
    .line 390
    if-eqz v1, :cond_13

    .line 391
    .line 392
    :cond_10
    check-cast v10, Landroid/os/Bundle;

    .line 393
    .line 394
    iget v1, v2, Lׅ/vc1;->Х:I

    .line 395
    .line 396
    if-nez v1, :cond_13

    .line 397
    .line 398
    iget v1, v2, Lׅ/vc1;->X:I

    .line 399
    .line 400
    if-ne v8, v1, :cond_13

    .line 401
    .line 402
    if-lt v9, v3, :cond_13

    .line 403
    .line 404
    iput v11, v2, Lׅ/vc1;->X:I

    .line 405
    .line 406
    iput v9, v2, Lׅ/vc1;->Х:I

    .line 407
    .line 408
    invoke-static {v10}, Lׅ/gs0;->В(Landroid/os/Bundle;)Lׅ/gs0;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    iget-object v4, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 413
    .line 414
    if-ne v4, v2, :cond_11

    .line 415
    .line 416
    invoke-virtual {v5, v1}, Lׅ/fs0;->Х(Lׅ/gs0;)V

    .line 417
    .line 418
    .line 419
    :cond_11
    iget-object v1, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 420
    .line 421
    if-ne v1, v2, :cond_15

    .line 422
    .line 423
    iput-boolean v3, v5, Lׅ/ad1;->Р:Z

    .line 424
    .line 425
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    :goto_7
    if-ge v11, v1, :cond_12

    .line 430
    .line 431
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    check-cast v2, Lׅ/wc1;

    .line 436
    .line 437
    iget-object v3, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 438
    .line 439
    invoke-interface {v2, v3}, Lׅ/wc1;->А(Lׅ/vc1;)V

    .line 440
    .line 441
    .line 442
    add-int/lit8 v11, v11, 0x1

    .line 443
    .line 444
    goto :goto_7

    .line 445
    :cond_12
    iget-object v1, v5, Lׅ/fs0;->х:Lׅ/zr0;

    .line 446
    .line 447
    if-eqz v1, :cond_15

    .line 448
    .line 449
    iget-object v6, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 450
    .line 451
    iget v8, v6, Lׅ/vc1;->A:I

    .line 452
    .line 453
    add-int/lit8 v2, v8, 0x1

    .line 454
    .line 455
    iput v2, v6, Lׅ/vc1;->A:I

    .line 456
    .line 457
    iget-object v10, v1, Lׅ/zr0;->В:Landroid/os/Bundle;

    .line 458
    .line 459
    const/4 v11, 0x0

    .line 460
    const/16 v7, 0xa

    .line 461
    .line 462
    const/4 v9, 0x0

    .line 463
    invoke-virtual/range {v6 .. v11}, Lׅ/vc1;->B(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 464
    .line 465
    .line 466
    goto :goto_9

    .line 467
    :cond_13
    :goto_8
    sget v1, Lׅ/ad1;->р:I

    .line 468
    .line 469
    goto :goto_9

    .line 470
    :pswitch_7
    iget v1, v2, Lׅ/vc1;->X:I

    .line 471
    .line 472
    if-ne v8, v1, :cond_14

    .line 473
    .line 474
    iput v11, v2, Lׅ/vc1;->X:I

    .line 475
    .line 476
    iget-object v1, v5, Lׅ/ad1;->H:Lׅ/vc1;

    .line 477
    .line 478
    if-ne v1, v2, :cond_14

    .line 479
    .line 480
    invoke-virtual {v5}, Lׅ/ad1;->К()V

    .line 481
    .line 482
    .line 483
    :cond_14
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v1

    .line 487
    check-cast v1, Lׅ/xc1;

    .line 488
    .line 489
    if-eqz v1, :cond_15

    .line 490
    .line 491
    invoke-virtual {v4, v8}, Landroid/util/SparseArray;->remove(I)V

    .line 492
    .line 493
    .line 494
    const/4 v1, 0x0

    .line 495
    invoke-static {v1, v1}, Lׅ/xc1;->В(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 496
    .line 497
    .line 498
    :cond_15
    :goto_9
    :pswitch_8
    return-void

    .line 499
    :pswitch_9
    iget v2, v1, Landroid/os/Message;->what:I

    .line 500
    .line 501
    const/4 v4, -0x3

    .line 502
    if-eq v2, v4, :cond_17

    .line 503
    .line 504
    const/4 v4, -0x2

    .line 505
    if-eq v2, v4, :cond_17

    .line 506
    .line 507
    const/4 v4, -0x1

    .line 508
    if-eq v2, v4, :cond_17

    .line 509
    .line 510
    if-eq v2, v3, :cond_16

    .line 511
    .line 512
    goto :goto_a

    .line 513
    :cond_16
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 514
    .line 515
    check-cast v1, Landroid/content/DialogInterface;

    .line 516
    .line 517
    invoke-interface {v1}, Landroid/content/DialogInterface;->dismiss()V

    .line 518
    .line 519
    .line 520
    goto :goto_a

    .line 521
    :cond_17
    iget-object v2, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 522
    .line 523
    check-cast v2, Landroid/content/DialogInterface$OnClickListener;

    .line 524
    .line 525
    iget-object v3, v0, Lׅ/x3;->B:Ljava/lang/ref/WeakReference;

    .line 526
    .line 527
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v3

    .line 531
    check-cast v3, Landroid/content/DialogInterface;

    .line 532
    .line 533
    iget v1, v1, Landroid/os/Message;->what:I

    .line 534
    .line 535
    invoke-interface {v2, v3, v1}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 536
    .line 537
    .line 538
    :goto_a
    return-void

    .line 539
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
    .end packed-switch

    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_7
        :pswitch_8
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
