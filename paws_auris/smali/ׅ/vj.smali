.class public final Lׅ/vj;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final K:Ljava/lang/Object;

.field public static final К:Lׅ/sn0;

.field public static volatile Н:Lׅ/vj;


# instance fields
.field public final A:Lׅ/pe2;

.field public final B:Lׅ/sf2;

.field public final X:Lׅ/we2;

.field public final x:Lׅ/mh2;

.field public final y:Lׅ/mi2;

.field public final А:Lׅ/np1;

.field public final В:Landroid/content/Context;

.field public final Х:Lׅ/xd2;

.field public final у:Lׅ/kf2;

.field public final х:Lcom/google/android/gms/cast/framework/CastOptions;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "CastContext"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/vj;->К:Lׅ/sn0;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/vj;->K:Ljava/lang/Object;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Ljava/util/List;Lׅ/di2;Lׅ/xd2;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/vj;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/vj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/vj;->Х:Lׅ/xd2;

    .line 9
    .line 10
    new-instance v0, Lׅ/mh2;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lׅ/mh2;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/vj;->x:Lׅ/mh2;

    .line 16
    .line 17
    iget-object v0, p4, Lׅ/di2;->y:Lׅ/mi2;

    .line 18
    .line 19
    iput-object v0, p0, Lׅ/vj;->y:Lׅ/mi2;

    .line 20
    .line 21
    iget-object v0, p2, Lcom/google/android/gms/cast/framework/CastOptions;->B:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    new-instance v0, Lׅ/kf2;

    .line 31
    .line 32
    invoke-direct {v0, p1, p2, p4}, Lׅ/kf2;-><init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/di2;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lׅ/vj;->у:Lׅ/kf2;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-object v1, p0, Lׅ/vj;->у:Lׅ/kf2;

    .line 39
    .line 40
    :goto_0
    new-instance v0, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lׅ/vj;->у:Lׅ/kf2;

    .line 46
    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    iget-object v3, v2, Lׅ/kf2;->B:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v2, v2, Lׅ/kf2;->А:Lׅ/fi2;

    .line 52
    .line 53
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    :cond_1
    const/4 v2, 0x1

    .line 57
    if-eqz p3, :cond_2

    .line 58
    .line 59
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_2

    .line 68
    .line 69
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Lׅ/kf2;

    .line 74
    .line 75
    const-string v4, "Additional SessionProvider must not be null."

    .line 76
    .line 77
    invoke-static {v3, v4}, Lׅ/uh;->H(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v4, v3, Lׅ/kf2;->B:Ljava/lang/String;

    .line 81
    .line 82
    const-string v5, "Category for SessionProvider must not be null or empty string."

    .line 83
    .line 84
    invoke-static {v4, v5}, Lׅ/uh;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    xor-int/2addr v5, v2

    .line 92
    new-instance v6, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v7, "SessionProvider for category "

    .line 95
    .line 96
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v7, " already added"

    .line 103
    .line 104
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-static {v6, v5}, Lׅ/uh;->X(Ljava/lang/String;Z)V

    .line 112
    .line 113
    .line 114
    iget-object v3, v3, Lׅ/kf2;->А:Lׅ/fi2;

    .line 115
    .line 116
    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_2
    new-instance p3, Lcom/google/android/gms/cast/framework/zzl;

    .line 121
    .line 122
    invoke-direct {p3, v2}, Lcom/google/android/gms/cast/framework/zzl;-><init>(I)V

    .line 123
    .line 124
    .line 125
    iput-object p3, p2, Lcom/google/android/gms/cast/framework/CastOptions;->C:Lcom/google/android/gms/cast/framework/zzl;

    .line 126
    .line 127
    :try_start_0
    invoke-static {p1, p2, p4, v0}, Lׅ/ye2;->В(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/di2;Ljava/util/HashMap;)Lׅ/sf2;

    .line 128
    .line 129
    .line 130
    move-result-object p3
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_3

    .line 131
    iput-object p3, p0, Lׅ/vj;->B:Lׅ/sf2;

    .line 132
    .line 133
    :try_start_1
    move-object p4, p3

    .line 134
    check-cast p4, Lׅ/hf2;

    .line 135
    .line 136
    const-string v0, "com.google.android.gms.cast.framework.IDiscoveryManager"

    .line 137
    .line 138
    invoke-virtual {p4}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    const/4 v4, 0x6

    .line 143
    invoke-virtual {p4, v4, v3}, Lׅ/vc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 144
    .line 145
    .line 146
    move-result-object p4

    .line 147
    invoke-virtual {p4}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    if-nez v3, :cond_3

    .line 152
    .line 153
    move-object v4, v1

    .line 154
    goto :goto_2

    .line 155
    :cond_3
    invoke-interface {v3, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    instance-of v5, v4, Lׅ/jg2;

    .line 160
    .line 161
    if-eqz v5, :cond_4

    .line 162
    .line 163
    check-cast v4, Lׅ/jg2;

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_4
    new-instance v4, Lׅ/jg2;

    .line 167
    .line 168
    invoke-direct {v4, v3, v0, v2}, Lׅ/vc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    :goto_2
    invoke-virtual {p4}, Landroid/os/Parcel;->recycle()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    .line 172
    .line 173
    .line 174
    new-instance p4, Lׅ/pe2;

    .line 175
    .line 176
    invoke-direct {p4, v4}, Lׅ/pe2;-><init>(Lׅ/jg2;)V

    .line 177
    .line 178
    .line 179
    iput-object p4, p0, Lׅ/vj;->A:Lׅ/pe2;

    .line 180
    .line 181
    :try_start_2
    move-object p4, p3

    .line 182
    check-cast p4, Lׅ/hf2;

    .line 183
    .line 184
    const-string v0, "com.google.android.gms.cast.framework.ISessionManager"

    .line 185
    .line 186
    invoke-virtual {p4}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    const/4 v4, 0x5

    .line 191
    invoke-virtual {p4, v4, v3}, Lׅ/vc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 192
    .line 193
    .line 194
    move-result-object p4

    .line 195
    invoke-virtual {p4}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    if-nez v3, :cond_5

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_5
    invoke-interface {v3, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    instance-of v4, v1, Lׅ/hh2;

    .line 207
    .line 208
    if-eqz v4, :cond_6

    .line 209
    .line 210
    check-cast v1, Lׅ/hh2;

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_6
    new-instance v1, Lׅ/hh2;

    .line 214
    .line 215
    invoke-direct {v1, v3, v0, v2}, Lׅ/vc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 216
    .line 217
    .line 218
    :goto_3
    invoke-virtual {p4}, Landroid/os/Parcel;->recycle()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 219
    .line 220
    .line 221
    new-instance p4, Lׅ/np1;

    .line 222
    .line 223
    invoke-direct {p4, v1, p1}, Lׅ/np1;-><init>(Lׅ/hh2;Landroid/content/Context;)V

    .line 224
    .line 225
    .line 226
    iput-object p4, p0, Lׅ/vj;->А:Lׅ/np1;

    .line 227
    .line 228
    const-string v0, "PrecacheManager"

    .line 229
    .line 230
    const-string v1, "The log tag cannot be null or empty."

    .line 231
    .line 232
    invoke-static {v0, v1}, Lׅ/uh;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, Lׅ/vj;->y:Lׅ/mi2;

    .line 236
    .line 237
    if-eqz v0, :cond_7

    .line 238
    .line 239
    iput-object p4, v0, Lׅ/mi2;->Х:Lׅ/np1;

    .line 240
    .line 241
    iget-object p4, v0, Lׅ/mi2;->А:Lׅ/fd;

    .line 242
    .line 243
    invoke-static {p4}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    new-instance v1, Lׅ/ji2;

    .line 247
    .line 248
    invoke-direct {v1, v0, v2}, Lׅ/ji2;-><init>(Lׅ/mi2;I)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p4, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 252
    .line 253
    .line 254
    :cond_7
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 255
    .line 256
    const/4 v0, 0x3

    .line 257
    const/16 v1, 0x17

    .line 258
    .line 259
    if-lt p4, v1, :cond_a

    .line 260
    .line 261
    new-instance p4, Lׅ/gl2;

    .line 262
    .line 263
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    instance-of v3, v1, Lׅ/bv2;

    .line 268
    .line 269
    if-eqz v3, :cond_8

    .line 270
    .line 271
    check-cast v1, Lׅ/bv2;

    .line 272
    .line 273
    goto :goto_5

    .line 274
    :cond_8
    instance-of v3, v1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 275
    .line 276
    if-eqz v3, :cond_9

    .line 277
    .line 278
    new-instance v3, Lׅ/fv2;

    .line 279
    .line 280
    check-cast v1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 281
    .line 282
    invoke-direct {v3, v1}, Lׅ/fv2;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 283
    .line 284
    .line 285
    :goto_4
    move-object v1, v3

    .line 286
    goto :goto_5

    .line 287
    :cond_9
    new-instance v3, Lׅ/cv2;

    .line 288
    .line 289
    invoke-direct {v3, v1}, Lׅ/cv2;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 290
    .line 291
    .line 292
    goto :goto_4

    .line 293
    :goto_5
    invoke-direct {p4, p1, v1}, Lׅ/gl2;-><init>(Landroid/content/Context;Lׅ/bv2;)V

    .line 294
    .line 295
    .line 296
    goto :goto_6

    .line 297
    :cond_a
    new-instance p4, Lׅ/rc0;

    .line 298
    .line 299
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 300
    .line 301
    .line 302
    :goto_6
    const-string p1, "BaseNetUtils"

    .line 303
    .line 304
    const-string v1, "The log tag cannot be null or empty."

    .line 305
    .line 306
    invoke-static {p1, v1}, Lׅ/uh;->K(Ljava/lang/String;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-interface {p4}, Lׅ/bl2;->zza()V

    .line 310
    .line 311
    .line 312
    new-instance p1, Lׅ/we2;

    .line 313
    .line 314
    invoke-direct {p1}, Lׅ/we2;-><init>()V

    .line 315
    .line 316
    .line 317
    iput-object p1, p0, Lׅ/vj;->X:Lׅ/we2;

    .line 318
    .line 319
    :try_start_3
    check-cast p3, Lׅ/hf2;

    .line 320
    .line 321
    invoke-virtual {p3}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 322
    .line 323
    .line 324
    move-result-object p4

    .line 325
    invoke-static {p4, p1}, Lׅ/jj2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p3, v0, p4}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    .line 329
    .line 330
    .line 331
    iget-object p3, p0, Lׅ/vj;->x:Lׅ/mh2;

    .line 332
    .line 333
    iget-object p3, p3, Lׅ/mh2;->B:Lׅ/ih2;

    .line 334
    .line 335
    iget-object p1, p1, Lׅ/we2;->Х:Ljava/util/Set;

    .line 336
    .line 337
    invoke-interface {p1, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    iget-object p1, p2, Lcom/google/android/gms/cast/framework/CastOptions;->О:Ljava/util/List;

    .line 341
    .line 342
    invoke-static {p1}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 347
    .line 348
    .line 349
    move-result p1

    .line 350
    const/4 p2, 0x0

    .line 351
    if-nez p1, :cond_e

    .line 352
    .line 353
    sget-object p1, Lׅ/vj;->К:Lׅ/sn0;

    .line 354
    .line 355
    iget-object p3, p0, Lׅ/vj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 356
    .line 357
    iget-object p3, p3, Lcom/google/android/gms/cast/framework/CastOptions;->О:Ljava/util/List;

    .line 358
    .line 359
    invoke-static {p3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 360
    .line 361
    .line 362
    move-result-object p3

    .line 363
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object p3

    .line 367
    new-array p4, p2, [Ljava/lang/Object;

    .line 368
    .line 369
    const-string v0, "Setting Route Discovery for appIds: "

    .line 370
    .line 371
    invoke-virtual {v0, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object p3

    .line 375
    iget-object v0, p1, Lׅ/sn0;->В:Ljava/lang/String;

    .line 376
    .line 377
    invoke-virtual {p1, p3, p4}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 382
    .line 383
    .line 384
    iget-object p1, p0, Lׅ/vj;->x:Lׅ/mh2;

    .line 385
    .line 386
    iget-object p3, p0, Lׅ/vj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 387
    .line 388
    iget-object p3, p3, Lcom/google/android/gms/cast/framework/CastOptions;->О:Ljava/util/List;

    .line 389
    .line 390
    invoke-static {p3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 391
    .line 392
    .line 393
    move-result-object p3

    .line 394
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    sget-object p4, Lׅ/mh2;->K:Lׅ/sn0;

    .line 398
    .line 399
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    const-string v1, "SetRouteDiscovery for "

    .line 404
    .line 405
    const-string v3, " IDs"

    .line 406
    .line 407
    invoke-static {v0, v1, v3}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    new-array v1, p2, [Ljava/lang/Object;

    .line 412
    .line 413
    invoke-virtual {p4, v0, v1}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 414
    .line 415
    .line 416
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 417
    .line 418
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 419
    .line 420
    .line 421
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 422
    .line 423
    .line 424
    move-result-object p3

    .line 425
    :goto_7
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    if-eqz v1, :cond_b

    .line 430
    .line 431
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    check-cast v1, Ljava/lang/String;

    .line 436
    .line 437
    invoke-static {v1}, Lׅ/n12;->О(Ljava/lang/String;)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    goto :goto_7

    .line 445
    :cond_b
    iget-object p3, p1, Lׅ/mh2;->X:Ljava/util/Map;

    .line 446
    .line 447
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    new-array v3, p2, [Ljava/lang/Object;

    .line 456
    .line 457
    const-string v4, "resetting routes. appIdToRouteInfo has these appId route keys: "

    .line 458
    .line 459
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-virtual {p4, v1, v3}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    monitor-enter p3

    .line 472
    :try_start_4
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    :cond_c
    :goto_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    if-eqz v4, :cond_d

    .line 481
    .line 482
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    check-cast v4, Ljava/lang/String;

    .line 487
    .line 488
    invoke-static {v4}, Lׅ/n12;->О(Ljava/lang/String;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v5

    .line 492
    invoke-interface {p3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v5

    .line 496
    check-cast v5, Lׅ/eh2;

    .line 497
    .line 498
    if-eqz v5, :cond_c

    .line 499
    .line 500
    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    goto :goto_8

    .line 504
    :catchall_0
    move-exception v0

    .line 505
    move-object p1, v0

    .line 506
    goto :goto_9

    .line 507
    :cond_d
    invoke-interface {p3}, Ljava/util/Map;->clear()V

    .line 508
    .line 509
    .line 510
    invoke-interface {p3, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 511
    .line 512
    .line 513
    monitor-exit p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 514
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 515
    .line 516
    .line 517
    move-result-object p3

    .line 518
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object p3

    .line 522
    new-array v1, p2, [Ljava/lang/Object;

    .line 523
    .line 524
    const-string v3, "Routes reset. appIdToRouteInfo has these appId route keys: "

    .line 525
    .line 526
    invoke-virtual {v3, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object p3

    .line 530
    invoke-virtual {p4, p3, v1}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    iget-object p4, p1, Lׅ/mh2;->x:Ljava/util/LinkedHashSet;

    .line 534
    .line 535
    monitor-enter p4

    .line 536
    :try_start_5
    invoke-virtual {p4}, Ljava/util/AbstractCollection;->clear()V

    .line 537
    .line 538
    .line 539
    invoke-virtual {p4, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 540
    .line 541
    .line 542
    monitor-exit p4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 543
    invoke-virtual {p1}, Lׅ/mh2;->H()V

    .line 544
    .line 545
    .line 546
    goto :goto_a

    .line 547
    :catchall_1
    move-exception v0

    .line 548
    move-object p1, v0

    .line 549
    :try_start_6
    monitor-exit p4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 550
    throw p1

    .line 551
    :goto_9
    :try_start_7
    monitor-exit p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 552
    throw p1

    .line 553
    :cond_e
    :goto_a
    const-string v3, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"

    .line 554
    .line 555
    const-string v4, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"

    .line 556
    .line 557
    const-string v5, "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE"

    .line 558
    .line 559
    const-string v6, "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"

    .line 560
    .line 561
    const-string v7, "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"

    .line 562
    .line 563
    const-string v8, "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED"

    .line 564
    .line 565
    const-string v9, "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"

    .line 566
    .line 567
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object p1

    .line 571
    invoke-virtual {p5, p1}, Lׅ/xd2;->A([Ljava/lang/String;)Lׅ/kx0;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    new-instance p3, Lׅ/an2;

    .line 576
    .line 577
    invoke-direct {p3, p0, p2}, Lׅ/an2;-><init>(Lׅ/vj;I)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {p1, p3}, Lׅ/kx0;->B(Lׅ/f01;)V

    .line 581
    .line 582
    .line 583
    const-string p1, "com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"

    .line 584
    .line 585
    filled-new-array {p1}, [Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object p1

    .line 589
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 590
    .line 591
    .line 592
    move-result-object p3

    .line 593
    new-instance p4, Lׅ/ll2;

    .line 594
    .line 595
    const/4 v0, 0x2

    .line 596
    invoke-direct {p4, p5, p1, v0}, Lׅ/ll2;-><init>(Lׅ/xd2;[Ljava/lang/String;I)V

    .line 597
    .line 598
    .line 599
    iput-object p4, p3, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 600
    .line 601
    new-array p1, v2, [Lcom/google/android/gms/common/Feature;

    .line 602
    .line 603
    sget-object p4, Lׅ/ch2;->A:Lcom/google/android/gms/common/Feature;

    .line 604
    .line 605
    aput-object p4, p1, p2

    .line 606
    .line 607
    iput-object p1, p3, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 608
    .line 609
    iput-boolean p2, p3, Lׅ/wz1;->B:Z

    .line 610
    .line 611
    const/16 p1, 0x20eb

    .line 612
    .line 613
    iput p1, p3, Lׅ/wz1;->А:I

    .line 614
    .line 615
    invoke-virtual {p3}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 616
    .line 617
    .line 618
    move-result-object p1

    .line 619
    invoke-virtual {p5, p2, p1}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 620
    .line 621
    .line 622
    move-result-object p1

    .line 623
    new-instance p2, Lׅ/an2;

    .line 624
    .line 625
    invoke-direct {p2, p0, v2}, Lׅ/an2;-><init>(Lׅ/vj;I)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {p1, p2}, Lׅ/kx0;->B(Lׅ/f01;)V

    .line 629
    .line 630
    .line 631
    return-void

    .line 632
    :catch_0
    move-exception v0

    .line 633
    move-object p1, v0

    .line 634
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 635
    .line 636
    const-string p3, "Failed to call addAppVisibilityListener"

    .line 637
    .line 638
    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 639
    .line 640
    .line 641
    throw p2

    .line 642
    :catch_1
    move-exception v0

    .line 643
    move-object p1, v0

    .line 644
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 645
    .line 646
    const-string p3, "Failed to call getSessionManagerImpl"

    .line 647
    .line 648
    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 649
    .line 650
    .line 651
    throw p2

    .line 652
    :catch_2
    move-exception v0

    .line 653
    move-object p1, v0

    .line 654
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 655
    .line 656
    const-string p3, "Failed to call getDiscoveryManagerImpl"

    .line 657
    .line 658
    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 659
    .line 660
    .line 661
    throw p2

    .line 662
    :catch_3
    move-exception v0

    .line 663
    move-object p1, v0

    .line 664
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 665
    .line 666
    const-string p3, "Failed to call newCastContextImpl"

    .line 667
    .line 668
    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 669
    .line 670
    .line 671
    throw p2
.end method

.method public static B(Landroid/content/Context;)Lׅ/vj;
    .locals 8

    .line 1
    invoke-static {}, Lׅ/uh;->у()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/vj;->Н:Lׅ/vj;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    sget-object v1, Lׅ/vj;->K:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1

    .line 11
    :try_start_0
    sget-object v0, Lׅ/vj;->Н:Lׅ/vj;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Lׅ/vj;->А(Landroid/content/Context;)Lcom/auris/audioplayer/cast/CastOptionsProvider;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0, v3}, Lcom/auris/audioplayer/cast/CastOptionsProvider;->getCastOptions(Landroid/content/Context;)Lcom/google/android/gms/cast/framework/CastOptions;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    new-instance v7, Lׅ/xd2;

    .line 28
    .line 29
    sget-object v0, Lׅ/xd2;->K:Lׅ/i7;

    .line 30
    .line 31
    sget-object v2, Lׅ/x5;->х:Lׅ/w5;

    .line 32
    .line 33
    sget-object v5, Lׅ/ea0;->А:Lׅ/ea0;

    .line 34
    .line 35
    invoke-direct {v7, v3, v0, v2, v5}, Lׅ/fa0;-><init>(Landroid/content/Context;Lׅ/i7;Lׅ/x5;Lׅ/ea0;)V

    .line 36
    .line 37
    .line 38
    new-instance v6, Lׅ/di2;

    .line 39
    .line 40
    invoke-static {v3}, Lׅ/os0;->A(Landroid/content/Context;)Lׅ/os0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {v6, v3, v0, v4, v7}, Lׅ/di2;-><init>(Landroid/content/Context;Lׅ/os0;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/xd2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    :try_start_1
    new-instance v2, Lׅ/vj;

    .line 48
    .line 49
    invoke-virtual {p0, v3}, Lcom/auris/audioplayer/cast/CastOptionsProvider;->getAdditionalSessionProviders(Landroid/content/Context;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-direct/range {v2 .. v7}, Lׅ/vj;-><init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Ljava/util/List;Lׅ/di2;Lׅ/xd2;)V

    .line 54
    .line 55
    .line 56
    sput-object v2, Lׅ/vj;->Н:Lׅ/vj;
    :try_end_1
    .catch Lׅ/sv0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    move-object p0, v0

    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception v0

    .line 63
    move-object p0, v0

    .line 64
    :try_start_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 65
    .line 66
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_0
    :goto_0
    monitor-exit v1

    .line 71
    goto :goto_2

    .line 72
    :goto_1
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    throw p0

    .line 74
    :cond_1
    :goto_2
    sget-object p0, Lׅ/vj;->Н:Lׅ/vj;

    .line 75
    .line 76
    return-object p0
.end method

.method public static А(Landroid/content/Context;)Lcom/auris/audioplayer/cast/CastOptionsProvider;
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p0}, Lׅ/pb2;->В(Landroid/content/Context;)Lׅ/ds;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_6

    .line 9
    :try_start_1
    iget-object v0, v0, Lׅ/ds;->B:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/16 v1, 0x80

    .line 16
    .line 17
    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0

    .line 21
    :try_start_2
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    sget-object v0, Lׅ/vj;->К:Lׅ/sn0;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    new-array v1, v1, [Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lׅ/sn0;->А([Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    const-string v0, "com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-class v0, Lcom/auris/audioplayer/cast/CastOptionsProvider;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/auris/audioplayer/cast/CastOptionsProvider;

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string v0, "The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME."

    .line 66
    .line 67
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0
    :try_end_2
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/InstantiationException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_6

    .line 71
    :catch_0
    move-exception p0

    .line 72
    goto :goto_0

    .line 73
    :catch_1
    move-exception p0

    .line 74
    goto :goto_0

    .line 75
    :catch_2
    move-exception p0

    .line 76
    goto :goto_0

    .line 77
    :catch_3
    move-exception p0

    .line 78
    goto :goto_0

    .line 79
    :catch_4
    move-exception p0

    .line 80
    goto :goto_0

    .line 81
    :catch_5
    move-exception p0

    .line 82
    goto :goto_0

    .line 83
    :catch_6
    move-exception p0

    .line 84
    :goto_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    const-string v1, "Failed to initialize CastContext."

    .line 87
    .line 88
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    throw v0
.end method


# virtual methods
.method public final В()Lׅ/hs0;
    .locals 6

    .line 1
    invoke-static {}, Lׅ/uh;->у()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    :try_start_0
    iget-object v1, p0, Lׅ/vj;->B:Lׅ/sf2;

    .line 6
    .line 7
    check-cast v1, Lׅ/hf2;

    .line 8
    .line 9
    invoke-virtual {v1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v0, v2}, Lׅ/vc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 18
    .line 19
    invoke-static {v1, v2}, Lׅ/jj2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 26
    .line 27
    .line 28
    invoke-static {v2}, Lׅ/hs0;->B(Landroid/os/Bundle;)Lׅ/hs0;

    .line 29
    .line 30
    .line 31
    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    return-object v0

    .line 33
    :catch_0
    move-exception v1

    .line 34
    const-class v2, Lׅ/sf2;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v3, 0x2

    .line 41
    new-array v3, v3, [Ljava/lang/Object;

    .line 42
    .line 43
    const-string v4, "getMergedSelectorAsBundle"

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    aput-object v4, v3, v5

    .line 47
    .line 48
    aput-object v2, v3, v0

    .line 49
    .line 50
    const-string v0, "Unable to call %s on %s."

    .line 51
    .line 52
    sget-object v2, Lׅ/vj;->К:Lׅ/sn0;

    .line 53
    .line 54
    invoke-virtual {v2, v1, v0, v3}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    return-object v0
.end method
