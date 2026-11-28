.class public final synthetic Lׅ/О;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/О;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ck0;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget v1, v0, Lׅ/ck0;->B:I

    .line 7
    .line 8
    add-int/lit8 v1, v1, 0x1

    .line 9
    .line 10
    iput v1, v0, Lׅ/ck0;->B:I

    .line 11
    .line 12
    iget v2, v0, Lׅ/ck0;->В:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    and-int/lit8 v3, v1, 0x3

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    if-ne v3, v4, :cond_0

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/ck0;->х:Lׅ/dk0;

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Lׅ/dk0;->Х(II)V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 26
    .line 27
    return-object v0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    monitor-exit v0

    .line 30
    throw v1
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget v0, p0, Lׅ/О;->B:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, -0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/eg1;

    .line 14
    .line 15
    new-instance v1, Lׅ/gg1;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lׅ/gg1;-><init>(Lׅ/eg1;)V

    .line 18
    .line 19
    .line 20
    return-object v1

    .line 21
    :pswitch_0
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/cg1;

    .line 24
    .line 25
    new-instance v1, Lׅ/dg1;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lׅ/dg1;-><init>(Lׅ/cg1;)V

    .line 28
    .line 29
    .line 30
    return-object v1

    .line 31
    :pswitch_1
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/yf1;

    .line 34
    .line 35
    new-instance v1, Lׅ/ag1;

    .line 36
    .line 37
    invoke-direct {v1, v0}, Lׅ/ag1;-><init>(Lׅ/yf1;)V

    .line 38
    .line 39
    .line 40
    return-object v1

    .line 41
    :pswitch_2
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/if1;

    .line 44
    .line 45
    new-instance v1, Lׅ/jf1;

    .line 46
    .line 47
    invoke-direct {v1, v0}, Lׅ/jf1;-><init>(Lׅ/if1;)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :pswitch_3
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lׅ/af1;

    .line 54
    .line 55
    new-instance v1, Lׅ/bf1;

    .line 56
    .line 57
    invoke-direct {v1, v0}, Lׅ/bf1;-><init>(Lׅ/af1;)V

    .line 58
    .line 59
    .line 60
    return-object v1

    .line 61
    :pswitch_4
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/ue1;

    .line 64
    .line 65
    new-instance v1, Lׅ/ve1;

    .line 66
    .line 67
    invoke-direct {v1, v0}, Lׅ/ve1;-><init>(Lׅ/ue1;)V

    .line 68
    .line 69
    .line 70
    return-object v1

    .line 71
    :pswitch_5
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Lׅ/se1;

    .line 74
    .line 75
    new-instance v1, Lׅ/we1;

    .line 76
    .line 77
    invoke-direct {v1, v0}, Lׅ/we1;-><init>(Lׅ/se1;)V

    .line 78
    .line 79
    .line 80
    return-object v1

    .line 81
    :pswitch_6
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Lׅ/zd1;

    .line 84
    .line 85
    iget-object v1, v0, Lׅ/zd1;->B:Ljava/lang/ClassLoader;

    .line 86
    .line 87
    iget-object v0, v0, Lׅ/zd1;->A:Lokio/FileSystem;

    .line 88
    .line 89
    const-string v6, ""

    .line 90
    .line 91
    invoke-virtual {v1, v6}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-static {v6}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    new-instance v7, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    const/4 v9, 0x0

    .line 109
    :cond_0
    :goto_0
    if-ge v9, v8, :cond_2

    .line 110
    .line 111
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    add-int/lit8 v9, v9, 0x1

    .line 116
    .line 117
    check-cast v10, Ljava/net/URL;

    .line 118
    .line 119
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v10}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    const-string v12, "file"

    .line 127
    .line 128
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v11

    .line 132
    if-nez v11, :cond_1

    .line 133
    .line 134
    move-object v11, v3

    .line 135
    goto :goto_1

    .line 136
    :cond_1
    sget-object v11, Lokio/Path;->Companion:Lokio/Path$Companion;

    .line 137
    .line 138
    new-instance v12, Ljava/io/File;

    .line 139
    .line 140
    invoke-virtual {v10}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 141
    .line 142
    .line 143
    move-result-object v10

    .line 144
    invoke-direct {v12, v10}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 145
    .line 146
    .line 147
    invoke-static {v11, v12, v5, v4, v3}, Lokio/Path$Companion;->get$default(Lokio/Path$Companion;Ljava/io/File;ZILjava/lang/Object;)Lokio/Path;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    new-instance v11, Lkotlin/Pair;

    .line 152
    .line 153
    invoke-direct {v11, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :goto_1
    if-eqz v11, :cond_0

    .line 157
    .line 158
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_2
    const-string v6, "META-INF/MANIFEST.MF"

    .line 163
    .line 164
    invoke-virtual {v1, v6}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-static {v1}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    new-instance v6, Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    const/4 v9, 0x0

    .line 182
    :cond_3
    :goto_2
    if-ge v9, v8, :cond_6

    .line 183
    .line 184
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    add-int/lit8 v9, v9, 0x1

    .line 189
    .line 190
    check-cast v10, Ljava/net/URL;

    .line 191
    .line 192
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v10}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v10

    .line 199
    const-string v11, "jar:file:"

    .line 200
    .line 201
    invoke-static {v10, v11}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    if-nez v11, :cond_4

    .line 206
    .line 207
    :goto_3
    move-object v12, v3

    .line 208
    goto :goto_4

    .line 209
    :cond_4
    const-string v11, "!"

    .line 210
    .line 211
    const/4 v12, 0x6

    .line 212
    invoke-static {v5, v10, v12, v11}, Lkotlin/text/StringsKt;->p(ILjava/lang/String;ILjava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    if-ne v11, v2, :cond_5

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_5
    sget-object v12, Lokio/Path;->Companion:Lokio/Path$Companion;

    .line 220
    .line 221
    new-instance v13, Ljava/io/File;

    .line 222
    .line 223
    const/4 v14, 0x4

    .line 224
    invoke-virtual {v10, v14, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v10

    .line 228
    invoke-static {v10}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    invoke-direct {v13, v10}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 233
    .line 234
    .line 235
    invoke-static {v12, v13, v5, v4, v3}, Lokio/Path$Companion;->get$default(Lokio/Path$Companion;Ljava/io/File;ZILjava/lang/Object;)Lokio/Path;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    new-instance v11, Lׅ/y9;

    .line 240
    .line 241
    const/16 v12, 0x14

    .line 242
    .line 243
    invoke-direct {v11, v12}, Lׅ/y9;-><init>(I)V

    .line 244
    .line 245
    .line 246
    invoke-static {v10, v0, v11}, Lׅ/yb2;->А(Lokio/Path;Lokio/FileSystem;Lkotlin/jvm/functions/Function1;)Lokio/ZipFileSystem;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    sget-object v11, Lׅ/zd1;->x:Lokio/Path;

    .line 251
    .line 252
    new-instance v12, Lkotlin/Pair;

    .line 253
    .line 254
    invoke-direct {v12, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    :goto_4
    if-eqz v12, :cond_3

    .line 258
    .line 259
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    goto :goto_2

    .line 263
    :cond_6
    invoke-static {v7, v6}, Lkotlin/collections/CollectionsKt;->o(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    return-object v0

    .line 268
    :pswitch_7
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v0, Lׅ/wb1;

    .line 271
    .line 272
    invoke-virtual {v0}, Lׅ/wb1;->cancel()V

    .line 273
    .line 274
    .line 275
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 276
    .line 277
    return-object v0

    .line 278
    :pswitch_8
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 281
    .line 282
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v0, Ljava/io/Closeable;

    .line 285
    .line 286
    invoke-static {v0}, Lׅ/fc2;->B(Ljava/io/Closeable;)V

    .line 287
    .line 288
    .line 289
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 290
    .line 291
    return-object v0

    .line 292
    :pswitch_9
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 293
    .line 294
    check-cast v0, Lׅ/v92;

    .line 295
    .line 296
    invoke-static {v0}, Lׅ/fc2;->B(Ljava/io/Closeable;)V

    .line 297
    .line 298
    .line 299
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 300
    .line 301
    return-object v0

    .line 302
    :pswitch_a
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v0, Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 305
    .line 306
    invoke-virtual {v0}, Lcom/auris/audioplayer/player/PlayerServiceCore;->К()I

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-ne v0, v4, :cond_7

    .line 311
    .line 312
    goto :goto_5

    .line 313
    :cond_7
    const/4 v4, 0x0

    .line 314
    :goto_5
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    return-object v0

    .line 319
    :pswitch_b
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v0, Lׅ/c21;

    .line 322
    .line 323
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 324
    .line 325
    const/16 v2, 0x17

    .line 326
    .line 327
    if-ge v1, v2, :cond_8

    .line 328
    .line 329
    iget-object v0, v0, Lׅ/c21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 330
    .line 331
    const-string v1, "usb"

    .line 332
    .line 333
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    move-object v3, v0

    .line 338
    check-cast v3, Landroid/hardware/usb/UsbManager;

    .line 339
    .line 340
    :cond_8
    return-object v3

    .line 341
    :pswitch_c
    invoke-direct {p0}, Lׅ/О;->В()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    return-object v0

    .line 346
    :pswitch_d
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast v0, Lׅ/si0;

    .line 349
    .line 350
    invoke-static {v0}, Lׅ/si0;->у(Lׅ/si0;)[I

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    return-object v0

    .line 355
    :pswitch_e
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 356
    .line 357
    check-cast v0, Lׅ/cf0;

    .line 358
    .line 359
    iget-object v0, v0, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 360
    .line 361
    return-object v0

    .line 362
    :pswitch_f
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v0, Lׅ/md0;

    .line 365
    .line 366
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    :try_start_0
    iget-object v2, v0, Lׅ/md0;->f:Lׅ/ud0;

    .line 370
    .line 371
    invoke-virtual {v2, v1, v5, v5}, Lׅ/ud0;->Х(IIZ)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 372
    .line 373
    .line 374
    goto :goto_6

    .line 375
    :catch_0
    move-exception v1

    .line 376
    sget-object v2, Lׅ/t10;->x:Lׅ/t10;

    .line 377
    .line 378
    invoke-virtual {v0, v2, v2, v1}, Lׅ/md0;->В(Lׅ/t10;Lׅ/t10;Ljava/io/IOException;)V

    .line 379
    .line 380
    .line 381
    :goto_6
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 382
    .line 383
    return-object v0

    .line 384
    :pswitch_10
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 385
    .line 386
    check-cast v0, Ljava/util/List;

    .line 387
    .line 388
    return-object v0

    .line 389
    :pswitch_11
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 392
    .line 393
    sget-object v1, Lokhttp3/Handshake;->Companion:Lokhttp3/Handshake$Companion;

    .line 394
    .line 395
    :try_start_1
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    check-cast v0, Ljava/util/List;
    :try_end_1
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 400
    .line 401
    goto :goto_7

    .line 402
    :catch_1
    sget-object v0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 403
    .line 404
    :goto_7
    return-object v0

    .line 405
    :pswitch_12
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 406
    .line 407
    check-cast v0, Lׅ/y20;

    .line 408
    .line 409
    iget-object v0, v0, Lׅ/y20;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 410
    .line 411
    return-object v0

    .line 412
    :pswitch_13
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v0, Lׅ/s10;

    .line 415
    .line 416
    iget-object v0, v0, Lׅ/s10;->a:Ljava/lang/String;

    .line 417
    .line 418
    if-nez v0, :cond_9

    .line 419
    .line 420
    const-string v0, ""

    .line 421
    .line 422
    :cond_9
    const/16 v1, 0x2c

    .line 423
    .line 424
    invoke-static {v1, v0, v2, v4}, Lcom/auris/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    return-object v0

    .line 429
    :pswitch_14
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 430
    .line 431
    check-cast v0, Landroid/view/View;

    .line 432
    .line 433
    const/16 v1, 0x8

    .line 434
    .line 435
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 436
    .line 437
    .line 438
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 439
    .line 440
    return-object v0

    .line 441
    :pswitch_15
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 442
    .line 443
    check-cast v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 444
    .line 445
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 446
    .line 447
    iget-object v3, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->i:Lcom/auris/widget/base/DialogBehavior;

    .line 448
    .line 449
    iget-object v6, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 450
    .line 451
    const/high16 v7, -0x80000000

    .line 452
    .line 453
    :try_start_2
    iput v7, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->n:I

    .line 454
    .line 455
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Н()Lcom/auris/widget/base/FastLayout;

    .line 456
    .line 457
    .line 458
    move-result-object v8

    .line 459
    if-nez v8, :cond_a

    .line 460
    .line 461
    goto :goto_8

    .line 462
    :cond_a
    iget v9, v8, Lcom/auris/widget/base/FastLayout;->A:I

    .line 463
    .line 464
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 465
    .line 466
    .line 467
    move-result v10

    .line 468
    if-gt v9, v10, :cond_b

    .line 469
    .line 470
    goto :goto_8

    .line 471
    :cond_b
    invoke-virtual {v8}, Landroid/view/View;->getScrollY()I

    .line 472
    .line 473
    .line 474
    move-result v8

    .line 475
    sub-int v8, v9, v8

    .line 476
    .line 477
    sub-int/2addr v8, v10

    .line 478
    div-int/2addr v9, v1

    .line 479
    if-le v8, v9, :cond_c

    .line 480
    .line 481
    goto :goto_8

    .line 482
    :cond_c
    iput v8, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->n:I

    .line 483
    .line 484
    :goto_8
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->p()Landroid/text/SpannableStringBuilder;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 489
    .line 490
    .line 491
    move-result-object v8

    .line 492
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v6, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 499
    .line 500
    .line 501
    move-result-object v1

    .line 502
    check-cast v1, Landroid/view/ViewGroup;

    .line 503
    .line 504
    if-eqz v1, :cond_d

    .line 505
    .line 506
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 507
    .line 508
    .line 509
    goto :goto_9

    .line 510
    :catchall_0
    move-exception v0

    .line 511
    goto :goto_b

    .line 512
    :cond_d
    :goto_9
    if-eqz v3, :cond_10

    .line 513
    .line 514
    iget v1, v3, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 515
    .line 516
    if-ne v1, v4, :cond_f

    .line 517
    .line 518
    iget-object v1, v3, Lcom/auris/widget/base/DialogBehavior;->p:Lׅ/wm;

    .line 519
    .line 520
    if-eqz v1, :cond_10

    .line 521
    .line 522
    iget v1, v1, Lׅ/j0;->р:I

    .line 523
    .line 524
    if-eqz v1, :cond_e

    .line 525
    .line 526
    const/4 v5, 0x1

    .line 527
    :cond_e
    if-eqz v5, :cond_10

    .line 528
    .line 529
    iget-object v1, v3, Lcom/auris/widget/base/DialogBehavior;->О:Lׅ/vm;

    .line 530
    .line 531
    if-eqz v1, :cond_10

    .line 532
    .line 533
    iget v1, v1, Lׅ/vm;->Р:I

    .line 534
    .line 535
    if-eqz v1, :cond_10

    .line 536
    .line 537
    :cond_f
    invoke-virtual {v3, v4}, Lcom/auris/widget/base/DialogBehavior;->о(Z)V

    .line 538
    .line 539
    .line 540
    goto :goto_c

    .line 541
    :cond_10
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Н()Lcom/auris/widget/base/FastLayout;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    if-eqz v1, :cond_12

    .line 546
    .line 547
    iget v3, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->n:I

    .line 548
    .line 549
    if-ne v3, v7, :cond_11

    .line 550
    .line 551
    goto :goto_a

    .line 552
    :cond_11
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Р()V

    .line 553
    .line 554
    .line 555
    goto :goto_c

    .line 556
    :cond_12
    :goto_a
    if-eqz v1, :cond_13

    .line 557
    .line 558
    invoke-virtual {v6}, Landroid/view/View;->isShown()Z

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    if-nez v1, :cond_13

    .line 563
    .line 564
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Р()V

    .line 565
    .line 566
    .line 567
    goto :goto_c

    .line 568
    :cond_13
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->P()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 569
    .line 570
    .line 571
    goto :goto_c

    .line 572
    :goto_b
    const-string v1, "DSPInfoHelper"

    .line 573
    .line 574
    const-string v3, ""

    .line 575
    .line 576
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 577
    .line 578
    .line 579
    :goto_c
    return-object v2

    .line 580
    :pswitch_16
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 581
    .line 582
    check-cast v0, Lokhttp3/Handshake;

    .line 583
    .line 584
    invoke-virtual {v0}, Lokhttp3/Handshake;->peerCertificates()Ljava/util/List;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    new-instance v1, Ljava/util/ArrayList;

    .line 589
    .line 590
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 595
    .line 596
    .line 597
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 602
    .line 603
    .line 604
    move-result v2

    .line 605
    if-eqz v2, :cond_14

    .line 606
    .line 607
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v2

    .line 611
    check-cast v2, Ljava/security/cert/Certificate;

    .line 612
    .line 613
    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 614
    .line 615
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    check-cast v2, Ljava/security/cert/X509Certificate;

    .line 619
    .line 620
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    goto :goto_d

    .line 624
    :cond_14
    return-object v1

    .line 625
    :pswitch_17
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 626
    .line 627
    check-cast v0, Lׅ/ao;

    .line 628
    .line 629
    invoke-virtual {v0}, Lׅ/ao;->reportFullyDrawn()V

    .line 630
    .line 631
    .line 632
    return-object v3

    .line 633
    :pswitch_18
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 634
    .line 635
    check-cast v0, Lׅ/kd;

    .line 636
    .line 637
    const-class v1, Lcom/auris/audioplayer/Sync;

    .line 638
    .line 639
    monitor-enter v1

    .line 640
    :try_start_3
    iget-object v0, v0, Lׅ/kd;->A:Ljava/lang/String;

    .line 641
    .line 642
    invoke-static {v0}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    invoke-static {v5, v3}, Lcom/auris/audioplayer/Sync;->В(ILjava/lang/Object;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 646
    .line 647
    .line 648
    :catchall_1
    monitor-exit v1

    .line 649
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 650
    .line 651
    return-object v0

    .line 652
    :pswitch_19
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 653
    .line 654
    check-cast v0, Lׅ/u21;

    .line 655
    .line 656
    iget-boolean v0, v0, Lׅ/u21;->n:Z

    .line 657
    .line 658
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    return-object v0

    .line 663
    :pswitch_1a
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 664
    .line 665
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 666
    .line 667
    invoke-virtual {v0}, Lcom/auris/app/base/BaseApplication;->H()[Lׅ/l3;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    return-object v0

    .line 672
    :pswitch_1b
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 673
    .line 674
    check-cast v0, Lׅ/o3;

    .line 675
    .line 676
    new-instance v1, Lj$/util/concurrent/ConcurrentHashMap;

    .line 677
    .line 678
    const/16 v2, 0x400

    .line 679
    .line 680
    const v3, 0x3f666666    # 0.9f

    .line 681
    .line 682
    .line 683
    invoke-direct {v1, v2, v3, v4}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 684
    .line 685
    .line 686
    iget-object v2, v0, Lׅ/o3;->В:[Lׅ/l3;

    .line 687
    .line 688
    array-length v3, v2

    .line 689
    :goto_e
    if-ge v5, v3, :cond_15

    .line 690
    .line 691
    aget-object v4, v2, v5

    .line 692
    .line 693
    invoke-interface {v4, v1}, Lׅ/l3;->х(Lj$/util/concurrent/ConcurrentHashMap;)V

    .line 694
    .line 695
    .line 696
    add-int/lit8 v5, v5, 0x1

    .line 697
    .line 698
    goto :goto_e

    .line 699
    :cond_15
    new-instance v2, Lׅ/n3;

    .line 700
    .line 701
    invoke-direct {v2, v0, v1}, Lׅ/n3;-><init>(Lׅ/o3;Lj$/util/concurrent/ConcurrentHashMap;)V

    .line 702
    .line 703
    .line 704
    return-object v2

    .line 705
    :pswitch_1c
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 706
    .line 707
    check-cast v0, Lׅ/С;

    .line 708
    .line 709
    iget-object v1, v0, Lׅ/sd;->B:Lׅ/h31;

    .line 710
    .line 711
    invoke-interface {v1}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 712
    .line 713
    .line 714
    move-result-object v1

    .line 715
    check-cast v1, Lcom/auris/audioplayer/list/ListWidget;

    .line 716
    .line 717
    iget-object v1, v1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 718
    .line 719
    iget-object v2, v0, Lׅ/sd;->р:Lׅ/rj0;

    .line 720
    .line 721
    move-object v3, v2

    .line 722
    check-cast v3, Lׅ/P;

    .line 723
    .line 724
    iget v3, v3, Lׅ/P;->q:I

    .line 725
    .line 726
    invoke-virtual {v1, v2, v3}, Lׅ/vj0;->y(Lׅ/rj0;I)Lׅ/x61;

    .line 727
    .line 728
    .line 729
    move-result-object v1

    .line 730
    if-eqz v1, :cond_16

    .line 731
    .line 732
    iget-object v0, v0, Lׅ/sd;->B:Lׅ/h31;

    .line 733
    .line 734
    invoke-interface {v0}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    check-cast v0, Lcom/auris/audioplayer/list/ListWidget;

    .line 739
    .line 740
    invoke-virtual {v0, v1}, Lׅ/om0;->l0(Lׅ/x61;)V

    .line 741
    .line 742
    .line 743
    :cond_16
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 744
    .line 745
    return-object v0

    .line 746
    nop

    .line 747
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
