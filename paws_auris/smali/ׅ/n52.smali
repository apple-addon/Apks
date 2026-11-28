.class public final Lׅ/n52;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# static fields
.field public static final B:Lׅ/n52;


# instance fields
.field public final synthetic В:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/n52;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/n52;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/n52;->B:Lׅ/n52;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/n52;->В:I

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
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, Lׅ/n52;->В:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x1

    .line 11
    const/4 v7, 0x0

    .line 12
    packed-switch v2, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    move-object v8, v7

    .line 20
    const/4 v7, 0x0

    .line 21
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    if-ge v9, v2, :cond_3

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 28
    .line 29
    .line 30
    move-result v9

    .line 31
    int-to-char v10, v9

    .line 32
    if-eq v10, v6, :cond_2

    .line 33
    .line 34
    if-eq v10, v4, :cond_1

    .line 35
    .line 36
    if-eq v10, v3, :cond_0

    .line 37
    .line 38
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-static {v2, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;

    .line 61
    .line 62
    invoke-direct {v0, v5, v7, v8}, Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;-><init>(IILandroid/os/Bundle;)V

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    :pswitch_0
    invoke-static {v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    move-object v8, v7

    .line 71
    const/4 v7, 0x0

    .line 72
    :goto_1
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    if-ge v9, v2, :cond_7

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    int-to-char v10, v9

    .line 83
    if-eq v10, v6, :cond_6

    .line 84
    .line 85
    if-eq v10, v4, :cond_5

    .line 86
    .line 87
    if-eq v10, v3, :cond_4

    .line 88
    .line 89
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    goto :goto_1

    .line 98
    :cond_5
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    goto :goto_1

    .line 103
    :cond_6
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    goto :goto_1

    .line 108
    :cond_7
    invoke-static {v2, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Lcom/google/android/gms/common/server/FavaDiagnosticsEntity;

    .line 112
    .line 113
    invoke-direct {v0, v8, v5, v7}, Lcom/google/android/gms/common/server/FavaDiagnosticsEntity;-><init>(Ljava/lang/String;II)V

    .line 114
    .line 115
    .line 116
    return-object v0

    .line 117
    :pswitch_1
    invoke-static {v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    const/4 v3, 0x0

    .line 122
    :goto_2
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-ge v7, v2, :cond_a

    .line 127
    .line 128
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    int-to-char v8, v7

    .line 133
    if-eq v8, v6, :cond_9

    .line 134
    .line 135
    if-eq v8, v4, :cond_8

    .line 136
    .line 137
    invoke-static {v7, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_8
    invoke-static {v7, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    goto :goto_2

    .line 146
    :cond_9
    invoke-static {v7, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    goto :goto_2

    .line 151
    :cond_a
    invoke-static {v2, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 152
    .line 153
    .line 154
    new-instance v0, Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;

    .line 155
    .line 156
    invoke-direct {v0, v3, v5}, Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;-><init>(IZ)V

    .line 157
    .line 158
    .line 159
    return-object v0

    .line 160
    :pswitch_2
    invoke-static {v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    :goto_3
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-ge v3, v2, :cond_d

    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    int-to-char v8, v3

    .line 175
    if-eq v8, v6, :cond_c

    .line 176
    .line 177
    if-eq v8, v4, :cond_b

    .line 178
    .line 179
    invoke-static {v3, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 180
    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_b
    invoke-static {v3, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    goto :goto_3

    .line 188
    :cond_c
    invoke-static {v3, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    goto :goto_3

    .line 193
    :cond_d
    invoke-static {v2, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 194
    .line 195
    .line 196
    new-instance v0, Lcom/google/android/gms/common/internal/ClientIdentity;

    .line 197
    .line 198
    invoke-direct {v0, v5, v7}, Lcom/google/android/gms/common/internal/ClientIdentity;-><init>(ILjava/lang/String;)V

    .line 199
    .line 200
    .line 201
    return-object v0

    .line 202
    :pswitch_3
    invoke-static {v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    move-object v8, v7

    .line 207
    const/4 v7, 0x0

    .line 208
    :goto_4
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    if-ge v9, v2, :cond_11

    .line 213
    .line 214
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    int-to-char v10, v9

    .line 219
    if-eq v10, v6, :cond_10

    .line 220
    .line 221
    if-eq v10, v4, :cond_f

    .line 222
    .line 223
    if-eq v10, v3, :cond_e

    .line 224
    .line 225
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 226
    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_e
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 230
    .line 231
    .line 232
    move-result v7

    .line 233
    goto :goto_4

    .line 234
    :cond_f
    sget-object v8, Landroid/os/ParcelFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 235
    .line 236
    invoke-static {v0, v9, v8}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    check-cast v8, Landroid/os/ParcelFileDescriptor;

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :cond_10
    invoke-static {v9, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    goto :goto_4

    .line 248
    :cond_11
    invoke-static {v2, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 249
    .line 250
    .line 251
    new-instance v0, Lcom/google/android/gms/common/data/BitmapTeleporter;

    .line 252
    .line 253
    invoke-direct {v0, v5, v8, v7}, Lcom/google/android/gms/common/data/BitmapTeleporter;-><init>(ILandroid/os/ParcelFileDescriptor;I)V

    .line 254
    .line 255
    .line 256
    return-object v0

    .line 257
    :pswitch_4
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 258
    .line 259
    .line 260
    move-result-wide v2

    .line 261
    sget-object v4, Lׅ/p52;->В:Lׅ/p52;

    .line 262
    .line 263
    monitor-enter v4

    .line 264
    :try_start_0
    sget-wide v5, Lׅ/p52;->B:J

    .line 265
    .line 266
    cmp-long v0, v2, v5

    .line 267
    .line 268
    if-nez v0, :cond_12

    .line 269
    .line 270
    sget-object v7, Lׅ/p52;->А:Lcom/auris/audioplayer/rest/library/UriAndIds;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :catchall_0
    move-exception v0

    .line 274
    goto :goto_6

    .line 275
    :cond_12
    :goto_5
    monitor-exit v4

    .line 276
    return-object v7

    .line 277
    :goto_6
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 278
    throw v0

    .line 279
    :pswitch_5
    new-instance v2, Lcom/google/android/material/datepicker/SingleDateSelector;

    .line 280
    .line 281
    invoke-direct {v2}, Lcom/google/android/material/datepicker/SingleDateSelector;-><init>()V

    .line 282
    .line 283
    .line 284
    const-class v3, Ljava/lang/Long;

    .line 285
    .line 286
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, Ljava/lang/Long;

    .line 295
    .line 296
    iput-object v0, v2, Lcom/google/android/material/datepicker/SingleDateSelector;->B:Ljava/lang/Long;

    .line 297
    .line 298
    return-object v2

    .line 299
    :pswitch_6
    new-instance v2, Landroid/support/v4/os/ResultReceiver;

    .line 300
    .line 301
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v0}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sget v3, Lׅ/dk1;->х:I

    .line 309
    .line 310
    if-nez v0, :cond_13

    .line 311
    .line 312
    goto :goto_7

    .line 313
    :cond_13
    sget-object v3, Lׅ/se0;->В:Ljava/lang/String;

    .line 314
    .line 315
    invoke-interface {v0, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    if-eqz v3, :cond_14

    .line 320
    .line 321
    instance-of v4, v3, Lׅ/se0;

    .line 322
    .line 323
    if-eqz v4, :cond_14

    .line 324
    .line 325
    move-object v7, v3

    .line 326
    check-cast v7, Lׅ/se0;

    .line 327
    .line 328
    goto :goto_7

    .line 329
    :cond_14
    new-instance v7, Lׅ/re0;

    .line 330
    .line 331
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 332
    .line 333
    .line 334
    iput-object v0, v7, Lׅ/re0;->A:Landroid/os/IBinder;

    .line 335
    .line 336
    :goto_7
    iput-object v7, v2, Landroid/support/v4/os/ResultReceiver;->B:Lׅ/se0;

    .line 337
    .line 338
    return-object v2

    .line 339
    :pswitch_7
    new-instance v2, Landroid/support/v4/media/RatingCompat;

    .line 340
    .line 341
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    invoke-virtual {v0}, Landroid/os/Parcel;->readFloat()F

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    invoke-direct {v2, v3, v0}, Landroid/support/v4/media/RatingCompat;-><init>(IF)V

    .line 350
    .line 351
    .line 352
    return-object v2

    .line 353
    :pswitch_8
    new-instance v2, Lcom/google/android/material/datepicker/RangeDateSelector;

    .line 354
    .line 355
    invoke-direct {v2}, Lcom/google/android/material/datepicker/RangeDateSelector;-><init>()V

    .line 356
    .line 357
    .line 358
    const-class v3, Ljava/lang/Long;

    .line 359
    .line 360
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    check-cast v4, Ljava/lang/Long;

    .line 369
    .line 370
    iput-object v4, v2, Lcom/google/android/material/datepicker/RangeDateSelector;->A:Ljava/lang/Long;

    .line 371
    .line 372
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    check-cast v0, Ljava/lang/Long;

    .line 381
    .line 382
    iput-object v0, v2, Lcom/google/android/material/datepicker/RangeDateSelector;->X:Ljava/lang/Long;

    .line 383
    .line 384
    return-object v2

    .line 385
    :pswitch_9
    new-instance v2, Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 386
    .line 387
    invoke-direct {v2, v0}, Landroid/support/v4/media/session/PlaybackStateCompat;-><init>(Landroid/os/Parcel;)V

    .line 388
    .line 389
    .line 390
    return-object v2

    .line 391
    :pswitch_a
    new-instance v2, Landroid/support/v4/media/session/ParcelableVolumeInfo;

    .line 392
    .line 393
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 397
    .line 398
    .line 399
    move-result v3

    .line 400
    iput v3, v2, Landroid/support/v4/media/session/ParcelableVolumeInfo;->B:I

    .line 401
    .line 402
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    iput v3, v2, Landroid/support/v4/media/session/ParcelableVolumeInfo;->X:I

    .line 407
    .line 408
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    iput v3, v2, Landroid/support/v4/media/session/ParcelableVolumeInfo;->x:I

    .line 413
    .line 414
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    iput v3, v2, Landroid/support/v4/media/session/ParcelableVolumeInfo;->y:I

    .line 419
    .line 420
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    iput v0, v2, Landroid/support/v4/media/session/ParcelableVolumeInfo;->A:I

    .line 425
    .line 426
    return-object v2

    .line 427
    :pswitch_b
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    new-instance v3, Lcom/google/android/material/internal/ParcelableSparseIntArray;

    .line 432
    .line 433
    invoke-direct {v3, v2}, Landroid/util/SparseIntArray;-><init>(I)V

    .line 434
    .line 435
    .line 436
    new-array v4, v2, [I

    .line 437
    .line 438
    new-array v6, v2, [I

    .line 439
    .line 440
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->readIntArray([I)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v0, v6}, Landroid/os/Parcel;->readIntArray([I)V

    .line 444
    .line 445
    .line 446
    :goto_8
    if-ge v5, v2, :cond_15

    .line 447
    .line 448
    aget v0, v4, v5

    .line 449
    .line 450
    aget v7, v6, v5

    .line 451
    .line 452
    invoke-virtual {v3, v0, v7}, Landroid/util/SparseIntArray;->put(II)V

    .line 453
    .line 454
    .line 455
    add-int/lit8 v5, v5, 0x1

    .line 456
    .line 457
    goto :goto_8

    .line 458
    :cond_15
    return-object v3

    .line 459
    :pswitch_c
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    new-instance v3, Lcom/google/android/material/internal/ParcelableSparseBooleanArray;

    .line 464
    .line 465
    invoke-direct {v3, v2}, Landroid/util/SparseBooleanArray;-><init>(I)V

    .line 466
    .line 467
    .line 468
    new-array v4, v2, [I

    .line 469
    .line 470
    new-array v6, v2, [Z

    .line 471
    .line 472
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->readIntArray([I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v0, v6}, Landroid/os/Parcel;->readBooleanArray([Z)V

    .line 476
    .line 477
    .line 478
    :goto_9
    if-ge v5, v2, :cond_16

    .line 479
    .line 480
    aget v0, v4, v5

    .line 481
    .line 482
    aget-boolean v7, v6, v5

    .line 483
    .line 484
    invoke-virtual {v3, v0, v7}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 485
    .line 486
    .line 487
    add-int/lit8 v5, v5, 0x1

    .line 488
    .line 489
    goto :goto_9

    .line 490
    :cond_16
    return-object v3

    .line 491
    :pswitch_d
    new-instance v2, Landroidx/versionedparcelable/ParcelImpl;

    .line 492
    .line 493
    invoke-direct {v2, v0}, Landroidx/versionedparcelable/ParcelImpl;-><init>(Landroid/os/Parcel;)V

    .line 494
    .line 495
    .line 496
    return-object v2

    .line 497
    :pswitch_e
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 509
    .line 510
    .line 511
    move-result v4

    .line 512
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 513
    .line 514
    .line 515
    move-result v5

    .line 516
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 517
    .line 518
    .line 519
    move-result v6

    .line 520
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 521
    .line 522
    .line 523
    move-result-wide v7

    .line 524
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 525
    .line 526
    .line 527
    move-result-wide v9

    .line 528
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 529
    .line 530
    .line 531
    move-result-wide v11

    .line 532
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 533
    .line 534
    .line 535
    move-result-wide v13

    .line 536
    new-instance v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 537
    .line 538
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 539
    .line 540
    .line 541
    iput v2, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 542
    .line 543
    iput v3, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 544
    .line 545
    iput v4, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 546
    .line 547
    iput v5, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 548
    .line 549
    iput v6, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 550
    .line 551
    iput-wide v7, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 552
    .line 553
    iput-wide v9, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 554
    .line 555
    iput-wide v11, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 556
    .line 557
    iput-wide v13, v0, Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 558
    .line 559
    return-object v0

    .line 560
    :pswitch_f
    invoke-virtual {v0, v7}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    new-instance v2, Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 565
    .line 566
    invoke-direct {v2, v0, v7}, Landroid/support/v4/media/session/MediaSessionCompat$Token;-><init>(Ljava/lang/Object;Landroid/support/v4/media/session/А;)V

    .line 567
    .line 568
    .line 569
    return-object v2

    .line 570
    :pswitch_10
    new-instance v2, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 571
    .line 572
    invoke-direct {v2, v0}, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;-><init>(Landroid/os/Parcel;)V

    .line 573
    .line 574
    .line 575
    return-object v2

    .line 576
    :pswitch_11
    new-instance v2, Landroid/support/v4/media/MediaMetadataCompat;

    .line 577
    .line 578
    invoke-direct {v2, v0}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Parcel;)V

    .line 579
    .line 580
    .line 581
    return-object v2

    .line 582
    :pswitch_12
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 583
    .line 584
    sget-object v3, Landroid/media/MediaDescription;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 585
    .line 586
    invoke-interface {v3, v0}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    const-string v3, "android.support.v4.media.description.NULL_BUNDLE_FLAG"

    .line 591
    .line 592
    const-string v5, "android.support.v4.media.description.MEDIA_URI"

    .line 593
    .line 594
    if-eqz v0, :cond_1d

    .line 595
    .line 596
    check-cast v0, Landroid/media/MediaDescription;

    .line 597
    .line 598
    invoke-static {v0}, Lׅ/hr0;->X(Landroid/media/MediaDescription;)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v9

    .line 602
    invoke-static {v0}, Lׅ/hr0;->y(Landroid/media/MediaDescription;)Ljava/lang/CharSequence;

    .line 603
    .line 604
    .line 605
    move-result-object v10

    .line 606
    invoke-static {v0}, Lׅ/hr0;->x(Landroid/media/MediaDescription;)Ljava/lang/CharSequence;

    .line 607
    .line 608
    .line 609
    move-result-object v11

    .line 610
    invoke-static {v0}, Lׅ/hr0;->А(Landroid/media/MediaDescription;)Ljava/lang/CharSequence;

    .line 611
    .line 612
    .line 613
    move-result-object v12

    .line 614
    invoke-static {v0}, Lׅ/hr0;->х(Landroid/media/MediaDescription;)Landroid/graphics/Bitmap;

    .line 615
    .line 616
    .line 617
    move-result-object v13

    .line 618
    invoke-static {v0}, Lׅ/hr0;->Х(Landroid/media/MediaDescription;)Landroid/net/Uri;

    .line 619
    .line 620
    .line 621
    move-result-object v14

    .line 622
    invoke-static {v0}, Lׅ/hr0;->A(Landroid/media/MediaDescription;)Landroid/os/Bundle;

    .line 623
    .line 624
    .line 625
    move-result-object v6

    .line 626
    if-eqz v6, :cond_17

    .line 627
    .line 628
    invoke-static {v6}, Lׅ/ft0;->Q(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 629
    .line 630
    .line 631
    move-result-object v6

    .line 632
    :cond_17
    if-eqz v6, :cond_18

    .line 633
    .line 634
    invoke-virtual {v6, v5}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 635
    .line 636
    .line 637
    move-result-object v8

    .line 638
    check-cast v8, Landroid/net/Uri;

    .line 639
    .line 640
    goto :goto_a

    .line 641
    :cond_18
    move-object v8, v7

    .line 642
    :goto_a
    if-eqz v8, :cond_1a

    .line 643
    .line 644
    invoke-virtual {v6, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 645
    .line 646
    .line 647
    move-result v15

    .line 648
    if-eqz v15, :cond_19

    .line 649
    .line 650
    invoke-virtual {v6}, Landroid/os/BaseBundle;->size()I

    .line 651
    .line 652
    .line 653
    move-result v15

    .line 654
    if-ne v15, v4, :cond_19

    .line 655
    .line 656
    move-object v15, v7

    .line 657
    goto :goto_b

    .line 658
    :cond_19
    invoke-virtual {v6, v5}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v6, v3}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    :cond_1a
    move-object v15, v6

    .line 665
    :goto_b
    if-eqz v8, :cond_1b

    .line 666
    .line 667
    move-object/from16 v16, v8

    .line 668
    .line 669
    goto :goto_c

    .line 670
    :cond_1b
    const/16 v3, 0x17

    .line 671
    .line 672
    if-lt v2, v3, :cond_1c

    .line 673
    .line 674
    invoke-static {v0}, Lׅ/ir0;->В(Landroid/media/MediaDescription;)Landroid/net/Uri;

    .line 675
    .line 676
    .line 677
    move-result-object v7

    .line 678
    :cond_1c
    move-object/from16 v16, v7

    .line 679
    .line 680
    :goto_c
    new-instance v8, Landroid/support/v4/media/MediaDescriptionCompat;

    .line 681
    .line 682
    invoke-direct/range {v8 .. v16}, Landroid/support/v4/media/MediaDescriptionCompat;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 683
    .line 684
    .line 685
    iput-object v0, v8, Landroid/support/v4/media/MediaDescriptionCompat;->P:Landroid/media/MediaDescription;

    .line 686
    .line 687
    move-object v7, v8

    .line 688
    :cond_1d
    return-object v7

    .line 689
    :pswitch_13
    new-instance v2, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 690
    .line 691
    invoke-direct {v2, v0}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/os/Parcel;)V

    .line 692
    .line 693
    .line 694
    return-object v2

    .line 695
    :pswitch_14
    const-string v2, "inParcel"

    .line 696
    .line 697
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 698
    .line 699
    .line 700
    new-instance v2, Landroidx/activity/result/IntentSenderRequest;

    .line 701
    .line 702
    const-class v3, Landroid/content/IntentSender;

    .line 703
    .line 704
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 705
    .line 706
    .line 707
    move-result-object v3

    .line 708
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 709
    .line 710
    .line 711
    move-result-object v3

    .line 712
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    check-cast v3, Landroid/content/IntentSender;

    .line 716
    .line 717
    const-class v4, Landroid/content/Intent;

    .line 718
    .line 719
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 720
    .line 721
    .line 722
    move-result-object v4

    .line 723
    invoke-virtual {v0, v4}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    check-cast v4, Landroid/content/Intent;

    .line 728
    .line 729
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 730
    .line 731
    .line 732
    move-result v5

    .line 733
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 734
    .line 735
    .line 736
    move-result v0

    .line 737
    invoke-direct {v2, v3, v4, v5, v0}, Landroidx/activity/result/IntentSenderRequest;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 738
    .line 739
    .line 740
    return-object v2

    .line 741
    :pswitch_15
    return-object v7

    .line 742
    :pswitch_16
    new-instance v2, Lcom/auris/widget/player/data/IdAndPath;

    .line 743
    .line 744
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 745
    .line 746
    .line 747
    move-result-wide v3

    .line 748
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    invoke-direct {v2, v0, v3, v4}, Lcom/auris/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 753
    .line 754
    .line 755
    return-object v2

    .line 756
    :pswitch_17
    new-instance v2, Lcom/google/android/material/datepicker/DateValidatorPointForward;

    .line 757
    .line 758
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 759
    .line 760
    .line 761
    move-result-wide v3

    .line 762
    invoke-direct {v2, v3, v4}, Lcom/google/android/material/datepicker/DateValidatorPointForward;-><init>(J)V

    .line 763
    .line 764
    .line 765
    return-object v2

    .line 766
    :pswitch_18
    new-instance v2, Lcom/google/android/material/datepicker/DateValidatorPointBackward;

    .line 767
    .line 768
    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    .line 769
    .line 770
    .line 771
    move-result-wide v3

    .line 772
    invoke-direct {v2, v3, v4}, Lcom/google/android/material/datepicker/DateValidatorPointBackward;-><init>(J)V

    .line 773
    .line 774
    .line 775
    return-object v2

    .line 776
    :pswitch_19
    new-instance v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;

    .line 777
    .line 778
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 779
    .line 780
    .line 781
    const/16 v3, 0xff

    .line 782
    .line 783
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->X:I

    .line 784
    .line 785
    const/4 v3, -0x1

    .line 786
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->x:I

    .line 787
    .line 788
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 789
    .line 790
    .line 791
    move-result v3

    .line 792
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->B:I

    .line 793
    .line 794
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 795
    .line 796
    .line 797
    move-result v3

    .line 798
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->A:I

    .line 799
    .line 800
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 801
    .line 802
    .line 803
    move-result v3

    .line 804
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->X:I

    .line 805
    .line 806
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 807
    .line 808
    .line 809
    move-result v3

    .line 810
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->x:I

    .line 811
    .line 812
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 813
    .line 814
    .line 815
    move-result v3

    .line 816
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->y:I

    .line 817
    .line 818
    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v3

    .line 822
    iput-object v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->K:Ljava/lang/String;

    .line 823
    .line 824
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 825
    .line 826
    .line 827
    move-result v3

    .line 828
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->H:I

    .line 829
    .line 830
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 831
    .line 832
    .line 833
    move-result v3

    .line 834
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->Р:I

    .line 835
    .line 836
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 837
    .line 838
    .line 839
    move-result v3

    .line 840
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->р:I

    .line 841
    .line 842
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 843
    .line 844
    .line 845
    move-result v3

    .line 846
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->p:I

    .line 847
    .line 848
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 849
    .line 850
    .line 851
    move-result v3

    .line 852
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->О:I

    .line 853
    .line 854
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 855
    .line 856
    .line 857
    move-result v3

    .line 858
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->O:I

    .line 859
    .line 860
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 861
    .line 862
    .line 863
    move-result v3

    .line 864
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->о:I

    .line 865
    .line 866
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 867
    .line 868
    .line 869
    move-result v3

    .line 870
    iput v3, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->o:I

    .line 871
    .line 872
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 873
    .line 874
    .line 875
    move-result v0

    .line 876
    if-eqz v0, :cond_1e

    .line 877
    .line 878
    const/4 v5, 0x1

    .line 879
    :cond_1e
    iput-boolean v5, v2, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->P:Z

    .line 880
    .line 881
    return-object v2

    .line 882
    :pswitch_1a
    new-instance v2, Landroidx/activity/result/ActivityResult;

    .line 883
    .line 884
    invoke-direct {v2, v0}, Landroidx/activity/result/ActivityResult;-><init>(Landroid/os/Parcel;)V

    .line 885
    .line 886
    .line 887
    return-object v2

    .line 888
    :pswitch_1b
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 889
    .line 890
    .line 891
    move-result v2

    .line 892
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 893
    .line 894
    .line 895
    move-result v3

    .line 896
    const v4, -0xc2a5d3a

    .line 897
    .line 898
    .line 899
    if-ne v3, v4, :cond_21

    .line 900
    .line 901
    invoke-static {v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 902
    .line 903
    .line 904
    move-result v2

    .line 905
    :goto_d
    invoke-virtual {v0}, Landroid/os/Parcel;->dataPosition()I

    .line 906
    .line 907
    .line 908
    move-result v3

    .line 909
    if-ge v3, v2, :cond_20

    .line 910
    .line 911
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 912
    .line 913
    .line 914
    move-result v3

    .line 915
    int-to-char v4, v3

    .line 916
    if-eq v4, v6, :cond_1f

    .line 917
    .line 918
    invoke-static {v3, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 919
    .line 920
    .line 921
    goto :goto_d

    .line 922
    :cond_1f
    sget-object v4, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 923
    .line 924
    invoke-static {v0, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 925
    .line 926
    .line 927
    move-result-object v3

    .line 928
    move-object v7, v3

    .line 929
    check-cast v7, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 930
    .line 931
    goto :goto_d

    .line 932
    :cond_20
    invoke-static {v2, v0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 933
    .line 934
    .line 935
    new-instance v0, Lcom/google/android/gms/common/api/ApiMetadata;

    .line 936
    .line 937
    invoke-direct {v0, v7}, Lcom/google/android/gms/common/api/ApiMetadata;-><init>(Lcom/google/android/gms/common/api/ComplianceOptions;)V

    .line 938
    .line 939
    .line 940
    goto :goto_e

    .line 941
    :cond_21
    add-int/lit8 v2, v2, -0x4

    .line 942
    .line 943
    invoke-virtual {v0, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 944
    .line 945
    .line 946
    sget-object v0, Lcom/google/android/gms/common/api/ApiMetadata;->X:Lcom/google/android/gms/common/api/ApiMetadata;

    .line 947
    .line 948
    :goto_e
    return-object v0

    .line 949
    :pswitch_1c
    const-class v2, Lׅ/n52;

    .line 950
    .line 951
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 952
    .line 953
    .line 954
    move-result-object v3

    .line 955
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 956
    .line 957
    .line 958
    move-result-object v3

    .line 959
    move-object v9, v3

    .line 960
    check-cast v9, Landroid/net/Uri;

    .line 961
    .line 962
    invoke-virtual {v0}, Landroid/os/Parcel;->createLongArray()[J

    .line 963
    .line 964
    .line 965
    move-result-object v10

    .line 966
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 967
    .line 968
    .line 969
    move-result-object v3

    .line 970
    invoke-virtual {v0, v3}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 971
    .line 972
    .line 973
    move-result-object v3

    .line 974
    move-object v11, v3

    .line 975
    check-cast v11, Landroid/content/ContentValues;

    .line 976
    .line 977
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 978
    .line 979
    .line 980
    move-result-object v2

    .line 981
    invoke-virtual {v0, v2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    move-object v12, v0

    .line 986
    check-cast v12, Landroid/os/Bundle;

    .line 987
    .line 988
    if-eqz v9, :cond_22

    .line 989
    .line 990
    if-eqz v10, :cond_22

    .line 991
    .line 992
    new-instance v8, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 993
    .line 994
    const/16 v13, 0x10

    .line 995
    .line 996
    invoke-direct/range {v8 .. v13}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 997
    .line 998
    .line 999
    move-object v7, v8

    .line 1000
    :cond_22
    return-object v7

    .line 1001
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

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/n52;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/internal/GoogleSignInOptionsExtensionParcelable;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/common/server/FavaDiagnosticsEntity;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/common/internal/ClientIdentity;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/common/data/BitmapTeleporter;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/material/datepicker/SingleDateSelector;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Landroid/support/v4/os/ResultReceiver;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Landroid/support/v4/media/RatingCompat;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/material/datepicker/RangeDateSelector;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Landroid/support/v4/media/session/ParcelableVolumeInfo;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/material/internal/ParcelableSparseIntArray;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/material/internal/ParcelableSparseBooleanArray;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Landroidx/versionedparcelable/ParcelImpl;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Landroid/support/v4/media/MediaMetadataCompat;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Landroid/support/v4/media/MediaDescriptionCompat;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Landroidx/activity/result/IntentSenderRequest;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/auris/utils/IdsAndPosesMap;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/auris/widget/player/data/IdAndPath;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/material/datepicker/DateValidatorPointForward;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/material/datepicker/DateValidatorPointBackward;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [Lcom/google/android/material/badge/BadgeDrawable$SavedState;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Landroidx/activity/result/ActivityResult;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [Lcom/google/android/gms/common/api/ApiMetadata;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [Lcom/auris/audioplayer/rest/library/UriAndIds;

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
