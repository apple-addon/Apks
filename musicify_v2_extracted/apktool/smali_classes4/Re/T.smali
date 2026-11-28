.class public abstract LRe/T;
.super Lcom/google/android/gms/internal/measurement/V;
.source "MusicApp"

# interfaces
.implements LRe/U;


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v2, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    packed-switch p1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    :pswitch_0
    return v0

    .line 8
    :pswitch_1
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 9
    .line 10
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LRe/k4;

    .line 15
    .line 16
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 17
    .line 18
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v1, "com.google.android.gms.measurement.internal.ITriggerUrisCallback"

    .line 32
    .line 33
    invoke-interface {v3, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    instance-of v5, v4, LRe/V;

    .line 38
    .line 39
    if-eqz v5, :cond_1

    .line 40
    .line 41
    move-object v1, v4

    .line 42
    check-cast v1, LRe/V;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v4, LRe/X;

    .line 46
    .line 47
    invoke-direct {v4, v3, v1}, Lcom/google/android/gms/internal/measurement/S;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    move-object v1, v4

    .line 51
    :goto_0
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 52
    .line 53
    .line 54
    check-cast p0, LRe/V0;

    .line 55
    .line 56
    invoke-virtual {p0, p1, v0, v1}, LRe/V0;->y1(LRe/k4;Landroid/os/Bundle;LRe/V;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 60
    .line 61
    .line 62
    return v2

    .line 63
    :pswitch_2
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 64
    .line 65
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, LRe/k4;

    .line 70
    .line 71
    sget-object v0, LRe/g;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 72
    .line 73
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, LRe/g;

    .line 78
    .line 79
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 80
    .line 81
    .line 82
    check-cast p0, LRe/V0;

    .line 83
    .line 84
    invoke-virtual {p0, p1, v0}, LRe/V0;->J(LRe/k4;LRe/g;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 88
    .line 89
    .line 90
    return v2

    .line 91
    :pswitch_3
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 92
    .line 93
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, LRe/k4;

    .line 98
    .line 99
    sget-object v0, LRe/U3;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 100
    .line 101
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, LRe/U3;

    .line 106
    .line 107
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-nez v3, :cond_2

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    const-string v1, "com.google.android.gms.measurement.internal.IUploadBatchesCallback"

    .line 115
    .line 116
    invoke-interface {v3, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    instance-of v5, v4, LRe/a0;

    .line 121
    .line 122
    if-eqz v5, :cond_3

    .line 123
    .line 124
    move-object v1, v4

    .line 125
    check-cast v1, LRe/a0;

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    new-instance v4, LRe/c0;

    .line 129
    .line 130
    invoke-direct {v4, v3, v1}, Lcom/google/android/gms/internal/measurement/S;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    move-object v1, v4

    .line 134
    :goto_1
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 135
    .line 136
    .line 137
    check-cast p0, LRe/V0;

    .line 138
    .line 139
    invoke-virtual {p0, p1, v0, v1}, LRe/V0;->G3(LRe/k4;LRe/U3;LRe/a0;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 143
    .line 144
    .line 145
    return v2

    .line 146
    :pswitch_4
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 147
    .line 148
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, LRe/k4;

    .line 153
    .line 154
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 155
    .line 156
    .line 157
    check-cast p0, LRe/V0;

    .line 158
    .line 159
    invoke-virtual {p0, p1}, LRe/V0;->l0(LRe/k4;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 163
    .line 164
    .line 165
    return v2

    .line 166
    :pswitch_5
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 167
    .line 168
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    check-cast p1, LRe/k4;

    .line 173
    .line 174
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 175
    .line 176
    .line 177
    check-cast p0, LRe/V0;

    .line 178
    .line 179
    invoke-virtual {p0, p1}, LRe/V0;->k3(LRe/k4;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 183
    .line 184
    .line 185
    return v2

    .line 186
    :pswitch_6
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 187
    .line 188
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, LRe/k4;

    .line 193
    .line 194
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 195
    .line 196
    .line 197
    check-cast p0, LRe/V0;

    .line 198
    .line 199
    invoke-virtual {p0, p1}, LRe/V0;->K2(LRe/k4;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 203
    .line 204
    .line 205
    return v2

    .line 206
    :pswitch_7
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 207
    .line 208
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    check-cast p1, LRe/k4;

    .line 213
    .line 214
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 215
    .line 216
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    check-cast v0, Landroid/os/Bundle;

    .line 221
    .line 222
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 223
    .line 224
    .line 225
    check-cast p0, LRe/V0;

    .line 226
    .line 227
    invoke-virtual {p0, p1, v0}, LRe/V0;->C(LRe/k4;Landroid/os/Bundle;)Ljava/util/List;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 235
    .line 236
    .line 237
    return v2

    .line 238
    :pswitch_8
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 239
    .line 240
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    check-cast p1, LRe/k4;

    .line 245
    .line 246
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 247
    .line 248
    .line 249
    check-cast p0, LRe/V0;

    .line 250
    .line 251
    invoke-virtual {p0, p1}, LRe/V0;->L0(LRe/k4;)LRe/m;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 256
    .line 257
    .line 258
    if-nez p0, :cond_4

    .line 259
    .line 260
    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 261
    .line 262
    .line 263
    return v2

    .line 264
    :cond_4
    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p0, p3, v2}, LRe/m;->writeToParcel(Landroid/os/Parcel;I)V

    .line 268
    .line 269
    .line 270
    return v2

    .line 271
    :pswitch_9
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 272
    .line 273
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    check-cast p1, LRe/k4;

    .line 278
    .line 279
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 280
    .line 281
    .line 282
    check-cast p0, LRe/V0;

    .line 283
    .line 284
    invoke-virtual {p0, p1}, LRe/V0;->r3(LRe/k4;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 288
    .line 289
    .line 290
    return v2

    .line 291
    :pswitch_a
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 292
    .line 293
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    check-cast p1, Landroid/os/Bundle;

    .line 298
    .line 299
    sget-object v0, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 300
    .line 301
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    check-cast v0, LRe/k4;

    .line 306
    .line 307
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 308
    .line 309
    .line 310
    check-cast p0, LRe/V0;

    .line 311
    .line 312
    invoke-virtual {p0, v0, p1}, LRe/V0;->C(LRe/k4;Landroid/os/Bundle;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 316
    .line 317
    .line 318
    return v2

    .line 319
    :pswitch_b
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 320
    .line 321
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    check-cast p1, LRe/k4;

    .line 326
    .line 327
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 328
    .line 329
    .line 330
    check-cast p0, LRe/V0;

    .line 331
    .line 332
    invoke-virtual {p0, p1}, LRe/V0;->K3(LRe/k4;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 336
    .line 337
    .line 338
    return v2

    .line 339
    :pswitch_c
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 352
    .line 353
    .line 354
    check-cast p0, LRe/V0;

    .line 355
    .line 356
    invoke-virtual {p0, p1, v0, v1}, LRe/V0;->E0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 357
    .line 358
    .line 359
    move-result-object p0

    .line 360
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 361
    .line 362
    .line 363
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 364
    .line 365
    .line 366
    return v2

    .line 367
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    sget-object v1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 376
    .line 377
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    check-cast v1, LRe/k4;

    .line 382
    .line 383
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 384
    .line 385
    .line 386
    check-cast p0, LRe/V0;

    .line 387
    .line 388
    invoke-virtual {p0, p1, v0, v1}, LRe/V0;->J3(Ljava/lang/String;Ljava/lang/String;LRe/k4;)Ljava/util/List;

    .line 389
    .line 390
    .line 391
    move-result-object p0

    .line 392
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 393
    .line 394
    .line 395
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 396
    .line 397
    .line 398
    return v2

    .line 399
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    sget-object v4, Lcom/google/android/gms/internal/measurement/U;->a:Ljava/lang/ClassLoader;

    .line 412
    .line 413
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    if-eqz v4, :cond_5

    .line 418
    .line 419
    move v0, v2

    .line 420
    :cond_5
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 421
    .line 422
    .line 423
    check-cast p0, LRe/V0;

    .line 424
    .line 425
    invoke-virtual {p0, p1, v1, v3, v0}, LRe/V0;->b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object p0

    .line 429
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 430
    .line 431
    .line 432
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 433
    .line 434
    .line 435
    return v2

    .line 436
    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    sget-object v3, Lcom/google/android/gms/internal/measurement/U;->a:Ljava/lang/ClassLoader;

    .line 445
    .line 446
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 447
    .line 448
    .line 449
    move-result v3

    .line 450
    if-eqz v3, :cond_6

    .line 451
    .line 452
    move v0, v2

    .line 453
    :cond_6
    sget-object v3, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 454
    .line 455
    invoke-static {p2, v3}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    check-cast v3, LRe/k4;

    .line 460
    .line 461
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 462
    .line 463
    .line 464
    check-cast p0, LRe/V0;

    .line 465
    .line 466
    invoke-virtual {p0, p1, v1, v0, v3}, LRe/V0;->E3(Ljava/lang/String;Ljava/lang/String;ZLRe/k4;)Ljava/util/List;

    .line 467
    .line 468
    .line 469
    move-result-object p0

    .line 470
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 471
    .line 472
    .line 473
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 474
    .line 475
    .line 476
    return v2

    .line 477
    :pswitch_10
    sget-object p1, LRe/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 478
    .line 479
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 480
    .line 481
    .line 482
    move-result-object p1

    .line 483
    check-cast p1, LRe/i;

    .line 484
    .line 485
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 486
    .line 487
    .line 488
    check-cast p0, LRe/V0;

    .line 489
    .line 490
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    iget-object p2, p1, LRe/i;->c:LRe/i4;

    .line 494
    .line 495
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    iget-object p2, p1, LRe/i;->a:Ljava/lang/String;

    .line 499
    .line 500
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    iget-object p2, p1, LRe/i;->a:Ljava/lang/String;

    .line 504
    .line 505
    invoke-virtual {p0, p2, v2}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 506
    .line 507
    .line 508
    new-instance p2, LRe/i;

    .line 509
    .line 510
    invoke-direct {p2, p1}, LRe/i;-><init>(LRe/i;)V

    .line 511
    .line 512
    .line 513
    new-instance p1, LRe/g1;

    .line 514
    .line 515
    invoke-direct {p1, p0, p2}, LRe/g1;-><init>(LRe/V0;LRe/i;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {p0, p1}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 522
    .line 523
    .line 524
    return v2

    .line 525
    :pswitch_11
    sget-object p1, LRe/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 526
    .line 527
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 528
    .line 529
    .line 530
    move-result-object p1

    .line 531
    check-cast p1, LRe/i;

    .line 532
    .line 533
    sget-object v0, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 534
    .line 535
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    check-cast v0, LRe/k4;

    .line 540
    .line 541
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 542
    .line 543
    .line 544
    check-cast p0, LRe/V0;

    .line 545
    .line 546
    invoke-virtual {p0, p1, v0}, LRe/V0;->o2(LRe/i;LRe/k4;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 550
    .line 551
    .line 552
    return v2

    .line 553
    :pswitch_12
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 554
    .line 555
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 556
    .line 557
    .line 558
    move-result-object p1

    .line 559
    check-cast p1, LRe/k4;

    .line 560
    .line 561
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 562
    .line 563
    .line 564
    check-cast p0, LRe/V0;

    .line 565
    .line 566
    invoke-virtual {p0, p1}, LRe/V0;->x0(LRe/k4;)Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object p0

    .line 570
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 571
    .line 572
    .line 573
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    return v2

    .line 577
    :pswitch_13
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 578
    .line 579
    .line 580
    move-result-wide v4

    .line 581
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v7

    .line 589
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v8

    .line 593
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 594
    .line 595
    .line 596
    move-object v3, p0

    .line 597
    check-cast v3, LRe/V0;

    .line 598
    .line 599
    invoke-virtual/range {v3 .. v8}, LRe/V0;->B0(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 603
    .line 604
    .line 605
    return v2

    .line 606
    :pswitch_14
    sget-object p1, LRe/G;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 607
    .line 608
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 609
    .line 610
    .line 611
    move-result-object p1

    .line 612
    check-cast p1, LRe/G;

    .line 613
    .line 614
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 619
    .line 620
    .line 621
    check-cast p0, LRe/V0;

    .line 622
    .line 623
    invoke-virtual {p0, p1, v0}, LRe/V0;->m3(LRe/G;Ljava/lang/String;)[B

    .line 624
    .line 625
    .line 626
    move-result-object p0

    .line 627
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 628
    .line 629
    .line 630
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 631
    .line 632
    .line 633
    return v2

    .line 634
    :pswitch_15
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 635
    .line 636
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 637
    .line 638
    .line 639
    move-result-object p1

    .line 640
    check-cast p1, LRe/k4;

    .line 641
    .line 642
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 643
    .line 644
    .line 645
    move-result v3

    .line 646
    if-eqz v3, :cond_7

    .line 647
    .line 648
    move v0, v2

    .line 649
    :cond_7
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 650
    .line 651
    .line 652
    check-cast p0, LRe/V0;

    .line 653
    .line 654
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 655
    .line 656
    .line 657
    iget-object p1, p1, LRe/k4;->a:Ljava/lang/String;

    .line 658
    .line 659
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 660
    .line 661
    .line 662
    iget-object p2, p0, LRe/V0;->f:LRe/c4;

    .line 663
    .line 664
    invoke-virtual {p2}, LRe/c4;->k()LRe/O0;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    new-instance v4, LRe/c1;

    .line 669
    .line 670
    invoke-direct {v4, p0, p1}, LRe/c1;-><init>(LRe/V0;Ljava/lang/String;)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v3, v4}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 674
    .line 675
    .line 676
    move-result-object p0

    .line 677
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object p0

    .line 681
    check-cast p0, Ljava/util/List;

    .line 682
    .line 683
    new-instance v3, Ljava/util/ArrayList;

    .line 684
    .line 685
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 686
    .line 687
    .line 688
    move-result v4

    .line 689
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 690
    .line 691
    .line 692
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 693
    .line 694
    .line 695
    move-result-object p0

    .line 696
    :cond_8
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 697
    .line 698
    .line 699
    move-result v4

    .line 700
    if-eqz v4, :cond_a

    .line 701
    .line 702
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v4

    .line 706
    check-cast v4, LRe/l4;

    .line 707
    .line 708
    if-nez v0, :cond_9

    .line 709
    .line 710
    iget-object v5, v4, LRe/l4;->c:Ljava/lang/String;

    .line 711
    .line 712
    invoke-static {v5}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 713
    .line 714
    .line 715
    move-result v5

    .line 716
    if-nez v5, :cond_8

    .line 717
    .line 718
    goto :goto_3

    .line 719
    :catch_0
    move-exception v0

    .line 720
    move-object p0, v0

    .line 721
    goto :goto_4

    .line 722
    :cond_9
    :goto_3
    new-instance v5, LRe/i4;

    .line 723
    .line 724
    invoke-direct {v5, v4}, LRe/i4;-><init>(LRe/l4;)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 728
    .line 729
    .line 730
    goto :goto_2

    .line 731
    :cond_a
    move-object v1, v3

    .line 732
    goto :goto_5

    .line 733
    :goto_4
    invoke-virtual {p2}, LRe/c4;->j()LRe/m0;

    .line 734
    .line 735
    .line 736
    move-result-object p2

    .line 737
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 738
    .line 739
    .line 740
    move-result-object p1

    .line 741
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 742
    .line 743
    const-string v0, "Failed to get user properties. appId"

    .line 744
    .line 745
    invoke-virtual {p2, v0, p1, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 746
    .line 747
    .line 748
    :goto_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 749
    .line 750
    .line 751
    invoke-virtual {p3, v1}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 752
    .line 753
    .line 754
    return v2

    .line 755
    :pswitch_16
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 756
    .line 757
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 758
    .line 759
    .line 760
    move-result-object p1

    .line 761
    check-cast p1, LRe/k4;

    .line 762
    .line 763
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 764
    .line 765
    .line 766
    check-cast p0, LRe/V0;

    .line 767
    .line 768
    invoke-virtual {p0, p1}, LRe/V0;->V2(LRe/k4;)V

    .line 769
    .line 770
    .line 771
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 772
    .line 773
    .line 774
    return v2

    .line 775
    :pswitch_17
    sget-object p1, LRe/G;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 776
    .line 777
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 778
    .line 779
    .line 780
    move-result-object p1

    .line 781
    check-cast p1, LRe/G;

    .line 782
    .line 783
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v0

    .line 787
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 791
    .line 792
    .line 793
    check-cast p0, LRe/V0;

    .line 794
    .line 795
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 796
    .line 797
    .line 798
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {p0, v0, v2}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 802
    .line 803
    .line 804
    new-instance p2, LRe/r1;

    .line 805
    .line 806
    invoke-direct {p2, p0, p1, v0}, LRe/r1;-><init>(LRe/V0;LRe/G;Ljava/lang/String;)V

    .line 807
    .line 808
    .line 809
    invoke-virtual {p0, p2}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 813
    .line 814
    .line 815
    return v2

    .line 816
    :pswitch_18
    sget-object p1, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 817
    .line 818
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 819
    .line 820
    .line 821
    move-result-object p1

    .line 822
    check-cast p1, LRe/k4;

    .line 823
    .line 824
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 825
    .line 826
    .line 827
    check-cast p0, LRe/V0;

    .line 828
    .line 829
    invoke-virtual {p0, p1}, LRe/V0;->Q(LRe/k4;)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 833
    .line 834
    .line 835
    return v2

    .line 836
    :pswitch_19
    sget-object p1, LRe/i4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 837
    .line 838
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 839
    .line 840
    .line 841
    move-result-object p1

    .line 842
    check-cast p1, LRe/i4;

    .line 843
    .line 844
    sget-object v0, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 845
    .line 846
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    check-cast v0, LRe/k4;

    .line 851
    .line 852
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 853
    .line 854
    .line 855
    check-cast p0, LRe/V0;

    .line 856
    .line 857
    invoke-virtual {p0, p1, v0}, LRe/V0;->M0(LRe/i4;LRe/k4;)V

    .line 858
    .line 859
    .line 860
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 861
    .line 862
    .line 863
    return v2

    .line 864
    :pswitch_1a
    sget-object p1, LRe/G;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 865
    .line 866
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 867
    .line 868
    .line 869
    move-result-object p1

    .line 870
    check-cast p1, LRe/G;

    .line 871
    .line 872
    sget-object v0, LRe/k4;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 873
    .line 874
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/measurement/U;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    check-cast v0, LRe/k4;

    .line 879
    .line 880
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/U;->d(Landroid/os/Parcel;)V

    .line 881
    .line 882
    .line 883
    check-cast p0, LRe/V0;

    .line 884
    .line 885
    invoke-virtual {p0, p1, v0}, LRe/V0;->C2(LRe/G;LRe/k4;)V

    .line 886
    .line 887
    .line 888
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 889
    .line 890
    .line 891
    return v2

    .line 892
    nop

    .line 893
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1a
        :pswitch_19
        :pswitch_0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_0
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
        :pswitch_0
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
