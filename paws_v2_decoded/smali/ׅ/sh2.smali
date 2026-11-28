.class public final Lׅ/sh2;
.super Lׅ/de0;
.source "_"


# instance fields
.field public final synthetic Х:Ljava/lang/Object;

.field public final synthetic х:I


# direct methods
.method public constructor <init>(Lׅ/rj;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/sh2;->х:I

    .line 1
    iput-object p1, p0, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 2
    const-string p1, "com.google.android.gms.cast.framework.ICastConnectionController"

    const/4 v0, 0x4

    invoke-direct {p0, p1, v0}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lׅ/we2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/sh2;->х:I

    .line 5
    iput-object p1, p0, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 6
    const-string p1, "com.google.android.gms.cast.framework.ISessionProvider"

    const/4 v0, 0x4

    invoke-direct {p0, p1, v0}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lׅ/xk2;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/sh2;->х:I

    .line 7
    iput-object p1, p0, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 8
    const-string p1, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher"

    const/4 v0, 0x4

    invoke-direct {p0, p1, v0}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lׅ/zn1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/sh2;->х:I

    .line 3
    iput-object p1, p0, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 4
    const-string p1, "com.google.android.gms.cast.framework.ISessionProxy"

    const/4 v0, 0x4

    invoke-direct {p0, p1, v0}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final k0(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget v4, v1, Lׅ/sh2;->х:I

    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x3

    .line 13
    const v7, 0xbdfcb8

    .line 14
    .line 15
    .line 16
    iget-object v8, v1, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v9, 0x2

    .line 19
    const/4 v10, 0x1

    .line 20
    const/4 v11, 0x0

    .line 21
    packed-switch v4, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    check-cast v8, Lׅ/rj;

    .line 25
    .line 26
    if-eq v0, v10, :cond_6

    .line 27
    .line 28
    const/4 v4, 0x5

    .line 29
    if-eq v0, v9, :cond_4

    .line 30
    .line 31
    if-eq v0, v6, :cond_2

    .line 32
    .line 33
    if-eq v0, v5, :cond_1

    .line 34
    .line 35
    if-eq v0, v4, :cond_0

    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_0
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v7}, Landroid/os/Parcel;->writeInt(I)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_0

    .line 47
    .line 48
    :cond_1
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v8, v0}, Lׅ/rj;->X(Lׅ/rj;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_2
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 68
    .line 69
    .line 70
    iget-object v2, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 71
    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    invoke-virtual {v2}, Lׅ/hi2;->Н()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    iget-object v2, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 81
    .line 82
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    new-instance v5, Lׅ/ka1;

    .line 87
    .line 88
    const/16 v6, 0x18

    .line 89
    .line 90
    invoke-direct {v5, v2, v6, v0}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iput-object v5, v4, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 94
    .line 95
    const/16 v0, 0x20d9

    .line 96
    .line 97
    iput v0, v4, Lׅ/bu1;->B:I

    .line 98
    .line 99
    invoke-virtual {v4}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v2, v10, v0}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 104
    .line 105
    .line 106
    :cond_3
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 107
    .line 108
    .line 109
    goto/16 :goto_0

    .line 110
    .line 111
    :cond_4
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sget-object v5, Lcom/google/android/gms/cast/LaunchOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 116
    .line 117
    invoke-static {v2, v5}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Lcom/google/android/gms/cast/LaunchOptions;

    .line 122
    .line 123
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 124
    .line 125
    .line 126
    iget-object v2, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 127
    .line 128
    if-eqz v2, :cond_5

    .line 129
    .line 130
    invoke-virtual {v2}, Lׅ/hi2;->Н()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_5

    .line 135
    .line 136
    iget-object v2, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 137
    .line 138
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    new-instance v7, Lׅ/k32;

    .line 143
    .line 144
    invoke-direct {v7, v2, v0, v5, v4}, Lׅ/k32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    iput-object v7, v6, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 148
    .line 149
    const/16 v0, 0x20d6

    .line 150
    .line 151
    iput v0, v6, Lׅ/bu1;->B:I

    .line 152
    .line 153
    invoke-virtual {v6}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v2, v10, v0}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v2, Lׅ/iu2;

    .line 162
    .line 163
    invoke-direct {v2, v1, v11}, Lׅ/iu2;-><init>(Lׅ/sh2;I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v2}, Lׅ/ew0;->В(Lׅ/qy0;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_6
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 182
    .line 183
    .line 184
    iget-object v2, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 185
    .line 186
    if-eqz v2, :cond_7

    .line 187
    .line 188
    invoke-virtual {v2}, Lׅ/hi2;->Н()Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_7

    .line 193
    .line 194
    iget-object v2, v8, Lׅ/rj;->y:Lׅ/hi2;

    .line 195
    .line 196
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    new-instance v6, Lׅ/mh2;

    .line 201
    .line 202
    invoke-direct {v6, v2, v0, v4, v11}, Lׅ/mh2;-><init>(Lׅ/hi2;Ljava/lang/String;Ljava/lang/String;I)V

    .line 203
    .line 204
    .line 205
    iput-object v6, v5, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 206
    .line 207
    const/16 v0, 0x20d7

    .line 208
    .line 209
    iput v0, v5, Lׅ/bu1;->B:I

    .line 210
    .line 211
    invoke-virtual {v5}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-virtual {v2, v10, v0}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    new-instance v2, Lׅ/iu2;

    .line 220
    .line 221
    invoke-direct {v2, v1, v10}, Lׅ/iu2;-><init>(Lׅ/sh2;I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v2}, Lׅ/ew0;->В(Lׅ/qy0;)V

    .line 225
    .line 226
    .line 227
    :cond_7
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 228
    .line 229
    .line 230
    :goto_0
    return v10

    .line 231
    :pswitch_0
    if-eq v0, v10, :cond_9

    .line 232
    .line 233
    if-eq v0, v9, :cond_8

    .line 234
    .line 235
    const/4 v10, 0x0

    .line 236
    goto :goto_1

    .line 237
    :cond_8
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3, v7}, Landroid/os/Parcel;->writeInt(I)V

    .line 241
    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_9
    invoke-virtual {v2}, Landroid/os/Parcel;->readLong()J

    .line 245
    .line 246
    .line 247
    move-result-wide v4

    .line 248
    invoke-virtual {v2}, Landroid/os/Parcel;->readLong()J

    .line 249
    .line 250
    .line 251
    move-result-wide v6

    .line 252
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 253
    .line 254
    .line 255
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    new-array v4, v9, [Ljava/lang/Long;

    .line 264
    .line 265
    aput-object v0, v4, v11

    .line 266
    .line 267
    aput-object v2, v4, v10

    .line 268
    .line 269
    check-cast v8, Lׅ/xk2;

    .line 270
    .line 271
    invoke-static {v8, v4}, Lׅ/xk2;->В(Lׅ/xk2;[Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 275
    .line 276
    .line 277
    :goto_1
    return v10

    .line 278
    :pswitch_1
    check-cast v8, Lׅ/we2;

    .line 279
    .line 280
    iget-object v4, v8, Lׅ/we2;->A:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 281
    .line 282
    if-eq v0, v10, :cond_d

    .line 283
    .line 284
    if-eq v0, v9, :cond_c

    .line 285
    .line 286
    if-eq v0, v6, :cond_b

    .line 287
    .line 288
    if-eq v0, v5, :cond_a

    .line 289
    .line 290
    const/4 v10, 0x0

    .line 291
    goto :goto_2

    .line 292
    :cond_a
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v3, v7}, Landroid/os/Parcel;->writeInt(I)V

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :cond_b
    iget-object v0, v8, Lׅ/we2;->B:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v3, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    goto :goto_2

    .line 308
    :cond_c
    iget-boolean v0, v4, Lcom/google/android/gms/cast/framework/CastOptions;->y:Z

    .line 309
    .line 310
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 311
    .line 312
    .line 313
    sget v2, Lׅ/wi2;->В:I

    .line 314
    .line 315
    invoke-virtual {v3, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 316
    .line 317
    .line 318
    goto :goto_2

    .line 319
    :cond_d
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v15

    .line 323
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 324
    .line 325
    .line 326
    new-instance v12, Lׅ/rj;

    .line 327
    .line 328
    iget-object v13, v8, Lׅ/we2;->В:Landroid/content/Context;

    .line 329
    .line 330
    iget-object v14, v8, Lׅ/we2;->B:Ljava/lang/String;

    .line 331
    .line 332
    new-instance v0, Lׅ/jt2;

    .line 333
    .line 334
    iget-object v2, v8, Lׅ/we2;->В:Landroid/content/Context;

    .line 335
    .line 336
    iget-object v5, v8, Lׅ/we2;->х:Lׅ/qh2;

    .line 337
    .line 338
    invoke-direct {v0, v2, v4, v5}, Lׅ/jt2;-><init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/qh2;)V

    .line 339
    .line 340
    .line 341
    move-object/from16 v18, v0

    .line 342
    .line 343
    move-object/from16 v16, v4

    .line 344
    .line 345
    move-object/from16 v17, v5

    .line 346
    .line 347
    invoke-direct/range {v12 .. v18}, Lׅ/rj;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/qh2;Lׅ/jt2;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v12}, Lׅ/zn1;->A()Lׅ/td0;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 355
    .line 356
    .line 357
    invoke-static {v3, v0}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 358
    .line 359
    .line 360
    :goto_2
    return v10

    .line 361
    :pswitch_2
    check-cast v8, Lׅ/zn1;

    .line 362
    .line 363
    packed-switch v0, :pswitch_data_1

    .line 364
    .line 365
    .line 366
    const/4 v10, 0x0

    .line 367
    goto/16 :goto_9

    .line 368
    .line 369
    :pswitch_3
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 370
    .line 371
    invoke-static {v2, v0}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    check-cast v0, Landroid/os/Bundle;

    .line 376
    .line 377
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 378
    .line 379
    .line 380
    check-cast v8, Lׅ/rj;

    .line 381
    .line 382
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->B(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    if-eqz v0, :cond_13

    .line 387
    .line 388
    iget-object v2, v0, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 389
    .line 390
    iget-object v4, v8, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 391
    .line 392
    invoke-virtual {v0, v4}, Lcom/google/android/gms/cast/CastDevice;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    if-nez v4, :cond_13

    .line 397
    .line 398
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 399
    .line 400
    .line 401
    move-result v4

    .line 402
    if-nez v4, :cond_f

    .line 403
    .line 404
    iget-object v4, v8, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 405
    .line 406
    if-eqz v4, :cond_e

    .line 407
    .line 408
    iget-object v4, v4, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 409
    .line 410
    invoke-static {v4, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    if-nez v2, :cond_f

    .line 415
    .line 416
    :cond_e
    const/4 v2, 0x1

    .line 417
    goto :goto_3

    .line 418
    :cond_f
    const/4 v2, 0x0

    .line 419
    :goto_3
    iput-object v0, v8, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 420
    .line 421
    sget-object v4, Lׅ/rj;->Н:Lׅ/zm0;

    .line 422
    .line 423
    if-eq v10, v2, :cond_10

    .line 424
    .line 425
    const-string v5, "unchanged"

    .line 426
    .line 427
    goto :goto_4

    .line 428
    :cond_10
    const-string v5, "changed"

    .line 429
    .line 430
    :goto_4
    new-array v6, v9, [Ljava/lang/Object;

    .line 431
    .line 432
    aput-object v0, v6, v11

    .line 433
    .line 434
    aput-object v5, v6, v10

    .line 435
    .line 436
    const-string v0, "update to device (%s) with name %s"

    .line 437
    .line 438
    invoke-virtual {v4, v0, v6}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    if-eqz v2, :cond_13

    .line 442
    .line 443
    iget-object v0, v8, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 444
    .line 445
    if-eqz v0, :cond_13

    .line 446
    .line 447
    iget-object v2, v8, Lׅ/rj;->x:Lׅ/jt2;

    .line 448
    .line 449
    if-eqz v2, :cond_11

    .line 450
    .line 451
    sget-object v4, Lׅ/jt2;->o:Lׅ/zm0;

    .line 452
    .line 453
    new-array v5, v10, [Ljava/lang/Object;

    .line 454
    .line 455
    aput-object v0, v5, v11

    .line 456
    .line 457
    iget-object v6, v4, Lׅ/zm0;->В:Ljava/lang/String;

    .line 458
    .line 459
    const-string v7, "update Cast device to %s"

    .line 460
    .line 461
    invoke-virtual {v4, v7, v5}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    invoke-static {v6, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 466
    .line 467
    .line 468
    iput-object v0, v2, Lׅ/jt2;->Р:Lcom/google/android/gms/cast/CastDevice;

    .line 469
    .line 470
    invoke-virtual {v2}, Lׅ/jt2;->А()V

    .line 471
    .line 472
    .line 473
    :cond_11
    iget-object v0, v8, Lׅ/rj;->A:Ljava/util/HashSet;

    .line 474
    .line 475
    new-instance v2, Ljava/util/HashSet;

    .line 476
    .line 477
    invoke-direct {v2, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    if-eqz v2, :cond_12

    .line 489
    .line 490
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    check-cast v2, Lׅ/nj;

    .line 495
    .line 496
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 497
    .line 498
    .line 499
    goto :goto_5

    .line 500
    :cond_12
    iget-object v0, v8, Lׅ/rj;->K:Lׅ/ts2;

    .line 501
    .line 502
    if-eqz v0, :cond_13

    .line 503
    .line 504
    iget-object v0, v0, Lׅ/ts2;->B:Lׅ/mm;

    .line 505
    .line 506
    invoke-virtual {v0}, Lׅ/mm;->y()Lׅ/gw2;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    iget v2, v0, Lׅ/gw2;->о:I

    .line 511
    .line 512
    add-int/2addr v2, v10

    .line 513
    iput v2, v0, Lׅ/gw2;->о:I

    .line 514
    .line 515
    :cond_13
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 516
    .line 517
    .line 518
    goto/16 :goto_9

    .line 519
    .line 520
    :pswitch_4
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 521
    .line 522
    invoke-static {v2, v0}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    check-cast v0, Landroid/os/Bundle;

    .line 527
    .line 528
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 529
    .line 530
    .line 531
    check-cast v8, Lׅ/rj;

    .line 532
    .line 533
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->B(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    iput-object v0, v8, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 538
    .line 539
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 540
    .line 541
    .line 542
    goto/16 :goto_9

    .line 543
    .line 544
    :pswitch_5
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 545
    .line 546
    invoke-static {v2, v0}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    check-cast v0, Landroid/os/Bundle;

    .line 551
    .line 552
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 553
    .line 554
    .line 555
    check-cast v8, Lׅ/rj;

    .line 556
    .line 557
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->B(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    iput-object v0, v8, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 562
    .line 563
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 564
    .line 565
    .line 566
    goto/16 :goto_9

    .line 567
    .line 568
    :pswitch_6
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v3, v7}, Landroid/os/Parcel;->writeInt(I)V

    .line 572
    .line 573
    .line 574
    goto/16 :goto_9

    .line 575
    .line 576
    :pswitch_7
    check-cast v8, Lׅ/rj;

    .line 577
    .line 578
    invoke-static {}, Lׅ/vp0;->x()V

    .line 579
    .line 580
    .line 581
    iget-object v0, v8, Lׅ/rj;->у:Lׅ/vb1;

    .line 582
    .line 583
    if-nez v0, :cond_14

    .line 584
    .line 585
    const-wide/16 v4, 0x0

    .line 586
    .line 587
    goto :goto_6

    .line 588
    :cond_14
    invoke-virtual {v0}, Lׅ/vb1;->X()J

    .line 589
    .line 590
    .line 591
    move-result-wide v4

    .line 592
    iget-object v0, v8, Lׅ/rj;->у:Lׅ/vb1;

    .line 593
    .line 594
    invoke-virtual {v0}, Lׅ/vb1;->B()J

    .line 595
    .line 596
    .line 597
    move-result-wide v6

    .line 598
    sub-long/2addr v4, v6

    .line 599
    :goto_6
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v3, v4, v5}, Landroid/os/Parcel;->writeLong(J)V

    .line 603
    .line 604
    .line 605
    goto/16 :goto_9

    .line 606
    .line 607
    :pswitch_8
    sget v0, Lׅ/wi2;->В:I

    .line 608
    .line 609
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 610
    .line 611
    .line 612
    move-result v0

    .line 613
    if-eqz v0, :cond_15

    .line 614
    .line 615
    const/4 v0, 0x1

    .line 616
    goto :goto_7

    .line 617
    :cond_15
    const/4 v0, 0x0

    .line 618
    :goto_7
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 619
    .line 620
    .line 621
    check-cast v8, Lׅ/rj;

    .line 622
    .line 623
    iget-object v2, v8, Lׅ/rj;->х:Lׅ/pf2;

    .line 624
    .line 625
    if-eqz v2, :cond_16

    .line 626
    .line 627
    :try_start_0
    check-cast v2, Lׅ/hf2;

    .line 628
    .line 629
    invoke-virtual {v2}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 630
    .line 631
    .line 632
    move-result-object v4

    .line 633
    invoke-virtual {v4, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v4, v11}, Landroid/os/Parcel;->writeInt(I)V

    .line 637
    .line 638
    .line 639
    const/4 v0, 0x6

    .line 640
    invoke-virtual {v2, v0, v4}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 641
    .line 642
    .line 643
    goto :goto_8

    .line 644
    :catch_0
    move-exception v0

    .line 645
    sget-object v2, Lׅ/rj;->Н:Lׅ/zm0;

    .line 646
    .line 647
    const-class v4, Lׅ/pf2;

    .line 648
    .line 649
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    new-array v5, v9, [Ljava/lang/Object;

    .line 654
    .line 655
    const-string v6, "disconnectFromDevice"

    .line 656
    .line 657
    aput-object v6, v5, v11

    .line 658
    .line 659
    aput-object v4, v5, v10

    .line 660
    .line 661
    const-string v4, "Unable to call %s on %s."

    .line 662
    .line 663
    invoke-virtual {v2, v0, v4, v5}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 664
    .line 665
    .line 666
    :goto_8
    invoke-virtual {v8, v11}, Lׅ/zn1;->B(I)V

    .line 667
    .line 668
    .line 669
    :cond_16
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 670
    .line 671
    .line 672
    goto :goto_9

    .line 673
    :pswitch_9
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 674
    .line 675
    invoke-static {v2, v0}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    check-cast v0, Landroid/os/Bundle;

    .line 680
    .line 681
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 682
    .line 683
    .line 684
    check-cast v8, Lׅ/rj;

    .line 685
    .line 686
    invoke-virtual {v8, v0}, Lׅ/rj;->y(Landroid/os/Bundle;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 690
    .line 691
    .line 692
    goto :goto_9

    .line 693
    :pswitch_a
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 694
    .line 695
    invoke-static {v2, v0}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    check-cast v0, Landroid/os/Bundle;

    .line 700
    .line 701
    invoke-static {v2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 702
    .line 703
    .line 704
    check-cast v8, Lׅ/rj;

    .line 705
    .line 706
    invoke-virtual {v8, v0}, Lׅ/rj;->y(Landroid/os/Bundle;)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 710
    .line 711
    .line 712
    goto :goto_9

    .line 713
    :pswitch_b
    new-instance v0, Lׅ/ey0;

    .line 714
    .line 715
    invoke-direct {v0, v8}, Lׅ/ey0;-><init>(Ljava/lang/Object;)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 719
    .line 720
    .line 721
    invoke-static {v3, v0}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 722
    .line 723
    .line 724
    :goto_9
    return v10

    .line 725
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch
.end method
