.class public abstract Lcom/google/android/gms/internal/cast/M;
.super Lcom/google/android/gms/internal/cast/I;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const-string v0, "There is no default route.  The media router has not yet been fully initialized."

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    return v3

    .line 10
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 15
    .line 16
    .line 17
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {}, LN4/m;->b()V

    .line 25
    .line 26
    .line 27
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, LN4/a;->e()Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    sget-object v0, Lcom/google/android/gms/internal/cast/Z;->m:Lge/b;

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    check-cast p2, LN4/m$d;

    .line 52
    .line 53
    iget-object v4, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_0

    .line 60
    .line 61
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const-string v5, "clean up the connectedGroupRoute = %s"

    .line 66
    .line 67
    invoke-virtual {v0, v5, v4}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-static {}, LN4/m;->b()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-object v0, v0, LN4/a;->k:Ljava/util/HashMap;

    .line 78
    .line 79
    iget-object p2, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    check-cast p2, LN4/a$g;

    .line 86
    .line 87
    if-nez p2, :cond_1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    throw v1

    .line 91
    :cond_2
    invoke-static {}, LN4/m;->g()LN4/m$g;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-eqz p0, :cond_3

    .line 96
    .line 97
    iget-boolean p2, p0, LN4/m$g;->h:Z

    .line 98
    .line 99
    if-nez p2, :cond_3

    .line 100
    .line 101
    iget-object p2, p0, LN4/m$g;->c:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    const-string p1, "clean up the selected route = %s"

    .line 114
    .line 115
    invoke-virtual {v0, p1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v3}, LN4/m;->m(I)V

    .line 119
    .line 120
    .line 121
    :cond_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 122
    .line 123
    .line 124
    return v2

    .line 125
    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 130
    .line 131
    .line 132
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 133
    .line 134
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {p1}, LN4/m;->m(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 143
    .line 144
    .line 145
    return v2

    .line 146
    :pswitch_2
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 147
    .line 148
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {}, LN4/m;->b()V

    .line 154
    .line 155
    .line 156
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    iget-object p0, p0, LN4/a;->x:LN4/m$g;

    .line 161
    .line 162
    if-eqz p0, :cond_4

    .line 163
    .line 164
    invoke-static {}, LN4/m;->g()LN4/m$g;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    iget-object p1, p1, LN4/m$g;->c:Ljava/lang/String;

    .line 169
    .line 170
    iget-object p0, p0, LN4/m$g;->c:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result p0

    .line 176
    if-eqz p0, :cond_4

    .line 177
    .line 178
    move v3, v2

    .line 179
    :cond_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 180
    .line 181
    .line 182
    sget p0, Lcom/google/android/gms/internal/cast/c0;->a:I

    .line 183
    .line 184
    invoke-virtual {p3, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 185
    .line 186
    .line 187
    return v2

    .line 188
    :pswitch_3
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 189
    .line 190
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/Z;->h:Ljava/util/HashMap;

    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    :cond_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_6

    .line 205
    .line 206
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    check-cast v0, Ljava/util/Set;

    .line 211
    .line 212
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-eqz v1, :cond_5

    .line 221
    .line 222
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    check-cast v1, LN4/m$a;

    .line 227
    .line 228
    iget-object v3, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 229
    .line 230
    invoke-virtual {v3, v1}, LN4/m;->j(LN4/m$a;)V

    .line 231
    .line 232
    .line 233
    goto :goto_1

    .line 234
    :cond_6
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 238
    .line 239
    .line 240
    return v2

    .line 241
    :pswitch_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 242
    .line 243
    .line 244
    const p0, 0xbdfcb8

    .line 245
    .line 246
    .line 247
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 248
    .line 249
    .line 250
    return v2

    .line 251
    :pswitch_5
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 252
    .line 253
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 254
    .line 255
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    invoke-static {}, LN4/m;->g()LN4/m$g;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    iget-object p0, p0, LN4/m$g;->c:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    return v2

    .line 271
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 276
    .line 277
    .line 278
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 279
    .line 280
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 281
    .line 282
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    .line 284
    .line 285
    invoke-static {}, LN4/m;->f()Ljava/util/ArrayList;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    if-eqz p2, :cond_8

    .line 298
    .line 299
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    check-cast p2, LN4/m$g;

    .line 304
    .line 305
    iget-object v0, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 306
    .line 307
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    if-eqz v0, :cond_7

    .line 312
    .line 313
    iget-object v1, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 314
    .line 315
    :cond_8
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 316
    .line 317
    .line 318
    if-nez v1, :cond_9

    .line 319
    .line 320
    invoke-virtual {p3, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 321
    .line 322
    .line 323
    return v2

    .line 324
    :cond_9
    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1, p3, v2}, Landroid/os/Bundle;->writeToParcel(Landroid/os/Parcel;I)V

    .line 328
    .line 329
    .line 330
    return v2

    .line 331
    :pswitch_7
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 332
    .line 333
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 334
    .line 335
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    .line 337
    .line 338
    invoke-static {}, LN4/m;->b()V

    .line 339
    .line 340
    .line 341
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    iget-object p0, p0, LN4/a;->w:LN4/m$g;

    .line 346
    .line 347
    if-eqz p0, :cond_a

    .line 348
    .line 349
    invoke-static {}, LN4/m;->g()LN4/m$g;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    iget-object p1, p1, LN4/m$g;->c:Ljava/lang/String;

    .line 354
    .line 355
    iget-object p0, p0, LN4/m$g;->c:Ljava/lang/String;

    .line 356
    .line 357
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result p0

    .line 361
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 362
    .line 363
    .line 364
    sget p1, Lcom/google/android/gms/internal/cast/c0;->a:I

    .line 365
    .line 366
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 367
    .line 368
    .line 369
    return v2

    .line 370
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 371
    .line 372
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    throw p0

    .line 376
    :pswitch_8
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 377
    .line 378
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 379
    .line 380
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    invoke-static {}, LN4/m;->b()V

    .line 384
    .line 385
    .line 386
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 387
    .line 388
    .line 389
    move-result-object p0

    .line 390
    iget-object p0, p0, LN4/a;->w:LN4/m$g;

    .line 391
    .line 392
    if-eqz p0, :cond_b

    .line 393
    .line 394
    invoke-virtual {p0, v2}, LN4/m$g;->l(Z)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 398
    .line 399
    .line 400
    return v2

    .line 401
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 402
    .line 403
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    throw p0

    .line 407
    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 412
    .line 413
    .line 414
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 415
    .line 416
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object p2

    .line 420
    sget-object v0, Lcom/google/android/gms/internal/cast/Z;->m:Lge/b;

    .line 421
    .line 422
    const-string v1, "select route with routeId = %s"

    .line 423
    .line 424
    invoke-virtual {v0, v1, p2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 428
    .line 429
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 430
    .line 431
    .line 432
    invoke-static {}, LN4/m;->f()Ljava/util/ArrayList;

    .line 433
    .line 434
    .line 435
    move-result-object p0

    .line 436
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 437
    .line 438
    .line 439
    move-result-object p0

    .line 440
    :cond_c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 441
    .line 442
    .line 443
    move-result p2

    .line 444
    if-eqz p2, :cond_d

    .line 445
    .line 446
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object p2

    .line 450
    check-cast p2, LN4/m$g;

    .line 451
    .line 452
    iget-object v1, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 453
    .line 454
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v1

    .line 458
    if-eqz v1, :cond_c

    .line 459
    .line 460
    new-array p0, v3, [Ljava/lang/Object;

    .line 461
    .line 462
    const-string p1, "media route is found and selected"

    .line 463
    .line 464
    invoke-virtual {v0, p1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {p2, v2}, LN4/m$g;->l(Z)V

    .line 468
    .line 469
    .line 470
    :cond_d
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 471
    .line 472
    .line 473
    return v2

    .line 474
    :pswitch_a
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 475
    .line 476
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/cast/c0;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 477
    .line 478
    .line 479
    move-result-object p1

    .line 480
    check-cast p1, Landroid/os/Bundle;

    .line 481
    .line 482
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 483
    .line 484
    .line 485
    move-result v0

    .line 486
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 487
    .line 488
    .line 489
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 490
    .line 491
    invoke-static {p1}, LN4/l;->b(Landroid/os/Bundle;)LN4/l;

    .line 492
    .line 493
    .line 494
    move-result-object p1

    .line 495
    if-nez p1, :cond_e

    .line 496
    .line 497
    goto :goto_2

    .line 498
    :cond_e
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 499
    .line 500
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 501
    .line 502
    .line 503
    invoke-static {p1, v0}, LN4/m;->i(LN4/l;I)Z

    .line 504
    .line 505
    .line 506
    move-result v3

    .line 507
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 508
    .line 509
    .line 510
    invoke-virtual {p3, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 511
    .line 512
    .line 513
    return v2

    .line 514
    :pswitch_b
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 515
    .line 516
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/cast/c0;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 517
    .line 518
    .line 519
    move-result-object p1

    .line 520
    check-cast p1, Landroid/os/Bundle;

    .line 521
    .line 522
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 523
    .line 524
    .line 525
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 526
    .line 527
    invoke-static {p1}, LN4/l;->b(Landroid/os/Bundle;)LN4/l;

    .line 528
    .line 529
    .line 530
    move-result-object p1

    .line 531
    if-nez p1, :cond_f

    .line 532
    .line 533
    goto :goto_3

    .line 534
    :cond_f
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 535
    .line 536
    .line 537
    move-result-object p2

    .line 538
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    if-ne p2, v0, :cond_10

    .line 543
    .line 544
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/Z;->N3(LN4/l;)V

    .line 545
    .line 546
    .line 547
    goto :goto_3

    .line 548
    :cond_10
    new-instance p2, Lcom/google/android/gms/internal/cast/s0;

    .line 549
    .line 550
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    invoke-direct {p2, v0}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 555
    .line 556
    .line 557
    new-instance v0, LVe/y;

    .line 558
    .line 559
    invoke-direct {v0, p0, p1}, LVe/y;-><init>(Lcom/google/android/gms/internal/cast/Z;LN4/l;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 563
    .line 564
    .line 565
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 566
    .line 567
    .line 568
    return v2

    .line 569
    :pswitch_c
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 570
    .line 571
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/cast/c0;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    check-cast p1, Landroid/os/Bundle;

    .line 576
    .line 577
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 582
    .line 583
    .line 584
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 585
    .line 586
    invoke-static {p1}, LN4/l;->b(Landroid/os/Bundle;)LN4/l;

    .line 587
    .line 588
    .line 589
    move-result-object p1

    .line 590
    if-nez p1, :cond_11

    .line 591
    .line 592
    goto :goto_4

    .line 593
    :cond_11
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 594
    .line 595
    .line 596
    move-result-object p2

    .line 597
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    if-ne p2, v1, :cond_12

    .line 602
    .line 603
    invoke-virtual {p0, p1, v0}, Lcom/google/android/gms/internal/cast/Z;->M3(LN4/l;I)V

    .line 604
    .line 605
    .line 606
    goto :goto_4

    .line 607
    :cond_12
    new-instance p2, Lcom/google/android/gms/internal/cast/s0;

    .line 608
    .line 609
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 610
    .line 611
    .line 612
    move-result-object v1

    .line 613
    invoke-direct {p2, v1}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 614
    .line 615
    .line 616
    new-instance v1, Lcom/google/android/gms/internal/cast/Y;

    .line 617
    .line 618
    invoke-direct {v1, p0, p1, v0}, Lcom/google/android/gms/internal/cast/Y;-><init>(Lcom/google/android/gms/internal/cast/Z;LN4/l;I)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 622
    .line 623
    .line 624
    :goto_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 625
    .line 626
    .line 627
    return v2

    .line 628
    :pswitch_d
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 629
    .line 630
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/cast/c0;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 631
    .line 632
    .line 633
    move-result-object p1

    .line 634
    check-cast p1, Landroid/os/Bundle;

    .line 635
    .line 636
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    if-nez v0, :cond_13

    .line 641
    .line 642
    goto :goto_5

    .line 643
    :cond_13
    const-string v1, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback"

    .line 644
    .line 645
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 646
    .line 647
    .line 648
    move-result-object v3

    .line 649
    instance-of v4, v3, Lcom/google/android/gms/internal/cast/O;

    .line 650
    .line 651
    if-eqz v4, :cond_14

    .line 652
    .line 653
    move-object v1, v3

    .line 654
    check-cast v1, Lcom/google/android/gms/internal/cast/O;

    .line 655
    .line 656
    goto :goto_5

    .line 657
    :cond_14
    new-instance v3, Lcom/google/android/gms/internal/cast/N;

    .line 658
    .line 659
    invoke-direct {v3, v0, v1}, Lcom/google/android/gms/internal/cast/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    move-object v1, v3

    .line 663
    :goto_5
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 664
    .line 665
    .line 666
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 667
    .line 668
    invoke-static {p1}, LN4/l;->b(Landroid/os/Bundle;)LN4/l;

    .line 669
    .line 670
    .line 671
    move-result-object p1

    .line 672
    if-nez p1, :cond_15

    .line 673
    .line 674
    goto :goto_6

    .line 675
    :cond_15
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/Z;->h:Ljava/util/HashMap;

    .line 676
    .line 677
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result v0

    .line 681
    if-nez v0, :cond_16

    .line 682
    .line 683
    new-instance v0, Ljava/util/HashSet;

    .line 684
    .line 685
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 686
    .line 687
    .line 688
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 689
    .line 690
    .line 691
    :cond_16
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object p1

    .line 695
    check-cast p1, Ljava/util/Set;

    .line 696
    .line 697
    new-instance p2, Lcom/google/android/gms/internal/cast/P;

    .line 698
    .line 699
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/Z;->i:Lcom/google/android/gms/internal/cast/d0;

    .line 700
    .line 701
    invoke-direct {p2, v1, p0, v0}, Lcom/google/android/gms/internal/cast/P;-><init>(Lcom/google/android/gms/internal/cast/O;Lcom/google/android/gms/internal/cast/Z;Lcom/google/android/gms/internal/cast/d0;)V

    .line 702
    .line 703
    .line 704
    invoke-interface {p1, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 705
    .line 706
    .line 707
    :goto_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 708
    .line 709
    .line 710
    return v2

    .line 711
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_d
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
