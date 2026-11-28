.class public final Lׅ/qi2;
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
    iput p1, p0, Lׅ/qi2;->В:I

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
    .locals 45

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/qi2;->В:I

    .line 6
    .line 7
    const/4 v3, 0x6

    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    const/4 v9, 0x1

    .line 11
    const/4 v10, 0x4

    .line 12
    const/4 v11, 0x3

    .line 13
    const/4 v12, 0x2

    .line 14
    const/4 v13, 0x0

    .line 15
    packed-switch v2, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    move-object v3, v13

    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    const-wide/16 v7, 0x0

    .line 26
    .line 27
    const/4 v14, 0x0

    .line 28
    const-wide/16 v16, 0x0

    .line 29
    .line 30
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 31
    .line 32
    .line 33
    move-result v15

    .line 34
    if-ge v15, v2, :cond_5

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 37
    .line 38
    .line 39
    move-result v15

    .line 40
    int-to-char v6, v15

    .line 41
    if-eq v6, v9, :cond_4

    .line 42
    .line 43
    if-eq v6, v12, :cond_3

    .line 44
    .line 45
    if-eq v6, v11, :cond_2

    .line 46
    .line 47
    if-eq v6, v10, :cond_1

    .line 48
    .line 49
    const/4 v10, 0x5

    .line 50
    if-eq v6, v10, :cond_0

    .line 51
    .line 52
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 62
    .line 63
    .line 64
    move-result v14

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v7

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    sget-object v6, Lcom/google/android/gms/location/DetectedActivity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 77
    .line 78
    invoke-static {v1, v15, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    move-object v13, v6

    .line 83
    :goto_1
    const/4 v10, 0x4

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, Lcom/google/android/gms/location/ActivityRecognitionResult;

    .line 89
    .line 90
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 91
    .line 92
    .line 93
    if-eqz v13, :cond_6

    .line 94
    .line 95
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-lez v2, :cond_6

    .line 100
    .line 101
    const/4 v2, 0x1

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    const/4 v2, 0x0

    .line 104
    :goto_2
    const-string v6, "Must have at least 1 detected activity"

    .line 105
    .line 106
    invoke-static {v6, v2}, Lׅ/vp0;->Х(Ljava/lang/String;Z)V

    .line 107
    .line 108
    .line 109
    cmp-long v2, v4, v16

    .line 110
    .line 111
    if-lez v2, :cond_7

    .line 112
    .line 113
    cmp-long v2, v7, v16

    .line 114
    .line 115
    if-lez v2, :cond_7

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_7
    const/4 v9, 0x0

    .line 119
    :goto_3
    const-string v2, "Must set times"

    .line 120
    .line 121
    invoke-static {v2, v9}, Lׅ/vp0;->Х(Ljava/lang/String;Z)V

    .line 122
    .line 123
    .line 124
    iput-object v13, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->B:Ljava/util/ArrayList;

    .line 125
    .line 126
    iput-wide v4, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->A:J

    .line 127
    .line 128
    iput-wide v7, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->X:J

    .line 129
    .line 130
    iput v14, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->x:I

    .line 131
    .line 132
    iput-object v3, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->y:Landroid/os/Bundle;

    .line 133
    .line 134
    return-object v1

    .line 135
    :pswitch_0
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    sget-object v3, Lcom/google/android/gms/internal/location/zzj;->y:Lcom/google/android/gms/location/zzs;

    .line 140
    .line 141
    sget-object v4, Lcom/google/android/gms/internal/location/zzj;->x:Ljava/util/List;

    .line 142
    .line 143
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-ge v5, v2, :cond_b

    .line 148
    .line 149
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    int-to-char v6, v5

    .line 154
    if-eq v6, v9, :cond_a

    .line 155
    .line 156
    if-eq v6, v12, :cond_9

    .line 157
    .line 158
    if-eq v6, v11, :cond_8

    .line 159
    .line 160
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_8
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    move-object v13, v5

    .line 169
    goto :goto_4

    .line 170
    :cond_9
    sget-object v4, Lcom/google/android/gms/common/internal/ClientIdentity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 171
    .line 172
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    goto :goto_4

    .line 177
    :cond_a
    sget-object v3, Lcom/google/android/gms/location/zzs;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 178
    .line 179
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    check-cast v3, Lcom/google/android/gms/location/zzs;

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 187
    .line 188
    .line 189
    new-instance v1, Lcom/google/android/gms/internal/location/zzj;

    .line 190
    .line 191
    invoke-direct {v1, v3, v4, v13}, Lcom/google/android/gms/internal/location/zzj;-><init>(Lcom/google/android/gms/location/zzs;Ljava/util/List;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-object v1

    .line 195
    :pswitch_1
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    move-object v3, v13

    .line 200
    move-object v4, v3

    .line 201
    const/4 v14, 0x0

    .line 202
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-ge v5, v2, :cond_10

    .line 207
    .line 208
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    int-to-char v6, v5

    .line 213
    if-eq v6, v9, :cond_f

    .line 214
    .line 215
    if-eq v6, v12, :cond_e

    .line 216
    .line 217
    if-eq v6, v11, :cond_d

    .line 218
    .line 219
    const/4 v7, 0x4

    .line 220
    if-eq v6, v7, :cond_c

    .line 221
    .line 222
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_c
    sget-object v4, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 227
    .line 228
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    check-cast v4, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 236
    .line 237
    .line 238
    move-result v14

    .line 239
    goto :goto_5

    .line 240
    :cond_e
    sget-object v3, Lcom/google/android/gms/common/Feature;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 241
    .line 242
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    check-cast v3, [Lcom/google/android/gms/common/Feature;

    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_f
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 250
    .line 251
    .line 252
    move-result-object v13

    .line 253
    goto :goto_5

    .line 254
    :cond_10
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 255
    .line 256
    .line 257
    new-instance v1, Lcom/google/android/gms/common/internal/zzj;

    .line 258
    .line 259
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 260
    .line 261
    .line 262
    iput-object v13, v1, Lcom/google/android/gms/common/internal/zzj;->B:Landroid/os/Bundle;

    .line 263
    .line 264
    iput-object v3, v1, Lcom/google/android/gms/common/internal/zzj;->A:[Lcom/google/android/gms/common/Feature;

    .line 265
    .line 266
    iput v14, v1, Lcom/google/android/gms/common/internal/zzj;->X:I

    .line 267
    .line 268
    iput-object v4, v1, Lcom/google/android/gms/common/internal/zzj;->x:Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 269
    .line 270
    return-object v1

    .line 271
    :pswitch_2
    new-instance v2, Lcom/google/android/gms/common/internal/BinderWrapper;

    .line 272
    .line 273
    invoke-direct {v2, v1}, Lcom/google/android/gms/common/internal/BinderWrapper;-><init>(Landroid/os/Parcel;)V

    .line 274
    .line 275
    .line 276
    return-object v2

    .line 277
    :pswitch_3
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    const/4 v3, 0x0

    .line 282
    const/4 v4, 0x0

    .line 283
    const/4 v14, 0x0

    .line 284
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    if-ge v5, v2, :cond_14

    .line 289
    .line 290
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    int-to-char v6, v5

    .line 295
    if-eq v6, v12, :cond_13

    .line 296
    .line 297
    if-eq v6, v11, :cond_12

    .line 298
    .line 299
    const/4 v7, 0x4

    .line 300
    if-eq v6, v7, :cond_11

    .line 301
    .line 302
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 303
    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_11
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    goto :goto_6

    .line 311
    :cond_12
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    goto :goto_6

    .line 316
    :cond_13
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 317
    .line 318
    .line 319
    move-result v14

    .line 320
    goto :goto_6

    .line 321
    :cond_14
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 322
    .line 323
    .line 324
    new-instance v1, Lcom/google/android/gms/cast/framework/media/ImageHints;

    .line 325
    .line 326
    invoke-direct {v1, v14, v3, v4}, Lcom/google/android/gms/cast/framework/media/ImageHints;-><init>(III)V

    .line 327
    .line 328
    .line 329
    return-object v1

    .line 330
    :pswitch_4
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    move-object v6, v13

    .line 335
    move-object v8, v6

    .line 336
    const/4 v4, 0x0

    .line 337
    const/4 v5, 0x0

    .line 338
    const/4 v7, 0x0

    .line 339
    const/4 v9, 0x0

    .line 340
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    if-ge v3, v2, :cond_15

    .line 345
    .line 346
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    int-to-char v10, v3

    .line 351
    packed-switch v10, :pswitch_data_1

    .line 352
    .line 353
    .line 354
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 355
    .line 356
    .line 357
    goto :goto_7

    .line 358
    :pswitch_5
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 359
    .line 360
    .line 361
    move-result v9

    .line 362
    goto :goto_7

    .line 363
    :pswitch_6
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    goto :goto_7

    .line 368
    :pswitch_7
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 369
    .line 370
    .line 371
    move-result v7

    .line 372
    goto :goto_7

    .line 373
    :pswitch_8
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    goto :goto_7

    .line 378
    :pswitch_9
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    goto :goto_7

    .line 383
    :pswitch_a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    goto :goto_7

    .line 388
    :cond_15
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 389
    .line 390
    .line 391
    new-instance v3, Lcom/google/android/gms/internal/cast/zzfk;

    .line 392
    .line 393
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/internal/cast/zzfk;-><init>(IZLjava/util/ArrayList;ILjava/lang/String;Z)V

    .line 394
    .line 395
    .line 396
    return-object v3

    .line 397
    :pswitch_b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    const/4 v3, 0x0

    .line 402
    const/4 v4, 0x0

    .line 403
    const/4 v14, 0x0

    .line 404
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    if-ge v5, v2, :cond_19

    .line 409
    .line 410
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 411
    .line 412
    .line 413
    move-result v5

    .line 414
    int-to-char v6, v5

    .line 415
    if-eq v6, v12, :cond_18

    .line 416
    .line 417
    if-eq v6, v11, :cond_17

    .line 418
    .line 419
    const/4 v7, 0x4

    .line 420
    if-eq v6, v7, :cond_16

    .line 421
    .line 422
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 423
    .line 424
    .line 425
    goto :goto_8

    .line 426
    :cond_16
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 427
    .line 428
    .line 429
    move-result v4

    .line 430
    goto :goto_8

    .line 431
    :cond_17
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 432
    .line 433
    .line 434
    move-result v3

    .line 435
    goto :goto_8

    .line 436
    :cond_18
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 437
    .line 438
    .line 439
    move-result v14

    .line 440
    goto :goto_8

    .line 441
    :cond_19
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 442
    .line 443
    .line 444
    new-instance v1, Lcom/google/android/gms/internal/cast/zzff;

    .line 445
    .line 446
    invoke-direct {v1, v14, v3, v4}, Lcom/google/android/gms/internal/cast/zzff;-><init>(ZZI)V

    .line 447
    .line 448
    .line 449
    return-object v1

    .line 450
    :pswitch_c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    const/4 v3, 0x0

    .line 455
    const/4 v14, 0x0

    .line 456
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    if-ge v4, v2, :cond_1c

    .line 461
    .line 462
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    int-to-char v5, v4

    .line 467
    if-eq v5, v12, :cond_1b

    .line 468
    .line 469
    if-eq v5, v11, :cond_1a

    .line 470
    .line 471
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 472
    .line 473
    .line 474
    goto :goto_9

    .line 475
    :cond_1a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    goto :goto_9

    .line 480
    :cond_1b
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 481
    .line 482
    .line 483
    move-result v14

    .line 484
    goto :goto_9

    .line 485
    :cond_1c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 486
    .line 487
    .line 488
    new-instance v1, Lcom/google/android/gms/internal/cast/zzey;

    .line 489
    .line 490
    invoke-direct {v1, v3, v14}, Lcom/google/android/gms/internal/cast/zzey;-><init>(IZ)V

    .line 491
    .line 492
    .line 493
    return-object v1

    .line 494
    :pswitch_d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 495
    .line 496
    .line 497
    move-result v2

    .line 498
    const/4 v3, 0x0

    .line 499
    const/4 v14, 0x0

    .line 500
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    if-ge v4, v2, :cond_20

    .line 505
    .line 506
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 507
    .line 508
    .line 509
    move-result v4

    .line 510
    int-to-char v5, v4

    .line 511
    if-eq v5, v9, :cond_1f

    .line 512
    .line 513
    if-eq v5, v12, :cond_1e

    .line 514
    .line 515
    if-eq v5, v11, :cond_1d

    .line 516
    .line 517
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 518
    .line 519
    .line 520
    goto :goto_a

    .line 521
    :cond_1d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 522
    .line 523
    .line 524
    move-result v3

    .line 525
    goto :goto_a

    .line 526
    :cond_1e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 527
    .line 528
    .line 529
    move-result v14

    .line 530
    goto :goto_a

    .line 531
    :cond_1f
    sget-object v5, Lcom/google/android/gms/internal/cast/zzev;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 532
    .line 533
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 534
    .line 535
    .line 536
    move-result-object v13

    .line 537
    goto :goto_a

    .line 538
    :cond_20
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 539
    .line 540
    .line 541
    new-instance v1, Lcom/google/android/gms/internal/cast/zzew;

    .line 542
    .line 543
    invoke-direct {v1, v13, v14, v3}, Lcom/google/android/gms/internal/cast/zzew;-><init>(Ljava/util/ArrayList;ZZ)V

    .line 544
    .line 545
    .line 546
    return-object v1

    .line 547
    :pswitch_e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    move-object v3, v13

    .line 552
    move-object v4, v3

    .line 553
    move-object v5, v4

    .line 554
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 555
    .line 556
    .line 557
    move-result v6

    .line 558
    if-ge v6, v2, :cond_26

    .line 559
    .line 560
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 561
    .line 562
    .line 563
    move-result v6

    .line 564
    int-to-char v7, v6

    .line 565
    if-eq v7, v9, :cond_25

    .line 566
    .line 567
    if-eq v7, v12, :cond_24

    .line 568
    .line 569
    if-eq v7, v11, :cond_21

    .line 570
    .line 571
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 572
    .line 573
    .line 574
    goto :goto_b

    .line 575
    :cond_21
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 576
    .line 577
    .line 578
    move-result v5

    .line 579
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 580
    .line 581
    .line 582
    move-result v6

    .line 583
    if-nez v5, :cond_22

    .line 584
    .line 585
    move-object v5, v13

    .line 586
    goto :goto_b

    .line 587
    :cond_22
    new-instance v7, Ljava/util/ArrayList;

    .line 588
    .line 589
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 593
    .line 594
    .line 595
    move-result v8

    .line 596
    const/4 v10, 0x0

    .line 597
    :goto_c
    if-ge v10, v8, :cond_23

    .line 598
    .line 599
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 600
    .line 601
    .line 602
    move-result v14

    .line 603
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 604
    .line 605
    .line 606
    move-result-object v14

    .line 607
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    add-int/lit8 v10, v10, 0x1

    .line 611
    .line 612
    goto :goto_c

    .line 613
    :cond_23
    add-int/2addr v6, v5

    .line 614
    invoke-virtual {v1, v6}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 615
    .line 616
    .line 617
    move-object v5, v7

    .line 618
    goto :goto_b

    .line 619
    :cond_24
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->А(ILandroid/os/Parcel;)[B

    .line 620
    .line 621
    .line 622
    move-result-object v4

    .line 623
    goto :goto_b

    .line 624
    :cond_25
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v3

    .line 628
    goto :goto_b

    .line 629
    :cond_26
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 630
    .line 631
    .line 632
    new-instance v1, Lcom/google/android/gms/internal/cast/zzev;

    .line 633
    .line 634
    invoke-direct {v1, v3, v4, v5}, Lcom/google/android/gms/internal/cast/zzev;-><init>(Ljava/lang/String;[BLjava/util/ArrayList;)V

    .line 635
    .line 636
    .line 637
    return-object v1

    .line 638
    :pswitch_f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 639
    .line 640
    .line 641
    move-result v2

    .line 642
    move-object v3, v13

    .line 643
    move-object v4, v3

    .line 644
    const/4 v14, 0x0

    .line 645
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 646
    .line 647
    .line 648
    move-result v5

    .line 649
    if-ge v5, v2, :cond_2b

    .line 650
    .line 651
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 652
    .line 653
    .line 654
    move-result v5

    .line 655
    int-to-char v6, v5

    .line 656
    if-eq v6, v9, :cond_2a

    .line 657
    .line 658
    if-eq v6, v12, :cond_29

    .line 659
    .line 660
    if-eq v6, v11, :cond_28

    .line 661
    .line 662
    const/4 v7, 0x4

    .line 663
    if-eq v6, v7, :cond_27

    .line 664
    .line 665
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 666
    .line 667
    .line 668
    goto :goto_d

    .line 669
    :cond_27
    sget-object v4, Lcom/google/android/gms/common/ConnectionResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 670
    .line 671
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 672
    .line 673
    .line 674
    move-result-object v4

    .line 675
    check-cast v4, Lcom/google/android/gms/common/ConnectionResult;

    .line 676
    .line 677
    goto :goto_d

    .line 678
    :cond_28
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 679
    .line 680
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    check-cast v3, Landroid/app/PendingIntent;

    .line 685
    .line 686
    goto :goto_d

    .line 687
    :cond_29
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v13

    .line 691
    goto :goto_d

    .line 692
    :cond_2a
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 693
    .line 694
    .line 695
    move-result v14

    .line 696
    goto :goto_d

    .line 697
    :cond_2b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 698
    .line 699
    .line 700
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 701
    .line 702
    invoke-direct {v1, v14, v13, v3, v4}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 703
    .line 704
    .line 705
    return-object v1

    .line 706
    :pswitch_10
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 707
    .line 708
    .line 709
    move-result v2

    .line 710
    const/4 v3, 0x0

    .line 711
    const/4 v4, 0x0

    .line 712
    const/4 v14, 0x0

    .line 713
    :goto_e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 714
    .line 715
    .line 716
    move-result v5

    .line 717
    if-ge v5, v2, :cond_2f

    .line 718
    .line 719
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 720
    .line 721
    .line 722
    move-result v5

    .line 723
    int-to-char v6, v5

    .line 724
    if-eq v6, v12, :cond_2e

    .line 725
    .line 726
    if-eq v6, v11, :cond_2d

    .line 727
    .line 728
    const/4 v7, 0x4

    .line 729
    if-eq v6, v7, :cond_2c

    .line 730
    .line 731
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 732
    .line 733
    .line 734
    goto :goto_e

    .line 735
    :cond_2c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 736
    .line 737
    .line 738
    move-result v4

    .line 739
    goto :goto_e

    .line 740
    :cond_2d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 741
    .line 742
    .line 743
    move-result v3

    .line 744
    goto :goto_e

    .line 745
    :cond_2e
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 746
    .line 747
    .line 748
    move-result v14

    .line 749
    goto :goto_e

    .line 750
    :cond_2f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 751
    .line 752
    .line 753
    new-instance v1, Lcom/google/android/gms/cast/VideoInfo;

    .line 754
    .line 755
    invoke-direct {v1, v14, v3, v4}, Lcom/google/android/gms/cast/VideoInfo;-><init>(III)V

    .line 756
    .line 757
    .line 758
    return-object v1

    .line 759
    :pswitch_11
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 760
    .line 761
    .line 762
    move-result v2

    .line 763
    move-object v3, v13

    .line 764
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 765
    .line 766
    .line 767
    move-result v4

    .line 768
    if-ge v4, v2, :cond_32

    .line 769
    .line 770
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 771
    .line 772
    .line 773
    move-result v4

    .line 774
    int-to-char v5, v4

    .line 775
    if-eq v5, v12, :cond_31

    .line 776
    .line 777
    if-eq v5, v11, :cond_30

    .line 778
    .line 779
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 780
    .line 781
    .line 782
    goto :goto_f

    .line 783
    :cond_30
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v3

    .line 787
    goto :goto_f

    .line 788
    :cond_31
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v13

    .line 792
    goto :goto_f

    .line 793
    :cond_32
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 794
    .line 795
    .line 796
    new-instance v1, Lcom/google/android/gms/cast/VastAdsRequest;

    .line 797
    .line 798
    invoke-direct {v1, v13, v3}, Lcom/google/android/gms/cast/VastAdsRequest;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    return-object v1

    .line 802
    :pswitch_12
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 803
    .line 804
    .line 805
    move-result v2

    .line 806
    const/4 v3, 0x0

    .line 807
    move-object/from16 v25, v13

    .line 808
    .line 809
    move-object/from16 v28, v25

    .line 810
    .line 811
    const/16 v17, 0x0

    .line 812
    .line 813
    const/16 v18, 0x0

    .line 814
    .line 815
    const/16 v19, 0x0

    .line 816
    .line 817
    const/16 v20, 0x0

    .line 818
    .line 819
    const/16 v21, 0x0

    .line 820
    .line 821
    const/16 v22, 0x0

    .line 822
    .line 823
    const/16 v23, 0x0

    .line 824
    .line 825
    const/16 v24, 0x0

    .line 826
    .line 827
    const/16 v26, 0x0

    .line 828
    .line 829
    const/16 v27, 0x0

    .line 830
    .line 831
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 832
    .line 833
    .line 834
    move-result v3

    .line 835
    if-ge v3, v2, :cond_33

    .line 836
    .line 837
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 838
    .line 839
    .line 840
    move-result v3

    .line 841
    int-to-char v4, v3

    .line 842
    packed-switch v4, :pswitch_data_2

    .line 843
    .line 844
    .line 845
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 846
    .line 847
    .line 848
    goto :goto_10

    .line 849
    :pswitch_13
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    move-result-object v28

    .line 853
    goto :goto_10

    .line 854
    :pswitch_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 855
    .line 856
    .line 857
    move-result v27

    .line 858
    goto :goto_10

    .line 859
    :pswitch_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 860
    .line 861
    .line 862
    move-result v26

    .line 863
    goto :goto_10

    .line 864
    :pswitch_16
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v25

    .line 868
    goto :goto_10

    .line 869
    :pswitch_17
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 870
    .line 871
    .line 872
    move-result v24

    .line 873
    goto :goto_10

    .line 874
    :pswitch_18
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 875
    .line 876
    .line 877
    move-result v23

    .line 878
    goto :goto_10

    .line 879
    :pswitch_19
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 880
    .line 881
    .line 882
    move-result v22

    .line 883
    goto :goto_10

    .line 884
    :pswitch_1a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 885
    .line 886
    .line 887
    move-result v21

    .line 888
    goto :goto_10

    .line 889
    :pswitch_1b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 890
    .line 891
    .line 892
    move-result v20

    .line 893
    goto :goto_10

    .line 894
    :pswitch_1c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 895
    .line 896
    .line 897
    move-result v19

    .line 898
    goto :goto_10

    .line 899
    :pswitch_1d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 900
    .line 901
    .line 902
    move-result v18

    .line 903
    goto :goto_10

    .line 904
    :pswitch_1e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 905
    .line 906
    .line 907
    move-result v17

    .line 908
    goto :goto_10

    .line 909
    :cond_33
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 910
    .line 911
    .line 912
    new-instance v16, Lcom/google/android/gms/cast/TextTrackStyle;

    .line 913
    .line 914
    invoke-direct/range {v16 .. v28}, Lcom/google/android/gms/cast/TextTrackStyle;-><init>(FIIIIIIILjava/lang/String;IILjava/lang/String;)V

    .line 915
    .line 916
    .line 917
    return-object v16

    .line 918
    :pswitch_1f
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 919
    .line 920
    .line 921
    move-result v2

    .line 922
    move-object v3, v13

    .line 923
    move-object v4, v3

    .line 924
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 925
    .line 926
    .line 927
    move-result v5

    .line 928
    if-ge v5, v2, :cond_36

    .line 929
    .line 930
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 931
    .line 932
    .line 933
    move-result v5

    .line 934
    int-to-char v6, v5

    .line 935
    if-eq v6, v12, :cond_35

    .line 936
    .line 937
    if-eq v6, v11, :cond_34

    .line 938
    .line 939
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 940
    .line 941
    .line 942
    goto :goto_11

    .line 943
    :cond_34
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object v4

    .line 947
    goto :goto_11

    .line 948
    :cond_35
    sget-object v3, Lcom/google/android/gms/cast/MediaLoadRequestData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 949
    .line 950
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 951
    .line 952
    .line 953
    move-result-object v3

    .line 954
    check-cast v3, Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 955
    .line 956
    goto :goto_11

    .line 957
    :cond_36
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 958
    .line 959
    .line 960
    new-instance v1, Lcom/google/android/gms/cast/SessionState;

    .line 961
    .line 962
    sget-object v2, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 963
    .line 964
    if-nez v4, :cond_37

    .line 965
    .line 966
    goto :goto_12

    .line 967
    :cond_37
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 968
    .line 969
    invoke-direct {v2, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 970
    .line 971
    .line 972
    move-object v13, v2

    .line 973
    :catch_0
    :goto_12
    invoke-direct {v1, v3, v13}, Lcom/google/android/gms/cast/SessionState;-><init>(Lcom/google/android/gms/cast/MediaLoadRequestData;Lorg/json/JSONObject;)V

    .line 974
    .line 975
    .line 976
    return-object v1

    .line 977
    :pswitch_20
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 978
    .line 979
    .line 980
    move-result v2

    .line 981
    move-object/from16 v17, v13

    .line 982
    .line 983
    move-object/from16 v18, v17

    .line 984
    .line 985
    move-object/from16 v19, v18

    .line 986
    .line 987
    move-object/from16 v20, v19

    .line 988
    .line 989
    move-object/from16 v21, v20

    .line 990
    .line 991
    move-object/from16 v22, v21

    .line 992
    .line 993
    move-object/from16 v23, v22

    .line 994
    .line 995
    move-object/from16 v24, v23

    .line 996
    .line 997
    move-object/from16 v25, v24

    .line 998
    .line 999
    const/16 v26, 0x0

    .line 1000
    .line 1001
    :goto_13
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1002
    .line 1003
    .line 1004
    move-result v3

    .line 1005
    if-ge v3, v2, :cond_38

    .line 1006
    .line 1007
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1008
    .line 1009
    .line 1010
    move-result v3

    .line 1011
    int-to-char v4, v3

    .line 1012
    packed-switch v4, :pswitch_data_3

    .line 1013
    .line 1014
    .line 1015
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1016
    .line 1017
    .line 1018
    goto :goto_13

    .line 1019
    :pswitch_21
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1020
    .line 1021
    .line 1022
    move-result v26

    .line 1023
    goto :goto_13

    .line 1024
    :pswitch_22
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v25

    .line 1028
    goto :goto_13

    .line 1029
    :pswitch_23
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v24

    .line 1033
    goto :goto_13

    .line 1034
    :pswitch_24
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v23

    .line 1038
    goto :goto_13

    .line 1039
    :pswitch_25
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v22

    .line 1043
    goto :goto_13

    .line 1044
    :pswitch_26
    sget-object v4, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1045
    .line 1046
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v3

    .line 1050
    move-object/from16 v21, v3

    .line 1051
    .line 1052
    check-cast v21, Landroid/net/Uri;

    .line 1053
    .line 1054
    goto :goto_13

    .line 1055
    :pswitch_27
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v20

    .line 1059
    goto :goto_13

    .line 1060
    :pswitch_28
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v19

    .line 1064
    goto :goto_13

    .line 1065
    :pswitch_29
    sget-object v4, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1066
    .line 1067
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1068
    .line 1069
    .line 1070
    goto :goto_13

    .line 1071
    :pswitch_2a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v18

    .line 1075
    goto :goto_13

    .line 1076
    :pswitch_2b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v17

    .line 1080
    goto :goto_13

    .line 1081
    :cond_38
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1082
    .line 1083
    .line 1084
    new-instance v16, Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 1085
    .line 1086
    invoke-direct/range {v16 .. v26}, Lcom/google/android/gms/cast/ApplicationMetadata;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;I)V

    .line 1087
    .line 1088
    .line 1089
    return-object v16

    .line 1090
    :pswitch_2c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1091
    .line 1092
    .line 1093
    move-result v2

    .line 1094
    const/4 v14, 0x0

    .line 1095
    :goto_14
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1096
    .line 1097
    .line 1098
    move-result v3

    .line 1099
    if-ge v3, v2, :cond_3b

    .line 1100
    .line 1101
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1102
    .line 1103
    .line 1104
    move-result v3

    .line 1105
    int-to-char v4, v3

    .line 1106
    if-eq v4, v9, :cond_3a

    .line 1107
    .line 1108
    if-eq v4, v12, :cond_39

    .line 1109
    .line 1110
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1111
    .line 1112
    .line 1113
    goto :goto_14

    .line 1114
    :cond_39
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v13

    .line 1118
    goto :goto_14

    .line 1119
    :cond_3a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1120
    .line 1121
    .line 1122
    move-result v14

    .line 1123
    goto :goto_14

    .line 1124
    :cond_3b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1125
    .line 1126
    .line 1127
    new-instance v1, Lcom/google/android/gms/common/api/Scope;

    .line 1128
    .line 1129
    invoke-direct {v1, v14, v13}, Lcom/google/android/gms/common/api/Scope;-><init>(ILjava/lang/String;)V

    .line 1130
    .line 1131
    .line 1132
    return-object v1

    .line 1133
    :pswitch_2d
    const-wide/16 v16, 0x0

    .line 1134
    .line 1135
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1136
    .line 1137
    .line 1138
    move-result v2

    .line 1139
    move-object v3, v13

    .line 1140
    move-object/from16 v22, v3

    .line 1141
    .line 1142
    move-object/from16 v23, v22

    .line 1143
    .line 1144
    move-object/from16 v24, v23

    .line 1145
    .line 1146
    move-object/from16 v25, v24

    .line 1147
    .line 1148
    move-object/from16 v27, v25

    .line 1149
    .line 1150
    move-wide/from16 v19, v16

    .line 1151
    .line 1152
    const/16 v21, 0x0

    .line 1153
    .line 1154
    const/16 v26, 0x0

    .line 1155
    .line 1156
    :goto_15
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1157
    .line 1158
    .line 1159
    move-result v4

    .line 1160
    if-ge v4, v2, :cond_3c

    .line 1161
    .line 1162
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1163
    .line 1164
    .line 1165
    move-result v4

    .line 1166
    int-to-char v5, v4

    .line 1167
    packed-switch v5, :pswitch_data_4

    .line 1168
    .line 1169
    .line 1170
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1171
    .line 1172
    .line 1173
    goto :goto_15

    .line 1174
    :pswitch_2e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v3

    .line 1178
    goto :goto_15

    .line 1179
    :pswitch_2f
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v27

    .line 1183
    goto :goto_15

    .line 1184
    :pswitch_30
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1185
    .line 1186
    .line 1187
    move-result v4

    .line 1188
    move/from16 v26, v4

    .line 1189
    .line 1190
    goto :goto_15

    .line 1191
    :pswitch_31
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v25

    .line 1195
    goto :goto_15

    .line 1196
    :pswitch_32
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v24

    .line 1200
    goto :goto_15

    .line 1201
    :pswitch_33
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v23

    .line 1205
    goto :goto_15

    .line 1206
    :pswitch_34
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v22

    .line 1210
    goto :goto_15

    .line 1211
    :pswitch_35
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1212
    .line 1213
    .line 1214
    move-result v4

    .line 1215
    move/from16 v21, v4

    .line 1216
    .line 1217
    goto :goto_15

    .line 1218
    :pswitch_36
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1219
    .line 1220
    .line 1221
    move-result-wide v4

    .line 1222
    move-wide/from16 v19, v4

    .line 1223
    .line 1224
    goto :goto_15

    .line 1225
    :cond_3c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1226
    .line 1227
    .line 1228
    new-instance v18, Lcom/google/android/gms/cast/MediaTrack;

    .line 1229
    .line 1230
    sget-object v1, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 1231
    .line 1232
    if-nez v3, :cond_3d

    .line 1233
    .line 1234
    :catch_1
    move-object/from16 v28, v13

    .line 1235
    .line 1236
    goto :goto_16

    .line 1237
    :cond_3d
    :try_start_1
    new-instance v1, Lorg/json/JSONObject;

    .line 1238
    .line 1239
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1240
    .line 1241
    .line 1242
    move-object/from16 v28, v1

    .line 1243
    .line 1244
    :goto_16
    invoke-direct/range {v18 .. v28}, Lcom/google/android/gms/cast/MediaTrack;-><init>(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lorg/json/JSONObject;)V

    .line 1245
    .line 1246
    .line 1247
    return-object v18

    .line 1248
    :pswitch_37
    const-wide/16 v16, 0x0

    .line 1249
    .line 1250
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1251
    .line 1252
    .line 1253
    move-result v2

    .line 1254
    move-wide/from16 v23, v4

    .line 1255
    .line 1256
    move-wide/from16 v31, v23

    .line 1257
    .line 1258
    move-object/from16 v19, v13

    .line 1259
    .line 1260
    move-object/from16 v34, v19

    .line 1261
    .line 1262
    move-object/from16 v37, v34

    .line 1263
    .line 1264
    move-object/from16 v39, v37

    .line 1265
    .line 1266
    move-object/from16 v41, v39

    .line 1267
    .line 1268
    move-object/from16 v42, v41

    .line 1269
    .line 1270
    move-object/from16 v43, v42

    .line 1271
    .line 1272
    move-object/from16 v44, v43

    .line 1273
    .line 1274
    move-wide/from16 v20, v16

    .line 1275
    .line 1276
    move-wide/from16 v27, v20

    .line 1277
    .line 1278
    move-wide/from16 v29, v27

    .line 1279
    .line 1280
    const/16 v22, 0x0

    .line 1281
    .line 1282
    const/16 v25, 0x0

    .line 1283
    .line 1284
    const/16 v26, 0x0

    .line 1285
    .line 1286
    const/16 v33, 0x0

    .line 1287
    .line 1288
    const/16 v35, 0x0

    .line 1289
    .line 1290
    const/16 v36, 0x0

    .line 1291
    .line 1292
    const/16 v38, 0x0

    .line 1293
    .line 1294
    const/16 v40, 0x0

    .line 1295
    .line 1296
    :goto_17
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1297
    .line 1298
    .line 1299
    move-result v3

    .line 1300
    if-ge v3, v2, :cond_3e

    .line 1301
    .line 1302
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1303
    .line 1304
    .line 1305
    move-result v3

    .line 1306
    int-to-char v4, v3

    .line 1307
    packed-switch v4, :pswitch_data_5

    .line 1308
    .line 1309
    .line 1310
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1311
    .line 1312
    .line 1313
    goto :goto_17

    .line 1314
    :pswitch_38
    sget-object v4, Lcom/google/android/gms/cast/MediaQueueData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1315
    .line 1316
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v3

    .line 1320
    check-cast v3, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1321
    .line 1322
    move-object/from16 v44, v3

    .line 1323
    .line 1324
    goto :goto_17

    .line 1325
    :pswitch_39
    sget-object v4, Lcom/google/android/gms/cast/MediaLiveSeekableRange;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1326
    .line 1327
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v3

    .line 1331
    check-cast v3, Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 1332
    .line 1333
    move-object/from16 v43, v3

    .line 1334
    .line 1335
    goto :goto_17

    .line 1336
    :pswitch_3a
    sget-object v4, Lcom/google/android/gms/cast/VideoInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1337
    .line 1338
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v3

    .line 1342
    check-cast v3, Lcom/google/android/gms/cast/VideoInfo;

    .line 1343
    .line 1344
    move-object/from16 v42, v3

    .line 1345
    .line 1346
    goto :goto_17

    .line 1347
    :pswitch_3b
    sget-object v4, Lcom/google/android/gms/cast/AdBreakStatus;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1348
    .line 1349
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v3

    .line 1353
    check-cast v3, Lcom/google/android/gms/cast/AdBreakStatus;

    .line 1354
    .line 1355
    move-object/from16 v41, v3

    .line 1356
    .line 1357
    goto :goto_17

    .line 1358
    :pswitch_3c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1359
    .line 1360
    .line 1361
    move-result v3

    .line 1362
    move/from16 v40, v3

    .line 1363
    .line 1364
    goto :goto_17

    .line 1365
    :pswitch_3d
    sget-object v4, Lcom/google/android/gms/cast/MediaQueueItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1366
    .line 1367
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v3

    .line 1371
    move-object/from16 v39, v3

    .line 1372
    .line 1373
    goto :goto_17

    .line 1374
    :pswitch_3e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1375
    .line 1376
    .line 1377
    move-result v3

    .line 1378
    move/from16 v38, v3

    .line 1379
    .line 1380
    goto :goto_17

    .line 1381
    :pswitch_3f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v3

    .line 1385
    move-object/from16 v37, v3

    .line 1386
    .line 1387
    goto :goto_17

    .line 1388
    :pswitch_40
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1389
    .line 1390
    .line 1391
    move-result v3

    .line 1392
    move/from16 v36, v3

    .line 1393
    .line 1394
    goto :goto_17

    .line 1395
    :pswitch_41
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1396
    .line 1397
    .line 1398
    move-result v3

    .line 1399
    move/from16 v35, v3

    .line 1400
    .line 1401
    goto :goto_17

    .line 1402
    :pswitch_42
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->х(ILandroid/os/Parcel;)[J

    .line 1403
    .line 1404
    .line 1405
    move-result-object v3

    .line 1406
    move-object/from16 v34, v3

    .line 1407
    .line 1408
    goto :goto_17

    .line 1409
    :pswitch_43
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1410
    .line 1411
    .line 1412
    move-result v3

    .line 1413
    move/from16 v33, v3

    .line 1414
    .line 1415
    goto :goto_17

    .line 1416
    :pswitch_44
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1417
    .line 1418
    .line 1419
    move-result-wide v3

    .line 1420
    move-wide/from16 v31, v3

    .line 1421
    .line 1422
    goto :goto_17

    .line 1423
    :pswitch_45
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1424
    .line 1425
    .line 1426
    move-result-wide v3

    .line 1427
    move-wide/from16 v29, v3

    .line 1428
    .line 1429
    goto/16 :goto_17

    .line 1430
    .line 1431
    :pswitch_46
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1432
    .line 1433
    .line 1434
    move-result-wide v3

    .line 1435
    move-wide/from16 v27, v3

    .line 1436
    .line 1437
    goto/16 :goto_17

    .line 1438
    .line 1439
    :pswitch_47
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1440
    .line 1441
    .line 1442
    move-result v3

    .line 1443
    move/from16 v26, v3

    .line 1444
    .line 1445
    goto/16 :goto_17

    .line 1446
    .line 1447
    :pswitch_48
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1448
    .line 1449
    .line 1450
    move-result v3

    .line 1451
    move/from16 v25, v3

    .line 1452
    .line 1453
    goto/16 :goto_17

    .line 1454
    .line 1455
    :pswitch_49
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1456
    .line 1457
    .line 1458
    move-result-wide v3

    .line 1459
    move-wide/from16 v23, v3

    .line 1460
    .line 1461
    goto/16 :goto_17

    .line 1462
    .line 1463
    :pswitch_4a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1464
    .line 1465
    .line 1466
    move-result v3

    .line 1467
    move/from16 v22, v3

    .line 1468
    .line 1469
    goto/16 :goto_17

    .line 1470
    .line 1471
    :pswitch_4b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1472
    .line 1473
    .line 1474
    move-result-wide v3

    .line 1475
    move-wide/from16 v20, v3

    .line 1476
    .line 1477
    goto/16 :goto_17

    .line 1478
    .line 1479
    :pswitch_4c
    sget-object v4, Lcom/google/android/gms/cast/MediaInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1480
    .line 1481
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v3

    .line 1485
    check-cast v3, Lcom/google/android/gms/cast/MediaInfo;

    .line 1486
    .line 1487
    move-object/from16 v19, v3

    .line 1488
    .line 1489
    goto/16 :goto_17

    .line 1490
    .line 1491
    :cond_3e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1492
    .line 1493
    .line 1494
    new-instance v18, Lcom/google/android/gms/cast/MediaStatus;

    .line 1495
    .line 1496
    invoke-direct/range {v18 .. v44}, Lcom/google/android/gms/cast/MediaStatus;-><init>(Lcom/google/android/gms/cast/MediaInfo;JIDIIJJDZ[JIILjava/lang/String;ILjava/util/ArrayList;ZLcom/google/android/gms/cast/AdBreakStatus;Lcom/google/android/gms/cast/VideoInfo;Lcom/google/android/gms/cast/MediaLiveSeekableRange;Lcom/google/android/gms/cast/MediaQueueData;)V

    .line 1497
    .line 1498
    .line 1499
    return-object v18

    .line 1500
    :pswitch_4d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1501
    .line 1502
    .line 1503
    move-result v2

    .line 1504
    move-wide/from16 v20, v4

    .line 1505
    .line 1506
    move-wide/from16 v22, v20

    .line 1507
    .line 1508
    move-wide/from16 v24, v22

    .line 1509
    .line 1510
    move-object/from16 v17, v13

    .line 1511
    .line 1512
    move-object/from16 v26, v17

    .line 1513
    .line 1514
    move-object/from16 v27, v26

    .line 1515
    .line 1516
    const/16 v18, 0x0

    .line 1517
    .line 1518
    const/16 v19, 0x0

    .line 1519
    .line 1520
    :goto_18
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1521
    .line 1522
    .line 1523
    move-result v3

    .line 1524
    if-ge v3, v2, :cond_3f

    .line 1525
    .line 1526
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1527
    .line 1528
    .line 1529
    move-result v3

    .line 1530
    int-to-char v4, v3

    .line 1531
    packed-switch v4, :pswitch_data_6

    .line 1532
    .line 1533
    .line 1534
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1535
    .line 1536
    .line 1537
    goto :goto_18

    .line 1538
    :pswitch_4e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v3

    .line 1542
    move-object/from16 v27, v3

    .line 1543
    .line 1544
    goto :goto_18

    .line 1545
    :pswitch_4f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->х(ILandroid/os/Parcel;)[J

    .line 1546
    .line 1547
    .line 1548
    move-result-object v3

    .line 1549
    move-object/from16 v26, v3

    .line 1550
    .line 1551
    goto :goto_18

    .line 1552
    :pswitch_50
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1553
    .line 1554
    .line 1555
    move-result-wide v3

    .line 1556
    move-wide/from16 v24, v3

    .line 1557
    .line 1558
    goto :goto_18

    .line 1559
    :pswitch_51
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1560
    .line 1561
    .line 1562
    move-result-wide v3

    .line 1563
    move-wide/from16 v22, v3

    .line 1564
    .line 1565
    goto :goto_18

    .line 1566
    :pswitch_52
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1567
    .line 1568
    .line 1569
    move-result-wide v3

    .line 1570
    move-wide/from16 v20, v3

    .line 1571
    .line 1572
    goto :goto_18

    .line 1573
    :pswitch_53
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1574
    .line 1575
    .line 1576
    move-result v3

    .line 1577
    move/from16 v19, v3

    .line 1578
    .line 1579
    goto :goto_18

    .line 1580
    :pswitch_54
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1581
    .line 1582
    .line 1583
    move-result v3

    .line 1584
    move/from16 v18, v3

    .line 1585
    .line 1586
    goto :goto_18

    .line 1587
    :pswitch_55
    sget-object v4, Lcom/google/android/gms/cast/MediaInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1588
    .line 1589
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1590
    .line 1591
    .line 1592
    move-result-object v3

    .line 1593
    check-cast v3, Lcom/google/android/gms/cast/MediaInfo;

    .line 1594
    .line 1595
    move-object/from16 v17, v3

    .line 1596
    .line 1597
    goto :goto_18

    .line 1598
    :cond_3f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1599
    .line 1600
    .line 1601
    new-instance v16, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 1602
    .line 1603
    invoke-direct/range {v16 .. v27}, Lcom/google/android/gms/cast/MediaQueueItem;-><init>(Lcom/google/android/gms/cast/MediaInfo;IZDDD[JLjava/lang/String;)V

    .line 1604
    .line 1605
    .line 1606
    return-object v16

    .line 1607
    :pswitch_56
    const-wide/16 v16, 0x0

    .line 1608
    .line 1609
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1610
    .line 1611
    .line 1612
    move-result v2

    .line 1613
    move-object v3, v13

    .line 1614
    move-object v4, v3

    .line 1615
    move-object v5, v4

    .line 1616
    move-object v6, v5

    .line 1617
    move-wide/from16 v7, v16

    .line 1618
    .line 1619
    const/4 v9, 0x0

    .line 1620
    const/4 v10, 0x0

    .line 1621
    const/4 v11, 0x0

    .line 1622
    const/4 v14, 0x0

    .line 1623
    :goto_19
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1624
    .line 1625
    .line 1626
    move-result v12

    .line 1627
    if-ge v12, v2, :cond_40

    .line 1628
    .line 1629
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1630
    .line 1631
    .line 1632
    move-result v12

    .line 1633
    int-to-char v15, v12

    .line 1634
    packed-switch v15, :pswitch_data_7

    .line 1635
    .line 1636
    .line 1637
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1638
    .line 1639
    .line 1640
    goto :goto_19

    .line 1641
    :pswitch_57
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1642
    .line 1643
    .line 1644
    move-result v11

    .line 1645
    goto :goto_19

    .line 1646
    :pswitch_58
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1647
    .line 1648
    .line 1649
    move-result-wide v7

    .line 1650
    goto :goto_19

    .line 1651
    :pswitch_59
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1652
    .line 1653
    .line 1654
    move-result v10

    .line 1655
    goto :goto_19

    .line 1656
    :pswitch_5a
    sget-object v6, Lcom/google/android/gms/cast/MediaQueueItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1657
    .line 1658
    invoke-static {v1, v12, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1659
    .line 1660
    .line 1661
    move-result-object v6

    .line 1662
    goto :goto_19

    .line 1663
    :pswitch_5b
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1664
    .line 1665
    .line 1666
    move-result v9

    .line 1667
    goto :goto_19

    .line 1668
    :pswitch_5c
    sget-object v5, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1669
    .line 1670
    invoke-static {v1, v12, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1671
    .line 1672
    .line 1673
    move-result-object v5

    .line 1674
    check-cast v5, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1675
    .line 1676
    goto :goto_19

    .line 1677
    :pswitch_5d
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1678
    .line 1679
    .line 1680
    move-result-object v4

    .line 1681
    goto :goto_19

    .line 1682
    :pswitch_5e
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1683
    .line 1684
    .line 1685
    move-result v12

    .line 1686
    move v14, v12

    .line 1687
    goto :goto_19

    .line 1688
    :pswitch_5f
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1689
    .line 1690
    .line 1691
    move-result-object v3

    .line 1692
    goto :goto_19

    .line 1693
    :pswitch_60
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1694
    .line 1695
    .line 1696
    move-result-object v12

    .line 1697
    move-object v13, v12

    .line 1698
    goto :goto_19

    .line 1699
    :cond_40
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1700
    .line 1701
    .line 1702
    new-instance v1, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1703
    .line 1704
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1705
    .line 1706
    .line 1707
    iput-object v13, v1, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1708
    .line 1709
    iput-object v3, v1, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1710
    .line 1711
    iput v14, v1, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1712
    .line 1713
    iput-object v4, v1, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1714
    .line 1715
    iput-object v5, v1, Lcom/google/android/gms/cast/MediaQueueData;->y:Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1716
    .line 1717
    iput v9, v1, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1718
    .line 1719
    iput-object v6, v1, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1720
    .line 1721
    iput v10, v1, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1722
    .line 1723
    iput-wide v7, v1, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1724
    .line 1725
    iput-boolean v11, v1, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1726
    .line 1727
    return-object v1

    .line 1728
    :pswitch_61
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1729
    .line 1730
    .line 1731
    move-result v2

    .line 1732
    move-object v6, v13

    .line 1733
    move-object v7, v6

    .line 1734
    const/4 v14, 0x0

    .line 1735
    :goto_1a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1736
    .line 1737
    .line 1738
    move-result v8

    .line 1739
    if-ge v8, v2, :cond_46

    .line 1740
    .line 1741
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1742
    .line 1743
    .line 1744
    move-result v8

    .line 1745
    int-to-char v9, v8

    .line 1746
    if-eq v9, v12, :cond_45

    .line 1747
    .line 1748
    if-eq v9, v11, :cond_44

    .line 1749
    .line 1750
    const/4 v10, 0x4

    .line 1751
    if-eq v9, v10, :cond_43

    .line 1752
    .line 1753
    const/4 v10, 0x5

    .line 1754
    if-eq v9, v10, :cond_42

    .line 1755
    .line 1756
    if-eq v9, v3, :cond_41

    .line 1757
    .line 1758
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1759
    .line 1760
    .line 1761
    goto :goto_1a

    .line 1762
    :cond_41
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1763
    .line 1764
    .line 1765
    move-result-wide v4

    .line 1766
    goto :goto_1a

    .line 1767
    :cond_42
    sget-object v7, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1768
    .line 1769
    invoke-static {v1, v8, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v7

    .line 1773
    goto :goto_1a

    .line 1774
    :cond_43
    sget-object v6, Lcom/google/android/gms/cast/MediaMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1775
    .line 1776
    invoke-static {v1, v8, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v6

    .line 1780
    goto :goto_1a

    .line 1781
    :cond_44
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1782
    .line 1783
    .line 1784
    move-result-object v8

    .line 1785
    move-object v13, v8

    .line 1786
    goto :goto_1a

    .line 1787
    :cond_45
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1788
    .line 1789
    .line 1790
    move-result v8

    .line 1791
    move v14, v8

    .line 1792
    goto :goto_1a

    .line 1793
    :cond_46
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1794
    .line 1795
    .line 1796
    new-instance v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1797
    .line 1798
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1799
    .line 1800
    .line 1801
    iput v14, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1802
    .line 1803
    iput-object v13, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->A:Ljava/lang/String;

    .line 1804
    .line 1805
    iput-object v6, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->X:Ljava/util/List;

    .line 1806
    .line 1807
    iput-object v7, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->x:Ljava/util/List;

    .line 1808
    .line 1809
    iput-wide v4, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1810
    .line 1811
    return-object v1

    .line 1812
    :pswitch_62
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1813
    .line 1814
    .line 1815
    move-result v2

    .line 1816
    move-object v3, v13

    .line 1817
    const/4 v14, 0x0

    .line 1818
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1819
    .line 1820
    .line 1821
    move-result v4

    .line 1822
    if-ge v4, v2, :cond_4a

    .line 1823
    .line 1824
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1825
    .line 1826
    .line 1827
    move-result v4

    .line 1828
    int-to-char v5, v4

    .line 1829
    if-eq v5, v12, :cond_49

    .line 1830
    .line 1831
    if-eq v5, v11, :cond_48

    .line 1832
    .line 1833
    const/4 v7, 0x4

    .line 1834
    if-eq v5, v7, :cond_47

    .line 1835
    .line 1836
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1837
    .line 1838
    .line 1839
    goto :goto_1b

    .line 1840
    :cond_47
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1841
    .line 1842
    .line 1843
    move-result v14

    .line 1844
    goto :goto_1b

    .line 1845
    :cond_48
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 1846
    .line 1847
    .line 1848
    move-result-object v3

    .line 1849
    goto :goto_1b

    .line 1850
    :cond_49
    sget-object v5, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1851
    .line 1852
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v13

    .line 1856
    goto :goto_1b

    .line 1857
    :cond_4a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1858
    .line 1859
    .line 1860
    new-instance v1, Lcom/google/android/gms/cast/MediaMetadata;

    .line 1861
    .line 1862
    invoke-direct {v1, v13, v3, v14}, Lcom/google/android/gms/cast/MediaMetadata;-><init>(Ljava/util/ArrayList;Landroid/os/Bundle;I)V

    .line 1863
    .line 1864
    .line 1865
    return-object v1

    .line 1866
    :pswitch_63
    const-wide/16 v16, 0x0

    .line 1867
    .line 1868
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1869
    .line 1870
    .line 1871
    move-result v2

    .line 1872
    move-wide/from16 v24, v4

    .line 1873
    .line 1874
    move-object v3, v13

    .line 1875
    move-object/from16 v19, v3

    .line 1876
    .line 1877
    move-object/from16 v20, v19

    .line 1878
    .line 1879
    move-object/from16 v21, v20

    .line 1880
    .line 1881
    move-object/from16 v26, v21

    .line 1882
    .line 1883
    move-object/from16 v28, v26

    .line 1884
    .line 1885
    move-object/from16 v29, v28

    .line 1886
    .line 1887
    move-object/from16 v30, v29

    .line 1888
    .line 1889
    move-object/from16 v31, v30

    .line 1890
    .line 1891
    move-wide/from16 v22, v16

    .line 1892
    .line 1893
    move-wide/from16 v32, v22

    .line 1894
    .line 1895
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1896
    .line 1897
    .line 1898
    move-result v4

    .line 1899
    if-ge v4, v2, :cond_4b

    .line 1900
    .line 1901
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1902
    .line 1903
    .line 1904
    move-result v4

    .line 1905
    int-to-char v5, v4

    .line 1906
    packed-switch v5, :pswitch_data_8

    .line 1907
    .line 1908
    .line 1909
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1910
    .line 1911
    .line 1912
    goto :goto_1c

    .line 1913
    :pswitch_64
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1914
    .line 1915
    .line 1916
    move-result-wide v4

    .line 1917
    move-wide/from16 v32, v4

    .line 1918
    .line 1919
    goto :goto_1c

    .line 1920
    :pswitch_65
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1921
    .line 1922
    .line 1923
    move-result-object v31

    .line 1924
    goto :goto_1c

    .line 1925
    :pswitch_66
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1926
    .line 1927
    .line 1928
    move-result-object v30

    .line 1929
    goto :goto_1c

    .line 1930
    :pswitch_67
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1931
    .line 1932
    .line 1933
    move-result-object v29

    .line 1934
    goto :goto_1c

    .line 1935
    :pswitch_68
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1936
    .line 1937
    .line 1938
    move-result-object v28

    .line 1939
    goto :goto_1c

    .line 1940
    :pswitch_69
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1941
    .line 1942
    .line 1943
    move-result-object v3

    .line 1944
    goto :goto_1c

    .line 1945
    :pswitch_6a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->х(ILandroid/os/Parcel;)[J

    .line 1946
    .line 1947
    .line 1948
    move-result-object v26

    .line 1949
    goto :goto_1c

    .line 1950
    :pswitch_6b
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1951
    .line 1952
    .line 1953
    move-result-wide v4

    .line 1954
    move-wide/from16 v24, v4

    .line 1955
    .line 1956
    goto :goto_1c

    .line 1957
    :pswitch_6c
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1958
    .line 1959
    .line 1960
    move-result-wide v4

    .line 1961
    move-wide/from16 v22, v4

    .line 1962
    .line 1963
    goto :goto_1c

    .line 1964
    :pswitch_6d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 1965
    .line 1966
    .line 1967
    move-result-object v21

    .line 1968
    goto :goto_1c

    .line 1969
    :pswitch_6e
    sget-object v5, Lcom/google/android/gms/cast/MediaQueueData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1970
    .line 1971
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1972
    .line 1973
    .line 1974
    move-result-object v4

    .line 1975
    move-object/from16 v20, v4

    .line 1976
    .line 1977
    check-cast v20, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1978
    .line 1979
    goto :goto_1c

    .line 1980
    :pswitch_6f
    sget-object v5, Lcom/google/android/gms/cast/MediaInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1981
    .line 1982
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v4

    .line 1986
    move-object/from16 v19, v4

    .line 1987
    .line 1988
    check-cast v19, Lcom/google/android/gms/cast/MediaInfo;

    .line 1989
    .line 1990
    goto :goto_1c

    .line 1991
    :cond_4b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1992
    .line 1993
    .line 1994
    new-instance v18, Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 1995
    .line 1996
    sget-object v1, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 1997
    .line 1998
    if-nez v3, :cond_4c

    .line 1999
    .line 2000
    :catch_2
    move-object/from16 v27, v13

    .line 2001
    .line 2002
    goto :goto_1d

    .line 2003
    :cond_4c
    :try_start_2
    new-instance v1, Lorg/json/JSONObject;

    .line 2004
    .line 2005
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 2006
    .line 2007
    .line 2008
    move-object/from16 v27, v1

    .line 2009
    .line 2010
    :goto_1d
    invoke-direct/range {v18 .. v33}, Lcom/google/android/gms/cast/MediaLoadRequestData;-><init>(Lcom/google/android/gms/cast/MediaInfo;Lcom/google/android/gms/cast/MediaQueueData;Ljava/lang/Boolean;JD[JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 2011
    .line 2012
    .line 2013
    return-object v18

    .line 2014
    :pswitch_70
    const-wide/16 v16, 0x0

    .line 2015
    .line 2016
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2017
    .line 2018
    .line 2019
    move-result v2

    .line 2020
    move-object/from16 v24, v13

    .line 2021
    .line 2022
    move-object/from16 v25, v24

    .line 2023
    .line 2024
    move-wide/from16 v20, v16

    .line 2025
    .line 2026
    move-wide/from16 v22, v20

    .line 2027
    .line 2028
    move-wide/from16 v26, v22

    .line 2029
    .line 2030
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2031
    .line 2032
    .line 2033
    move-result v4

    .line 2034
    if-ge v4, v2, :cond_52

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
    if-eq v5, v12, :cond_51

    .line 2042
    .line 2043
    if-eq v5, v11, :cond_50

    .line 2044
    .line 2045
    const/4 v7, 0x4

    .line 2046
    if-eq v5, v7, :cond_4f

    .line 2047
    .line 2048
    const/4 v10, 0x5

    .line 2049
    if-eq v5, v10, :cond_4e

    .line 2050
    .line 2051
    if-eq v5, v3, :cond_4d

    .line 2052
    .line 2053
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2054
    .line 2055
    .line 2056
    goto :goto_1e

    .line 2057
    :cond_4d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2058
    .line 2059
    .line 2060
    move-result-wide v4

    .line 2061
    move-wide/from16 v26, v4

    .line 2062
    .line 2063
    goto :goto_1e

    .line 2064
    :cond_4e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v4

    .line 2068
    move-object/from16 v25, v4

    .line 2069
    .line 2070
    goto :goto_1e

    .line 2071
    :cond_4f
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2072
    .line 2073
    .line 2074
    move-result-object v4

    .line 2075
    move-object/from16 v24, v4

    .line 2076
    .line 2077
    goto :goto_1e

    .line 2078
    :cond_50
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2079
    .line 2080
    .line 2081
    move-result-wide v4

    .line 2082
    move-wide/from16 v22, v4

    .line 2083
    .line 2084
    goto :goto_1e

    .line 2085
    :cond_51
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2086
    .line 2087
    .line 2088
    move-result-wide v4

    .line 2089
    move-wide/from16 v20, v4

    .line 2090
    .line 2091
    goto :goto_1e

    .line 2092
    :cond_52
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2093
    .line 2094
    .line 2095
    new-instance v19, Lcom/google/android/gms/cast/AdBreakStatus;

    .line 2096
    .line 2097
    invoke-direct/range {v19 .. v27}, Lcom/google/android/gms/cast/AdBreakStatus;-><init>(JJLjava/lang/String;Ljava/lang/String;J)V

    .line 2098
    .line 2099
    .line 2100
    return-object v19

    .line 2101
    :pswitch_71
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2102
    .line 2103
    .line 2104
    move-result v2

    .line 2105
    const/4 v3, 0x0

    .line 2106
    const/4 v4, 0x0

    .line 2107
    const/4 v5, 0x1

    .line 2108
    const/4 v14, 0x0

    .line 2109
    :goto_1f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2110
    .line 2111
    .line 2112
    move-result v6

    .line 2113
    if-ge v6, v2, :cond_57

    .line 2114
    .line 2115
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2116
    .line 2117
    .line 2118
    move-result v6

    .line 2119
    int-to-char v7, v6

    .line 2120
    if-eq v7, v9, :cond_56

    .line 2121
    .line 2122
    if-eq v7, v12, :cond_55

    .line 2123
    .line 2124
    if-eq v7, v11, :cond_54

    .line 2125
    .line 2126
    const/4 v10, 0x4

    .line 2127
    if-eq v7, v10, :cond_53

    .line 2128
    .line 2129
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2130
    .line 2131
    .line 2132
    goto :goto_1f

    .line 2133
    :cond_53
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2134
    .line 2135
    .line 2136
    move-result v5

    .line 2137
    goto :goto_1f

    .line 2138
    :cond_54
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2139
    .line 2140
    .line 2141
    move-result v4

    .line 2142
    goto :goto_1f

    .line 2143
    :cond_55
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2144
    .line 2145
    .line 2146
    move-result v3

    .line 2147
    goto :goto_1f

    .line 2148
    :cond_56
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2149
    .line 2150
    .line 2151
    move-result v14

    .line 2152
    goto :goto_1f

    .line 2153
    :cond_57
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2154
    .line 2155
    .line 2156
    new-instance v1, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 2157
    .line 2158
    invoke-direct {v1, v14, v3, v4, v5}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 2159
    .line 2160
    .line 2161
    return-object v1

    .line 2162
    :pswitch_72
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2163
    .line 2164
    .line 2165
    move-result v2

    .line 2166
    const/4 v3, 0x0

    .line 2167
    const/4 v4, 0x0

    .line 2168
    const/4 v5, 0x0

    .line 2169
    const/4 v14, 0x0

    .line 2170
    :goto_20
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2171
    .line 2172
    .line 2173
    move-result v6

    .line 2174
    if-ge v6, v2, :cond_5c

    .line 2175
    .line 2176
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2177
    .line 2178
    .line 2179
    move-result v6

    .line 2180
    int-to-char v7, v6

    .line 2181
    if-eq v7, v9, :cond_5b

    .line 2182
    .line 2183
    if-eq v7, v12, :cond_5a

    .line 2184
    .line 2185
    if-eq v7, v11, :cond_59

    .line 2186
    .line 2187
    const/4 v10, 0x4

    .line 2188
    if-eq v7, v10, :cond_58

    .line 2189
    .line 2190
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2191
    .line 2192
    .line 2193
    goto :goto_20

    .line 2194
    :cond_58
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2195
    .line 2196
    .line 2197
    move-result v5

    .line 2198
    goto :goto_20

    .line 2199
    :cond_59
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2200
    .line 2201
    .line 2202
    move-result v4

    .line 2203
    goto :goto_20

    .line 2204
    :cond_5a
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2205
    .line 2206
    .line 2207
    move-result v3

    .line 2208
    goto :goto_20

    .line 2209
    :cond_5b
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2210
    .line 2211
    .line 2212
    move-result v6

    .line 2213
    move v14, v6

    .line 2214
    goto :goto_20

    .line 2215
    :cond_5c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2216
    .line 2217
    .line 2218
    new-instance v1, Lcom/google/android/gms/location/zzbx;

    .line 2219
    .line 2220
    invoke-direct {v1, v14, v3, v4, v5}, Lcom/google/android/gms/location/zzbx;-><init>(IIII)V

    .line 2221
    .line 2222
    .line 2223
    return-object v1

    .line 2224
    :pswitch_73
    const-wide/16 v16, 0x0

    .line 2225
    .line 2226
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2227
    .line 2228
    .line 2229
    move-result v2

    .line 2230
    move-wide/from16 v4, v16

    .line 2231
    .line 2232
    move-wide v6, v4

    .line 2233
    const/4 v8, 0x0

    .line 2234
    const/4 v9, 0x0

    .line 2235
    :goto_21
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2236
    .line 2237
    .line 2238
    move-result v3

    .line 2239
    if-ge v3, v2, :cond_61

    .line 2240
    .line 2241
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2242
    .line 2243
    .line 2244
    move-result v3

    .line 2245
    int-to-char v10, v3

    .line 2246
    if-eq v10, v12, :cond_60

    .line 2247
    .line 2248
    if-eq v10, v11, :cond_5f

    .line 2249
    .line 2250
    const/4 v13, 0x4

    .line 2251
    if-eq v10, v13, :cond_5e

    .line 2252
    .line 2253
    const/4 v14, 0x5

    .line 2254
    if-eq v10, v14, :cond_5d

    .line 2255
    .line 2256
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2257
    .line 2258
    .line 2259
    goto :goto_21

    .line 2260
    :cond_5d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2261
    .line 2262
    .line 2263
    move-result v3

    .line 2264
    move v9, v3

    .line 2265
    goto :goto_21

    .line 2266
    :cond_5e
    const/4 v14, 0x5

    .line 2267
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2268
    .line 2269
    .line 2270
    move-result v3

    .line 2271
    move v8, v3

    .line 2272
    goto :goto_21

    .line 2273
    :cond_5f
    const/4 v13, 0x4

    .line 2274
    const/4 v14, 0x5

    .line 2275
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2276
    .line 2277
    .line 2278
    move-result-wide v6

    .line 2279
    goto :goto_21

    .line 2280
    :cond_60
    const/4 v13, 0x4

    .line 2281
    const/4 v14, 0x5

    .line 2282
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2283
    .line 2284
    .line 2285
    move-result-wide v3

    .line 2286
    move-wide v4, v3

    .line 2287
    goto :goto_21

    .line 2288
    :cond_61
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2289
    .line 2290
    .line 2291
    new-instance v3, Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 2292
    .line 2293
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/cast/MediaLiveSeekableRange;-><init>(JJZZ)V

    .line 2294
    .line 2295
    .line 2296
    return-object v3

    .line 2297
    :pswitch_74
    const-wide/16 v16, 0x0

    .line 2298
    .line 2299
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2300
    .line 2301
    .line 2302
    move-result v2

    .line 2303
    move-object/from16 v19, v13

    .line 2304
    .line 2305
    move-object/from16 v21, v19

    .line 2306
    .line 2307
    move-object/from16 v22, v21

    .line 2308
    .line 2309
    move-object/from16 v25, v22

    .line 2310
    .line 2311
    move-object/from16 v26, v25

    .line 2312
    .line 2313
    move-object/from16 v27, v26

    .line 2314
    .line 2315
    move-object/from16 v28, v27

    .line 2316
    .line 2317
    move-object/from16 v29, v28

    .line 2318
    .line 2319
    move-object/from16 v30, v29

    .line 2320
    .line 2321
    move-object/from16 v31, v30

    .line 2322
    .line 2323
    move-object/from16 v34, v31

    .line 2324
    .line 2325
    move-object/from16 v35, v34

    .line 2326
    .line 2327
    move-object/from16 v36, v35

    .line 2328
    .line 2329
    move-object/from16 v37, v36

    .line 2330
    .line 2331
    move-wide/from16 v23, v16

    .line 2332
    .line 2333
    move-wide/from16 v32, v23

    .line 2334
    .line 2335
    const/16 v20, 0x0

    .line 2336
    .line 2337
    :goto_22
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2338
    .line 2339
    .line 2340
    move-result v3

    .line 2341
    if-ge v3, v2, :cond_62

    .line 2342
    .line 2343
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2344
    .line 2345
    .line 2346
    move-result v3

    .line 2347
    int-to-char v4, v3

    .line 2348
    packed-switch v4, :pswitch_data_9

    .line 2349
    .line 2350
    .line 2351
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2352
    .line 2353
    .line 2354
    goto :goto_22

    .line 2355
    :pswitch_75
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2356
    .line 2357
    .line 2358
    move-result-object v3

    .line 2359
    move-object/from16 v37, v3

    .line 2360
    .line 2361
    goto :goto_22

    .line 2362
    :pswitch_76
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2363
    .line 2364
    .line 2365
    move-result-object v3

    .line 2366
    move-object/from16 v36, v3

    .line 2367
    .line 2368
    goto :goto_22

    .line 2369
    :pswitch_77
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2370
    .line 2371
    .line 2372
    move-result-object v3

    .line 2373
    move-object/from16 v35, v3

    .line 2374
    .line 2375
    goto :goto_22

    .line 2376
    :pswitch_78
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2377
    .line 2378
    .line 2379
    move-result-object v3

    .line 2380
    move-object/from16 v34, v3

    .line 2381
    .line 2382
    goto :goto_22

    .line 2383
    :pswitch_79
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2384
    .line 2385
    .line 2386
    move-result-wide v3

    .line 2387
    move-wide/from16 v32, v3

    .line 2388
    .line 2389
    goto :goto_22

    .line 2390
    :pswitch_7a
    sget-object v4, Lcom/google/android/gms/cast/VastAdsRequest;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2391
    .line 2392
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2393
    .line 2394
    .line 2395
    move-result-object v3

    .line 2396
    check-cast v3, Lcom/google/android/gms/cast/VastAdsRequest;

    .line 2397
    .line 2398
    move-object/from16 v31, v3

    .line 2399
    .line 2400
    goto :goto_22

    .line 2401
    :pswitch_7b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2402
    .line 2403
    .line 2404
    move-result-object v3

    .line 2405
    move-object/from16 v30, v3

    .line 2406
    .line 2407
    goto :goto_22

    .line 2408
    :pswitch_7c
    sget-object v4, Lcom/google/android/gms/cast/AdBreakClipInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2409
    .line 2410
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2411
    .line 2412
    .line 2413
    move-result-object v3

    .line 2414
    move-object/from16 v29, v3

    .line 2415
    .line 2416
    goto :goto_22

    .line 2417
    :pswitch_7d
    sget-object v4, Lcom/google/android/gms/cast/AdBreakInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2418
    .line 2419
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2420
    .line 2421
    .line 2422
    move-result-object v3

    .line 2423
    move-object/from16 v28, v3

    .line 2424
    .line 2425
    goto :goto_22

    .line 2426
    :pswitch_7e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2427
    .line 2428
    .line 2429
    move-result-object v3

    .line 2430
    move-object/from16 v27, v3

    .line 2431
    .line 2432
    goto :goto_22

    .line 2433
    :pswitch_7f
    sget-object v4, Lcom/google/android/gms/cast/TextTrackStyle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2434
    .line 2435
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2436
    .line 2437
    .line 2438
    move-result-object v3

    .line 2439
    check-cast v3, Lcom/google/android/gms/cast/TextTrackStyle;

    .line 2440
    .line 2441
    move-object/from16 v26, v3

    .line 2442
    .line 2443
    goto :goto_22

    .line 2444
    :pswitch_80
    sget-object v4, Lcom/google/android/gms/cast/MediaTrack;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2445
    .line 2446
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2447
    .line 2448
    .line 2449
    move-result-object v3

    .line 2450
    move-object/from16 v25, v3

    .line 2451
    .line 2452
    goto :goto_22

    .line 2453
    :pswitch_81
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2454
    .line 2455
    .line 2456
    move-result-wide v3

    .line 2457
    move-wide/from16 v23, v3

    .line 2458
    .line 2459
    goto :goto_22

    .line 2460
    :pswitch_82
    sget-object v4, Lcom/google/android/gms/cast/MediaMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2461
    .line 2462
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2463
    .line 2464
    .line 2465
    move-result-object v3

    .line 2466
    check-cast v3, Lcom/google/android/gms/cast/MediaMetadata;

    .line 2467
    .line 2468
    move-object/from16 v22, v3

    .line 2469
    .line 2470
    goto/16 :goto_22

    .line 2471
    .line 2472
    :pswitch_83
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2473
    .line 2474
    .line 2475
    move-result-object v3

    .line 2476
    move-object/from16 v21, v3

    .line 2477
    .line 2478
    goto/16 :goto_22

    .line 2479
    .line 2480
    :pswitch_84
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2481
    .line 2482
    .line 2483
    move-result v3

    .line 2484
    move/from16 v20, v3

    .line 2485
    .line 2486
    goto/16 :goto_22

    .line 2487
    .line 2488
    :pswitch_85
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2489
    .line 2490
    .line 2491
    move-result-object v3

    .line 2492
    move-object/from16 v19, v3

    .line 2493
    .line 2494
    goto/16 :goto_22

    .line 2495
    .line 2496
    :cond_62
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2497
    .line 2498
    .line 2499
    new-instance v18, Lcom/google/android/gms/cast/MediaInfo;

    .line 2500
    .line 2501
    invoke-direct/range {v18 .. v37}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Lcom/google/android/gms/cast/MediaMetadata;JLjava/util/ArrayList;Lcom/google/android/gms/cast/TextTrackStyle;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Lcom/google/android/gms/cast/VastAdsRequest;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2502
    .line 2503
    .line 2504
    return-object v18

    .line 2505
    :pswitch_86
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2506
    .line 2507
    .line 2508
    move-result v2

    .line 2509
    const/4 v14, 0x0

    .line 2510
    :goto_23
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2511
    .line 2512
    .line 2513
    move-result v3

    .line 2514
    if-ge v3, v2, :cond_65

    .line 2515
    .line 2516
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2517
    .line 2518
    .line 2519
    move-result v3

    .line 2520
    int-to-char v4, v3

    .line 2521
    if-eq v4, v9, :cond_64

    .line 2522
    .line 2523
    if-eq v4, v12, :cond_63

    .line 2524
    .line 2525
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2526
    .line 2527
    .line 2528
    goto :goto_23

    .line 2529
    :cond_63
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2530
    .line 2531
    .line 2532
    move-result v3

    .line 2533
    move v14, v3

    .line 2534
    goto :goto_23

    .line 2535
    :cond_64
    sget-object v4, Lcom/google/android/gms/location/zzbx;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2536
    .line 2537
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 2538
    .line 2539
    .line 2540
    move-result-object v3

    .line 2541
    move-object v13, v3

    .line 2542
    goto :goto_23

    .line 2543
    :cond_65
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2544
    .line 2545
    .line 2546
    new-instance v1, Lcom/google/android/gms/location/SleepSegmentRequest;

    .line 2547
    .line 2548
    invoke-direct {v1, v14, v13}, Lcom/google/android/gms/location/SleepSegmentRequest;-><init>(ILjava/util/ArrayList;)V

    .line 2549
    .line 2550
    .line 2551
    return-object v1

    .line 2552
    nop

    .line 2553
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_86
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_56
        :pswitch_4d
        :pswitch_37
        :pswitch_2d
        :pswitch_2c
        :pswitch_20
        :pswitch_1f
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch

    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    :pswitch_data_2
    .packed-switch 0x2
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
    .end packed-switch

    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    :pswitch_data_3
    .packed-switch 0x2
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
    .end packed-switch

    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    :pswitch_data_4
    .packed-switch 0x2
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

    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    :pswitch_data_5
    .packed-switch 0x2
        :pswitch_4c
        :pswitch_4b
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
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
    .end packed-switch

    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    :pswitch_data_6
    .packed-switch 0x2
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
    .end packed-switch

    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    :pswitch_data_7
    .packed-switch 0x2
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
    .end packed-switch

    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    :pswitch_data_8
    .packed-switch 0x2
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
        :pswitch_64
    .end packed-switch

    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    :pswitch_data_9
    .packed-switch 0x2
        :pswitch_85
        :pswitch_84
        :pswitch_83
        :pswitch_82
        :pswitch_81
        :pswitch_80
        :pswitch_7f
        :pswitch_7e
        :pswitch_7d
        :pswitch_7c
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
        :pswitch_78
        :pswitch_77
        :pswitch_76
        :pswitch_75
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/qi2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/location/ActivityRecognitionResult;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzj;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zzj;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/common/internal/BinderWrapper;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/media/ImageHints;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzfk;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzff;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzey;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzew;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzev;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/common/api/Status;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/cast/VideoInfo;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/cast/VastAdsRequest;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/cast/TextTrackStyle;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/cast/SessionState;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/common/api/Scope;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaTrack;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaStatus;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaQueueItem;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaQueueData;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaMetadata;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/cast/AdBreakStatus;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/gms/location/zzbx;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaInfo;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/google/android/gms/location/SleepSegmentRequest;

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
