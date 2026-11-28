.class public final Lׅ/f52;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# static fields
.field public static final B:Lׅ/f52;


# instance fields
.field public final synthetic В:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/f52;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/f52;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/f52;->B:Lׅ/f52;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/f52;->В:I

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
    .locals 14

    .line 1
    iget v0, p0, Lׅ/f52;->В:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v4, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-ge v5, v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    int-to-char v6, v5

    .line 26
    if-eq v6, v3, :cond_1

    .line 27
    .line 28
    if-eq v6, v1, :cond_0

    .line 29
    .line 30
    invoke-static {v5, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {v5, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {v5, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;

    .line 48
    .line 49
    invoke-direct {p1, v4, v2}, Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;-><init>(IZ)V

    .line 50
    .line 51
    .line 52
    return-object p1

    .line 53
    :pswitch_0
    invoke-static {p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-ge v5, v0, :cond_5

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    int-to-char v6, v5

    .line 68
    if-eq v6, v3, :cond_4

    .line 69
    .line 70
    if-eq v6, v1, :cond_3

    .line 71
    .line 72
    invoke-static {v5, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-static {v5, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    invoke-static {v5, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    goto :goto_1

    .line 86
    :cond_5
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 87
    .line 88
    .line 89
    new-instance p1, Lcom/google/android/gms/common/internal/ClientIdentity;

    .line 90
    .line 91
    invoke-direct {p1, v2, v4}, Lcom/google/android/gms/common/internal/ClientIdentity;-><init>(ILjava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-object p1

    .line 95
    :pswitch_1
    invoke-static {p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    move-object v5, v4

    .line 100
    const/4 v4, 0x0

    .line 101
    :goto_2
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-ge v6, v0, :cond_9

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    int-to-char v7, v6

    .line 112
    if-eq v7, v3, :cond_8

    .line 113
    .line 114
    if-eq v7, v1, :cond_7

    .line 115
    .line 116
    const/4 v8, 0x3

    .line 117
    if-eq v7, v8, :cond_6

    .line 118
    .line 119
    invoke-static {v6, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_6
    invoke-static {v6, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    goto :goto_2

    .line 128
    :cond_7
    sget-object v5, Landroid/os/ParcelFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 129
    .line 130
    invoke-static {p1, v6, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    check-cast v5, Landroid/os/ParcelFileDescriptor;

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_8
    invoke-static {v6, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    goto :goto_2

    .line 142
    :cond_9
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 143
    .line 144
    .line 145
    new-instance p1, Lcom/google/android/gms/common/data/BitmapTeleporter;

    .line 146
    .line 147
    invoke-direct {p1, v2, v5, v4}, Lcom/google/android/gms/common/data/BitmapTeleporter;-><init>(ILandroid/os/ParcelFileDescriptor;I)V

    .line 148
    .line 149
    .line 150
    return-object p1

    .line 151
    :pswitch_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 152
    .line 153
    .line 154
    move-result-wide v0

    .line 155
    sget-object v2, Lׅ/h52;->В:Lׅ/h52;

    .line 156
    .line 157
    monitor-enter v2

    .line 158
    :try_start_0
    sget-wide v5, Lׅ/h52;->B:J

    .line 159
    .line 160
    cmp-long p1, v0, v5

    .line 161
    .line 162
    if-nez p1, :cond_a

    .line 163
    .line 164
    sget-object v4, Lׅ/h52;->А:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :catchall_0
    move-exception v0

    .line 168
    move-object p1, v0

    .line 169
    goto :goto_4

    .line 170
    :cond_a
    :goto_3
    monitor-exit v2

    .line 171
    return-object v4

    .line 172
    :goto_4
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 173
    throw p1

    .line 174
    :pswitch_3
    new-instance v0, Lcom/google/android/material/datepicker/SingleDateSelector;

    .line 175
    .line 176
    invoke-direct {v0}, Lcom/google/android/material/datepicker/SingleDateSelector;-><init>()V

    .line 177
    .line 178
    .line 179
    const-class v1, Ljava/lang/Long;

    .line 180
    .line 181
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Ljava/lang/Long;

    .line 190
    .line 191
    iput-object p1, v0, Lcom/google/android/material/datepicker/SingleDateSelector;->B:Ljava/lang/Long;

    .line 192
    .line 193
    return-object v0

    .line 194
    :pswitch_4
    new-instance v0, Lrikka/shizuku/ShizukuRemoteProcess;

    .line 195
    .line 196
    invoke-direct {v0}, Ljava/lang/Process;-><init>()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    sget v1, Lׅ/wd0;->A:I

    .line 204
    .line 205
    if-nez p1, :cond_b

    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_b
    const-string v1, "moe.shizuku.server.IRemoteProcess"

    .line 209
    .line 210
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    if-eqz v1, :cond_c

    .line 215
    .line 216
    instance-of v2, v1, Lׅ/xd0;

    .line 217
    .line 218
    if-eqz v2, :cond_c

    .line 219
    .line 220
    move-object v4, v1

    .line 221
    check-cast v4, Lׅ/xd0;

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_c
    new-instance v4, Lׅ/vd0;

    .line 225
    .line 226
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 227
    .line 228
    .line 229
    iput-object p1, v4, Lׅ/vd0;->A:Landroid/os/IBinder;

    .line 230
    .line 231
    :goto_5
    iput-object v4, v0, Lrikka/shizuku/ShizukuRemoteProcess;->B:Lׅ/xd0;

    .line 232
    .line 233
    return-object v0

    .line 234
    :pswitch_5
    new-instance v0, Landroid/support/v4/os/ResultReceiver;

    .line 235
    .line 236
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    sget v1, Lׅ/ui1;->х:I

    .line 244
    .line 245
    if-nez p1, :cond_d

    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_d
    sget-object v1, Lׅ/zd0;->В:Ljava/lang/String;

    .line 249
    .line 250
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    if-eqz v1, :cond_e

    .line 255
    .line 256
    instance-of v2, v1, Lׅ/zd0;

    .line 257
    .line 258
    if-eqz v2, :cond_e

    .line 259
    .line 260
    move-object v4, v1

    .line 261
    check-cast v4, Lׅ/zd0;

    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_e
    new-instance v4, Lׅ/yd0;

    .line 265
    .line 266
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 267
    .line 268
    .line 269
    iput-object p1, v4, Lׅ/yd0;->A:Landroid/os/IBinder;

    .line 270
    .line 271
    :goto_6
    iput-object v4, v0, Landroid/support/v4/os/ResultReceiver;->B:Lׅ/zd0;

    .line 272
    .line 273
    return-object v0

    .line 274
    :pswitch_6
    new-instance v0, Landroid/support/v4/media/RatingCompat;

    .line 275
    .line 276
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    invoke-direct {v0, v1, p1}, Landroid/support/v4/media/RatingCompat;-><init>(IF)V

    .line 285
    .line 286
    .line 287
    return-object v0

    .line 288
    :pswitch_7
    new-instance v0, Lcom/google/android/material/datepicker/RangeDateSelector;

    .line 289
    .line 290
    invoke-direct {v0}, Lcom/google/android/material/datepicker/RangeDateSelector;-><init>()V

    .line 291
    .line 292
    .line 293
    const-class v1, Ljava/lang/Long;

    .line 294
    .line 295
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    check-cast v2, Ljava/lang/Long;

    .line 304
    .line 305
    iput-object v2, v0, Lcom/google/android/material/datepicker/RangeDateSelector;->B:Ljava/lang/Long;

    .line 306
    .line 307
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    check-cast p1, Ljava/lang/Long;

    .line 316
    .line 317
    iput-object p1, v0, Lcom/google/android/material/datepicker/RangeDateSelector;->A:Ljava/lang/Long;

    .line 318
    .line 319
    return-object v0

    .line 320
    :pswitch_8
    new-instance v0, Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 321
    .line 322
    invoke-direct {v0, p1}, Landroid/support/v4/media/session/PlaybackStateCompat;-><init>(Landroid/os/Parcel;)V

    .line 323
    .line 324
    .line 325
    return-object v0

    .line 326
    :pswitch_9
    new-instance v0, Landroid/support/v4/media/session/ParcelableVolumeInfo;

    .line 327
    .line 328
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    iput v1, v0, Landroid/support/v4/media/session/ParcelableVolumeInfo;->B:I

    .line 336
    .line 337
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    iput v1, v0, Landroid/support/v4/media/session/ParcelableVolumeInfo;->X:I

    .line 342
    .line 343
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    iput v1, v0, Landroid/support/v4/media/session/ParcelableVolumeInfo;->x:I

    .line 348
    .line 349
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    iput v1, v0, Landroid/support/v4/media/session/ParcelableVolumeInfo;->y:I

    .line 354
    .line 355
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    iput p1, v0, Landroid/support/v4/media/session/ParcelableVolumeInfo;->A:I

    .line 360
    .line 361
    return-object v0

    .line 362
    :pswitch_a
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    new-instance v1, Lcom/google/android/material/internal/ParcelableSparseIntArray;

    .line 367
    .line 368
    invoke-direct {v1, v0}, Landroid/util/SparseIntArray;-><init>(I)V

    .line 369
    .line 370
    .line 371
    new-array v3, v0, [I

    .line 372
    .line 373
    new-array v4, v0, [I

    .line 374
    .line 375
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->readIntArray([I)V

    .line 379
    .line 380
    .line 381
    :goto_7
    if-ge v2, v0, :cond_f

    .line 382
    .line 383
    aget p1, v3, v2

    .line 384
    .line 385
    aget v5, v4, v2

    .line 386
    .line 387
    invoke-virtual {v1, p1, v5}, Landroid/util/SparseIntArray;->put(II)V

    .line 388
    .line 389
    .line 390
    add-int/lit8 v2, v2, 0x1

    .line 391
    .line 392
    goto :goto_7

    .line 393
    :cond_f
    return-object v1

    .line 394
    :pswitch_b
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    new-instance v1, Lcom/google/android/material/internal/ParcelableSparseBooleanArray;

    .line 399
    .line 400
    invoke-direct {v1, v0}, Landroid/util/SparseBooleanArray;-><init>(I)V

    .line 401
    .line 402
    .line 403
    new-array v3, v0, [I

    .line 404
    .line 405
    new-array v4, v0, [Z

    .line 406
    .line 407
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->readBooleanArray([Z)V

    .line 411
    .line 412
    .line 413
    :goto_8
    if-ge v2, v0, :cond_10

    .line 414
    .line 415
    aget p1, v3, v2

    .line 416
    .line 417
    aget-boolean v5, v4, v2

    .line 418
    .line 419
    invoke-virtual {v1, p1, v5}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 420
    .line 421
    .line 422
    add-int/lit8 v2, v2, 0x1

    .line 423
    .line 424
    goto :goto_8

    .line 425
    :cond_10
    return-object v1

    .line 426
    :pswitch_c
    new-instance v0, Landroidx/versionedparcelable/ParcelImpl;

    .line 427
    .line 428
    invoke-direct {v0, p1}, Landroidx/versionedparcelable/ParcelImpl;-><init>(Landroid/os/Parcel;)V

    .line 429
    .line 430
    .line 431
    return-object v0

    .line 432
    :pswitch_d
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 433
    .line 434
    .line 435
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 448
    .line 449
    .line 450
    move-result v3

    .line 451
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 452
    .line 453
    .line 454
    move-result v4

    .line 455
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 456
    .line 457
    .line 458
    move-result-wide v5

    .line 459
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 460
    .line 461
    .line 462
    move-result-wide v7

    .line 463
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 464
    .line 465
    .line 466
    move-result-wide v9

    .line 467
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 468
    .line 469
    .line 470
    move-result-wide v11

    .line 471
    new-instance p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 472
    .line 473
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 474
    .line 475
    .line 476
    iput v0, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 477
    .line 478
    iput v1, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 479
    .line 480
    iput v2, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 481
    .line 482
    iput v3, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 483
    .line 484
    iput v4, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 485
    .line 486
    iput-wide v5, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 487
    .line 488
    iput-wide v7, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 489
    .line 490
    iput-wide v9, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 491
    .line 492
    iput-wide v11, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 493
    .line 494
    return-object p1

    .line 495
    :pswitch_e
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 496
    .line 497
    .line 498
    move-result-object p1

    .line 499
    new-instance v0, Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 500
    .line 501
    invoke-direct {v0, p1, v4}, Landroid/support/v4/media/session/MediaSessionCompat$Token;-><init>(Ljava/lang/Object;Landroid/support/v4/media/session/А;)V

    .line 502
    .line 503
    .line 504
    return-object v0

    .line 505
    :pswitch_f
    new-instance v0, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 506
    .line 507
    invoke-direct {v0, p1}, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;-><init>(Landroid/os/Parcel;)V

    .line 508
    .line 509
    .line 510
    return-object v0

    .line 511
    :pswitch_10
    new-instance v0, Landroid/support/v4/media/MediaMetadataCompat;

    .line 512
    .line 513
    invoke-direct {v0, p1}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Parcel;)V

    .line 514
    .line 515
    .line 516
    return-object v0

    .line 517
    :pswitch_11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 518
    .line 519
    sget-object v2, Landroid/media/MediaDescription;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 520
    .line 521
    invoke-interface {v2, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object p1

    .line 525
    const-string v2, "android.support.v4.media.description.NULL_BUNDLE_FLAG"

    .line 526
    .line 527
    const-string v3, "android.support.v4.media.description.MEDIA_URI"

    .line 528
    .line 529
    if-eqz p1, :cond_17

    .line 530
    .line 531
    check-cast p1, Landroid/media/MediaDescription;

    .line 532
    .line 533
    invoke-static {p1}, Lׅ/nq0;->X(Landroid/media/MediaDescription;)Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v6

    .line 537
    invoke-static {p1}, Lׅ/nq0;->y(Landroid/media/MediaDescription;)Ljava/lang/CharSequence;

    .line 538
    .line 539
    .line 540
    move-result-object v7

    .line 541
    invoke-static {p1}, Lׅ/nq0;->x(Landroid/media/MediaDescription;)Ljava/lang/CharSequence;

    .line 542
    .line 543
    .line 544
    move-result-object v8

    .line 545
    invoke-static {p1}, Lׅ/nq0;->А(Landroid/media/MediaDescription;)Ljava/lang/CharSequence;

    .line 546
    .line 547
    .line 548
    move-result-object v9

    .line 549
    invoke-static {p1}, Lׅ/nq0;->х(Landroid/media/MediaDescription;)Landroid/graphics/Bitmap;

    .line 550
    .line 551
    .line 552
    move-result-object v10

    .line 553
    invoke-static {p1}, Lׅ/nq0;->Х(Landroid/media/MediaDescription;)Landroid/net/Uri;

    .line 554
    .line 555
    .line 556
    move-result-object v11

    .line 557
    invoke-static {p1}, Lׅ/nq0;->A(Landroid/media/MediaDescription;)Landroid/os/Bundle;

    .line 558
    .line 559
    .line 560
    move-result-object v5

    .line 561
    if-eqz v5, :cond_11

    .line 562
    .line 563
    invoke-static {v5}, Lׅ/ls0;->Z(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 564
    .line 565
    .line 566
    move-result-object v5

    .line 567
    :cond_11
    if-eqz v5, :cond_12

    .line 568
    .line 569
    invoke-virtual {v5, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 570
    .line 571
    .line 572
    move-result-object v12

    .line 573
    check-cast v12, Landroid/net/Uri;

    .line 574
    .line 575
    goto :goto_9

    .line 576
    :cond_12
    move-object v12, v4

    .line 577
    :goto_9
    if-eqz v12, :cond_14

    .line 578
    .line 579
    invoke-virtual {v5, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 580
    .line 581
    .line 582
    move-result v13

    .line 583
    if-eqz v13, :cond_13

    .line 584
    .line 585
    invoke-virtual {v5}, Landroid/os/BaseBundle;->size()I

    .line 586
    .line 587
    .line 588
    move-result v13

    .line 589
    if-ne v13, v1, :cond_13

    .line 590
    .line 591
    move-object v5, v4

    .line 592
    goto :goto_a

    .line 593
    :cond_13
    invoke-virtual {v5, v3}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v5, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    :cond_14
    :goto_a
    if-eqz v12, :cond_15

    .line 600
    .line 601
    move-object v13, v12

    .line 602
    :goto_b
    move-object v12, v5

    .line 603
    goto :goto_c

    .line 604
    :cond_15
    const/16 v1, 0x17

    .line 605
    .line 606
    if-lt v0, v1, :cond_16

    .line 607
    .line 608
    invoke-static {p1}, Lׅ/oq0;->В(Landroid/media/MediaDescription;)Landroid/net/Uri;

    .line 609
    .line 610
    .line 611
    move-result-object v4

    .line 612
    :cond_16
    move-object v13, v4

    .line 613
    goto :goto_b

    .line 614
    :goto_c
    new-instance v5, Landroid/support/v4/media/MediaDescriptionCompat;

    .line 615
    .line 616
    invoke-direct/range {v5 .. v13}, Landroid/support/v4/media/MediaDescriptionCompat;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 617
    .line 618
    .line 619
    iput-object p1, v5, Landroid/support/v4/media/MediaDescriptionCompat;->P:Landroid/media/MediaDescription;

    .line 620
    .line 621
    move-object v4, v5

    .line 622
    :cond_17
    return-object v4

    .line 623
    :pswitch_12
    new-instance v0, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 624
    .line 625
    invoke-direct {v0, p1}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/os/Parcel;)V

    .line 626
    .line 627
    .line 628
    return-object v0

    .line 629
    :pswitch_13
    const-string v0, "inParcel"

    .line 630
    .line 631
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    new-instance v0, Landroidx/activity/result/IntentSenderRequest;

    .line 635
    .line 636
    const-class v1, Landroid/content/IntentSender;

    .line 637
    .line 638
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 643
    .line 644
    .line 645
    move-result-object v1

    .line 646
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 647
    .line 648
    .line 649
    check-cast v1, Landroid/content/IntentSender;

    .line 650
    .line 651
    const-class v2, Landroid/content/Intent;

    .line 652
    .line 653
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 654
    .line 655
    .line 656
    move-result-object v2

    .line 657
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 658
    .line 659
    .line 660
    move-result-object v2

    .line 661
    check-cast v2, Landroid/content/Intent;

    .line 662
    .line 663
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 664
    .line 665
    .line 666
    move-result v3

    .line 667
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 668
    .line 669
    .line 670
    move-result p1

    .line 671
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/activity/result/IntentSenderRequest;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 672
    .line 673
    .line 674
    return-object v0

    .line 675
    :pswitch_14
    return-object v4

    .line 676
    :pswitch_15
    new-instance v0, Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 677
    .line 678
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 679
    .line 680
    .line 681
    move-result-wide v1

    .line 682
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object p1

    .line 686
    invoke-direct {v0, p1, v1, v2}, Lcom/maxmpz/widget/player/data/IdAndPath;-><init>(Ljava/lang/String;J)V

    .line 687
    .line 688
    .line 689
    return-object v0

    .line 690
    :pswitch_16
    new-instance v0, Lcom/google/android/material/datepicker/DateValidatorPointForward;

    .line 691
    .line 692
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 693
    .line 694
    .line 695
    move-result-wide v1

    .line 696
    invoke-direct {v0, v1, v2}, Lcom/google/android/material/datepicker/DateValidatorPointForward;-><init>(J)V

    .line 697
    .line 698
    .line 699
    return-object v0

    .line 700
    :pswitch_17
    new-instance v0, Lcom/google/android/material/datepicker/DateValidatorPointBackward;

    .line 701
    .line 702
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 703
    .line 704
    .line 705
    move-result-wide v1

    .line 706
    invoke-direct {v0, v1, v2}, Lcom/google/android/material/datepicker/DateValidatorPointBackward;-><init>(J)V

    .line 707
    .line 708
    .line 709
    return-object v0

    .line 710
    :pswitch_18
    new-instance v0, Lmoe/shizuku/api/BinderContainer;

    .line 711
    .line 712
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 713
    .line 714
    .line 715
    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 716
    .line 717
    .line 718
    move-result-object p1

    .line 719
    iput-object p1, v0, Lmoe/shizuku/api/BinderContainer;->B:Landroid/os/IBinder;

    .line 720
    .line 721
    return-object v0

    .line 722
    :pswitch_19
    new-instance v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;

    .line 723
    .line 724
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 725
    .line 726
    .line 727
    const/16 v1, 0xff

    .line 728
    .line 729
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->X:I

    .line 730
    .line 731
    const/4 v1, -0x1

    .line 732
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->x:I

    .line 733
    .line 734
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 735
    .line 736
    .line 737
    move-result v1

    .line 738
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->B:I

    .line 739
    .line 740
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 741
    .line 742
    .line 743
    move-result v1

    .line 744
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->A:I

    .line 745
    .line 746
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 747
    .line 748
    .line 749
    move-result v1

    .line 750
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->X:I

    .line 751
    .line 752
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 753
    .line 754
    .line 755
    move-result v1

    .line 756
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->x:I

    .line 757
    .line 758
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->y:I

    .line 763
    .line 764
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 765
    .line 766
    .line 767
    move-result-object v1

    .line 768
    iput-object v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->K:Ljava/lang/String;

    .line 769
    .line 770
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->H:I

    .line 775
    .line 776
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 777
    .line 778
    .line 779
    move-result v1

    .line 780
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->Р:I

    .line 781
    .line 782
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 783
    .line 784
    .line 785
    move-result v1

    .line 786
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->р:I

    .line 787
    .line 788
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 789
    .line 790
    .line 791
    move-result v1

    .line 792
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->p:I

    .line 793
    .line 794
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 795
    .line 796
    .line 797
    move-result v1

    .line 798
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->О:I

    .line 799
    .line 800
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 801
    .line 802
    .line 803
    move-result v1

    .line 804
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->O:I

    .line 805
    .line 806
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->о:I

    .line 811
    .line 812
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 813
    .line 814
    .line 815
    move-result v1

    .line 816
    iput v1, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->o:I

    .line 817
    .line 818
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 819
    .line 820
    .line 821
    move-result p1

    .line 822
    if-eqz p1, :cond_18

    .line 823
    .line 824
    const/4 v2, 0x1

    .line 825
    :cond_18
    iput-boolean v2, v0, Lcom/google/android/material/badge/BadgeDrawable$SavedState;->P:Z

    .line 826
    .line 827
    return-object v0

    .line 828
    :pswitch_1a
    new-instance v0, Landroidx/activity/result/ActivityResult;

    .line 829
    .line 830
    invoke-direct {v0, p1}, Landroidx/activity/result/ActivityResult;-><init>(Landroid/os/Parcel;)V

    .line 831
    .line 832
    .line 833
    return-object v0

    .line 834
    :pswitch_1b
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 835
    .line 836
    .line 837
    move-result v0

    .line 838
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    const v2, -0xc2a5d3a

    .line 843
    .line 844
    .line 845
    if-ne v1, v2, :cond_1b

    .line 846
    .line 847
    invoke-static {p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 848
    .line 849
    .line 850
    move-result v0

    .line 851
    :goto_d
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 852
    .line 853
    .line 854
    move-result v1

    .line 855
    if-ge v1, v0, :cond_1a

    .line 856
    .line 857
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 858
    .line 859
    .line 860
    move-result v1

    .line 861
    int-to-char v2, v1

    .line 862
    if-eq v2, v3, :cond_19

    .line 863
    .line 864
    invoke-static {v1, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 865
    .line 866
    .line 867
    goto :goto_d

    .line 868
    :cond_19
    sget-object v2, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 869
    .line 870
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 871
    .line 872
    .line 873
    move-result-object v1

    .line 874
    move-object v4, v1

    .line 875
    check-cast v4, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 876
    .line 877
    goto :goto_d

    .line 878
    :cond_1a
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 879
    .line 880
    .line 881
    new-instance p1, Lcom/google/android/gms/common/api/ApiMetadata;

    .line 882
    .line 883
    invoke-direct {p1, v4}, Lcom/google/android/gms/common/api/ApiMetadata;-><init>(Lcom/google/android/gms/common/api/ComplianceOptions;)V

    .line 884
    .line 885
    .line 886
    goto :goto_e

    .line 887
    :cond_1b
    add-int/lit8 v0, v0, -0x4

    .line 888
    .line 889
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 890
    .line 891
    .line 892
    sget-object p1, Lcom/google/android/gms/common/api/ApiMetadata;->X:Lcom/google/android/gms/common/api/ApiMetadata;

    .line 893
    .line 894
    :goto_e
    return-object p1

    .line 895
    :pswitch_1c
    const-class v0, Lׅ/f52;

    .line 896
    .line 897
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 898
    .line 899
    .line 900
    move-result-object v1

    .line 901
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 902
    .line 903
    .line 904
    move-result-object v1

    .line 905
    move-object v6, v1

    .line 906
    check-cast v6, Landroid/net/Uri;

    .line 907
    .line 908
    invoke-virtual {p1}, Landroid/os/Parcel;->createLongArray()[J

    .line 909
    .line 910
    .line 911
    move-result-object v7

    .line 912
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 913
    .line 914
    .line 915
    move-result-object v1

    .line 916
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    move-object v8, v1

    .line 921
    check-cast v8, Landroid/content/ContentValues;

    .line 922
    .line 923
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 928
    .line 929
    .line 930
    move-result-object p1

    .line 931
    move-object v9, p1

    .line 932
    check-cast v9, Landroid/os/Bundle;

    .line 933
    .line 934
    if-eqz v6, :cond_1c

    .line 935
    .line 936
    if-eqz v7, :cond_1c

    .line 937
    .line 938
    new-instance v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 939
    .line 940
    const/16 v10, 0x10

    .line 941
    .line 942
    invoke-direct/range {v5 .. v10}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 943
    .line 944
    .line 945
    move-object v4, v5

    .line 946
    :cond_1c
    return-object v4

    .line 947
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
    iget v0, p0, Lׅ/f52;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/common/moduleinstall/ModuleAvailabilityResponse;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/common/internal/ClientIdentity;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/common/data/BitmapTeleporter;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/material/datepicker/SingleDateSelector;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lrikka/shizuku/ShizukuRemoteProcess;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Landroid/support/v4/os/ResultReceiver;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Landroid/support/v4/media/RatingCompat;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/material/datepicker/RangeDateSelector;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Landroid/support/v4/media/session/ParcelableVolumeInfo;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/material/internal/ParcelableSparseIntArray;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/material/internal/ParcelableSparseBooleanArray;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Landroidx/versionedparcelable/ParcelImpl;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Landroid/support/v4/media/MediaMetadataCompat;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Landroid/support/v4/media/MediaDescriptionCompat;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [Landroidx/activity/result/IntentSenderRequest;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [Lcom/maxmpz/utils/IdsAndPosesMap;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [Lcom/google/android/material/datepicker/DateValidatorPointForward;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [Lcom/google/android/material/datepicker/DateValidatorPointBackward;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lmoe/shizuku/api/BinderContainer;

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
    new-array p1, p1, [Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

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
