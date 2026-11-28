.class public final Lׅ/rd2;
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
    iput p1, p0, Lׅ/rd2;->В:I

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
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/rd2;->В:I

    .line 6
    .line 7
    const-wide v5, 0x7fffffffffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    const-wide/16 v7, -0x1

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const-string v10, ""

    .line 16
    .line 17
    const/4 v11, 0x5

    .line 18
    const-wide/16 v12, 0x0

    .line 19
    .line 20
    const/4 v14, 0x4

    .line 21
    const/4 v15, 0x3

    .line 22
    const/4 v3, 0x1

    .line 23
    const/4 v4, 0x2

    .line 24
    const/16 v19, 0x0

    .line 25
    .line 26
    packed-switch v2, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    move-wide/from16 v22, v12

    .line 34
    .line 35
    move-object/from16 v3, v19

    .line 36
    .line 37
    move-object/from16 v21, v3

    .line 38
    .line 39
    move-object/from16 v24, v21

    .line 40
    .line 41
    move-object/from16 v25, v24

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-ge v5, v2, :cond_6

    .line 48
    .line 49
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    int-to-char v6, v5

    .line 54
    if-eq v6, v4, :cond_5

    .line 55
    .line 56
    if-eq v6, v15, :cond_4

    .line 57
    .line 58
    if-eq v6, v14, :cond_2

    .line 59
    .line 60
    if-eq v6, v11, :cond_1

    .line 61
    .line 62
    const/4 v7, 0x6

    .line 63
    if-eq v6, v7, :cond_0

    .line 64
    .line 65
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v25

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-nez v5, :cond_3

    .line 84
    .line 85
    move-object/from16 v24, v19

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    invoke-static {v1, v5, v14}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    move-object/from16 v24, v5

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 103
    .line 104
    .line 105
    move-result-wide v5

    .line 106
    move-wide/from16 v22, v5

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_5
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v21

    .line 113
    goto :goto_0

    .line 114
    :cond_6
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 115
    .line 116
    .line 117
    new-instance v20, Lcom/google/android/gms/cast/MediaError;

    .line 118
    .line 119
    sget-object v1, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 120
    .line 121
    if-nez v3, :cond_7

    .line 122
    .line 123
    :catch_0
    move-object/from16 v26, v19

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_7
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 127
    .line 128
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    .line 130
    .line 131
    move-object/from16 v26, v1

    .line 132
    .line 133
    :goto_1
    invoke-direct/range {v20 .. v26}, Lcom/google/android/gms/cast/MediaError;-><init>(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 134
    .line 135
    .line 136
    return-object v20

    .line 137
    :pswitch_0
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    move-wide/from16 v23, v12

    .line 142
    .line 143
    move-wide/from16 v25, v23

    .line 144
    .line 145
    const/16 v20, 0x0

    .line 146
    .line 147
    const/16 v21, 0x0

    .line 148
    .line 149
    const/16 v22, 0x0

    .line 150
    .line 151
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-ge v5, v2, :cond_d

    .line 156
    .line 157
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    int-to-char v6, v5

    .line 162
    if-eq v6, v3, :cond_c

    .line 163
    .line 164
    if-eq v6, v4, :cond_b

    .line 165
    .line 166
    if-eq v6, v15, :cond_a

    .line 167
    .line 168
    if-eq v6, v14, :cond_9

    .line 169
    .line 170
    if-eq v6, v11, :cond_8

    .line 171
    .line 172
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_8
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    move/from16 v22, v5

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_9
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    move/from16 v21, v5

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_a
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    move/from16 v20, v5

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_b
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 198
    .line 199
    .line 200
    move-result-wide v5

    .line 201
    move-wide/from16 v25, v5

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 205
    .line 206
    .line 207
    move-result-wide v5

    .line 208
    move-wide/from16 v23, v5

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 212
    .line 213
    .line 214
    new-instance v19, Lcom/google/android/gms/location/SleepSegmentEvent;

    .line 215
    .line 216
    invoke-direct/range {v19 .. v26}, Lcom/google/android/gms/location/SleepSegmentEvent;-><init>(IIIJJ)V

    .line 217
    .line 218
    .line 219
    return-object v19

    .line 220
    :pswitch_1
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    move-object/from16 v6, v19

    .line 225
    .line 226
    move-object v7, v6

    .line 227
    const/4 v3, 0x0

    .line 228
    const/4 v5, 0x0

    .line 229
    :goto_3
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 230
    .line 231
    .line 232
    move-result v8

    .line 233
    if-ge v8, v2, :cond_12

    .line 234
    .line 235
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    int-to-char v9, v8

    .line 240
    if-eq v9, v4, :cond_11

    .line 241
    .line 242
    if-eq v9, v15, :cond_10

    .line 243
    .line 244
    if-eq v9, v14, :cond_f

    .line 245
    .line 246
    if-eq v9, v11, :cond_e

    .line 247
    .line 248
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 249
    .line 250
    .line 251
    goto :goto_3

    .line 252
    :cond_e
    sget-object v7, Lcom/google/android/gms/cast/CredentialsData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 253
    .line 254
    invoke-static {v1, v8, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    check-cast v7, Lcom/google/android/gms/cast/CredentialsData;

    .line 259
    .line 260
    goto :goto_3

    .line 261
    :cond_f
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    goto :goto_3

    .line 266
    :cond_10
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    goto :goto_3

    .line 271
    :cond_11
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    goto :goto_3

    .line 276
    :cond_12
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 277
    .line 278
    .line 279
    new-instance v1, Lcom/google/android/gms/cast/LaunchOptions;

    .line 280
    .line 281
    invoke-direct {v1, v3, v6, v5, v7}, Lcom/google/android/gms/cast/LaunchOptions;-><init>(ZLjava/lang/String;ZLcom/google/android/gms/cast/CredentialsData;)V

    .line 282
    .line 283
    .line 284
    return-object v1

    .line 285
    :pswitch_2
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    const/4 v4, 0x0

    .line 290
    const/4 v5, 0x0

    .line 291
    const/4 v6, 0x0

    .line 292
    const/4 v7, 0x0

    .line 293
    const/4 v8, 0x0

    .line 294
    const/4 v9, 0x0

    .line 295
    const/4 v10, 0x0

    .line 296
    const/4 v11, 0x0

    .line 297
    const/4 v12, 0x0

    .line 298
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    if-ge v3, v2, :cond_13

    .line 303
    .line 304
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    int-to-char v13, v3

    .line 309
    packed-switch v13, :pswitch_data_1

    .line 310
    .line 311
    .line 312
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 313
    .line 314
    .line 315
    goto :goto_4

    .line 316
    :pswitch_3
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    move v12, v3

    .line 321
    goto :goto_4

    .line 322
    :pswitch_4
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 323
    .line 324
    .line 325
    move-result v3

    .line 326
    move v11, v3

    .line 327
    goto :goto_4

    .line 328
    :pswitch_5
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    move v10, v3

    .line 333
    goto :goto_4

    .line 334
    :pswitch_6
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    move v9, v3

    .line 339
    goto :goto_4

    .line 340
    :pswitch_7
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    move v8, v3

    .line 345
    goto :goto_4

    .line 346
    :pswitch_8
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    move v7, v3

    .line 351
    goto :goto_4

    .line 352
    :pswitch_9
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    move v6, v3

    .line 357
    goto :goto_4

    .line 358
    :pswitch_a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    move v5, v3

    .line 363
    goto :goto_4

    .line 364
    :pswitch_b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    move v4, v3

    .line 369
    goto :goto_4

    .line 370
    :cond_13
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 371
    .line 372
    .line 373
    new-instance v3, Lcom/google/android/gms/location/SleepClassifyEvent;

    .line 374
    .line 375
    invoke-direct/range {v3 .. v12}, Lcom/google/android/gms/location/SleepClassifyEvent;-><init>(IIIIIIIZI)V

    .line 376
    .line 377
    .line 378
    return-object v3

    .line 379
    :pswitch_c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    const/4 v3, 0x0

    .line 384
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 385
    .line 386
    .line 387
    move-result v5

    .line 388
    if-ge v5, v2, :cond_15

    .line 389
    .line 390
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    int-to-char v6, v5

    .line 395
    if-eq v6, v4, :cond_14

    .line 396
    .line 397
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 398
    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_14
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 402
    .line 403
    .line 404
    move-result v3

    .line 405
    goto :goto_5

    .line 406
    :cond_15
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 407
    .line 408
    .line 409
    new-instance v1, Lcom/google/android/gms/cast/zzbs;

    .line 410
    .line 411
    invoke-direct {v1, v3}, Lcom/google/android/gms/cast/zzbs;-><init>(I)V

    .line 412
    .line 413
    .line 414
    return-object v1

    .line 415
    :pswitch_d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    move-object/from16 v5, v19

    .line 420
    .line 421
    move-object v6, v5

    .line 422
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 423
    .line 424
    .line 425
    move-result v7

    .line 426
    if-ge v7, v2, :cond_19

    .line 427
    .line 428
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    int-to-char v8, v7

    .line 433
    if-eq v8, v3, :cond_18

    .line 434
    .line 435
    if-eq v8, v4, :cond_17

    .line 436
    .line 437
    if-eq v8, v15, :cond_16

    .line 438
    .line 439
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 440
    .line 441
    .line 442
    goto :goto_6

    .line 443
    :cond_16
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v7

    .line 447
    move-object v10, v7

    .line 448
    goto :goto_6

    .line 449
    :cond_17
    sget-object v6, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 450
    .line 451
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    check-cast v6, Landroid/app/PendingIntent;

    .line 456
    .line 457
    goto :goto_6

    .line 458
    :cond_18
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    goto :goto_6

    .line 463
    :cond_19
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 464
    .line 465
    .line 466
    new-instance v1, Lcom/google/android/gms/location/zzbq;

    .line 467
    .line 468
    invoke-direct {v1, v5, v6, v10}, Lcom/google/android/gms/location/zzbq;-><init>(Ljava/util/ArrayList;Landroid/app/PendingIntent;Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    return-object v1

    .line 472
    :pswitch_e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    move-wide/from16 v17, v7

    .line 477
    .line 478
    move-wide/from16 v21, v17

    .line 479
    .line 480
    const/16 v19, 0x1

    .line 481
    .line 482
    const/16 v20, 0x1

    .line 483
    .line 484
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 485
    .line 486
    .line 487
    move-result v5

    .line 488
    if-ge v5, v2, :cond_1e

    .line 489
    .line 490
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 491
    .line 492
    .line 493
    move-result v5

    .line 494
    int-to-char v6, v5

    .line 495
    if-eq v6, v3, :cond_1d

    .line 496
    .line 497
    if-eq v6, v4, :cond_1c

    .line 498
    .line 499
    if-eq v6, v15, :cond_1b

    .line 500
    .line 501
    if-eq v6, v14, :cond_1a

    .line 502
    .line 503
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 504
    .line 505
    .line 506
    goto :goto_7

    .line 507
    :cond_1a
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 508
    .line 509
    .line 510
    move-result-wide v5

    .line 511
    move-wide/from16 v21, v5

    .line 512
    .line 513
    goto :goto_7

    .line 514
    :cond_1b
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 515
    .line 516
    .line 517
    move-result-wide v5

    .line 518
    move-wide/from16 v17, v5

    .line 519
    .line 520
    goto :goto_7

    .line 521
    :cond_1c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 522
    .line 523
    .line 524
    move-result v20

    .line 525
    goto :goto_7

    .line 526
    :cond_1d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 527
    .line 528
    .line 529
    move-result v19

    .line 530
    goto :goto_7

    .line 531
    :cond_1e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 532
    .line 533
    .line 534
    new-instance v16, Lcom/google/android/gms/location/zzbo;

    .line 535
    .line 536
    invoke-direct/range {v16 .. v22}, Lcom/google/android/gms/location/zzbo;-><init>(JIIJ)V

    .line 537
    .line 538
    .line 539
    return-object v16

    .line 540
    :pswitch_f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 541
    .line 542
    .line 543
    move-result v2

    .line 544
    const/4 v4, 0x0

    .line 545
    const/4 v5, 0x0

    .line 546
    const/4 v6, 0x0

    .line 547
    const/4 v7, 0x0

    .line 548
    const/4 v8, 0x0

    .line 549
    const/4 v9, 0x0

    .line 550
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    if-ge v3, v2, :cond_1f

    .line 555
    .line 556
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 557
    .line 558
    .line 559
    move-result v3

    .line 560
    int-to-char v10, v3

    .line 561
    packed-switch v10, :pswitch_data_2

    .line 562
    .line 563
    .line 564
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 565
    .line 566
    .line 567
    goto :goto_8

    .line 568
    :pswitch_10
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 569
    .line 570
    .line 571
    move-result v3

    .line 572
    move v9, v3

    .line 573
    goto :goto_8

    .line 574
    :pswitch_11
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 575
    .line 576
    .line 577
    move-result v3

    .line 578
    move v8, v3

    .line 579
    goto :goto_8

    .line 580
    :pswitch_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 581
    .line 582
    .line 583
    move-result v3

    .line 584
    move v7, v3

    .line 585
    goto :goto_8

    .line 586
    :pswitch_13
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 587
    .line 588
    .line 589
    move-result v3

    .line 590
    move v6, v3

    .line 591
    goto :goto_8

    .line 592
    :pswitch_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 593
    .line 594
    .line 595
    move-result v3

    .line 596
    move v5, v3

    .line 597
    goto :goto_8

    .line 598
    :pswitch_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 599
    .line 600
    .line 601
    move-result v3

    .line 602
    move v4, v3

    .line 603
    goto :goto_8

    .line 604
    :cond_1f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 605
    .line 606
    .line 607
    new-instance v3, Lcom/google/android/gms/location/LocationSettingsStates;

    .line 608
    .line 609
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/location/LocationSettingsStates;-><init>(ZZZZZZ)V

    .line 610
    .line 611
    .line 612
    return-object v3

    .line 613
    :pswitch_16
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 614
    .line 615
    .line 616
    move-result v2

    .line 617
    move-object/from16 v5, v19

    .line 618
    .line 619
    move-object v6, v5

    .line 620
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 621
    .line 622
    .line 623
    move-result v7

    .line 624
    if-ge v7, v2, :cond_22

    .line 625
    .line 626
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 627
    .line 628
    .line 629
    move-result v7

    .line 630
    int-to-char v8, v7

    .line 631
    if-eq v8, v3, :cond_21

    .line 632
    .line 633
    if-eq v8, v4, :cond_20

    .line 634
    .line 635
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 636
    .line 637
    .line 638
    goto :goto_9

    .line 639
    :cond_20
    sget-object v6, Lcom/google/android/gms/location/LocationSettingsStates;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 640
    .line 641
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 642
    .line 643
    .line 644
    move-result-object v6

    .line 645
    check-cast v6, Lcom/google/android/gms/location/LocationSettingsStates;

    .line 646
    .line 647
    goto :goto_9

    .line 648
    :cond_21
    sget-object v5, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 649
    .line 650
    invoke-static {v1, v7, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 651
    .line 652
    .line 653
    move-result-object v5

    .line 654
    check-cast v5, Lcom/google/android/gms/common/api/Status;

    .line 655
    .line 656
    goto :goto_9

    .line 657
    :cond_22
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 658
    .line 659
    .line 660
    new-instance v1, Lcom/google/android/gms/location/LocationSettingsResult;

    .line 661
    .line 662
    invoke-direct {v1, v5, v6}, Lcom/google/android/gms/location/LocationSettingsResult;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/location/LocationSettingsStates;)V

    .line 663
    .line 664
    .line 665
    return-object v1

    .line 666
    :pswitch_17
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 667
    .line 668
    .line 669
    move-result v2

    .line 670
    move-object/from16 v7, v19

    .line 671
    .line 672
    move-object v8, v7

    .line 673
    const/4 v5, 0x0

    .line 674
    const/4 v6, 0x0

    .line 675
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 676
    .line 677
    .line 678
    move-result v9

    .line 679
    if-ge v9, v2, :cond_27

    .line 680
    .line 681
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 682
    .line 683
    .line 684
    move-result v9

    .line 685
    int-to-char v10, v9

    .line 686
    if-eq v10, v3, :cond_26

    .line 687
    .line 688
    if-eq v10, v4, :cond_25

    .line 689
    .line 690
    if-eq v10, v15, :cond_24

    .line 691
    .line 692
    if-eq v10, v11, :cond_23

    .line 693
    .line 694
    invoke-static {v9, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 695
    .line 696
    .line 697
    goto :goto_a

    .line 698
    :cond_23
    sget-object v8, Lcom/google/android/gms/location/zzbj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 699
    .line 700
    invoke-static {v1, v9, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 701
    .line 702
    .line 703
    move-result-object v8

    .line 704
    check-cast v8, Lcom/google/android/gms/location/zzbj;

    .line 705
    .line 706
    goto :goto_a

    .line 707
    :cond_24
    invoke-static {v9, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 708
    .line 709
    .line 710
    move-result v6

    .line 711
    goto :goto_a

    .line 712
    :cond_25
    invoke-static {v9, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 713
    .line 714
    .line 715
    move-result v5

    .line 716
    goto :goto_a

    .line 717
    :cond_26
    sget-object v7, Lcom/google/android/gms/location/LocationRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 718
    .line 719
    invoke-static {v1, v9, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 720
    .line 721
    .line 722
    move-result-object v7

    .line 723
    goto :goto_a

    .line 724
    :cond_27
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 725
    .line 726
    .line 727
    new-instance v1, Lcom/google/android/gms/location/LocationSettingsRequest;

    .line 728
    .line 729
    invoke-direct {v1, v7, v5, v6, v8}, Lcom/google/android/gms/location/LocationSettingsRequest;-><init>(Ljava/util/ArrayList;ZZLcom/google/android/gms/location/zzbj;)V

    .line 730
    .line 731
    .line 732
    return-object v1

    .line 733
    :pswitch_18
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 734
    .line 735
    .line 736
    move-result v2

    .line 737
    move-object v5, v10

    .line 738
    move-object v6, v5

    .line 739
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 740
    .line 741
    .line 742
    move-result v7

    .line 743
    if-ge v7, v2, :cond_2b

    .line 744
    .line 745
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 746
    .line 747
    .line 748
    move-result v7

    .line 749
    int-to-char v8, v7

    .line 750
    if-eq v8, v3, :cond_2a

    .line 751
    .line 752
    if-eq v8, v4, :cond_29

    .line 753
    .line 754
    if-eq v8, v11, :cond_28

    .line 755
    .line 756
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 757
    .line 758
    .line 759
    goto :goto_b

    .line 760
    :cond_28
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v7

    .line 764
    move-object v10, v7

    .line 765
    goto :goto_b

    .line 766
    :cond_29
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v6

    .line 770
    goto :goto_b

    .line 771
    :cond_2a
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v5

    .line 775
    goto :goto_b

    .line 776
    :cond_2b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 777
    .line 778
    .line 779
    new-instance v1, Lcom/google/android/gms/location/zzbj;

    .line 780
    .line 781
    invoke-direct {v1, v10, v5, v6}, Lcom/google/android/gms/location/zzbj;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    return-object v1

    .line 785
    :pswitch_19
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 786
    .line 787
    .line 788
    move-result v2

    .line 789
    sget-object v4, Lcom/google/android/gms/location/LocationResult;->A:Ljava/util/List;

    .line 790
    .line 791
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 792
    .line 793
    .line 794
    move-result v5

    .line 795
    if-ge v5, v2, :cond_2d

    .line 796
    .line 797
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 798
    .line 799
    .line 800
    move-result v5

    .line 801
    int-to-char v6, v5

    .line 802
    if-eq v6, v3, :cond_2c

    .line 803
    .line 804
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 805
    .line 806
    .line 807
    goto :goto_c

    .line 808
    :cond_2c
    sget-object v4, Landroid/location/Location;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 809
    .line 810
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 811
    .line 812
    .line 813
    move-result-object v4

    .line 814
    goto :goto_c

    .line 815
    :cond_2d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 816
    .line 817
    .line 818
    new-instance v1, Lcom/google/android/gms/location/LocationResult;

    .line 819
    .line 820
    invoke-direct {v1, v4}, Lcom/google/android/gms/location/LocationResult;-><init>(Ljava/util/List;)V

    .line 821
    .line 822
    .line 823
    return-object v1

    .line 824
    :pswitch_1a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 825
    .line 826
    .line 827
    move-result v2

    .line 828
    const/16 v3, 0x66

    .line 829
    .line 830
    const-wide/32 v7, 0x36ee80

    .line 831
    .line 832
    .line 833
    const-wide/32 v10, 0x927c0

    .line 834
    .line 835
    .line 836
    const v4, 0x7fffffff

    .line 837
    .line 838
    .line 839
    move-wide v14, v12

    .line 840
    const/4 v4, 0x0

    .line 841
    move-wide v12, v10

    .line 842
    const/4 v11, 0x0

    .line 843
    move-wide v9, v7

    .line 844
    move-wide v7, v5

    .line 845
    const v5, 0x7fffffff

    .line 846
    .line 847
    .line 848
    const/4 v6, 0x0

    .line 849
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 850
    .line 851
    .line 852
    move-result v0

    .line 853
    if-ge v0, v2, :cond_2e

    .line 854
    .line 855
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 856
    .line 857
    .line 858
    move-result v0

    .line 859
    move/from16 v16, v6

    .line 860
    .line 861
    int-to-char v6, v0

    .line 862
    packed-switch v6, :pswitch_data_3

    .line 863
    .line 864
    .line 865
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 866
    .line 867
    .line 868
    :goto_e
    move/from16 v6, v16

    .line 869
    .line 870
    goto :goto_d

    .line 871
    :pswitch_1b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 872
    .line 873
    .line 874
    move-result v0

    .line 875
    move v6, v0

    .line 876
    goto :goto_d

    .line 877
    :pswitch_1c
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 878
    .line 879
    .line 880
    move-result-wide v14

    .line 881
    goto :goto_e

    .line 882
    :pswitch_1d
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 883
    .line 884
    .line 885
    move-result v0

    .line 886
    move v11, v0

    .line 887
    goto :goto_e

    .line 888
    :pswitch_1e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 889
    .line 890
    .line 891
    move-result v0

    .line 892
    move v5, v0

    .line 893
    goto :goto_e

    .line 894
    :pswitch_1f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 895
    .line 896
    .line 897
    move-result-wide v6

    .line 898
    move-wide v7, v6

    .line 899
    goto :goto_e

    .line 900
    :pswitch_20
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 901
    .line 902
    .line 903
    move-result v0

    .line 904
    move v4, v0

    .line 905
    goto :goto_e

    .line 906
    :pswitch_21
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 907
    .line 908
    .line 909
    move-result-wide v12

    .line 910
    goto :goto_e

    .line 911
    :pswitch_22
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 912
    .line 913
    .line 914
    move-result-wide v9

    .line 915
    goto :goto_e

    .line 916
    :pswitch_23
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 917
    .line 918
    .line 919
    move-result v0

    .line 920
    move v3, v0

    .line 921
    goto :goto_e

    .line 922
    :cond_2e
    move/from16 v16, v6

    .line 923
    .line 924
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 925
    .line 926
    .line 927
    new-instance v0, Lcom/google/android/gms/location/LocationRequest;

    .line 928
    .line 929
    invoke-direct {v0}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 930
    .line 931
    .line 932
    iput v3, v0, Lcom/google/android/gms/location/LocationRequest;->B:I

    .line 933
    .line 934
    iput-wide v9, v0, Lcom/google/android/gms/location/LocationRequest;->A:J

    .line 935
    .line 936
    iput-wide v12, v0, Lcom/google/android/gms/location/LocationRequest;->X:J

    .line 937
    .line 938
    iput-boolean v4, v0, Lcom/google/android/gms/location/LocationRequest;->x:Z

    .line 939
    .line 940
    iput-wide v7, v0, Lcom/google/android/gms/location/LocationRequest;->y:J

    .line 941
    .line 942
    iput v5, v0, Lcom/google/android/gms/location/LocationRequest;->K:I

    .line 943
    .line 944
    iput v11, v0, Lcom/google/android/gms/location/LocationRequest;->H:F

    .line 945
    .line 946
    iput-wide v14, v0, Lcom/google/android/gms/location/LocationRequest;->Р:J

    .line 947
    .line 948
    iput-boolean v6, v0, Lcom/google/android/gms/location/LocationRequest;->P:Z

    .line 949
    .line 950
    return-object v0

    .line 951
    :pswitch_24
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 952
    .line 953
    .line 954
    move-result v0

    .line 955
    const/4 v2, -0x1

    .line 956
    move-wide/from16 v29, v12

    .line 957
    .line 958
    move-object/from16 v21, v19

    .line 959
    .line 960
    const/16 v22, 0x0

    .line 961
    .line 962
    const/16 v23, 0x0

    .line 963
    .line 964
    const-wide/16 v24, 0x0

    .line 965
    .line 966
    const-wide/16 v26, 0x0

    .line 967
    .line 968
    const/16 v28, 0x0

    .line 969
    .line 970
    const/16 v31, 0x0

    .line 971
    .line 972
    const/16 v32, -0x1

    .line 973
    .line 974
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 975
    .line 976
    .line 977
    move-result v2

    .line 978
    if-ge v2, v0, :cond_2f

    .line 979
    .line 980
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 981
    .line 982
    .line 983
    move-result v2

    .line 984
    int-to-char v3, v2

    .line 985
    packed-switch v3, :pswitch_data_4

    .line 986
    .line 987
    .line 988
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 989
    .line 990
    .line 991
    goto :goto_f

    .line 992
    :pswitch_25
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 993
    .line 994
    .line 995
    move-result v2

    .line 996
    move/from16 v32, v2

    .line 997
    .line 998
    goto :goto_f

    .line 999
    :pswitch_26
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1000
    .line 1001
    .line 1002
    move-result v2

    .line 1003
    move/from16 v31, v2

    .line 1004
    .line 1005
    goto :goto_f

    .line 1006
    :pswitch_27
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1007
    .line 1008
    .line 1009
    move-result v2

    .line 1010
    move/from16 v22, v2

    .line 1011
    .line 1012
    goto :goto_f

    .line 1013
    :pswitch_28
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1014
    .line 1015
    .line 1016
    move-result v2

    .line 1017
    move/from16 v28, v2

    .line 1018
    .line 1019
    goto :goto_f

    .line 1020
    :pswitch_29
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1021
    .line 1022
    .line 1023
    move-result-wide v2

    .line 1024
    move-wide/from16 v26, v2

    .line 1025
    .line 1026
    goto :goto_f

    .line 1027
    :pswitch_2a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1028
    .line 1029
    .line 1030
    move-result-wide v2

    .line 1031
    move-wide/from16 v24, v2

    .line 1032
    .line 1033
    goto :goto_f

    .line 1034
    :pswitch_2b
    invoke-static {v1, v2, v14}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->C(Landroid/os/Parcel;II)V

    .line 1035
    .line 1036
    .line 1037
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1038
    .line 1039
    .line 1040
    move-result v2

    .line 1041
    int-to-short v2, v2

    .line 1042
    move/from16 v23, v2

    .line 1043
    .line 1044
    goto :goto_f

    .line 1045
    :pswitch_2c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1046
    .line 1047
    .line 1048
    move-result-wide v2

    .line 1049
    move-wide/from16 v29, v2

    .line 1050
    .line 1051
    goto :goto_f

    .line 1052
    :pswitch_2d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v2

    .line 1056
    move-object/from16 v21, v2

    .line 1057
    .line 1058
    goto :goto_f

    .line 1059
    :cond_2f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1060
    .line 1061
    .line 1062
    new-instance v20, Lcom/google/android/gms/internal/location/zzbe;

    .line 1063
    .line 1064
    invoke-direct/range {v20 .. v32}, Lcom/google/android/gms/internal/location/zzbe;-><init>(Ljava/lang/String;ISDDFJII)V

    .line 1065
    .line 1066
    .line 1067
    return-object v20

    .line 1068
    :pswitch_2e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1069
    .line 1070
    .line 1071
    move-result v0

    .line 1072
    const/16 v2, 0x3e8

    .line 1073
    .line 1074
    move-object/from16 v5, v19

    .line 1075
    .line 1076
    const/4 v6, 0x1

    .line 1077
    const/4 v7, 0x1

    .line 1078
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1079
    .line 1080
    .line 1081
    move-result v8

    .line 1082
    if-ge v8, v0, :cond_35

    .line 1083
    .line 1084
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1085
    .line 1086
    .line 1087
    move-result v8

    .line 1088
    int-to-char v9, v8

    .line 1089
    if-eq v9, v3, :cond_34

    .line 1090
    .line 1091
    if-eq v9, v4, :cond_33

    .line 1092
    .line 1093
    if-eq v9, v15, :cond_32

    .line 1094
    .line 1095
    if-eq v9, v14, :cond_31

    .line 1096
    .line 1097
    if-eq v9, v11, :cond_30

    .line 1098
    .line 1099
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1100
    .line 1101
    .line 1102
    goto :goto_10

    .line 1103
    :cond_30
    sget-object v5, Lcom/google/android/gms/location/zzbo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1104
    .line 1105
    invoke-static {v1, v8, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v5

    .line 1109
    check-cast v5, [Lcom/google/android/gms/location/zzbo;

    .line 1110
    .line 1111
    goto :goto_10

    .line 1112
    :cond_31
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1113
    .line 1114
    .line 1115
    move-result v2

    .line 1116
    goto :goto_10

    .line 1117
    :cond_32
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1118
    .line 1119
    .line 1120
    move-result-wide v8

    .line 1121
    move-wide v12, v8

    .line 1122
    goto :goto_10

    .line 1123
    :cond_33
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1124
    .line 1125
    .line 1126
    move-result v7

    .line 1127
    goto :goto_10

    .line 1128
    :cond_34
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1129
    .line 1130
    .line 1131
    move-result v6

    .line 1132
    goto :goto_10

    .line 1133
    :cond_35
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1134
    .line 1135
    .line 1136
    new-instance v0, Lcom/google/android/gms/location/LocationAvailability;

    .line 1137
    .line 1138
    invoke-direct {v0}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1139
    .line 1140
    .line 1141
    iput v2, v0, Lcom/google/android/gms/location/LocationAvailability;->x:I

    .line 1142
    .line 1143
    iput v6, v0, Lcom/google/android/gms/location/LocationAvailability;->B:I

    .line 1144
    .line 1145
    iput v7, v0, Lcom/google/android/gms/location/LocationAvailability;->A:I

    .line 1146
    .line 1147
    iput-wide v12, v0, Lcom/google/android/gms/location/LocationAvailability;->X:J

    .line 1148
    .line 1149
    iput-object v5, v0, Lcom/google/android/gms/location/LocationAvailability;->y:[Lcom/google/android/gms/location/zzbo;

    .line 1150
    .line 1151
    return-object v0

    .line 1152
    :pswitch_2f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1153
    .line 1154
    .line 1155
    move-result v0

    .line 1156
    move-object/from16 v6, v19

    .line 1157
    .line 1158
    move-object v7, v6

    .line 1159
    move-object v8, v7

    .line 1160
    move-object v9, v8

    .line 1161
    move-object v10, v9

    .line 1162
    const/4 v5, 0x1

    .line 1163
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1164
    .line 1165
    .line 1166
    move-result v2

    .line 1167
    if-ge v2, v0, :cond_36

    .line 1168
    .line 1169
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1170
    .line 1171
    .line 1172
    move-result v2

    .line 1173
    int-to-char v3, v2

    .line 1174
    packed-switch v3, :pswitch_data_5

    .line 1175
    .line 1176
    .line 1177
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1178
    .line 1179
    .line 1180
    goto :goto_11

    .line 1181
    :pswitch_30
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v2

    .line 1185
    move-object v10, v2

    .line 1186
    goto :goto_11

    .line 1187
    :pswitch_31
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v2

    .line 1191
    move-object v9, v2

    .line 1192
    goto :goto_11

    .line 1193
    :pswitch_32
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1194
    .line 1195
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v2

    .line 1199
    check-cast v2, Landroid/app/PendingIntent;

    .line 1200
    .line 1201
    move-object v8, v2

    .line 1202
    goto :goto_11

    .line 1203
    :pswitch_33
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v2

    .line 1207
    move-object v7, v2

    .line 1208
    goto :goto_11

    .line 1209
    :pswitch_34
    sget-object v3, Lcom/google/android/gms/internal/location/zzba;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1210
    .line 1211
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v2

    .line 1215
    check-cast v2, Lcom/google/android/gms/internal/location/zzba;

    .line 1216
    .line 1217
    move-object v6, v2

    .line 1218
    goto :goto_11

    .line 1219
    :pswitch_35
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1220
    .line 1221
    .line 1222
    move-result v2

    .line 1223
    move v5, v2

    .line 1224
    goto :goto_11

    .line 1225
    :cond_36
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1226
    .line 1227
    .line 1228
    new-instance v4, Lcom/google/android/gms/internal/location/zzbc;

    .line 1229
    .line 1230
    invoke-direct/range {v4 .. v10}, Lcom/google/android/gms/internal/location/zzbc;-><init>(ILcom/google/android/gms/internal/location/zzba;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 1231
    .line 1232
    .line 1233
    return-object v4

    .line 1234
    :pswitch_36
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1235
    .line 1236
    .line 1237
    move-result v0

    .line 1238
    sget-object v2, Lcom/google/android/gms/internal/location/zzba;->О:Ljava/util/List;

    .line 1239
    .line 1240
    move-object/from16 v22, v2

    .line 1241
    .line 1242
    move-wide/from16 v31, v5

    .line 1243
    .line 1244
    move-object/from16 v21, v19

    .line 1245
    .line 1246
    move-object/from16 v23, v21

    .line 1247
    .line 1248
    move-object/from16 v27, v23

    .line 1249
    .line 1250
    move-object/from16 v30, v27

    .line 1251
    .line 1252
    const/16 v24, 0x0

    .line 1253
    .line 1254
    const/16 v25, 0x0

    .line 1255
    .line 1256
    const/16 v26, 0x0

    .line 1257
    .line 1258
    const/16 v28, 0x0

    .line 1259
    .line 1260
    const/16 v29, 0x0

    .line 1261
    .line 1262
    :goto_12
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1263
    .line 1264
    .line 1265
    move-result v2

    .line 1266
    if-ge v2, v0, :cond_38

    .line 1267
    .line 1268
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1269
    .line 1270
    .line 1271
    move-result v2

    .line 1272
    int-to-char v4, v2

    .line 1273
    if-eq v4, v3, :cond_37

    .line 1274
    .line 1275
    packed-switch v4, :pswitch_data_6

    .line 1276
    .line 1277
    .line 1278
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1279
    .line 1280
    .line 1281
    goto :goto_12

    .line 1282
    :pswitch_37
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1283
    .line 1284
    .line 1285
    move-result-wide v4

    .line 1286
    move-wide/from16 v31, v4

    .line 1287
    .line 1288
    goto :goto_12

    .line 1289
    :pswitch_38
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v2

    .line 1293
    move-object/from16 v30, v2

    .line 1294
    .line 1295
    goto :goto_12

    .line 1296
    :pswitch_39
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1297
    .line 1298
    .line 1299
    move-result v2

    .line 1300
    move/from16 v29, v2

    .line 1301
    .line 1302
    goto :goto_12

    .line 1303
    :pswitch_3a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1304
    .line 1305
    .line 1306
    move-result v2

    .line 1307
    move/from16 v28, v2

    .line 1308
    .line 1309
    goto :goto_12

    .line 1310
    :pswitch_3b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v2

    .line 1314
    move-object/from16 v27, v2

    .line 1315
    .line 1316
    goto :goto_12

    .line 1317
    :pswitch_3c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1318
    .line 1319
    .line 1320
    move-result v2

    .line 1321
    move/from16 v26, v2

    .line 1322
    .line 1323
    goto :goto_12

    .line 1324
    :pswitch_3d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1325
    .line 1326
    .line 1327
    move-result v2

    .line 1328
    move/from16 v25, v2

    .line 1329
    .line 1330
    goto :goto_12

    .line 1331
    :pswitch_3e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1332
    .line 1333
    .line 1334
    move-result v2

    .line 1335
    move/from16 v24, v2

    .line 1336
    .line 1337
    goto :goto_12

    .line 1338
    :pswitch_3f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v2

    .line 1342
    move-object/from16 v23, v2

    .line 1343
    .line 1344
    goto :goto_12

    .line 1345
    :pswitch_40
    sget-object v4, Lcom/google/android/gms/common/internal/ClientIdentity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1346
    .line 1347
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v2

    .line 1351
    move-object/from16 v22, v2

    .line 1352
    .line 1353
    goto :goto_12

    .line 1354
    :cond_37
    sget-object v4, Lcom/google/android/gms/location/LocationRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1355
    .line 1356
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v2

    .line 1360
    check-cast v2, Lcom/google/android/gms/location/LocationRequest;

    .line 1361
    .line 1362
    move-object/from16 v21, v2

    .line 1363
    .line 1364
    goto :goto_12

    .line 1365
    :cond_38
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1366
    .line 1367
    .line 1368
    new-instance v20, Lcom/google/android/gms/internal/location/zzba;

    .line 1369
    .line 1370
    invoke-direct/range {v20 .. v32}, Lcom/google/android/gms/internal/location/zzba;-><init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/List;Ljava/lang/String;ZZZLjava/lang/String;ZZLjava/lang/String;J)V

    .line 1371
    .line 1372
    .line 1373
    return-object v20

    .line 1374
    :pswitch_41
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1375
    .line 1376
    .line 1377
    move-result v0

    .line 1378
    move-wide v2, v12

    .line 1379
    move-wide v5, v2

    .line 1380
    move-object/from16 v4, v19

    .line 1381
    .line 1382
    move-object v8, v4

    .line 1383
    const/4 v7, 0x0

    .line 1384
    const/4 v9, 0x0

    .line 1385
    const/4 v10, 0x0

    .line 1386
    :goto_13
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1387
    .line 1388
    .line 1389
    move-result v11

    .line 1390
    if-ge v11, v0, :cond_39

    .line 1391
    .line 1392
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1393
    .line 1394
    .line 1395
    move-result v11

    .line 1396
    int-to-char v12, v11

    .line 1397
    packed-switch v12, :pswitch_data_7

    .line 1398
    .line 1399
    .line 1400
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1401
    .line 1402
    .line 1403
    goto :goto_13

    .line 1404
    :pswitch_42
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1405
    .line 1406
    .line 1407
    move-result v10

    .line 1408
    goto :goto_13

    .line 1409
    :pswitch_43
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1410
    .line 1411
    .line 1412
    move-result v9

    .line 1413
    goto :goto_13

    .line 1414
    :pswitch_44
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->x(ILandroid/os/Parcel;)[Ljava/lang/String;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v8

    .line 1418
    goto :goto_13

    .line 1419
    :pswitch_45
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1420
    .line 1421
    .line 1422
    move-result v7

    .line 1423
    goto :goto_13

    .line 1424
    :pswitch_46
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1425
    .line 1426
    .line 1427
    move-result-wide v5

    .line 1428
    goto :goto_13

    .line 1429
    :pswitch_47
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v4

    .line 1433
    goto :goto_13

    .line 1434
    :pswitch_48
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1435
    .line 1436
    .line 1437
    move-result-wide v2

    .line 1438
    goto :goto_13

    .line 1439
    :cond_39
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1440
    .line 1441
    .line 1442
    new-instance v1, Lcom/google/android/gms/cast/AdBreakInfo;

    .line 1443
    .line 1444
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/cast/AdBreakInfo;-><init>(JLjava/lang/String;JZ[Ljava/lang/String;ZZ)V

    .line 1445
    .line 1446
    .line 1447
    return-object v1

    .line 1448
    :pswitch_49
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1449
    .line 1450
    .line 1451
    move-result v0

    .line 1452
    move-object/from16 v5, v19

    .line 1453
    .line 1454
    const/4 v2, 0x0

    .line 1455
    :goto_14
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1456
    .line 1457
    .line 1458
    move-result v6

    .line 1459
    if-ge v6, v0, :cond_3d

    .line 1460
    .line 1461
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1462
    .line 1463
    .line 1464
    move-result v6

    .line 1465
    int-to-char v9, v6

    .line 1466
    if-eq v9, v3, :cond_3c

    .line 1467
    .line 1468
    if-eq v9, v4, :cond_3b

    .line 1469
    .line 1470
    if-eq v9, v15, :cond_3a

    .line 1471
    .line 1472
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1473
    .line 1474
    .line 1475
    goto :goto_14

    .line 1476
    :cond_3a
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1477
    .line 1478
    .line 1479
    move-result-wide v6

    .line 1480
    move-wide v7, v6

    .line 1481
    goto :goto_14

    .line 1482
    :cond_3b
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1483
    .line 1484
    .line 1485
    move-result v2

    .line 1486
    goto :goto_14

    .line 1487
    :cond_3c
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v5

    .line 1491
    goto :goto_14

    .line 1492
    :cond_3d
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1493
    .line 1494
    .line 1495
    new-instance v0, Lcom/google/android/gms/common/Feature;

    .line 1496
    .line 1497
    invoke-direct {v0, v2, v5, v7, v8}, Lcom/google/android/gms/common/Feature;-><init>(ILjava/lang/String;J)V

    .line 1498
    .line 1499
    .line 1500
    return-object v0

    .line 1501
    :pswitch_4a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1502
    .line 1503
    .line 1504
    move-result v0

    .line 1505
    move-object/from16 v2, v19

    .line 1506
    .line 1507
    :goto_15
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1508
    .line 1509
    .line 1510
    move-result v3

    .line 1511
    if-ge v3, v0, :cond_3f

    .line 1512
    .line 1513
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1514
    .line 1515
    .line 1516
    move-result v3

    .line 1517
    int-to-char v5, v3

    .line 1518
    if-eq v5, v4, :cond_3e

    .line 1519
    .line 1520
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1521
    .line 1522
    .line 1523
    goto :goto_15

    .line 1524
    :cond_3e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1525
    .line 1526
    .line 1527
    move-result-object v2

    .line 1528
    goto :goto_15

    .line 1529
    :cond_3f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1530
    .line 1531
    .line 1532
    new-instance v0, Lcom/google/android/gms/cast/internal/zza;

    .line 1533
    .line 1534
    invoke-direct {v0, v2}, Lcom/google/android/gms/cast/internal/zza;-><init>(Ljava/lang/String;)V

    .line 1535
    .line 1536
    .line 1537
    return-object v0

    .line 1538
    :pswitch_4b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1539
    .line 1540
    .line 1541
    move-result v0

    .line 1542
    move-object/from16 v2, v19

    .line 1543
    .line 1544
    move-object v3, v2

    .line 1545
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1546
    .line 1547
    .line 1548
    move-result v5

    .line 1549
    if-ge v5, v0, :cond_42

    .line 1550
    .line 1551
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1552
    .line 1553
    .line 1554
    move-result v5

    .line 1555
    int-to-char v6, v5

    .line 1556
    if-eq v6, v4, :cond_41

    .line 1557
    .line 1558
    if-eq v6, v15, :cond_40

    .line 1559
    .line 1560
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1561
    .line 1562
    .line 1563
    goto :goto_16

    .line 1564
    :cond_40
    sget-object v3, Lcom/google/android/gms/cast/zzar;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1565
    .line 1566
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v3

    .line 1570
    check-cast v3, Lcom/google/android/gms/cast/zzar;

    .line 1571
    .line 1572
    goto :goto_16

    .line 1573
    :cond_41
    sget-object v2, Lcom/google/android/gms/cast/zzar;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1574
    .line 1575
    invoke-static {v1, v5, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1576
    .line 1577
    .line 1578
    move-result-object v2

    .line 1579
    check-cast v2, Lcom/google/android/gms/cast/zzar;

    .line 1580
    .line 1581
    goto :goto_16

    .line 1582
    :cond_42
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1583
    .line 1584
    .line 1585
    new-instance v0, Lcom/google/android/gms/cast/zzat;

    .line 1586
    .line 1587
    invoke-direct {v0, v2, v3}, Lcom/google/android/gms/cast/zzat;-><init>(Lcom/google/android/gms/cast/zzar;Lcom/google/android/gms/cast/zzar;)V

    .line 1588
    .line 1589
    .line 1590
    return-object v0

    .line 1591
    :pswitch_4c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1592
    .line 1593
    .line 1594
    move-result v0

    .line 1595
    move-object/from16 v5, v19

    .line 1596
    .line 1597
    move-object v6, v5

    .line 1598
    const/4 v2, 0x0

    .line 1599
    :goto_17
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1600
    .line 1601
    .line 1602
    move-result v7

    .line 1603
    if-ge v7, v0, :cond_47

    .line 1604
    .line 1605
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1606
    .line 1607
    .line 1608
    move-result v7

    .line 1609
    int-to-char v8, v7

    .line 1610
    if-eq v8, v3, :cond_46

    .line 1611
    .line 1612
    if-eq v8, v4, :cond_45

    .line 1613
    .line 1614
    if-eq v8, v15, :cond_44

    .line 1615
    .line 1616
    if-eq v8, v14, :cond_43

    .line 1617
    .line 1618
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1619
    .line 1620
    .line 1621
    goto :goto_17

    .line 1622
    :cond_43
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1623
    .line 1624
    .line 1625
    move-result-object v6

    .line 1626
    goto :goto_17

    .line 1627
    :cond_44
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v7

    .line 1631
    move-object v10, v7

    .line 1632
    goto :goto_17

    .line 1633
    :cond_45
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1634
    .line 1635
    .line 1636
    move-result v2

    .line 1637
    goto :goto_17

    .line 1638
    :cond_46
    sget-object v5, Lcom/google/android/gms/internal/location/zzbe;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1639
    .line 1640
    invoke-static {v1, v7, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v5

    .line 1644
    goto :goto_17

    .line 1645
    :cond_47
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1646
    .line 1647
    .line 1648
    new-instance v0, Lcom/google/android/gms/location/GeofencingRequest;

    .line 1649
    .line 1650
    invoke-direct {v0, v5, v2, v10, v6}, Lcom/google/android/gms/location/GeofencingRequest;-><init>(Ljava/util/ArrayList;ILjava/lang/String;Ljava/lang/String;)V

    .line 1651
    .line 1652
    .line 1653
    return-object v0

    .line 1654
    :pswitch_4d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1655
    .line 1656
    .line 1657
    move-result v0

    .line 1658
    const/4 v2, 0x0

    .line 1659
    const/4 v3, 0x0

    .line 1660
    :goto_18
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1661
    .line 1662
    .line 1663
    move-result v5

    .line 1664
    if-ge v5, v0, :cond_4b

    .line 1665
    .line 1666
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1667
    .line 1668
    .line 1669
    move-result v5

    .line 1670
    int-to-char v6, v5

    .line 1671
    if-eq v6, v4, :cond_4a

    .line 1672
    .line 1673
    if-eq v6, v15, :cond_49

    .line 1674
    .line 1675
    if-eq v6, v14, :cond_48

    .line 1676
    .line 1677
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1678
    .line 1679
    .line 1680
    goto :goto_18

    .line 1681
    :cond_48
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1682
    .line 1683
    .line 1684
    move-result v3

    .line 1685
    goto :goto_18

    .line 1686
    :cond_49
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1687
    .line 1688
    .line 1689
    move-result v2

    .line 1690
    goto :goto_18

    .line 1691
    :cond_4a
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1692
    .line 1693
    .line 1694
    move-result v9

    .line 1695
    goto :goto_18

    .line 1696
    :cond_4b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1697
    .line 1698
    .line 1699
    new-instance v0, Lcom/google/android/gms/cast/zzar;

    .line 1700
    .line 1701
    invoke-direct {v0, v9, v2, v3}, Lcom/google/android/gms/cast/zzar;-><init>(FFF)V

    .line 1702
    .line 1703
    .line 1704
    return-object v0

    .line 1705
    :pswitch_4e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1706
    .line 1707
    .line 1708
    move-result v0

    .line 1709
    move-object/from16 v2, v19

    .line 1710
    .line 1711
    move-object v5, v2

    .line 1712
    :goto_19
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1713
    .line 1714
    .line 1715
    move-result v6

    .line 1716
    if-ge v6, v0, :cond_4e

    .line 1717
    .line 1718
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1719
    .line 1720
    .line 1721
    move-result v6

    .line 1722
    int-to-char v7, v6

    .line 1723
    if-eq v7, v3, :cond_4d

    .line 1724
    .line 1725
    if-eq v7, v4, :cond_4c

    .line 1726
    .line 1727
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1728
    .line 1729
    .line 1730
    goto :goto_19

    .line 1731
    :cond_4c
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1732
    .line 1733
    .line 1734
    move-result-object v5

    .line 1735
    goto :goto_19

    .line 1736
    :cond_4d
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1737
    .line 1738
    .line 1739
    move-result-object v2

    .line 1740
    goto :goto_19

    .line 1741
    :cond_4e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1742
    .line 1743
    .line 1744
    new-instance v0, Lcom/google/android/gms/cast/CredentialsData;

    .line 1745
    .line 1746
    invoke-direct {v0, v2, v5}, Lcom/google/android/gms/cast/CredentialsData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1747
    .line 1748
    .line 1749
    return-object v0

    .line 1750
    :pswitch_4f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1751
    .line 1752
    .line 1753
    move-result v0

    .line 1754
    const/4 v4, 0x0

    .line 1755
    :goto_1a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1756
    .line 1757
    .line 1758
    move-result v2

    .line 1759
    if-ge v2, v0, :cond_50

    .line 1760
    .line 1761
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1762
    .line 1763
    .line 1764
    move-result v2

    .line 1765
    int-to-char v5, v2

    .line 1766
    if-eq v5, v3, :cond_4f

    .line 1767
    .line 1768
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1769
    .line 1770
    .line 1771
    goto :goto_1a

    .line 1772
    :cond_4f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1773
    .line 1774
    .line 1775
    move-result v4

    .line 1776
    goto :goto_1a

    .line 1777
    :cond_50
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1778
    .line 1779
    .line 1780
    new-instance v0, Lcom/google/android/gms/common/internal/zzai;

    .line 1781
    .line 1782
    invoke-direct {v0, v4}, Lcom/google/android/gms/common/internal/zzai;-><init>(I)V

    .line 1783
    .line 1784
    .line 1785
    return-object v0

    .line 1786
    :pswitch_50
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1787
    .line 1788
    .line 1789
    move-result v0

    .line 1790
    const/4 v6, 0x0

    .line 1791
    const/4 v7, 0x0

    .line 1792
    const/4 v8, 0x0

    .line 1793
    const/4 v9, 0x0

    .line 1794
    const/4 v10, 0x0

    .line 1795
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1796
    .line 1797
    .line 1798
    move-result v2

    .line 1799
    if-ge v2, v0, :cond_56

    .line 1800
    .line 1801
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1802
    .line 1803
    .line 1804
    move-result v2

    .line 1805
    int-to-char v5, v2

    .line 1806
    if-eq v5, v3, :cond_55

    .line 1807
    .line 1808
    if-eq v5, v4, :cond_54

    .line 1809
    .line 1810
    if-eq v5, v15, :cond_53

    .line 1811
    .line 1812
    if-eq v5, v14, :cond_52

    .line 1813
    .line 1814
    if-eq v5, v11, :cond_51

    .line 1815
    .line 1816
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1817
    .line 1818
    .line 1819
    goto :goto_1b

    .line 1820
    :cond_51
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1821
    .line 1822
    .line 1823
    move-result v8

    .line 1824
    goto :goto_1b

    .line 1825
    :cond_52
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1826
    .line 1827
    .line 1828
    move-result v7

    .line 1829
    goto :goto_1b

    .line 1830
    :cond_53
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1831
    .line 1832
    .line 1833
    move-result v10

    .line 1834
    goto :goto_1b

    .line 1835
    :cond_54
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1836
    .line 1837
    .line 1838
    move-result v9

    .line 1839
    goto :goto_1b

    .line 1840
    :cond_55
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1841
    .line 1842
    .line 1843
    move-result v6

    .line 1844
    goto :goto_1b

    .line 1845
    :cond_56
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1846
    .line 1847
    .line 1848
    new-instance v5, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 1849
    .line 1850
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;-><init>(IIIZZ)V

    .line 1851
    .line 1852
    .line 1853
    return-object v5

    .line 1854
    :pswitch_51
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1855
    .line 1856
    .line 1857
    move-result v0

    .line 1858
    move-object/from16 v6, v19

    .line 1859
    .line 1860
    move-object v8, v6

    .line 1861
    const-wide/16 v2, 0x0

    .line 1862
    .line 1863
    const/4 v4, 0x0

    .line 1864
    const/4 v5, 0x0

    .line 1865
    const/4 v7, 0x0

    .line 1866
    const-wide/16 v9, 0x0

    .line 1867
    .line 1868
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1869
    .line 1870
    .line 1871
    move-result v11

    .line 1872
    if-ge v11, v0, :cond_57

    .line 1873
    .line 1874
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1875
    .line 1876
    .line 1877
    move-result v11

    .line 1878
    int-to-char v12, v11

    .line 1879
    packed-switch v12, :pswitch_data_8

    .line 1880
    .line 1881
    .line 1882
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1883
    .line 1884
    .line 1885
    goto :goto_1c

    .line 1886
    :pswitch_52
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1887
    .line 1888
    .line 1889
    move-result-wide v9

    .line 1890
    goto :goto_1c

    .line 1891
    :pswitch_53
    sget-object v8, Lcom/google/android/gms/cast/zzat;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1892
    .line 1893
    invoke-static {v1, v11, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1894
    .line 1895
    .line 1896
    move-result-object v8

    .line 1897
    check-cast v8, Lcom/google/android/gms/cast/zzat;

    .line 1898
    .line 1899
    goto :goto_1c

    .line 1900
    :pswitch_54
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1901
    .line 1902
    .line 1903
    move-result v7

    .line 1904
    goto :goto_1c

    .line 1905
    :pswitch_55
    sget-object v6, Lcom/google/android/gms/cast/ApplicationMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1906
    .line 1907
    invoke-static {v1, v11, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1908
    .line 1909
    .line 1910
    move-result-object v6

    .line 1911
    check-cast v6, Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 1912
    .line 1913
    goto :goto_1c

    .line 1914
    :pswitch_56
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1915
    .line 1916
    .line 1917
    move-result v5

    .line 1918
    goto :goto_1c

    .line 1919
    :pswitch_57
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1920
    .line 1921
    .line 1922
    move-result v4

    .line 1923
    goto :goto_1c

    .line 1924
    :pswitch_58
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1925
    .line 1926
    .line 1927
    move-result-wide v2

    .line 1928
    goto :goto_1c

    .line 1929
    :cond_57
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1930
    .line 1931
    .line 1932
    new-instance v1, Lcom/google/android/gms/cast/internal/zzac;

    .line 1933
    .line 1934
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/cast/internal/zzac;-><init>(DZILcom/google/android/gms/cast/ApplicationMetadata;ILcom/google/android/gms/cast/zzat;D)V

    .line 1935
    .line 1936
    .line 1937
    return-object v1

    .line 1938
    :pswitch_59
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1939
    .line 1940
    .line 1941
    move-result v0

    .line 1942
    move-object/from16 v5, v19

    .line 1943
    .line 1944
    move-object v6, v5

    .line 1945
    move-object v7, v6

    .line 1946
    move-object v8, v7

    .line 1947
    move-object v9, v8

    .line 1948
    const/4 v2, 0x0

    .line 1949
    const/4 v3, 0x0

    .line 1950
    const/4 v4, 0x0

    .line 1951
    const/4 v10, 0x0

    .line 1952
    :goto_1d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1953
    .line 1954
    .line 1955
    move-result v11

    .line 1956
    if-ge v11, v0, :cond_58

    .line 1957
    .line 1958
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1959
    .line 1960
    .line 1961
    move-result v11

    .line 1962
    int-to-char v12, v11

    .line 1963
    packed-switch v12, :pswitch_data_9

    .line 1964
    .line 1965
    .line 1966
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1967
    .line 1968
    .line 1969
    goto :goto_1d

    .line 1970
    :pswitch_5a
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1971
    .line 1972
    .line 1973
    move-result v10

    .line 1974
    goto :goto_1d

    .line 1975
    :pswitch_5b
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1976
    .line 1977
    .line 1978
    move-result-object v9

    .line 1979
    goto :goto_1d

    .line 1980
    :pswitch_5c
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1981
    .line 1982
    .line 1983
    move-result-object v8

    .line 1984
    goto :goto_1d

    .line 1985
    :pswitch_5d
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1986
    .line 1987
    .line 1988
    move-result-object v7

    .line 1989
    goto :goto_1d

    .line 1990
    :pswitch_5e
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1991
    .line 1992
    .line 1993
    move-result-object v6

    .line 1994
    goto :goto_1d

    .line 1995
    :pswitch_5f
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1996
    .line 1997
    .line 1998
    move-result-object v5

    .line 1999
    goto :goto_1d

    .line 2000
    :pswitch_60
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2001
    .line 2002
    .line 2003
    move-result v4

    .line 2004
    goto :goto_1d

    .line 2005
    :pswitch_61
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2006
    .line 2007
    .line 2008
    move-result v3

    .line 2009
    goto :goto_1d

    .line 2010
    :pswitch_62
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2011
    .line 2012
    .line 2013
    move-result v2

    .line 2014
    goto :goto_1d

    .line 2015
    :cond_58
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2016
    .line 2017
    .line 2018
    new-instance v1, Lcom/google/android/gms/cast/internal/zzaa;

    .line 2019
    .line 2020
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/cast/internal/zzaa;-><init>(IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2021
    .line 2022
    .line 2023
    return-object v1

    .line 2024
    :pswitch_63
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2025
    .line 2026
    .line 2027
    move-result v0

    .line 2028
    move-object/from16 v2, v19

    .line 2029
    .line 2030
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2031
    .line 2032
    .line 2033
    move-result v4

    .line 2034
    if-ge v4, v0, :cond_5a

    .line 2035
    .line 2036
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2037
    .line 2038
    .line 2039
    move-result v4

    .line 2040
    int-to-char v5, v4

    .line 2041
    if-eq v5, v3, :cond_59

    .line 2042
    .line 2043
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2044
    .line 2045
    .line 2046
    goto :goto_1e

    .line 2047
    :cond_59
    sget-object v2, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2048
    .line 2049
    invoke-static {v1, v4, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2050
    .line 2051
    .line 2052
    move-result-object v2

    .line 2053
    check-cast v2, Lcom/google/android/gms/common/api/Status;

    .line 2054
    .line 2055
    goto :goto_1e

    .line 2056
    :cond_5a
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2057
    .line 2058
    .line 2059
    new-instance v0, Lcom/google/android/gms/internal/location/zzaa;

    .line 2060
    .line 2061
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/location/zzaa;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 2062
    .line 2063
    .line 2064
    return-object v0

    .line 2065
    :pswitch_64
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2066
    .line 2067
    .line 2068
    move-result v0

    .line 2069
    move-wide/from16 v23, v12

    .line 2070
    .line 2071
    move-wide/from16 v31, v23

    .line 2072
    .line 2073
    move-object/from16 v21, v19

    .line 2074
    .line 2075
    move-object/from16 v22, v21

    .line 2076
    .line 2077
    move-object/from16 v25, v22

    .line 2078
    .line 2079
    move-object/from16 v26, v25

    .line 2080
    .line 2081
    move-object/from16 v27, v26

    .line 2082
    .line 2083
    move-object/from16 v28, v27

    .line 2084
    .line 2085
    move-object/from16 v29, v28

    .line 2086
    .line 2087
    move-object/from16 v30, v29

    .line 2088
    .line 2089
    move-object/from16 v33, v30

    .line 2090
    .line 2091
    move-object/from16 v34, v33

    .line 2092
    .line 2093
    :goto_1f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2094
    .line 2095
    .line 2096
    move-result v2

    .line 2097
    if-ge v2, v0, :cond_5b

    .line 2098
    .line 2099
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2100
    .line 2101
    .line 2102
    move-result v2

    .line 2103
    int-to-char v3, v2

    .line 2104
    packed-switch v3, :pswitch_data_a

    .line 2105
    .line 2106
    .line 2107
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2108
    .line 2109
    .line 2110
    goto :goto_1f

    .line 2111
    :pswitch_65
    sget-object v3, Lcom/google/android/gms/cast/VastAdsRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2112
    .line 2113
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2114
    .line 2115
    .line 2116
    move-result-object v2

    .line 2117
    check-cast v2, Lcom/google/android/gms/cast/VastAdsRequest;

    .line 2118
    .line 2119
    move-object/from16 v34, v2

    .line 2120
    .line 2121
    goto :goto_1f

    .line 2122
    :pswitch_66
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2123
    .line 2124
    .line 2125
    move-result-object v2

    .line 2126
    move-object/from16 v33, v2

    .line 2127
    .line 2128
    goto :goto_1f

    .line 2129
    :pswitch_67
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2130
    .line 2131
    .line 2132
    move-result-wide v2

    .line 2133
    move-wide/from16 v31, v2

    .line 2134
    .line 2135
    goto :goto_1f

    .line 2136
    :pswitch_68
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2137
    .line 2138
    .line 2139
    move-result-object v2

    .line 2140
    move-object/from16 v30, v2

    .line 2141
    .line 2142
    goto :goto_1f

    .line 2143
    :pswitch_69
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2144
    .line 2145
    .line 2146
    move-result-object v2

    .line 2147
    move-object/from16 v29, v2

    .line 2148
    .line 2149
    goto :goto_1f

    .line 2150
    :pswitch_6a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2151
    .line 2152
    .line 2153
    move-result-object v2

    .line 2154
    move-object/from16 v28, v2

    .line 2155
    .line 2156
    goto :goto_1f

    .line 2157
    :pswitch_6b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2158
    .line 2159
    .line 2160
    move-result-object v2

    .line 2161
    move-object/from16 v27, v2

    .line 2162
    .line 2163
    goto :goto_1f

    .line 2164
    :pswitch_6c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2165
    .line 2166
    .line 2167
    move-result-object v2

    .line 2168
    move-object/from16 v26, v2

    .line 2169
    .line 2170
    goto :goto_1f

    .line 2171
    :pswitch_6d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2172
    .line 2173
    .line 2174
    move-result-object v2

    .line 2175
    move-object/from16 v25, v2

    .line 2176
    .line 2177
    goto :goto_1f

    .line 2178
    :pswitch_6e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2179
    .line 2180
    .line 2181
    move-result-wide v2

    .line 2182
    move-wide/from16 v23, v2

    .line 2183
    .line 2184
    goto :goto_1f

    .line 2185
    :pswitch_6f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2186
    .line 2187
    .line 2188
    move-result-object v2

    .line 2189
    move-object/from16 v22, v2

    .line 2190
    .line 2191
    goto :goto_1f

    .line 2192
    :pswitch_70
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2193
    .line 2194
    .line 2195
    move-result-object v2

    .line 2196
    move-object/from16 v21, v2

    .line 2197
    .line 2198
    goto :goto_1f

    .line 2199
    :cond_5b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2200
    .line 2201
    .line 2202
    new-instance v20, Lcom/google/android/gms/cast/AdBreakClipInfo;

    .line 2203
    .line 2204
    invoke-direct/range {v20 .. v34}, Lcom/google/android/gms/cast/AdBreakClipInfo;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/google/android/gms/cast/VastAdsRequest;)V

    .line 2205
    .line 2206
    .line 2207
    return-object v20

    .line 2208
    nop

    .line 2209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_64
        :pswitch_63
        :pswitch_59
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_41
        :pswitch_36
        :pswitch_2f
        :pswitch_2e
        :pswitch_24
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch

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
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
    .end packed-switch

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
    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
    .end packed-switch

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
    :pswitch_data_5
    .packed-switch 0x1
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
    .end packed-switch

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
    :pswitch_data_6
    .packed-switch 0x5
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
    :pswitch_data_7
    .packed-switch 0x2
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
    .end packed-switch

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
    .line 2410
    .line 2411
    :pswitch_data_8
    .packed-switch 0x2
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
    .end packed-switch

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
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    :pswitch_data_9
    .packed-switch 0x2
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
    .end packed-switch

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
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    :pswitch_data_a
    .packed-switch 0x2
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/rd2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaError;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/location/SleepSegmentEvent;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/cast/LaunchOptions;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/location/SleepClassifyEvent;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/cast/zzbs;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/location/zzbq;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/location/zzbo;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/location/LocationSettingsStates;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/location/LocationSettingsResult;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/location/LocationSettingsRequest;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/location/zzbj;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/location/LocationResult;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/location/LocationRequest;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzbe;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/location/LocationAvailability;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzbc;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzba;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/cast/AdBreakInfo;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/common/Feature;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Lcom/google/android/gms/cast/internal/zza;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Lcom/google/android/gms/cast/zzat;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/google/android/gms/location/GeofencingRequest;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/google/android/gms/cast/zzar;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/gms/cast/CredentialsData;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zzai;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/gms/cast/internal/zzac;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lcom/google/android/gms/cast/internal/zzaa;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzaa;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/google/android/gms/cast/AdBreakClipInfo;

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
