.class public final Lׅ/jc2;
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
    iput p1, p0, Lׅ/jc2;->В:I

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
    iget v2, v0, Lׅ/jc2;->В:I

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
    const/4 v4, 0x0

    .line 16
    const-wide/16 v5, 0x0

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v13, v4

    .line 20
    move-object v15, v13

    .line 21
    move-object/from16 v16, v15

    .line 22
    .line 23
    move-object/from16 v20, v16

    .line 24
    .line 25
    move-object/from16 v21, v20

    .line 26
    .line 27
    move-object/from16 v25, v21

    .line 28
    .line 29
    move-wide v10, v5

    .line 30
    move-wide/from16 v17, v10

    .line 31
    .line 32
    move-wide/from16 v23, v17

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    const/4 v12, 0x0

    .line 36
    const/4 v14, 0x0

    .line 37
    const/16 v19, 0x0

    .line 38
    .line 39
    const/16 v22, 0x0

    .line 40
    .line 41
    const/16 v26, 0x0

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-ge v3, v2, :cond_0

    .line 48
    .line 49
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    int-to-char v4, v3

    .line 54
    packed-switch v4, :pswitch_data_1

    .line 55
    .line 56
    .line 57
    :pswitch_0
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_1
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    move/from16 v26, v3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_2
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    move-object/from16 v25, v3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :pswitch_3
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    move-wide/from16 v23, v3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_4
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    move/from16 v22, v3

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :pswitch_5
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    move/from16 v19, v3

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :pswitch_6
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    move-object/from16 v21, v3

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_7
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    move-object/from16 v16, v3

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :pswitch_8
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    move v12, v3

    .line 115
    goto :goto_0

    .line 116
    :pswitch_9
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    move-object/from16 v20, v3

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :pswitch_a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 124
    .line 125
    .line 126
    move-result-wide v3

    .line 127
    move-wide/from16 v17, v3

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :pswitch_b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    move-object v15, v3

    .line 135
    goto :goto_0

    .line 136
    :pswitch_c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    move v14, v3

    .line 141
    goto :goto_0

    .line 142
    :pswitch_d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    move-object v13, v3

    .line 147
    goto :goto_0

    .line 148
    :pswitch_e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 149
    .line 150
    .line 151
    move-result-wide v3

    .line 152
    move-wide v10, v3

    .line 153
    goto :goto_0

    .line 154
    :pswitch_f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    move v9, v3

    .line 159
    goto :goto_0

    .line 160
    :cond_0
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 161
    .line 162
    .line 163
    new-instance v8, Lcom/google/android/gms/common/stats/WakeLockEvent;

    .line 164
    .line 165
    invoke-direct/range {v8 .. v26}, Lcom/google/android/gms/common/stats/WakeLockEvent;-><init>(IJILjava/lang/String;ILjava/util/ArrayList;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;FJLjava/lang/String;Z)V

    .line 166
    .line 167
    .line 168
    return-object v8

    .line 169
    :pswitch_10
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    const/4 v3, 0x0

    .line 174
    const/4 v4, 0x0

    .line 175
    move-object v4, v3

    .line 176
    const/4 v5, 0x0

    .line 177
    const/4 v6, 0x0

    .line 178
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    if-ge v7, v2, :cond_5

    .line 183
    .line 184
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    int-to-char v8, v7

    .line 189
    const/4 v9, 0x1

    .line 190
    if-eq v8, v9, :cond_4

    .line 191
    .line 192
    const/4 v9, 0x2

    .line 193
    if-eq v8, v9, :cond_3

    .line 194
    .line 195
    const/4 v9, 0x3

    .line 196
    if-eq v8, v9, :cond_2

    .line 197
    .line 198
    const/4 v9, 0x4

    .line 199
    if-eq v8, v9, :cond_1

    .line 200
    .line 201
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 202
    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_1
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    goto :goto_1

    .line 210
    :cond_2
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 211
    .line 212
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    check-cast v3, Landroid/app/PendingIntent;

    .line 217
    .line 218
    goto :goto_1

    .line 219
    :cond_3
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    goto :goto_1

    .line 224
    :cond_4
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    goto :goto_1

    .line 229
    :cond_5
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 230
    .line 231
    .line 232
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 233
    .line 234
    invoke-direct {v1, v5, v6, v3, v4}, Lcom/google/android/gms/common/ConnectionResult;-><init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    return-object v1

    .line 238
    :pswitch_11
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    const/4 v3, 0x0

    .line 243
    const/4 v4, 0x0

    .line 244
    move-object v6, v4

    .line 245
    move-object v7, v6

    .line 246
    move-object v8, v7

    .line 247
    move-object v9, v8

    .line 248
    const/4 v10, 0x0

    .line 249
    const/4 v11, 0x0

    .line 250
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    if-ge v3, v2, :cond_6

    .line 255
    .line 256
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    int-to-char v4, v3

    .line 261
    packed-switch v4, :pswitch_data_2

    .line 262
    .line 263
    .line 264
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 265
    .line 266
    .line 267
    goto :goto_2

    .line 268
    :pswitch_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 269
    .line 270
    .line 271
    move-result v11

    .line 272
    goto :goto_2

    .line 273
    :pswitch_13
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 274
    .line 275
    .line 276
    move-result v10

    .line 277
    goto :goto_2

    .line 278
    :pswitch_14
    sget-object v4, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 279
    .line 280
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    move-object v9, v3

    .line 285
    check-cast v9, Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 286
    .line 287
    goto :goto_2

    .line 288
    :pswitch_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    goto :goto_2

    .line 293
    :pswitch_16
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    goto :goto_2

    .line 298
    :pswitch_17
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    goto :goto_2

    .line 303
    :cond_6
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 304
    .line 305
    .line 306
    new-instance v5, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 307
    .line 308
    invoke-direct/range {v5 .. v11}, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;Lcom/google/android/gms/cast/framework/media/NotificationOptions;ZZ)V

    .line 309
    .line 310
    .line 311
    return-object v5

    .line 312
    :pswitch_18
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 313
    .line 314
    .line 315
    move-result v2

    .line 316
    const/4 v3, 0x0

    .line 317
    const/4 v4, 0x0

    .line 318
    move-object v5, v4

    .line 319
    move-object v6, v5

    .line 320
    :goto_3
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    if-ge v7, v2, :cond_b

    .line 325
    .line 326
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 327
    .line 328
    .line 329
    move-result v7

    .line 330
    int-to-char v8, v7

    .line 331
    const/4 v9, 0x1

    .line 332
    if-eq v8, v9, :cond_a

    .line 333
    .line 334
    const/4 v9, 0x2

    .line 335
    if-eq v8, v9, :cond_9

    .line 336
    .line 337
    const/4 v9, 0x3

    .line 338
    if-eq v8, v9, :cond_8

    .line 339
    .line 340
    const/4 v9, 0x4

    .line 341
    if-eq v8, v9, :cond_7

    .line 342
    .line 343
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 344
    .line 345
    .line 346
    goto :goto_3

    .line 347
    :cond_7
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    goto :goto_3

    .line 352
    :cond_8
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v5

    .line 356
    goto :goto_3

    .line 357
    :cond_9
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    goto :goto_3

    .line 362
    :cond_a
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    goto :goto_3

    .line 367
    :cond_b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 368
    .line 369
    .line 370
    new-instance v1, Lcom/google/android/gms/location/places/PlaceReport;

    .line 371
    .line 372
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/location/places/PlaceReport;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    return-object v1

    .line 376
    :pswitch_19
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    const/4 v3, 0x0

    .line 381
    const/4 v4, 0x0

    .line 382
    const/4 v5, 0x0

    .line 383
    const/4 v6, 0x0

    .line 384
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 385
    .line 386
    .line 387
    move-result v7

    .line 388
    if-ge v7, v2, :cond_10

    .line 389
    .line 390
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 391
    .line 392
    .line 393
    move-result v7

    .line 394
    int-to-char v8, v7

    .line 395
    const/4 v9, 0x1

    .line 396
    if-eq v8, v9, :cond_f

    .line 397
    .line 398
    const/4 v9, 0x2

    .line 399
    if-eq v8, v9, :cond_e

    .line 400
    .line 401
    const/4 v9, 0x3

    .line 402
    if-eq v8, v9, :cond_d

    .line 403
    .line 404
    const/4 v9, 0x4

    .line 405
    if-eq v8, v9, :cond_c

    .line 406
    .line 407
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 408
    .line 409
    .line 410
    goto :goto_4

    .line 411
    :cond_c
    sget-object v3, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 412
    .line 413
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    check-cast v3, [Lcom/google/android/gms/common/api/Scope;

    .line 418
    .line 419
    goto :goto_4

    .line 420
    :cond_d
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 421
    .line 422
    .line 423
    move-result v6

    .line 424
    goto :goto_4

    .line 425
    :cond_e
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 426
    .line 427
    .line 428
    move-result v5

    .line 429
    goto :goto_4

    .line 430
    :cond_f
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    goto :goto_4

    .line 435
    :cond_10
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 436
    .line 437
    .line 438
    new-instance v1, Lcom/google/android/gms/common/internal/zax;

    .line 439
    .line 440
    invoke-direct {v1, v4, v5, v6, v3}, Lcom/google/android/gms/common/internal/zax;-><init>(III[Lcom/google/android/gms/common/api/Scope;)V

    .line 441
    .line 442
    .line 443
    return-object v1

    .line 444
    :pswitch_1a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    const/4 v3, 0x0

    .line 449
    const/4 v4, 0x0

    .line 450
    move-object v7, v4

    .line 451
    move-object v8, v7

    .line 452
    const/4 v6, 0x0

    .line 453
    const/4 v9, 0x0

    .line 454
    const/4 v10, 0x0

    .line 455
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 456
    .line 457
    .line 458
    move-result v3

    .line 459
    if-ge v3, v2, :cond_16

    .line 460
    .line 461
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    int-to-char v4, v3

    .line 466
    const/4 v5, 0x1

    .line 467
    if-eq v4, v5, :cond_15

    .line 468
    .line 469
    const/4 v5, 0x2

    .line 470
    if-eq v4, v5, :cond_14

    .line 471
    .line 472
    const/4 v5, 0x3

    .line 473
    if-eq v4, v5, :cond_13

    .line 474
    .line 475
    const/4 v5, 0x4

    .line 476
    if-eq v4, v5, :cond_12

    .line 477
    .line 478
    const/4 v5, 0x5

    .line 479
    if-eq v4, v5, :cond_11

    .line 480
    .line 481
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 482
    .line 483
    .line 484
    goto :goto_5

    .line 485
    :cond_11
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 486
    .line 487
    .line 488
    move-result v10

    .line 489
    goto :goto_5

    .line 490
    :cond_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 491
    .line 492
    .line 493
    move-result v9

    .line 494
    goto :goto_5

    .line 495
    :cond_13
    sget-object v4, Lcom/google/android/gms/common/ConnectionResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 496
    .line 497
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 498
    .line 499
    .line 500
    move-result-object v3

    .line 501
    move-object v8, v3

    .line 502
    check-cast v8, Lcom/google/android/gms/common/ConnectionResult;

    .line 503
    .line 504
    goto :goto_5

    .line 505
    :cond_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 506
    .line 507
    .line 508
    move-result-object v7

    .line 509
    goto :goto_5

    .line 510
    :cond_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 511
    .line 512
    .line 513
    move-result v6

    .line 514
    goto :goto_5

    .line 515
    :cond_16
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 516
    .line 517
    .line 518
    new-instance v5, Lcom/google/android/gms/common/internal/zav;

    .line 519
    .line 520
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/common/internal/zav;-><init>(ILandroid/os/IBinder;Lcom/google/android/gms/common/ConnectionResult;ZZ)V

    .line 521
    .line 522
    .line 523
    return-object v5

    .line 524
    :pswitch_1b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 525
    .line 526
    .line 527
    move-result v2

    .line 528
    const/4 v3, 0x0

    .line 529
    const/4 v4, 0x0

    .line 530
    move-object v4, v3

    .line 531
    const/4 v5, 0x0

    .line 532
    const/4 v6, 0x0

    .line 533
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 534
    .line 535
    .line 536
    move-result v7

    .line 537
    if-ge v7, v2, :cond_1b

    .line 538
    .line 539
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 540
    .line 541
    .line 542
    move-result v7

    .line 543
    int-to-char v8, v7

    .line 544
    const/4 v9, 0x1

    .line 545
    if-eq v8, v9, :cond_1a

    .line 546
    .line 547
    const/4 v9, 0x2

    .line 548
    if-eq v8, v9, :cond_19

    .line 549
    .line 550
    const/4 v9, 0x3

    .line 551
    if-eq v8, v9, :cond_18

    .line 552
    .line 553
    const/4 v9, 0x4

    .line 554
    if-eq v8, v9, :cond_17

    .line 555
    .line 556
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 557
    .line 558
    .line 559
    goto :goto_6

    .line 560
    :cond_17
    sget-object v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 561
    .line 562
    invoke-static {v1, v7, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    check-cast v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 567
    .line 568
    goto :goto_6

    .line 569
    :cond_18
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 570
    .line 571
    .line 572
    move-result v6

    .line 573
    goto :goto_6

    .line 574
    :cond_19
    sget-object v3, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 575
    .line 576
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 577
    .line 578
    .line 579
    move-result-object v3

    .line 580
    check-cast v3, Landroid/accounts/Account;

    .line 581
    .line 582
    goto :goto_6

    .line 583
    :cond_1a
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 584
    .line 585
    .line 586
    move-result v5

    .line 587
    goto :goto_6

    .line 588
    :cond_1b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 589
    .line 590
    .line 591
    new-instance v1, Lcom/google/android/gms/common/internal/zat;

    .line 592
    .line 593
    invoke-direct {v1, v5, v3, v6, v4}, Lcom/google/android/gms/common/internal/zat;-><init>(ILandroid/accounts/Account;ILcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V

    .line 594
    .line 595
    .line 596
    return-object v1

    .line 597
    :pswitch_1c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 598
    .line 599
    .line 600
    move-result v2

    .line 601
    const/4 v3, 0x0

    .line 602
    const/4 v4, 0x0

    .line 603
    move-object v5, v3

    .line 604
    move-object v6, v5

    .line 605
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 606
    .line 607
    .line 608
    move-result v7

    .line 609
    if-ge v7, v2, :cond_20

    .line 610
    .line 611
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 612
    .line 613
    .line 614
    move-result v7

    .line 615
    int-to-char v8, v7

    .line 616
    const/4 v9, 0x1

    .line 617
    if-eq v8, v9, :cond_1f

    .line 618
    .line 619
    const/4 v9, 0x2

    .line 620
    if-eq v8, v9, :cond_1d

    .line 621
    .line 622
    const/4 v9, 0x3

    .line 623
    if-eq v8, v9, :cond_1c

    .line 624
    .line 625
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 626
    .line 627
    .line 628
    goto :goto_7

    .line 629
    :cond_1c
    sget-object v6, Lcom/google/android/gms/common/server/response/zan;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 630
    .line 631
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 632
    .line 633
    .line 634
    move-result-object v6

    .line 635
    check-cast v6, Lcom/google/android/gms/common/server/response/zan;

    .line 636
    .line 637
    goto :goto_7

    .line 638
    :cond_1d
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 639
    .line 640
    .line 641
    move-result v5

    .line 642
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 643
    .line 644
    .line 645
    move-result v7

    .line 646
    if-nez v5, :cond_1e

    .line 647
    .line 648
    move-object v5, v3

    .line 649
    goto :goto_7

    .line 650
    :cond_1e
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 651
    .line 652
    .line 653
    move-result-object v8

    .line 654
    invoke-virtual {v8, v1, v7, v5}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    .line 655
    .line 656
    .line 657
    add-int/2addr v7, v5

    .line 658
    invoke-virtual {v1, v7}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 659
    .line 660
    .line 661
    move-object v5, v8

    .line 662
    goto :goto_7

    .line 663
    :cond_1f
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 664
    .line 665
    .line 666
    move-result v4

    .line 667
    goto :goto_7

    .line 668
    :cond_20
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 669
    .line 670
    .line 671
    new-instance v1, Lcom/google/android/gms/common/server/response/SafeParcelResponse;

    .line 672
    .line 673
    invoke-direct {v1, v4, v5, v6}, Lcom/google/android/gms/common/server/response/SafeParcelResponse;-><init>(ILandroid/os/Parcel;Lcom/google/android/gms/common/server/response/zan;)V

    .line 674
    .line 675
    .line 676
    return-object v1

    .line 677
    :pswitch_1d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 678
    .line 679
    .line 680
    move-result v2

    .line 681
    const/4 v3, 0x0

    .line 682
    const/4 v4, 0x0

    .line 683
    move-object v4, v3

    .line 684
    const/4 v5, 0x0

    .line 685
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 686
    .line 687
    .line 688
    move-result v6

    .line 689
    if-ge v6, v2, :cond_24

    .line 690
    .line 691
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 692
    .line 693
    .line 694
    move-result v6

    .line 695
    int-to-char v7, v6

    .line 696
    const/4 v8, 0x1

    .line 697
    if-eq v7, v8, :cond_23

    .line 698
    .line 699
    const/4 v8, 0x2

    .line 700
    if-eq v7, v8, :cond_22

    .line 701
    .line 702
    const/4 v8, 0x3

    .line 703
    if-eq v7, v8, :cond_21

    .line 704
    .line 705
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 706
    .line 707
    .line 708
    goto :goto_8

    .line 709
    :cond_21
    sget-object v4, Lcom/google/android/gms/common/server/response/zam;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 710
    .line 711
    invoke-static {v1, v6, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    goto :goto_8

    .line 716
    :cond_22
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v3

    .line 720
    goto :goto_8

    .line 721
    :cond_23
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 722
    .line 723
    .line 724
    move-result v5

    .line 725
    goto :goto_8

    .line 726
    :cond_24
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 727
    .line 728
    .line 729
    new-instance v1, Lcom/google/android/gms/common/server/response/zal;

    .line 730
    .line 731
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/common/server/response/zal;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 732
    .line 733
    .line 734
    return-object v1

    .line 735
    :pswitch_1e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    const/4 v3, 0x0

    .line 740
    const/4 v4, 0x0

    .line 741
    move-object v4, v3

    .line 742
    const/4 v5, 0x0

    .line 743
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 744
    .line 745
    .line 746
    move-result v6

    .line 747
    if-ge v6, v2, :cond_28

    .line 748
    .line 749
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 750
    .line 751
    .line 752
    move-result v6

    .line 753
    int-to-char v7, v6

    .line 754
    const/4 v8, 0x1

    .line 755
    if-eq v7, v8, :cond_27

    .line 756
    .line 757
    const/4 v8, 0x2

    .line 758
    if-eq v7, v8, :cond_26

    .line 759
    .line 760
    const/4 v8, 0x3

    .line 761
    if-eq v7, v8, :cond_25

    .line 762
    .line 763
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 764
    .line 765
    .line 766
    goto :goto_9

    .line 767
    :cond_25
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v4

    .line 771
    goto :goto_9

    .line 772
    :cond_26
    sget-object v3, Lcom/google/android/gms/common/server/response/zal;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 773
    .line 774
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 775
    .line 776
    .line 777
    move-result-object v3

    .line 778
    goto :goto_9

    .line 779
    :cond_27
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 780
    .line 781
    .line 782
    move-result v5

    .line 783
    goto :goto_9

    .line 784
    :cond_28
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 785
    .line 786
    .line 787
    new-instance v1, Lcom/google/android/gms/common/server/response/zan;

    .line 788
    .line 789
    invoke-direct {v1, v5, v4, v3}, Lcom/google/android/gms/common/server/response/zan;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 790
    .line 791
    .line 792
    return-object v1

    .line 793
    :pswitch_1f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 794
    .line 795
    .line 796
    move-result v2

    .line 797
    const/4 v3, -0x1

    .line 798
    const/4 v4, 0x0

    .line 799
    const/4 v5, 0x0

    .line 800
    const-wide/16 v6, 0x0

    .line 801
    .line 802
    move-object/from16 v16, v5

    .line 803
    .line 804
    move-object/from16 v17, v16

    .line 805
    .line 806
    move-wide v12, v6

    .line 807
    move-wide v14, v12

    .line 808
    const/4 v9, 0x0

    .line 809
    const/4 v10, 0x0

    .line 810
    const/4 v11, 0x0

    .line 811
    const/16 v18, 0x0

    .line 812
    .line 813
    const/16 v19, -0x1

    .line 814
    .line 815
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 816
    .line 817
    .line 818
    move-result v3

    .line 819
    if-ge v3, v2, :cond_29

    .line 820
    .line 821
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 822
    .line 823
    .line 824
    move-result v3

    .line 825
    int-to-char v4, v3

    .line 826
    packed-switch v4, :pswitch_data_3

    .line 827
    .line 828
    .line 829
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 830
    .line 831
    .line 832
    goto :goto_a

    .line 833
    :pswitch_20
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 834
    .line 835
    .line 836
    move-result v3

    .line 837
    move/from16 v19, v3

    .line 838
    .line 839
    goto :goto_a

    .line 840
    :pswitch_21
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 841
    .line 842
    .line 843
    move-result v3

    .line 844
    move/from16 v18, v3

    .line 845
    .line 846
    goto :goto_a

    .line 847
    :pswitch_22
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 848
    .line 849
    .line 850
    move-result-object v3

    .line 851
    move-object/from16 v17, v3

    .line 852
    .line 853
    goto :goto_a

    .line 854
    :pswitch_23
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    move-object/from16 v16, v3

    .line 859
    .line 860
    goto :goto_a

    .line 861
    :pswitch_24
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 862
    .line 863
    .line 864
    move-result-wide v3

    .line 865
    move-wide v14, v3

    .line 866
    goto :goto_a

    .line 867
    :pswitch_25
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 868
    .line 869
    .line 870
    move-result-wide v3

    .line 871
    move-wide v12, v3

    .line 872
    goto :goto_a

    .line 873
    :pswitch_26
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 874
    .line 875
    .line 876
    move-result v3

    .line 877
    move v11, v3

    .line 878
    goto :goto_a

    .line 879
    :pswitch_27
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 880
    .line 881
    .line 882
    move-result v3

    .line 883
    move v10, v3

    .line 884
    goto :goto_a

    .line 885
    :pswitch_28
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 886
    .line 887
    .line 888
    move-result v3

    .line 889
    move v9, v3

    .line 890
    goto :goto_a

    .line 891
    :cond_29
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 892
    .line 893
    .line 894
    new-instance v8, Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 895
    .line 896
    invoke-direct/range {v8 .. v19}, Lcom/google/android/gms/common/internal/MethodInvocation;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 897
    .line 898
    .line 899
    return-object v8

    .line 900
    :pswitch_29
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 901
    .line 902
    .line 903
    move-result v2

    .line 904
    const/4 v3, 0x0

    .line 905
    const/4 v4, 0x0

    .line 906
    move-object v4, v3

    .line 907
    const/4 v5, 0x0

    .line 908
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 909
    .line 910
    .line 911
    move-result v6

    .line 912
    if-ge v6, v2, :cond_2d

    .line 913
    .line 914
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 915
    .line 916
    .line 917
    move-result v6

    .line 918
    int-to-char v7, v6

    .line 919
    const/4 v8, 0x1

    .line 920
    if-eq v7, v8, :cond_2c

    .line 921
    .line 922
    const/4 v8, 0x2

    .line 923
    if-eq v7, v8, :cond_2b

    .line 924
    .line 925
    const/4 v8, 0x3

    .line 926
    if-eq v7, v8, :cond_2a

    .line 927
    .line 928
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 929
    .line 930
    .line 931
    goto :goto_b

    .line 932
    :cond_2a
    sget-object v4, Lcom/google/android/gms/common/internal/zav;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 933
    .line 934
    invoke-static {v1, v6, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 935
    .line 936
    .line 937
    move-result-object v4

    .line 938
    check-cast v4, Lcom/google/android/gms/common/internal/zav;

    .line 939
    .line 940
    goto :goto_b

    .line 941
    :cond_2b
    sget-object v3, Lcom/google/android/gms/common/ConnectionResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 942
    .line 943
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 944
    .line 945
    .line 946
    move-result-object v3

    .line 947
    check-cast v3, Lcom/google/android/gms/common/ConnectionResult;

    .line 948
    .line 949
    goto :goto_b

    .line 950
    :cond_2c
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 951
    .line 952
    .line 953
    move-result v5

    .line 954
    goto :goto_b

    .line 955
    :cond_2d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 956
    .line 957
    .line 958
    new-instance v1, Lcom/google/android/gms/signin/internal/zak;

    .line 959
    .line 960
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/signin/internal/zak;-><init>(ILcom/google/android/gms/common/ConnectionResult;Lcom/google/android/gms/common/internal/zav;)V

    .line 961
    .line 962
    .line 963
    return-object v1

    .line 964
    :pswitch_2a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 965
    .line 966
    .line 967
    move-result v2

    .line 968
    const/4 v3, 0x0

    .line 969
    const/4 v4, 0x0

    .line 970
    move-object v4, v3

    .line 971
    const/4 v5, 0x0

    .line 972
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 973
    .line 974
    .line 975
    move-result v6

    .line 976
    if-ge v6, v2, :cond_31

    .line 977
    .line 978
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 979
    .line 980
    .line 981
    move-result v6

    .line 982
    int-to-char v7, v6

    .line 983
    const/4 v8, 0x1

    .line 984
    if-eq v7, v8, :cond_30

    .line 985
    .line 986
    const/4 v8, 0x2

    .line 987
    if-eq v7, v8, :cond_2f

    .line 988
    .line 989
    const/4 v8, 0x3

    .line 990
    if-eq v7, v8, :cond_2e

    .line 991
    .line 992
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 993
    .line 994
    .line 995
    goto :goto_c

    .line 996
    :cond_2e
    sget-object v4, Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;->CREATOR:Lׅ/hd2;

    .line 997
    .line 998
    invoke-static {v1, v6, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 999
    .line 1000
    .line 1001
    move-result-object v4

    .line 1002
    check-cast v4, Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;

    .line 1003
    .line 1004
    goto :goto_c

    .line 1005
    :cond_2f
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v3

    .line 1009
    goto :goto_c

    .line 1010
    :cond_30
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1011
    .line 1012
    .line 1013
    move-result v5

    .line 1014
    goto :goto_c

    .line 1015
    :cond_31
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1016
    .line 1017
    .line 1018
    new-instance v1, Lcom/google/android/gms/common/server/response/zam;

    .line 1019
    .line 1020
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/common/server/response/zam;-><init>(ILjava/lang/String;Lcom/google/android/gms/common/server/response/FastJsonResponse$Field;)V

    .line 1021
    .line 1022
    .line 1023
    return-object v1

    .line 1024
    :pswitch_2b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1025
    .line 1026
    .line 1027
    move-result v2

    .line 1028
    const/4 v3, 0x0

    .line 1029
    const/4 v4, 0x0

    .line 1030
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1031
    .line 1032
    .line 1033
    move-result v5

    .line 1034
    if-ge v5, v2, :cond_34

    .line 1035
    .line 1036
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1037
    .line 1038
    .line 1039
    move-result v5

    .line 1040
    int-to-char v6, v5

    .line 1041
    const/4 v7, 0x1

    .line 1042
    if-eq v6, v7, :cond_33

    .line 1043
    .line 1044
    const/4 v7, 0x2

    .line 1045
    if-eq v6, v7, :cond_32

    .line 1046
    .line 1047
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1048
    .line 1049
    .line 1050
    goto :goto_d

    .line 1051
    :cond_32
    sget-object v3, Lcom/google/android/gms/common/internal/zat;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1052
    .line 1053
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v3

    .line 1057
    check-cast v3, Lcom/google/android/gms/common/internal/zat;

    .line 1058
    .line 1059
    goto :goto_d

    .line 1060
    :cond_33
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1061
    .line 1062
    .line 1063
    move-result v4

    .line 1064
    goto :goto_d

    .line 1065
    :cond_34
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1066
    .line 1067
    .line 1068
    new-instance v1, Lcom/google/android/gms/signin/internal/zai;

    .line 1069
    .line 1070
    invoke-direct {v1, v4, v3}, Lcom/google/android/gms/signin/internal/zai;-><init>(ILcom/google/android/gms/common/internal/zat;)V

    .line 1071
    .line 1072
    .line 1073
    return-object v1

    .line 1074
    :pswitch_2c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1075
    .line 1076
    .line 1077
    move-result v2

    .line 1078
    const/4 v3, 0x0

    .line 1079
    move-object v4, v3

    .line 1080
    :goto_e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1081
    .line 1082
    .line 1083
    move-result v5

    .line 1084
    if-ge v5, v2, :cond_37

    .line 1085
    .line 1086
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1087
    .line 1088
    .line 1089
    move-result v5

    .line 1090
    int-to-char v6, v5

    .line 1091
    const/4 v7, 0x1

    .line 1092
    if-eq v6, v7, :cond_36

    .line 1093
    .line 1094
    const/4 v7, 0x2

    .line 1095
    if-eq v6, v7, :cond_35

    .line 1096
    .line 1097
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1098
    .line 1099
    .line 1100
    goto :goto_e

    .line 1101
    :cond_35
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v4

    .line 1105
    goto :goto_e

    .line 1106
    :cond_36
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v3

    .line 1110
    goto :goto_e

    .line 1111
    :cond_37
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1112
    .line 1113
    .line 1114
    new-instance v1, Lcom/google/android/gms/signin/internal/zag;

    .line 1115
    .line 1116
    invoke-direct {v1, v3, v4}, Lcom/google/android/gms/signin/internal/zag;-><init>(Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 1117
    .line 1118
    .line 1119
    return-object v1

    .line 1120
    :pswitch_2d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1121
    .line 1122
    .line 1123
    move-result v2

    .line 1124
    const/4 v3, 0x0

    .line 1125
    const/4 v4, 0x0

    .line 1126
    move-object v6, v4

    .line 1127
    const/4 v4, 0x0

    .line 1128
    const/4 v5, 0x0

    .line 1129
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1130
    .line 1131
    .line 1132
    move-result v7

    .line 1133
    if-ge v7, v2, :cond_3c

    .line 1134
    .line 1135
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1136
    .line 1137
    .line 1138
    move-result v7

    .line 1139
    int-to-char v8, v7

    .line 1140
    const/4 v9, 0x1

    .line 1141
    if-eq v8, v9, :cond_3b

    .line 1142
    .line 1143
    const/4 v9, 0x2

    .line 1144
    if-eq v8, v9, :cond_3a

    .line 1145
    .line 1146
    const/4 v9, 0x3

    .line 1147
    if-eq v8, v9, :cond_39

    .line 1148
    .line 1149
    const/4 v9, 0x4

    .line 1150
    if-eq v8, v9, :cond_38

    .line 1151
    .line 1152
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1153
    .line 1154
    .line 1155
    goto :goto_f

    .line 1156
    :cond_38
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1157
    .line 1158
    .line 1159
    move-result v5

    .line 1160
    goto :goto_f

    .line 1161
    :cond_39
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1162
    .line 1163
    .line 1164
    move-result v4

    .line 1165
    goto :goto_f

    .line 1166
    :cond_3a
    sget-object v6, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1167
    .line 1168
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v6

    .line 1172
    check-cast v6, Landroid/net/Uri;

    .line 1173
    .line 1174
    goto :goto_f

    .line 1175
    :cond_3b
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1176
    .line 1177
    .line 1178
    move-result v3

    .line 1179
    goto :goto_f

    .line 1180
    :cond_3c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1181
    .line 1182
    .line 1183
    new-instance v1, Lcom/google/android/gms/common/images/WebImage;

    .line 1184
    .line 1185
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/common/images/WebImage;-><init>(IIILandroid/net/Uri;)V

    .line 1186
    .line 1187
    .line 1188
    return-object v1

    .line 1189
    :pswitch_2e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1190
    .line 1191
    .line 1192
    move-result v2

    .line 1193
    const/4 v3, 0x0

    .line 1194
    const/4 v4, 0x0

    .line 1195
    move-object v5, v4

    .line 1196
    const/4 v4, 0x0

    .line 1197
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1198
    .line 1199
    .line 1200
    move-result v6

    .line 1201
    if-ge v6, v2, :cond_40

    .line 1202
    .line 1203
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1204
    .line 1205
    .line 1206
    move-result v6

    .line 1207
    int-to-char v7, v6

    .line 1208
    const/4 v8, 0x1

    .line 1209
    if-eq v7, v8, :cond_3f

    .line 1210
    .line 1211
    const/4 v8, 0x2

    .line 1212
    if-eq v7, v8, :cond_3e

    .line 1213
    .line 1214
    const/4 v8, 0x3

    .line 1215
    if-eq v7, v8, :cond_3d

    .line 1216
    .line 1217
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1218
    .line 1219
    .line 1220
    goto :goto_10

    .line 1221
    :cond_3d
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1222
    .line 1223
    .line 1224
    move-result v4

    .line 1225
    goto :goto_10

    .line 1226
    :cond_3e
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v5

    .line 1230
    goto :goto_10

    .line 1231
    :cond_3f
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1232
    .line 1233
    .line 1234
    move-result v3

    .line 1235
    goto :goto_10

    .line 1236
    :cond_40
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1237
    .line 1238
    .line 1239
    new-instance v1, Lcom/google/android/gms/common/server/converter/zac;

    .line 1240
    .line 1241
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/common/server/converter/zac;-><init>(Ljava/lang/String;II)V

    .line 1242
    .line 1243
    .line 1244
    return-object v1

    .line 1245
    :pswitch_2f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1246
    .line 1247
    .line 1248
    move-result v2

    .line 1249
    const/4 v3, 0x0

    .line 1250
    const/4 v4, 0x0

    .line 1251
    move-object v7, v3

    .line 1252
    move-object v8, v7

    .line 1253
    move-object v12, v8

    .line 1254
    move-object v13, v12

    .line 1255
    move-object v15, v13

    .line 1256
    const/4 v6, 0x0

    .line 1257
    const/4 v9, 0x0

    .line 1258
    const/4 v10, 0x0

    .line 1259
    const/4 v11, 0x0

    .line 1260
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1261
    .line 1262
    .line 1263
    move-result v5

    .line 1264
    if-ge v5, v2, :cond_41

    .line 1265
    .line 1266
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1267
    .line 1268
    .line 1269
    move-result v5

    .line 1270
    int-to-char v14, v5

    .line 1271
    packed-switch v14, :pswitch_data_4

    .line 1272
    .line 1273
    .line 1274
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1275
    .line 1276
    .line 1277
    goto :goto_11

    .line 1278
    :pswitch_30
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v15

    .line 1282
    goto :goto_11

    .line 1283
    :pswitch_31
    sget-object v3, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1284
    .line 1285
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v3

    .line 1289
    goto :goto_11

    .line 1290
    :pswitch_32
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v13

    .line 1294
    goto :goto_11

    .line 1295
    :pswitch_33
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v12

    .line 1299
    goto :goto_11

    .line 1300
    :pswitch_34
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1301
    .line 1302
    .line 1303
    move-result v11

    .line 1304
    goto :goto_11

    .line 1305
    :pswitch_35
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1306
    .line 1307
    .line 1308
    move-result v10

    .line 1309
    goto :goto_11

    .line 1310
    :pswitch_36
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1311
    .line 1312
    .line 1313
    move-result v9

    .line 1314
    goto :goto_11

    .line 1315
    :pswitch_37
    sget-object v8, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1316
    .line 1317
    invoke-static {v1, v5, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v5

    .line 1321
    move-object v8, v5

    .line 1322
    check-cast v8, Landroid/accounts/Account;

    .line 1323
    .line 1324
    goto :goto_11

    .line 1325
    :pswitch_38
    sget-object v7, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1326
    .line 1327
    invoke-static {v1, v5, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v7

    .line 1331
    goto :goto_11

    .line 1332
    :pswitch_39
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1333
    .line 1334
    .line 1335
    move-result v6

    .line 1336
    goto :goto_11

    .line 1337
    :cond_41
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1338
    .line 1339
    .line 1340
    new-instance v5, Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 1341
    .line 1342
    new-instance v14, Ljava/util/HashMap;

    .line 1343
    .line 1344
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 1345
    .line 1346
    .line 1347
    if-nez v3, :cond_42

    .line 1348
    .line 1349
    goto :goto_13

    .line 1350
    :cond_42
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1351
    .line 1352
    .line 1353
    move-result v1

    .line 1354
    :goto_12
    if-ge v4, v1, :cond_43

    .line 1355
    .line 1356
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v2

    .line 1360
    add-int/lit8 v4, v4, 0x1

    .line 1361
    .line 1362
    check-cast v2, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;

    .line 1363
    .line 1364
    iget v0, v2, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;->A:I

    .line 1365
    .line 1366
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v0

    .line 1370
    invoke-virtual {v14, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1371
    .line 1372
    .line 1373
    move-object/from16 v0, p0

    .line 1374
    .line 1375
    goto :goto_12

    .line 1376
    :cond_43
    :goto_13
    invoke-direct/range {v5 .. v15}, Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;-><init>(ILjava/util/ArrayList;Landroid/accounts/Account;ZZZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 1377
    .line 1378
    .line 1379
    return-object v5

    .line 1380
    :pswitch_3a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1381
    .line 1382
    .line 1383
    move-result v0

    .line 1384
    const/4 v2, 0x0

    .line 1385
    const/4 v3, 0x0

    .line 1386
    :goto_14
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1387
    .line 1388
    .line 1389
    move-result v4

    .line 1390
    if-ge v4, v0, :cond_46

    .line 1391
    .line 1392
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1393
    .line 1394
    .line 1395
    move-result v4

    .line 1396
    int-to-char v5, v4

    .line 1397
    const/4 v6, 0x1

    .line 1398
    if-eq v5, v6, :cond_45

    .line 1399
    .line 1400
    const/4 v6, 0x2

    .line 1401
    if-eq v5, v6, :cond_44

    .line 1402
    .line 1403
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1404
    .line 1405
    .line 1406
    goto :goto_14

    .line 1407
    :cond_44
    sget-object v2, Lcom/google/android/gms/common/server/converter/zac;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1408
    .line 1409
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v2

    .line 1413
    goto :goto_14

    .line 1414
    :cond_45
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1415
    .line 1416
    .line 1417
    move-result v3

    .line 1418
    goto :goto_14

    .line 1419
    :cond_46
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1420
    .line 1421
    .line 1422
    new-instance v0, Lcom/google/android/gms/common/server/converter/StringToIntConverter;

    .line 1423
    .line 1424
    invoke-direct {v0, v3, v2}, Lcom/google/android/gms/common/server/converter/StringToIntConverter;-><init>(ILjava/util/ArrayList;)V

    .line 1425
    .line 1426
    .line 1427
    return-object v0

    .line 1428
    :pswitch_3b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1429
    .line 1430
    .line 1431
    move-result v0

    .line 1432
    const/4 v2, 0x0

    .line 1433
    const/4 v3, 0x0

    .line 1434
    move-object v7, v3

    .line 1435
    move-object v8, v7

    .line 1436
    const/4 v5, 0x0

    .line 1437
    const/4 v6, 0x0

    .line 1438
    const/4 v9, 0x0

    .line 1439
    :goto_15
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1440
    .line 1441
    .line 1442
    move-result v2

    .line 1443
    if-ge v2, v0, :cond_4e

    .line 1444
    .line 1445
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1446
    .line 1447
    .line 1448
    move-result v2

    .line 1449
    int-to-char v4, v2

    .line 1450
    const/4 v10, 0x1

    .line 1451
    if-eq v4, v10, :cond_4d

    .line 1452
    .line 1453
    const/4 v10, 0x2

    .line 1454
    if-eq v4, v10, :cond_4c

    .line 1455
    .line 1456
    const/4 v10, 0x3

    .line 1457
    const/16 v11, 0x8

    .line 1458
    .line 1459
    if-eq v4, v10, :cond_4a

    .line 1460
    .line 1461
    const/4 v10, 0x4

    .line 1462
    if-eq v4, v10, :cond_48

    .line 1463
    .line 1464
    const/4 v10, 0x5

    .line 1465
    if-eq v4, v10, :cond_47

    .line 1466
    .line 1467
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1468
    .line 1469
    .line 1470
    goto :goto_15

    .line 1471
    :cond_47
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1472
    .line 1473
    .line 1474
    move-result v9

    .line 1475
    goto :goto_15

    .line 1476
    :cond_48
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 1477
    .line 1478
    .line 1479
    move-result v2

    .line 1480
    if-nez v2, :cond_49

    .line 1481
    .line 1482
    move-object v8, v3

    .line 1483
    goto :goto_15

    .line 1484
    :cond_49
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 1485
    .line 1486
    .line 1487
    invoke-virtual {v1}, Landroid/os/Parcel;->readLong()J

    .line 1488
    .line 1489
    .line 1490
    move-result-wide v10

    .line 1491
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v2

    .line 1495
    move-object v8, v2

    .line 1496
    goto :goto_15

    .line 1497
    :cond_4a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 1498
    .line 1499
    .line 1500
    move-result v2

    .line 1501
    if-nez v2, :cond_4b

    .line 1502
    .line 1503
    move-object v7, v3

    .line 1504
    goto :goto_15

    .line 1505
    :cond_4b
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 1506
    .line 1507
    .line 1508
    invoke-virtual {v1}, Landroid/os/Parcel;->readLong()J

    .line 1509
    .line 1510
    .line 1511
    move-result-wide v10

    .line 1512
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v2

    .line 1516
    move-object v7, v2

    .line 1517
    goto :goto_15

    .line 1518
    :cond_4c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1519
    .line 1520
    .line 1521
    move-result v6

    .line 1522
    goto :goto_15

    .line 1523
    :cond_4d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1524
    .line 1525
    .line 1526
    move-result v5

    .line 1527
    goto :goto_15

    .line 1528
    :cond_4e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1529
    .line 1530
    .line 1531
    new-instance v4, Lcom/google/android/gms/common/moduleinstall/ModuleInstallStatusUpdate;

    .line 1532
    .line 1533
    invoke-direct/range {v4 .. v9}, Lcom/google/android/gms/common/moduleinstall/ModuleInstallStatusUpdate;-><init>(IILjava/lang/Long;Ljava/lang/Long;I)V

    .line 1534
    .line 1535
    .line 1536
    return-object v4

    .line 1537
    :pswitch_3c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1538
    .line 1539
    .line 1540
    move-result v0

    .line 1541
    const/4 v2, 0x0

    .line 1542
    const/4 v3, 0x0

    .line 1543
    move-object v6, v2

    .line 1544
    move-object v7, v6

    .line 1545
    move-object v9, v7

    .line 1546
    const/4 v5, 0x0

    .line 1547
    const/4 v8, 0x0

    .line 1548
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1549
    .line 1550
    .line 1551
    move-result v2

    .line 1552
    if-ge v2, v0, :cond_54

    .line 1553
    .line 1554
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1555
    .line 1556
    .line 1557
    move-result v2

    .line 1558
    int-to-char v4, v2

    .line 1559
    const/4 v10, 0x1

    .line 1560
    if-eq v4, v10, :cond_53

    .line 1561
    .line 1562
    const/4 v10, 0x2

    .line 1563
    if-eq v4, v10, :cond_52

    .line 1564
    .line 1565
    const/4 v10, 0x3

    .line 1566
    if-eq v4, v10, :cond_51

    .line 1567
    .line 1568
    const/4 v10, 0x4

    .line 1569
    if-eq v4, v10, :cond_50

    .line 1570
    .line 1571
    const/16 v10, 0x3e8

    .line 1572
    .line 1573
    if-eq v4, v10, :cond_4f

    .line 1574
    .line 1575
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1576
    .line 1577
    .line 1578
    goto :goto_16

    .line 1579
    :cond_4f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1580
    .line 1581
    .line 1582
    move-result v5

    .line 1583
    goto :goto_16

    .line 1584
    :cond_50
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v9

    .line 1588
    goto :goto_16

    .line 1589
    :cond_51
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1590
    .line 1591
    .line 1592
    move-result v8

    .line 1593
    goto :goto_16

    .line 1594
    :cond_52
    sget-object v4, Landroid/database/CursorWindow;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1595
    .line 1596
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v2

    .line 1600
    move-object v7, v2

    .line 1601
    check-cast v7, [Landroid/database/CursorWindow;

    .line 1602
    .line 1603
    goto :goto_16

    .line 1604
    :cond_53
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->x(ILandroid/os/Parcel;)[Ljava/lang/String;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v6

    .line 1608
    goto :goto_16

    .line 1609
    :cond_54
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1610
    .line 1611
    .line 1612
    new-instance v4, Lcom/google/android/gms/common/data/DataHolder;

    .line 1613
    .line 1614
    invoke-direct/range {v4 .. v9}, Lcom/google/android/gms/common/data/DataHolder;-><init>(I[Ljava/lang/String;[Landroid/database/CursorWindow;ILandroid/os/Bundle;)V

    .line 1615
    .line 1616
    .line 1617
    new-instance v0, Landroid/os/Bundle;

    .line 1618
    .line 1619
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 1620
    .line 1621
    .line 1622
    iput-object v0, v4, Lcom/google/android/gms/common/data/DataHolder;->X:Landroid/os/Bundle;

    .line 1623
    .line 1624
    const/4 v0, 0x0

    .line 1625
    :goto_17
    iget-object v1, v4, Lcom/google/android/gms/common/data/DataHolder;->A:[Ljava/lang/String;

    .line 1626
    .line 1627
    array-length v2, v1

    .line 1628
    if-ge v0, v2, :cond_55

    .line 1629
    .line 1630
    iget-object v2, v4, Lcom/google/android/gms/common/data/DataHolder;->X:Landroid/os/Bundle;

    .line 1631
    .line 1632
    aget-object v1, v1, v0

    .line 1633
    .line 1634
    invoke-virtual {v2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1635
    .line 1636
    .line 1637
    add-int/lit8 v0, v0, 0x1

    .line 1638
    .line 1639
    goto :goto_17

    .line 1640
    :cond_55
    iget-object v0, v4, Lcom/google/android/gms/common/data/DataHolder;->x:[Landroid/database/CursorWindow;

    .line 1641
    .line 1642
    array-length v1, v0

    .line 1643
    new-array v1, v1, [I

    .line 1644
    .line 1645
    iput-object v1, v4, Lcom/google/android/gms/common/data/DataHolder;->H:[I

    .line 1646
    .line 1647
    const/4 v1, 0x0

    .line 1648
    :goto_18
    array-length v2, v0

    .line 1649
    if-ge v3, v2, :cond_56

    .line 1650
    .line 1651
    iget-object v2, v4, Lcom/google/android/gms/common/data/DataHolder;->H:[I

    .line 1652
    .line 1653
    aput v1, v2, v3

    .line 1654
    .line 1655
    aget-object v2, v0, v3

    .line 1656
    .line 1657
    invoke-virtual {v2}, Landroid/database/CursorWindow;->getStartPosition()I

    .line 1658
    .line 1659
    .line 1660
    move-result v2

    .line 1661
    sub-int v2, v1, v2

    .line 1662
    .line 1663
    aget-object v5, v0, v3

    .line 1664
    .line 1665
    invoke-virtual {v5}, Landroid/database/CursorWindow;->getNumRows()I

    .line 1666
    .line 1667
    .line 1668
    move-result v5

    .line 1669
    sub-int/2addr v5, v2

    .line 1670
    add-int/2addr v1, v5

    .line 1671
    add-int/lit8 v3, v3, 0x1

    .line 1672
    .line 1673
    goto :goto_18

    .line 1674
    :cond_56
    return-object v4

    .line 1675
    :pswitch_3d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1676
    .line 1677
    .line 1678
    move-result v0

    .line 1679
    const/4 v2, 0x0

    .line 1680
    const/4 v3, 0x0

    .line 1681
    move-object v3, v2

    .line 1682
    move-object v4, v3

    .line 1683
    const/4 v5, 0x0

    .line 1684
    :goto_19
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1685
    .line 1686
    .line 1687
    move-result v6

    .line 1688
    if-ge v6, v0, :cond_5b

    .line 1689
    .line 1690
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1691
    .line 1692
    .line 1693
    move-result v6

    .line 1694
    int-to-char v7, v6

    .line 1695
    const/4 v8, 0x1

    .line 1696
    if-eq v7, v8, :cond_5a

    .line 1697
    .line 1698
    const/4 v8, 0x2

    .line 1699
    if-eq v7, v8, :cond_59

    .line 1700
    .line 1701
    const/4 v8, 0x3

    .line 1702
    if-eq v7, v8, :cond_58

    .line 1703
    .line 1704
    const/4 v8, 0x4

    .line 1705
    if-eq v7, v8, :cond_57

    .line 1706
    .line 1707
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1708
    .line 1709
    .line 1710
    goto :goto_19

    .line 1711
    :cond_57
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1712
    .line 1713
    .line 1714
    move-result-object v4

    .line 1715
    goto :goto_19

    .line 1716
    :cond_58
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1717
    .line 1718
    .line 1719
    move-result-object v3

    .line 1720
    goto :goto_19

    .line 1721
    :cond_59
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1722
    .line 1723
    .line 1724
    move-result v5

    .line 1725
    goto :goto_19

    .line 1726
    :cond_5a
    sget-object v2, Lcom/google/android/gms/common/Feature;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1727
    .line 1728
    invoke-static {v1, v6, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1729
    .line 1730
    .line 1731
    move-result-object v2

    .line 1732
    goto :goto_19

    .line 1733
    :cond_5b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1734
    .line 1735
    .line 1736
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/internal/ApiFeatureRequest;

    .line 1737
    .line 1738
    invoke-direct {v0, v2, v5, v3, v4}, Lcom/google/android/gms/common/moduleinstall/internal/ApiFeatureRequest;-><init>(Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;)V

    .line 1739
    .line 1740
    .line 1741
    return-object v0

    .line 1742
    :pswitch_3e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1743
    .line 1744
    .line 1745
    move-result v0

    .line 1746
    const/4 v2, 0x0

    .line 1747
    const/4 v3, 0x0

    .line 1748
    :goto_1a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1749
    .line 1750
    .line 1751
    move-result v4

    .line 1752
    if-ge v4, v0, :cond_5e

    .line 1753
    .line 1754
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1755
    .line 1756
    .line 1757
    move-result v4

    .line 1758
    int-to-char v5, v4

    .line 1759
    const/4 v6, 0x1

    .line 1760
    if-eq v5, v6, :cond_5d

    .line 1761
    .line 1762
    const/4 v6, 0x2

    .line 1763
    if-eq v5, v6, :cond_5c

    .line 1764
    .line 1765
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1766
    .line 1767
    .line 1768
    goto :goto_1a

    .line 1769
    :cond_5c
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1770
    .line 1771
    .line 1772
    move-result v3

    .line 1773
    goto :goto_1a

    .line 1774
    :cond_5d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1775
    .line 1776
    .line 1777
    move-result v2

    .line 1778
    goto :goto_1a

    .line 1779
    :cond_5e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1780
    .line 1781
    .line 1782
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/ModuleInstallResponse;

    .line 1783
    .line 1784
    invoke-direct {v0, v2, v3}, Lcom/google/android/gms/common/moduleinstall/ModuleInstallResponse;-><init>(IZ)V

    .line 1785
    .line 1786
    .line 1787
    return-object v0

    .line 1788
    :pswitch_3f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1789
    .line 1790
    .line 1791
    move-result v0

    .line 1792
    const/4 v2, 0x0

    .line 1793
    const-wide/16 v3, 0x0

    .line 1794
    .line 1795
    move-object v6, v2

    .line 1796
    move-object v7, v6

    .line 1797
    move-object v8, v7

    .line 1798
    move-object v9, v8

    .line 1799
    move-object v10, v9

    .line 1800
    move-object v11, v10

    .line 1801
    move-object v14, v11

    .line 1802
    move-object v15, v14

    .line 1803
    move-object/from16 v16, v15

    .line 1804
    .line 1805
    move-object/from16 v17, v16

    .line 1806
    .line 1807
    move-wide v12, v3

    .line 1808
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1809
    .line 1810
    .line 1811
    move-result v2

    .line 1812
    if-ge v2, v0, :cond_5f

    .line 1813
    .line 1814
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1815
    .line 1816
    .line 1817
    move-result v2

    .line 1818
    int-to-char v3, v2

    .line 1819
    packed-switch v3, :pswitch_data_5

    .line 1820
    .line 1821
    .line 1822
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1823
    .line 1824
    .line 1825
    goto :goto_1b

    .line 1826
    :pswitch_40
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1827
    .line 1828
    .line 1829
    move-result-object v2

    .line 1830
    move-object/from16 v17, v2

    .line 1831
    .line 1832
    goto :goto_1b

    .line 1833
    :pswitch_41
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1834
    .line 1835
    .line 1836
    move-result-object v2

    .line 1837
    move-object/from16 v16, v2

    .line 1838
    .line 1839
    goto :goto_1b

    .line 1840
    :pswitch_42
    sget-object v3, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1841
    .line 1842
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1843
    .line 1844
    .line 1845
    move-result-object v2

    .line 1846
    move-object v15, v2

    .line 1847
    goto :goto_1b

    .line 1848
    :pswitch_43
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v2

    .line 1852
    move-object v14, v2

    .line 1853
    goto :goto_1b

    .line 1854
    :pswitch_44
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1855
    .line 1856
    .line 1857
    move-result-wide v2

    .line 1858
    move-wide v12, v2

    .line 1859
    goto :goto_1b

    .line 1860
    :pswitch_45
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1861
    .line 1862
    .line 1863
    move-result-object v2

    .line 1864
    move-object v11, v2

    .line 1865
    goto :goto_1b

    .line 1866
    :pswitch_46
    sget-object v3, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1867
    .line 1868
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1869
    .line 1870
    .line 1871
    move-result-object v2

    .line 1872
    check-cast v2, Landroid/net/Uri;

    .line 1873
    .line 1874
    move-object v10, v2

    .line 1875
    goto :goto_1b

    .line 1876
    :pswitch_47
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v2

    .line 1880
    move-object v9, v2

    .line 1881
    goto :goto_1b

    .line 1882
    :pswitch_48
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v2

    .line 1886
    move-object v8, v2

    .line 1887
    goto :goto_1b

    .line 1888
    :pswitch_49
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1889
    .line 1890
    .line 1891
    move-result-object v2

    .line 1892
    move-object v7, v2

    .line 1893
    goto :goto_1b

    .line 1894
    :pswitch_4a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v2

    .line 1898
    move-object v6, v2

    .line 1899
    goto :goto_1b

    .line 1900
    :cond_5f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1901
    .line 1902
    .line 1903
    new-instance v5, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 1904
    .line 1905
    invoke-direct/range {v5 .. v17}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V

    .line 1906
    .line 1907
    .line 1908
    return-object v5

    .line 1909
    :pswitch_4b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1910
    .line 1911
    .line 1912
    move-result v0

    .line 1913
    const/4 v2, 0x0

    .line 1914
    const/4 v3, 0x0

    .line 1915
    const/4 v4, 0x0

    .line 1916
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1917
    .line 1918
    .line 1919
    move-result v5

    .line 1920
    if-ge v5, v0, :cond_63

    .line 1921
    .line 1922
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1923
    .line 1924
    .line 1925
    move-result v5

    .line 1926
    int-to-char v6, v5

    .line 1927
    const/4 v7, 0x1

    .line 1928
    if-eq v6, v7, :cond_62

    .line 1929
    .line 1930
    const/4 v7, 0x2

    .line 1931
    if-eq v6, v7, :cond_61

    .line 1932
    .line 1933
    const/4 v7, 0x3

    .line 1934
    if-eq v6, v7, :cond_60

    .line 1935
    .line 1936
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1937
    .line 1938
    .line 1939
    goto :goto_1c

    .line 1940
    :cond_60
    sget-object v2, Landroid/content/Intent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1941
    .line 1942
    invoke-static {v1, v5, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v2

    .line 1946
    check-cast v2, Landroid/content/Intent;

    .line 1947
    .line 1948
    goto :goto_1c

    .line 1949
    :cond_61
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1950
    .line 1951
    .line 1952
    move-result v4

    .line 1953
    goto :goto_1c

    .line 1954
    :cond_62
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1955
    .line 1956
    .line 1957
    move-result v3

    .line 1958
    goto :goto_1c

    .line 1959
    :cond_63
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1960
    .line 1961
    .line 1962
    new-instance v0, Lcom/google/android/gms/signin/internal/zaa;

    .line 1963
    .line 1964
    invoke-direct {v0, v3, v4, v2}, Lcom/google/android/gms/signin/internal/zaa;-><init>(IILandroid/content/Intent;)V

    .line 1965
    .line 1966
    .line 1967
    return-object v0

    .line 1968
    :pswitch_4c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1969
    .line 1970
    .line 1971
    move-result v0

    .line 1972
    const/4 v2, 0x0

    .line 1973
    const/4 v3, 0x0

    .line 1974
    :goto_1d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1975
    .line 1976
    .line 1977
    move-result v4

    .line 1978
    if-ge v4, v0, :cond_66

    .line 1979
    .line 1980
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1981
    .line 1982
    .line 1983
    move-result v4

    .line 1984
    int-to-char v5, v4

    .line 1985
    const/4 v6, 0x1

    .line 1986
    if-eq v5, v6, :cond_65

    .line 1987
    .line 1988
    const/4 v6, 0x2

    .line 1989
    if-eq v5, v6, :cond_64

    .line 1990
    .line 1991
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1992
    .line 1993
    .line 1994
    goto :goto_1d

    .line 1995
    :cond_64
    sget-object v2, Lcom/google/android/gms/common/server/converter/StringToIntConverter;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1996
    .line 1997
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1998
    .line 1999
    .line 2000
    move-result-object v2

    .line 2001
    check-cast v2, Lcom/google/android/gms/common/server/converter/StringToIntConverter;

    .line 2002
    .line 2003
    goto :goto_1d

    .line 2004
    :cond_65
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2005
    .line 2006
    .line 2007
    move-result v3

    .line 2008
    goto :goto_1d

    .line 2009
    :cond_66
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2010
    .line 2011
    .line 2012
    new-instance v0, Lcom/google/android/gms/common/server/converter/zaa;

    .line 2013
    .line 2014
    invoke-direct {v0, v3, v2}, Lcom/google/android/gms/common/server/converter/zaa;-><init>(ILcom/google/android/gms/common/server/converter/StringToIntConverter;)V

    .line 2015
    .line 2016
    .line 2017
    return-object v0

    .line 2018
    :pswitch_4d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2019
    .line 2020
    .line 2021
    move-result v0

    .line 2022
    const/4 v2, 0x0

    .line 2023
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2024
    .line 2025
    .line 2026
    move-result v3

    .line 2027
    if-ge v3, v0, :cond_68

    .line 2028
    .line 2029
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2030
    .line 2031
    .line 2032
    move-result v3

    .line 2033
    int-to-char v4, v3

    .line 2034
    const/4 v5, 0x1

    .line 2035
    if-eq v4, v5, :cond_67

    .line 2036
    .line 2037
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2038
    .line 2039
    .line 2040
    goto :goto_1e

    .line 2041
    :cond_67
    sget-object v2, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2042
    .line 2043
    invoke-static {v1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2044
    .line 2045
    .line 2046
    move-result-object v2

    .line 2047
    check-cast v2, Landroid/app/PendingIntent;

    .line 2048
    .line 2049
    goto :goto_1e

    .line 2050
    :cond_68
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2051
    .line 2052
    .line 2053
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/ModuleInstallIntentResponse;

    .line 2054
    .line 2055
    invoke-direct {v0, v2}, Lcom/google/android/gms/common/moduleinstall/ModuleInstallIntentResponse;-><init>(Landroid/app/PendingIntent;)V

    .line 2056
    .line 2057
    .line 2058
    return-object v0

    .line 2059
    :pswitch_4e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2060
    .line 2061
    .line 2062
    move-result v0

    .line 2063
    const/4 v2, 0x0

    .line 2064
    const/4 v3, 0x0

    .line 2065
    :goto_1f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2066
    .line 2067
    .line 2068
    move-result v4

    .line 2069
    if-ge v4, v0, :cond_6b

    .line 2070
    .line 2071
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2072
    .line 2073
    .line 2074
    move-result v4

    .line 2075
    int-to-char v5, v4

    .line 2076
    const/4 v6, 0x1

    .line 2077
    if-eq v5, v6, :cond_6a

    .line 2078
    .line 2079
    const/4 v6, 0x2

    .line 2080
    if-eq v5, v6, :cond_69

    .line 2081
    .line 2082
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2083
    .line 2084
    .line 2085
    goto :goto_1f

    .line 2086
    :cond_69
    sget-object v2, Lcom/google/android/gms/common/internal/MethodInvocation;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2087
    .line 2088
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2089
    .line 2090
    .line 2091
    move-result-object v2

    .line 2092
    goto :goto_1f

    .line 2093
    :cond_6a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2094
    .line 2095
    .line 2096
    move-result v3

    .line 2097
    goto :goto_1f

    .line 2098
    :cond_6b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2099
    .line 2100
    .line 2101
    new-instance v0, Lcom/google/android/gms/common/internal/TelemetryData;

    .line 2102
    .line 2103
    invoke-direct {v0, v3, v2}, Lcom/google/android/gms/common/internal/TelemetryData;-><init>(ILjava/util/List;)V

    .line 2104
    .line 2105
    .line 2106
    return-object v0

    .line 2107
    :pswitch_4f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2108
    .line 2109
    .line 2110
    move-result v0

    .line 2111
    const/4 v2, 0x0

    .line 2112
    const/4 v3, 0x0

    .line 2113
    const/4 v4, 0x0

    .line 2114
    :goto_20
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2115
    .line 2116
    .line 2117
    move-result v5

    .line 2118
    if-ge v5, v0, :cond_6f

    .line 2119
    .line 2120
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2121
    .line 2122
    .line 2123
    move-result v5

    .line 2124
    int-to-char v6, v5

    .line 2125
    const/4 v7, 0x1

    .line 2126
    if-eq v6, v7, :cond_6e

    .line 2127
    .line 2128
    const/4 v7, 0x2

    .line 2129
    if-eq v6, v7, :cond_6d

    .line 2130
    .line 2131
    const/4 v7, 0x3

    .line 2132
    if-eq v6, v7, :cond_6c

    .line 2133
    .line 2134
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2135
    .line 2136
    .line 2137
    goto :goto_20

    .line 2138
    :cond_6c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 2139
    .line 2140
    .line 2141
    move-result-object v2

    .line 2142
    goto :goto_20

    .line 2143
    :cond_6d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2144
    .line 2145
    .line 2146
    move-result v4

    .line 2147
    goto :goto_20

    .line 2148
    :cond_6e
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2149
    .line 2150
    .line 2151
    move-result v3

    .line 2152
    goto :goto_20

    .line 2153
    :cond_6f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2154
    .line 2155
    .line 2156
    new-instance v0, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;

    .line 2157
    .line 2158
    invoke-direct {v0, v3, v4, v2}, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;-><init>(IILandroid/os/Bundle;)V

    .line 2159
    .line 2160
    .line 2161
    return-object v0

    .line 2162
    :pswitch_50
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2163
    .line 2164
    .line 2165
    move-result v0

    .line 2166
    const/4 v2, 0x0

    .line 2167
    const/4 v3, 0x0

    .line 2168
    move-object v4, v3

    .line 2169
    const/4 v3, 0x0

    .line 2170
    :goto_21
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2171
    .line 2172
    .line 2173
    move-result v5

    .line 2174
    if-ge v5, v0, :cond_73

    .line 2175
    .line 2176
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2177
    .line 2178
    .line 2179
    move-result v5

    .line 2180
    int-to-char v6, v5

    .line 2181
    const/4 v7, 0x1

    .line 2182
    if-eq v6, v7, :cond_72

    .line 2183
    .line 2184
    const/4 v7, 0x2

    .line 2185
    if-eq v6, v7, :cond_71

    .line 2186
    .line 2187
    const/4 v7, 0x3

    .line 2188
    if-eq v6, v7, :cond_70

    .line 2189
    .line 2190
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2191
    .line 2192
    .line 2193
    goto :goto_21

    .line 2194
    :cond_70
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2195
    .line 2196
    .line 2197
    move-result v3

    .line 2198
    goto :goto_21

    .line 2199
    :cond_71
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2200
    .line 2201
    .line 2202
    move-result-object v4

    .line 2203
    goto :goto_21

    .line 2204
    :cond_72
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2205
    .line 2206
    .line 2207
    move-result v2

    .line 2208
    goto :goto_21

    .line 2209
    :cond_73
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2210
    .line 2211
    .line 2212
    new-instance v0, Lcom/google/android/gms/common/server/FavaDiagnosticsEntity;

    .line 2213
    .line 2214
    invoke-direct {v0, v4, v2, v3}, Lcom/google/android/gms/common/server/FavaDiagnosticsEntity;-><init>(Ljava/lang/String;II)V

    .line 2215
    .line 2216
    .line 2217
    return-object v0

    .line 2218
    nop

    .line 2219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_11
        :pswitch_10
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_0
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
    :pswitch_data_2
    .packed-switch 0x2
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch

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
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
    .end packed-switch

    .line 2338
    .line 2339
    .line 2340
    .line 2341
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
    :pswitch_data_4
    .packed-switch 0x1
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
    .end packed-switch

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
    :pswitch_data_5
    .packed-switch 0x2
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/jc2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/common/stats/WakeLockEvent;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/common/ConnectionResult;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/location/places/PlaceReport;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zax;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zav;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zat;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/SafeParcelResponse;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/zal;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/zan;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zak;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/common/server/response/zam;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zai;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zag;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/common/images/WebImage;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/common/server/converter/zac;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/common/server/converter/StringToIntConverter;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleInstallStatusUpdate;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Lcom/google/android/gms/common/data/DataHolder;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/internal/ApiFeatureRequest;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleInstallResponse;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/signin/internal/zaa;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/common/server/converter/zaa;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleInstallIntentResponse;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lcom/google/android/gms/common/internal/TelemetryData;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/google/android/gms/common/server/FavaDiagnosticsEntity;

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
