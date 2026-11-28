.class public abstract LJ4/q$a;
.super Landroid/os/Binder;
.source "MusicApp"

# interfaces
.implements LJ4/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/q$a$a;
    }
.end annotation


# direct methods
.method public static s(Landroid/os/IBinder;)LJ4/q;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string v0, "androidx.media3.session.IMediaController"

    .line 6
    .line 7
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    instance-of v1, v0, LJ4/q;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    check-cast v0, LJ4/q;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    new-instance v0, LJ4/q$a$a;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p0, v0, LJ4/q$a$a;->f:Landroid/os/IBinder;

    .line 26
    .line 27
    return-object v0
.end method


# virtual methods
.method public final asBinder()Landroid/os/IBinder;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const-string v0, "androidx.media3.session.IMediaController"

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
    const/16 v0, 0xfa1

    .line 24
    .line 25
    if-eq p1, v0, :cond_6

    .line 26
    .line 27
    const/16 v0, 0xfa2

    .line 28
    .line 29
    if-eq p1, v0, :cond_5

    .line 30
    .line 31
    packed-switch p1, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    invoke-super {p0, p1, p2, p3, p4}, Landroid/os/Binder;->onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    check-cast p0, LJ4/z1;

    .line 52
    .line 53
    invoke-virtual {p0, p1, p3, p2}, LJ4/z1;->y(III)V

    .line 54
    .line 55
    .line 56
    return v1

    .line 57
    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 62
    .line 63
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p4

    .line 67
    check-cast p4, Landroid/os/Bundle;

    .line 68
    .line 69
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/os/Bundle;

    .line 74
    .line 75
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, Landroid/os/Bundle;

    .line 80
    .line 81
    check-cast p0, LJ4/z1;

    .line 82
    .line 83
    if-eqz p4, :cond_3

    .line 84
    .line 85
    if-nez v0, :cond_2

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    :try_start_0
    invoke-static {p4}, LJ4/r4;->a(Landroid/os/Bundle;)LJ4/r4;

    .line 89
    .line 90
    .line 91
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    new-instance p4, LJ4/r1;

    .line 93
    .line 94
    invoke-direct {p4, p1, p3, v0, p2}, LJ4/r1;-><init>(ILJ4/r4;Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, p4}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :catch_0
    move-exception p0

    .line 102
    const-string p1, "Ignoring malformed Bundle for SessionCommand"

    .line 103
    .line 104
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    :goto_0
    const-string p0, "Ignoring custom command progress update with null args."

    .line 109
    .line 110
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 119
    .line 120
    invoke-virtual {p2, p3}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    check-cast p0, LJ4/z1;

    .line 125
    .line 126
    invoke-virtual {p0, p1, p2}, LJ4/z1;->R0(ILjava/util/List;)V

    .line 127
    .line 128
    .line 129
    return v1

    .line 130
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 131
    .line 132
    .line 133
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 134
    .line 135
    invoke-static {p2, p1}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Landroid/os/Bundle;

    .line 140
    .line 141
    check-cast p0, LJ4/z1;

    .line 142
    .line 143
    :try_start_1
    invoke-static {p1}, LJ4/t4;->a(Landroid/os/Bundle;)LJ4/t4;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 144
    .line 145
    .line 146
    new-instance p1, LJ3/j;

    .line 147
    .line 148
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :catch_1
    move-exception p0

    .line 156
    const-string p1, "Ignoring malformed Bundle for SessionError"

    .line 157
    .line 158
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    :goto_1
    return v1

    .line 162
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    sget-object p3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 167
    .line 168
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    check-cast p2, Landroid/app/PendingIntent;

    .line 173
    .line 174
    check-cast p0, LJ4/z1;

    .line 175
    .line 176
    new-instance p3, LJ4/S;

    .line 177
    .line 178
    invoke-direct {p3, p1, p2}, LJ4/S;-><init>(ILandroid/app/PendingIntent;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, p3}, LJ4/z1;->A(LJ4/z1$a;)V

    .line 182
    .line 183
    .line 184
    return v1

    .line 185
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 190
    .line 191
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p4

    .line 195
    check-cast p4, Landroid/os/Bundle;

    .line 196
    .line 197
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    check-cast p2, Landroid/os/Bundle;

    .line 202
    .line 203
    check-cast p0, LJ4/z1;

    .line 204
    .line 205
    invoke-virtual {p0, p1, p4, p2}, LJ4/z1;->Q2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 206
    .line 207
    .line 208
    return v1

    .line 209
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 214
    .line 215
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    check-cast p2, Landroid/os/Bundle;

    .line 220
    .line 221
    check-cast p0, LJ4/z1;

    .line 222
    .line 223
    invoke-virtual {p0, p1, p2}, LJ4/z1;->z3(ILandroid/os/Bundle;)V

    .line 224
    .line 225
    .line 226
    return v1

    .line 227
    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    check-cast p0, LJ4/z1;

    .line 232
    .line 233
    invoke-virtual {p0, p1}, LJ4/z1;->w(I)V

    .line 234
    .line 235
    .line 236
    return v1

    .line 237
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 242
    .line 243
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p4

    .line 247
    check-cast p4, Landroid/os/Bundle;

    .line 248
    .line 249
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    check-cast p2, Landroid/os/Bundle;

    .line 254
    .line 255
    check-cast p0, LJ4/z1;

    .line 256
    .line 257
    invoke-virtual {p0, p1, p4, p2}, LJ4/z1;->Y2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 258
    .line 259
    .line 260
    return v1

    .line 261
    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 266
    .line 267
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    check-cast p2, Landroid/os/Bundle;

    .line 272
    .line 273
    check-cast p0, LJ4/z1;

    .line 274
    .line 275
    invoke-virtual {p0, p1, p2}, LJ4/z1;->J2(ILandroid/os/Bundle;)V

    .line 276
    .line 277
    .line 278
    return v1

    .line 279
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 284
    .line 285
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    check-cast p2, Landroid/os/Bundle;

    .line 290
    .line 291
    check-cast p0, LJ4/z1;

    .line 292
    .line 293
    invoke-virtual {p0, p1, p2}, LJ4/z1;->M2(ILandroid/os/Bundle;)V

    .line 294
    .line 295
    .line 296
    return v1

    .line 297
    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 298
    .line 299
    .line 300
    move-result p1

    .line 301
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 302
    .line 303
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object p3

    .line 307
    check-cast p3, Landroid/os/Bundle;

    .line 308
    .line 309
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 310
    .line 311
    .line 312
    move-result p2

    .line 313
    if-eqz p2, :cond_4

    .line 314
    .line 315
    move p2, v1

    .line 316
    goto :goto_2

    .line 317
    :cond_4
    const/4 p2, 0x0

    .line 318
    :goto_2
    check-cast p0, LJ4/z1;

    .line 319
    .line 320
    invoke-virtual {p0, p1, p3, p2}, LJ4/z1;->C3(ILandroid/os/Bundle;Z)V

    .line 321
    .line 322
    .line 323
    return v1

    .line 324
    :pswitch_c
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 325
    .line 326
    .line 327
    check-cast p0, LJ4/z1;

    .line 328
    .line 329
    invoke-virtual {p0}, LJ4/z1;->B()V

    .line 330
    .line 331
    .line 332
    return v1

    .line 333
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 338
    .line 339
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p4

    .line 343
    check-cast p4, Landroid/os/Bundle;

    .line 344
    .line 345
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    check-cast p2, Landroid/os/Bundle;

    .line 350
    .line 351
    check-cast p0, LJ4/z1;

    .line 352
    .line 353
    invoke-virtual {p0, p1, p4, p2}, LJ4/z1;->P2(ILandroid/os/Bundle;Landroid/os/Bundle;)V

    .line 354
    .line 355
    .line 356
    return v1

    .line 357
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 358
    .line 359
    .line 360
    move-result p1

    .line 361
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 362
    .line 363
    invoke-virtual {p2, p3}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 364
    .line 365
    .line 366
    move-result-object p2

    .line 367
    check-cast p0, LJ4/z1;

    .line 368
    .line 369
    invoke-virtual {p0, p1, p2}, LJ4/z1;->G(ILjava/util/List;)V

    .line 370
    .line 371
    .line 372
    return v1

    .line 373
    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 374
    .line 375
    .line 376
    move-result p1

    .line 377
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 378
    .line 379
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object p2

    .line 383
    check-cast p2, Landroid/os/Bundle;

    .line 384
    .line 385
    check-cast p0, LJ4/z1;

    .line 386
    .line 387
    invoke-virtual {p0, p1, p2}, LJ4/z1;->W0(ILandroid/os/Bundle;)V

    .line 388
    .line 389
    .line 390
    return v1

    .line 391
    :pswitch_10
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 392
    .line 393
    .line 394
    move-result p1

    .line 395
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 396
    .line 397
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object p2

    .line 401
    check-cast p2, Landroid/os/Bundle;

    .line 402
    .line 403
    check-cast p0, LJ4/z1;

    .line 404
    .line 405
    invoke-virtual {p0, p1, p2}, LJ4/z1;->L1(ILandroid/os/Bundle;)V

    .line 406
    .line 407
    .line 408
    return v1

    .line 409
    :pswitch_11
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 410
    .line 411
    .line 412
    move-result p1

    .line 413
    sget-object p3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 414
    .line 415
    invoke-static {p2, p3}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object p2

    .line 419
    check-cast p2, Landroid/os/Bundle;

    .line 420
    .line 421
    check-cast p0, LJ4/z1;

    .line 422
    .line 423
    invoke-virtual {p0, p1, p2}, LJ4/z1;->o0(ILandroid/os/Bundle;)V

    .line 424
    .line 425
    .line 426
    return v1

    .line 427
    :cond_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 428
    .line 429
    .line 430
    move-result p1

    .line 431
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object p3

    .line 435
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 436
    .line 437
    .line 438
    move-result p4

    .line 439
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 440
    .line 441
    invoke-static {p2, v0}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object p2

    .line 445
    check-cast p2, Landroid/os/Bundle;

    .line 446
    .line 447
    check-cast p0, LJ4/z1;

    .line 448
    .line 449
    invoke-virtual {p0, p1, p4, p2, p3}, LJ4/z1;->t3(IILandroid/os/Bundle;Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    return v1

    .line 453
    :cond_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 454
    .line 455
    .line 456
    move-result p1

    .line 457
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object p3

    .line 461
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 462
    .line 463
    .line 464
    move-result p4

    .line 465
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 466
    .line 467
    invoke-static {p2, v0}, LJ4/q$b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object p2

    .line 471
    check-cast p2, Landroid/os/Bundle;

    .line 472
    .line 473
    check-cast p0, LJ4/z1;

    .line 474
    .line 475
    invoke-virtual {p0, p1, p4, p2, p3}, LJ4/z1;->O2(IILandroid/os/Bundle;Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    return v1

    .line 479
    :pswitch_data_0
    .packed-switch 0xbb9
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
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
