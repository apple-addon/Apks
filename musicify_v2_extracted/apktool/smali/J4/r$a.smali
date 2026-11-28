.class public abstract LJ4/r$a;
.super Landroid/os/Binder;
.source "MusicApp"

# interfaces
.implements LJ4/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/r$a$a;
    }
.end annotation


# static fields
.field public static final synthetic f:I


# virtual methods
.method public final asBinder()Landroid/os/IBinder;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const-string v0, "androidx.media3.session.IMediaSession"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt p1, v1, :cond_0

    .line 5
    .line 6
    const v2, 0xffffff

    .line 7
    .line 8
    .line 9
    if-gt p1, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const v2, 0x5f4e5446

    .line 15
    .line 16
    .line 17
    if-ne p1, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    const-string v2, "Ignoring malformed Bundle for Rating"

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    packed-switch p1, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    const-string v2, "Ignoring malformed Bundle for LibraryParams"

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    packed-switch p1, :pswitch_data_1

    .line 33
    .line 34
    .line 35
    invoke-super {p0, p1, p2, p3, p4}, Landroid/os/Binder;->onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    move-object v2, p0

    .line 57
    check-cast v2, LJ4/i4;

    .line 58
    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :cond_2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    const-string p0, "unsubscribe(): Ignoring empty parentId"

    .line 70
    .line 71
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return v1

    .line 75
    :cond_3
    new-instance p0, LJ4/o3;

    .line 76
    .line 77
    const/4 p2, 0x0

    .line 78
    invoke-direct {p0, p1, p2}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    new-instance v7, LJ4/H0;

    .line 82
    .line 83
    invoke-direct {v7, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    const v6, 0xc352

    .line 88
    .line 89
    .line 90
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 91
    .line 92
    .line 93
    return v1

    .line 94
    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 111
    .line 112
    invoke-static {p2, p3}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    check-cast p2, Landroid/os/Bundle;

    .line 117
    .line 118
    move-object v3, p0

    .line 119
    check-cast v3, LJ4/i4;

    .line 120
    .line 121
    if-nez v4, :cond_4

    .line 122
    .line 123
    goto/16 :goto_6

    .line 124
    .line 125
    :cond_4
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-eqz p0, :cond_5

    .line 130
    .line 131
    const-string p0, "subscribe(): Ignoring empty parentId"

    .line 132
    .line 133
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto/16 :goto_6

    .line 137
    .line 138
    :cond_5
    if-nez p2, :cond_6

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_6
    :try_start_0
    invoke-static {p2}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 142
    .line 143
    .line 144
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 145
    :goto_0
    new-instance p0, LJ3/d;

    .line 146
    .line 147
    invoke-direct {p0, p1, v0}, LJ3/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    new-instance v8, LJ4/H0;

    .line 151
    .line 152
    invoke-direct {v8, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    const/4 v6, 0x0

    .line 156
    const v7, 0xc351

    .line 157
    .line 158
    .line 159
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_6

    .line 163
    .line 164
    :catch_0
    move-exception v0

    .line 165
    move-object p0, v0

    .line 166
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_6

    .line 170
    .line 171
    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 188
    .line 189
    .line 190
    move-result p3

    .line 191
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 192
    .line 193
    .line 194
    move-result p4

    .line 195
    sget-object v3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 196
    .line 197
    invoke-static {p2, v3}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    check-cast p2, Landroid/os/Bundle;

    .line 202
    .line 203
    move-object v3, p0

    .line 204
    check-cast v3, LJ4/i4;

    .line 205
    .line 206
    if-nez v4, :cond_7

    .line 207
    .line 208
    goto/16 :goto_6

    .line 209
    .line 210
    :cond_7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 211
    .line 212
    .line 213
    move-result p0

    .line 214
    if-eqz p0, :cond_8

    .line 215
    .line 216
    const-string p0, "getSearchResult(): Ignoring empty query"

    .line 217
    .line 218
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_6

    .line 222
    .line 223
    :cond_8
    if-gez p3, :cond_9

    .line 224
    .line 225
    const-string p0, "getSearchResult(): Ignoring negative page"

    .line 226
    .line 227
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto/16 :goto_6

    .line 231
    .line 232
    :cond_9
    if-ge p4, v1, :cond_a

    .line 233
    .line 234
    const-string p0, "getSearchResult(): Ignoring pageSize less than 1"

    .line 235
    .line 236
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_6

    .line 240
    .line 241
    :cond_a
    if-nez p2, :cond_b

    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_b
    :try_start_1
    invoke-static {p2}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 245
    .line 246
    .line 247
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 248
    :goto_1
    new-instance p0, LI3/H;

    .line 249
    .line 250
    invoke-direct {p0, p3, p4, v0, p1}, LI3/H;-><init>(IILJ4/A1$a;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    new-instance v8, LJ4/H0;

    .line 254
    .line 255
    invoke-direct {v8, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    const/4 v6, 0x0

    .line 259
    const v7, 0xc356

    .line 260
    .line 261
    .line 262
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 263
    .line 264
    .line 265
    goto/16 :goto_6

    .line 266
    .line 267
    :catch_1
    move-exception v0

    .line 268
    move-object p0, v0

    .line 269
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_6

    .line 273
    .line 274
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 291
    .line 292
    invoke-static {p2, p3}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object p2

    .line 296
    check-cast p2, Landroid/os/Bundle;

    .line 297
    .line 298
    move-object v3, p0

    .line 299
    check-cast v3, LJ4/i4;

    .line 300
    .line 301
    if-nez v4, :cond_c

    .line 302
    .line 303
    goto/16 :goto_6

    .line 304
    .line 305
    :cond_c
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 306
    .line 307
    .line 308
    move-result p0

    .line 309
    if-eqz p0, :cond_d

    .line 310
    .line 311
    const-string p0, "search(): Ignoring empty query"

    .line 312
    .line 313
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    goto/16 :goto_6

    .line 317
    .line 318
    :cond_d
    if-nez p2, :cond_e

    .line 319
    .line 320
    goto :goto_2

    .line 321
    :cond_e
    :try_start_2
    invoke-static {p2}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 322
    .line 323
    .line 324
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 325
    :goto_2
    new-instance p0, LD9/m;

    .line 326
    .line 327
    invoke-direct {p0, p1, v0}, LD9/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    new-instance v8, LJ4/H0;

    .line 331
    .line 332
    invoke-direct {v8, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    const/4 v6, 0x0

    .line 336
    const v7, 0xc355

    .line 337
    .line 338
    .line 339
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 340
    .line 341
    .line 342
    goto/16 :goto_6

    .line 343
    .line 344
    :catch_2
    move-exception v0

    .line 345
    move-object p0, v0

    .line 346
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 347
    .line 348
    .line 349
    goto/16 :goto_6

    .line 350
    .line 351
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 360
    .line 361
    .line 362
    move-result v5

    .line 363
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 368
    .line 369
    .line 370
    move-result p3

    .line 371
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 372
    .line 373
    .line 374
    move-result p4

    .line 375
    sget-object v3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 376
    .line 377
    invoke-static {p2, v3}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object p2

    .line 381
    check-cast p2, Landroid/os/Bundle;

    .line 382
    .line 383
    move-object v3, p0

    .line 384
    check-cast v3, LJ4/i4;

    .line 385
    .line 386
    if-nez v4, :cond_f

    .line 387
    .line 388
    goto/16 :goto_6

    .line 389
    .line 390
    :cond_f
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 391
    .line 392
    .line 393
    move-result p0

    .line 394
    if-eqz p0, :cond_10

    .line 395
    .line 396
    const-string p0, "getChildren(): Ignoring empty parentId"

    .line 397
    .line 398
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    goto/16 :goto_6

    .line 402
    .line 403
    :cond_10
    if-gez p3, :cond_11

    .line 404
    .line 405
    const-string p0, "getChildren(): Ignoring negative page"

    .line 406
    .line 407
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_6

    .line 411
    .line 412
    :cond_11
    if-ge p4, v1, :cond_12

    .line 413
    .line 414
    const-string p0, "getChildren(): Ignoring pageSize less than 1"

    .line 415
    .line 416
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    goto/16 :goto_6

    .line 420
    .line 421
    :cond_12
    if-nez p2, :cond_13

    .line 422
    .line 423
    goto :goto_3

    .line 424
    :cond_13
    :try_start_3
    invoke-static {p2}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 425
    .line 426
    .line 427
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_3

    .line 428
    :goto_3
    new-instance p0, LJ4/p3;

    .line 429
    .line 430
    invoke-direct {p0, p3, p4, v0, p1}, LJ4/p3;-><init>(IILJ4/A1$a;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    new-instance v8, LJ4/H0;

    .line 434
    .line 435
    invoke-direct {v8, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    const/4 v6, 0x0

    .line 439
    const v7, 0xc353

    .line 440
    .line 441
    .line 442
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 443
    .line 444
    .line 445
    goto/16 :goto_6

    .line 446
    .line 447
    :catch_3
    move-exception v0

    .line 448
    move-object p0, v0

    .line 449
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 450
    .line 451
    .line 452
    goto/16 :goto_6

    .line 453
    .line 454
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 455
    .line 456
    .line 457
    move-result-object p1

    .line 458
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object p1

    .line 470
    move-object v2, p0

    .line 471
    check-cast v2, LJ4/i4;

    .line 472
    .line 473
    if-nez v3, :cond_14

    .line 474
    .line 475
    goto/16 :goto_6

    .line 476
    .line 477
    :cond_14
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 478
    .line 479
    .line 480
    move-result p0

    .line 481
    if-eqz p0, :cond_15

    .line 482
    .line 483
    const-string p0, "getItem(): Ignoring empty mediaId"

    .line 484
    .line 485
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    return v1

    .line 489
    :cond_15
    new-instance p0, LJ4/P2;

    .line 490
    .line 491
    invoke-direct {p0, p1}, LJ4/P2;-><init>(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    new-instance v7, LJ4/H0;

    .line 495
    .line 496
    invoke-direct {v7, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 497
    .line 498
    .line 499
    const/4 v5, 0x0

    .line 500
    const v6, 0xc354

    .line 501
    .line 502
    .line 503
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 504
    .line 505
    .line 506
    return v1

    .line 507
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 508
    .line 509
    .line 510
    move-result-object p1

    .line 511
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 516
    .line 517
    .line 518
    move-result v5

    .line 519
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 520
    .line 521
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object p1

    .line 525
    check-cast p1, Landroid/os/Bundle;

    .line 526
    .line 527
    move-object v3, p0

    .line 528
    check-cast v3, LJ4/i4;

    .line 529
    .line 530
    if-nez v4, :cond_16

    .line 531
    .line 532
    goto/16 :goto_6

    .line 533
    .line 534
    :cond_16
    if-nez p1, :cond_17

    .line 535
    .line 536
    goto :goto_4

    .line 537
    :cond_17
    :try_start_4
    invoke-static {p1}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 538
    .line 539
    .line 540
    move-result-object v0
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_4

    .line 541
    :goto_4
    new-instance p0, LI3/M;

    .line 542
    .line 543
    invoke-direct {p0, v0}, LI3/M;-><init>(Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    new-instance v8, LJ4/H0;

    .line 547
    .line 548
    invoke-direct {v8, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    const/4 v6, 0x0

    .line 552
    const v7, 0xc350

    .line 553
    .line 554
    .line 555
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 556
    .line 557
    .line 558
    goto/16 :goto_6

    .line 559
    .line 560
    :catch_4
    move-exception v0

    .line 561
    move-object p0, v0

    .line 562
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 563
    .line 564
    .line 565
    goto/16 :goto_6

    .line 566
    .line 567
    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 568
    .line 569
    .line 570
    move-result-object p1

    .line 571
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 576
    .line 577
    .line 578
    move-result p3

    .line 579
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 580
    .line 581
    .line 582
    move-result p4

    .line 583
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 584
    .line 585
    .line 586
    move-result p2

    .line 587
    check-cast p0, LJ4/i4;

    .line 588
    .line 589
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->x2(LJ4/q;III)V

    .line 590
    .line 591
    .line 592
    return v1

    .line 593
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 594
    .line 595
    .line 596
    move-result-object p1

    .line 597
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 602
    .line 603
    .line 604
    move-result v4

    .line 605
    sget-object p1, Landroid/view/Surface;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 606
    .line 607
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object p1

    .line 611
    move-object v5, p1

    .line 612
    check-cast v5, Landroid/view/Surface;

    .line 613
    .line 614
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 619
    .line 620
    .line 621
    move-result v7

    .line 622
    move-object v2, p0

    .line 623
    check-cast v2, LJ4/i4;

    .line 624
    .line 625
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->L(LJ4/q;ILandroid/view/Surface;II)V

    .line 626
    .line 627
    .line 628
    return v1

    .line 629
    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 630
    .line 631
    .line 632
    move-result-object p1

    .line 633
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 634
    .line 635
    .line 636
    move-result-object v3

    .line 637
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 638
    .line 639
    .line 640
    move-result v4

    .line 641
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 642
    .line 643
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object p3

    .line 647
    move-object v5, p3

    .line 648
    check-cast v5, Landroid/os/Bundle;

    .line 649
    .line 650
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object p1

    .line 654
    move-object v6, p1

    .line 655
    check-cast v6, Landroid/os/Bundle;

    .line 656
    .line 657
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 658
    .line 659
    .line 660
    move-result p1

    .line 661
    if-eqz p1, :cond_18

    .line 662
    .line 663
    move v7, v1

    .line 664
    goto :goto_5

    .line 665
    :cond_18
    move v7, v0

    .line 666
    :goto_5
    move-object v2, p0

    .line 667
    check-cast v2, LJ4/i4;

    .line 668
    .line 669
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->K1(LJ4/q;ILandroid/os/Bundle;Landroid/os/Bundle;Z)V

    .line 670
    .line 671
    .line 672
    return v1

    .line 673
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 674
    .line 675
    .line 676
    move-result-object p1

    .line 677
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 678
    .line 679
    .line 680
    move-result-object p1

    .line 681
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 682
    .line 683
    .line 684
    move-result p2

    .line 685
    check-cast p0, LJ4/i4;

    .line 686
    .line 687
    invoke-virtual {p0, p1, p2}, LJ4/i4;->b3(LJ4/q;I)V

    .line 688
    .line 689
    .line 690
    return v1

    .line 691
    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 692
    .line 693
    .line 694
    move-result-object p1

    .line 695
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 696
    .line 697
    .line 698
    move-result-object p1

    .line 699
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 700
    .line 701
    .line 702
    move-result p2

    .line 703
    check-cast p0, LJ4/i4;

    .line 704
    .line 705
    invoke-virtual {p0, p1, p2}, LJ4/i4;->s3(LJ4/q;I)V

    .line 706
    .line 707
    .line 708
    return v1

    .line 709
    :pswitch_c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 710
    .line 711
    .line 712
    move-result-object p1

    .line 713
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 714
    .line 715
    .line 716
    move-result-object p1

    .line 717
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 718
    .line 719
    .line 720
    move-result p3

    .line 721
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 722
    .line 723
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object p4

    .line 727
    check-cast p4, Landroid/os/Bundle;

    .line 728
    .line 729
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 730
    .line 731
    .line 732
    move-result p2

    .line 733
    if-eqz p2, :cond_19

    .line 734
    .line 735
    move v0, v1

    .line 736
    :cond_19
    check-cast p0, LJ4/i4;

    .line 737
    .line 738
    invoke-virtual {p0, p1, p3, p4, v0}, LJ4/i4;->u1(LJ4/q;ILandroid/os/Bundle;Z)V

    .line 739
    .line 740
    .line 741
    return v1

    .line 742
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 743
    .line 744
    .line 745
    move-result-object p1

    .line 746
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 747
    .line 748
    .line 749
    move-result-object v3

    .line 750
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 751
    .line 752
    .line 753
    move-result v4

    .line 754
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 759
    .line 760
    .line 761
    move-result v6

    .line 762
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 763
    .line 764
    .line 765
    move-result-object v7

    .line 766
    move-object v2, p0

    .line 767
    check-cast v2, LJ4/i4;

    .line 768
    .line 769
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->J1(LJ4/q;IIILandroid/os/IBinder;)V

    .line 770
    .line 771
    .line 772
    return v1

    .line 773
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 774
    .line 775
    .line 776
    move-result-object p1

    .line 777
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 778
    .line 779
    .line 780
    move-result-object p1

    .line 781
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 782
    .line 783
    .line 784
    move-result p3

    .line 785
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 786
    .line 787
    .line 788
    move-result p4

    .line 789
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 790
    .line 791
    invoke-static {p2, v0}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object p2

    .line 795
    check-cast p2, Landroid/os/Bundle;

    .line 796
    .line 797
    check-cast p0, LJ4/i4;

    .line 798
    .line 799
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->T2(LJ4/q;IILandroid/os/Bundle;)V

    .line 800
    .line 801
    .line 802
    return v1

    .line 803
    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 804
    .line 805
    .line 806
    move-result-object p1

    .line 807
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 808
    .line 809
    .line 810
    move-result-object p1

    .line 811
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 812
    .line 813
    .line 814
    move-result p3

    .line 815
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 816
    .line 817
    .line 818
    move-result p4

    .line 819
    if-eqz p4, :cond_1a

    .line 820
    .line 821
    move v0, v1

    .line 822
    :cond_1a
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 823
    .line 824
    .line 825
    move-result p2

    .line 826
    check-cast p0, LJ4/i4;

    .line 827
    .line 828
    invoke-virtual {p0, p1, p3, v0, p2}, LJ4/i4;->A2(LJ4/q;IZI)V

    .line 829
    .line 830
    .line 831
    return v1

    .line 832
    :pswitch_10
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 833
    .line 834
    .line 835
    move-result-object p1

    .line 836
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 837
    .line 838
    .line 839
    move-result-object p1

    .line 840
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 841
    .line 842
    .line 843
    move-result p3

    .line 844
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 845
    .line 846
    .line 847
    move-result p2

    .line 848
    check-cast p0, LJ4/i4;

    .line 849
    .line 850
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->p3(LJ4/q;II)V

    .line 851
    .line 852
    .line 853
    return v1

    .line 854
    :pswitch_11
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 855
    .line 856
    .line 857
    move-result-object p1

    .line 858
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 859
    .line 860
    .line 861
    move-result-object p1

    .line 862
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 863
    .line 864
    .line 865
    move-result p3

    .line 866
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 867
    .line 868
    .line 869
    move-result p2

    .line 870
    check-cast p0, LJ4/i4;

    .line 871
    .line 872
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->p1(LJ4/q;II)V

    .line 873
    .line 874
    .line 875
    return v1

    .line 876
    :pswitch_12
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 877
    .line 878
    .line 879
    move-result-object p1

    .line 880
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 881
    .line 882
    .line 883
    move-result-object p1

    .line 884
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 885
    .line 886
    .line 887
    move-result p3

    .line 888
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 889
    .line 890
    .line 891
    move-result p4

    .line 892
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 893
    .line 894
    .line 895
    move-result p2

    .line 896
    check-cast p0, LJ4/i4;

    .line 897
    .line 898
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->S(LJ4/q;III)V

    .line 899
    .line 900
    .line 901
    return v1

    .line 902
    :pswitch_13
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 903
    .line 904
    .line 905
    move-result-object p1

    .line 906
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 907
    .line 908
    .line 909
    move-result-object v4

    .line 910
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 911
    .line 912
    .line 913
    move-result v5

    .line 914
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 915
    .line 916
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 917
    .line 918
    .line 919
    move-result-object p1

    .line 920
    check-cast p1, Landroid/os/Bundle;

    .line 921
    .line 922
    move-object v3, p0

    .line 923
    check-cast v3, LJ4/i4;

    .line 924
    .line 925
    if-eqz v4, :cond_20

    .line 926
    .line 927
    if-nez p1, :cond_1b

    .line 928
    .line 929
    goto/16 :goto_6

    .line 930
    .line 931
    :cond_1b
    :try_start_5
    invoke-static {p1}, Lz3/G;->a(Landroid/os/Bundle;)Lz3/G;

    .line 932
    .line 933
    .line 934
    move-result-object p0
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_5

    .line 935
    new-instance p1, LJ4/N0;

    .line 936
    .line 937
    const/4 p2, 0x3

    .line 938
    invoke-direct {p1, p0, p2}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 939
    .line 940
    .line 941
    new-instance v8, LFd/b;

    .line 942
    .line 943
    const/4 p0, 0x4

    .line 944
    invoke-direct {v8, p1, p0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 945
    .line 946
    .line 947
    const/4 v6, 0x0

    .line 948
    const v7, 0x9c4a

    .line 949
    .line 950
    .line 951
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 952
    .line 953
    .line 954
    goto/16 :goto_6

    .line 955
    .line 956
    :catch_5
    move-exception v0

    .line 957
    move-object p0, v0

    .line 958
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 959
    .line 960
    .line 961
    goto/16 :goto_6

    .line 962
    .line 963
    :pswitch_14
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 964
    .line 965
    .line 966
    move-result-object p1

    .line 967
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 968
    .line 969
    .line 970
    move-result-object v4

    .line 971
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 972
    .line 973
    .line 974
    move-result v5

    .line 975
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 976
    .line 977
    .line 978
    move-result-object p1

    .line 979
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 980
    .line 981
    invoke-static {p2, p3}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 982
    .line 983
    .line 984
    move-result-object p2

    .line 985
    check-cast p2, Landroid/os/Bundle;

    .line 986
    .line 987
    move-object v3, p0

    .line 988
    check-cast v3, LJ4/i4;

    .line 989
    .line 990
    if-eqz v4, :cond_20

    .line 991
    .line 992
    if-eqz p1, :cond_20

    .line 993
    .line 994
    if-nez p2, :cond_1c

    .line 995
    .line 996
    goto/16 :goto_6

    .line 997
    .line 998
    :cond_1c
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 999
    .line 1000
    .line 1001
    move-result p0

    .line 1002
    if-eqz p0, :cond_1d

    .line 1003
    .line 1004
    const-string p0, "setRatingWithMediaId(): Ignoring empty mediaId"

    .line 1005
    .line 1006
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 1007
    .line 1008
    .line 1009
    goto/16 :goto_6

    .line 1010
    .line 1011
    :cond_1d
    :try_start_6
    invoke-static {p2}, Lz3/G;->a(Landroid/os/Bundle;)Lz3/G;

    .line 1012
    .line 1013
    .line 1014
    move-result-object p0
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_6

    .line 1015
    new-instance p2, LJ4/I3;

    .line 1016
    .line 1017
    invoke-direct {p2, p1, p0}, LJ4/I3;-><init>(Ljava/lang/String;Lz3/G;)V

    .line 1018
    .line 1019
    .line 1020
    new-instance v8, LFd/b;

    .line 1021
    .line 1022
    const/4 p0, 0x4

    .line 1023
    invoke-direct {v8, p2, p0}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 1024
    .line 1025
    .line 1026
    const/4 v6, 0x0

    .line 1027
    const v7, 0x9c4a

    .line 1028
    .line 1029
    .line 1030
    invoke-virtual/range {v3 .. v8}, LJ4/i4;->A(LJ4/q;ILJ4/r4;ILJ4/i4$f;)V

    .line 1031
    .line 1032
    .line 1033
    goto/16 :goto_6

    .line 1034
    .line 1035
    :catch_6
    move-exception v0

    .line 1036
    move-object p0, v0

    .line 1037
    invoke-static {v2, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1038
    .line 1039
    .line 1040
    goto/16 :goto_6

    .line 1041
    .line 1042
    :pswitch_15
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1043
    .line 1044
    .line 1045
    move-result-object p1

    .line 1046
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1047
    .line 1048
    .line 1049
    move-result-object p1

    .line 1050
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1051
    .line 1052
    .line 1053
    move-result p3

    .line 1054
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1055
    .line 1056
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1057
    .line 1058
    .line 1059
    move-result-object p2

    .line 1060
    check-cast p2, Landroid/os/Bundle;

    .line 1061
    .line 1062
    check-cast p0, LJ4/i4;

    .line 1063
    .line 1064
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->p0(LJ4/q;ILandroid/os/Bundle;)V

    .line 1065
    .line 1066
    .line 1067
    return v1

    .line 1068
    :pswitch_16
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1069
    .line 1070
    .line 1071
    move-result-object p1

    .line 1072
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1073
    .line 1074
    .line 1075
    move-result-object p1

    .line 1076
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1077
    .line 1078
    .line 1079
    move-result p2

    .line 1080
    check-cast p0, LJ4/i4;

    .line 1081
    .line 1082
    invoke-virtual {p0, p1, p2}, LJ4/i4;->L3(LJ4/q;I)V

    .line 1083
    .line 1084
    .line 1085
    return v1

    .line 1086
    :pswitch_17
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1087
    .line 1088
    .line 1089
    move-result-object p1

    .line 1090
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1091
    .line 1092
    .line 1093
    move-result-object p1

    .line 1094
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1095
    .line 1096
    .line 1097
    move-result p2

    .line 1098
    check-cast p0, LJ4/i4;

    .line 1099
    .line 1100
    invoke-virtual {p0, p1, p2}, LJ4/i4;->e3(LJ4/q;I)V

    .line 1101
    .line 1102
    .line 1103
    return v1

    .line 1104
    :pswitch_18
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1105
    .line 1106
    .line 1107
    move-result-object p1

    .line 1108
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1109
    .line 1110
    .line 1111
    move-result-object p1

    .line 1112
    check-cast p0, LJ4/i4;

    .line 1113
    .line 1114
    invoke-virtual {p0, p1}, LJ4/i4;->y0(LJ4/q;)V

    .line 1115
    .line 1116
    .line 1117
    return v1

    .line 1118
    :pswitch_19
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1119
    .line 1120
    .line 1121
    move-result-object p1

    .line 1122
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1123
    .line 1124
    .line 1125
    move-result-object p1

    .line 1126
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1127
    .line 1128
    .line 1129
    move-result p3

    .line 1130
    sget-object p4, Landroid/view/Surface;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1131
    .line 1132
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1133
    .line 1134
    .line 1135
    move-result-object p2

    .line 1136
    check-cast p2, Landroid/view/Surface;

    .line 1137
    .line 1138
    check-cast p0, LJ4/i4;

    .line 1139
    .line 1140
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->V(LJ4/q;ILandroid/view/Surface;)V

    .line 1141
    .line 1142
    .line 1143
    return v1

    .line 1144
    :pswitch_1a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1145
    .line 1146
    .line 1147
    move-result-object p1

    .line 1148
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1149
    .line 1150
    .line 1151
    move-result-object p1

    .line 1152
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1153
    .line 1154
    .line 1155
    move-result p2

    .line 1156
    check-cast p0, LJ4/i4;

    .line 1157
    .line 1158
    invoke-virtual {p0, p1, p2}, LJ4/i4;->X2(LJ4/q;I)V

    .line 1159
    .line 1160
    .line 1161
    return v1

    .line 1162
    :pswitch_1b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1163
    .line 1164
    .line 1165
    move-result-object p1

    .line 1166
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1167
    .line 1168
    .line 1169
    move-result-object p1

    .line 1170
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1171
    .line 1172
    .line 1173
    move-result p2

    .line 1174
    check-cast p0, LJ4/i4;

    .line 1175
    .line 1176
    invoke-virtual {p0, p1, p2}, LJ4/i4;->M(LJ4/q;I)V

    .line 1177
    .line 1178
    .line 1179
    return v1

    .line 1180
    :pswitch_1c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1181
    .line 1182
    .line 1183
    move-result-object p1

    .line 1184
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1185
    .line 1186
    .line 1187
    move-result-object p1

    .line 1188
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1189
    .line 1190
    .line 1191
    move-result p2

    .line 1192
    check-cast p0, LJ4/i4;

    .line 1193
    .line 1194
    invoke-virtual {p0, p1, p2}, LJ4/i4;->U(LJ4/q;I)V

    .line 1195
    .line 1196
    .line 1197
    return v1

    .line 1198
    :pswitch_1d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1199
    .line 1200
    .line 1201
    move-result-object p1

    .line 1202
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1203
    .line 1204
    .line 1205
    move-result-object p1

    .line 1206
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1207
    .line 1208
    .line 1209
    move-result p2

    .line 1210
    check-cast p0, LJ4/i4;

    .line 1211
    .line 1212
    invoke-virtual {p0, p1, p2}, LJ4/i4;->F1(LJ4/q;I)V

    .line 1213
    .line 1214
    .line 1215
    return v1

    .line 1216
    :pswitch_1e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1217
    .line 1218
    .line 1219
    move-result-object p1

    .line 1220
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v3

    .line 1224
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1225
    .line 1226
    .line 1227
    move-result v4

    .line 1228
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1229
    .line 1230
    .line 1231
    move-result v5

    .line 1232
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1233
    .line 1234
    .line 1235
    move-result-wide v6

    .line 1236
    move-object v2, p0

    .line 1237
    check-cast v2, LJ4/i4;

    .line 1238
    .line 1239
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->H0(LJ4/q;IIJ)V

    .line 1240
    .line 1241
    .line 1242
    return v1

    .line 1243
    :pswitch_1f
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1244
    .line 1245
    .line 1246
    move-result-object p1

    .line 1247
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1248
    .line 1249
    .line 1250
    move-result-object p1

    .line 1251
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1252
    .line 1253
    .line 1254
    move-result p3

    .line 1255
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1256
    .line 1257
    .line 1258
    move-result-wide v2

    .line 1259
    check-cast p0, LJ4/i4;

    .line 1260
    .line 1261
    invoke-virtual {p0, p1, p3, v2, v3}, LJ4/i4;->t2(LJ4/q;IJ)V

    .line 1262
    .line 1263
    .line 1264
    return v1

    .line 1265
    :pswitch_20
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1266
    .line 1267
    .line 1268
    move-result-object p1

    .line 1269
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1270
    .line 1271
    .line 1272
    move-result-object p1

    .line 1273
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1274
    .line 1275
    .line 1276
    move-result p3

    .line 1277
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1278
    .line 1279
    .line 1280
    move-result p2

    .line 1281
    check-cast p0, LJ4/i4;

    .line 1282
    .line 1283
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->O0(LJ4/q;II)V

    .line 1284
    .line 1285
    .line 1286
    return v1

    .line 1287
    :pswitch_21
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1288
    .line 1289
    .line 1290
    move-result-object p1

    .line 1291
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1292
    .line 1293
    .line 1294
    move-result-object p1

    .line 1295
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1296
    .line 1297
    .line 1298
    move-result p2

    .line 1299
    check-cast p0, LJ4/i4;

    .line 1300
    .line 1301
    invoke-virtual {p0, p1, p2}, LJ4/i4;->f0(LJ4/q;I)V

    .line 1302
    .line 1303
    .line 1304
    return v1

    .line 1305
    :pswitch_22
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1306
    .line 1307
    .line 1308
    move-result-object p1

    .line 1309
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1310
    .line 1311
    .line 1312
    move-result-object p1

    .line 1313
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1314
    .line 1315
    .line 1316
    move-result p2

    .line 1317
    check-cast p0, LJ4/i4;

    .line 1318
    .line 1319
    invoke-virtual {p0, p1, p2}, LJ4/i4;->H(LJ4/q;I)V

    .line 1320
    .line 1321
    .line 1322
    return v1

    .line 1323
    :pswitch_23
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1324
    .line 1325
    .line 1326
    move-result-object p1

    .line 1327
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1328
    .line 1329
    .line 1330
    move-result-object p1

    .line 1331
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1332
    .line 1333
    .line 1334
    move-result p2

    .line 1335
    check-cast p0, LJ4/i4;

    .line 1336
    .line 1337
    invoke-virtual {p0, p1, p2}, LJ4/i4;->f1(LJ4/q;I)V

    .line 1338
    .line 1339
    .line 1340
    return v1

    .line 1341
    :pswitch_24
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1342
    .line 1343
    .line 1344
    move-result-object p1

    .line 1345
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1346
    .line 1347
    .line 1348
    move-result-object p1

    .line 1349
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1350
    .line 1351
    .line 1352
    move-result p3

    .line 1353
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1354
    .line 1355
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1356
    .line 1357
    .line 1358
    move-result-object p2

    .line 1359
    check-cast p2, Landroid/os/Bundle;

    .line 1360
    .line 1361
    check-cast p0, LJ4/i4;

    .line 1362
    .line 1363
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->i0(LJ4/q;ILandroid/os/Bundle;)V

    .line 1364
    .line 1365
    .line 1366
    return v1

    .line 1367
    :pswitch_25
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1368
    .line 1369
    .line 1370
    move-result-object p1

    .line 1371
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1372
    .line 1373
    .line 1374
    move-result-object p1

    .line 1375
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1376
    .line 1377
    .line 1378
    move-result p3

    .line 1379
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1380
    .line 1381
    .line 1382
    move-result p4

    .line 1383
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1384
    .line 1385
    .line 1386
    move-result-object p2

    .line 1387
    check-cast p0, LJ4/i4;

    .line 1388
    .line 1389
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->q1(LJ4/q;IILandroid/os/IBinder;)V

    .line 1390
    .line 1391
    .line 1392
    return v1

    .line 1393
    :pswitch_26
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1394
    .line 1395
    .line 1396
    move-result-object p1

    .line 1397
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1398
    .line 1399
    .line 1400
    move-result-object p1

    .line 1401
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1402
    .line 1403
    .line 1404
    move-result p3

    .line 1405
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1406
    .line 1407
    .line 1408
    move-result-object p2

    .line 1409
    check-cast p0, LJ4/i4;

    .line 1410
    .line 1411
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->Y(LJ4/q;ILandroid/os/IBinder;)V

    .line 1412
    .line 1413
    .line 1414
    return v1

    .line 1415
    :pswitch_27
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1416
    .line 1417
    .line 1418
    move-result-object p1

    .line 1419
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1420
    .line 1421
    .line 1422
    move-result-object p1

    .line 1423
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1424
    .line 1425
    .line 1426
    move-result p3

    .line 1427
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1428
    .line 1429
    .line 1430
    move-result p4

    .line 1431
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1432
    .line 1433
    invoke-static {p2, v0}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1434
    .line 1435
    .line 1436
    move-result-object p2

    .line 1437
    check-cast p2, Landroid/os/Bundle;

    .line 1438
    .line 1439
    check-cast p0, LJ4/i4;

    .line 1440
    .line 1441
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->B1(LJ4/q;IILandroid/os/Bundle;)V

    .line 1442
    .line 1443
    .line 1444
    return v1

    .line 1445
    :pswitch_28
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1446
    .line 1447
    .line 1448
    move-result-object p1

    .line 1449
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1450
    .line 1451
    .line 1452
    move-result-object p1

    .line 1453
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1454
    .line 1455
    .line 1456
    move-result p3

    .line 1457
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1458
    .line 1459
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1460
    .line 1461
    .line 1462
    move-result-object p2

    .line 1463
    check-cast p2, Landroid/os/Bundle;

    .line 1464
    .line 1465
    check-cast p0, LJ4/i4;

    .line 1466
    .line 1467
    if-eqz p1, :cond_20

    .line 1468
    .line 1469
    if-nez p2, :cond_1e

    .line 1470
    .line 1471
    goto :goto_6

    .line 1472
    :cond_1e
    iget-object p4, p0, LJ4/i4;->h:LJ4/k;

    .line 1473
    .line 1474
    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 1475
    .line 1476
    .line 1477
    move-result-object p1

    .line 1478
    invoke-virtual {p4, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 1479
    .line 1480
    .line 1481
    move-result-object p1

    .line 1482
    if-nez p1, :cond_1f

    .line 1483
    .line 1484
    goto :goto_6

    .line 1485
    :cond_1f
    :try_start_7
    iget p4, p1, LJ4/q2$e;->c:I

    .line 1486
    .line 1487
    invoke-static {p4, p2}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 1488
    .line 1489
    .line 1490
    move-result-object p2
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_7

    .line 1491
    new-instance p4, LI3/G;

    .line 1492
    .line 1493
    const/4 v0, 0x3

    .line 1494
    invoke-direct {p4, p2, v0}, LI3/G;-><init>(Ljava/lang/Object;I)V

    .line 1495
    .line 1496
    .line 1497
    new-instance p2, LJ3/C;

    .line 1498
    .line 1499
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 1500
    .line 1501
    .line 1502
    new-instance v0, LJ4/X3;

    .line 1503
    .line 1504
    invoke-direct {v0, p4, p2}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1505
    .line 1506
    .line 1507
    new-instance p2, LFd/b;

    .line 1508
    .line 1509
    const/4 p4, 0x4

    .line 1510
    invoke-direct {p2, v0, p4}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 1511
    .line 1512
    .line 1513
    const/16 p4, 0x14

    .line 1514
    .line 1515
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 1516
    .line 1517
    .line 1518
    goto :goto_6

    .line 1519
    :catch_7
    move-exception v0

    .line 1520
    move-object p0, v0

    .line 1521
    const-string p1, "Ignoring malformed Bundle for MediaItem"

    .line 1522
    .line 1523
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1524
    .line 1525
    .line 1526
    :cond_20
    :goto_6
    return v1

    .line 1527
    :pswitch_29
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1528
    .line 1529
    .line 1530
    move-result-object p1

    .line 1531
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1532
    .line 1533
    .line 1534
    move-result-object p1

    .line 1535
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1536
    .line 1537
    .line 1538
    move-result p3

    .line 1539
    invoke-virtual {p2}, Landroid/os/Parcel;->readFloat()F

    .line 1540
    .line 1541
    .line 1542
    move-result p2

    .line 1543
    check-cast p0, LJ4/i4;

    .line 1544
    .line 1545
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->g3(LJ4/q;IF)V

    .line 1546
    .line 1547
    .line 1548
    return v1

    .line 1549
    :pswitch_2a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1550
    .line 1551
    .line 1552
    move-result-object p1

    .line 1553
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1554
    .line 1555
    .line 1556
    move-result-object p1

    .line 1557
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1558
    .line 1559
    .line 1560
    move-result p3

    .line 1561
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1562
    .line 1563
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1564
    .line 1565
    .line 1566
    move-result-object p2

    .line 1567
    check-cast p2, Landroid/os/Bundle;

    .line 1568
    .line 1569
    check-cast p0, LJ4/i4;

    .line 1570
    .line 1571
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->O(LJ4/q;ILandroid/os/Bundle;)V

    .line 1572
    .line 1573
    .line 1574
    return v1

    .line 1575
    :pswitch_2b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1576
    .line 1577
    .line 1578
    move-result-object p1

    .line 1579
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1580
    .line 1581
    .line 1582
    move-result-object p1

    .line 1583
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1584
    .line 1585
    .line 1586
    move-result p2

    .line 1587
    check-cast p0, LJ4/i4;

    .line 1588
    .line 1589
    invoke-virtual {p0, p1, p2}, LJ4/i4;->G2(LJ4/q;I)V

    .line 1590
    .line 1591
    .line 1592
    return v1

    .line 1593
    :pswitch_2c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1594
    .line 1595
    .line 1596
    move-result-object p1

    .line 1597
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1598
    .line 1599
    .line 1600
    move-result-object p1

    .line 1601
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1602
    .line 1603
    .line 1604
    move-result p2

    .line 1605
    check-cast p0, LJ4/i4;

    .line 1606
    .line 1607
    invoke-virtual {p0, p1, p2}, LJ4/i4;->j0(LJ4/q;I)V

    .line 1608
    .line 1609
    .line 1610
    return v1

    .line 1611
    :pswitch_2d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1612
    .line 1613
    .line 1614
    move-result-object p1

    .line 1615
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1616
    .line 1617
    .line 1618
    move-result-object p1

    .line 1619
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1620
    .line 1621
    .line 1622
    move-result p2

    .line 1623
    check-cast p0, LJ4/i4;

    .line 1624
    .line 1625
    invoke-virtual {p0, p1, p2}, LJ4/i4;->d1(LJ4/q;I)V

    .line 1626
    .line 1627
    .line 1628
    return v1

    .line 1629
    :pswitch_2e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1630
    .line 1631
    .line 1632
    move-result-object p1

    .line 1633
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1634
    .line 1635
    .line 1636
    move-result-object v3

    .line 1637
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1638
    .line 1639
    .line 1640
    move-result v4

    .line 1641
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1642
    .line 1643
    .line 1644
    move-result v5

    .line 1645
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1646
    .line 1647
    .line 1648
    move-result v6

    .line 1649
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1650
    .line 1651
    .line 1652
    move-result v7

    .line 1653
    move-object v2, p0

    .line 1654
    check-cast v2, LJ4/i4;

    .line 1655
    .line 1656
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->U2(LJ4/q;IIII)V

    .line 1657
    .line 1658
    .line 1659
    return v1

    .line 1660
    :pswitch_2f
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1661
    .line 1662
    .line 1663
    move-result-object p1

    .line 1664
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1665
    .line 1666
    .line 1667
    move-result-object p1

    .line 1668
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1669
    .line 1670
    .line 1671
    move-result p3

    .line 1672
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1673
    .line 1674
    .line 1675
    move-result p4

    .line 1676
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1677
    .line 1678
    .line 1679
    move-result p2

    .line 1680
    check-cast p0, LJ4/i4;

    .line 1681
    .line 1682
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->N2(LJ4/q;III)V

    .line 1683
    .line 1684
    .line 1685
    return v1

    .line 1686
    :pswitch_30
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1687
    .line 1688
    .line 1689
    move-result-object p1

    .line 1690
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1691
    .line 1692
    .line 1693
    move-result-object p1

    .line 1694
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1695
    .line 1696
    .line 1697
    move-result p2

    .line 1698
    check-cast p0, LJ4/i4;

    .line 1699
    .line 1700
    invoke-virtual {p0, p1, p2}, LJ4/i4;->e0(LJ4/q;I)V

    .line 1701
    .line 1702
    .line 1703
    return v1

    .line 1704
    :pswitch_31
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1705
    .line 1706
    .line 1707
    move-result-object p1

    .line 1708
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1709
    .line 1710
    .line 1711
    move-result-object p1

    .line 1712
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1713
    .line 1714
    .line 1715
    move-result p3

    .line 1716
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1717
    .line 1718
    .line 1719
    move-result p4

    .line 1720
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1721
    .line 1722
    .line 1723
    move-result p2

    .line 1724
    check-cast p0, LJ4/i4;

    .line 1725
    .line 1726
    invoke-virtual {p0, p1, p3, p4, p2}, LJ4/i4;->H1(LJ4/q;III)V

    .line 1727
    .line 1728
    .line 1729
    return v1

    .line 1730
    :pswitch_32
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1731
    .line 1732
    .line 1733
    move-result-object p1

    .line 1734
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1735
    .line 1736
    .line 1737
    move-result-object p1

    .line 1738
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1739
    .line 1740
    .line 1741
    move-result p3

    .line 1742
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1743
    .line 1744
    .line 1745
    move-result p2

    .line 1746
    check-cast p0, LJ4/i4;

    .line 1747
    .line 1748
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->F(LJ4/q;II)V

    .line 1749
    .line 1750
    .line 1751
    return v1

    .line 1752
    :pswitch_33
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1753
    .line 1754
    .line 1755
    move-result-object p1

    .line 1756
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1757
    .line 1758
    .line 1759
    move-result-object p1

    .line 1760
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1761
    .line 1762
    .line 1763
    move-result p3

    .line 1764
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1765
    .line 1766
    .line 1767
    move-result p2

    .line 1768
    if-eqz p2, :cond_21

    .line 1769
    .line 1770
    move v0, v1

    .line 1771
    :cond_21
    check-cast p0, LJ4/i4;

    .line 1772
    .line 1773
    invoke-virtual {p0, p1, p3, v0}, LJ4/i4;->k2(LJ4/q;IZ)V

    .line 1774
    .line 1775
    .line 1776
    return v1

    .line 1777
    :pswitch_34
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1778
    .line 1779
    .line 1780
    move-result-object p1

    .line 1781
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1782
    .line 1783
    .line 1784
    move-result-object p1

    .line 1785
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1786
    .line 1787
    .line 1788
    move-result p3

    .line 1789
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1790
    .line 1791
    .line 1792
    move-result p2

    .line 1793
    check-cast p0, LJ4/i4;

    .line 1794
    .line 1795
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->X(LJ4/q;II)V

    .line 1796
    .line 1797
    .line 1798
    return v1

    .line 1799
    :pswitch_35
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1800
    .line 1801
    .line 1802
    move-result-object p1

    .line 1803
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1804
    .line 1805
    .line 1806
    move-result-object v3

    .line 1807
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1808
    .line 1809
    .line 1810
    move-result v4

    .line 1811
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1812
    .line 1813
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1814
    .line 1815
    .line 1816
    move-result-object p3

    .line 1817
    move-object v5, p3

    .line 1818
    check-cast v5, Landroid/os/Bundle;

    .line 1819
    .line 1820
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1821
    .line 1822
    .line 1823
    move-result-object p1

    .line 1824
    move-object v6, p1

    .line 1825
    check-cast v6, Landroid/os/Bundle;

    .line 1826
    .line 1827
    move-object v2, p0

    .line 1828
    check-cast v2, LJ4/i4;

    .line 1829
    .line 1830
    const/4 v7, 0x0

    .line 1831
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->K1(LJ4/q;ILandroid/os/Bundle;Landroid/os/Bundle;Z)V

    .line 1832
    .line 1833
    .line 1834
    return v1

    .line 1835
    :pswitch_36
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1836
    .line 1837
    .line 1838
    move-result-object p1

    .line 1839
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1840
    .line 1841
    .line 1842
    move-result-object p1

    .line 1843
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1844
    .line 1845
    .line 1846
    move-result p3

    .line 1847
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1848
    .line 1849
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1850
    .line 1851
    .line 1852
    move-result-object p2

    .line 1853
    check-cast p2, Landroid/os/Bundle;

    .line 1854
    .line 1855
    check-cast p0, LJ4/i4;

    .line 1856
    .line 1857
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->c1(LJ4/q;ILandroid/os/Bundle;)V

    .line 1858
    .line 1859
    .line 1860
    return v1

    .line 1861
    :pswitch_37
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1862
    .line 1863
    .line 1864
    move-result-object p1

    .line 1865
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1866
    .line 1867
    .line 1868
    move-result-object p1

    .line 1869
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1870
    .line 1871
    .line 1872
    move-result p3

    .line 1873
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1874
    .line 1875
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 1876
    .line 1877
    .line 1878
    move-result-object p2

    .line 1879
    check-cast p2, Landroid/os/Bundle;

    .line 1880
    .line 1881
    check-cast p0, LJ4/i4;

    .line 1882
    .line 1883
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->z2(LJ4/q;ILandroid/os/Bundle;)V

    .line 1884
    .line 1885
    .line 1886
    return v1

    .line 1887
    :pswitch_38
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1888
    .line 1889
    .line 1890
    move-result-object p1

    .line 1891
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1892
    .line 1893
    .line 1894
    move-result-object p1

    .line 1895
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1896
    .line 1897
    .line 1898
    move-result p3

    .line 1899
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1900
    .line 1901
    .line 1902
    move-result p2

    .line 1903
    if-eqz p2, :cond_22

    .line 1904
    .line 1905
    move v0, v1

    .line 1906
    :cond_22
    check-cast p0, LJ4/i4;

    .line 1907
    .line 1908
    invoke-virtual {p0, p1, p3, v0}, LJ4/i4;->I2(LJ4/q;IZ)V

    .line 1909
    .line 1910
    .line 1911
    return v1

    .line 1912
    :pswitch_39
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1913
    .line 1914
    .line 1915
    move-result-object p1

    .line 1916
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1917
    .line 1918
    .line 1919
    move-result-object v3

    .line 1920
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1921
    .line 1922
    .line 1923
    move-result v4

    .line 1924
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1925
    .line 1926
    .line 1927
    move-result-object v5

    .line 1928
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1929
    .line 1930
    .line 1931
    move-result v6

    .line 1932
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 1933
    .line 1934
    .line 1935
    move-result-wide v7

    .line 1936
    move-object v2, p0

    .line 1937
    check-cast v2, LJ4/i4;

    .line 1938
    .line 1939
    invoke-virtual/range {v2 .. v8}, LJ4/i4;->l2(LJ4/q;ILandroid/os/IBinder;IJ)V

    .line 1940
    .line 1941
    .line 1942
    return v1

    .line 1943
    :pswitch_3a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1944
    .line 1945
    .line 1946
    move-result-object p1

    .line 1947
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1948
    .line 1949
    .line 1950
    move-result-object p1

    .line 1951
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1952
    .line 1953
    .line 1954
    move-result p3

    .line 1955
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1956
    .line 1957
    .line 1958
    move-result-object p4

    .line 1959
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1960
    .line 1961
    .line 1962
    move-result p2

    .line 1963
    if-eqz p2, :cond_23

    .line 1964
    .line 1965
    move v0, v1

    .line 1966
    :cond_23
    check-cast p0, LJ4/i4;

    .line 1967
    .line 1968
    invoke-virtual {p0, p1, p3, p4, v0}, LJ4/i4;->I1(LJ4/q;ILandroid/os/IBinder;Z)V

    .line 1969
    .line 1970
    .line 1971
    return v1

    .line 1972
    :pswitch_3b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1973
    .line 1974
    .line 1975
    move-result-object p1

    .line 1976
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1977
    .line 1978
    .line 1979
    move-result-object p1

    .line 1980
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 1981
    .line 1982
    .line 1983
    move-result p3

    .line 1984
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1985
    .line 1986
    .line 1987
    move-result-object p2

    .line 1988
    check-cast p0, LJ4/i4;

    .line 1989
    .line 1990
    invoke-virtual {p0, p1, p3, p2, v1}, LJ4/i4;->I1(LJ4/q;ILandroid/os/IBinder;Z)V

    .line 1991
    .line 1992
    .line 1993
    return v1

    .line 1994
    :pswitch_3c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 1995
    .line 1996
    .line 1997
    move-result-object p1

    .line 1998
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 1999
    .line 2000
    .line 2001
    move-result-object p1

    .line 2002
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2003
    .line 2004
    .line 2005
    move-result p3

    .line 2006
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2007
    .line 2008
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 2009
    .line 2010
    .line 2011
    move-result-object p4

    .line 2012
    check-cast p4, Landroid/os/Bundle;

    .line 2013
    .line 2014
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2015
    .line 2016
    .line 2017
    move-result p2

    .line 2018
    if-eqz p2, :cond_24

    .line 2019
    .line 2020
    move v0, v1

    .line 2021
    :cond_24
    check-cast p0, LJ4/i4;

    .line 2022
    .line 2023
    invoke-virtual {p0, p1, p3, p4, v0}, LJ4/i4;->f3(LJ4/q;ILandroid/os/Bundle;Z)V

    .line 2024
    .line 2025
    .line 2026
    return v1

    .line 2027
    :pswitch_3d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2028
    .line 2029
    .line 2030
    move-result-object p1

    .line 2031
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2032
    .line 2033
    .line 2034
    move-result-object v3

    .line 2035
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2036
    .line 2037
    .line 2038
    move-result v4

    .line 2039
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2040
    .line 2041
    invoke-static {p2, p1}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 2042
    .line 2043
    .line 2044
    move-result-object p1

    .line 2045
    move-object v5, p1

    .line 2046
    check-cast v5, Landroid/os/Bundle;

    .line 2047
    .line 2048
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 2049
    .line 2050
    .line 2051
    move-result-wide v6

    .line 2052
    move-object v2, p0

    .line 2053
    check-cast v2, LJ4/i4;

    .line 2054
    .line 2055
    invoke-virtual/range {v2 .. v7}, LJ4/i4;->B2(LJ4/q;ILandroid/os/Bundle;J)V

    .line 2056
    .line 2057
    .line 2058
    return v1

    .line 2059
    :pswitch_3e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2060
    .line 2061
    .line 2062
    move-result-object p1

    .line 2063
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2064
    .line 2065
    .line 2066
    move-result-object p1

    .line 2067
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2068
    .line 2069
    .line 2070
    move-result p3

    .line 2071
    sget-object p4, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2072
    .line 2073
    invoke-static {p2, p4}, LJ4/r$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 2074
    .line 2075
    .line 2076
    move-result-object p2

    .line 2077
    check-cast p2, Landroid/os/Bundle;

    .line 2078
    .line 2079
    check-cast p0, LJ4/i4;

    .line 2080
    .line 2081
    invoke-virtual {p0, p1, p3, p2, v1}, LJ4/i4;->f3(LJ4/q;ILandroid/os/Bundle;Z)V

    .line 2082
    .line 2083
    .line 2084
    return v1

    .line 2085
    :pswitch_3f
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2086
    .line 2087
    .line 2088
    move-result-object p1

    .line 2089
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2090
    .line 2091
    .line 2092
    move-result-object p1

    .line 2093
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2094
    .line 2095
    .line 2096
    move-result p3

    .line 2097
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2098
    .line 2099
    .line 2100
    move-result p2

    .line 2101
    if-eqz p2, :cond_25

    .line 2102
    .line 2103
    move v0, v1

    .line 2104
    :cond_25
    check-cast p0, LJ4/i4;

    .line 2105
    .line 2106
    invoke-virtual {p0, p1, p3, v0}, LJ4/i4;->a0(LJ4/q;IZ)V

    .line 2107
    .line 2108
    .line 2109
    return v1

    .line 2110
    :pswitch_40
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2111
    .line 2112
    .line 2113
    move-result-object p1

    .line 2114
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2115
    .line 2116
    .line 2117
    move-result-object p1

    .line 2118
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2119
    .line 2120
    .line 2121
    move-result p2

    .line 2122
    check-cast p0, LJ4/i4;

    .line 2123
    .line 2124
    invoke-virtual {p0, p1, p2}, LJ4/i4;->t1(LJ4/q;I)V

    .line 2125
    .line 2126
    .line 2127
    return v1

    .line 2128
    :pswitch_41
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2129
    .line 2130
    .line 2131
    move-result-object p1

    .line 2132
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2133
    .line 2134
    .line 2135
    move-result-object p1

    .line 2136
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2137
    .line 2138
    .line 2139
    move-result p2

    .line 2140
    check-cast p0, LJ4/i4;

    .line 2141
    .line 2142
    invoke-virtual {p0, p1, p2}, LJ4/i4;->B3(LJ4/q;I)V

    .line 2143
    .line 2144
    .line 2145
    return v1

    .line 2146
    :pswitch_42
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2147
    .line 2148
    .line 2149
    move-result-object p1

    .line 2150
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2151
    .line 2152
    .line 2153
    move-result-object p1

    .line 2154
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2155
    .line 2156
    .line 2157
    move-result p3

    .line 2158
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2159
    .line 2160
    .line 2161
    move-result p2

    .line 2162
    check-cast p0, LJ4/i4;

    .line 2163
    .line 2164
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->b1(LJ4/q;II)V

    .line 2165
    .line 2166
    .line 2167
    return v1

    .line 2168
    :pswitch_43
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2169
    .line 2170
    .line 2171
    move-result-object p1

    .line 2172
    invoke-static {p1}, LJ4/q$a;->s(Landroid/os/IBinder;)LJ4/q;

    .line 2173
    .line 2174
    .line 2175
    move-result-object p1

    .line 2176
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 2177
    .line 2178
    .line 2179
    move-result p3

    .line 2180
    invoke-virtual {p2}, Landroid/os/Parcel;->readFloat()F

    .line 2181
    .line 2182
    .line 2183
    move-result p2

    .line 2184
    check-cast p0, LJ4/i4;

    .line 2185
    .line 2186
    invoke-virtual {p0, p1, p3, p2}, LJ4/i4;->y2(LJ4/q;IF)V

    .line 2187
    .line 2188
    .line 2189
    return v1

    .line 2190
    nop

    .line 2191
    :pswitch_data_0
    .packed-switch 0xbba
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    :pswitch_data_1
    .packed-switch 0xfa1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
