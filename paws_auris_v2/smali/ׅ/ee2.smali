.class public abstract Lׅ/ee2;
.super Lׅ/de0;
.source "_"


# instance fields
.field public final synthetic х:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ee2;->х:I

    .line 2
    .line 3
    const/4 p2, 0x4

    .line 4
    invoke-direct {p0, p1, p2}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final k0(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 7

    .line 1
    iget v0, p0, Lׅ/ee2;->х:I

    .line 2
    .line 3
    const v1, 0xbdfcb8

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x5

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const-string v0, "There is no default route.  The media router has not yet been fully initialized."

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    packed-switch p1, :pswitch_data_1

    .line 16
    .line 17
    .line 18
    goto/16 :goto_7

    .line 19
    .line 20
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 25
    .line 26
    .line 27
    move-object p2, p0

    .line 28
    check-cast p2, Lׅ/qh2;

    .line 29
    .line 30
    iget-object p2, p2, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lׅ/ur0;->y(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 39
    .line 40
    .line 41
    :goto_0
    const/4 v3, 0x1

    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :pswitch_1
    move-object p1, p0

    .line 45
    check-cast p1, Lׅ/qh2;

    .line 46
    .line 47
    iget-object p1, p1, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lׅ/ur0;->B()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p1, p1, Lׅ/q80;->C:Lׅ/tr0;

    .line 60
    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    invoke-static {}, Lׅ/ur0;->х()Lׅ/tr0;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iget-object p2, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 68
    .line 69
    iget-object p1, p1, Lׅ/tr0;->А:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_0

    .line 76
    .line 77
    const/4 v3, 0x1

    .line 78
    :cond_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 79
    .line 80
    .line 81
    sget p1, Lׅ/wi2;->В:I

    .line 82
    .line 83
    invoke-virtual {p3, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :pswitch_2
    move-object p1, p0

    .line 88
    check-cast p1, Lׅ/qh2;

    .line 89
    .line 90
    iget-object p2, p1, Lׅ/qh2;->x:Ljava/util/HashMap;

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_2

    .line 105
    .line 106
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Ljava/util/Set;

    .line 111
    .line 112
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_1

    .line 121
    .line 122
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Lׅ/or0;

    .line 127
    .line 128
    iget-object v3, p1, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 129
    .line 130
    invoke-virtual {v3, v2}, Lׅ/ur0;->X(Lׅ/or0;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    invoke-virtual {p2}, Ljava/util/HashMap;->clear()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :pswitch_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p3, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :pswitch_4
    move-object p1, p0

    .line 149
    check-cast p1, Lׅ/qh2;

    .line 150
    .line 151
    iget-object p1, p1, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lׅ/ur0;->х()Lׅ/tr0;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    iget-object p1, p1, Lׅ/tr0;->А:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 174
    .line 175
    .line 176
    move-object p2, p0

    .line 177
    check-cast p2, Lׅ/qh2;

    .line 178
    .line 179
    iget-object p2, p2, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 180
    .line 181
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-static {}, Lׅ/ur0;->B()V

    .line 185
    .line 186
    .line 187
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    iget-object p2, p2, Lׅ/q80;->y:Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    const/4 v1, 0x0

    .line 198
    :cond_3
    if-ge v1, v0, :cond_4

    .line 199
    .line 200
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    add-int/lit8 v1, v1, 0x1

    .line 205
    .line 206
    check-cast v2, Lׅ/tr0;

    .line 207
    .line 208
    iget-object v6, v2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_3

    .line 215
    .line 216
    iget-object v5, v2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 217
    .line 218
    :cond_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 219
    .line 220
    .line 221
    if-nez v5, :cond_5

    .line 222
    .line 223
    invoke-virtual {p3, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 224
    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :cond_5
    invoke-virtual {p3, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v5, p3, v4}, Landroid/os/Bundle;->writeToParcel(Landroid/os/Parcel;I)V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :pswitch_6
    move-object p1, p0

    .line 237
    check-cast p1, Lׅ/qh2;

    .line 238
    .line 239
    iget-object p1, p1, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 240
    .line 241
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lׅ/ur0;->B()V

    .line 245
    .line 246
    .line 247
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    iget-object p1, p1, Lׅ/q80;->o:Lׅ/tr0;

    .line 252
    .line 253
    if-eqz p1, :cond_6

    .line 254
    .line 255
    invoke-static {}, Lׅ/ur0;->х()Lׅ/tr0;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    iget-object p2, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 260
    .line 261
    iget-object p1, p1, Lׅ/tr0;->А:Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 268
    .line 269
    .line 270
    sget p2, Lׅ/wi2;->В:I

    .line 271
    .line 272
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_0

    .line 276
    .line 277
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 278
    .line 279
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw p1

    .line 283
    :pswitch_7
    move-object p1, p0

    .line 284
    check-cast p1, Lׅ/qh2;

    .line 285
    .line 286
    iget-object p1, p1, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 287
    .line 288
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    invoke-static {}, Lׅ/ur0;->B()V

    .line 292
    .line 293
    .line 294
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    iget-object p1, p1, Lׅ/q80;->o:Lׅ/tr0;

    .line 299
    .line 300
    if-eqz p1, :cond_7

    .line 301
    .line 302
    invoke-virtual {p1, v4}, Lׅ/tr0;->K(Z)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 306
    .line 307
    .line 308
    goto/16 :goto_0

    .line 309
    .line 310
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 311
    .line 312
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw p1

    .line 316
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 321
    .line 322
    .line 323
    move-object p2, p0

    .line 324
    check-cast p2, Lׅ/qh2;

    .line 325
    .line 326
    sget-object v0, Lׅ/qh2;->Н:Lׅ/zm0;

    .line 327
    .line 328
    new-array v1, v4, [Ljava/lang/Object;

    .line 329
    .line 330
    aput-object p1, v1, v3

    .line 331
    .line 332
    const-string v2, "select route with routeId = %s"

    .line 333
    .line 334
    invoke-virtual {v0, v2, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    iget-object p2, p2, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 338
    .line 339
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 340
    .line 341
    .line 342
    invoke-static {}, Lׅ/ur0;->B()V

    .line 343
    .line 344
    .line 345
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    iget-object p2, p2, Lׅ/q80;->y:Ljava/util/ArrayList;

    .line 350
    .line 351
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    const/4 v2, 0x0

    .line 356
    :cond_8
    if-ge v2, v1, :cond_9

    .line 357
    .line 358
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    add-int/lit8 v2, v2, 0x1

    .line 363
    .line 364
    check-cast v5, Lׅ/tr0;

    .line 365
    .line 366
    iget-object v6, v5, Lׅ/tr0;->А:Ljava/lang/String;

    .line 367
    .line 368
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v6

    .line 372
    if-eqz v6, :cond_8

    .line 373
    .line 374
    new-array p1, v3, [Ljava/lang/Object;

    .line 375
    .line 376
    const-string p2, "media route is found and selected"

    .line 377
    .line 378
    invoke-virtual {v0, p2, p1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5, v4}, Lׅ/tr0;->K(Z)V

    .line 382
    .line 383
    .line 384
    :cond_9
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 385
    .line 386
    .line 387
    goto/16 :goto_0

    .line 388
    .line 389
    :pswitch_9
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 390
    .line 391
    invoke-static {p2, p1}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    check-cast p1, Landroid/os/Bundle;

    .line 396
    .line 397
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 402
    .line 403
    .line 404
    move-object p2, p0

    .line 405
    check-cast p2, Lׅ/qh2;

    .line 406
    .line 407
    invoke-static {p1}, Lׅ/nr0;->B(Landroid/os/Bundle;)Lׅ/nr0;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    if-nez p1, :cond_a

    .line 412
    .line 413
    goto :goto_2

    .line 414
    :cond_a
    iget-object p2, p2, Lׅ/qh2;->Х:Lׅ/ur0;

    .line 415
    .line 416
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 417
    .line 418
    .line 419
    invoke-static {p1, v0}, Lׅ/ur0;->Х(Lׅ/nr0;I)Z

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 424
    .line 425
    .line 426
    invoke-virtual {p3, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 427
    .line 428
    .line 429
    goto/16 :goto_0

    .line 430
    .line 431
    :pswitch_a
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 432
    .line 433
    invoke-static {p2, p1}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    check-cast p1, Landroid/os/Bundle;

    .line 438
    .line 439
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 440
    .line 441
    .line 442
    move-object p2, p0

    .line 443
    check-cast p2, Lׅ/qh2;

    .line 444
    .line 445
    invoke-static {p1}, Lׅ/nr0;->B(Landroid/os/Bundle;)Lׅ/nr0;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    if-nez p1, :cond_b

    .line 450
    .line 451
    goto :goto_3

    .line 452
    :cond_b
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    if-ne v0, v1, :cond_c

    .line 461
    .line 462
    invoke-virtual {p2, p1}, Lׅ/qh2;->o0(Lׅ/nr0;)V

    .line 463
    .line 464
    .line 465
    goto :goto_3

    .line 466
    :cond_c
    new-instance v0, Lׅ/fd;

    .line 467
    .line 468
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    invoke-direct {v0, v1, v2}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 473
    .line 474
    .line 475
    new-instance v1, Lׅ/xj2;

    .line 476
    .line 477
    const/16 v2, 0x12

    .line 478
    .line 479
    invoke-direct {v1, p2, v2, p1}, Lׅ/xj2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 483
    .line 484
    .line 485
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_0

    .line 489
    .line 490
    :pswitch_b
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 491
    .line 492
    invoke-static {p2, p1}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 493
    .line 494
    .line 495
    move-result-object p1

    .line 496
    check-cast p1, Landroid/os/Bundle;

    .line 497
    .line 498
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 503
    .line 504
    .line 505
    move-object p2, p0

    .line 506
    check-cast p2, Lׅ/qh2;

    .line 507
    .line 508
    invoke-static {p1}, Lׅ/nr0;->B(Landroid/os/Bundle;)Lׅ/nr0;

    .line 509
    .line 510
    .line 511
    move-result-object p1

    .line 512
    if-nez p1, :cond_d

    .line 513
    .line 514
    goto :goto_4

    .line 515
    :cond_d
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    if-ne v1, v3, :cond_e

    .line 524
    .line 525
    invoke-virtual {p2, p1, v0}, Lׅ/qh2;->n0(Lׅ/nr0;I)V

    .line 526
    .line 527
    .line 528
    goto :goto_4

    .line 529
    :cond_e
    new-instance v1, Lׅ/fd;

    .line 530
    .line 531
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    invoke-direct {v1, v3, v2}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 536
    .line 537
    .line 538
    new-instance v3, Lׅ/h2;

    .line 539
    .line 540
    invoke-direct {v3, v0, v2, p2, p1}, Lׅ/h2;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 544
    .line 545
    .line 546
    :goto_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 547
    .line 548
    .line 549
    goto/16 :goto_0

    .line 550
    .line 551
    :pswitch_c
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 552
    .line 553
    invoke-static {p2, p1}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 554
    .line 555
    .line 556
    move-result-object p1

    .line 557
    check-cast p1, Landroid/os/Bundle;

    .line 558
    .line 559
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    if-nez v0, :cond_f

    .line 564
    .line 565
    goto :goto_5

    .line 566
    :cond_f
    const-string v1, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback"

    .line 567
    .line 568
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    instance-of v3, v2, Lׅ/qf2;

    .line 573
    .line 574
    if-eqz v3, :cond_10

    .line 575
    .line 576
    move-object v5, v2

    .line 577
    check-cast v5, Lׅ/qf2;

    .line 578
    .line 579
    goto :goto_5

    .line 580
    :cond_10
    new-instance v5, Lׅ/qf2;

    .line 581
    .line 582
    invoke-direct {v5, v0, v1, v4}, Lׅ/kc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 583
    .line 584
    .line 585
    :goto_5
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 586
    .line 587
    .line 588
    move-object p2, p0

    .line 589
    check-cast p2, Lׅ/qh2;

    .line 590
    .line 591
    invoke-static {p1}, Lׅ/nr0;->B(Landroid/os/Bundle;)Lׅ/nr0;

    .line 592
    .line 593
    .line 594
    move-result-object p1

    .line 595
    if-nez p1, :cond_11

    .line 596
    .line 597
    goto :goto_6

    .line 598
    :cond_11
    iget-object v0, p2, Lׅ/qh2;->x:Ljava/util/HashMap;

    .line 599
    .line 600
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    move-result v1

    .line 604
    if-nez v1, :cond_12

    .line 605
    .line 606
    new-instance v1, Ljava/util/HashSet;

    .line 607
    .line 608
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    :cond_12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object p1

    .line 618
    check-cast p1, Ljava/util/Set;

    .line 619
    .line 620
    new-instance v0, Lׅ/eg2;

    .line 621
    .line 622
    iget-object v1, p2, Lׅ/qh2;->y:Lׅ/zh2;

    .line 623
    .line 624
    invoke-direct {v0, v5, p2, v1}, Lׅ/eg2;-><init>(Lׅ/qf2;Lׅ/qh2;Lׅ/zh2;)V

    .line 625
    .line 626
    .line 627
    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    :goto_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 631
    .line 632
    .line 633
    goto/16 :goto_0

    .line 634
    .line 635
    :goto_7
    return v3

    .line 636
    :pswitch_d
    if-eq p1, v4, :cond_1b

    .line 637
    .line 638
    const/4 p2, 0x2

    .line 639
    if-eq p1, p2, :cond_19

    .line 640
    .line 641
    const/4 v0, 0x3

    .line 642
    if-eq p1, v0, :cond_14

    .line 643
    .line 644
    const/4 p2, 0x4

    .line 645
    if-eq p1, p2, :cond_13

    .line 646
    .line 647
    goto/16 :goto_b

    .line 648
    .line 649
    :cond_13
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 650
    .line 651
    .line 652
    invoke-virtual {p3, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 653
    .line 654
    .line 655
    :goto_8
    const/4 v3, 0x1

    .line 656
    goto/16 :goto_b

    .line 657
    .line 658
    :cond_14
    move-object p1, p0

    .line 659
    check-cast p1, Lׅ/ie2;

    .line 660
    .line 661
    sget-object v0, Lׅ/ie2;->x:Lׅ/zm0;

    .line 662
    .line 663
    new-array v1, v3, [Ljava/lang/Object;

    .line 664
    .line 665
    iget-object v5, v0, Lׅ/zm0;->В:Ljava/lang/String;

    .line 666
    .line 667
    const-string v6, "onAppEnteredBackground"

    .line 668
    .line 669
    invoke-virtual {v0, v6, v1}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    invoke-static {v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 674
    .line 675
    .line 676
    iput p2, p1, Lׅ/ie2;->X:I

    .line 677
    .line 678
    iget-object p1, p1, Lׅ/ie2;->Х:Ljava/util/Set;

    .line 679
    .line 680
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 681
    .line 682
    .line 683
    move-result-object p1

    .line 684
    :cond_15
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 685
    .line 686
    .line 687
    move-result p2

    .line 688
    if-eqz p2, :cond_18

    .line 689
    .line 690
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object p2

    .line 694
    check-cast p2, Lׅ/vg2;

    .line 695
    .line 696
    iget-object p2, p2, Lׅ/vg2;->В:Lׅ/zg2;

    .line 697
    .line 698
    sget-object v0, Lׅ/zg2;->K:Lׅ/zm0;

    .line 699
    .line 700
    const-string v1, "Stopping RouteDiscovery."

    .line 701
    .line 702
    new-array v5, v3, [Ljava/lang/Object;

    .line 703
    .line 704
    invoke-virtual {v0, v1, v5}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 705
    .line 706
    .line 707
    iget-object v0, p2, Lׅ/zg2;->X:Ljava/util/Map;

    .line 708
    .line 709
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 710
    .line 711
    .line 712
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 717
    .line 718
    .line 719
    move-result-object v1

    .line 720
    if-ne v0, v1, :cond_17

    .line 721
    .line 722
    iget-object v0, p2, Lׅ/zg2;->y:Lׅ/ka1;

    .line 723
    .line 724
    iget-object v1, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 725
    .line 726
    check-cast v1, Lׅ/ur0;

    .line 727
    .line 728
    if-nez v1, :cond_16

    .line 729
    .line 730
    iget-object v1, v0, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 731
    .line 732
    check-cast v1, Landroid/content/Context;

    .line 733
    .line 734
    invoke-static {v1}, Lׅ/ur0;->A(Landroid/content/Context;)Lׅ/ur0;

    .line 735
    .line 736
    .line 737
    move-result-object v1

    .line 738
    iput-object v1, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 739
    .line 740
    :cond_16
    iget-object v0, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 741
    .line 742
    check-cast v0, Lׅ/ur0;

    .line 743
    .line 744
    if-eqz v0, :cond_15

    .line 745
    .line 746
    invoke-virtual {v0, p2}, Lׅ/ur0;->X(Lׅ/or0;)V

    .line 747
    .line 748
    .line 749
    goto :goto_9

    .line 750
    :cond_17
    new-instance v0, Lׅ/fd;

    .line 751
    .line 752
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 753
    .line 754
    .line 755
    move-result-object v1

    .line 756
    invoke-direct {v0, v1, v2}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 757
    .line 758
    .line 759
    new-instance v1, Lׅ/jg2;

    .line 760
    .line 761
    invoke-direct {v1, p2, v3}, Lׅ/jg2;-><init>(Lׅ/zg2;I)V

    .line 762
    .line 763
    .line 764
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 765
    .line 766
    .line 767
    goto :goto_9

    .line 768
    :cond_18
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 769
    .line 770
    .line 771
    goto :goto_8

    .line 772
    :cond_19
    move-object p1, p0

    .line 773
    check-cast p1, Lׅ/ie2;

    .line 774
    .line 775
    sget-object p2, Lׅ/ie2;->x:Lׅ/zm0;

    .line 776
    .line 777
    new-array v0, v3, [Ljava/lang/Object;

    .line 778
    .line 779
    iget-object v1, p2, Lׅ/zm0;->В:Ljava/lang/String;

    .line 780
    .line 781
    const-string v2, "onAppEnteredForeground"

    .line 782
    .line 783
    invoke-virtual {p2, v2, v0}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object p2

    .line 787
    invoke-static {v1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 788
    .line 789
    .line 790
    iput v4, p1, Lׅ/ie2;->X:I

    .line 791
    .line 792
    iget-object p1, p1, Lׅ/ie2;->Х:Ljava/util/Set;

    .line 793
    .line 794
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 795
    .line 796
    .line 797
    move-result-object p1

    .line 798
    :goto_a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 799
    .line 800
    .line 801
    move-result p2

    .line 802
    if-eqz p2, :cond_1a

    .line 803
    .line 804
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object p2

    .line 808
    check-cast p2, Lׅ/vg2;

    .line 809
    .line 810
    iget-object p2, p2, Lׅ/vg2;->В:Lׅ/zg2;

    .line 811
    .line 812
    invoke-virtual {p2}, Lׅ/zg2;->H()V

    .line 813
    .line 814
    .line 815
    goto :goto_a

    .line 816
    :cond_1a
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 817
    .line 818
    .line 819
    goto/16 :goto_8

    .line 820
    .line 821
    :cond_1b
    move-object p1, p0

    .line 822
    check-cast p1, Lׅ/ie2;

    .line 823
    .line 824
    new-instance p2, Lׅ/ey0;

    .line 825
    .line 826
    invoke-direct {p2, p1}, Lׅ/ey0;-><init>(Ljava/lang/Object;)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 830
    .line 831
    .line 832
    invoke-static {p3, p2}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 833
    .line 834
    .line 835
    goto/16 :goto_8

    .line 836
    .line 837
    :goto_b
    return v3

    .line 838
    nop

    .line 839
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
    .end packed-switch

    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
