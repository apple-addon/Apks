.class public final Lׅ/xc2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/xc2;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/xc2;->В:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-ge v4, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    int-to-char v5, v4

    .line 26
    const/4 v6, 0x1

    .line 27
    if-eq v5, v6, :cond_0

    .line 28
    .line 29
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object v3, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 34
    .line 35
    invoke-static {v1, v4, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lcom/google/android/gms/common/api/Status;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, Lcom/google/android/gms/internal/location/zzaa;

    .line 46
    .line 47
    invoke-direct {v1, v3}, Lcom/google/android/gms/internal/location/zzaa;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :pswitch_0
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    const/4 v3, 0x0

    .line 56
    const-wide/16 v4, 0x0

    .line 57
    .line 58
    move-object v7, v3

    .line 59
    move-object v8, v7

    .line 60
    move-object v11, v8

    .line 61
    move-object v12, v11

    .line 62
    move-object v13, v12

    .line 63
    move-object v14, v13

    .line 64
    move-object v15, v14

    .line 65
    move-object/from16 v16, v15

    .line 66
    .line 67
    move-object/from16 v19, v16

    .line 68
    .line 69
    move-object/from16 v20, v19

    .line 70
    .line 71
    move-wide v9, v4

    .line 72
    move-wide/from16 v17, v9

    .line 73
    .line 74
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-ge v3, v2, :cond_2

    .line 79
    .line 80
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    int-to-char v4, v3

    .line 85
    packed-switch v4, :pswitch_data_1

    .line 86
    .line 87
    .line 88
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_1
    sget-object v4, Lcom/google/android/gms/cast/VastAdsRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 93
    .line 94
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Lcom/google/android/gms/cast/VastAdsRequest;

    .line 99
    .line 100
    move-object/from16 v20, v3

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :pswitch_2
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    move-object/from16 v19, v3

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :pswitch_3
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 111
    .line 112
    .line 113
    move-result-wide v3

    .line 114
    move-wide/from16 v17, v3

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_4
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    move-object/from16 v16, v3

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :pswitch_5
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    move-object v15, v3

    .line 129
    goto :goto_1

    .line 130
    :pswitch_6
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    move-object v14, v3

    .line 135
    goto :goto_1

    .line 136
    :pswitch_7
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    move-object v13, v3

    .line 141
    goto :goto_1

    .line 142
    :pswitch_8
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    move-object v12, v3

    .line 147
    goto :goto_1

    .line 148
    :pswitch_9
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    move-object v11, v3

    .line 153
    goto :goto_1

    .line 154
    :pswitch_a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 155
    .line 156
    .line 157
    move-result-wide v3

    .line 158
    move-wide v9, v3

    .line 159
    goto :goto_1

    .line 160
    :pswitch_b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    move-object v8, v3

    .line 165
    goto :goto_1

    .line 166
    :pswitch_c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    move-object v7, v3

    .line 171
    goto :goto_1

    .line 172
    :cond_2
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 173
    .line 174
    .line 175
    new-instance v6, Lcom/google/android/gms/cast/AdBreakClipInfo;

    .line 176
    .line 177
    invoke-direct/range {v6 .. v20}, Lcom/google/android/gms/cast/AdBreakClipInfo;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/google/android/gms/cast/VastAdsRequest;)V

    .line 178
    .line 179
    .line 180
    return-object v6

    .line 181
    :pswitch_d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    const/4 v3, 0x0

    .line 186
    const/4 v4, 0x0

    .line 187
    const-wide/16 v5, 0x0

    .line 188
    .line 189
    const/4 v7, 0x0

    .line 190
    move-object v13, v4

    .line 191
    move-object v15, v13

    .line 192
    move-object/from16 v16, v15

    .line 193
    .line 194
    move-object/from16 v20, v16

    .line 195
    .line 196
    move-object/from16 v21, v20

    .line 197
    .line 198
    move-object/from16 v25, v21

    .line 199
    .line 200
    move-wide v10, v5

    .line 201
    move-wide/from16 v17, v10

    .line 202
    .line 203
    move-wide/from16 v23, v17

    .line 204
    .line 205
    const/4 v9, 0x0

    .line 206
    const/4 v12, 0x0

    .line 207
    const/4 v14, 0x0

    .line 208
    const/16 v19, 0x0

    .line 209
    .line 210
    const/16 v22, 0x0

    .line 211
    .line 212
    const/16 v26, 0x0

    .line 213
    .line 214
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-ge v3, v2, :cond_3

    .line 219
    .line 220
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    int-to-char v4, v3

    .line 225
    packed-switch v4, :pswitch_data_2

    .line 226
    .line 227
    .line 228
    :pswitch_e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 229
    .line 230
    .line 231
    goto :goto_2

    .line 232
    :pswitch_f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    move/from16 v26, v3

    .line 237
    .line 238
    goto :goto_2

    .line 239
    :pswitch_10
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    move-object/from16 v25, v3

    .line 244
    .line 245
    goto :goto_2

    .line 246
    :pswitch_11
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 247
    .line 248
    .line 249
    move-result-wide v3

    .line 250
    move-wide/from16 v23, v3

    .line 251
    .line 252
    goto :goto_2

    .line 253
    :pswitch_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    move/from16 v22, v3

    .line 258
    .line 259
    goto :goto_2

    .line 260
    :pswitch_13
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    move/from16 v19, v3

    .line 265
    .line 266
    goto :goto_2

    .line 267
    :pswitch_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    move-object/from16 v21, v3

    .line 272
    .line 273
    goto :goto_2

    .line 274
    :pswitch_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    move-object/from16 v16, v3

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :pswitch_16
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 282
    .line 283
    .line 284
    move-result v3

    .line 285
    move v12, v3

    .line 286
    goto :goto_2

    .line 287
    :pswitch_17
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    move-object/from16 v20, v3

    .line 292
    .line 293
    goto :goto_2

    .line 294
    :pswitch_18
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 295
    .line 296
    .line 297
    move-result-wide v3

    .line 298
    move-wide/from16 v17, v3

    .line 299
    .line 300
    goto :goto_2

    .line 301
    :pswitch_19
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    move-object v15, v3

    .line 306
    goto :goto_2

    .line 307
    :pswitch_1a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 308
    .line 309
    .line 310
    move-result v3

    .line 311
    move v14, v3

    .line 312
    goto :goto_2

    .line 313
    :pswitch_1b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    move-object v13, v3

    .line 318
    goto :goto_2

    .line 319
    :pswitch_1c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 320
    .line 321
    .line 322
    move-result-wide v3

    .line 323
    move-wide v10, v3

    .line 324
    goto :goto_2

    .line 325
    :pswitch_1d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    move v9, v3

    .line 330
    goto :goto_2

    .line 331
    :cond_3
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 332
    .line 333
    .line 334
    new-instance v8, Lcom/google/android/gms/common/stats/WakeLockEvent;

    .line 335
    .line 336
    invoke-direct/range {v8 .. v26}, Lcom/google/android/gms/common/stats/WakeLockEvent;-><init>(IJILjava/lang/String;ILjava/util/ArrayList;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;FJLjava/lang/String;Z)V

    .line 337
    .line 338
    .line 339
    return-object v8

    .line 340
    :pswitch_1e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    const/4 v3, 0x0

    .line 345
    const/4 v4, 0x0

    .line 346
    move-object v4, v3

    .line 347
    const/4 v5, 0x0

    .line 348
    const/4 v6, 0x0

    .line 349
    :goto_3
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 350
    .line 351
    .line 352
    move-result v7

    .line 353
    if-ge v7, v2, :cond_8

    .line 354
    .line 355
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 356
    .line 357
    .line 358
    move-result v7

    .line 359
    int-to-char v8, v7

    .line 360
    const/4 v9, 0x1

    .line 361
    if-eq v8, v9, :cond_7

    .line 362
    .line 363
    const/4 v9, 0x2

    .line 364
    if-eq v8, v9, :cond_6

    .line 365
    .line 366
    const/4 v9, 0x3

    .line 367
    if-eq v8, v9, :cond_5

    .line 368
    .line 369
    const/4 v9, 0x4

    .line 370
    if-eq v8, v9, :cond_4

    .line 371
    .line 372
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 373
    .line 374
    .line 375
    goto :goto_3

    .line 376
    :cond_4
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    goto :goto_3

    .line 381
    :cond_5
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 382
    .line 383
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    check-cast v3, Landroid/app/PendingIntent;

    .line 388
    .line 389
    goto :goto_3

    .line 390
    :cond_6
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 391
    .line 392
    .line 393
    move-result v6

    .line 394
    goto :goto_3

    .line 395
    :cond_7
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 396
    .line 397
    .line 398
    move-result v5

    .line 399
    goto :goto_3

    .line 400
    :cond_8
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 401
    .line 402
    .line 403
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 404
    .line 405
    invoke-direct {v1, v5, v6, v3, v4}, Lcom/google/android/gms/common/ConnectionResult;-><init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    return-object v1

    .line 409
    :pswitch_1f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    const/4 v3, 0x0

    .line 414
    const/4 v4, 0x0

    .line 415
    move-object v6, v4

    .line 416
    move-object v7, v6

    .line 417
    move-object v8, v7

    .line 418
    move-object v9, v8

    .line 419
    const/4 v10, 0x0

    .line 420
    const/4 v11, 0x0

    .line 421
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 422
    .line 423
    .line 424
    move-result v3

    .line 425
    if-ge v3, v2, :cond_9

    .line 426
    .line 427
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 428
    .line 429
    .line 430
    move-result v3

    .line 431
    int-to-char v4, v3

    .line 432
    packed-switch v4, :pswitch_data_3

    .line 433
    .line 434
    .line 435
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 436
    .line 437
    .line 438
    goto :goto_4

    .line 439
    :pswitch_20
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 440
    .line 441
    .line 442
    move-result v11

    .line 443
    goto :goto_4

    .line 444
    :pswitch_21
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 445
    .line 446
    .line 447
    move-result v10

    .line 448
    goto :goto_4

    .line 449
    :pswitch_22
    sget-object v4, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 450
    .line 451
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    move-object v9, v3

    .line 456
    check-cast v9, Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 457
    .line 458
    goto :goto_4

    .line 459
    :pswitch_23
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 460
    .line 461
    .line 462
    move-result-object v8

    .line 463
    goto :goto_4

    .line 464
    :pswitch_24
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v7

    .line 468
    goto :goto_4

    .line 469
    :pswitch_25
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v6

    .line 473
    goto :goto_4

    .line 474
    :cond_9
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 475
    .line 476
    .line 477
    new-instance v5, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 478
    .line 479
    invoke-direct/range {v5 .. v11}, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;Lcom/google/android/gms/cast/framework/media/NotificationOptions;ZZ)V

    .line 480
    .line 481
    .line 482
    return-object v5

    .line 483
    :pswitch_26
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 484
    .line 485
    .line 486
    move-result v2

    .line 487
    const/4 v3, 0x0

    .line 488
    const/4 v4, 0x0

    .line 489
    move-object v5, v4

    .line 490
    move-object v6, v5

    .line 491
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 492
    .line 493
    .line 494
    move-result v7

    .line 495
    if-ge v7, v2, :cond_e

    .line 496
    .line 497
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 498
    .line 499
    .line 500
    move-result v7

    .line 501
    int-to-char v8, v7

    .line 502
    const/4 v9, 0x1

    .line 503
    if-eq v8, v9, :cond_d

    .line 504
    .line 505
    const/4 v9, 0x2

    .line 506
    if-eq v8, v9, :cond_c

    .line 507
    .line 508
    const/4 v9, 0x3

    .line 509
    if-eq v8, v9, :cond_b

    .line 510
    .line 511
    const/4 v9, 0x4

    .line 512
    if-eq v8, v9, :cond_a

    .line 513
    .line 514
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 515
    .line 516
    .line 517
    goto :goto_5

    .line 518
    :cond_a
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v6

    .line 522
    goto :goto_5

    .line 523
    :cond_b
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v5

    .line 527
    goto :goto_5

    .line 528
    :cond_c
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v4

    .line 532
    goto :goto_5

    .line 533
    :cond_d
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    goto :goto_5

    .line 538
    :cond_e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 539
    .line 540
    .line 541
    new-instance v1, Lcom/google/android/gms/location/places/PlaceReport;

    .line 542
    .line 543
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/location/places/PlaceReport;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    return-object v1

    .line 547
    :pswitch_27
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    const/4 v3, 0x0

    .line 552
    const/4 v4, 0x0

    .line 553
    const/4 v5, 0x0

    .line 554
    const/4 v6, 0x0

    .line 555
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 556
    .line 557
    .line 558
    move-result v7

    .line 559
    if-ge v7, v2, :cond_13

    .line 560
    .line 561
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 562
    .line 563
    .line 564
    move-result v7

    .line 565
    int-to-char v8, v7

    .line 566
    const/4 v9, 0x1

    .line 567
    if-eq v8, v9, :cond_12

    .line 568
    .line 569
    const/4 v9, 0x2

    .line 570
    if-eq v8, v9, :cond_11

    .line 571
    .line 572
    const/4 v9, 0x3

    .line 573
    if-eq v8, v9, :cond_10

    .line 574
    .line 575
    const/4 v9, 0x4

    .line 576
    if-eq v8, v9, :cond_f

    .line 577
    .line 578
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 579
    .line 580
    .line 581
    goto :goto_6

    .line 582
    :cond_f
    sget-object v3, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 583
    .line 584
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v3

    .line 588
    check-cast v3, [Lcom/google/android/gms/common/api/Scope;

    .line 589
    .line 590
    goto :goto_6

    .line 591
    :cond_10
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 592
    .line 593
    .line 594
    move-result v6

    .line 595
    goto :goto_6

    .line 596
    :cond_11
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 597
    .line 598
    .line 599
    move-result v5

    .line 600
    goto :goto_6

    .line 601
    :cond_12
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 602
    .line 603
    .line 604
    move-result v4

    .line 605
    goto :goto_6

    .line 606
    :cond_13
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 607
    .line 608
    .line 609
    new-instance v1, Lcom/google/android/gms/common/internal/zax;

    .line 610
    .line 611
    invoke-direct {v1, v4, v5, v6, v3}, Lcom/google/android/gms/common/internal/zax;-><init>(III[Lcom/google/android/gms/common/api/Scope;)V

    .line 612
    .line 613
    .line 614
    return-object v1

    .line 615
    :pswitch_28
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 616
    .line 617
    .line 618
    move-result v2

    .line 619
    const/4 v3, 0x0

    .line 620
    const/4 v4, 0x0

    .line 621
    move-object v7, v4

    .line 622
    move-object v8, v7

    .line 623
    const/4 v6, 0x0

    .line 624
    const/4 v9, 0x0

    .line 625
    const/4 v10, 0x0

    .line 626
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 627
    .line 628
    .line 629
    move-result v3

    .line 630
    if-ge v3, v2, :cond_19

    .line 631
    .line 632
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 633
    .line 634
    .line 635
    move-result v3

    .line 636
    int-to-char v4, v3

    .line 637
    const/4 v5, 0x1

    .line 638
    if-eq v4, v5, :cond_18

    .line 639
    .line 640
    const/4 v5, 0x2

    .line 641
    if-eq v4, v5, :cond_17

    .line 642
    .line 643
    const/4 v5, 0x3

    .line 644
    if-eq v4, v5, :cond_16

    .line 645
    .line 646
    const/4 v5, 0x4

    .line 647
    if-eq v4, v5, :cond_15

    .line 648
    .line 649
    const/4 v5, 0x5

    .line 650
    if-eq v4, v5, :cond_14

    .line 651
    .line 652
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 653
    .line 654
    .line 655
    goto :goto_7

    .line 656
    :cond_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 657
    .line 658
    .line 659
    move-result v10

    .line 660
    goto :goto_7

    .line 661
    :cond_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 662
    .line 663
    .line 664
    move-result v9

    .line 665
    goto :goto_7

    .line 666
    :cond_16
    sget-object v4, Lcom/google/android/gms/common/ConnectionResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 667
    .line 668
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 669
    .line 670
    .line 671
    move-result-object v3

    .line 672
    move-object v8, v3

    .line 673
    check-cast v8, Lcom/google/android/gms/common/ConnectionResult;

    .line 674
    .line 675
    goto :goto_7

    .line 676
    :cond_17
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 677
    .line 678
    .line 679
    move-result-object v7

    .line 680
    goto :goto_7

    .line 681
    :cond_18
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 682
    .line 683
    .line 684
    move-result v6

    .line 685
    goto :goto_7

    .line 686
    :cond_19
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 687
    .line 688
    .line 689
    new-instance v5, Lcom/google/android/gms/common/internal/zav;

    .line 690
    .line 691
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/common/internal/zav;-><init>(ILandroid/os/IBinder;Lcom/google/android/gms/common/ConnectionResult;ZZ)V

    .line 692
    .line 693
    .line 694
    return-object v5

    .line 695
    :pswitch_29
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 696
    .line 697
    .line 698
    move-result v2

    .line 699
    const/4 v3, 0x0

    .line 700
    const/4 v4, 0x0

    .line 701
    move-object v4, v3

    .line 702
    const/4 v5, 0x0

    .line 703
    const/4 v6, 0x0

    .line 704
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 705
    .line 706
    .line 707
    move-result v7

    .line 708
    if-ge v7, v2, :cond_1e

    .line 709
    .line 710
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 711
    .line 712
    .line 713
    move-result v7

    .line 714
    int-to-char v8, v7

    .line 715
    const/4 v9, 0x1

    .line 716
    if-eq v8, v9, :cond_1d

    .line 717
    .line 718
    const/4 v9, 0x2

    .line 719
    if-eq v8, v9, :cond_1c

    .line 720
    .line 721
    const/4 v9, 0x3

    .line 722
    if-eq v8, v9, :cond_1b

    .line 723
    .line 724
    const/4 v9, 0x4

    .line 725
    if-eq v8, v9, :cond_1a

    .line 726
    .line 727
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 728
    .line 729
    .line 730
    goto :goto_8

    .line 731
    :cond_1a
    sget-object v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 732
    .line 733
    invoke-static {v1, v7, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 734
    .line 735
    .line 736
    move-result-object v4

    .line 737
    check-cast v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 738
    .line 739
    goto :goto_8

    .line 740
    :cond_1b
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 741
    .line 742
    .line 743
    move-result v6

    .line 744
    goto :goto_8

    .line 745
    :cond_1c
    sget-object v3, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 746
    .line 747
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 748
    .line 749
    .line 750
    move-result-object v3

    .line 751
    check-cast v3, Landroid/accounts/Account;

    .line 752
    .line 753
    goto :goto_8

    .line 754
    :cond_1d
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    goto :goto_8

    .line 759
    :cond_1e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 760
    .line 761
    .line 762
    new-instance v1, Lcom/google/android/gms/common/internal/zat;

    .line 763
    .line 764
    invoke-direct {v1, v5, v3, v6, v4}, Lcom/google/android/gms/common/internal/zat;-><init>(ILandroid/accounts/Account;ILcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V

    .line 765
    .line 766
    .line 767
    return-object v1

    .line 768
    :pswitch_2a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 769
    .line 770
    .line 771
    move-result v2

    .line 772
    const/4 v3, 0x0

    .line 773
    const/4 v4, 0x0

    .line 774
    move-object v5, v3

    .line 775
    move-object v6, v5

    .line 776
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 777
    .line 778
    .line 779
    move-result v7

    .line 780
    if-ge v7, v2, :cond_23

    .line 781
    .line 782
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 783
    .line 784
    .line 785
    move-result v7

    .line 786
    int-to-char v8, v7

    .line 787
    const/4 v9, 0x1

    .line 788
    if-eq v8, v9, :cond_22

    .line 789
    .line 790
    const/4 v9, 0x2

    .line 791
    if-eq v8, v9, :cond_20

    .line 792
    .line 793
    const/4 v9, 0x3

    .line 794
    if-eq v8, v9, :cond_1f

    .line 795
    .line 796
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 797
    .line 798
    .line 799
    goto :goto_9

    .line 800
    :cond_1f
    sget-object v6, Lcom/google/android/gms/common/server/response/zan;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 801
    .line 802
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 803
    .line 804
    .line 805
    move-result-object v6

    .line 806
    check-cast v6, Lcom/google/android/gms/common/server/response/zan;

    .line 807
    .line 808
    goto :goto_9

    .line 809
    :cond_20
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 810
    .line 811
    .line 812
    move-result v5

    .line 813
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 814
    .line 815
    .line 816
    move-result v7

    .line 817
    if-nez v5, :cond_21

    .line 818
    .line 819
    move-object v5, v3

    .line 820
    goto :goto_9

    .line 821
    :cond_21
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 822
    .line 823
    .line 824
    move-result-object v8

    .line 825
    invoke-virtual {v8, v1, v7, v5}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    .line 826
    .line 827
    .line 828
    add-int/2addr v7, v5

    .line 829
    invoke-virtual {v1, v7}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 830
    .line 831
    .line 832
    move-object v5, v8

    .line 833
    goto :goto_9

    .line 834
    :cond_22
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 835
    .line 836
    .line 837
    move-result v4

    .line 838
    goto :goto_9

    .line 839
    :cond_23
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 840
    .line 841
    .line 842
    new-instance v1, Lcom/google/android/gms/common/server/response/SafeParcelResponse;

    .line 843
    .line 844
    invoke-direct {v1, v4, v5, v6}, Lcom/google/android/gms/common/server/response/SafeParcelResponse;-><init>(ILandroid/os/Parcel;Lcom/google/android/gms/common/server/response/zan;)V

    .line 845
    .line 846
    .line 847
    return-object v1

    .line 848
    :pswitch_2b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 849
    .line 850
    .line 851
    move-result v2

    .line 852
    const/4 v3, 0x0

    .line 853
    const/4 v4, 0x0

    .line 854
    move-object v4, v3

    .line 855
    const/4 v5, 0x0

    .line 856
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 857
    .line 858
    .line 859
    move-result v6

    .line 860
    if-ge v6, v2, :cond_27

    .line 861
    .line 862
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 863
    .line 864
    .line 865
    move-result v6

    .line 866
    int-to-char v7, v6

    .line 867
    const/4 v8, 0x1

    .line 868
    if-eq v7, v8, :cond_26

    .line 869
    .line 870
    const/4 v8, 0x2

    .line 871
    if-eq v7, v8, :cond_25

    .line 872
    .line 873
    const/4 v8, 0x3

    .line 874
    if-eq v7, v8, :cond_24

    .line 875
    .line 876
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 877
    .line 878
    .line 879
    goto :goto_a

    .line 880
    :cond_24
    sget-object v4, Lcom/google/android/gms/common/server/response/zam;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 881
    .line 882
    invoke-static {v1, v6, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 883
    .line 884
    .line 885
    move-result-object v4

    .line 886
    goto :goto_a

    .line 887
    :cond_25
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object v3

    .line 891
    goto :goto_a

    .line 892
    :cond_26
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 893
    .line 894
    .line 895
    move-result v5

    .line 896
    goto :goto_a

    .line 897
    :cond_27
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 898
    .line 899
    .line 900
    new-instance v1, Lcom/google/android/gms/common/server/response/zal;

    .line 901
    .line 902
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/common/server/response/zal;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 903
    .line 904
    .line 905
    return-object v1

    .line 906
    :pswitch_2c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 907
    .line 908
    .line 909
    move-result v2

    .line 910
    const/4 v3, 0x0

    .line 911
    const/4 v4, 0x0

    .line 912
    move-object v4, v3

    .line 913
    const/4 v5, 0x0

    .line 914
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 915
    .line 916
    .line 917
    move-result v6

    .line 918
    if-ge v6, v2, :cond_2b

    .line 919
    .line 920
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 921
    .line 922
    .line 923
    move-result v6

    .line 924
    int-to-char v7, v6

    .line 925
    const/4 v8, 0x1

    .line 926
    if-eq v7, v8, :cond_2a

    .line 927
    .line 928
    const/4 v8, 0x2

    .line 929
    if-eq v7, v8, :cond_29

    .line 930
    .line 931
    const/4 v8, 0x3

    .line 932
    if-eq v7, v8, :cond_28

    .line 933
    .line 934
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 935
    .line 936
    .line 937
    goto :goto_b

    .line 938
    :cond_28
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v4

    .line 942
    goto :goto_b

    .line 943
    :cond_29
    sget-object v3, Lcom/google/android/gms/common/server/response/zal;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 944
    .line 945
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 946
    .line 947
    .line 948
    move-result-object v3

    .line 949
    goto :goto_b

    .line 950
    :cond_2a
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 951
    .line 952
    .line 953
    move-result v5

    .line 954
    goto :goto_b

    .line 955
    :cond_2b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 956
    .line 957
    .line 958
    new-instance v1, Lcom/google/android/gms/common/server/response/zan;

    .line 959
    .line 960
    invoke-direct {v1, v5, v4, v3}, Lcom/google/android/gms/common/server/response/zan;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 961
    .line 962
    .line 963
    return-object v1

    .line 964
    :pswitch_2d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 965
    .line 966
    .line 967
    move-result v2

    .line 968
    const/4 v3, -0x1

    .line 969
    const/4 v4, 0x0

    .line 970
    const/4 v5, 0x0

    .line 971
    const-wide/16 v6, 0x0

    .line 972
    .line 973
    move-object/from16 v16, v5

    .line 974
    .line 975
    move-object/from16 v17, v16

    .line 976
    .line 977
    move-wide v12, v6

    .line 978
    move-wide v14, v12

    .line 979
    const/4 v9, 0x0

    .line 980
    const/4 v10, 0x0

    .line 981
    const/4 v11, 0x0

    .line 982
    const/16 v18, 0x0

    .line 983
    .line 984
    const/16 v19, -0x1

    .line 985
    .line 986
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 987
    .line 988
    .line 989
    move-result v3

    .line 990
    if-ge v3, v2, :cond_2c

    .line 991
    .line 992
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 993
    .line 994
    .line 995
    move-result v3

    .line 996
    int-to-char v4, v3

    .line 997
    packed-switch v4, :pswitch_data_4

    .line 998
    .line 999
    .line 1000
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1001
    .line 1002
    .line 1003
    goto :goto_c

    .line 1004
    :pswitch_2e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1005
    .line 1006
    .line 1007
    move-result v3

    .line 1008
    move/from16 v19, v3

    .line 1009
    .line 1010
    goto :goto_c

    .line 1011
    :pswitch_2f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1012
    .line 1013
    .line 1014
    move-result v3

    .line 1015
    move/from16 v18, v3

    .line 1016
    .line 1017
    goto :goto_c

    .line 1018
    :pswitch_30
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v3

    .line 1022
    move-object/from16 v17, v3

    .line 1023
    .line 1024
    goto :goto_c

    .line 1025
    :pswitch_31
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v3

    .line 1029
    move-object/from16 v16, v3

    .line 1030
    .line 1031
    goto :goto_c

    .line 1032
    :pswitch_32
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1033
    .line 1034
    .line 1035
    move-result-wide v3

    .line 1036
    move-wide v14, v3

    .line 1037
    goto :goto_c

    .line 1038
    :pswitch_33
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1039
    .line 1040
    .line 1041
    move-result-wide v3

    .line 1042
    move-wide v12, v3

    .line 1043
    goto :goto_c

    .line 1044
    :pswitch_34
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1045
    .line 1046
    .line 1047
    move-result v3

    .line 1048
    move v11, v3

    .line 1049
    goto :goto_c

    .line 1050
    :pswitch_35
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1051
    .line 1052
    .line 1053
    move-result v3

    .line 1054
    move v10, v3

    .line 1055
    goto :goto_c

    .line 1056
    :pswitch_36
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1057
    .line 1058
    .line 1059
    move-result v3

    .line 1060
    move v9, v3

    .line 1061
    goto :goto_c

    .line 1062
    :cond_2c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1063
    .line 1064
    .line 1065
    new-instance v8, Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 1066
    .line 1067
    invoke-direct/range {v8 .. v19}, Lcom/google/android/gms/common/internal/MethodInvocation;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 1068
    .line 1069
    .line 1070
    return-object v8

    .line 1071
    :pswitch_37
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1072
    .line 1073
    .line 1074
    move-result v2

    .line 1075
    const/4 v3, 0x0

    .line 1076
    const/4 v4, 0x0

    .line 1077
    move-object v4, v3

    .line 1078
    const/4 v5, 0x0

    .line 1079
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1080
    .line 1081
    .line 1082
    move-result v6

    .line 1083
    if-ge v6, v2, :cond_30

    .line 1084
    .line 1085
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1086
    .line 1087
    .line 1088
    move-result v6

    .line 1089
    int-to-char v7, v6

    .line 1090
    const/4 v8, 0x1

    .line 1091
    if-eq v7, v8, :cond_2f

    .line 1092
    .line 1093
    const/4 v8, 0x2

    .line 1094
    if-eq v7, v8, :cond_2e

    .line 1095
    .line 1096
    const/4 v8, 0x3

    .line 1097
    if-eq v7, v8, :cond_2d

    .line 1098
    .line 1099
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1100
    .line 1101
    .line 1102
    goto :goto_d

    .line 1103
    :cond_2d
    sget-object v4, Lcom/google/android/gms/common/internal/zav;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1104
    .line 1105
    invoke-static {v1, v6, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v4

    .line 1109
    check-cast v4, Lcom/google/android/gms/common/internal/zav;

    .line 1110
    .line 1111
    goto :goto_d

    .line 1112
    :cond_2e
    sget-object v3, Lcom/google/android/gms/common/ConnectionResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1113
    .line 1114
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v3

    .line 1118
    check-cast v3, Lcom/google/android/gms/common/ConnectionResult;

    .line 1119
    .line 1120
    goto :goto_d

    .line 1121
    :cond_2f
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1122
    .line 1123
    .line 1124
    move-result v5

    .line 1125
    goto :goto_d

    .line 1126
    :cond_30
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1127
    .line 1128
    .line 1129
    new-instance v1, Lcom/google/android/gms/signin/internal/zak;

    .line 1130
    .line 1131
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/signin/internal/zak;-><init>(ILcom/google/android/gms/common/ConnectionResult;Lcom/google/android/gms/common/internal/zav;)V

    .line 1132
    .line 1133
    .line 1134
    return-object v1

    .line 1135
    :pswitch_38
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1136
    .line 1137
    .line 1138
    move-result v2

    .line 1139
    const/4 v3, 0x0

    .line 1140
    const/4 v4, 0x0

    .line 1141
    move-object v4, v3

    .line 1142
    const/4 v5, 0x0

    .line 1143
    :goto_e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1144
    .line 1145
    .line 1146
    move-result v6

    .line 1147
    if-ge v6, v2, :cond_34

    .line 1148
    .line 1149
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1150
    .line 1151
    .line 1152
    move-result v6

    .line 1153
    int-to-char v7, v6

    .line 1154
    const/4 v8, 0x1

    .line 1155
    if-eq v7, v8, :cond_33

    .line 1156
    .line 1157
    const/4 v8, 0x2

    .line 1158
    if-eq v7, v8, :cond_32

    .line 1159
    .line 1160
    const/4 v8, 0x3

    .line 1161
    if-eq v7, v8, :cond_31

    .line 1162
    .line 1163
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1164
    .line 1165
    .line 1166
    goto :goto_e

    .line 1167
    :cond_31
    sget-object v4, Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;->CREATOR:Lׅ/vd2;

    .line 1168
    .line 1169
    invoke-static {v1, v6, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v4

    .line 1173
    check-cast v4, Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;

    .line 1174
    .line 1175
    goto :goto_e

    .line 1176
    :cond_32
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v3

    .line 1180
    goto :goto_e

    .line 1181
    :cond_33
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1182
    .line 1183
    .line 1184
    move-result v5

    .line 1185
    goto :goto_e

    .line 1186
    :cond_34
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1187
    .line 1188
    .line 1189
    new-instance v1, Lcom/google/android/gms/common/server/response/zam;

    .line 1190
    .line 1191
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/common/server/response/zam;-><init>(ILjava/lang/String;Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;)V

    .line 1192
    .line 1193
    .line 1194
    return-object v1

    .line 1195
    :pswitch_39
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1196
    .line 1197
    .line 1198
    move-result v2

    .line 1199
    const/4 v3, 0x0

    .line 1200
    const/4 v4, 0x0

    .line 1201
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1202
    .line 1203
    .line 1204
    move-result v5

    .line 1205
    if-ge v5, v2, :cond_37

    .line 1206
    .line 1207
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1208
    .line 1209
    .line 1210
    move-result v5

    .line 1211
    int-to-char v6, v5

    .line 1212
    const/4 v7, 0x1

    .line 1213
    if-eq v6, v7, :cond_36

    .line 1214
    .line 1215
    const/4 v7, 0x2

    .line 1216
    if-eq v6, v7, :cond_35

    .line 1217
    .line 1218
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1219
    .line 1220
    .line 1221
    goto :goto_f

    .line 1222
    :cond_35
    sget-object v3, Lcom/google/android/gms/common/internal/zat;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1223
    .line 1224
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v3

    .line 1228
    check-cast v3, Lcom/google/android/gms/common/internal/zat;

    .line 1229
    .line 1230
    goto :goto_f

    .line 1231
    :cond_36
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1232
    .line 1233
    .line 1234
    move-result v4

    .line 1235
    goto :goto_f

    .line 1236
    :cond_37
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1237
    .line 1238
    .line 1239
    new-instance v1, Lcom/google/android/gms/signin/internal/zai;

    .line 1240
    .line 1241
    invoke-direct {v1, v4, v3}, Lcom/google/android/gms/signin/internal/zai;-><init>(ILcom/google/android/gms/common/internal/zat;)V

    .line 1242
    .line 1243
    .line 1244
    return-object v1

    .line 1245
    :pswitch_3a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1246
    .line 1247
    .line 1248
    move-result v2

    .line 1249
    const/4 v3, 0x0

    .line 1250
    move-object v4, v3

    .line 1251
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1252
    .line 1253
    .line 1254
    move-result v5

    .line 1255
    if-ge v5, v2, :cond_3a

    .line 1256
    .line 1257
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1258
    .line 1259
    .line 1260
    move-result v5

    .line 1261
    int-to-char v6, v5

    .line 1262
    const/4 v7, 0x1

    .line 1263
    if-eq v6, v7, :cond_39

    .line 1264
    .line 1265
    const/4 v7, 0x2

    .line 1266
    if-eq v6, v7, :cond_38

    .line 1267
    .line 1268
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1269
    .line 1270
    .line 1271
    goto :goto_10

    .line 1272
    :cond_38
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v4

    .line 1276
    goto :goto_10

    .line 1277
    :cond_39
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v3

    .line 1281
    goto :goto_10

    .line 1282
    :cond_3a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1283
    .line 1284
    .line 1285
    new-instance v1, Lcom/google/android/gms/signin/internal/zag;

    .line 1286
    .line 1287
    invoke-direct {v1, v3, v4}, Lcom/google/android/gms/signin/internal/zag;-><init>(Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 1288
    .line 1289
    .line 1290
    return-object v1

    .line 1291
    :pswitch_3b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1292
    .line 1293
    .line 1294
    move-result v2

    .line 1295
    const/4 v3, 0x0

    .line 1296
    const/4 v4, 0x0

    .line 1297
    move-object v6, v4

    .line 1298
    const/4 v4, 0x0

    .line 1299
    const/4 v5, 0x0

    .line 1300
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1301
    .line 1302
    .line 1303
    move-result v7

    .line 1304
    if-ge v7, v2, :cond_3f

    .line 1305
    .line 1306
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1307
    .line 1308
    .line 1309
    move-result v7

    .line 1310
    int-to-char v8, v7

    .line 1311
    const/4 v9, 0x1

    .line 1312
    if-eq v8, v9, :cond_3e

    .line 1313
    .line 1314
    const/4 v9, 0x2

    .line 1315
    if-eq v8, v9, :cond_3d

    .line 1316
    .line 1317
    const/4 v9, 0x3

    .line 1318
    if-eq v8, v9, :cond_3c

    .line 1319
    .line 1320
    const/4 v9, 0x4

    .line 1321
    if-eq v8, v9, :cond_3b

    .line 1322
    .line 1323
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1324
    .line 1325
    .line 1326
    goto :goto_11

    .line 1327
    :cond_3b
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1328
    .line 1329
    .line 1330
    move-result v5

    .line 1331
    goto :goto_11

    .line 1332
    :cond_3c
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1333
    .line 1334
    .line 1335
    move-result v4

    .line 1336
    goto :goto_11

    .line 1337
    :cond_3d
    sget-object v6, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1338
    .line 1339
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v6

    .line 1343
    check-cast v6, Landroid/net/Uri;

    .line 1344
    .line 1345
    goto :goto_11

    .line 1346
    :cond_3e
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1347
    .line 1348
    .line 1349
    move-result v3

    .line 1350
    goto :goto_11

    .line 1351
    :cond_3f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1352
    .line 1353
    .line 1354
    new-instance v1, Lcom/google/android/gms/common/images/WebImage;

    .line 1355
    .line 1356
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/common/images/WebImage;-><init>(IIILandroid/net/Uri;)V

    .line 1357
    .line 1358
    .line 1359
    return-object v1

    .line 1360
    :pswitch_3c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1361
    .line 1362
    .line 1363
    move-result v2

    .line 1364
    const/4 v3, 0x0

    .line 1365
    const/4 v4, 0x0

    .line 1366
    move-object v5, v4

    .line 1367
    const/4 v4, 0x0

    .line 1368
    :goto_12
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1369
    .line 1370
    .line 1371
    move-result v6

    .line 1372
    if-ge v6, v2, :cond_43

    .line 1373
    .line 1374
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1375
    .line 1376
    .line 1377
    move-result v6

    .line 1378
    int-to-char v7, v6

    .line 1379
    const/4 v8, 0x1

    .line 1380
    if-eq v7, v8, :cond_42

    .line 1381
    .line 1382
    const/4 v8, 0x2

    .line 1383
    if-eq v7, v8, :cond_41

    .line 1384
    .line 1385
    const/4 v8, 0x3

    .line 1386
    if-eq v7, v8, :cond_40

    .line 1387
    .line 1388
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1389
    .line 1390
    .line 1391
    goto :goto_12

    .line 1392
    :cond_40
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1393
    .line 1394
    .line 1395
    move-result v4

    .line 1396
    goto :goto_12

    .line 1397
    :cond_41
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v5

    .line 1401
    goto :goto_12

    .line 1402
    :cond_42
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1403
    .line 1404
    .line 1405
    move-result v3

    .line 1406
    goto :goto_12

    .line 1407
    :cond_43
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1408
    .line 1409
    .line 1410
    new-instance v1, Lcom/google/android/gms/common/server/converter/zac;

    .line 1411
    .line 1412
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/common/server/converter/zac;-><init>(Ljava/lang/String;II)V

    .line 1413
    .line 1414
    .line 1415
    return-object v1

    .line 1416
    :pswitch_3d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1417
    .line 1418
    .line 1419
    move-result v2

    .line 1420
    const/4 v3, 0x0

    .line 1421
    const/4 v4, 0x0

    .line 1422
    move-object v7, v3

    .line 1423
    move-object v8, v7

    .line 1424
    move-object v12, v8

    .line 1425
    move-object v13, v12

    .line 1426
    move-object v15, v13

    .line 1427
    const/4 v6, 0x0

    .line 1428
    const/4 v9, 0x0

    .line 1429
    const/4 v10, 0x0

    .line 1430
    const/4 v11, 0x0

    .line 1431
    :goto_13
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1432
    .line 1433
    .line 1434
    move-result v5

    .line 1435
    if-ge v5, v2, :cond_44

    .line 1436
    .line 1437
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1438
    .line 1439
    .line 1440
    move-result v5

    .line 1441
    int-to-char v14, v5

    .line 1442
    packed-switch v14, :pswitch_data_5

    .line 1443
    .line 1444
    .line 1445
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1446
    .line 1447
    .line 1448
    goto :goto_13

    .line 1449
    :pswitch_3e
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1450
    .line 1451
    .line 1452
    move-result-object v15

    .line 1453
    goto :goto_13

    .line 1454
    :pswitch_3f
    sget-object v3, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1455
    .line 1456
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v3

    .line 1460
    goto :goto_13

    .line 1461
    :pswitch_40
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v13

    .line 1465
    goto :goto_13

    .line 1466
    :pswitch_41
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1467
    .line 1468
    .line 1469
    move-result-object v12

    .line 1470
    goto :goto_13

    .line 1471
    :pswitch_42
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1472
    .line 1473
    .line 1474
    move-result v11

    .line 1475
    goto :goto_13

    .line 1476
    :pswitch_43
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1477
    .line 1478
    .line 1479
    move-result v10

    .line 1480
    goto :goto_13

    .line 1481
    :pswitch_44
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1482
    .line 1483
    .line 1484
    move-result v9

    .line 1485
    goto :goto_13

    .line 1486
    :pswitch_45
    sget-object v8, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1487
    .line 1488
    invoke-static {v1, v5, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1489
    .line 1490
    .line 1491
    move-result-object v5

    .line 1492
    move-object v8, v5

    .line 1493
    check-cast v8, Landroid/accounts/Account;

    .line 1494
    .line 1495
    goto :goto_13

    .line 1496
    :pswitch_46
    sget-object v7, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1497
    .line 1498
    invoke-static {v1, v5, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1499
    .line 1500
    .line 1501
    move-result-object v7

    .line 1502
    goto :goto_13

    .line 1503
    :pswitch_47
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1504
    .line 1505
    .line 1506
    move-result v6

    .line 1507
    goto :goto_13

    .line 1508
    :cond_44
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1509
    .line 1510
    .line 1511
    new-instance v5, Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 1512
    .line 1513
    new-instance v14, Ljava/util/HashMap;

    .line 1514
    .line 1515
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 1516
    .line 1517
    .line 1518
    if-nez v3, :cond_45

    .line 1519
    .line 1520
    goto :goto_15

    .line 1521
    :cond_45
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1522
    .line 1523
    .line 1524
    move-result v1

    .line 1525
    :goto_14
    if-ge v4, v1, :cond_46

    .line 1526
    .line 1527
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1528
    .line 1529
    .line 1530
    move-result-object v2

    .line 1531
    add-int/lit8 v4, v4, 0x1

    .line 1532
    .line 1533
    check-cast v2, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;

    .line 1534
    .line 1535
    iget v0, v2, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;->A:I

    .line 1536
    .line 1537
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v0

    .line 1541
    invoke-virtual {v14, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1542
    .line 1543
    .line 1544
    move-object/from16 v0, p0

    .line 1545
    .line 1546
    goto :goto_14

    .line 1547
    :cond_46
    :goto_15
    invoke-direct/range {v5 .. v15}, Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;-><init>(ILjava/util/ArrayList;Landroid/accounts/Account;ZZZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 1548
    .line 1549
    .line 1550
    return-object v5

    .line 1551
    :pswitch_48
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1552
    .line 1553
    .line 1554
    move-result v0

    .line 1555
    const/4 v2, 0x0

    .line 1556
    const/4 v3, 0x0

    .line 1557
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1558
    .line 1559
    .line 1560
    move-result v4

    .line 1561
    if-ge v4, v0, :cond_49

    .line 1562
    .line 1563
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1564
    .line 1565
    .line 1566
    move-result v4

    .line 1567
    int-to-char v5, v4

    .line 1568
    const/4 v6, 0x1

    .line 1569
    if-eq v5, v6, :cond_48

    .line 1570
    .line 1571
    const/4 v6, 0x2

    .line 1572
    if-eq v5, v6, :cond_47

    .line 1573
    .line 1574
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1575
    .line 1576
    .line 1577
    goto :goto_16

    .line 1578
    :cond_47
    sget-object v2, Lcom/google/android/gms/common/server/converter/zac;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1579
    .line 1580
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v2

    .line 1584
    goto :goto_16

    .line 1585
    :cond_48
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1586
    .line 1587
    .line 1588
    move-result v3

    .line 1589
    goto :goto_16

    .line 1590
    :cond_49
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1591
    .line 1592
    .line 1593
    new-instance v0, Lcom/google/android/gms/common/server/converter/StringToIntConverter;

    .line 1594
    .line 1595
    invoke-direct {v0, v3, v2}, Lcom/google/android/gms/common/server/converter/StringToIntConverter;-><init>(ILjava/util/ArrayList;)V

    .line 1596
    .line 1597
    .line 1598
    return-object v0

    .line 1599
    :pswitch_49
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1600
    .line 1601
    .line 1602
    move-result v0

    .line 1603
    const/4 v2, 0x0

    .line 1604
    const/4 v3, 0x0

    .line 1605
    move-object v7, v3

    .line 1606
    move-object v8, v7

    .line 1607
    const/4 v5, 0x0

    .line 1608
    const/4 v6, 0x0

    .line 1609
    const/4 v9, 0x0

    .line 1610
    :goto_17
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1611
    .line 1612
    .line 1613
    move-result v2

    .line 1614
    if-ge v2, v0, :cond_51

    .line 1615
    .line 1616
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1617
    .line 1618
    .line 1619
    move-result v2

    .line 1620
    int-to-char v4, v2

    .line 1621
    const/4 v10, 0x1

    .line 1622
    if-eq v4, v10, :cond_50

    .line 1623
    .line 1624
    const/4 v10, 0x2

    .line 1625
    if-eq v4, v10, :cond_4f

    .line 1626
    .line 1627
    const/4 v10, 0x3

    .line 1628
    const/16 v11, 0x8

    .line 1629
    .line 1630
    if-eq v4, v10, :cond_4d

    .line 1631
    .line 1632
    const/4 v10, 0x4

    .line 1633
    if-eq v4, v10, :cond_4b

    .line 1634
    .line 1635
    const/4 v10, 0x5

    .line 1636
    if-eq v4, v10, :cond_4a

    .line 1637
    .line 1638
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1639
    .line 1640
    .line 1641
    goto :goto_17

    .line 1642
    :cond_4a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1643
    .line 1644
    .line 1645
    move-result v9

    .line 1646
    goto :goto_17

    .line 1647
    :cond_4b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 1648
    .line 1649
    .line 1650
    move-result v2

    .line 1651
    if-nez v2, :cond_4c

    .line 1652
    .line 1653
    move-object v8, v3

    .line 1654
    goto :goto_17

    .line 1655
    :cond_4c
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 1656
    .line 1657
    .line 1658
    invoke-virtual {v1}, Landroid/os/Parcel;->readLong()J

    .line 1659
    .line 1660
    .line 1661
    move-result-wide v10

    .line 1662
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v2

    .line 1666
    move-object v8, v2

    .line 1667
    goto :goto_17

    .line 1668
    :cond_4d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 1669
    .line 1670
    .line 1671
    move-result v2

    .line 1672
    if-nez v2, :cond_4e

    .line 1673
    .line 1674
    move-object v7, v3

    .line 1675
    goto :goto_17

    .line 1676
    :cond_4e
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 1677
    .line 1678
    .line 1679
    invoke-virtual {v1}, Landroid/os/Parcel;->readLong()J

    .line 1680
    .line 1681
    .line 1682
    move-result-wide v10

    .line 1683
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v2

    .line 1687
    move-object v7, v2

    .line 1688
    goto :goto_17

    .line 1689
    :cond_4f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1690
    .line 1691
    .line 1692
    move-result v6

    .line 1693
    goto :goto_17

    .line 1694
    :cond_50
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1695
    .line 1696
    .line 1697
    move-result v5

    .line 1698
    goto :goto_17

    .line 1699
    :cond_51
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1700
    .line 1701
    .line 1702
    new-instance v4, Lcom/google/android/gms/common/moduleinstall/ModuleInstallStatusUpdate;

    .line 1703
    .line 1704
    invoke-direct/range {v4 .. v9}, Lcom/google/android/gms/common/moduleinstall/ModuleInstallStatusUpdate;-><init>(IILjava/lang/Long;Ljava/lang/Long;I)V

    .line 1705
    .line 1706
    .line 1707
    return-object v4

    .line 1708
    :pswitch_4a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1709
    .line 1710
    .line 1711
    move-result v0

    .line 1712
    const/4 v2, 0x0

    .line 1713
    const/4 v3, 0x0

    .line 1714
    move-object v6, v2

    .line 1715
    move-object v7, v6

    .line 1716
    move-object v9, v7

    .line 1717
    const/4 v5, 0x0

    .line 1718
    const/4 v8, 0x0

    .line 1719
    :goto_18
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1720
    .line 1721
    .line 1722
    move-result v2

    .line 1723
    if-ge v2, v0, :cond_57

    .line 1724
    .line 1725
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1726
    .line 1727
    .line 1728
    move-result v2

    .line 1729
    int-to-char v4, v2

    .line 1730
    const/4 v10, 0x1

    .line 1731
    if-eq v4, v10, :cond_56

    .line 1732
    .line 1733
    const/4 v10, 0x2

    .line 1734
    if-eq v4, v10, :cond_55

    .line 1735
    .line 1736
    const/4 v10, 0x3

    .line 1737
    if-eq v4, v10, :cond_54

    .line 1738
    .line 1739
    const/4 v10, 0x4

    .line 1740
    if-eq v4, v10, :cond_53

    .line 1741
    .line 1742
    const/16 v10, 0x3e8

    .line 1743
    .line 1744
    if-eq v4, v10, :cond_52

    .line 1745
    .line 1746
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1747
    .line 1748
    .line 1749
    goto :goto_18

    .line 1750
    :cond_52
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1751
    .line 1752
    .line 1753
    move-result v5

    .line 1754
    goto :goto_18

    .line 1755
    :cond_53
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v9

    .line 1759
    goto :goto_18

    .line 1760
    :cond_54
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1761
    .line 1762
    .line 1763
    move-result v8

    .line 1764
    goto :goto_18

    .line 1765
    :cond_55
    sget-object v4, Landroid/database/CursorWindow;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1766
    .line 1767
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v2

    .line 1771
    move-object v7, v2

    .line 1772
    check-cast v7, [Landroid/database/CursorWindow;

    .line 1773
    .line 1774
    goto :goto_18

    .line 1775
    :cond_56
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->x(ILandroid/os/Parcel;)[Ljava/lang/String;

    .line 1776
    .line 1777
    .line 1778
    move-result-object v6

    .line 1779
    goto :goto_18

    .line 1780
    :cond_57
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1781
    .line 1782
    .line 1783
    new-instance v4, Lcom/google/android/gms/common/data/DataHolder;

    .line 1784
    .line 1785
    invoke-direct/range {v4 .. v9}, Lcom/google/android/gms/common/data/DataHolder;-><init>(I[Ljava/lang/String;[Landroid/database/CursorWindow;ILandroid/os/Bundle;)V

    .line 1786
    .line 1787
    .line 1788
    new-instance v0, Landroid/os/Bundle;

    .line 1789
    .line 1790
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1791
    .line 1792
    .line 1793
    iput-object v0, v4, Lcom/google/android/gms/common/data/DataHolder;->X:Landroid/os/Bundle;

    .line 1794
    .line 1795
    const/4 v0, 0x0

    .line 1796
    :goto_19
    iget-object v1, v4, Lcom/google/android/gms/common/data/DataHolder;->A:[Ljava/lang/String;

    .line 1797
    .line 1798
    array-length v2, v1

    .line 1799
    if-ge v0, v2, :cond_58

    .line 1800
    .line 1801
    iget-object v2, v4, Lcom/google/android/gms/common/data/DataHolder;->X:Landroid/os/Bundle;

    .line 1802
    .line 1803
    aget-object v1, v1, v0

    .line 1804
    .line 1805
    invoke-virtual {v2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1806
    .line 1807
    .line 1808
    add-int/lit8 v0, v0, 0x1

    .line 1809
    .line 1810
    goto :goto_19

    .line 1811
    :cond_58
    iget-object v0, v4, Lcom/google/android/gms/common/data/DataHolder;->x:[Landroid/database/CursorWindow;

    .line 1812
    .line 1813
    array-length v1, v0

    .line 1814
    new-array v1, v1, [I

    .line 1815
    .line 1816
    iput-object v1, v4, Lcom/google/android/gms/common/data/DataHolder;->H:[I

    .line 1817
    .line 1818
    const/4 v1, 0x0

    .line 1819
    :goto_1a
    array-length v2, v0

    .line 1820
    if-ge v3, v2, :cond_59

    .line 1821
    .line 1822
    iget-object v2, v4, Lcom/google/android/gms/common/data/DataHolder;->H:[I

    .line 1823
    .line 1824
    aput v1, v2, v3

    .line 1825
    .line 1826
    aget-object v2, v0, v3

    .line 1827
    .line 1828
    invoke-virtual {v2}, Landroid/database/CursorWindow;->getStartPosition()I

    .line 1829
    .line 1830
    .line 1831
    move-result v2

    .line 1832
    sub-int v2, v1, v2

    .line 1833
    .line 1834
    aget-object v5, v0, v3

    .line 1835
    .line 1836
    invoke-virtual {v5}, Landroid/database/CursorWindow;->getNumRows()I

    .line 1837
    .line 1838
    .line 1839
    move-result v5

    .line 1840
    sub-int/2addr v5, v2

    .line 1841
    add-int/2addr v1, v5

    .line 1842
    add-int/lit8 v3, v3, 0x1

    .line 1843
    .line 1844
    goto :goto_1a

    .line 1845
    :cond_59
    return-object v4

    .line 1846
    :pswitch_4b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1847
    .line 1848
    .line 1849
    move-result v0

    .line 1850
    const/4 v2, 0x0

    .line 1851
    const/4 v3, 0x0

    .line 1852
    move-object v3, v2

    .line 1853
    move-object v4, v3

    .line 1854
    const/4 v5, 0x0

    .line 1855
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1856
    .line 1857
    .line 1858
    move-result v6

    .line 1859
    if-ge v6, v0, :cond_5e

    .line 1860
    .line 1861
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1862
    .line 1863
    .line 1864
    move-result v6

    .line 1865
    int-to-char v7, v6

    .line 1866
    const/4 v8, 0x1

    .line 1867
    if-eq v7, v8, :cond_5d

    .line 1868
    .line 1869
    const/4 v8, 0x2

    .line 1870
    if-eq v7, v8, :cond_5c

    .line 1871
    .line 1872
    const/4 v8, 0x3

    .line 1873
    if-eq v7, v8, :cond_5b

    .line 1874
    .line 1875
    const/4 v8, 0x4

    .line 1876
    if-eq v7, v8, :cond_5a

    .line 1877
    .line 1878
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1879
    .line 1880
    .line 1881
    goto :goto_1b

    .line 1882
    :cond_5a
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v4

    .line 1886
    goto :goto_1b

    .line 1887
    :cond_5b
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1888
    .line 1889
    .line 1890
    move-result-object v3

    .line 1891
    goto :goto_1b

    .line 1892
    :cond_5c
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1893
    .line 1894
    .line 1895
    move-result v5

    .line 1896
    goto :goto_1b

    .line 1897
    :cond_5d
    sget-object v2, Lcom/google/android/gms/common/Feature;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1898
    .line 1899
    invoke-static {v1, v6, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1900
    .line 1901
    .line 1902
    move-result-object v2

    .line 1903
    goto :goto_1b

    .line 1904
    :cond_5e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1905
    .line 1906
    .line 1907
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/internal/ApiFeatureRequest;

    .line 1908
    .line 1909
    invoke-direct {v0, v2, v5, v3, v4}, Lcom/google/android/gms/common/moduleinstall/internal/ApiFeatureRequest;-><init>(Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;)V

    .line 1910
    .line 1911
    .line 1912
    return-object v0

    .line 1913
    :pswitch_4c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1914
    .line 1915
    .line 1916
    move-result v0

    .line 1917
    const/4 v2, 0x0

    .line 1918
    const/4 v3, 0x0

    .line 1919
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1920
    .line 1921
    .line 1922
    move-result v4

    .line 1923
    if-ge v4, v0, :cond_61

    .line 1924
    .line 1925
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1926
    .line 1927
    .line 1928
    move-result v4

    .line 1929
    int-to-char v5, v4

    .line 1930
    const/4 v6, 0x1

    .line 1931
    if-eq v5, v6, :cond_60

    .line 1932
    .line 1933
    const/4 v6, 0x2

    .line 1934
    if-eq v5, v6, :cond_5f

    .line 1935
    .line 1936
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1937
    .line 1938
    .line 1939
    goto :goto_1c

    .line 1940
    :cond_5f
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1941
    .line 1942
    .line 1943
    move-result v3

    .line 1944
    goto :goto_1c

    .line 1945
    :cond_60
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1946
    .line 1947
    .line 1948
    move-result v2

    .line 1949
    goto :goto_1c

    .line 1950
    :cond_61
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1951
    .line 1952
    .line 1953
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/ModuleInstallResponse;

    .line 1954
    .line 1955
    invoke-direct {v0, v2, v3}, Lcom/google/android/gms/common/moduleinstall/ModuleInstallResponse;-><init>(IZ)V

    .line 1956
    .line 1957
    .line 1958
    return-object v0

    .line 1959
    :pswitch_4d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1960
    .line 1961
    .line 1962
    move-result v0

    .line 1963
    const/4 v2, 0x0

    .line 1964
    const-wide/16 v3, 0x0

    .line 1965
    .line 1966
    move-object v6, v2

    .line 1967
    move-object v7, v6

    .line 1968
    move-object v8, v7

    .line 1969
    move-object v9, v8

    .line 1970
    move-object v10, v9

    .line 1971
    move-object v11, v10

    .line 1972
    move-object v14, v11

    .line 1973
    move-object v15, v14

    .line 1974
    move-object/from16 v16, v15

    .line 1975
    .line 1976
    move-object/from16 v17, v16

    .line 1977
    .line 1978
    move-wide v12, v3

    .line 1979
    :goto_1d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1980
    .line 1981
    .line 1982
    move-result v2

    .line 1983
    if-ge v2, v0, :cond_62

    .line 1984
    .line 1985
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1986
    .line 1987
    .line 1988
    move-result v2

    .line 1989
    int-to-char v3, v2

    .line 1990
    packed-switch v3, :pswitch_data_6

    .line 1991
    .line 1992
    .line 1993
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1994
    .line 1995
    .line 1996
    goto :goto_1d

    .line 1997
    :pswitch_4e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1998
    .line 1999
    .line 2000
    move-result-object v2

    .line 2001
    move-object/from16 v17, v2

    .line 2002
    .line 2003
    goto :goto_1d

    .line 2004
    :pswitch_4f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2005
    .line 2006
    .line 2007
    move-result-object v2

    .line 2008
    move-object/from16 v16, v2

    .line 2009
    .line 2010
    goto :goto_1d

    .line 2011
    :pswitch_50
    sget-object v3, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2012
    .line 2013
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2014
    .line 2015
    .line 2016
    move-result-object v2

    .line 2017
    move-object v15, v2

    .line 2018
    goto :goto_1d

    .line 2019
    :pswitch_51
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2020
    .line 2021
    .line 2022
    move-result-object v2

    .line 2023
    move-object v14, v2

    .line 2024
    goto :goto_1d

    .line 2025
    :pswitch_52
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2026
    .line 2027
    .line 2028
    move-result-wide v2

    .line 2029
    move-wide v12, v2

    .line 2030
    goto :goto_1d

    .line 2031
    :pswitch_53
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2032
    .line 2033
    .line 2034
    move-result-object v2

    .line 2035
    move-object v11, v2

    .line 2036
    goto :goto_1d

    .line 2037
    :pswitch_54
    sget-object v3, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2038
    .line 2039
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2040
    .line 2041
    .line 2042
    move-result-object v2

    .line 2043
    check-cast v2, Landroid/net/Uri;

    .line 2044
    .line 2045
    move-object v10, v2

    .line 2046
    goto :goto_1d

    .line 2047
    :pswitch_55
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2048
    .line 2049
    .line 2050
    move-result-object v2

    .line 2051
    move-object v9, v2

    .line 2052
    goto :goto_1d

    .line 2053
    :pswitch_56
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2054
    .line 2055
    .line 2056
    move-result-object v2

    .line 2057
    move-object v8, v2

    .line 2058
    goto :goto_1d

    .line 2059
    :pswitch_57
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2060
    .line 2061
    .line 2062
    move-result-object v2

    .line 2063
    move-object v7, v2

    .line 2064
    goto :goto_1d

    .line 2065
    :pswitch_58
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2066
    .line 2067
    .line 2068
    move-result-object v2

    .line 2069
    move-object v6, v2

    .line 2070
    goto :goto_1d

    .line 2071
    :cond_62
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2072
    .line 2073
    .line 2074
    new-instance v5, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 2075
    .line 2076
    invoke-direct/range {v5 .. v17}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V

    .line 2077
    .line 2078
    .line 2079
    return-object v5

    .line 2080
    :pswitch_59
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2081
    .line 2082
    .line 2083
    move-result v0

    .line 2084
    const/4 v2, 0x0

    .line 2085
    const/4 v3, 0x0

    .line 2086
    const/4 v4, 0x0

    .line 2087
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2088
    .line 2089
    .line 2090
    move-result v5

    .line 2091
    if-ge v5, v0, :cond_66

    .line 2092
    .line 2093
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2094
    .line 2095
    .line 2096
    move-result v5

    .line 2097
    int-to-char v6, v5

    .line 2098
    const/4 v7, 0x1

    .line 2099
    if-eq v6, v7, :cond_65

    .line 2100
    .line 2101
    const/4 v7, 0x2

    .line 2102
    if-eq v6, v7, :cond_64

    .line 2103
    .line 2104
    const/4 v7, 0x3

    .line 2105
    if-eq v6, v7, :cond_63

    .line 2106
    .line 2107
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2108
    .line 2109
    .line 2110
    goto :goto_1e

    .line 2111
    :cond_63
    sget-object v2, Landroid/content/Intent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2112
    .line 2113
    invoke-static {v1, v5, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2114
    .line 2115
    .line 2116
    move-result-object v2

    .line 2117
    check-cast v2, Landroid/content/Intent;

    .line 2118
    .line 2119
    goto :goto_1e

    .line 2120
    :cond_64
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2121
    .line 2122
    .line 2123
    move-result v4

    .line 2124
    goto :goto_1e

    .line 2125
    :cond_65
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2126
    .line 2127
    .line 2128
    move-result v3

    .line 2129
    goto :goto_1e

    .line 2130
    :cond_66
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2131
    .line 2132
    .line 2133
    new-instance v0, Lcom/google/android/gms/signin/internal/zaa;

    .line 2134
    .line 2135
    invoke-direct {v0, v3, v4, v2}, Lcom/google/android/gms/signin/internal/zaa;-><init>(IILandroid/content/Intent;)V

    .line 2136
    .line 2137
    .line 2138
    return-object v0

    .line 2139
    :pswitch_5a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2140
    .line 2141
    .line 2142
    move-result v0

    .line 2143
    const/4 v2, 0x0

    .line 2144
    const/4 v3, 0x0

    .line 2145
    :goto_1f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2146
    .line 2147
    .line 2148
    move-result v4

    .line 2149
    if-ge v4, v0, :cond_69

    .line 2150
    .line 2151
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2152
    .line 2153
    .line 2154
    move-result v4

    .line 2155
    int-to-char v5, v4

    .line 2156
    const/4 v6, 0x1

    .line 2157
    if-eq v5, v6, :cond_68

    .line 2158
    .line 2159
    const/4 v6, 0x2

    .line 2160
    if-eq v5, v6, :cond_67

    .line 2161
    .line 2162
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2163
    .line 2164
    .line 2165
    goto :goto_1f

    .line 2166
    :cond_67
    sget-object v2, Lcom/google/android/gms/common/server/converter/StringToIntConverter;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2167
    .line 2168
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2169
    .line 2170
    .line 2171
    move-result-object v2

    .line 2172
    check-cast v2, Lcom/google/android/gms/common/server/converter/StringToIntConverter;

    .line 2173
    .line 2174
    goto :goto_1f

    .line 2175
    :cond_68
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2176
    .line 2177
    .line 2178
    move-result v3

    .line 2179
    goto :goto_1f

    .line 2180
    :cond_69
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2181
    .line 2182
    .line 2183
    new-instance v0, Lcom/google/android/gms/common/server/converter/zaa;

    .line 2184
    .line 2185
    invoke-direct {v0, v3, v2}, Lcom/google/android/gms/common/server/converter/zaa;-><init>(ILcom/google/android/gms/common/server/converter/StringToIntConverter;)V

    .line 2186
    .line 2187
    .line 2188
    return-object v0

    .line 2189
    :pswitch_5b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2190
    .line 2191
    .line 2192
    move-result v0

    .line 2193
    const/4 v2, 0x0

    .line 2194
    :goto_20
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2195
    .line 2196
    .line 2197
    move-result v3

    .line 2198
    if-ge v3, v0, :cond_6b

    .line 2199
    .line 2200
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2201
    .line 2202
    .line 2203
    move-result v3

    .line 2204
    int-to-char v4, v3

    .line 2205
    const/4 v5, 0x1

    .line 2206
    if-eq v4, v5, :cond_6a

    .line 2207
    .line 2208
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2209
    .line 2210
    .line 2211
    goto :goto_20

    .line 2212
    :cond_6a
    sget-object v2, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2213
    .line 2214
    invoke-static {v1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2215
    .line 2216
    .line 2217
    move-result-object v2

    .line 2218
    check-cast v2, Landroid/app/PendingIntent;

    .line 2219
    .line 2220
    goto :goto_20

    .line 2221
    :cond_6b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2222
    .line 2223
    .line 2224
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/ModuleInstallIntentResponse;

    .line 2225
    .line 2226
    invoke-direct {v0, v2}, Lcom/google/android/gms/common/moduleinstall/ModuleInstallIntentResponse;-><init>(Landroid/app/PendingIntent;)V

    .line 2227
    .line 2228
    .line 2229
    return-object v0

    .line 2230
    :pswitch_5c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2231
    .line 2232
    .line 2233
    move-result v0

    .line 2234
    const/4 v2, 0x0

    .line 2235
    const/4 v3, 0x0

    .line 2236
    :goto_21
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2237
    .line 2238
    .line 2239
    move-result v4

    .line 2240
    if-ge v4, v0, :cond_6e

    .line 2241
    .line 2242
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2243
    .line 2244
    .line 2245
    move-result v4

    .line 2246
    int-to-char v5, v4

    .line 2247
    const/4 v6, 0x1

    .line 2248
    if-eq v5, v6, :cond_6d

    .line 2249
    .line 2250
    const/4 v6, 0x2

    .line 2251
    if-eq v5, v6, :cond_6c

    .line 2252
    .line 2253
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2254
    .line 2255
    .line 2256
    goto :goto_21

    .line 2257
    :cond_6c
    sget-object v2, Lcom/google/android/gms/common/internal/MethodInvocation;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2258
    .line 2259
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2260
    .line 2261
    .line 2262
    move-result-object v2

    .line 2263
    goto :goto_21

    .line 2264
    :cond_6d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2265
    .line 2266
    .line 2267
    move-result v3

    .line 2268
    goto :goto_21

    .line 2269
    :cond_6e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2270
    .line 2271
    .line 2272
    new-instance v0, Lcom/google/android/gms/common/internal/TelemetryData;

    .line 2273
    .line 2274
    invoke-direct {v0, v3, v2}, Lcom/google/android/gms/common/internal/TelemetryData;-><init>(ILjava/util/List;)V

    .line 2275
    .line 2276
    .line 2277
    return-object v0

    .line 2278
    nop

    .line 2279
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_1f
        :pswitch_1e
        :pswitch_d
        :pswitch_0
    .end packed-switch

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
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    :pswitch_data_1
    .packed-switch 0x2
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
    .end packed-switch

    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_1d
        :pswitch_1c
        :pswitch_e
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_e
        :pswitch_18
        :pswitch_e
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
    .end packed-switch

    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    :pswitch_data_3
    .packed-switch 0x2
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
    .end packed-switch

    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
    .end packed-switch

    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    :pswitch_data_5
    .packed-switch 0x1
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
    .end packed-switch

    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    :pswitch_data_6
    .packed-switch 0x2
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/xc2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzaa;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/cast/AdBreakClipInfo;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/common/stats/WakeLockEvent;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/common/ConnectionResult;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/location/places/PlaceReport;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zax;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zav;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zat;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/SafeParcelResponse;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/zal;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/zan;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zak;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/zam;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zai;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zag;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/common/images/WebImage;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/common/server/converter/zac;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Lcom/google/android/gms/common/server/converter/StringToIntConverter;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleInstallStatusUpdate;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/google/android/gms/common/data/DataHolder;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/internal/ApiFeatureRequest;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleInstallResponse;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zaa;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lcom/google/android/gms/common/server/converter/zaa;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleInstallIntentResponse;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/google/android/gms/common/internal/TelemetryData;

    .line 94
    .line 95
    return-object p1

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
