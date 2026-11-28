.class public final Lׅ/dg0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/a71;

.field public B:Lׅ/a71;

.field public K:Z

.field public X:Lׅ/a71;

.field public x:Ljava/util/HashMap;

.field public y:Z

.field public А:Lׅ/a71;

.field public В:I

.field public К:Z

.field public Х:Lׅ/a71;

.field public у:Lׅ/lc;

.field public х:Lׅ/a71;


# virtual methods
.method public final В(Landroid/content/Intent;)Landroid/content/Intent;
    .locals 13

    .line 1
    new-instance v0, Lׅ/ag0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lׅ/dg0;->X:Lׅ/a71;

    .line 16
    .line 17
    invoke-interface {v3, v2}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v4, "Component is not allowed: "

    .line 30
    .line 31
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    new-instance v2, Landroid/content/ComponentName;

    .line 38
    .line 39
    const-string v3, "android"

    .line 40
    .line 41
    const-string v4, "java.lang.Void"

    .line 42
    .line 43
    invoke-direct {v2, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    :goto_0
    invoke-virtual {p1}, Landroid/content/Intent;->getPackage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-object v3, p0, Lׅ/dg0;->Х:Lׅ/a71;

    .line 56
    .line 57
    invoke-interface {v3, v2}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const-string v3, "Package is not allowed: "

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    :goto_1
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 71
    .line 72
    .line 73
    :goto_2
    iget v2, p0, Lׅ/dg0;->В:I

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    or-int/2addr v2, v3

    .line 80
    iget v3, p0, Lׅ/dg0;->В:I

    .line 81
    .line 82
    if-ne v2, v3, :cond_3

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    and-int/2addr v2, v3

    .line 97
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 98
    .line 99
    .line 100
    new-instance v2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    const-string v3, "The intent contains flags that are not allowed: 0x"

    .line 103
    .line 104
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    iget v4, p0, Lׅ/dg0;->В:I

    .line 112
    .line 113
    not-int v4, v4

    .line 114
    and-int/2addr v3, v4

    .line 115
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    :goto_3
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    if-eqz v2, :cond_5

    .line 127
    .line 128
    iget-object v3, p0, Lׅ/dg0;->B:Lׅ/a71;

    .line 129
    .line 130
    invoke-interface {v3, v2}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_4

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_4
    const-string v3, "Action is not allowed: "

    .line 138
    .line 139
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_5
    :goto_4
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 144
    .line 145
    .line 146
    :goto_5
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    if-eqz v2, :cond_7

    .line 151
    .line 152
    iget-object v3, p0, Lׅ/dg0;->А:Lׅ/a71;

    .line 153
    .line 154
    invoke-interface {v3, v2}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_6

    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v4, "Data is not allowed: "

    .line 164
    .line 165
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    goto :goto_7

    .line 172
    :cond_7
    :goto_6
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 173
    .line 174
    .line 175
    :goto_7
    invoke-virtual {p1}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    if-eqz v2, :cond_9

    .line 180
    .line 181
    iget-object v3, p0, Lׅ/dg0;->A:Lׅ/a71;

    .line 182
    .line 183
    invoke-interface {v3, v2}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-eqz v3, :cond_8

    .line 188
    .line 189
    goto :goto_8

    .line 190
    :cond_8
    const-string v3, "Type is not allowed: "

    .line 191
    .line 192
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    goto :goto_9

    .line 196
    :cond_9
    :goto_8
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 201
    .line 202
    .line 203
    :goto_9
    invoke-virtual {p1}, Landroid/content/Intent;->getCategories()Ljava/util/Set;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    if-eqz v2, :cond_b

    .line 208
    .line 209
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-eqz v3, :cond_b

    .line 218
    .line 219
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Ljava/lang/String;

    .line 224
    .line 225
    iget-object v4, p0, Lׅ/dg0;->х:Lׅ/a71;

    .line 226
    .line 227
    invoke-interface {v4, v3}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    if-eqz v4, :cond_a

    .line 232
    .line 233
    invoke-virtual {v1, v3}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 234
    .line 235
    .line 236
    goto :goto_a

    .line 237
    :cond_a
    new-instance v4, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    const-string v5, "Category is not allowed: "

    .line 240
    .line 241
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    goto :goto_a

    .line 248
    :cond_b
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    const/4 v3, 0x0

    .line 253
    if-eqz v2, :cond_13

    .line 254
    .line 255
    invoke-virtual {v2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 264
    .line 265
    .line 266
    move-result v5

    .line 267
    if-eqz v5, :cond_13

    .line 268
    .line 269
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    check-cast v5, Ljava/lang/String;

    .line 274
    .line 275
    const-string v6, "android.intent.extra.STREAM"

    .line 276
    .line 277
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v6

    .line 281
    if-eqz v6, :cond_c

    .line 282
    .line 283
    iget v6, p0, Lׅ/dg0;->В:I

    .line 284
    .line 285
    and-int/lit8 v6, v6, 0x1

    .line 286
    .line 287
    if-nez v6, :cond_c

    .line 288
    .line 289
    goto :goto_b

    .line 290
    :cond_c
    const-string v6, "output"

    .line 291
    .line 292
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    if-eqz v6, :cond_d

    .line 297
    .line 298
    iget v6, p0, Lׅ/dg0;->В:I

    .line 299
    .line 300
    not-int v6, v6

    .line 301
    and-int/lit8 v6, v6, 0x3

    .line 302
    .line 303
    if-eqz v6, :cond_d

    .line 304
    .line 305
    goto :goto_b

    .line 306
    :cond_d
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    iget-object v7, p0, Lׅ/dg0;->x:Ljava/util/HashMap;

    .line 311
    .line 312
    invoke-virtual {v7, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    check-cast v7, Lׅ/a71;

    .line 317
    .line 318
    if-eqz v7, :cond_12

    .line 319
    .line 320
    invoke-interface {v7, v6}, Lׅ/a71;->test(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    if-eqz v7, :cond_12

    .line 325
    .line 326
    if-nez v6, :cond_e

    .line 327
    .line 328
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    invoke-virtual {v6, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    goto :goto_b

    .line 336
    :cond_e
    instance-of v7, v6, Landroid/os/Parcelable;

    .line 337
    .line 338
    if-eqz v7, :cond_f

    .line 339
    .line 340
    check-cast v6, Landroid/os/Parcelable;

    .line 341
    .line 342
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 343
    .line 344
    .line 345
    goto :goto_b

    .line 346
    :cond_f
    instance-of v7, v6, [Landroid/os/Parcelable;

    .line 347
    .line 348
    if-eqz v7, :cond_10

    .line 349
    .line 350
    check-cast v6, [Landroid/os/Parcelable;

    .line 351
    .line 352
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 353
    .line 354
    .line 355
    goto :goto_b

    .line 356
    :cond_10
    instance-of v7, v6, Ljava/io/Serializable;

    .line 357
    .line 358
    if-eqz v7, :cond_11

    .line 359
    .line 360
    check-cast v6, Ljava/io/Serializable;

    .line 361
    .line 362
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 363
    .line 364
    .line 365
    goto :goto_b

    .line 366
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 367
    .line 368
    new-instance v0, Ljava/lang/StringBuilder;

    .line 369
    .line 370
    const-string v1, "Unsupported type "

    .line 371
    .line 372
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw p1

    .line 390
    :cond_12
    new-instance v7, Ljava/lang/StringBuilder;

    .line 391
    .line 392
    const-string v8, "Extra is not allowed. Key: "

    .line 393
    .line 394
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    const-string v5, ". Value: "

    .line 401
    .line 402
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    goto/16 :goto_b

    .line 409
    .line 410
    :cond_13
    iget-boolean v2, p0, Lׅ/dg0;->y:Z

    .line 411
    .line 412
    iget-object v4, p0, Lׅ/dg0;->у:Lׅ/lc;

    .line 413
    .line 414
    invoke-virtual {p1}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    if-nez v5, :cond_14

    .line 419
    .line 420
    goto/16 :goto_12

    .line 421
    .line 422
    :cond_14
    const/4 v6, 0x0

    .line 423
    move-object v7, v3

    .line 424
    :goto_c
    invoke-virtual {v5}, Landroid/content/ClipData;->getItemCount()I

    .line 425
    .line 426
    .line 427
    move-result v8

    .line 428
    if-ge v6, v8, :cond_20

    .line 429
    .line 430
    invoke-virtual {v5, v6}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 431
    .line 432
    .line 433
    move-result-object v8

    .line 434
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 435
    .line 436
    const/16 v10, 0x1f

    .line 437
    .line 438
    if-lt v9, v10, :cond_15

    .line 439
    .line 440
    invoke-static {v6, v8, v0}, Lׅ/bg0;->В(ILandroid/content/ClipData$Item;Lׅ/ag0;)V

    .line 441
    .line 442
    .line 443
    goto :goto_d

    .line 444
    :cond_15
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getHtmlText()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    if-nez v9, :cond_16

    .line 449
    .line 450
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getIntent()Landroid/content/Intent;

    .line 451
    .line 452
    .line 453
    move-result-object v9

    .line 454
    if-eqz v9, :cond_17

    .line 455
    .line 456
    :cond_16
    new-instance v9, Ljava/lang/StringBuilder;

    .line 457
    .line 458
    const-string v10, "ClipData item at position "

    .line 459
    .line 460
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    const-string v10, " contains htmlText, textLinks or intent: "

    .line 467
    .line 468
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    :cond_17
    :goto_d
    if-eqz v2, :cond_18

    .line 475
    .line 476
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 477
    .line 478
    .line 479
    move-result-object v9

    .line 480
    goto :goto_e

    .line 481
    :cond_18
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 482
    .line 483
    .line 484
    move-result-object v9

    .line 485
    if-eqz v9, :cond_19

    .line 486
    .line 487
    const-string v9, "Item text cannot contain value. Item position: "

    .line 488
    .line 489
    const-string v10, ". Text: "

    .line 490
    .line 491
    invoke-static {v6, v9, v10}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    move-result-object v9

    .line 495
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 496
    .line 497
    .line 498
    move-result-object v10

    .line 499
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    :cond_19
    move-object v9, v3

    .line 503
    :goto_e
    const-string v10, ". URI: "

    .line 504
    .line 505
    const-string v11, "Item URI is not allowed. Item position: "

    .line 506
    .line 507
    if-nez v4, :cond_1a

    .line 508
    .line 509
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 510
    .line 511
    .line 512
    move-result-object v12

    .line 513
    if-eqz v12, :cond_1b

    .line 514
    .line 515
    invoke-static {v6, v11, v10}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    move-result-object v10

    .line 519
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 520
    .line 521
    .line 522
    move-result-object v8

    .line 523
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    goto :goto_f

    .line 527
    :cond_1a
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 528
    .line 529
    .line 530
    move-result-object v12

    .line 531
    if-eqz v12, :cond_1c

    .line 532
    .line 533
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 534
    .line 535
    .line 536
    new-instance v12, Ljava/lang/StringBuilder;

    .line 537
    .line 538
    invoke-direct {v12, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 548
    .line 549
    .line 550
    move-result-object v8

    .line 551
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    :cond_1b
    :goto_f
    move-object v8, v3

    .line 555
    goto :goto_10

    .line 556
    :cond_1c
    invoke-virtual {v8}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 557
    .line 558
    .line 559
    move-result-object v8

    .line 560
    :goto_10
    if-nez v9, :cond_1d

    .line 561
    .line 562
    if-eqz v8, :cond_1f

    .line 563
    .line 564
    :cond_1d
    if-nez v7, :cond_1e

    .line 565
    .line 566
    new-instance v7, Landroid/content/ClipData;

    .line 567
    .line 568
    invoke-virtual {v5}, Landroid/content/ClipData;->getDescription()Landroid/content/ClipDescription;

    .line 569
    .line 570
    .line 571
    move-result-object v10

    .line 572
    new-instance v11, Landroid/content/ClipData$Item;

    .line 573
    .line 574
    invoke-direct {v11, v9, v3, v8}, Landroid/content/ClipData$Item;-><init>(Ljava/lang/CharSequence;Landroid/content/Intent;Landroid/net/Uri;)V

    .line 575
    .line 576
    .line 577
    invoke-direct {v7, v10, v11}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 578
    .line 579
    .line 580
    goto :goto_11

    .line 581
    :cond_1e
    new-instance v10, Landroid/content/ClipData$Item;

    .line 582
    .line 583
    invoke-direct {v10, v9, v3, v8}, Landroid/content/ClipData$Item;-><init>(Ljava/lang/CharSequence;Landroid/content/Intent;Landroid/net/Uri;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v7, v10}, Landroid/content/ClipData;->addItem(Landroid/content/ClipData$Item;)V

    .line 587
    .line 588
    .line 589
    :cond_1f
    :goto_11
    add-int/lit8 v6, v6, 0x1

    .line 590
    .line 591
    goto/16 :goto_c

    .line 592
    .line 593
    :cond_20
    if-eqz v7, :cond_21

    .line 594
    .line 595
    invoke-virtual {v1, v7}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 596
    .line 597
    .line 598
    :cond_21
    :goto_12
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 599
    .line 600
    const/16 v2, 0x1d

    .line 601
    .line 602
    if-lt v0, v2, :cond_23

    .line 603
    .line 604
    iget-boolean v0, p0, Lׅ/dg0;->К:Z

    .line 605
    .line 606
    if-eqz v0, :cond_22

    .line 607
    .line 608
    invoke-static {p1}, Lׅ/t8;->A(Landroid/content/Intent;)Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    invoke-static {v0, v1}, Lׅ/t8;->P(Ljava/lang/String;Landroid/content/Intent;)V

    .line 613
    .line 614
    .line 615
    goto :goto_13

    .line 616
    :cond_22
    invoke-static {p1}, Lׅ/t8;->A(Landroid/content/Intent;)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    if-eqz v0, :cond_23

    .line 621
    .line 622
    new-instance v0, Ljava/lang/StringBuilder;

    .line 623
    .line 624
    const-string v2, "Identifier is not allowed: "

    .line 625
    .line 626
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    invoke-static {p1}, Lׅ/t8;->A(Landroid/content/Intent;)Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 634
    .line 635
    .line 636
    :cond_23
    :goto_13
    invoke-virtual {p1}, Landroid/content/Intent;->getSelector()Landroid/content/Intent;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    if-eqz v0, :cond_24

    .line 641
    .line 642
    new-instance v0, Ljava/lang/StringBuilder;

    .line 643
    .line 644
    const-string v2, "Selector is not allowed: "

    .line 645
    .line 646
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {p1}, Landroid/content/Intent;->getSelector()Landroid/content/Intent;

    .line 650
    .line 651
    .line 652
    move-result-object v2

    .line 653
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    :cond_24
    iget-boolean v0, p0, Lׅ/dg0;->K:Z

    .line 657
    .line 658
    if-eqz v0, :cond_25

    .line 659
    .line 660
    invoke-virtual {p1}, Landroid/content/Intent;->getSourceBounds()Landroid/graphics/Rect;

    .line 661
    .line 662
    .line 663
    move-result-object p1

    .line 664
    invoke-virtual {v1, p1}, Landroid/content/Intent;->setSourceBounds(Landroid/graphics/Rect;)V

    .line 665
    .line 666
    .line 667
    return-object v1

    .line 668
    :cond_25
    invoke-virtual {p1}, Landroid/content/Intent;->getSourceBounds()Landroid/graphics/Rect;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    if-eqz v0, :cond_26

    .line 673
    .line 674
    new-instance v0, Ljava/lang/StringBuilder;

    .line 675
    .line 676
    const-string v2, "SourceBounds is not allowed: "

    .line 677
    .line 678
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {p1}, Landroid/content/Intent;->getSourceBounds()Landroid/graphics/Rect;

    .line 682
    .line 683
    .line 684
    move-result-object p1

    .line 685
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    :cond_26
    return-object v1
.end method
