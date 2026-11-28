.class public final Lׅ/fi2;
.super Lׅ/id2;
.source "_"


# instance fields
.field public final synthetic Х:Ljava/lang/Object;

.field public final synthetic х:I


# direct methods
.method public constructor <init>(Lׅ/kf2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/fi2;->х:I

    .line 5
    iput-object p1, p0, Lׅ/fi2;->Х:Ljava/lang/Object;

    .line 6
    const-string p1, "com.google.android.gms.cast.framework.ISessionProvider"

    const/4 v0, 0x3

    invoke-direct {p0, p1, v0}, Lׅ/id2;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lׅ/kl2;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/fi2;->х:I

    .line 7
    iput-object p1, p0, Lׅ/fi2;->Х:Ljava/lang/Object;

    .line 8
    const-string p1, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher"

    const/4 v0, 0x3

    invoke-direct {p0, p1, v0}, Lׅ/id2;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lׅ/mp1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/fi2;->х:I

    .line 3
    iput-object p1, p0, Lׅ/fi2;->Х:Ljava/lang/Object;

    .line 4
    const-string p1, "com.google.android.gms.cast.framework.ISessionProxy"

    const/4 v0, 0x3

    invoke-direct {p0, p1, v0}, Lׅ/id2;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lׅ/wj;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/fi2;->х:I

    .line 1
    iput-object p1, p0, Lׅ/fi2;->Х:Ljava/lang/Object;

    .line 2
    const-string p1, "com.google.android.gms.cast.framework.ICastConnectionController"

    invoke-direct {p0, p1, v0}, Lׅ/id2;-><init>(Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final h0(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 20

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
    iget v4, v1, Lׅ/fi2;->х:I

    .line 10
    .line 11
    const/4 v5, 0x6

    .line 12
    const/4 v6, 0x4

    .line 13
    const/4 v7, 0x3

    .line 14
    const v8, 0xbdfcb8

    .line 15
    .line 16
    .line 17
    iget-object v9, v1, Lׅ/fi2;->Х:Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v10, 0x2

    .line 20
    const/4 v11, 0x1

    .line 21
    const/4 v12, 0x0

    .line 22
    packed-switch v4, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    check-cast v9, Lׅ/wj;

    .line 26
    .line 27
    if-eq v0, v11, :cond_6

    .line 28
    .line 29
    if-eq v0, v10, :cond_4

    .line 30
    .line 31
    if-eq v0, v7, :cond_2

    .line 32
    .line 33
    if-eq v0, v6, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x5

    .line 36
    if-eq v0, v2, :cond_0

    .line 37
    .line 38
    const/4 v11, 0x0

    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :cond_0
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v8}, Landroid/os/Parcel;->writeInt(I)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_1
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v9, v0}, Lׅ/wj;->X(Lׅ/wj;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_0

    .line 63
    .line 64
    :cond_2
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v9, Lׅ/wj;->y:Lׅ/ui2;

    .line 72
    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    invoke-virtual {v2}, Lׅ/ui2;->Н()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    iget-object v2, v9, Lׅ/wj;->y:Lׅ/ui2;

    .line 82
    .line 83
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    new-instance v5, Lׅ/vb1;

    .line 88
    .line 89
    const/16 v6, 0x19

    .line 90
    .line 91
    invoke-direct {v5, v2, v6, v0}, Lׅ/vb1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-object v5, v4, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 95
    .line 96
    const/16 v0, 0x20d9

    .line 97
    .line 98
    iput v0, v4, Lׅ/wz1;->А:I

    .line 99
    .line 100
    invoke-virtual {v4}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v2, v11, v0}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 105
    .line 106
    .line 107
    :cond_3
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :cond_4
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sget-object v4, Lcom/google/android/gms/cast/LaunchOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 117
    .line 118
    invoke-static {v2, v4}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, Lcom/google/android/gms/cast/LaunchOptions;

    .line 123
    .line 124
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, v9, Lׅ/wj;->y:Lׅ/ui2;

    .line 128
    .line 129
    if-eqz v2, :cond_5

    .line 130
    .line 131
    invoke-virtual {v2}, Lׅ/ui2;->Н()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_5

    .line 136
    .line 137
    iget-object v2, v9, Lׅ/wj;->y:Lׅ/ui2;

    .line 138
    .line 139
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    new-instance v7, Lׅ/l22;

    .line 144
    .line 145
    invoke-direct {v7, v2, v0, v4, v5}, Lׅ/l22;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    iput-object v7, v6, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 149
    .line 150
    const/16 v0, 0x20d6

    .line 151
    .line 152
    iput v0, v6, Lׅ/wz1;->А:I

    .line 153
    .line 154
    invoke-virtual {v6}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v2, v11, v0}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    new-instance v2, Lׅ/vu2;

    .line 163
    .line 164
    invoke-direct {v2, v1, v12}, Lׅ/vu2;-><init>(Lׅ/fi2;I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v2}, Lׅ/kx0;->В(Lׅ/wz0;)V

    .line 168
    .line 169
    .line 170
    :cond_5
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_6
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 183
    .line 184
    .line 185
    iget-object v2, v9, Lׅ/wj;->y:Lׅ/ui2;

    .line 186
    .line 187
    if-eqz v2, :cond_7

    .line 188
    .line 189
    invoke-virtual {v2}, Lׅ/ui2;->Н()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_7

    .line 194
    .line 195
    iget-object v2, v9, Lׅ/wj;->y:Lׅ/ui2;

    .line 196
    .line 197
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    new-instance v6, Lׅ/zh2;

    .line 202
    .line 203
    invoke-direct {v6, v2, v0, v4, v12}, Lׅ/zh2;-><init>(Lׅ/ui2;Ljava/lang/String;Ljava/lang/String;I)V

    .line 204
    .line 205
    .line 206
    iput-object v6, v5, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 207
    .line 208
    const/16 v0, 0x20d7

    .line 209
    .line 210
    iput v0, v5, Lׅ/wz1;->А:I

    .line 211
    .line 212
    invoke-virtual {v5}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v2, v11, v0}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    new-instance v2, Lׅ/vu2;

    .line 221
    .line 222
    invoke-direct {v2, v1, v11}, Lׅ/vu2;-><init>(Lׅ/fi2;I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v2}, Lׅ/kx0;->В(Lׅ/wz0;)V

    .line 226
    .line 227
    .line 228
    :cond_7
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 229
    .line 230
    .line 231
    :goto_0
    return v11

    .line 232
    :pswitch_0
    if-eq v0, v11, :cond_9

    .line 233
    .line 234
    if-eq v0, v10, :cond_8

    .line 235
    .line 236
    const/4 v11, 0x0

    .line 237
    goto :goto_1

    .line 238
    :cond_8
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v3, v8}, Landroid/os/Parcel;->writeInt(I)V

    .line 242
    .line 243
    .line 244
    goto :goto_1

    .line 245
    :cond_9
    invoke-virtual {v2}, Landroid/os/Parcel;->readLong()J

    .line 246
    .line 247
    .line 248
    move-result-wide v4

    .line 249
    invoke-virtual {v2}, Landroid/os/Parcel;->readLong()J

    .line 250
    .line 251
    .line 252
    move-result-wide v6

    .line 253
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    new-array v4, v10, [Ljava/lang/Long;

    .line 265
    .line 266
    aput-object v0, v4, v12

    .line 267
    .line 268
    aput-object v2, v4, v11

    .line 269
    .line 270
    check-cast v9, Lׅ/kl2;

    .line 271
    .line 272
    invoke-static {v9, v4}, Lׅ/kl2;->В(Lׅ/kl2;[Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 276
    .line 277
    .line 278
    :goto_1
    return v11

    .line 279
    :pswitch_1
    check-cast v9, Lׅ/kf2;

    .line 280
    .line 281
    iget-object v4, v9, Lׅ/kf2;->A:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 282
    .line 283
    if-eq v0, v11, :cond_d

    .line 284
    .line 285
    if-eq v0, v10, :cond_c

    .line 286
    .line 287
    if-eq v0, v7, :cond_b

    .line 288
    .line 289
    if-eq v0, v6, :cond_a

    .line 290
    .line 291
    const/4 v11, 0x0

    .line 292
    goto :goto_2

    .line 293
    :cond_a
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v3, v8}, Landroid/os/Parcel;->writeInt(I)V

    .line 297
    .line 298
    .line 299
    goto :goto_2

    .line 300
    :cond_b
    iget-object v0, v9, Lׅ/kf2;->B:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v3, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    goto :goto_2

    .line 309
    :cond_c
    iget-boolean v0, v4, Lcom/google/android/gms/cast/framework/CastOptions;->y:Z

    .line 310
    .line 311
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 312
    .line 313
    .line 314
    sget v2, Lׅ/jj2;->В:I

    .line 315
    .line 316
    invoke-virtual {v3, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 317
    .line 318
    .line 319
    goto :goto_2

    .line 320
    :cond_d
    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v16

    .line 324
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 325
    .line 326
    .line 327
    new-instance v13, Lׅ/wj;

    .line 328
    .line 329
    iget-object v14, v9, Lׅ/kf2;->В:Landroid/content/Context;

    .line 330
    .line 331
    iget-object v15, v9, Lׅ/kf2;->B:Ljava/lang/String;

    .line 332
    .line 333
    new-instance v0, Lׅ/wt2;

    .line 334
    .line 335
    iget-object v2, v9, Lׅ/kf2;->В:Landroid/content/Context;

    .line 336
    .line 337
    iget-object v5, v9, Lׅ/kf2;->х:Lׅ/di2;

    .line 338
    .line 339
    invoke-direct {v0, v2, v4, v5}, Lׅ/wt2;-><init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/di2;)V

    .line 340
    .line 341
    .line 342
    move-object/from16 v19, v0

    .line 343
    .line 344
    move-object/from16 v17, v4

    .line 345
    .line 346
    move-object/from16 v18, v5

    .line 347
    .line 348
    invoke-direct/range {v13 .. v19}, Lׅ/wj;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/di2;Lׅ/wt2;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v13}, Lׅ/mp1;->A()Lׅ/pe0;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 356
    .line 357
    .line 358
    invoke-static {v3, v0}, Lׅ/jj2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 359
    .line 360
    .line 361
    :goto_2
    return v11

    .line 362
    :pswitch_2
    check-cast v9, Lׅ/mp1;

    .line 363
    .line 364
    packed-switch v0, :pswitch_data_1

    .line 365
    .line 366
    .line 367
    const/4 v11, 0x0

    .line 368
    goto/16 :goto_9

    .line 369
    .line 370
    :pswitch_3
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 371
    .line 372
    invoke-static {v2, v0}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    check-cast v0, Landroid/os/Bundle;

    .line 377
    .line 378
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 379
    .line 380
    .line 381
    check-cast v9, Lׅ/wj;

    .line 382
    .line 383
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->К(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    if-eqz v0, :cond_13

    .line 388
    .line 389
    iget-object v2, v0, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 390
    .line 391
    iget-object v4, v9, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 392
    .line 393
    invoke-virtual {v0, v4}, Lcom/google/android/gms/cast/CastDevice;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    if-nez v4, :cond_13

    .line 398
    .line 399
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    if-nez v4, :cond_f

    .line 404
    .line 405
    iget-object v4, v9, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 406
    .line 407
    if-eqz v4, :cond_e

    .line 408
    .line 409
    iget-object v4, v4, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 410
    .line 411
    invoke-static {v4, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    if-nez v2, :cond_f

    .line 416
    .line 417
    :cond_e
    const/4 v2, 0x1

    .line 418
    goto :goto_3

    .line 419
    :cond_f
    const/4 v2, 0x0

    .line 420
    :goto_3
    iput-object v0, v9, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 421
    .line 422
    sget-object v4, Lׅ/wj;->Н:Lׅ/sn0;

    .line 423
    .line 424
    if-eq v11, v2, :cond_10

    .line 425
    .line 426
    const-string v5, "unchanged"

    .line 427
    .line 428
    goto :goto_4

    .line 429
    :cond_10
    const-string v5, "changed"

    .line 430
    .line 431
    :goto_4
    new-array v6, v10, [Ljava/lang/Object;

    .line 432
    .line 433
    aput-object v0, v6, v12

    .line 434
    .line 435
    aput-object v5, v6, v11

    .line 436
    .line 437
    const-string v0, "update to device (%s) with name %s"

    .line 438
    .line 439
    invoke-virtual {v4, v0, v6}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    if-eqz v2, :cond_13

    .line 443
    .line 444
    iget-object v0, v9, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 445
    .line 446
    if-eqz v0, :cond_13

    .line 447
    .line 448
    iget-object v2, v9, Lׅ/wj;->x:Lׅ/wt2;

    .line 449
    .line 450
    if-eqz v2, :cond_11

    .line 451
    .line 452
    sget-object v4, Lׅ/wt2;->o:Lׅ/sn0;

    .line 453
    .line 454
    new-array v5, v11, [Ljava/lang/Object;

    .line 455
    .line 456
    aput-object v0, v5, v12

    .line 457
    .line 458
    iget-object v6, v4, Lׅ/sn0;->В:Ljava/lang/String;

    .line 459
    .line 460
    const-string v7, "update Cast device to %s"

    .line 461
    .line 462
    invoke-virtual {v4, v7, v5}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v4

    .line 466
    invoke-static {v6, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 467
    .line 468
    .line 469
    iput-object v0, v2, Lׅ/wt2;->Р:Lcom/google/android/gms/cast/CastDevice;

    .line 470
    .line 471
    invoke-virtual {v2}, Lׅ/wt2;->А()V

    .line 472
    .line 473
    .line 474
    :cond_11
    iget-object v0, v9, Lׅ/wj;->A:Ljava/util/HashSet;

    .line 475
    .line 476
    new-instance v2, Ljava/util/HashSet;

    .line 477
    .line 478
    invoke-direct {v2, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 486
    .line 487
    .line 488
    move-result v2

    .line 489
    if-eqz v2, :cond_12

    .line 490
    .line 491
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    check-cast v2, Lׅ/sj;

    .line 496
    .line 497
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 498
    .line 499
    .line 500
    goto :goto_5

    .line 501
    :cond_12
    iget-object v0, v9, Lׅ/wj;->K:Lׅ/gt2;

    .line 502
    .line 503
    if-eqz v0, :cond_13

    .line 504
    .line 505
    iget-object v0, v0, Lׅ/gt2;->B:Lׅ/dn;

    .line 506
    .line 507
    invoke-virtual {v0}, Lׅ/dn;->y()Lׅ/tw2;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    iget v2, v0, Lׅ/tw2;->о:I

    .line 512
    .line 513
    add-int/2addr v2, v11

    .line 514
    iput v2, v0, Lׅ/tw2;->о:I

    .line 515
    .line 516
    :cond_13
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 517
    .line 518
    .line 519
    goto/16 :goto_9

    .line 520
    .line 521
    :pswitch_4
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 522
    .line 523
    invoke-static {v2, v0}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    check-cast v0, Landroid/os/Bundle;

    .line 528
    .line 529
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 530
    .line 531
    .line 532
    check-cast v9, Lׅ/wj;

    .line 533
    .line 534
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->К(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    iput-object v0, v9, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 539
    .line 540
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 541
    .line 542
    .line 543
    goto/16 :goto_9

    .line 544
    .line 545
    :pswitch_5
    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 546
    .line 547
    invoke-static {v2, v0}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    check-cast v0, Landroid/os/Bundle;

    .line 552
    .line 553
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 554
    .line 555
    .line 556
    check-cast v9, Lׅ/wj;

    .line 557
    .line 558
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->К(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    iput-object v0, v9, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 563
    .line 564
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 565
    .line 566
    .line 567
    goto/16 :goto_9

    .line 568
    .line 569
    :pswitch_6
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 570
    .line 571
    .line 572
    invoke-virtual {v3, v8}, Landroid/os/Parcel;->writeInt(I)V

    .line 573
    .line 574
    .line 575
    goto/16 :goto_9

    .line 576
    .line 577
    :pswitch_7
    check-cast v9, Lׅ/wj;

    .line 578
    .line 579
    invoke-static {}, Lׅ/uh;->у()V

    .line 580
    .line 581
    .line 582
    iget-object v0, v9, Lׅ/wj;->у:Lׅ/hd1;

    .line 583
    .line 584
    if-nez v0, :cond_14

    .line 585
    .line 586
    const-wide/16 v4, 0x0

    .line 587
    .line 588
    goto :goto_6

    .line 589
    :cond_14
    invoke-virtual {v0}, Lׅ/hd1;->X()J

    .line 590
    .line 591
    .line 592
    move-result-wide v4

    .line 593
    iget-object v0, v9, Lׅ/wj;->у:Lׅ/hd1;

    .line 594
    .line 595
    invoke-virtual {v0}, Lׅ/hd1;->B()J

    .line 596
    .line 597
    .line 598
    move-result-wide v6

    .line 599
    sub-long/2addr v4, v6

    .line 600
    :goto_6
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v3, v4, v5}, Landroid/os/Parcel;->writeLong(J)V

    .line 604
    .line 605
    .line 606
    goto/16 :goto_9

    .line 607
    .line 608
    :pswitch_8
    sget v0, Lׅ/jj2;->В:I

    .line 609
    .line 610
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 611
    .line 612
    .line 613
    move-result v0

    .line 614
    if-eqz v0, :cond_15

    .line 615
    .line 616
    const/4 v0, 0x1

    .line 617
    goto :goto_7

    .line 618
    :cond_15
    const/4 v0, 0x0

    .line 619
    :goto_7
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 620
    .line 621
    .line 622
    check-cast v9, Lׅ/wj;

    .line 623
    .line 624
    iget-object v2, v9, Lׅ/wj;->х:Lׅ/dg2;

    .line 625
    .line 626
    if-eqz v2, :cond_16

    .line 627
    .line 628
    :try_start_0
    check-cast v2, Lׅ/vf2;

    .line 629
    .line 630
    invoke-virtual {v2}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 631
    .line 632
    .line 633
    move-result-object v4

    .line 634
    invoke-virtual {v4, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v4, v12}, Landroid/os/Parcel;->writeInt(I)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v2, v5, v4}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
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
    sget-object v2, Lׅ/wj;->Н:Lׅ/sn0;

    .line 646
    .line 647
    const-class v4, Lׅ/dg2;

    .line 648
    .line 649
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    new-array v5, v10, [Ljava/lang/Object;

    .line 654
    .line 655
    const-string v6, "disconnectFromDevice"

    .line 656
    .line 657
    aput-object v6, v5, v12

    .line 658
    .line 659
    aput-object v4, v5, v11

    .line 660
    .line 661
    const-string v4, "Unable to call %s on %s."

    .line 662
    .line 663
    invoke-virtual {v2, v0, v4, v5}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 664
    .line 665
    .line 666
    :goto_8
    invoke-virtual {v9, v12}, Lׅ/mp1;->B(I)V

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
    invoke-static {v2, v0}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    check-cast v0, Landroid/os/Bundle;

    .line 680
    .line 681
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 682
    .line 683
    .line 684
    check-cast v9, Lׅ/wj;

    .line 685
    .line 686
    invoke-virtual {v9, v0}, Lׅ/wj;->y(Landroid/os/Bundle;)V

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
    invoke-static {v2, v0}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    check-cast v0, Landroid/os/Bundle;

    .line 700
    .line 701
    invoke-static {v2}, Lׅ/jj2;->B(Landroid/os/Parcel;)V

    .line 702
    .line 703
    .line 704
    check-cast v9, Lׅ/wj;

    .line 705
    .line 706
    invoke-virtual {v9, v0}, Lׅ/wj;->y(Landroid/os/Bundle;)V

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
    new-instance v0, Lׅ/kz0;

    .line 714
    .line 715
    invoke-direct {v0, v9}, Lׅ/kz0;-><init>(Ljava/lang/Object;)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v3}, Landroid/os/Parcel;->writeNoException()V

    .line 719
    .line 720
    .line 721
    invoke-static {v3, v0}, Lׅ/jj2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 722
    .line 723
    .line 724
    :goto_9
    return v11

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
