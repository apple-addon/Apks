.class public final Lׅ/ej2;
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
    iput p1, p0, Lׅ/ej2;->В:I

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
    iget v2, v0, Lׅ/ej2;->В:I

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
    move-object v4, v13

    .line 23
    move-object v7, v4

    .line 24
    move-object v9, v7

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ge v3, v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    int-to-char v10, v3

    .line 39
    packed-switch v10, :pswitch_data_1

    .line 40
    .line 41
    .line 42
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_0
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->A(ILandroid/os/Parcel;)[I

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    goto :goto_0

    .line 51
    :pswitch_1
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    goto :goto_0

    .line 56
    :pswitch_2
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->A(ILandroid/os/Parcel;)[I

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    goto :goto_0

    .line 61
    :pswitch_3
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    goto :goto_0

    .line 66
    :pswitch_4
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    goto :goto_0

    .line 71
    :pswitch_5
    sget-object v4, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 72
    .line 73
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    move-object v4, v3

    .line 78
    check-cast v4, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 85
    .line 86
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;-><init>(Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;ZZ[II[I)V

    .line 87
    .line 88
    .line 89
    return-object v3

    .line 90
    :pswitch_6
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    const/4 v14, 0x0

    .line 95
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-ge v3, v2, :cond_2

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    int-to-char v4, v3

    .line 106
    if-eq v4, v12, :cond_1

    .line 107
    .line 108
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_1
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 113
    .line 114
    .line 115
    move-result v14

    .line 116
    goto :goto_1

    .line 117
    :cond_2
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 118
    .line 119
    .line 120
    new-instance v1, Lcom/google/android/gms/cast/framework/zzj;

    .line 121
    .line 122
    invoke-direct {v1, v14}, Lcom/google/android/gms/cast/framework/zzj;-><init>(Z)V

    .line 123
    .line 124
    .line 125
    return-object v1

    .line 126
    :pswitch_7
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    move-object v3, v13

    .line 131
    const-wide/16 v4, 0x0

    .line 132
    .line 133
    const-wide/16 v7, 0x0

    .line 134
    .line 135
    const/4 v14, 0x0

    .line 136
    const-wide/16 v16, 0x0

    .line 137
    .line 138
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    if-ge v15, v2, :cond_8

    .line 143
    .line 144
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    int-to-char v6, v15

    .line 149
    if-eq v6, v9, :cond_7

    .line 150
    .line 151
    if-eq v6, v12, :cond_6

    .line 152
    .line 153
    if-eq v6, v11, :cond_5

    .line 154
    .line 155
    if-eq v6, v10, :cond_4

    .line 156
    .line 157
    const/4 v10, 0x5

    .line 158
    if-eq v6, v10, :cond_3

    .line 159
    .line 160
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_3
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    goto :goto_3

    .line 169
    :cond_4
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 170
    .line 171
    .line 172
    move-result v14

    .line 173
    goto :goto_3

    .line 174
    :cond_5
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 175
    .line 176
    .line 177
    move-result-wide v7

    .line 178
    goto :goto_3

    .line 179
    :cond_6
    invoke-static {v15, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 180
    .line 181
    .line 182
    move-result-wide v4

    .line 183
    goto :goto_3

    .line 184
    :cond_7
    sget-object v6, Lcom/google/android/gms/location/DetectedActivity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 185
    .line 186
    invoke-static {v1, v15, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    move-object v13, v6

    .line 191
    :goto_3
    const/4 v10, 0x4

    .line 192
    goto :goto_2

    .line 193
    :cond_8
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 194
    .line 195
    .line 196
    new-instance v1, Lcom/google/android/gms/location/ActivityRecognitionResult;

    .line 197
    .line 198
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 199
    .line 200
    .line 201
    if-eqz v13, :cond_9

    .line 202
    .line 203
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    if-lez v2, :cond_9

    .line 208
    .line 209
    const/4 v2, 0x1

    .line 210
    goto :goto_4

    .line 211
    :cond_9
    const/4 v2, 0x0

    .line 212
    :goto_4
    const-string v6, "Must have at least 1 detected activity"

    .line 213
    .line 214
    invoke-static {v6, v2}, Lׅ/uh;->X(Ljava/lang/String;Z)V

    .line 215
    .line 216
    .line 217
    cmp-long v2, v4, v16

    .line 218
    .line 219
    if-lez v2, :cond_a

    .line 220
    .line 221
    cmp-long v2, v7, v16

    .line 222
    .line 223
    if-lez v2, :cond_a

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_a
    const/4 v9, 0x0

    .line 227
    :goto_5
    const-string v2, "Must set times"

    .line 228
    .line 229
    invoke-static {v2, v9}, Lׅ/uh;->X(Ljava/lang/String;Z)V

    .line 230
    .line 231
    .line 232
    iput-object v13, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->B:Ljava/util/ArrayList;

    .line 233
    .line 234
    iput-wide v4, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->A:J

    .line 235
    .line 236
    iput-wide v7, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->X:J

    .line 237
    .line 238
    iput v14, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->x:I

    .line 239
    .line 240
    iput-object v3, v1, Lcom/google/android/gms/location/ActivityRecognitionResult;->y:Landroid/os/Bundle;

    .line 241
    .line 242
    return-object v1

    .line 243
    :pswitch_8
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    sget-object v3, Lcom/google/android/gms/internal/location/zzj;->y:Lcom/google/android/gms/location/zzs;

    .line 248
    .line 249
    sget-object v4, Lcom/google/android/gms/internal/location/zzj;->x:Ljava/util/List;

    .line 250
    .line 251
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    if-ge v5, v2, :cond_e

    .line 256
    .line 257
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    int-to-char v6, v5

    .line 262
    if-eq v6, v9, :cond_d

    .line 263
    .line 264
    if-eq v6, v12, :cond_c

    .line 265
    .line 266
    if-eq v6, v11, :cond_b

    .line 267
    .line 268
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 269
    .line 270
    .line 271
    goto :goto_6

    .line 272
    :cond_b
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    move-object v13, v5

    .line 277
    goto :goto_6

    .line 278
    :cond_c
    sget-object v4, Lcom/google/android/gms/common/internal/ClientIdentity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 279
    .line 280
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    goto :goto_6

    .line 285
    :cond_d
    sget-object v3, Lcom/google/android/gms/location/zzs;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 286
    .line 287
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    check-cast v3, Lcom/google/android/gms/location/zzs;

    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 295
    .line 296
    .line 297
    new-instance v1, Lcom/google/android/gms/internal/location/zzj;

    .line 298
    .line 299
    invoke-direct {v1, v3, v4, v13}, Lcom/google/android/gms/internal/location/zzj;-><init>(Lcom/google/android/gms/location/zzs;Ljava/util/List;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    return-object v1

    .line 303
    :pswitch_9
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    move-object v3, v13

    .line 308
    move-object v4, v3

    .line 309
    const/4 v14, 0x0

    .line 310
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 311
    .line 312
    .line 313
    move-result v5

    .line 314
    if-ge v5, v2, :cond_13

    .line 315
    .line 316
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    int-to-char v6, v5

    .line 321
    if-eq v6, v9, :cond_12

    .line 322
    .line 323
    if-eq v6, v12, :cond_11

    .line 324
    .line 325
    if-eq v6, v11, :cond_10

    .line 326
    .line 327
    const/4 v7, 0x4

    .line 328
    if-eq v6, v7, :cond_f

    .line 329
    .line 330
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 331
    .line 332
    .line 333
    goto :goto_7

    .line 334
    :cond_f
    sget-object v4, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 335
    .line 336
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    check-cast v4, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_10
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 344
    .line 345
    .line 346
    move-result v14

    .line 347
    goto :goto_7

    .line 348
    :cond_11
    sget-object v3, Lcom/google/android/gms/common/Feature;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 349
    .line 350
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    check-cast v3, [Lcom/google/android/gms/common/Feature;

    .line 355
    .line 356
    goto :goto_7

    .line 357
    :cond_12
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 358
    .line 359
    .line 360
    move-result-object v13

    .line 361
    goto :goto_7

    .line 362
    :cond_13
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 363
    .line 364
    .line 365
    new-instance v1, Lcom/google/android/gms/common/internal/zzj;

    .line 366
    .line 367
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 368
    .line 369
    .line 370
    iput-object v13, v1, Lcom/google/android/gms/common/internal/zzj;->B:Landroid/os/Bundle;

    .line 371
    .line 372
    iput-object v3, v1, Lcom/google/android/gms/common/internal/zzj;->A:[Lcom/google/android/gms/common/Feature;

    .line 373
    .line 374
    iput v14, v1, Lcom/google/android/gms/common/internal/zzj;->X:I

    .line 375
    .line 376
    iput-object v4, v1, Lcom/google/android/gms/common/internal/zzj;->x:Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 377
    .line 378
    return-object v1

    .line 379
    :pswitch_a
    new-instance v2, Lcom/google/android/gms/common/internal/BinderWrapper;

    .line 380
    .line 381
    invoke-direct {v2, v1}, Lcom/google/android/gms/common/internal/BinderWrapper;-><init>(Landroid/os/Parcel;)V

    .line 382
    .line 383
    .line 384
    return-object v2

    .line 385
    :pswitch_b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 386
    .line 387
    .line 388
    move-result v2

    .line 389
    const/4 v3, 0x0

    .line 390
    const/4 v4, 0x0

    .line 391
    const/4 v14, 0x0

    .line 392
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 393
    .line 394
    .line 395
    move-result v5

    .line 396
    if-ge v5, v2, :cond_17

    .line 397
    .line 398
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    int-to-char v6, v5

    .line 403
    if-eq v6, v12, :cond_16

    .line 404
    .line 405
    if-eq v6, v11, :cond_15

    .line 406
    .line 407
    const/4 v7, 0x4

    .line 408
    if-eq v6, v7, :cond_14

    .line 409
    .line 410
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 411
    .line 412
    .line 413
    goto :goto_8

    .line 414
    :cond_14
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 415
    .line 416
    .line 417
    move-result v4

    .line 418
    goto :goto_8

    .line 419
    :cond_15
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    goto :goto_8

    .line 424
    :cond_16
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 425
    .line 426
    .line 427
    move-result v14

    .line 428
    goto :goto_8

    .line 429
    :cond_17
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 430
    .line 431
    .line 432
    new-instance v1, Lcom/google/android/gms/cast/framework/media/ImageHints;

    .line 433
    .line 434
    invoke-direct {v1, v14, v3, v4}, Lcom/google/android/gms/cast/framework/media/ImageHints;-><init>(III)V

    .line 435
    .line 436
    .line 437
    return-object v1

    .line 438
    :pswitch_c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 439
    .line 440
    .line 441
    move-result v2

    .line 442
    move-object v6, v13

    .line 443
    move-object v8, v6

    .line 444
    const/4 v4, 0x0

    .line 445
    const/4 v5, 0x0

    .line 446
    const/4 v7, 0x0

    .line 447
    const/4 v9, 0x0

    .line 448
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 449
    .line 450
    .line 451
    move-result v3

    .line 452
    if-ge v3, v2, :cond_18

    .line 453
    .line 454
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    int-to-char v10, v3

    .line 459
    packed-switch v10, :pswitch_data_2

    .line 460
    .line 461
    .line 462
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 463
    .line 464
    .line 465
    goto :goto_9

    .line 466
    :pswitch_d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 467
    .line 468
    .line 469
    move-result v9

    .line 470
    goto :goto_9

    .line 471
    :pswitch_e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    goto :goto_9

    .line 476
    :pswitch_f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 477
    .line 478
    .line 479
    move-result v7

    .line 480
    goto :goto_9

    .line 481
    :pswitch_10
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 482
    .line 483
    .line 484
    move-result-object v6

    .line 485
    goto :goto_9

    .line 486
    :pswitch_11
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 487
    .line 488
    .line 489
    move-result v5

    .line 490
    goto :goto_9

    .line 491
    :pswitch_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 492
    .line 493
    .line 494
    move-result v4

    .line 495
    goto :goto_9

    .line 496
    :cond_18
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 497
    .line 498
    .line 499
    new-instance v3, Lcom/google/android/gms/internal/cast/zzfk;

    .line 500
    .line 501
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/internal/cast/zzfk;-><init>(IZLjava/util/ArrayList;ILjava/lang/String;Z)V

    .line 502
    .line 503
    .line 504
    return-object v3

    .line 505
    :pswitch_13
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 506
    .line 507
    .line 508
    move-result v2

    .line 509
    const/4 v3, 0x0

    .line 510
    const/4 v4, 0x0

    .line 511
    const/4 v14, 0x0

    .line 512
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 513
    .line 514
    .line 515
    move-result v5

    .line 516
    if-ge v5, v2, :cond_1c

    .line 517
    .line 518
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 519
    .line 520
    .line 521
    move-result v5

    .line 522
    int-to-char v6, v5

    .line 523
    if-eq v6, v12, :cond_1b

    .line 524
    .line 525
    if-eq v6, v11, :cond_1a

    .line 526
    .line 527
    const/4 v7, 0x4

    .line 528
    if-eq v6, v7, :cond_19

    .line 529
    .line 530
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 531
    .line 532
    .line 533
    goto :goto_a

    .line 534
    :cond_19
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 535
    .line 536
    .line 537
    move-result v4

    .line 538
    goto :goto_a

    .line 539
    :cond_1a
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 540
    .line 541
    .line 542
    move-result v3

    .line 543
    goto :goto_a

    .line 544
    :cond_1b
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 545
    .line 546
    .line 547
    move-result v14

    .line 548
    goto :goto_a

    .line 549
    :cond_1c
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 550
    .line 551
    .line 552
    new-instance v1, Lcom/google/android/gms/internal/cast/zzff;

    .line 553
    .line 554
    invoke-direct {v1, v14, v3, v4}, Lcom/google/android/gms/internal/cast/zzff;-><init>(ZZI)V

    .line 555
    .line 556
    .line 557
    return-object v1

    .line 558
    :pswitch_14
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 559
    .line 560
    .line 561
    move-result v2

    .line 562
    const/4 v3, 0x0

    .line 563
    const/4 v14, 0x0

    .line 564
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 565
    .line 566
    .line 567
    move-result v4

    .line 568
    if-ge v4, v2, :cond_1f

    .line 569
    .line 570
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 571
    .line 572
    .line 573
    move-result v4

    .line 574
    int-to-char v5, v4

    .line 575
    if-eq v5, v12, :cond_1e

    .line 576
    .line 577
    if-eq v5, v11, :cond_1d

    .line 578
    .line 579
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 580
    .line 581
    .line 582
    goto :goto_b

    .line 583
    :cond_1d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 584
    .line 585
    .line 586
    move-result v3

    .line 587
    goto :goto_b

    .line 588
    :cond_1e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 589
    .line 590
    .line 591
    move-result v14

    .line 592
    goto :goto_b

    .line 593
    :cond_1f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 594
    .line 595
    .line 596
    new-instance v1, Lcom/google/android/gms/internal/cast/zzey;

    .line 597
    .line 598
    invoke-direct {v1, v3, v14}, Lcom/google/android/gms/internal/cast/zzey;-><init>(IZ)V

    .line 599
    .line 600
    .line 601
    return-object v1

    .line 602
    :pswitch_15
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 603
    .line 604
    .line 605
    move-result v2

    .line 606
    const/4 v3, 0x0

    .line 607
    const/4 v14, 0x0

    .line 608
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 609
    .line 610
    .line 611
    move-result v4

    .line 612
    if-ge v4, v2, :cond_23

    .line 613
    .line 614
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 615
    .line 616
    .line 617
    move-result v4

    .line 618
    int-to-char v5, v4

    .line 619
    if-eq v5, v9, :cond_22

    .line 620
    .line 621
    if-eq v5, v12, :cond_21

    .line 622
    .line 623
    if-eq v5, v11, :cond_20

    .line 624
    .line 625
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 626
    .line 627
    .line 628
    goto :goto_c

    .line 629
    :cond_20
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    goto :goto_c

    .line 634
    :cond_21
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 635
    .line 636
    .line 637
    move-result v14

    .line 638
    goto :goto_c

    .line 639
    :cond_22
    sget-object v5, Lcom/google/android/gms/internal/cast/zzev;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 640
    .line 641
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 642
    .line 643
    .line 644
    move-result-object v13

    .line 645
    goto :goto_c

    .line 646
    :cond_23
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 647
    .line 648
    .line 649
    new-instance v1, Lcom/google/android/gms/internal/cast/zzew;

    .line 650
    .line 651
    invoke-direct {v1, v13, v14, v3}, Lcom/google/android/gms/internal/cast/zzew;-><init>(Ljava/util/ArrayList;ZZ)V

    .line 652
    .line 653
    .line 654
    return-object v1

    .line 655
    :pswitch_16
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 656
    .line 657
    .line 658
    move-result v2

    .line 659
    move-object v3, v13

    .line 660
    move-object v4, v3

    .line 661
    move-object v5, v4

    .line 662
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 663
    .line 664
    .line 665
    move-result v6

    .line 666
    if-ge v6, v2, :cond_29

    .line 667
    .line 668
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 669
    .line 670
    .line 671
    move-result v6

    .line 672
    int-to-char v7, v6

    .line 673
    if-eq v7, v9, :cond_28

    .line 674
    .line 675
    if-eq v7, v12, :cond_27

    .line 676
    .line 677
    if-eq v7, v11, :cond_24

    .line 678
    .line 679
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 680
    .line 681
    .line 682
    goto :goto_d

    .line 683
    :cond_24
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 684
    .line 685
    .line 686
    move-result v5

    .line 687
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 688
    .line 689
    .line 690
    move-result v6

    .line 691
    if-nez v5, :cond_25

    .line 692
    .line 693
    move-object v5, v13

    .line 694
    goto :goto_d

    .line 695
    :cond_25
    new-instance v7, Ljava/util/ArrayList;

    .line 696
    .line 697
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 701
    .line 702
    .line 703
    move-result v8

    .line 704
    const/4 v10, 0x0

    .line 705
    :goto_e
    if-ge v10, v8, :cond_26

    .line 706
    .line 707
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 708
    .line 709
    .line 710
    move-result v14

    .line 711
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 712
    .line 713
    .line 714
    move-result-object v14

    .line 715
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 716
    .line 717
    .line 718
    add-int/lit8 v10, v10, 0x1

    .line 719
    .line 720
    goto :goto_e

    .line 721
    :cond_26
    add-int/2addr v6, v5

    .line 722
    invoke-virtual {v1, v6}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 723
    .line 724
    .line 725
    move-object v5, v7

    .line 726
    goto :goto_d

    .line 727
    :cond_27
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->А(ILandroid/os/Parcel;)[B

    .line 728
    .line 729
    .line 730
    move-result-object v4

    .line 731
    goto :goto_d

    .line 732
    :cond_28
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v3

    .line 736
    goto :goto_d

    .line 737
    :cond_29
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 738
    .line 739
    .line 740
    new-instance v1, Lcom/google/android/gms/internal/cast/zzev;

    .line 741
    .line 742
    invoke-direct {v1, v3, v4, v5}, Lcom/google/android/gms/internal/cast/zzev;-><init>(Ljava/lang/String;[BLjava/util/ArrayList;)V

    .line 743
    .line 744
    .line 745
    return-object v1

    .line 746
    :pswitch_17
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 747
    .line 748
    .line 749
    move-result v2

    .line 750
    move-object v3, v13

    .line 751
    move-object v4, v3

    .line 752
    const/4 v14, 0x0

    .line 753
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 754
    .line 755
    .line 756
    move-result v5

    .line 757
    if-ge v5, v2, :cond_2e

    .line 758
    .line 759
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 760
    .line 761
    .line 762
    move-result v5

    .line 763
    int-to-char v6, v5

    .line 764
    if-eq v6, v9, :cond_2d

    .line 765
    .line 766
    if-eq v6, v12, :cond_2c

    .line 767
    .line 768
    if-eq v6, v11, :cond_2b

    .line 769
    .line 770
    const/4 v7, 0x4

    .line 771
    if-eq v6, v7, :cond_2a

    .line 772
    .line 773
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 774
    .line 775
    .line 776
    goto :goto_f

    .line 777
    :cond_2a
    sget-object v4, Lcom/google/android/gms/common/ConnectionResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 778
    .line 779
    invoke-static {v1, v5, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 780
    .line 781
    .line 782
    move-result-object v4

    .line 783
    check-cast v4, Lcom/google/android/gms/common/ConnectionResult;

    .line 784
    .line 785
    goto :goto_f

    .line 786
    :cond_2b
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 787
    .line 788
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    check-cast v3, Landroid/app/PendingIntent;

    .line 793
    .line 794
    goto :goto_f

    .line 795
    :cond_2c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v13

    .line 799
    goto :goto_f

    .line 800
    :cond_2d
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 801
    .line 802
    .line 803
    move-result v14

    .line 804
    goto :goto_f

    .line 805
    :cond_2e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 806
    .line 807
    .line 808
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 809
    .line 810
    invoke-direct {v1, v14, v13, v3, v4}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 811
    .line 812
    .line 813
    return-object v1

    .line 814
    :pswitch_18
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 815
    .line 816
    .line 817
    move-result v2

    .line 818
    const/4 v3, 0x0

    .line 819
    const/4 v4, 0x0

    .line 820
    const/4 v14, 0x0

    .line 821
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 822
    .line 823
    .line 824
    move-result v5

    .line 825
    if-ge v5, v2, :cond_32

    .line 826
    .line 827
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 828
    .line 829
    .line 830
    move-result v5

    .line 831
    int-to-char v6, v5

    .line 832
    if-eq v6, v12, :cond_31

    .line 833
    .line 834
    if-eq v6, v11, :cond_30

    .line 835
    .line 836
    const/4 v7, 0x4

    .line 837
    if-eq v6, v7, :cond_2f

    .line 838
    .line 839
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 840
    .line 841
    .line 842
    goto :goto_10

    .line 843
    :cond_2f
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 844
    .line 845
    .line 846
    move-result v4

    .line 847
    goto :goto_10

    .line 848
    :cond_30
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 849
    .line 850
    .line 851
    move-result v3

    .line 852
    goto :goto_10

    .line 853
    :cond_31
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 854
    .line 855
    .line 856
    move-result v14

    .line 857
    goto :goto_10

    .line 858
    :cond_32
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 859
    .line 860
    .line 861
    new-instance v1, Lcom/google/android/gms/cast/VideoInfo;

    .line 862
    .line 863
    invoke-direct {v1, v14, v3, v4}, Lcom/google/android/gms/cast/VideoInfo;-><init>(III)V

    .line 864
    .line 865
    .line 866
    return-object v1

    .line 867
    :pswitch_19
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 868
    .line 869
    .line 870
    move-result v2

    .line 871
    move-object v3, v13

    .line 872
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 873
    .line 874
    .line 875
    move-result v4

    .line 876
    if-ge v4, v2, :cond_35

    .line 877
    .line 878
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 879
    .line 880
    .line 881
    move-result v4

    .line 882
    int-to-char v5, v4

    .line 883
    if-eq v5, v12, :cond_34

    .line 884
    .line 885
    if-eq v5, v11, :cond_33

    .line 886
    .line 887
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 888
    .line 889
    .line 890
    goto :goto_11

    .line 891
    :cond_33
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v3

    .line 895
    goto :goto_11

    .line 896
    :cond_34
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 897
    .line 898
    .line 899
    move-result-object v13

    .line 900
    goto :goto_11

    .line 901
    :cond_35
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 902
    .line 903
    .line 904
    new-instance v1, Lcom/google/android/gms/cast/VastAdsRequest;

    .line 905
    .line 906
    invoke-direct {v1, v13, v3}, Lcom/google/android/gms/cast/VastAdsRequest;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 907
    .line 908
    .line 909
    return-object v1

    .line 910
    :pswitch_1a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 911
    .line 912
    .line 913
    move-result v2

    .line 914
    const/4 v3, 0x0

    .line 915
    move-object/from16 v25, v13

    .line 916
    .line 917
    move-object/from16 v28, v25

    .line 918
    .line 919
    const/16 v17, 0x0

    .line 920
    .line 921
    const/16 v18, 0x0

    .line 922
    .line 923
    const/16 v19, 0x0

    .line 924
    .line 925
    const/16 v20, 0x0

    .line 926
    .line 927
    const/16 v21, 0x0

    .line 928
    .line 929
    const/16 v22, 0x0

    .line 930
    .line 931
    const/16 v23, 0x0

    .line 932
    .line 933
    const/16 v24, 0x0

    .line 934
    .line 935
    const/16 v26, 0x0

    .line 936
    .line 937
    const/16 v27, 0x0

    .line 938
    .line 939
    :goto_12
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 940
    .line 941
    .line 942
    move-result v3

    .line 943
    if-ge v3, v2, :cond_36

    .line 944
    .line 945
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 946
    .line 947
    .line 948
    move-result v3

    .line 949
    int-to-char v4, v3

    .line 950
    packed-switch v4, :pswitch_data_3

    .line 951
    .line 952
    .line 953
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 954
    .line 955
    .line 956
    goto :goto_12

    .line 957
    :pswitch_1b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 958
    .line 959
    .line 960
    move-result-object v28

    .line 961
    goto :goto_12

    .line 962
    :pswitch_1c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 963
    .line 964
    .line 965
    move-result v27

    .line 966
    goto :goto_12

    .line 967
    :pswitch_1d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 968
    .line 969
    .line 970
    move-result v26

    .line 971
    goto :goto_12

    .line 972
    :pswitch_1e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 973
    .line 974
    .line 975
    move-result-object v25

    .line 976
    goto :goto_12

    .line 977
    :pswitch_1f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 978
    .line 979
    .line 980
    move-result v24

    .line 981
    goto :goto_12

    .line 982
    :pswitch_20
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 983
    .line 984
    .line 985
    move-result v23

    .line 986
    goto :goto_12

    .line 987
    :pswitch_21
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 988
    .line 989
    .line 990
    move-result v22

    .line 991
    goto :goto_12

    .line 992
    :pswitch_22
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 993
    .line 994
    .line 995
    move-result v21

    .line 996
    goto :goto_12

    .line 997
    :pswitch_23
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 998
    .line 999
    .line 1000
    move-result v20

    .line 1001
    goto :goto_12

    .line 1002
    :pswitch_24
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1003
    .line 1004
    .line 1005
    move-result v19

    .line 1006
    goto :goto_12

    .line 1007
    :pswitch_25
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1008
    .line 1009
    .line 1010
    move-result v18

    .line 1011
    goto :goto_12

    .line 1012
    :pswitch_26
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 1013
    .line 1014
    .line 1015
    move-result v17

    .line 1016
    goto :goto_12

    .line 1017
    :cond_36
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1018
    .line 1019
    .line 1020
    new-instance v16, Lcom/google/android/gms/cast/TextTrackStyle;

    .line 1021
    .line 1022
    invoke-direct/range {v16 .. v28}, Lcom/google/android/gms/cast/TextTrackStyle;-><init>(FIIIIIIILjava/lang/String;IILjava/lang/String;)V

    .line 1023
    .line 1024
    .line 1025
    return-object v16

    .line 1026
    :pswitch_27
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1027
    .line 1028
    .line 1029
    move-result v2

    .line 1030
    move-object v3, v13

    .line 1031
    move-object v4, v3

    .line 1032
    :goto_13
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1033
    .line 1034
    .line 1035
    move-result v5

    .line 1036
    if-ge v5, v2, :cond_39

    .line 1037
    .line 1038
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1039
    .line 1040
    .line 1041
    move-result v5

    .line 1042
    int-to-char v6, v5

    .line 1043
    if-eq v6, v12, :cond_38

    .line 1044
    .line 1045
    if-eq v6, v11, :cond_37

    .line 1046
    .line 1047
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1048
    .line 1049
    .line 1050
    goto :goto_13

    .line 1051
    :cond_37
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v4

    .line 1055
    goto :goto_13

    .line 1056
    :cond_38
    sget-object v3, Lcom/google/android/gms/cast/MediaLoadRequestData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1057
    .line 1058
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v3

    .line 1062
    check-cast v3, Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 1063
    .line 1064
    goto :goto_13

    .line 1065
    :cond_39
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1066
    .line 1067
    .line 1068
    new-instance v1, Lcom/google/android/gms/cast/SessionState;

    .line 1069
    .line 1070
    sget-object v2, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 1071
    .line 1072
    if-nez v4, :cond_3a

    .line 1073
    .line 1074
    goto :goto_14

    .line 1075
    :cond_3a
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 1076
    .line 1077
    invoke-direct {v2, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1078
    .line 1079
    .line 1080
    move-object v13, v2

    .line 1081
    :catch_0
    :goto_14
    invoke-direct {v1, v3, v13}, Lcom/google/android/gms/cast/SessionState;-><init>(Lcom/google/android/gms/cast/MediaLoadRequestData;Lorg/json/JSONObject;)V

    .line 1082
    .line 1083
    .line 1084
    return-object v1

    .line 1085
    :pswitch_28
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1086
    .line 1087
    .line 1088
    move-result v2

    .line 1089
    move-object/from16 v17, v13

    .line 1090
    .line 1091
    move-object/from16 v18, v17

    .line 1092
    .line 1093
    move-object/from16 v19, v18

    .line 1094
    .line 1095
    move-object/from16 v20, v19

    .line 1096
    .line 1097
    move-object/from16 v21, v20

    .line 1098
    .line 1099
    move-object/from16 v22, v21

    .line 1100
    .line 1101
    move-object/from16 v23, v22

    .line 1102
    .line 1103
    move-object/from16 v24, v23

    .line 1104
    .line 1105
    move-object/from16 v25, v24

    .line 1106
    .line 1107
    const/16 v26, 0x0

    .line 1108
    .line 1109
    :goto_15
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1110
    .line 1111
    .line 1112
    move-result v3

    .line 1113
    if-ge v3, v2, :cond_3b

    .line 1114
    .line 1115
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1116
    .line 1117
    .line 1118
    move-result v3

    .line 1119
    int-to-char v4, v3

    .line 1120
    packed-switch v4, :pswitch_data_4

    .line 1121
    .line 1122
    .line 1123
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1124
    .line 1125
    .line 1126
    goto :goto_15

    .line 1127
    :pswitch_29
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1128
    .line 1129
    .line 1130
    move-result v26

    .line 1131
    goto :goto_15

    .line 1132
    :pswitch_2a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v25

    .line 1136
    goto :goto_15

    .line 1137
    :pswitch_2b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v24

    .line 1141
    goto :goto_15

    .line 1142
    :pswitch_2c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v23

    .line 1146
    goto :goto_15

    .line 1147
    :pswitch_2d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v22

    .line 1151
    goto :goto_15

    .line 1152
    :pswitch_2e
    sget-object v4, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1153
    .line 1154
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v3

    .line 1158
    move-object/from16 v21, v3

    .line 1159
    .line 1160
    check-cast v21, Landroid/net/Uri;

    .line 1161
    .line 1162
    goto :goto_15

    .line 1163
    :pswitch_2f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v20

    .line 1167
    goto :goto_15

    .line 1168
    :pswitch_30
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v19

    .line 1172
    goto :goto_15

    .line 1173
    :pswitch_31
    sget-object v4, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1174
    .line 1175
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1176
    .line 1177
    .line 1178
    goto :goto_15

    .line 1179
    :pswitch_32
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v18

    .line 1183
    goto :goto_15

    .line 1184
    :pswitch_33
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v17

    .line 1188
    goto :goto_15

    .line 1189
    :cond_3b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1190
    .line 1191
    .line 1192
    new-instance v16, Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 1193
    .line 1194
    invoke-direct/range {v16 .. v26}, Lcom/google/android/gms/cast/ApplicationMetadata;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;I)V

    .line 1195
    .line 1196
    .line 1197
    return-object v16

    .line 1198
    :pswitch_34
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1199
    .line 1200
    .line 1201
    move-result v2

    .line 1202
    const/4 v14, 0x0

    .line 1203
    :goto_16
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1204
    .line 1205
    .line 1206
    move-result v3

    .line 1207
    if-ge v3, v2, :cond_3e

    .line 1208
    .line 1209
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1210
    .line 1211
    .line 1212
    move-result v3

    .line 1213
    int-to-char v4, v3

    .line 1214
    if-eq v4, v9, :cond_3d

    .line 1215
    .line 1216
    if-eq v4, v12, :cond_3c

    .line 1217
    .line 1218
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1219
    .line 1220
    .line 1221
    goto :goto_16

    .line 1222
    :cond_3c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v13

    .line 1226
    goto :goto_16

    .line 1227
    :cond_3d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1228
    .line 1229
    .line 1230
    move-result v14

    .line 1231
    goto :goto_16

    .line 1232
    :cond_3e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1233
    .line 1234
    .line 1235
    new-instance v1, Lcom/google/android/gms/common/api/Scope;

    .line 1236
    .line 1237
    invoke-direct {v1, v14, v13}, Lcom/google/android/gms/common/api/Scope;-><init>(ILjava/lang/String;)V

    .line 1238
    .line 1239
    .line 1240
    return-object v1

    .line 1241
    :pswitch_35
    const-wide/16 v16, 0x0

    .line 1242
    .line 1243
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1244
    .line 1245
    .line 1246
    move-result v2

    .line 1247
    move-object v3, v13

    .line 1248
    move-object/from16 v22, v3

    .line 1249
    .line 1250
    move-object/from16 v23, v22

    .line 1251
    .line 1252
    move-object/from16 v24, v23

    .line 1253
    .line 1254
    move-object/from16 v25, v24

    .line 1255
    .line 1256
    move-object/from16 v27, v25

    .line 1257
    .line 1258
    move-wide/from16 v19, v16

    .line 1259
    .line 1260
    const/16 v21, 0x0

    .line 1261
    .line 1262
    const/16 v26, 0x0

    .line 1263
    .line 1264
    :goto_17
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1265
    .line 1266
    .line 1267
    move-result v4

    .line 1268
    if-ge v4, v2, :cond_3f

    .line 1269
    .line 1270
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1271
    .line 1272
    .line 1273
    move-result v4

    .line 1274
    int-to-char v5, v4

    .line 1275
    packed-switch v5, :pswitch_data_5

    .line 1276
    .line 1277
    .line 1278
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1279
    .line 1280
    .line 1281
    goto :goto_17

    .line 1282
    :pswitch_36
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v3

    .line 1286
    goto :goto_17

    .line 1287
    :pswitch_37
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v27

    .line 1291
    goto :goto_17

    .line 1292
    :pswitch_38
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1293
    .line 1294
    .line 1295
    move-result v4

    .line 1296
    move/from16 v26, v4

    .line 1297
    .line 1298
    goto :goto_17

    .line 1299
    :pswitch_39
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v25

    .line 1303
    goto :goto_17

    .line 1304
    :pswitch_3a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v24

    .line 1308
    goto :goto_17

    .line 1309
    :pswitch_3b
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v23

    .line 1313
    goto :goto_17

    .line 1314
    :pswitch_3c
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v22

    .line 1318
    goto :goto_17

    .line 1319
    :pswitch_3d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1320
    .line 1321
    .line 1322
    move-result v4

    .line 1323
    move/from16 v21, v4

    .line 1324
    .line 1325
    goto :goto_17

    .line 1326
    :pswitch_3e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1327
    .line 1328
    .line 1329
    move-result-wide v4

    .line 1330
    move-wide/from16 v19, v4

    .line 1331
    .line 1332
    goto :goto_17

    .line 1333
    :cond_3f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1334
    .line 1335
    .line 1336
    new-instance v18, Lcom/google/android/gms/cast/MediaTrack;

    .line 1337
    .line 1338
    sget-object v1, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 1339
    .line 1340
    if-nez v3, :cond_40

    .line 1341
    .line 1342
    :catch_1
    move-object/from16 v28, v13

    .line 1343
    .line 1344
    goto :goto_18

    .line 1345
    :cond_40
    :try_start_1
    new-instance v1, Lorg/json/JSONObject;

    .line 1346
    .line 1347
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1348
    .line 1349
    .line 1350
    move-object/from16 v28, v1

    .line 1351
    .line 1352
    :goto_18
    invoke-direct/range {v18 .. v28}, Lcom/google/android/gms/cast/MediaTrack;-><init>(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lorg/json/JSONObject;)V

    .line 1353
    .line 1354
    .line 1355
    return-object v18

    .line 1356
    :pswitch_3f
    const-wide/16 v16, 0x0

    .line 1357
    .line 1358
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1359
    .line 1360
    .line 1361
    move-result v2

    .line 1362
    move-wide/from16 v23, v4

    .line 1363
    .line 1364
    move-wide/from16 v31, v23

    .line 1365
    .line 1366
    move-object/from16 v19, v13

    .line 1367
    .line 1368
    move-object/from16 v34, v19

    .line 1369
    .line 1370
    move-object/from16 v37, v34

    .line 1371
    .line 1372
    move-object/from16 v39, v37

    .line 1373
    .line 1374
    move-object/from16 v41, v39

    .line 1375
    .line 1376
    move-object/from16 v42, v41

    .line 1377
    .line 1378
    move-object/from16 v43, v42

    .line 1379
    .line 1380
    move-object/from16 v44, v43

    .line 1381
    .line 1382
    move-wide/from16 v20, v16

    .line 1383
    .line 1384
    move-wide/from16 v27, v20

    .line 1385
    .line 1386
    move-wide/from16 v29, v27

    .line 1387
    .line 1388
    const/16 v22, 0x0

    .line 1389
    .line 1390
    const/16 v25, 0x0

    .line 1391
    .line 1392
    const/16 v26, 0x0

    .line 1393
    .line 1394
    const/16 v33, 0x0

    .line 1395
    .line 1396
    const/16 v35, 0x0

    .line 1397
    .line 1398
    const/16 v36, 0x0

    .line 1399
    .line 1400
    const/16 v38, 0x0

    .line 1401
    .line 1402
    const/16 v40, 0x0

    .line 1403
    .line 1404
    :goto_19
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1405
    .line 1406
    .line 1407
    move-result v3

    .line 1408
    if-ge v3, v2, :cond_41

    .line 1409
    .line 1410
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1411
    .line 1412
    .line 1413
    move-result v3

    .line 1414
    int-to-char v4, v3

    .line 1415
    packed-switch v4, :pswitch_data_6

    .line 1416
    .line 1417
    .line 1418
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1419
    .line 1420
    .line 1421
    goto :goto_19

    .line 1422
    :pswitch_40
    sget-object v4, Lcom/google/android/gms/cast/MediaQueueData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1423
    .line 1424
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v3

    .line 1428
    check-cast v3, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1429
    .line 1430
    move-object/from16 v44, v3

    .line 1431
    .line 1432
    goto :goto_19

    .line 1433
    :pswitch_41
    sget-object v4, Lcom/google/android/gms/cast/MediaLiveSeekableRange;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1434
    .line 1435
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v3

    .line 1439
    check-cast v3, Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 1440
    .line 1441
    move-object/from16 v43, v3

    .line 1442
    .line 1443
    goto :goto_19

    .line 1444
    :pswitch_42
    sget-object v4, Lcom/google/android/gms/cast/VideoInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1445
    .line 1446
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v3

    .line 1450
    check-cast v3, Lcom/google/android/gms/cast/VideoInfo;

    .line 1451
    .line 1452
    move-object/from16 v42, v3

    .line 1453
    .line 1454
    goto :goto_19

    .line 1455
    :pswitch_43
    sget-object v4, Lcom/google/android/gms/cast/AdBreakStatus;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1456
    .line 1457
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v3

    .line 1461
    check-cast v3, Lcom/google/android/gms/cast/AdBreakStatus;

    .line 1462
    .line 1463
    move-object/from16 v41, v3

    .line 1464
    .line 1465
    goto :goto_19

    .line 1466
    :pswitch_44
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1467
    .line 1468
    .line 1469
    move-result v3

    .line 1470
    move/from16 v40, v3

    .line 1471
    .line 1472
    goto :goto_19

    .line 1473
    :pswitch_45
    sget-object v4, Lcom/google/android/gms/cast/MediaQueueItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1474
    .line 1475
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v3

    .line 1479
    move-object/from16 v39, v3

    .line 1480
    .line 1481
    goto :goto_19

    .line 1482
    :pswitch_46
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1483
    .line 1484
    .line 1485
    move-result v3

    .line 1486
    move/from16 v38, v3

    .line 1487
    .line 1488
    goto :goto_19

    .line 1489
    :pswitch_47
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v3

    .line 1493
    move-object/from16 v37, v3

    .line 1494
    .line 1495
    goto :goto_19

    .line 1496
    :pswitch_48
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1497
    .line 1498
    .line 1499
    move-result v3

    .line 1500
    move/from16 v36, v3

    .line 1501
    .line 1502
    goto :goto_19

    .line 1503
    :pswitch_49
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1504
    .line 1505
    .line 1506
    move-result v3

    .line 1507
    move/from16 v35, v3

    .line 1508
    .line 1509
    goto :goto_19

    .line 1510
    :pswitch_4a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->х(ILandroid/os/Parcel;)[J

    .line 1511
    .line 1512
    .line 1513
    move-result-object v3

    .line 1514
    move-object/from16 v34, v3

    .line 1515
    .line 1516
    goto :goto_19

    .line 1517
    :pswitch_4b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1518
    .line 1519
    .line 1520
    move-result v3

    .line 1521
    move/from16 v33, v3

    .line 1522
    .line 1523
    goto :goto_19

    .line 1524
    :pswitch_4c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1525
    .line 1526
    .line 1527
    move-result-wide v3

    .line 1528
    move-wide/from16 v31, v3

    .line 1529
    .line 1530
    goto :goto_19

    .line 1531
    :pswitch_4d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1532
    .line 1533
    .line 1534
    move-result-wide v3

    .line 1535
    move-wide/from16 v29, v3

    .line 1536
    .line 1537
    goto/16 :goto_19

    .line 1538
    .line 1539
    :pswitch_4e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1540
    .line 1541
    .line 1542
    move-result-wide v3

    .line 1543
    move-wide/from16 v27, v3

    .line 1544
    .line 1545
    goto/16 :goto_19

    .line 1546
    .line 1547
    :pswitch_4f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1548
    .line 1549
    .line 1550
    move-result v3

    .line 1551
    move/from16 v26, v3

    .line 1552
    .line 1553
    goto/16 :goto_19

    .line 1554
    .line 1555
    :pswitch_50
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1556
    .line 1557
    .line 1558
    move-result v3

    .line 1559
    move/from16 v25, v3

    .line 1560
    .line 1561
    goto/16 :goto_19

    .line 1562
    .line 1563
    :pswitch_51
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1564
    .line 1565
    .line 1566
    move-result-wide v3

    .line 1567
    move-wide/from16 v23, v3

    .line 1568
    .line 1569
    goto/16 :goto_19

    .line 1570
    .line 1571
    :pswitch_52
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1572
    .line 1573
    .line 1574
    move-result v3

    .line 1575
    move/from16 v22, v3

    .line 1576
    .line 1577
    goto/16 :goto_19

    .line 1578
    .line 1579
    :pswitch_53
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1580
    .line 1581
    .line 1582
    move-result-wide v3

    .line 1583
    move-wide/from16 v20, v3

    .line 1584
    .line 1585
    goto/16 :goto_19

    .line 1586
    .line 1587
    :pswitch_54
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
    move-object/from16 v19, v3

    .line 1596
    .line 1597
    goto/16 :goto_19

    .line 1598
    .line 1599
    :cond_41
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1600
    .line 1601
    .line 1602
    new-instance v18, Lcom/google/android/gms/cast/MediaStatus;

    .line 1603
    .line 1604
    invoke-direct/range {v18 .. v44}, Lcom/google/android/gms/cast/MediaStatus;-><init>(Lcom/google/android/gms/cast/MediaInfo;JIDIIJJDZ[JIILjava/lang/String;ILjava/util/ArrayList;ZLcom/google/android/gms/cast/AdBreakStatus;Lcom/google/android/gms/cast/VideoInfo;Lcom/google/android/gms/cast/MediaLiveSeekableRange;Lcom/google/android/gms/cast/MediaQueueData;)V

    .line 1605
    .line 1606
    .line 1607
    return-object v18

    .line 1608
    :pswitch_55
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1609
    .line 1610
    .line 1611
    move-result v2

    .line 1612
    move-wide/from16 v20, v4

    .line 1613
    .line 1614
    move-wide/from16 v22, v20

    .line 1615
    .line 1616
    move-wide/from16 v24, v22

    .line 1617
    .line 1618
    move-object/from16 v17, v13

    .line 1619
    .line 1620
    move-object/from16 v26, v17

    .line 1621
    .line 1622
    move-object/from16 v27, v26

    .line 1623
    .line 1624
    const/16 v18, 0x0

    .line 1625
    .line 1626
    const/16 v19, 0x0

    .line 1627
    .line 1628
    :goto_1a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1629
    .line 1630
    .line 1631
    move-result v3

    .line 1632
    if-ge v3, v2, :cond_42

    .line 1633
    .line 1634
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1635
    .line 1636
    .line 1637
    move-result v3

    .line 1638
    int-to-char v4, v3

    .line 1639
    packed-switch v4, :pswitch_data_7

    .line 1640
    .line 1641
    .line 1642
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1643
    .line 1644
    .line 1645
    goto :goto_1a

    .line 1646
    :pswitch_56
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v3

    .line 1650
    move-object/from16 v27, v3

    .line 1651
    .line 1652
    goto :goto_1a

    .line 1653
    :pswitch_57
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->х(ILandroid/os/Parcel;)[J

    .line 1654
    .line 1655
    .line 1656
    move-result-object v3

    .line 1657
    move-object/from16 v26, v3

    .line 1658
    .line 1659
    goto :goto_1a

    .line 1660
    :pswitch_58
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1661
    .line 1662
    .line 1663
    move-result-wide v3

    .line 1664
    move-wide/from16 v24, v3

    .line 1665
    .line 1666
    goto :goto_1a

    .line 1667
    :pswitch_59
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1668
    .line 1669
    .line 1670
    move-result-wide v3

    .line 1671
    move-wide/from16 v22, v3

    .line 1672
    .line 1673
    goto :goto_1a

    .line 1674
    :pswitch_5a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1675
    .line 1676
    .line 1677
    move-result-wide v3

    .line 1678
    move-wide/from16 v20, v3

    .line 1679
    .line 1680
    goto :goto_1a

    .line 1681
    :pswitch_5b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1682
    .line 1683
    .line 1684
    move-result v3

    .line 1685
    move/from16 v19, v3

    .line 1686
    .line 1687
    goto :goto_1a

    .line 1688
    :pswitch_5c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1689
    .line 1690
    .line 1691
    move-result v3

    .line 1692
    move/from16 v18, v3

    .line 1693
    .line 1694
    goto :goto_1a

    .line 1695
    :pswitch_5d
    sget-object v4, Lcom/google/android/gms/cast/MediaInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1696
    .line 1697
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1698
    .line 1699
    .line 1700
    move-result-object v3

    .line 1701
    check-cast v3, Lcom/google/android/gms/cast/MediaInfo;

    .line 1702
    .line 1703
    move-object/from16 v17, v3

    .line 1704
    .line 1705
    goto :goto_1a

    .line 1706
    :cond_42
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1707
    .line 1708
    .line 1709
    new-instance v16, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 1710
    .line 1711
    invoke-direct/range {v16 .. v27}, Lcom/google/android/gms/cast/MediaQueueItem;-><init>(Lcom/google/android/gms/cast/MediaInfo;IZDDD[JLjava/lang/String;)V

    .line 1712
    .line 1713
    .line 1714
    return-object v16

    .line 1715
    :pswitch_5e
    const-wide/16 v16, 0x0

    .line 1716
    .line 1717
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1718
    .line 1719
    .line 1720
    move-result v2

    .line 1721
    move-object v3, v13

    .line 1722
    move-object v4, v3

    .line 1723
    move-object v5, v4

    .line 1724
    move-object v6, v5

    .line 1725
    move-wide/from16 v7, v16

    .line 1726
    .line 1727
    const/4 v9, 0x0

    .line 1728
    const/4 v10, 0x0

    .line 1729
    const/4 v11, 0x0

    .line 1730
    const/4 v14, 0x0

    .line 1731
    :goto_1b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1732
    .line 1733
    .line 1734
    move-result v12

    .line 1735
    if-ge v12, v2, :cond_43

    .line 1736
    .line 1737
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1738
    .line 1739
    .line 1740
    move-result v12

    .line 1741
    int-to-char v15, v12

    .line 1742
    packed-switch v15, :pswitch_data_8

    .line 1743
    .line 1744
    .line 1745
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1746
    .line 1747
    .line 1748
    goto :goto_1b

    .line 1749
    :pswitch_5f
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1750
    .line 1751
    .line 1752
    move-result v11

    .line 1753
    goto :goto_1b

    .line 1754
    :pswitch_60
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1755
    .line 1756
    .line 1757
    move-result-wide v7

    .line 1758
    goto :goto_1b

    .line 1759
    :pswitch_61
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1760
    .line 1761
    .line 1762
    move-result v10

    .line 1763
    goto :goto_1b

    .line 1764
    :pswitch_62
    sget-object v6, Lcom/google/android/gms/cast/MediaQueueItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1765
    .line 1766
    invoke-static {v1, v12, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1767
    .line 1768
    .line 1769
    move-result-object v6

    .line 1770
    goto :goto_1b

    .line 1771
    :pswitch_63
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1772
    .line 1773
    .line 1774
    move-result v9

    .line 1775
    goto :goto_1b

    .line 1776
    :pswitch_64
    sget-object v5, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1777
    .line 1778
    invoke-static {v1, v12, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1779
    .line 1780
    .line 1781
    move-result-object v5

    .line 1782
    check-cast v5, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1783
    .line 1784
    goto :goto_1b

    .line 1785
    :pswitch_65
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v4

    .line 1789
    goto :goto_1b

    .line 1790
    :pswitch_66
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1791
    .line 1792
    .line 1793
    move-result v12

    .line 1794
    move v14, v12

    .line 1795
    goto :goto_1b

    .line 1796
    :pswitch_67
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1797
    .line 1798
    .line 1799
    move-result-object v3

    .line 1800
    goto :goto_1b

    .line 1801
    :pswitch_68
    invoke-static {v12, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1802
    .line 1803
    .line 1804
    move-result-object v12

    .line 1805
    move-object v13, v12

    .line 1806
    goto :goto_1b

    .line 1807
    :cond_43
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1808
    .line 1809
    .line 1810
    new-instance v1, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1811
    .line 1812
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1813
    .line 1814
    .line 1815
    iput-object v13, v1, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1816
    .line 1817
    iput-object v3, v1, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1818
    .line 1819
    iput v14, v1, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1820
    .line 1821
    iput-object v4, v1, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1822
    .line 1823
    iput-object v5, v1, Lcom/google/android/gms/cast/MediaQueueData;->y:Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1824
    .line 1825
    iput v9, v1, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1826
    .line 1827
    iput-object v6, v1, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1828
    .line 1829
    iput v10, v1, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1830
    .line 1831
    iput-wide v7, v1, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1832
    .line 1833
    iput-boolean v11, v1, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1834
    .line 1835
    return-object v1

    .line 1836
    :pswitch_69
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1837
    .line 1838
    .line 1839
    move-result v2

    .line 1840
    move-object v6, v13

    .line 1841
    move-object v7, v6

    .line 1842
    const/4 v14, 0x0

    .line 1843
    :goto_1c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1844
    .line 1845
    .line 1846
    move-result v8

    .line 1847
    if-ge v8, v2, :cond_49

    .line 1848
    .line 1849
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1850
    .line 1851
    .line 1852
    move-result v8

    .line 1853
    int-to-char v9, v8

    .line 1854
    if-eq v9, v12, :cond_48

    .line 1855
    .line 1856
    if-eq v9, v11, :cond_47

    .line 1857
    .line 1858
    const/4 v10, 0x4

    .line 1859
    if-eq v9, v10, :cond_46

    .line 1860
    .line 1861
    const/4 v10, 0x5

    .line 1862
    if-eq v9, v10, :cond_45

    .line 1863
    .line 1864
    if-eq v9, v3, :cond_44

    .line 1865
    .line 1866
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1867
    .line 1868
    .line 1869
    goto :goto_1c

    .line 1870
    :cond_44
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1871
    .line 1872
    .line 1873
    move-result-wide v4

    .line 1874
    goto :goto_1c

    .line 1875
    :cond_45
    sget-object v7, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1876
    .line 1877
    invoke-static {v1, v8, v7}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v7

    .line 1881
    goto :goto_1c

    .line 1882
    :cond_46
    sget-object v6, Lcom/google/android/gms/cast/MediaMetadata;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1883
    .line 1884
    invoke-static {v1, v8, v6}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1885
    .line 1886
    .line 1887
    move-result-object v6

    .line 1888
    goto :goto_1c

    .line 1889
    :cond_47
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1890
    .line 1891
    .line 1892
    move-result-object v8

    .line 1893
    move-object v13, v8

    .line 1894
    goto :goto_1c

    .line 1895
    :cond_48
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1896
    .line 1897
    .line 1898
    move-result v8

    .line 1899
    move v14, v8

    .line 1900
    goto :goto_1c

    .line 1901
    :cond_49
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1902
    .line 1903
    .line 1904
    new-instance v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1905
    .line 1906
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1907
    .line 1908
    .line 1909
    iput v14, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1910
    .line 1911
    iput-object v13, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->A:Ljava/lang/String;

    .line 1912
    .line 1913
    iput-object v6, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->X:Ljava/util/List;

    .line 1914
    .line 1915
    iput-object v7, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->x:Ljava/util/List;

    .line 1916
    .line 1917
    iput-wide v4, v1, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1918
    .line 1919
    return-object v1

    .line 1920
    :pswitch_6a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1921
    .line 1922
    .line 1923
    move-result v2

    .line 1924
    move-object v3, v13

    .line 1925
    const/4 v14, 0x0

    .line 1926
    :goto_1d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1927
    .line 1928
    .line 1929
    move-result v4

    .line 1930
    if-ge v4, v2, :cond_4d

    .line 1931
    .line 1932
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1933
    .line 1934
    .line 1935
    move-result v4

    .line 1936
    int-to-char v5, v4

    .line 1937
    if-eq v5, v12, :cond_4c

    .line 1938
    .line 1939
    if-eq v5, v11, :cond_4b

    .line 1940
    .line 1941
    const/4 v7, 0x4

    .line 1942
    if-eq v5, v7, :cond_4a

    .line 1943
    .line 1944
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1945
    .line 1946
    .line 1947
    goto :goto_1d

    .line 1948
    :cond_4a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1949
    .line 1950
    .line 1951
    move-result v14

    .line 1952
    goto :goto_1d

    .line 1953
    :cond_4b
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 1954
    .line 1955
    .line 1956
    move-result-object v3

    .line 1957
    goto :goto_1d

    .line 1958
    :cond_4c
    sget-object v5, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1959
    .line 1960
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1961
    .line 1962
    .line 1963
    move-result-object v13

    .line 1964
    goto :goto_1d

    .line 1965
    :cond_4d
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1966
    .line 1967
    .line 1968
    new-instance v1, Lcom/google/android/gms/cast/MediaMetadata;

    .line 1969
    .line 1970
    invoke-direct {v1, v13, v3, v14}, Lcom/google/android/gms/cast/MediaMetadata;-><init>(Ljava/util/ArrayList;Landroid/os/Bundle;I)V

    .line 1971
    .line 1972
    .line 1973
    return-object v1

    .line 1974
    :pswitch_6b
    const-wide/16 v16, 0x0

    .line 1975
    .line 1976
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1977
    .line 1978
    .line 1979
    move-result v2

    .line 1980
    move-wide/from16 v24, v4

    .line 1981
    .line 1982
    move-object v3, v13

    .line 1983
    move-object/from16 v19, v3

    .line 1984
    .line 1985
    move-object/from16 v20, v19

    .line 1986
    .line 1987
    move-object/from16 v21, v20

    .line 1988
    .line 1989
    move-object/from16 v26, v21

    .line 1990
    .line 1991
    move-object/from16 v28, v26

    .line 1992
    .line 1993
    move-object/from16 v29, v28

    .line 1994
    .line 1995
    move-object/from16 v30, v29

    .line 1996
    .line 1997
    move-object/from16 v31, v30

    .line 1998
    .line 1999
    move-wide/from16 v22, v16

    .line 2000
    .line 2001
    move-wide/from16 v32, v22

    .line 2002
    .line 2003
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2004
    .line 2005
    .line 2006
    move-result v4

    .line 2007
    if-ge v4, v2, :cond_4e

    .line 2008
    .line 2009
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2010
    .line 2011
    .line 2012
    move-result v4

    .line 2013
    int-to-char v5, v4

    .line 2014
    packed-switch v5, :pswitch_data_9

    .line 2015
    .line 2016
    .line 2017
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2018
    .line 2019
    .line 2020
    goto :goto_1e

    .line 2021
    :pswitch_6c
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2022
    .line 2023
    .line 2024
    move-result-wide v4

    .line 2025
    move-wide/from16 v32, v4

    .line 2026
    .line 2027
    goto :goto_1e

    .line 2028
    :pswitch_6d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2029
    .line 2030
    .line 2031
    move-result-object v31

    .line 2032
    goto :goto_1e

    .line 2033
    :pswitch_6e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2034
    .line 2035
    .line 2036
    move-result-object v30

    .line 2037
    goto :goto_1e

    .line 2038
    :pswitch_6f
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2039
    .line 2040
    .line 2041
    move-result-object v29

    .line 2042
    goto :goto_1e

    .line 2043
    :pswitch_70
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2044
    .line 2045
    .line 2046
    move-result-object v28

    .line 2047
    goto :goto_1e

    .line 2048
    :pswitch_71
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2049
    .line 2050
    .line 2051
    move-result-object v3

    .line 2052
    goto :goto_1e

    .line 2053
    :pswitch_72
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->х(ILandroid/os/Parcel;)[J

    .line 2054
    .line 2055
    .line 2056
    move-result-object v26

    .line 2057
    goto :goto_1e

    .line 2058
    :pswitch_73
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 2059
    .line 2060
    .line 2061
    move-result-wide v4

    .line 2062
    move-wide/from16 v24, v4

    .line 2063
    .line 2064
    goto :goto_1e

    .line 2065
    :pswitch_74
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2066
    .line 2067
    .line 2068
    move-result-wide v4

    .line 2069
    move-wide/from16 v22, v4

    .line 2070
    .line 2071
    goto :goto_1e

    .line 2072
    :pswitch_75
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 2073
    .line 2074
    .line 2075
    move-result-object v21

    .line 2076
    goto :goto_1e

    .line 2077
    :pswitch_76
    sget-object v5, Lcom/google/android/gms/cast/MediaQueueData;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2078
    .line 2079
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2080
    .line 2081
    .line 2082
    move-result-object v4

    .line 2083
    move-object/from16 v20, v4

    .line 2084
    .line 2085
    check-cast v20, Lcom/google/android/gms/cast/MediaQueueData;

    .line 2086
    .line 2087
    goto :goto_1e

    .line 2088
    :pswitch_77
    sget-object v5, Lcom/google/android/gms/cast/MediaInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2089
    .line 2090
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2091
    .line 2092
    .line 2093
    move-result-object v4

    .line 2094
    move-object/from16 v19, v4

    .line 2095
    .line 2096
    check-cast v19, Lcom/google/android/gms/cast/MediaInfo;

    .line 2097
    .line 2098
    goto :goto_1e

    .line 2099
    :cond_4e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2100
    .line 2101
    .line 2102
    new-instance v18, Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 2103
    .line 2104
    sget-object v1, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 2105
    .line 2106
    if-nez v3, :cond_4f

    .line 2107
    .line 2108
    :catch_2
    move-object/from16 v27, v13

    .line 2109
    .line 2110
    goto :goto_1f

    .line 2111
    :cond_4f
    :try_start_2
    new-instance v1, Lorg/json/JSONObject;

    .line 2112
    .line 2113
    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 2114
    .line 2115
    .line 2116
    move-object/from16 v27, v1

    .line 2117
    .line 2118
    :goto_1f
    invoke-direct/range {v18 .. v33}, Lcom/google/android/gms/cast/MediaLoadRequestData;-><init>(Lcom/google/android/gms/cast/MediaInfo;Lcom/google/android/gms/cast/MediaQueueData;Ljava/lang/Boolean;JD[JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 2119
    .line 2120
    .line 2121
    return-object v18

    .line 2122
    :pswitch_78
    const-wide/16 v16, 0x0

    .line 2123
    .line 2124
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2125
    .line 2126
    .line 2127
    move-result v2

    .line 2128
    move-object/from16 v24, v13

    .line 2129
    .line 2130
    move-object/from16 v25, v24

    .line 2131
    .line 2132
    move-wide/from16 v20, v16

    .line 2133
    .line 2134
    move-wide/from16 v22, v20

    .line 2135
    .line 2136
    move-wide/from16 v26, v22

    .line 2137
    .line 2138
    :goto_20
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2139
    .line 2140
    .line 2141
    move-result v4

    .line 2142
    if-ge v4, v2, :cond_55

    .line 2143
    .line 2144
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2145
    .line 2146
    .line 2147
    move-result v4

    .line 2148
    int-to-char v5, v4

    .line 2149
    if-eq v5, v12, :cond_54

    .line 2150
    .line 2151
    if-eq v5, v11, :cond_53

    .line 2152
    .line 2153
    const/4 v7, 0x4

    .line 2154
    if-eq v5, v7, :cond_52

    .line 2155
    .line 2156
    const/4 v10, 0x5

    .line 2157
    if-eq v5, v10, :cond_51

    .line 2158
    .line 2159
    if-eq v5, v3, :cond_50

    .line 2160
    .line 2161
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2162
    .line 2163
    .line 2164
    goto :goto_20

    .line 2165
    :cond_50
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2166
    .line 2167
    .line 2168
    move-result-wide v4

    .line 2169
    move-wide/from16 v26, v4

    .line 2170
    .line 2171
    goto :goto_20

    .line 2172
    :cond_51
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v4

    .line 2176
    move-object/from16 v25, v4

    .line 2177
    .line 2178
    goto :goto_20

    .line 2179
    :cond_52
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 2180
    .line 2181
    .line 2182
    move-result-object v4

    .line 2183
    move-object/from16 v24, v4

    .line 2184
    .line 2185
    goto :goto_20

    .line 2186
    :cond_53
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2187
    .line 2188
    .line 2189
    move-result-wide v4

    .line 2190
    move-wide/from16 v22, v4

    .line 2191
    .line 2192
    goto :goto_20

    .line 2193
    :cond_54
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2194
    .line 2195
    .line 2196
    move-result-wide v4

    .line 2197
    move-wide/from16 v20, v4

    .line 2198
    .line 2199
    goto :goto_20

    .line 2200
    :cond_55
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2201
    .line 2202
    .line 2203
    new-instance v19, Lcom/google/android/gms/cast/AdBreakStatus;

    .line 2204
    .line 2205
    invoke-direct/range {v19 .. v27}, Lcom/google/android/gms/cast/AdBreakStatus;-><init>(JJLjava/lang/String;Ljava/lang/String;J)V

    .line 2206
    .line 2207
    .line 2208
    return-object v19

    .line 2209
    :pswitch_79
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2210
    .line 2211
    .line 2212
    move-result v2

    .line 2213
    const/4 v3, 0x0

    .line 2214
    const/4 v4, 0x0

    .line 2215
    const/4 v5, 0x1

    .line 2216
    const/4 v14, 0x0

    .line 2217
    :goto_21
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2218
    .line 2219
    .line 2220
    move-result v6

    .line 2221
    if-ge v6, v2, :cond_5a

    .line 2222
    .line 2223
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2224
    .line 2225
    .line 2226
    move-result v6

    .line 2227
    int-to-char v7, v6

    .line 2228
    if-eq v7, v9, :cond_59

    .line 2229
    .line 2230
    if-eq v7, v12, :cond_58

    .line 2231
    .line 2232
    if-eq v7, v11, :cond_57

    .line 2233
    .line 2234
    const/4 v10, 0x4

    .line 2235
    if-eq v7, v10, :cond_56

    .line 2236
    .line 2237
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2238
    .line 2239
    .line 2240
    goto :goto_21

    .line 2241
    :cond_56
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2242
    .line 2243
    .line 2244
    move-result v5

    .line 2245
    goto :goto_21

    .line 2246
    :cond_57
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2247
    .line 2248
    .line 2249
    move-result v4

    .line 2250
    goto :goto_21

    .line 2251
    :cond_58
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2252
    .line 2253
    .line 2254
    move-result v3

    .line 2255
    goto :goto_21

    .line 2256
    :cond_59
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2257
    .line 2258
    .line 2259
    move-result v14

    .line 2260
    goto :goto_21

    .line 2261
    :cond_5a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2262
    .line 2263
    .line 2264
    new-instance v1, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 2265
    .line 2266
    invoke-direct {v1, v14, v3, v4, v5}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 2267
    .line 2268
    .line 2269
    return-object v1

    .line 2270
    :pswitch_7a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2271
    .line 2272
    .line 2273
    move-result v2

    .line 2274
    const/4 v3, 0x0

    .line 2275
    const/4 v4, 0x0

    .line 2276
    const/4 v5, 0x0

    .line 2277
    const/4 v14, 0x0

    .line 2278
    :goto_22
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2279
    .line 2280
    .line 2281
    move-result v6

    .line 2282
    if-ge v6, v2, :cond_5f

    .line 2283
    .line 2284
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2285
    .line 2286
    .line 2287
    move-result v6

    .line 2288
    int-to-char v7, v6

    .line 2289
    if-eq v7, v9, :cond_5e

    .line 2290
    .line 2291
    if-eq v7, v12, :cond_5d

    .line 2292
    .line 2293
    if-eq v7, v11, :cond_5c

    .line 2294
    .line 2295
    const/4 v10, 0x4

    .line 2296
    if-eq v7, v10, :cond_5b

    .line 2297
    .line 2298
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2299
    .line 2300
    .line 2301
    goto :goto_22

    .line 2302
    :cond_5b
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2303
    .line 2304
    .line 2305
    move-result v5

    .line 2306
    goto :goto_22

    .line 2307
    :cond_5c
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2308
    .line 2309
    .line 2310
    move-result v4

    .line 2311
    goto :goto_22

    .line 2312
    :cond_5d
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2313
    .line 2314
    .line 2315
    move-result v3

    .line 2316
    goto :goto_22

    .line 2317
    :cond_5e
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 2318
    .line 2319
    .line 2320
    move-result v6

    .line 2321
    move v14, v6

    .line 2322
    goto :goto_22

    .line 2323
    :cond_5f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2324
    .line 2325
    .line 2326
    new-instance v1, Lcom/google/android/gms/location/zzbx;

    .line 2327
    .line 2328
    invoke-direct {v1, v14, v3, v4, v5}, Lcom/google/android/gms/location/zzbx;-><init>(IIII)V

    .line 2329
    .line 2330
    .line 2331
    return-object v1

    .line 2332
    :pswitch_7b
    const-wide/16 v16, 0x0

    .line 2333
    .line 2334
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 2335
    .line 2336
    .line 2337
    move-result v2

    .line 2338
    move-wide/from16 v4, v16

    .line 2339
    .line 2340
    move-wide v6, v4

    .line 2341
    const/4 v8, 0x0

    .line 2342
    const/4 v9, 0x0

    .line 2343
    :goto_23
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2344
    .line 2345
    .line 2346
    move-result v3

    .line 2347
    if-ge v3, v2, :cond_64

    .line 2348
    .line 2349
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2350
    .line 2351
    .line 2352
    move-result v3

    .line 2353
    int-to-char v10, v3

    .line 2354
    if-eq v10, v12, :cond_63

    .line 2355
    .line 2356
    if-eq v10, v11, :cond_62

    .line 2357
    .line 2358
    const/4 v13, 0x4

    .line 2359
    if-eq v10, v13, :cond_61

    .line 2360
    .line 2361
    const/4 v14, 0x5

    .line 2362
    if-eq v10, v14, :cond_60

    .line 2363
    .line 2364
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 2365
    .line 2366
    .line 2367
    goto :goto_23

    .line 2368
    :cond_60
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2369
    .line 2370
    .line 2371
    move-result v3

    .line 2372
    move v9, v3

    .line 2373
    goto :goto_23

    .line 2374
    :cond_61
    const/4 v14, 0x5

    .line 2375
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 2376
    .line 2377
    .line 2378
    move-result v3

    .line 2379
    move v8, v3

    .line 2380
    goto :goto_23

    .line 2381
    :cond_62
    const/4 v13, 0x4

    .line 2382
    const/4 v14, 0x5

    .line 2383
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2384
    .line 2385
    .line 2386
    move-result-wide v6

    .line 2387
    goto :goto_23

    .line 2388
    :cond_63
    const/4 v13, 0x4

    .line 2389
    const/4 v14, 0x5

    .line 2390
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 2391
    .line 2392
    .line 2393
    move-result-wide v3

    .line 2394
    move-wide v4, v3

    .line 2395
    goto :goto_23

    .line 2396
    :cond_64
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 2397
    .line 2398
    .line 2399
    new-instance v3, Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 2400
    .line 2401
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/cast/MediaLiveSeekableRange;-><init>(JJZZ)V

    .line 2402
    .line 2403
    .line 2404
    return-object v3

    .line 2405
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
        :pswitch_78
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_5e
        :pswitch_55
        :pswitch_3f
        :pswitch_35
        :pswitch_34
        :pswitch_28
        :pswitch_27
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 2406
    .line 2407
    .line 2408
    .line 2409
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
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 2468
    .line 2469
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
    :pswitch_data_2
    .packed-switch 0x2
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
    .end packed-switch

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
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    :pswitch_data_3
    .packed-switch 0x2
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
    .end packed-switch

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
    :pswitch_data_4
    .packed-switch 0x2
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
    .end packed-switch

    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    :pswitch_data_5
    .packed-switch 0x2
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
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
    :pswitch_data_6
    .packed-switch 0x2
        :pswitch_54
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
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    :pswitch_data_7
    .packed-switch 0x2
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
    .end packed-switch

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
    :pswitch_data_8
    .packed-switch 0x2
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
    .end packed-switch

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
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    :pswitch_data_9
    .packed-switch 0x2
        :pswitch_77
        :pswitch_76
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ej2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/zzj;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/location/ActivityRecognitionResult;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzj;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/common/internal/zzj;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/common/internal/BinderWrapper;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/media/ImageHints;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzfk;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzff;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzey;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzew;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/internal/cast/zzev;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/common/api/Status;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/cast/VideoInfo;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/cast/VastAdsRequest;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/cast/TextTrackStyle;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/cast/SessionState;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/common/api/Scope;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaTrack;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaStatus;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaQueueItem;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaQueueData;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaMetadata;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaLoadRequestData;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/gms/cast/AdBreakStatus;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/location/zzbx;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/google/android/gms/cast/MediaLiveSeekableRange;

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
