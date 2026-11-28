.class public final Lׅ/ne2;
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
    iput p1, p0, Lׅ/ne2;->В:I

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
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/ne2;->В:I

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
    const/16 v18, 0x0

    .line 25
    .line 26
    const/16 v19, 0x0

    .line 27
    .line 28
    packed-switch v2, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    move-wide/from16 v25, v12

    .line 36
    .line 37
    move-wide/from16 v34, v25

    .line 38
    .line 39
    move-object/from16 v21, v19

    .line 40
    .line 41
    move-object/from16 v23, v21

    .line 42
    .line 43
    move-object/from16 v24, v23

    .line 44
    .line 45
    move-object/from16 v27, v24

    .line 46
    .line 47
    move-object/from16 v28, v27

    .line 48
    .line 49
    move-object/from16 v29, v28

    .line 50
    .line 51
    move-object/from16 v30, v29

    .line 52
    .line 53
    move-object/from16 v31, v30

    .line 54
    .line 55
    move-object/from16 v32, v31

    .line 56
    .line 57
    move-object/from16 v33, v32

    .line 58
    .line 59
    move-object/from16 v36, v33

    .line 60
    .line 61
    move-object/from16 v37, v36

    .line 62
    .line 63
    move-object/from16 v38, v37

    .line 64
    .line 65
    move-object/from16 v39, v38

    .line 66
    .line 67
    const/16 v22, 0x0

    .line 68
    .line 69
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-ge v3, v2, :cond_0

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    int-to-char v4, v3

    .line 80
    packed-switch v4, :pswitch_data_1

    .line 81
    .line 82
    .line 83
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :pswitch_0
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    move-object/from16 v39, v3

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_1
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    move-object/from16 v38, v3

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :pswitch_2
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    move-object/from16 v37, v3

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :pswitch_3
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    move-object/from16 v36, v3

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :pswitch_4
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v3

    .line 119
    move-wide/from16 v34, v3

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :pswitch_5
    sget-object v4, Lcom/google/android/gms/cast/VastAdsRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 123
    .line 124
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    check-cast v3, Lcom/google/android/gms/cast/VastAdsRequest;

    .line 129
    .line 130
    move-object/from16 v33, v3

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :pswitch_6
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    move-object/from16 v32, v3

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :pswitch_7
    sget-object v4, Lcom/google/android/gms/cast/AdBreakClipInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 141
    .line 142
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    move-object/from16 v31, v3

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :pswitch_8
    sget-object v4, Lcom/google/android/gms/cast/AdBreakInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 150
    .line 151
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    move-object/from16 v30, v3

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :pswitch_9
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    move-object/from16 v29, v3

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :pswitch_a
    sget-object v4, Lcom/google/android/gms/cast/TextTrackStyle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 166
    .line 167
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    check-cast v3, Lcom/google/android/gms/cast/TextTrackStyle;

    .line 172
    .line 173
    move-object/from16 v28, v3

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :pswitch_b
    sget-object v4, Lcom/google/android/gms/cast/MediaTrack;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 177
    .line 178
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    move-object/from16 v27, v3

    .line 183
    .line 184
    goto :goto_0

    .line 185
    :pswitch_c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 186
    .line 187
    .line 188
    move-result-wide v3

    .line 189
    move-wide/from16 v25, v3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :pswitch_d
    sget-object v4, Lcom/google/android/gms/cast/MediaMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 193
    .line 194
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    check-cast v3, Lcom/google/android/gms/cast/MediaMetadata;

    .line 199
    .line 200
    move-object/from16 v24, v3

    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :pswitch_e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    move-object/from16 v23, v3

    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :pswitch_f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    move/from16 v22, v3

    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :pswitch_10
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    move-object/from16 v21, v3

    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :cond_0
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 229
    .line 230
    .line 231
    new-instance v20, Lcom/google/android/gms/cast/MediaInfo;

    .line 232
    .line 233
    invoke-direct/range {v20 .. v39}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Lcom/google/android/gms/cast/MediaMetadata;JLjava/util/ArrayList;Lcom/google/android/gms/cast/TextTrackStyle;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Lcom/google/android/gms/cast/VastAdsRequest;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    return-object v20

    .line 237
    :pswitch_11
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    move-object/from16 v6, v19

    .line 242
    .line 243
    const/4 v5, 0x0

    .line 244
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    if-ge v7, v2, :cond_3

    .line 249
    .line 250
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    int-to-char v8, v7

    .line 255
    if-eq v8, v3, :cond_2

    .line 256
    .line 257
    if-eq v8, v4, :cond_1

    .line 258
    .line 259
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 260
    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_1
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 264
    .line 265
    .line 266
    move-result v5

    .line 267
    goto :goto_1

    .line 268
    :cond_2
    sget-object v6, Lcom/google/android/gms/location/zzbx;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 269
    .line 270
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 271
    .line 272
    .line 273
    move-result-object v6

    .line 274
    goto :goto_1

    .line 275
    :cond_3
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 276
    .line 277
    .line 278
    new-instance v1, Lcom/google/android/gms/location/SleepSegmentRequest;

    .line 279
    .line 280
    invoke-direct {v1, v5, v6}, Lcom/google/android/gms/location/SleepSegmentRequest;-><init>(ILjava/util/ArrayList;)V

    .line 281
    .line 282
    .line 283
    return-object v1

    .line 284
    :pswitch_12
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 285
    .line 286
    .line 287
    move-result v2

    .line 288
    move-wide/from16 v22, v12

    .line 289
    .line 290
    move-object/from16 v3, v19

    .line 291
    .line 292
    move-object/from16 v21, v3

    .line 293
    .line 294
    move-object/from16 v24, v21

    .line 295
    .line 296
    move-object/from16 v25, v24

    .line 297
    .line 298
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-ge v5, v2, :cond_a

    .line 303
    .line 304
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    int-to-char v6, v5

    .line 309
    if-eq v6, v4, :cond_9

    .line 310
    .line 311
    if-eq v6, v15, :cond_8

    .line 312
    .line 313
    if-eq v6, v14, :cond_6

    .line 314
    .line 315
    if-eq v6, v11, :cond_5

    .line 316
    .line 317
    const/4 v7, 0x6

    .line 318
    if-eq v6, v7, :cond_4

    .line 319
    .line 320
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 321
    .line 322
    .line 323
    goto :goto_2

    .line 324
    :cond_4
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    goto :goto_2

    .line 329
    :cond_5
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v25

    .line 333
    goto :goto_2

    .line 334
    :cond_6
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-nez v5, :cond_7

    .line 339
    .line 340
    move-object/from16 v24, v19

    .line 341
    .line 342
    goto :goto_2

    .line 343
    :cond_7
    invoke-static {v1, v5, v14}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 347
    .line 348
    .line 349
    move-result v5

    .line 350
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    move-object/from16 v24, v5

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :cond_8
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 358
    .line 359
    .line 360
    move-result-wide v5

    .line 361
    move-wide/from16 v22, v5

    .line 362
    .line 363
    goto :goto_2

    .line 364
    :cond_9
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v21

    .line 368
    goto :goto_2

    .line 369
    :cond_a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 370
    .line 371
    .line 372
    new-instance v20, Lcom/google/android/gms/cast/MediaError;

    .line 373
    .line 374
    sget-object v1, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 375
    .line 376
    if-nez v3, :cond_b

    .line 377
    .line 378
    :catch_0
    move-object/from16 v26, v19

    .line 379
    .line 380
    goto :goto_3

    .line 381
    :cond_b
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 382
    .line 383
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 384
    .line 385
    .line 386
    move-object/from16 v26, v1

    .line 387
    .line 388
    :goto_3
    invoke-direct/range {v20 .. v26}, Lcom/google/android/gms/cast/MediaError;-><init>(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 389
    .line 390
    .line 391
    return-object v20

    .line 392
    :pswitch_13
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    move-wide/from16 v23, v12

    .line 397
    .line 398
    move-wide/from16 v25, v23

    .line 399
    .line 400
    const/16 v20, 0x0

    .line 401
    .line 402
    const/16 v21, 0x0

    .line 403
    .line 404
    const/16 v22, 0x0

    .line 405
    .line 406
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-ge v5, v2, :cond_11

    .line 411
    .line 412
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 413
    .line 414
    .line 415
    move-result v5

    .line 416
    int-to-char v6, v5

    .line 417
    if-eq v6, v3, :cond_10

    .line 418
    .line 419
    if-eq v6, v4, :cond_f

    .line 420
    .line 421
    if-eq v6, v15, :cond_e

    .line 422
    .line 423
    if-eq v6, v14, :cond_d

    .line 424
    .line 425
    if-eq v6, v11, :cond_c

    .line 426
    .line 427
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 428
    .line 429
    .line 430
    goto :goto_4

    .line 431
    :cond_c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    move/from16 v22, v5

    .line 436
    .line 437
    goto :goto_4

    .line 438
    :cond_d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 439
    .line 440
    .line 441
    move-result v5

    .line 442
    move/from16 v21, v5

    .line 443
    .line 444
    goto :goto_4

    .line 445
    :cond_e
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    move/from16 v20, v5

    .line 450
    .line 451
    goto :goto_4

    .line 452
    :cond_f
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 453
    .line 454
    .line 455
    move-result-wide v5

    .line 456
    move-wide/from16 v25, v5

    .line 457
    .line 458
    goto :goto_4

    .line 459
    :cond_10
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 460
    .line 461
    .line 462
    move-result-wide v5

    .line 463
    move-wide/from16 v23, v5

    .line 464
    .line 465
    goto :goto_4

    .line 466
    :cond_11
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 467
    .line 468
    .line 469
    new-instance v19, Lcom/google/android/gms/location/SleepSegmentEvent;

    .line 470
    .line 471
    invoke-direct/range {v19 .. v26}, Lcom/google/android/gms/location/SleepSegmentEvent;-><init>(IIIJJ)V

    .line 472
    .line 473
    .line 474
    return-object v19

    .line 475
    :pswitch_14
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    move-object/from16 v6, v19

    .line 480
    .line 481
    move-object v7, v6

    .line 482
    const/4 v3, 0x0

    .line 483
    const/4 v5, 0x0

    .line 484
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 485
    .line 486
    .line 487
    move-result v8

    .line 488
    if-ge v8, v2, :cond_16

    .line 489
    .line 490
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 491
    .line 492
    .line 493
    move-result v8

    .line 494
    int-to-char v9, v8

    .line 495
    if-eq v9, v4, :cond_15

    .line 496
    .line 497
    if-eq v9, v15, :cond_14

    .line 498
    .line 499
    if-eq v9, v14, :cond_13

    .line 500
    .line 501
    if-eq v9, v11, :cond_12

    .line 502
    .line 503
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 504
    .line 505
    .line 506
    goto :goto_5

    .line 507
    :cond_12
    sget-object v7, Lcom/google/android/gms/cast/CredentialsData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 508
    .line 509
    invoke-static {v1, v8, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 510
    .line 511
    .line 512
    move-result-object v7

    .line 513
    check-cast v7, Lcom/google/android/gms/cast/CredentialsData;

    .line 514
    .line 515
    goto :goto_5

    .line 516
    :cond_13
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 517
    .line 518
    .line 519
    move-result v5

    .line 520
    goto :goto_5

    .line 521
    :cond_14
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v6

    .line 525
    goto :goto_5

    .line 526
    :cond_15
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 527
    .line 528
    .line 529
    move-result v3

    .line 530
    goto :goto_5

    .line 531
    :cond_16
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 532
    .line 533
    .line 534
    new-instance v1, Lcom/google/android/gms/cast/LaunchOptions;

    .line 535
    .line 536
    invoke-direct {v1, v3, v6, v5, v7}, Lcom/google/android/gms/cast/LaunchOptions;-><init>(ZLjava/lang/String;ZLcom/google/android/gms/cast/CredentialsData;)V

    .line 537
    .line 538
    .line 539
    return-object v1

    .line 540
    :pswitch_15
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
    const/4 v10, 0x0

    .line 551
    const/4 v11, 0x0

    .line 552
    const/4 v12, 0x0

    .line 553
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 554
    .line 555
    .line 556
    move-result v3

    .line 557
    if-ge v3, v2, :cond_17

    .line 558
    .line 559
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 560
    .line 561
    .line 562
    move-result v3

    .line 563
    int-to-char v13, v3

    .line 564
    packed-switch v13, :pswitch_data_2

    .line 565
    .line 566
    .line 567
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 568
    .line 569
    .line 570
    goto :goto_6

    .line 571
    :pswitch_16
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 572
    .line 573
    .line 574
    move-result v3

    .line 575
    move v12, v3

    .line 576
    goto :goto_6

    .line 577
    :pswitch_17
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    move v11, v3

    .line 582
    goto :goto_6

    .line 583
    :pswitch_18
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 584
    .line 585
    .line 586
    move-result v3

    .line 587
    move v10, v3

    .line 588
    goto :goto_6

    .line 589
    :pswitch_19
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 590
    .line 591
    .line 592
    move-result v3

    .line 593
    move v9, v3

    .line 594
    goto :goto_6

    .line 595
    :pswitch_1a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    move v8, v3

    .line 600
    goto :goto_6

    .line 601
    :pswitch_1b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 602
    .line 603
    .line 604
    move-result v3

    .line 605
    move v7, v3

    .line 606
    goto :goto_6

    .line 607
    :pswitch_1c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 608
    .line 609
    .line 610
    move-result v3

    .line 611
    move v6, v3

    .line 612
    goto :goto_6

    .line 613
    :pswitch_1d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    move v5, v3

    .line 618
    goto :goto_6

    .line 619
    :pswitch_1e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 620
    .line 621
    .line 622
    move-result v3

    .line 623
    move v4, v3

    .line 624
    goto :goto_6

    .line 625
    :cond_17
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 626
    .line 627
    .line 628
    new-instance v3, Lcom/google/android/gms/location/SleepClassifyEvent;

    .line 629
    .line 630
    invoke-direct/range {v3 .. v12}, Lcom/google/android/gms/location/SleepClassifyEvent;-><init>(IIIIIIIZI)V

    .line 631
    .line 632
    .line 633
    return-object v3

    .line 634
    :pswitch_1f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 635
    .line 636
    .line 637
    move-result v2

    .line 638
    const/4 v3, 0x0

    .line 639
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    if-ge v5, v2, :cond_19

    .line 644
    .line 645
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 646
    .line 647
    .line 648
    move-result v5

    .line 649
    int-to-char v6, v5

    .line 650
    if-eq v6, v4, :cond_18

    .line 651
    .line 652
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 653
    .line 654
    .line 655
    goto :goto_7

    .line 656
    :cond_18
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 657
    .line 658
    .line 659
    move-result v3

    .line 660
    goto :goto_7

    .line 661
    :cond_19
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 662
    .line 663
    .line 664
    new-instance v1, Lcom/google/android/gms/cast/zzbs;

    .line 665
    .line 666
    invoke-direct {v1, v3}, Lcom/google/android/gms/cast/zzbs;-><init>(I)V

    .line 667
    .line 668
    .line 669
    return-object v1

    .line 670
    :pswitch_20
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 671
    .line 672
    .line 673
    move-result v2

    .line 674
    move-object/from16 v5, v19

    .line 675
    .line 676
    move-object v6, v5

    .line 677
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 678
    .line 679
    .line 680
    move-result v7

    .line 681
    if-ge v7, v2, :cond_1d

    .line 682
    .line 683
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 684
    .line 685
    .line 686
    move-result v7

    .line 687
    int-to-char v8, v7

    .line 688
    if-eq v8, v3, :cond_1c

    .line 689
    .line 690
    if-eq v8, v4, :cond_1b

    .line 691
    .line 692
    if-eq v8, v15, :cond_1a

    .line 693
    .line 694
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 695
    .line 696
    .line 697
    goto :goto_8

    .line 698
    :cond_1a
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v7

    .line 702
    move-object v10, v7

    .line 703
    goto :goto_8

    .line 704
    :cond_1b
    sget-object v6, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 705
    .line 706
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 707
    .line 708
    .line 709
    move-result-object v6

    .line 710
    check-cast v6, Landroid/app/PendingIntent;

    .line 711
    .line 712
    goto :goto_8

    .line 713
    :cond_1c
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 714
    .line 715
    .line 716
    move-result-object v5

    .line 717
    goto :goto_8

    .line 718
    :cond_1d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 719
    .line 720
    .line 721
    new-instance v1, Lcom/google/android/gms/location/zzbq;

    .line 722
    .line 723
    invoke-direct {v1, v5, v6, v10}, Lcom/google/android/gms/location/zzbq;-><init>(Ljava/util/ArrayList;Landroid/app/PendingIntent;Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    return-object v1

    .line 727
    :pswitch_21
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 728
    .line 729
    .line 730
    move-result v2

    .line 731
    move-wide/from16 v17, v7

    .line 732
    .line 733
    move-wide/from16 v21, v17

    .line 734
    .line 735
    const/16 v19, 0x1

    .line 736
    .line 737
    const/16 v20, 0x1

    .line 738
    .line 739
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 740
    .line 741
    .line 742
    move-result v5

    .line 743
    if-ge v5, v2, :cond_22

    .line 744
    .line 745
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 746
    .line 747
    .line 748
    move-result v5

    .line 749
    int-to-char v6, v5

    .line 750
    if-eq v6, v3, :cond_21

    .line 751
    .line 752
    if-eq v6, v4, :cond_20

    .line 753
    .line 754
    if-eq v6, v15, :cond_1f

    .line 755
    .line 756
    if-eq v6, v14, :cond_1e

    .line 757
    .line 758
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 759
    .line 760
    .line 761
    goto :goto_9

    .line 762
    :cond_1e
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 763
    .line 764
    .line 765
    move-result-wide v5

    .line 766
    move-wide/from16 v21, v5

    .line 767
    .line 768
    goto :goto_9

    .line 769
    :cond_1f
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 770
    .line 771
    .line 772
    move-result-wide v5

    .line 773
    move-wide/from16 v17, v5

    .line 774
    .line 775
    goto :goto_9

    .line 776
    :cond_20
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 777
    .line 778
    .line 779
    move-result v20

    .line 780
    goto :goto_9

    .line 781
    :cond_21
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 782
    .line 783
    .line 784
    move-result v19

    .line 785
    goto :goto_9

    .line 786
    :cond_22
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 787
    .line 788
    .line 789
    new-instance v16, Lcom/google/android/gms/location/zzbo;

    .line 790
    .line 791
    invoke-direct/range {v16 .. v22}, Lcom/google/android/gms/location/zzbo;-><init>(JIIJ)V

    .line 792
    .line 793
    .line 794
    return-object v16

    .line 795
    :pswitch_22
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 796
    .line 797
    .line 798
    move-result v2

    .line 799
    const/4 v4, 0x0

    .line 800
    const/4 v5, 0x0

    .line 801
    const/4 v6, 0x0

    .line 802
    const/4 v7, 0x0

    .line 803
    const/4 v8, 0x0

    .line 804
    const/4 v9, 0x0

    .line 805
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 806
    .line 807
    .line 808
    move-result v3

    .line 809
    if-ge v3, v2, :cond_23

    .line 810
    .line 811
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 812
    .line 813
    .line 814
    move-result v3

    .line 815
    int-to-char v10, v3

    .line 816
    packed-switch v10, :pswitch_data_3

    .line 817
    .line 818
    .line 819
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 820
    .line 821
    .line 822
    goto :goto_a

    .line 823
    :pswitch_23
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 824
    .line 825
    .line 826
    move-result v3

    .line 827
    move v9, v3

    .line 828
    goto :goto_a

    .line 829
    :pswitch_24
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 830
    .line 831
    .line 832
    move-result v3

    .line 833
    move v8, v3

    .line 834
    goto :goto_a

    .line 835
    :pswitch_25
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 836
    .line 837
    .line 838
    move-result v3

    .line 839
    move v7, v3

    .line 840
    goto :goto_a

    .line 841
    :pswitch_26
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 842
    .line 843
    .line 844
    move-result v3

    .line 845
    move v6, v3

    .line 846
    goto :goto_a

    .line 847
    :pswitch_27
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 848
    .line 849
    .line 850
    move-result v3

    .line 851
    move v5, v3

    .line 852
    goto :goto_a

    .line 853
    :pswitch_28
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 854
    .line 855
    .line 856
    move-result v3

    .line 857
    move v4, v3

    .line 858
    goto :goto_a

    .line 859
    :cond_23
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 860
    .line 861
    .line 862
    new-instance v3, Lcom/google/android/gms/location/LocationSettingsStates;

    .line 863
    .line 864
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/location/LocationSettingsStates;-><init>(ZZZZZZ)V

    .line 865
    .line 866
    .line 867
    return-object v3

    .line 868
    :pswitch_29
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 869
    .line 870
    .line 871
    move-result v2

    .line 872
    move-object/from16 v5, v19

    .line 873
    .line 874
    move-object v6, v5

    .line 875
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 876
    .line 877
    .line 878
    move-result v7

    .line 879
    if-ge v7, v2, :cond_26

    .line 880
    .line 881
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 882
    .line 883
    .line 884
    move-result v7

    .line 885
    int-to-char v8, v7

    .line 886
    if-eq v8, v3, :cond_25

    .line 887
    .line 888
    if-eq v8, v4, :cond_24

    .line 889
    .line 890
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 891
    .line 892
    .line 893
    goto :goto_b

    .line 894
    :cond_24
    sget-object v6, Lcom/google/android/gms/location/LocationSettingsStates;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 895
    .line 896
    invoke-static {v1, v7, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 897
    .line 898
    .line 899
    move-result-object v6

    .line 900
    check-cast v6, Lcom/google/android/gms/location/LocationSettingsStates;

    .line 901
    .line 902
    goto :goto_b

    .line 903
    :cond_25
    sget-object v5, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 904
    .line 905
    invoke-static {v1, v7, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 906
    .line 907
    .line 908
    move-result-object v5

    .line 909
    check-cast v5, Lcom/google/android/gms/common/api/Status;

    .line 910
    .line 911
    goto :goto_b

    .line 912
    :cond_26
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 913
    .line 914
    .line 915
    new-instance v1, Lcom/google/android/gms/location/LocationSettingsResult;

    .line 916
    .line 917
    invoke-direct {v1, v5, v6}, Lcom/google/android/gms/location/LocationSettingsResult;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/location/LocationSettingsStates;)V

    .line 918
    .line 919
    .line 920
    return-object v1

    .line 921
    :pswitch_2a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 922
    .line 923
    .line 924
    move-result v2

    .line 925
    move-object/from16 v7, v19

    .line 926
    .line 927
    move-object v8, v7

    .line 928
    const/4 v5, 0x0

    .line 929
    const/4 v6, 0x0

    .line 930
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 931
    .line 932
    .line 933
    move-result v9

    .line 934
    if-ge v9, v2, :cond_2b

    .line 935
    .line 936
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 937
    .line 938
    .line 939
    move-result v9

    .line 940
    int-to-char v10, v9

    .line 941
    if-eq v10, v3, :cond_2a

    .line 942
    .line 943
    if-eq v10, v4, :cond_29

    .line 944
    .line 945
    if-eq v10, v15, :cond_28

    .line 946
    .line 947
    if-eq v10, v11, :cond_27

    .line 948
    .line 949
    invoke-static {v9, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 950
    .line 951
    .line 952
    goto :goto_c

    .line 953
    :cond_27
    sget-object v8, Lcom/google/android/gms/location/zzbj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 954
    .line 955
    invoke-static {v1, v9, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 956
    .line 957
    .line 958
    move-result-object v8

    .line 959
    check-cast v8, Lcom/google/android/gms/location/zzbj;

    .line 960
    .line 961
    goto :goto_c

    .line 962
    :cond_28
    invoke-static {v9, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 963
    .line 964
    .line 965
    move-result v6

    .line 966
    goto :goto_c

    .line 967
    :cond_29
    invoke-static {v9, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 968
    .line 969
    .line 970
    move-result v5

    .line 971
    goto :goto_c

    .line 972
    :cond_2a
    sget-object v7, Lcom/google/android/gms/location/LocationRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 973
    .line 974
    invoke-static {v1, v9, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 975
    .line 976
    .line 977
    move-result-object v7

    .line 978
    goto :goto_c

    .line 979
    :cond_2b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 980
    .line 981
    .line 982
    new-instance v1, Lcom/google/android/gms/location/LocationSettingsRequest;

    .line 983
    .line 984
    invoke-direct {v1, v7, v5, v6, v8}, Lcom/google/android/gms/location/LocationSettingsRequest;-><init>(Ljava/util/ArrayList;ZZLcom/google/android/gms/location/zzbj;)V

    .line 985
    .line 986
    .line 987
    return-object v1

    .line 988
    :pswitch_2b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 989
    .line 990
    .line 991
    move-result v2

    .line 992
    move-object v5, v10

    .line 993
    move-object v6, v5

    .line 994
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 995
    .line 996
    .line 997
    move-result v7

    .line 998
    if-ge v7, v2, :cond_2f

    .line 999
    .line 1000
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1001
    .line 1002
    .line 1003
    move-result v7

    .line 1004
    int-to-char v8, v7

    .line 1005
    if-eq v8, v3, :cond_2e

    .line 1006
    .line 1007
    if-eq v8, v4, :cond_2d

    .line 1008
    .line 1009
    if-eq v8, v11, :cond_2c

    .line 1010
    .line 1011
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1012
    .line 1013
    .line 1014
    goto :goto_d

    .line 1015
    :cond_2c
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v7

    .line 1019
    move-object v10, v7

    .line 1020
    goto :goto_d

    .line 1021
    :cond_2d
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v6

    .line 1025
    goto :goto_d

    .line 1026
    :cond_2e
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v5

    .line 1030
    goto :goto_d

    .line 1031
    :cond_2f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1032
    .line 1033
    .line 1034
    new-instance v1, Lcom/google/android/gms/location/zzbj;

    .line 1035
    .line 1036
    invoke-direct {v1, v10, v5, v6}, Lcom/google/android/gms/location/zzbj;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    return-object v1

    .line 1040
    :pswitch_2c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1041
    .line 1042
    .line 1043
    move-result v2

    .line 1044
    sget-object v4, Lcom/google/android/gms/location/LocationResult;->A:Ljava/util/List;

    .line 1045
    .line 1046
    :goto_e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1047
    .line 1048
    .line 1049
    move-result v5

    .line 1050
    if-ge v5, v2, :cond_31

    .line 1051
    .line 1052
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1053
    .line 1054
    .line 1055
    move-result v5

    .line 1056
    int-to-char v6, v5

    .line 1057
    if-eq v6, v3, :cond_30

    .line 1058
    .line 1059
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1060
    .line 1061
    .line 1062
    goto :goto_e

    .line 1063
    :cond_30
    sget-object v4, Landroid/location/Location;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1064
    .line 1065
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v4

    .line 1069
    goto :goto_e

    .line 1070
    :cond_31
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1071
    .line 1072
    .line 1073
    new-instance v1, Lcom/google/android/gms/location/LocationResult;

    .line 1074
    .line 1075
    invoke-direct {v1, v4}, Lcom/google/android/gms/location/LocationResult;-><init>(Ljava/util/List;)V

    .line 1076
    .line 1077
    .line 1078
    return-object v1

    .line 1079
    :pswitch_2d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1080
    .line 1081
    .line 1082
    move-result v2

    .line 1083
    const/16 v3, 0x66

    .line 1084
    .line 1085
    const-wide/32 v7, 0x36ee80

    .line 1086
    .line 1087
    .line 1088
    const-wide/32 v10, 0x927c0

    .line 1089
    .line 1090
    .line 1091
    const v4, 0x7fffffff

    .line 1092
    .line 1093
    .line 1094
    const/4 v14, 0x0

    .line 1095
    const/4 v15, 0x0

    .line 1096
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1097
    .line 1098
    .line 1099
    move-result v0

    .line 1100
    if-ge v0, v2, :cond_32

    .line 1101
    .line 1102
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1103
    .line 1104
    .line 1105
    move-result v0

    .line 1106
    move/from16 v16, v15

    .line 1107
    .line 1108
    int-to-char v15, v0

    .line 1109
    packed-switch v15, :pswitch_data_4

    .line 1110
    .line 1111
    .line 1112
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1113
    .line 1114
    .line 1115
    :goto_10
    move/from16 v15, v16

    .line 1116
    .line 1117
    goto :goto_f

    .line 1118
    :pswitch_2e
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v0

    .line 1122
    move v15, v0

    .line 1123
    goto :goto_f

    .line 1124
    :pswitch_2f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1125
    .line 1126
    .line 1127
    move-result-wide v12

    .line 1128
    goto :goto_10

    .line 1129
    :pswitch_30
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1130
    .line 1131
    .line 1132
    move-result v0

    .line 1133
    move v9, v0

    .line 1134
    goto :goto_10

    .line 1135
    :pswitch_31
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1136
    .line 1137
    .line 1138
    move-result v0

    .line 1139
    move v4, v0

    .line 1140
    goto :goto_10

    .line 1141
    :pswitch_32
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1142
    .line 1143
    .line 1144
    move-result-wide v5

    .line 1145
    goto :goto_10

    .line 1146
    :pswitch_33
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1147
    .line 1148
    .line 1149
    move-result v0

    .line 1150
    move v14, v0

    .line 1151
    goto :goto_10

    .line 1152
    :pswitch_34
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1153
    .line 1154
    .line 1155
    move-result-wide v10

    .line 1156
    goto :goto_10

    .line 1157
    :pswitch_35
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1158
    .line 1159
    .line 1160
    move-result-wide v7

    .line 1161
    goto :goto_10

    .line 1162
    :pswitch_36
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1163
    .line 1164
    .line 1165
    move-result v0

    .line 1166
    move v3, v0

    .line 1167
    goto :goto_10

    .line 1168
    :cond_32
    move/from16 v16, v15

    .line 1169
    .line 1170
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1171
    .line 1172
    .line 1173
    new-instance v0, Lcom/google/android/gms/location/LocationRequest;

    .line 1174
    .line 1175
    invoke-direct {v0}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1176
    .line 1177
    .line 1178
    iput v3, v0, Lcom/google/android/gms/location/LocationRequest;->B:I

    .line 1179
    .line 1180
    iput-wide v7, v0, Lcom/google/android/gms/location/LocationRequest;->A:J

    .line 1181
    .line 1182
    iput-wide v10, v0, Lcom/google/android/gms/location/LocationRequest;->X:J

    .line 1183
    .line 1184
    iput-boolean v14, v0, Lcom/google/android/gms/location/LocationRequest;->x:Z

    .line 1185
    .line 1186
    iput-wide v5, v0, Lcom/google/android/gms/location/LocationRequest;->y:J

    .line 1187
    .line 1188
    iput v4, v0, Lcom/google/android/gms/location/LocationRequest;->K:I

    .line 1189
    .line 1190
    iput v9, v0, Lcom/google/android/gms/location/LocationRequest;->H:F

    .line 1191
    .line 1192
    iput-wide v12, v0, Lcom/google/android/gms/location/LocationRequest;->Р:J

    .line 1193
    .line 1194
    iput-boolean v15, v0, Lcom/google/android/gms/location/LocationRequest;->P:Z

    .line 1195
    .line 1196
    return-object v0

    .line 1197
    :pswitch_37
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1198
    .line 1199
    .line 1200
    move-result v0

    .line 1201
    const/4 v2, -0x1

    .line 1202
    move-wide/from16 v29, v12

    .line 1203
    .line 1204
    move-object/from16 v21, v19

    .line 1205
    .line 1206
    const/16 v22, 0x0

    .line 1207
    .line 1208
    const/16 v23, 0x0

    .line 1209
    .line 1210
    const-wide/16 v24, 0x0

    .line 1211
    .line 1212
    const-wide/16 v26, 0x0

    .line 1213
    .line 1214
    const/16 v28, 0x0

    .line 1215
    .line 1216
    const/16 v31, 0x0

    .line 1217
    .line 1218
    const/16 v32, -0x1

    .line 1219
    .line 1220
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1221
    .line 1222
    .line 1223
    move-result v2

    .line 1224
    if-ge v2, v0, :cond_33

    .line 1225
    .line 1226
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1227
    .line 1228
    .line 1229
    move-result v2

    .line 1230
    int-to-char v3, v2

    .line 1231
    packed-switch v3, :pswitch_data_5

    .line 1232
    .line 1233
    .line 1234
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1235
    .line 1236
    .line 1237
    goto :goto_11

    .line 1238
    :pswitch_38
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1239
    .line 1240
    .line 1241
    move-result v2

    .line 1242
    move/from16 v32, v2

    .line 1243
    .line 1244
    goto :goto_11

    .line 1245
    :pswitch_39
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1246
    .line 1247
    .line 1248
    move-result v2

    .line 1249
    move/from16 v31, v2

    .line 1250
    .line 1251
    goto :goto_11

    .line 1252
    :pswitch_3a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1253
    .line 1254
    .line 1255
    move-result v2

    .line 1256
    move/from16 v22, v2

    .line 1257
    .line 1258
    goto :goto_11

    .line 1259
    :pswitch_3b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1260
    .line 1261
    .line 1262
    move-result v2

    .line 1263
    move/from16 v28, v2

    .line 1264
    .line 1265
    goto :goto_11

    .line 1266
    :pswitch_3c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1267
    .line 1268
    .line 1269
    move-result-wide v2

    .line 1270
    move-wide/from16 v26, v2

    .line 1271
    .line 1272
    goto :goto_11

    .line 1273
    :pswitch_3d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1274
    .line 1275
    .line 1276
    move-result-wide v2

    .line 1277
    move-wide/from16 v24, v2

    .line 1278
    .line 1279
    goto :goto_11

    .line 1280
    :pswitch_3e
    invoke-static {v1, v2, v14}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->C(Landroid/os/Parcel;II)V

    .line 1281
    .line 1282
    .line 1283
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1284
    .line 1285
    .line 1286
    move-result v2

    .line 1287
    int-to-short v2, v2

    .line 1288
    move/from16 v23, v2

    .line 1289
    .line 1290
    goto :goto_11

    .line 1291
    :pswitch_3f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1292
    .line 1293
    .line 1294
    move-result-wide v2

    .line 1295
    move-wide/from16 v29, v2

    .line 1296
    .line 1297
    goto :goto_11

    .line 1298
    :pswitch_40
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v2

    .line 1302
    move-object/from16 v21, v2

    .line 1303
    .line 1304
    goto :goto_11

    .line 1305
    :cond_33
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1306
    .line 1307
    .line 1308
    new-instance v20, Lcom/google/android/gms/internal/location/zzbe;

    .line 1309
    .line 1310
    invoke-direct/range {v20 .. v32}, Lcom/google/android/gms/internal/location/zzbe;-><init>(Ljava/lang/String;ISDDFJII)V

    .line 1311
    .line 1312
    .line 1313
    return-object v20

    .line 1314
    :pswitch_41
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1315
    .line 1316
    .line 1317
    move-result v0

    .line 1318
    const/16 v2, 0x3e8

    .line 1319
    .line 1320
    move-object/from16 v5, v19

    .line 1321
    .line 1322
    const/4 v6, 0x1

    .line 1323
    const/4 v7, 0x1

    .line 1324
    :goto_12
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1325
    .line 1326
    .line 1327
    move-result v8

    .line 1328
    if-ge v8, v0, :cond_39

    .line 1329
    .line 1330
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1331
    .line 1332
    .line 1333
    move-result v8

    .line 1334
    int-to-char v9, v8

    .line 1335
    if-eq v9, v3, :cond_38

    .line 1336
    .line 1337
    if-eq v9, v4, :cond_37

    .line 1338
    .line 1339
    if-eq v9, v15, :cond_36

    .line 1340
    .line 1341
    if-eq v9, v14, :cond_35

    .line 1342
    .line 1343
    if-eq v9, v11, :cond_34

    .line 1344
    .line 1345
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1346
    .line 1347
    .line 1348
    goto :goto_12

    .line 1349
    :cond_34
    sget-object v5, Lcom/google/android/gms/location/zzbo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1350
    .line 1351
    invoke-static {v1, v8, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v5

    .line 1355
    check-cast v5, [Lcom/google/android/gms/location/zzbo;

    .line 1356
    .line 1357
    goto :goto_12

    .line 1358
    :cond_35
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1359
    .line 1360
    .line 1361
    move-result v2

    .line 1362
    goto :goto_12

    .line 1363
    :cond_36
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1364
    .line 1365
    .line 1366
    move-result-wide v8

    .line 1367
    move-wide v12, v8

    .line 1368
    goto :goto_12

    .line 1369
    :cond_37
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1370
    .line 1371
    .line 1372
    move-result v7

    .line 1373
    goto :goto_12

    .line 1374
    :cond_38
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1375
    .line 1376
    .line 1377
    move-result v6

    .line 1378
    goto :goto_12

    .line 1379
    :cond_39
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1380
    .line 1381
    .line 1382
    new-instance v0, Lcom/google/android/gms/location/LocationAvailability;

    .line 1383
    .line 1384
    invoke-direct {v0}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1385
    .line 1386
    .line 1387
    iput v2, v0, Lcom/google/android/gms/location/LocationAvailability;->x:I

    .line 1388
    .line 1389
    iput v6, v0, Lcom/google/android/gms/location/LocationAvailability;->B:I

    .line 1390
    .line 1391
    iput v7, v0, Lcom/google/android/gms/location/LocationAvailability;->A:I

    .line 1392
    .line 1393
    iput-wide v12, v0, Lcom/google/android/gms/location/LocationAvailability;->X:J

    .line 1394
    .line 1395
    iput-object v5, v0, Lcom/google/android/gms/location/LocationAvailability;->y:[Lcom/google/android/gms/location/zzbo;

    .line 1396
    .line 1397
    return-object v0

    .line 1398
    :pswitch_42
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1399
    .line 1400
    .line 1401
    move-result v0

    .line 1402
    move-object/from16 v6, v19

    .line 1403
    .line 1404
    move-object v7, v6

    .line 1405
    move-object v8, v7

    .line 1406
    move-object v9, v8

    .line 1407
    move-object v10, v9

    .line 1408
    const/4 v5, 0x1

    .line 1409
    :goto_13
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1410
    .line 1411
    .line 1412
    move-result v2

    .line 1413
    if-ge v2, v0, :cond_3a

    .line 1414
    .line 1415
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1416
    .line 1417
    .line 1418
    move-result v2

    .line 1419
    int-to-char v3, v2

    .line 1420
    packed-switch v3, :pswitch_data_6

    .line 1421
    .line 1422
    .line 1423
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1424
    .line 1425
    .line 1426
    goto :goto_13

    .line 1427
    :pswitch_43
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1428
    .line 1429
    .line 1430
    move-result-object v2

    .line 1431
    move-object v10, v2

    .line 1432
    goto :goto_13

    .line 1433
    :pswitch_44
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v2

    .line 1437
    move-object v9, v2

    .line 1438
    goto :goto_13

    .line 1439
    :pswitch_45
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1440
    .line 1441
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1442
    .line 1443
    .line 1444
    move-result-object v2

    .line 1445
    check-cast v2, Landroid/app/PendingIntent;

    .line 1446
    .line 1447
    move-object v8, v2

    .line 1448
    goto :goto_13

    .line 1449
    :pswitch_46
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1450
    .line 1451
    .line 1452
    move-result-object v2

    .line 1453
    move-object v7, v2

    .line 1454
    goto :goto_13

    .line 1455
    :pswitch_47
    sget-object v3, Lcom/google/android/gms/internal/location/zzba;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1456
    .line 1457
    invoke-static {v1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v2

    .line 1461
    check-cast v2, Lcom/google/android/gms/internal/location/zzba;

    .line 1462
    .line 1463
    move-object v6, v2

    .line 1464
    goto :goto_13

    .line 1465
    :pswitch_48
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1466
    .line 1467
    .line 1468
    move-result v2

    .line 1469
    move v5, v2

    .line 1470
    goto :goto_13

    .line 1471
    :cond_3a
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1472
    .line 1473
    .line 1474
    new-instance v4, Lcom/google/android/gms/internal/location/zzbc;

    .line 1475
    .line 1476
    invoke-direct/range {v4 .. v10}, Lcom/google/android/gms/internal/location/zzbc;-><init>(ILcom/google/android/gms/internal/location/zzba;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 1477
    .line 1478
    .line 1479
    return-object v4

    .line 1480
    :pswitch_49
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1481
    .line 1482
    .line 1483
    move-result v0

    .line 1484
    sget-object v2, Lcom/google/android/gms/internal/location/zzba;->О:Ljava/util/List;

    .line 1485
    .line 1486
    move-object/from16 v22, v2

    .line 1487
    .line 1488
    move-wide/from16 v31, v5

    .line 1489
    .line 1490
    move-object/from16 v21, v19

    .line 1491
    .line 1492
    move-object/from16 v23, v21

    .line 1493
    .line 1494
    move-object/from16 v27, v23

    .line 1495
    .line 1496
    move-object/from16 v30, v27

    .line 1497
    .line 1498
    const/16 v24, 0x0

    .line 1499
    .line 1500
    const/16 v25, 0x0

    .line 1501
    .line 1502
    const/16 v26, 0x0

    .line 1503
    .line 1504
    const/16 v28, 0x0

    .line 1505
    .line 1506
    const/16 v29, 0x0

    .line 1507
    .line 1508
    :goto_14
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1509
    .line 1510
    .line 1511
    move-result v2

    .line 1512
    if-ge v2, v0, :cond_3c

    .line 1513
    .line 1514
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1515
    .line 1516
    .line 1517
    move-result v2

    .line 1518
    int-to-char v4, v2

    .line 1519
    if-eq v4, v3, :cond_3b

    .line 1520
    .line 1521
    packed-switch v4, :pswitch_data_7

    .line 1522
    .line 1523
    .line 1524
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1525
    .line 1526
    .line 1527
    goto :goto_14

    .line 1528
    :pswitch_4a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1529
    .line 1530
    .line 1531
    move-result-wide v4

    .line 1532
    move-wide/from16 v31, v4

    .line 1533
    .line 1534
    goto :goto_14

    .line 1535
    :pswitch_4b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v2

    .line 1539
    move-object/from16 v30, v2

    .line 1540
    .line 1541
    goto :goto_14

    .line 1542
    :pswitch_4c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1543
    .line 1544
    .line 1545
    move-result v2

    .line 1546
    move/from16 v29, v2

    .line 1547
    .line 1548
    goto :goto_14

    .line 1549
    :pswitch_4d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1550
    .line 1551
    .line 1552
    move-result v2

    .line 1553
    move/from16 v28, v2

    .line 1554
    .line 1555
    goto :goto_14

    .line 1556
    :pswitch_4e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v2

    .line 1560
    move-object/from16 v27, v2

    .line 1561
    .line 1562
    goto :goto_14

    .line 1563
    :pswitch_4f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1564
    .line 1565
    .line 1566
    move-result v2

    .line 1567
    move/from16 v26, v2

    .line 1568
    .line 1569
    goto :goto_14

    .line 1570
    :pswitch_50
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1571
    .line 1572
    .line 1573
    move-result v2

    .line 1574
    move/from16 v25, v2

    .line 1575
    .line 1576
    goto :goto_14

    .line 1577
    :pswitch_51
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1578
    .line 1579
    .line 1580
    move-result v2

    .line 1581
    move/from16 v24, v2

    .line 1582
    .line 1583
    goto :goto_14

    .line 1584
    :pswitch_52
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v2

    .line 1588
    move-object/from16 v23, v2

    .line 1589
    .line 1590
    goto :goto_14

    .line 1591
    :pswitch_53
    sget-object v4, Lcom/google/android/gms/common/internal/ClientIdentity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1592
    .line 1593
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v2

    .line 1597
    move-object/from16 v22, v2

    .line 1598
    .line 1599
    goto :goto_14

    .line 1600
    :cond_3b
    sget-object v4, Lcom/google/android/gms/location/LocationRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1601
    .line 1602
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v2

    .line 1606
    check-cast v2, Lcom/google/android/gms/location/LocationRequest;

    .line 1607
    .line 1608
    move-object/from16 v21, v2

    .line 1609
    .line 1610
    goto :goto_14

    .line 1611
    :cond_3c
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1612
    .line 1613
    .line 1614
    new-instance v20, Lcom/google/android/gms/internal/location/zzba;

    .line 1615
    .line 1616
    invoke-direct/range {v20 .. v32}, Lcom/google/android/gms/internal/location/zzba;-><init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/List;Ljava/lang/String;ZZZLjava/lang/String;ZZLjava/lang/String;J)V

    .line 1617
    .line 1618
    .line 1619
    return-object v20

    .line 1620
    :pswitch_54
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1621
    .line 1622
    .line 1623
    move-result v0

    .line 1624
    move-wide v2, v12

    .line 1625
    move-wide v5, v2

    .line 1626
    move-object/from16 v4, v19

    .line 1627
    .line 1628
    move-object v8, v4

    .line 1629
    const/4 v7, 0x0

    .line 1630
    const/4 v9, 0x0

    .line 1631
    const/4 v10, 0x0

    .line 1632
    :goto_15
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1633
    .line 1634
    .line 1635
    move-result v11

    .line 1636
    if-ge v11, v0, :cond_3d

    .line 1637
    .line 1638
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1639
    .line 1640
    .line 1641
    move-result v11

    .line 1642
    int-to-char v12, v11

    .line 1643
    packed-switch v12, :pswitch_data_8

    .line 1644
    .line 1645
    .line 1646
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1647
    .line 1648
    .line 1649
    goto :goto_15

    .line 1650
    :pswitch_55
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1651
    .line 1652
    .line 1653
    move-result v10

    .line 1654
    goto :goto_15

    .line 1655
    :pswitch_56
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1656
    .line 1657
    .line 1658
    move-result v9

    .line 1659
    goto :goto_15

    .line 1660
    :pswitch_57
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->x(ILandroid/os/Parcel;)[Ljava/lang/String;

    .line 1661
    .line 1662
    .line 1663
    move-result-object v8

    .line 1664
    goto :goto_15

    .line 1665
    :pswitch_58
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1666
    .line 1667
    .line 1668
    move-result v7

    .line 1669
    goto :goto_15

    .line 1670
    :pswitch_59
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1671
    .line 1672
    .line 1673
    move-result-wide v5

    .line 1674
    goto :goto_15

    .line 1675
    :pswitch_5a
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1676
    .line 1677
    .line 1678
    move-result-object v4

    .line 1679
    goto :goto_15

    .line 1680
    :pswitch_5b
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1681
    .line 1682
    .line 1683
    move-result-wide v2

    .line 1684
    goto :goto_15

    .line 1685
    :cond_3d
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1686
    .line 1687
    .line 1688
    new-instance v1, Lcom/google/android/gms/cast/AdBreakInfo;

    .line 1689
    .line 1690
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/cast/AdBreakInfo;-><init>(JLjava/lang/String;JZ[Ljava/lang/String;ZZ)V

    .line 1691
    .line 1692
    .line 1693
    return-object v1

    .line 1694
    :pswitch_5c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1695
    .line 1696
    .line 1697
    move-result v0

    .line 1698
    move-object/from16 v5, v19

    .line 1699
    .line 1700
    const/4 v2, 0x0

    .line 1701
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1702
    .line 1703
    .line 1704
    move-result v6

    .line 1705
    if-ge v6, v0, :cond_41

    .line 1706
    .line 1707
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1708
    .line 1709
    .line 1710
    move-result v6

    .line 1711
    int-to-char v9, v6

    .line 1712
    if-eq v9, v3, :cond_40

    .line 1713
    .line 1714
    if-eq v9, v4, :cond_3f

    .line 1715
    .line 1716
    if-eq v9, v15, :cond_3e

    .line 1717
    .line 1718
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1719
    .line 1720
    .line 1721
    goto :goto_16

    .line 1722
    :cond_3e
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1723
    .line 1724
    .line 1725
    move-result-wide v6

    .line 1726
    move-wide v7, v6

    .line 1727
    goto :goto_16

    .line 1728
    :cond_3f
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1729
    .line 1730
    .line 1731
    move-result v2

    .line 1732
    goto :goto_16

    .line 1733
    :cond_40
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v5

    .line 1737
    goto :goto_16

    .line 1738
    :cond_41
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1739
    .line 1740
    .line 1741
    new-instance v0, Lcom/google/android/gms/common/Feature;

    .line 1742
    .line 1743
    invoke-direct {v0, v2, v5, v7, v8}, Lcom/google/android/gms/common/Feature;-><init>(ILjava/lang/String;J)V

    .line 1744
    .line 1745
    .line 1746
    return-object v0

    .line 1747
    :pswitch_5d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1748
    .line 1749
    .line 1750
    move-result v0

    .line 1751
    move-object/from16 v2, v19

    .line 1752
    .line 1753
    :goto_17
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1754
    .line 1755
    .line 1756
    move-result v3

    .line 1757
    if-ge v3, v0, :cond_43

    .line 1758
    .line 1759
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1760
    .line 1761
    .line 1762
    move-result v3

    .line 1763
    int-to-char v5, v3

    .line 1764
    if-eq v5, v4, :cond_42

    .line 1765
    .line 1766
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1767
    .line 1768
    .line 1769
    goto :goto_17

    .line 1770
    :cond_42
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1771
    .line 1772
    .line 1773
    move-result-object v2

    .line 1774
    goto :goto_17

    .line 1775
    :cond_43
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1776
    .line 1777
    .line 1778
    new-instance v0, Lcom/google/android/gms/cast/internal/zza;

    .line 1779
    .line 1780
    invoke-direct {v0, v2}, Lcom/google/android/gms/cast/internal/zza;-><init>(Ljava/lang/String;)V

    .line 1781
    .line 1782
    .line 1783
    return-object v0

    .line 1784
    :pswitch_5e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1785
    .line 1786
    .line 1787
    move-result v0

    .line 1788
    move-object/from16 v2, v19

    .line 1789
    .line 1790
    move-object v3, v2

    .line 1791
    :goto_18
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1792
    .line 1793
    .line 1794
    move-result v5

    .line 1795
    if-ge v5, v0, :cond_46

    .line 1796
    .line 1797
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1798
    .line 1799
    .line 1800
    move-result v5

    .line 1801
    int-to-char v6, v5

    .line 1802
    if-eq v6, v4, :cond_45

    .line 1803
    .line 1804
    if-eq v6, v15, :cond_44

    .line 1805
    .line 1806
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1807
    .line 1808
    .line 1809
    goto :goto_18

    .line 1810
    :cond_44
    sget-object v3, Lcom/google/android/gms/cast/zzar;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1811
    .line 1812
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1813
    .line 1814
    .line 1815
    move-result-object v3

    .line 1816
    check-cast v3, Lcom/google/android/gms/cast/zzar;

    .line 1817
    .line 1818
    goto :goto_18

    .line 1819
    :cond_45
    sget-object v2, Lcom/google/android/gms/cast/zzar;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1820
    .line 1821
    invoke-static {v1, v5, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1822
    .line 1823
    .line 1824
    move-result-object v2

    .line 1825
    check-cast v2, Lcom/google/android/gms/cast/zzar;

    .line 1826
    .line 1827
    goto :goto_18

    .line 1828
    :cond_46
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1829
    .line 1830
    .line 1831
    new-instance v0, Lcom/google/android/gms/cast/zzat;

    .line 1832
    .line 1833
    invoke-direct {v0, v2, v3}, Lcom/google/android/gms/cast/zzat;-><init>(Lcom/google/android/gms/cast/zzar;Lcom/google/android/gms/cast/zzar;)V

    .line 1834
    .line 1835
    .line 1836
    return-object v0

    .line 1837
    :pswitch_5f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1838
    .line 1839
    .line 1840
    move-result v0

    .line 1841
    move-object/from16 v5, v19

    .line 1842
    .line 1843
    move-object v6, v5

    .line 1844
    const/4 v2, 0x0

    .line 1845
    :goto_19
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1846
    .line 1847
    .line 1848
    move-result v7

    .line 1849
    if-ge v7, v0, :cond_4b

    .line 1850
    .line 1851
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1852
    .line 1853
    .line 1854
    move-result v7

    .line 1855
    int-to-char v8, v7

    .line 1856
    if-eq v8, v3, :cond_4a

    .line 1857
    .line 1858
    if-eq v8, v4, :cond_49

    .line 1859
    .line 1860
    if-eq v8, v15, :cond_48

    .line 1861
    .line 1862
    if-eq v8, v14, :cond_47

    .line 1863
    .line 1864
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1865
    .line 1866
    .line 1867
    goto :goto_19

    .line 1868
    :cond_47
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1869
    .line 1870
    .line 1871
    move-result-object v6

    .line 1872
    goto :goto_19

    .line 1873
    :cond_48
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1874
    .line 1875
    .line 1876
    move-result-object v7

    .line 1877
    move-object v10, v7

    .line 1878
    goto :goto_19

    .line 1879
    :cond_49
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1880
    .line 1881
    .line 1882
    move-result v2

    .line 1883
    goto :goto_19

    .line 1884
    :cond_4a
    sget-object v5, Lcom/google/android/gms/internal/location/zzbe;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1885
    .line 1886
    invoke-static {v1, v7, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1887
    .line 1888
    .line 1889
    move-result-object v5

    .line 1890
    goto :goto_19

    .line 1891
    :cond_4b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1892
    .line 1893
    .line 1894
    new-instance v0, Lcom/google/android/gms/location/GeofencingRequest;

    .line 1895
    .line 1896
    invoke-direct {v0, v5, v2, v10, v6}, Lcom/google/android/gms/location/GeofencingRequest;-><init>(Ljava/util/ArrayList;ILjava/lang/String;Ljava/lang/String;)V

    .line 1897
    .line 1898
    .line 1899
    return-object v0

    .line 1900
    :pswitch_60
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1901
    .line 1902
    .line 1903
    move-result v0

    .line 1904
    const/4 v2, 0x0

    .line 1905
    const/4 v3, 0x0

    .line 1906
    :goto_1a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1907
    .line 1908
    .line 1909
    move-result v5

    .line 1910
    if-ge v5, v0, :cond_4f

    .line 1911
    .line 1912
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1913
    .line 1914
    .line 1915
    move-result v5

    .line 1916
    int-to-char v6, v5

    .line 1917
    if-eq v6, v4, :cond_4e

    .line 1918
    .line 1919
    if-eq v6, v15, :cond_4d

    .line 1920
    .line 1921
    if-eq v6, v14, :cond_4c

    .line 1922
    .line 1923
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1924
    .line 1925
    .line 1926
    goto :goto_1a

    .line 1927
    :cond_4c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1928
    .line 1929
    .line 1930
    move-result v3

    .line 1931
    goto :goto_1a

    .line 1932
    :cond_4d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1933
    .line 1934
    .line 1935
    move-result v2

    .line 1936
    goto :goto_1a

    .line 1937
    :cond_4e
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1938
    .line 1939
    .line 1940
    move-result v9

    .line 1941
    goto :goto_1a

    .line 1942
    :cond_4f
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1943
    .line 1944
    .line 1945
    new-instance v0, Lcom/google/android/gms/cast/zzar;

    .line 1946
    .line 1947
    invoke-direct {v0, v9, v2, v3}, Lcom/google/android/gms/cast/zzar;-><init>(FFF)V

    .line 1948
    .line 1949
    .line 1950
    return-object v0

    .line 1951
    :pswitch_61
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1952
    .line 1953
    .line 1954
    move-result v0

    .line 1955
    move-object/from16 v2, v19

    .line 1956
    .line 1957
    move-object v5, v2

    .line 1958
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1959
    .line 1960
    .line 1961
    move-result v6

    .line 1962
    if-ge v6, v0, :cond_52

    .line 1963
    .line 1964
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1965
    .line 1966
    .line 1967
    move-result v6

    .line 1968
    int-to-char v7, v6

    .line 1969
    if-eq v7, v3, :cond_51

    .line 1970
    .line 1971
    if-eq v7, v4, :cond_50

    .line 1972
    .line 1973
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1974
    .line 1975
    .line 1976
    goto :goto_1b

    .line 1977
    :cond_50
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1978
    .line 1979
    .line 1980
    move-result-object v5

    .line 1981
    goto :goto_1b

    .line 1982
    :cond_51
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v2

    .line 1986
    goto :goto_1b

    .line 1987
    :cond_52
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1988
    .line 1989
    .line 1990
    new-instance v0, Lcom/google/android/gms/cast/CredentialsData;

    .line 1991
    .line 1992
    invoke-direct {v0, v2, v5}, Lcom/google/android/gms/cast/CredentialsData;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1993
    .line 1994
    .line 1995
    return-object v0

    .line 1996
    :pswitch_62
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1997
    .line 1998
    .line 1999
    move-result v0

    .line 2000
    const/4 v2, 0x0

    .line 2001
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2002
    .line 2003
    .line 2004
    move-result v4

    .line 2005
    if-ge v4, v0, :cond_54

    .line 2006
    .line 2007
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2008
    .line 2009
    .line 2010
    move-result v4

    .line 2011
    int-to-char v5, v4

    .line 2012
    if-eq v5, v3, :cond_53

    .line 2013
    .line 2014
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2015
    .line 2016
    .line 2017
    goto :goto_1c

    .line 2018
    :cond_53
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2019
    .line 2020
    .line 2021
    move-result v2

    .line 2022
    goto :goto_1c

    .line 2023
    :cond_54
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2024
    .line 2025
    .line 2026
    new-instance v0, Lcom/google/android/gms/common/internal/zzai;

    .line 2027
    .line 2028
    invoke-direct {v0, v2}, Lcom/google/android/gms/common/internal/zzai;-><init>(I)V

    .line 2029
    .line 2030
    .line 2031
    return-object v0

    .line 2032
    :pswitch_63
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2033
    .line 2034
    .line 2035
    move-result v0

    .line 2036
    const/4 v6, 0x0

    .line 2037
    const/4 v7, 0x0

    .line 2038
    const/4 v8, 0x0

    .line 2039
    const/4 v9, 0x0

    .line 2040
    const/4 v10, 0x0

    .line 2041
    :goto_1d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2042
    .line 2043
    .line 2044
    move-result v2

    .line 2045
    if-ge v2, v0, :cond_5a

    .line 2046
    .line 2047
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2048
    .line 2049
    .line 2050
    move-result v2

    .line 2051
    int-to-char v5, v2

    .line 2052
    if-eq v5, v3, :cond_59

    .line 2053
    .line 2054
    if-eq v5, v4, :cond_58

    .line 2055
    .line 2056
    if-eq v5, v15, :cond_57

    .line 2057
    .line 2058
    if-eq v5, v14, :cond_56

    .line 2059
    .line 2060
    if-eq v5, v11, :cond_55

    .line 2061
    .line 2062
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2063
    .line 2064
    .line 2065
    goto :goto_1d

    .line 2066
    :cond_55
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2067
    .line 2068
    .line 2069
    move-result v8

    .line 2070
    goto :goto_1d

    .line 2071
    :cond_56
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2072
    .line 2073
    .line 2074
    move-result v7

    .line 2075
    goto :goto_1d

    .line 2076
    :cond_57
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2077
    .line 2078
    .line 2079
    move-result v10

    .line 2080
    goto :goto_1d

    .line 2081
    :cond_58
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2082
    .line 2083
    .line 2084
    move-result v9

    .line 2085
    goto :goto_1d

    .line 2086
    :cond_59
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2087
    .line 2088
    .line 2089
    move-result v6

    .line 2090
    goto :goto_1d

    .line 2091
    :cond_5a
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2092
    .line 2093
    .line 2094
    new-instance v5, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 2095
    .line 2096
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;-><init>(IIIZZ)V

    .line 2097
    .line 2098
    .line 2099
    return-object v5

    .line 2100
    :pswitch_64
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2101
    .line 2102
    .line 2103
    move-result v0

    .line 2104
    move-object/from16 v6, v19

    .line 2105
    .line 2106
    move-object v8, v6

    .line 2107
    const-wide/16 v2, 0x0

    .line 2108
    .line 2109
    const/4 v4, 0x0

    .line 2110
    const/4 v5, 0x0

    .line 2111
    const/4 v7, 0x0

    .line 2112
    const-wide/16 v9, 0x0

    .line 2113
    .line 2114
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2115
    .line 2116
    .line 2117
    move-result v11

    .line 2118
    if-ge v11, v0, :cond_5b

    .line 2119
    .line 2120
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2121
    .line 2122
    .line 2123
    move-result v11

    .line 2124
    int-to-char v12, v11

    .line 2125
    packed-switch v12, :pswitch_data_9

    .line 2126
    .line 2127
    .line 2128
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2129
    .line 2130
    .line 2131
    goto :goto_1e

    .line 2132
    :pswitch_65
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 2133
    .line 2134
    .line 2135
    move-result-wide v9

    .line 2136
    goto :goto_1e

    .line 2137
    :pswitch_66
    sget-object v8, Lcom/google/android/gms/cast/zzat;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2138
    .line 2139
    invoke-static {v1, v11, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2140
    .line 2141
    .line 2142
    move-result-object v8

    .line 2143
    check-cast v8, Lcom/google/android/gms/cast/zzat;

    .line 2144
    .line 2145
    goto :goto_1e

    .line 2146
    :pswitch_67
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2147
    .line 2148
    .line 2149
    move-result v7

    .line 2150
    goto :goto_1e

    .line 2151
    :pswitch_68
    sget-object v6, Lcom/google/android/gms/cast/ApplicationMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2152
    .line 2153
    invoke-static {v1, v11, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2154
    .line 2155
    .line 2156
    move-result-object v6

    .line 2157
    check-cast v6, Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 2158
    .line 2159
    goto :goto_1e

    .line 2160
    :pswitch_69
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2161
    .line 2162
    .line 2163
    move-result v5

    .line 2164
    goto :goto_1e

    .line 2165
    :pswitch_6a
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2166
    .line 2167
    .line 2168
    move-result v4

    .line 2169
    goto :goto_1e

    .line 2170
    :pswitch_6b
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 2171
    .line 2172
    .line 2173
    move-result-wide v2

    .line 2174
    goto :goto_1e

    .line 2175
    :cond_5b
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2176
    .line 2177
    .line 2178
    new-instance v1, Lcom/google/android/gms/cast/internal/zzac;

    .line 2179
    .line 2180
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/cast/internal/zzac;-><init>(DZILcom/google/android/gms/cast/ApplicationMetadata;ILcom/google/android/gms/cast/zzat;D)V

    .line 2181
    .line 2182
    .line 2183
    return-object v1

    .line 2184
    :pswitch_6c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2185
    .line 2186
    .line 2187
    move-result v0

    .line 2188
    move-object/from16 v5, v19

    .line 2189
    .line 2190
    move-object v6, v5

    .line 2191
    move-object v7, v6

    .line 2192
    move-object v8, v7

    .line 2193
    move-object v9, v8

    .line 2194
    const/4 v2, 0x0

    .line 2195
    const/4 v3, 0x0

    .line 2196
    const/4 v4, 0x0

    .line 2197
    const/4 v10, 0x0

    .line 2198
    :goto_1f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2199
    .line 2200
    .line 2201
    move-result v11

    .line 2202
    if-ge v11, v0, :cond_5c

    .line 2203
    .line 2204
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2205
    .line 2206
    .line 2207
    move-result v11

    .line 2208
    int-to-char v12, v11

    .line 2209
    packed-switch v12, :pswitch_data_a

    .line 2210
    .line 2211
    .line 2212
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2213
    .line 2214
    .line 2215
    goto :goto_1f

    .line 2216
    :pswitch_6d
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2217
    .line 2218
    .line 2219
    move-result v10

    .line 2220
    goto :goto_1f

    .line 2221
    :pswitch_6e
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2222
    .line 2223
    .line 2224
    move-result-object v9

    .line 2225
    goto :goto_1f

    .line 2226
    :pswitch_6f
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2227
    .line 2228
    .line 2229
    move-result-object v8

    .line 2230
    goto :goto_1f

    .line 2231
    :pswitch_70
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2232
    .line 2233
    .line 2234
    move-result-object v7

    .line 2235
    goto :goto_1f

    .line 2236
    :pswitch_71
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2237
    .line 2238
    .line 2239
    move-result-object v6

    .line 2240
    goto :goto_1f

    .line 2241
    :pswitch_72
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2242
    .line 2243
    .line 2244
    move-result-object v5

    .line 2245
    goto :goto_1f

    .line 2246
    :pswitch_73
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2247
    .line 2248
    .line 2249
    move-result v4

    .line 2250
    goto :goto_1f

    .line 2251
    :pswitch_74
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2252
    .line 2253
    .line 2254
    move-result v3

    .line 2255
    goto :goto_1f

    .line 2256
    :pswitch_75
    invoke-static {v11, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2257
    .line 2258
    .line 2259
    move-result v2

    .line 2260
    goto :goto_1f

    .line 2261
    :cond_5c
    invoke-static {v0, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2262
    .line 2263
    .line 2264
    new-instance v1, Lcom/google/android/gms/cast/internal/zzaa;

    .line 2265
    .line 2266
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/cast/internal/zzaa;-><init>(IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2267
    .line 2268
    .line 2269
    return-object v1

    .line 2270
    nop

    .line 2271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6c
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_54
        :pswitch_49
        :pswitch_42
        :pswitch_41
        :pswitch_37
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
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
    :pswitch_data_1
    .packed-switch 0x2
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
    .line 2370
    .line 2371
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
    .end packed-switch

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
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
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
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    :pswitch_data_5
    .packed-switch 0x1
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
    .end packed-switch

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
    .line 2452
    .line 2453
    :pswitch_data_6
    .packed-switch 0x1
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
    .end packed-switch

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
    :pswitch_data_7
    .packed-switch 0x5
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
    .end packed-switch

    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    :pswitch_data_8
    .packed-switch 0x2
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
    .end packed-switch

    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    :pswitch_data_9
    .packed-switch 0x2
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
    .end packed-switch

    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    :pswitch_data_a
    .packed-switch 0x2
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ne2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaInfo;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/location/SleepSegmentRequest;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaError;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/location/SleepSegmentEvent;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/cast/LaunchOptions;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/location/SleepClassifyEvent;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/cast/zzbs;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/location/zzbq;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/location/zzbo;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/location/LocationSettingsStates;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/location/LocationSettingsResult;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/location/LocationSettingsRequest;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/location/zzbj;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/location/LocationResult;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/location/LocationRequest;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzbe;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/location/LocationAvailability;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzbc;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzba;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Lcom/google/android/gms/cast/AdBreakInfo;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Lcom/google/android/gms/common/Feature;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/google/android/gms/cast/internal/zza;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/google/android/gms/cast/zzat;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/gms/location/GeofencingRequest;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/cast/zzar;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/cast/CredentialsData;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zzai;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/cast/internal/zzac;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/google/android/gms/cast/internal/zzaa;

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
