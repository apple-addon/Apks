.class public final Lcom/auris/audioplayer/data/aa/AAContentProvider;
.super Landroid/content/ContentProvider;
.source "_"


# static fields
.field public static final synthetic x:I


# instance fields
.field public A:Lׅ/mg1;

.field public B:Lׅ/i;

.field public final X:Ljava/lang/ThreadLocal;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/auris/audioplayer/data/aa/AAContentProvider;->X:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/auris/audioplayer/data/aa/AAContentProvider;->X:Ljava/lang/ThreadLocal;

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, v0}, Landroid/content/ContentProvider;->attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V

    return-void
.end method

.method public static В()[B
    .locals 1

    .line 1
    const/16 v0, 0x4c

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 1
        -0x77t
        0x50t
        0x4et
        0x47t
        0xdt
        0xat
        0x1at
        0xat
        0x0t
        0x0t
        0x0t
        0xdt
        0x49t
        0x48t
        0x44t
        0x52t
        0x0t
        0x0t
        0x0t
        0x10t
        0x0t
        0x0t
        0x0t
        0x10t
        0x8t
        0x4t
        0x0t
        0x0t
        0x0t
        -0x4bt
        -0x6t
        0x37t
        -0x16t
        0x0t
        0x0t
        0x0t
        0x13t
        0x49t
        0x44t
        0x41t
        0x54t
        0x78t
        -0x26t
        0x63t
        -0x14t
        0x60t
        0x64t
        -0x40t
        0xbt
        0x18t
        0x47t
        0x15t
        -0x74t
        0x24t
        0x5t
        0x0t
        0x6dt
        0x47t
        0x8t
        -0x5ft
        -0x42t
        -0x13t
        -0x24t
        -0x2t
        0x0t
        0x0t
        0x0t
        0x0t
        0x49t
        0x45t
        0x4et
        0x44t
        -0x52t
        0x42t
        0x60t
        -0x7et
    .end array-data
.end method


# virtual methods
.method public final B(Landroid/net/Uri;[IZ)Landroid/os/ParcelFileDescriptor;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    if-eqz v0, :cond_1d

    .line 10
    .line 11
    iget-object v4, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const-string v5, "__AAProvider"

    .line 24
    .line 25
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Lׅ/i;

    .line 30
    .line 31
    iput-object v4, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 32
    .line 33
    :cond_0
    const/4 v5, 0x0

    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    const-string v0, "AAContentProvider"

    .line 37
    .line 38
    const-string v2, "not yet started"

    .line 39
    .line 40
    invoke-static {v0, v2}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object v5

    .line 44
    :cond_1
    const-string v6, "hd"

    .line 45
    .line 46
    const/4 v7, 0x1

    .line 47
    invoke-virtual {v0, v6, v7}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const/4 v9, 0x0

    .line 56
    invoke-static {v9, v8}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    if-eqz v8, :cond_1c

    .line 61
    .line 62
    const-string v10, "res"

    .line 63
    .line 64
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_7

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v7, v2}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const-string v2, "fallbackPx"

    .line 79
    .line 80
    invoke-static {v0, v2}, Lׅ/n12;->A(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const-string v2, "drawable/"

    .line 85
    .line 86
    move-object v10, v5

    .line 87
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 88
    .line 89
    .line 90
    move-result-wide v4

    .line 91
    :try_start_0
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const-class v7, Lcom/auris/app/base/BaseApplication;

    .line 96
    .line 97
    invoke-static {v6, v7}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    check-cast v6, Lcom/auris/app/base/BaseApplication;

    .line 102
    .line 103
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-eqz v8, :cond_2

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    const-string v8, "drawable"

    .line 119
    .line 120
    invoke-virtual {v6, v3, v8, v7}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    :goto_0
    if-nez v9, :cond_4

    .line 125
    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 130
    .line 131
    new-instance v4, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    :catchall_0
    move-exception v0

    .line 148
    goto :goto_4

    .line 149
    :cond_4
    :goto_1
    if-eqz v9, :cond_6

    .line 150
    .line 151
    :try_start_1
    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 152
    .line 153
    .line 154
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 155
    goto :goto_2

    .line 156
    :catchall_1
    if-eqz v0, :cond_5

    .line 157
    .line 158
    move-object v2, v10

    .line 159
    goto :goto_3

    .line 160
    :cond_5
    :try_start_2
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 161
    .line 162
    new-instance v4, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v0

    .line 178
    :cond_6
    move-object v0, v10

    .line 179
    :goto_2
    move-object v2, v0

    .line 180
    :goto_3
    new-instance v0, Lׅ/X;

    .line 181
    .line 182
    invoke-direct/range {v0 .. v5}, Lׅ/X;-><init>(Lcom/auris/audioplayer/data/aa/AAContentProvider;Ljava/io/InputStream;Ljava/lang/String;J)V

    .line 183
    .line 184
    .line 185
    invoke-static {v3, v0}, Lׅ/s;->c(Ljava/lang/Object;Lׅ/r;)Landroid/os/ParcelFileDescriptor;

    .line 186
    .line 187
    .line 188
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 189
    return-object v0

    .line 190
    :goto_4
    const-string v2, "AAContentProvider"

    .line 191
    .line 192
    const-string v4, ""

    .line 193
    .line 194
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 195
    .line 196
    .line 197
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 198
    .line 199
    invoke-direct {v0, v3}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v0

    .line 203
    :cond_7
    move-object v10, v5

    .line 204
    invoke-static {v7, v0}, Lׅ/n12;->К(ILandroid/net/Uri;)J

    .line 205
    .line 206
    .line 207
    move-result-wide v11

    .line 208
    const-wide/16 v13, 0x0

    .line 209
    .line 210
    cmp-long v5, v11, v13

    .line 211
    .line 212
    if-eqz v5, :cond_1b

    .line 213
    .line 214
    iget-object v5, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->X:Ljava/lang/ThreadLocal;

    .line 215
    .line 216
    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    check-cast v13, Lׅ/y;

    .line 221
    .line 222
    if-nez v13, :cond_b

    .line 223
    .line 224
    iget-object v13, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 225
    .line 226
    if-nez v13, :cond_8

    .line 227
    .line 228
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    invoke-virtual {v13}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    const-string v14, "__AAProvider"

    .line 237
    .line 238
    invoke-virtual {v13, v14}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v13

    .line 242
    check-cast v13, Lׅ/i;

    .line 243
    .line 244
    iput-object v13, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 245
    .line 246
    :cond_8
    if-nez v13, :cond_9

    .line 247
    .line 248
    :goto_5
    move-object v7, v10

    .line 249
    goto :goto_6

    .line 250
    :cond_9
    iget-object v14, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->A:Lׅ/mg1;

    .line 251
    .line 252
    if-nez v14, :cond_a

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_a
    check-cast v13, Lׅ/c6;

    .line 256
    .line 257
    new-instance v14, Lׅ/wg;

    .line 258
    .line 259
    iget-object v15, v13, Lׅ/i;->K:Lׅ/wg;

    .line 260
    .line 261
    invoke-direct {v14, v15}, Lׅ/wg;-><init>(Lׅ/wg;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v13, v14, v9}, Lׅ/i;->H(Lׅ/wg;Z)V

    .line 265
    .line 266
    .line 267
    iput-object v10, v14, Lׅ/wg;->y:Lׅ/c6;

    .line 268
    .line 269
    new-instance v13, Lׅ/s;

    .line 270
    .line 271
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 272
    .line 273
    .line 274
    move-result-object v15

    .line 275
    iget-object v7, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->A:Lׅ/mg1;

    .line 276
    .line 277
    new-instance v10, Lׅ/lc0;

    .line 278
    .line 279
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-direct {v13, v15, v7, v10}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/mg1;Lׅ/n;)V

    .line 283
    .line 284
    .line 285
    new-instance v7, Lׅ/y;

    .line 286
    .line 287
    invoke-direct {v7, v13, v14}, Lׅ/y;-><init>(Lׅ/s;Lׅ/wg;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v7}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_b
    move-object v7, v13

    .line 295
    :goto_6
    if-eqz v7, :cond_1a

    .line 296
    .line 297
    iget-object v5, v1, Lcom/auris/audioplayer/data/aa/AAContentProvider;->A:Lׅ/mg1;

    .line 298
    .line 299
    if-eqz v5, :cond_19

    .line 300
    .line 301
    invoke-virtual {v5, v8}, Lׅ/mg1;->G0(Ljava/lang/String;)Lׅ/aj1;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    instance-of v8, v5, Lׅ/ci1;

    .line 306
    .line 307
    if-eqz v8, :cond_c

    .line 308
    .line 309
    check-cast v5, Lׅ/ci1;

    .line 310
    .line 311
    invoke-interface {v5}, Lׅ/ci1;->H()I

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    goto :goto_7

    .line 316
    :cond_c
    const/4 v5, 0x0

    .line 317
    :goto_7
    if-lez v5, :cond_18

    .line 318
    .line 319
    move-object v8, v4

    .line 320
    check-cast v8, Lׅ/c6;

    .line 321
    .line 322
    iget-object v10, v7, Lׅ/y;->B:Lׅ/wg;

    .line 323
    .line 324
    invoke-virtual {v8, v10, v6}, Lׅ/i;->H(Lׅ/wg;Z)V

    .line 325
    .line 326
    .line 327
    iget-object v8, v4, Lׅ/i;->y:Ljava/lang/Object;

    .line 328
    .line 329
    monitor-enter v8

    .line 330
    :try_start_3
    iget-object v4, v4, Lׅ/i;->с:[Lׅ/xn0;

    .line 331
    .line 332
    aget-object v4, v4, v5

    .line 333
    .line 334
    if-eqz v4, :cond_f

    .line 335
    .line 336
    invoke-virtual {v4, v11, v12}, Lׅ/xn0;->B(J)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    check-cast v4, Lׅ/qv0;

    .line 341
    .line 342
    if-eqz v4, :cond_f

    .line 343
    .line 344
    iget-object v10, v4, Lׅ/qv0;->A:Lׅ/bh;

    .line 345
    .line 346
    instance-of v13, v10, Lׅ/yg;

    .line 347
    .line 348
    if-eqz v13, :cond_d

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_d
    iget-object v4, v4, Lׅ/qv0;->х:Lׅ/bh;

    .line 352
    .line 353
    if-eqz v4, :cond_10

    .line 354
    .line 355
    if-nez v6, :cond_e

    .line 356
    .line 357
    if-nez v10, :cond_10

    .line 358
    .line 359
    :cond_e
    move-object v10, v4

    .line 360
    goto :goto_8

    .line 361
    :catchall_2
    move-exception v0

    .line 362
    goto/16 :goto_a

    .line 363
    .line 364
    :cond_f
    const/4 v10, 0x0

    .line 365
    :cond_10
    :goto_8
    monitor-exit v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 366
    if-eqz v10, :cond_11

    .line 367
    .line 368
    instance-of v4, v10, Lׅ/yg;

    .line 369
    .line 370
    if-nez v4, :cond_11

    .line 371
    .line 372
    iget-object v4, v10, Lׅ/bh;->B:Ljava/lang/String;

    .line 373
    .line 374
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 375
    .line 376
    .line 377
    move-result v8

    .line 378
    if-nez v8, :cond_11

    .line 379
    .line 380
    iget-object v8, v7, Lׅ/y;->В:Lׅ/s;

    .line 381
    .line 382
    invoke-virtual {v8, v4, v2, v3}, Lׅ/s;->p(Ljava/lang/String;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    if-eqz v4, :cond_11

    .line 387
    .line 388
    return-object v4

    .line 389
    :cond_11
    if-eqz v6, :cond_12

    .line 390
    .line 391
    const/16 v4, 0x69

    .line 392
    .line 393
    goto :goto_9

    .line 394
    :cond_12
    const/16 v4, 0x68

    .line 395
    .line 396
    :goto_9
    const-string v6, "dl"

    .line 397
    .line 398
    invoke-virtual {v0, v6, v9}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-nez v0, :cond_13

    .line 403
    .line 404
    or-int/lit8 v4, v4, 0x4

    .line 405
    .line 406
    :cond_13
    new-instance v0, Lׅ/q;

    .line 407
    .line 408
    const/4 v10, 0x0

    .line 409
    invoke-direct {v0, v10}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    iput v4, v0, Lׅ/q;->В:I

    .line 413
    .line 414
    iput-wide v11, v0, Lׅ/q;->B:J

    .line 415
    .line 416
    iput v5, v0, Lׅ/q;->А:I

    .line 417
    .line 418
    iget-object v8, v7, Lׅ/y;->В:Lׅ/s;

    .line 419
    .line 420
    iget-object v13, v7, Lׅ/y;->B:Lׅ/wg;

    .line 421
    .line 422
    move v9, v5

    .line 423
    move-wide v10, v11

    .line 424
    move-object v12, v0

    .line 425
    invoke-virtual/range {v8 .. v13}, Lׅ/s;->f(IJLׅ/q;Lׅ/wg;)I

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-eqz v0, :cond_17

    .line 430
    .line 431
    const/4 v4, 0x1

    .line 432
    if-eq v0, v4, :cond_16

    .line 433
    .line 434
    const/4 v4, 0x2

    .line 435
    if-eq v0, v4, :cond_17

    .line 436
    .line 437
    const/4 v4, 0x3

    .line 438
    if-eq v0, v4, :cond_17

    .line 439
    .line 440
    const/4 v4, 0x4

    .line 441
    if-ne v0, v4, :cond_15

    .line 442
    .line 443
    iget-object v0, v12, Lׅ/q;->о:Ljava/lang/String;

    .line 444
    .line 445
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    if-nez v4, :cond_14

    .line 450
    .line 451
    iget-object v4, v7, Lׅ/y;->В:Lׅ/s;

    .line 452
    .line 453
    invoke-virtual {v4, v0, v2, v3}, Lׅ/s;->p(Ljava/lang/String;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    if-eqz v0, :cond_14

    .line 458
    .line 459
    return-object v0

    .line 460
    :cond_14
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 461
    .line 462
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 463
    .line 464
    .line 465
    throw v0

    .line 466
    :cond_15
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 467
    .line 468
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 469
    .line 470
    .line 471
    throw v0

    .line 472
    :cond_16
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 473
    .line 474
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :cond_17
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 479
    .line 480
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 481
    .line 482
    .line 483
    throw v0

    .line 484
    :goto_a
    :try_start_4
    monitor-exit v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 485
    throw v0

    .line 486
    :cond_18
    move v9, v5

    .line 487
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 488
    .line 489
    new-instance v3, Ljava/lang/StringBuilder;

    .line 490
    .line 491
    const-string v4, "!aaType="

    .line 492
    .line 493
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    const-string v4, " uri="

    .line 500
    .line 501
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    throw v2

    .line 515
    :cond_19
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 516
    .line 517
    const-string v2, "not yet started"

    .line 518
    .line 519
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    throw v0

    .line 523
    :cond_1a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 524
    .line 525
    const-string v2, "not yet started"

    .line 526
    .line 527
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    throw v0

    .line 531
    :cond_1b
    new-instance v2, Ljava/io/FileNotFoundException;

    .line 532
    .line 533
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    invoke-direct {v2, v0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    throw v2

    .line 541
    :cond_1c
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 542
    .line 543
    new-instance v3, Ljava/lang/StringBuilder;

    .line 544
    .line 545
    const-string v4, "!subPath uri="

    .line 546
    .line 547
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    throw v2

    .line 561
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 562
    .line 563
    const-string v2, "!uri"

    .line 564
    .line 565
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    throw v0
.end method

.method public final delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getType(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final onCreate()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/app/Application;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    const-string v1, "RestLibrary"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/mg1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auris/audioplayer/data/aa/AAContentProvider;->A:Lׅ/mg1;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public final openFile(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;
    .locals 2

    .line 1
    const/4 p2, 0x0

    .line 2
    :try_start_0
    sget-object v0, Lׅ/b40;->w:Lׅ/xu1;

    .line 3
    .line 4
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 5
    .line 6
    xor-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v0}, Lcom/auris/audioplayer/data/aa/AAContentProvider;->B(Landroid/net/Uri;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v1, "uri="

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "AAContentProvider"

    .line 30
    .line 31
    invoke-static {v0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    return-object p2

    .line 35
    :goto_0
    throw p1
.end method

.method public final query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
