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
    check-cast v0, Lׅ/lj0;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget v1, v0, Lׅ/lj0;->B:I

    .line 7
    .line 8
    add-int/lit8 v1, v1, 0x1

    .line 9
    .line 10
    iput v1, v0, Lׅ/lj0;->B:I

    .line 11
    .line 12
    iget v2, v0, Lׅ/lj0;->В:I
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
    iget-object v0, v0, Lׅ/lj0;->х:Lׅ/mj0;

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Lׅ/mj0;->Х(II)V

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
    const/4 v2, 0x4

    .line 5
    const/4 v3, -0x1

    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/ne1;

    .line 15
    .line 16
    new-instance v1, Lׅ/pe1;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Lׅ/pe1;-><init>(Lׅ/ne1;)V

    .line 19
    .line 20
    .line 21
    return-object v1

    .line 22
    :pswitch_0
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/xd1;

    .line 25
    .line 26
    new-instance v1, Lׅ/yd1;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lׅ/yd1;-><init>(Lׅ/xd1;)V

    .line 29
    .line 30
    .line 31
    return-object v1

    .line 32
    :pswitch_1
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lׅ/pd1;

    .line 35
    .line 36
    new-instance v1, Lׅ/qd1;

    .line 37
    .line 38
    invoke-direct {v1, v0}, Lׅ/qd1;-><init>(Lׅ/pd1;)V

    .line 39
    .line 40
    .line 41
    return-object v1

    .line 42
    :pswitch_2
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lׅ/jd1;

    .line 45
    .line 46
    new-instance v1, Lׅ/kd1;

    .line 47
    .line 48
    invoke-direct {v1, v0}, Lׅ/kd1;-><init>(Lׅ/jd1;)V

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :pswitch_3
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Lׅ/hd1;

    .line 55
    .line 56
    new-instance v1, Lׅ/ld1;

    .line 57
    .line 58
    invoke-direct {v1, v0}, Lׅ/ld1;-><init>(Lׅ/hd1;)V

    .line 59
    .line 60
    .line 61
    return-object v1

    .line 62
    :pswitch_4
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Lׅ/oc1;

    .line 65
    .line 66
    iget-object v1, v0, Lׅ/oc1;->B:Ljava/lang/ClassLoader;

    .line 67
    .line 68
    iget-object v0, v0, Lׅ/oc1;->A:Lokio/FileSystem;

    .line 69
    .line 70
    const-string v7, ""

    .line 71
    .line 72
    invoke-virtual {v1, v7}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-static {v7}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    new-instance v8, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    const/4 v10, 0x0

    .line 90
    :cond_0
    :goto_0
    if-ge v10, v9, :cond_2

    .line 91
    .line 92
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    add-int/lit8 v10, v10, 0x1

    .line 97
    .line 98
    check-cast v11, Ljava/net/URL;

    .line 99
    .line 100
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v11}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v12

    .line 107
    const-string v13, "file"

    .line 108
    .line 109
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    if-nez v12, :cond_1

    .line 114
    .line 115
    move-object v12, v6

    .line 116
    goto :goto_1

    .line 117
    :cond_1
    sget-object v12, Lokio/Path;->Companion:Lokio/Path$Companion;

    .line 118
    .line 119
    new-instance v13, Ljava/io/File;

    .line 120
    .line 121
    invoke-virtual {v11}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    invoke-direct {v13, v11}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v12, v13, v5, v4, v6}, Lokio/Path$Companion;->get$default(Lokio/Path$Companion;Ljava/io/File;ZILjava/lang/Object;)Lokio/Path;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    new-instance v12, Lkotlin/Pair;

    .line 133
    .line 134
    invoke-direct {v12, v0, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :goto_1
    if-eqz v12, :cond_0

    .line 138
    .line 139
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_2
    const-string v7, "META-INF/MANIFEST.MF"

    .line 144
    .line 145
    invoke-virtual {v1, v7}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-static {v1}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    new-instance v7, Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    const/4 v10, 0x0

    .line 163
    :cond_3
    :goto_2
    if-ge v10, v9, :cond_6

    .line 164
    .line 165
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v11

    .line 169
    add-int/lit8 v10, v10, 0x1

    .line 170
    .line 171
    check-cast v11, Ljava/net/URL;

    .line 172
    .line 173
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v11}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    const-string v12, "jar:file:"

    .line 181
    .line 182
    invoke-static {v11, v12}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    if-nez v12, :cond_4

    .line 187
    .line 188
    :goto_3
    move-object v13, v6

    .line 189
    goto :goto_4

    .line 190
    :cond_4
    const-string v12, "!"

    .line 191
    .line 192
    const/4 v13, 0x6

    .line 193
    invoke-static {v5, v11, v13, v12}, Lkotlin/text/StringsKt;->p(ILjava/lang/String;ILjava/lang/String;)I

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    if-ne v12, v3, :cond_5

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_5
    sget-object v13, Lokio/Path;->Companion:Lokio/Path$Companion;

    .line 201
    .line 202
    new-instance v14, Ljava/io/File;

    .line 203
    .line 204
    invoke-virtual {v11, v2, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v11

    .line 208
    invoke-static {v11}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    invoke-direct {v14, v11}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 213
    .line 214
    .line 215
    invoke-static {v13, v14, v5, v4, v6}, Lokio/Path$Companion;->get$default(Lokio/Path$Companion;Ljava/io/File;ZILjava/lang/Object;)Lokio/Path;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    new-instance v12, Lׅ/x9;

    .line 220
    .line 221
    const/16 v13, 0x14

    .line 222
    .line 223
    invoke-direct {v12, v13}, Lׅ/x9;-><init>(I)V

    .line 224
    .line 225
    .line 226
    invoke-static {v11, v0, v12}, Lׅ/mb2;->А(Lokio/Path;Lokio/FileSystem;Lkotlin/jvm/functions/Function1;)Lokio/ZipFileSystem;

    .line 227
    .line 228
    .line 229
    move-result-object v11

    .line 230
    sget-object v12, Lׅ/oc1;->x:Lokio/Path;

    .line 231
    .line 232
    new-instance v13, Lkotlin/Pair;

    .line 233
    .line 234
    invoke-direct {v13, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :goto_4
    if-eqz v13, :cond_3

    .line 238
    .line 239
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_6
    invoke-static {v8, v7}, Lkotlin/collections/CollectionsKt;->o(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    return-object v0

    .line 248
    :pswitch_5
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v0, Lׅ/la1;

    .line 251
    .line 252
    invoke-virtual {v0}, Lׅ/la1;->cancel()V

    .line 253
    .line 254
    .line 255
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 256
    .line 257
    return-object v0

    .line 258
    :pswitch_6
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 261
    .line 262
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast v0, Ljava/io/Closeable;

    .line 265
    .line 266
    invoke-static {v0}, Lׅ/tb2;->B(Ljava/io/Closeable;)V

    .line 267
    .line 268
    .line 269
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 270
    .line 271
    return-object v0

    .line 272
    :pswitch_7
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v0, Lׅ/k92;

    .line 275
    .line 276
    invoke-static {v0}, Lׅ/tb2;->B(Ljava/io/Closeable;)V

    .line 277
    .line 278
    .line 279
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 280
    .line 281
    return-object v0

    .line 282
    :pswitch_8
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 285
    .line 286
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-ne v0, v4, :cond_7

    .line 291
    .line 292
    goto :goto_5

    .line 293
    :cond_7
    const/4 v4, 0x0

    .line 294
    :goto_5
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    return-object v0

    .line 299
    :pswitch_9
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v0, Lׅ/z01;

    .line 302
    .line 303
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 304
    .line 305
    const/16 v2, 0x17

    .line 306
    .line 307
    if-ge v1, v2, :cond_8

    .line 308
    .line 309
    iget-object v0, v0, Lׅ/z01;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 310
    .line 311
    const-string v1, "usb"

    .line 312
    .line 313
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    move-object v6, v0

    .line 318
    check-cast v6, Landroid/hardware/usb/UsbManager;

    .line 319
    .line 320
    :cond_8
    return-object v6

    .line 321
    :pswitch_a
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v0, Lׅ/s01;

    .line 324
    .line 325
    iget-object v0, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 326
    .line 327
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 328
    .line 329
    return-object v0

    .line 330
    :pswitch_b
    invoke-direct {p0}, Lׅ/О;->В()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    return-object v0

    .line 335
    :pswitch_c
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast v0, Lׅ/bi0;

    .line 338
    .line 339
    invoke-static {v0}, Lׅ/bi0;->у(Lׅ/bi0;)[I

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    return-object v0

    .line 344
    :pswitch_d
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 345
    .line 346
    check-cast v0, Lׅ/ne0;

    .line 347
    .line 348
    iget-object v0, v0, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 349
    .line 350
    return-object v0

    .line 351
    :pswitch_e
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast v0, Lׅ/ac0;

    .line 354
    .line 355
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    :try_start_0
    iget-object v2, v0, Lׅ/ac0;->f:Lׅ/ic0;

    .line 359
    .line 360
    invoke-virtual {v2, v1, v5, v5}, Lׅ/ic0;->Х(IIZ)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 361
    .line 362
    .line 363
    goto :goto_6

    .line 364
    :catch_0
    move-exception v1

    .line 365
    sget-object v2, Lׅ/i00;->x:Lׅ/i00;

    .line 366
    .line 367
    invoke-virtual {v0, v2, v2, v1}, Lׅ/ac0;->В(Lׅ/i00;Lׅ/i00;Ljava/io/IOException;)V

    .line 368
    .line 369
    .line 370
    :goto_6
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 371
    .line 372
    return-object v0

    .line 373
    :pswitch_f
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 374
    .line 375
    check-cast v0, Ljava/util/List;

    .line 376
    .line 377
    return-object v0

    .line 378
    :pswitch_10
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 381
    .line 382
    sget-object v1, Lokhttp3/Handshake;->Companion:Lokhttp3/Handshake$Companion;

    .line 383
    .line 384
    :try_start_1
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    check-cast v0, Ljava/util/List;
    :try_end_1
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 389
    .line 390
    goto :goto_7

    .line 391
    :catch_1
    sget-object v0, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 392
    .line 393
    :goto_7
    return-object v0

    .line 394
    :pswitch_11
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 395
    .line 396
    check-cast v0, Lׅ/m10;

    .line 397
    .line 398
    iget-object v0, v0, Lׅ/m10;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 399
    .line 400
    return-object v0

    .line 401
    :pswitch_12
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v0, Lׅ/h00;

    .line 404
    .line 405
    iget-object v0, v0, Lׅ/h00;->a:Ljava/lang/String;

    .line 406
    .line 407
    if-nez v0, :cond_9

    .line 408
    .line 409
    const-string v0, ""

    .line 410
    .line 411
    :cond_9
    const/16 v1, 0x2c

    .line 412
    .line 413
    invoke-static {v1, v0, v3, v4}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    return-object v0

    .line 418
    :pswitch_13
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 419
    .line 420
    check-cast v0, Landroid/view/View;

    .line 421
    .line 422
    const/16 v1, 0x8

    .line 423
    .line 424
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 425
    .line 426
    .line 427
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 428
    .line 429
    return-object v0

    .line 430
    :pswitch_14
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 433
    .line 434
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 435
    .line 436
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->i:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 437
    .line 438
    iget-object v7, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 439
    .line 440
    const/high16 v8, -0x80000000

    .line 441
    .line 442
    :try_start_2
    iput v8, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->n:I

    .line 443
    .line 444
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р()Lcom/maxmpz/widget/base/FastLayout;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    if-eqz v9, :cond_e

    .line 449
    .line 450
    invoke-virtual {v7}, Landroid/view/View;->isLaidOut()Z

    .line 451
    .line 452
    .line 453
    move-result v10

    .line 454
    if-eqz v10, :cond_e

    .line 455
    .line 456
    invoke-virtual {v9}, Landroid/view/View;->getScrollY()I

    .line 457
    .line 458
    .line 459
    move-result v10

    .line 460
    if-gtz v10, :cond_a

    .line 461
    .line 462
    goto :goto_8

    .line 463
    :cond_a
    instance-of v10, v9, Lcom/maxmpz/widget/base/В;

    .line 464
    .line 465
    if-eqz v10, :cond_b

    .line 466
    .line 467
    move-object v10, v9

    .line 468
    check-cast v10, Lcom/maxmpz/widget/base/В;

    .line 469
    .line 470
    iget-boolean v10, v10, Lcom/maxmpz/widget/base/В;->b0:Z

    .line 471
    .line 472
    if-eqz v10, :cond_b

    .line 473
    .line 474
    goto :goto_8

    .line 475
    :cond_b
    iget v10, v9, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 476
    .line 477
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 478
    .line 479
    .line 480
    move-result v11

    .line 481
    if-gt v10, v11, :cond_c

    .line 482
    .line 483
    goto :goto_8

    .line 484
    :cond_c
    invoke-virtual {v9}, Landroid/view/View;->getScrollY()I

    .line 485
    .line 486
    .line 487
    move-result v9

    .line 488
    sub-int v9, v10, v9

    .line 489
    .line 490
    sub-int/2addr v9, v11

    .line 491
    div-int/2addr v10, v1

    .line 492
    if-le v9, v10, :cond_d

    .line 493
    .line 494
    goto :goto_8

    .line 495
    :cond_d
    iput v9, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->n:I

    .line 496
    .line 497
    :cond_e
    :goto_8
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->О()Landroid/text/SpannableStringBuilder;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 502
    .line 503
    .line 504
    move-result-object v9

    .line 505
    invoke-virtual {v7, v9}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v7, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    check-cast v1, Landroid/view/ViewGroup;

    .line 516
    .line 517
    if-eqz v1, :cond_f

    .line 518
    .line 519
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 520
    .line 521
    .line 522
    goto :goto_9

    .line 523
    :catchall_0
    move-exception v0

    .line 524
    goto/16 :goto_c

    .line 525
    .line 526
    :cond_f
    :goto_9
    if-eqz v3, :cond_12

    .line 527
    .line 528
    iget v1, v3, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 529
    .line 530
    if-ne v1, v4, :cond_11

    .line 531
    .line 532
    iget-object v1, v3, Lcom/maxmpz/widget/base/DialogBehavior;->p:Lׅ/gm;

    .line 533
    .line 534
    if-eqz v1, :cond_12

    .line 535
    .line 536
    iget v1, v1, Lׅ/m0;->р:I

    .line 537
    .line 538
    if-eqz v1, :cond_10

    .line 539
    .line 540
    const/4 v5, 0x1

    .line 541
    :cond_10
    if-eqz v5, :cond_12

    .line 542
    .line 543
    iget-object v1, v3, Lcom/maxmpz/widget/base/DialogBehavior;->О:Lׅ/fm;

    .line 544
    .line 545
    if-eqz v1, :cond_12

    .line 546
    .line 547
    iget v1, v1, Lׅ/fm;->Р:I

    .line 548
    .line 549
    if-eqz v1, :cond_12

    .line 550
    .line 551
    :cond_11
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 552
    .line 553
    .line 554
    goto :goto_d

    .line 555
    :cond_12
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р()Lcom/maxmpz/widget/base/FastLayout;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    if-eqz v1, :cond_14

    .line 560
    .line 561
    iget v3, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->n:I

    .line 562
    .line 563
    if-ne v3, v8, :cond_13

    .line 564
    .line 565
    goto :goto_a

    .line 566
    :cond_13
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->р()V

    .line 567
    .line 568
    .line 569
    goto :goto_d

    .line 570
    :cond_14
    :goto_a
    if-eqz v1, :cond_15

    .line 571
    .line 572
    invoke-virtual {v7}, Landroid/view/View;->isShown()Z

    .line 573
    .line 574
    .line 575
    move-result v1

    .line 576
    if-nez v1, :cond_15

    .line 577
    .line 578
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->р()V

    .line 579
    .line 580
    .line 581
    goto :goto_d

    .line 582
    :cond_15
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р()Lcom/maxmpz/widget/base/FastLayout;

    .line 583
    .line 584
    .line 585
    move-result-object v0

    .line 586
    if-nez v0, :cond_16

    .line 587
    .line 588
    goto :goto_b

    .line 589
    :cond_16
    instance-of v1, v0, Lׅ/k61;

    .line 590
    .line 591
    if-eqz v1, :cond_17

    .line 592
    .line 593
    move-object v6, v0

    .line 594
    check-cast v6, Lׅ/k61;

    .line 595
    .line 596
    goto :goto_b

    .line 597
    :cond_17
    const-class v1, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 598
    .line 599
    const v3, 0x7f0d03b6

    .line 600
    .line 601
    .line 602
    invoke-static {v1, v0, v3}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    move-object v6, v0

    .line 607
    check-cast v6, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 608
    .line 609
    :goto_b
    if-eqz v6, :cond_18

    .line 610
    .line 611
    new-instance v0, Lׅ/Н;

    .line 612
    .line 613
    const/16 v1, 0x15

    .line 614
    .line 615
    invoke-direct {v0, v1, v6}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 616
    .line 617
    .line 618
    const-wide/16 v3, 0x190

    .line 619
    .line 620
    invoke-virtual {v7, v0, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 621
    .line 622
    .line 623
    goto :goto_d

    .line 624
    :goto_c
    const-string v1, "DSPInfoHelper"

    .line 625
    .line 626
    const-string v3, ""

    .line 627
    .line 628
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 629
    .line 630
    .line 631
    :cond_18
    :goto_d
    return-object v2

    .line 632
    :pswitch_15
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 633
    .line 634
    check-cast v0, Lokhttp3/Handshake;

    .line 635
    .line 636
    invoke-virtual {v0}, Lokhttp3/Handshake;->peerCertificates()Ljava/util/List;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    new-instance v1, Ljava/util/ArrayList;

    .line 641
    .line 642
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 643
    .line 644
    .line 645
    move-result v2

    .line 646
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 647
    .line 648
    .line 649
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 654
    .line 655
    .line 656
    move-result v2

    .line 657
    if-eqz v2, :cond_19

    .line 658
    .line 659
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v2

    .line 663
    check-cast v2, Ljava/security/cert/Certificate;

    .line 664
    .line 665
    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    .line 666
    .line 667
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    check-cast v2, Ljava/security/cert/X509Certificate;

    .line 671
    .line 672
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 673
    .line 674
    .line 675
    goto :goto_e

    .line 676
    :cond_19
    return-object v1

    .line 677
    :pswitch_16
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 678
    .line 679
    check-cast v0, Lׅ/jn;

    .line 680
    .line 681
    invoke-virtual {v0}, Lׅ/jn;->reportFullyDrawn()V

    .line 682
    .line 683
    .line 684
    return-object v6

    .line 685
    :pswitch_17
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 686
    .line 687
    check-cast v0, Lׅ/kd;

    .line 688
    .line 689
    sget-object v1, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 690
    .line 691
    monitor-enter v1

    .line 692
    :try_start_3
    iget-object v0, v0, Lׅ/kd;->A:Ljava/lang/String;

    .line 693
    .line 694
    invoke-static {v0}, Lׅ/ty1;->B(Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    invoke-static {v5, v6}, Lׅ/ty1;->В(ILjava/lang/Object;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 698
    .line 699
    .line 700
    :catchall_1
    monitor-exit v1

    .line 701
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 702
    .line 703
    return-object v0

    .line 704
    :pswitch_18
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 705
    .line 706
    check-cast v0, Lׅ/t11;

    .line 707
    .line 708
    iget-boolean v0, v0, Lׅ/t11;->q:Z

    .line 709
    .line 710
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 711
    .line 712
    .line 713
    move-result-object v0

    .line 714
    return-object v0

    .line 715
    :pswitch_19
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 716
    .line 717
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 718
    .line 719
    invoke-virtual {v0}, Lcom/maxmpz/app/base/BaseApplication;->P()[Lׅ/j3;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    return-object v0

    .line 724
    :pswitch_1a
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 725
    .line 726
    check-cast v0, Lׅ/m3;

    .line 727
    .line 728
    new-instance v1, Lj$/util/concurrent/ConcurrentHashMap;

    .line 729
    .line 730
    const/16 v2, 0x400

    .line 731
    .line 732
    const v3, 0x3f666666    # 0.9f

    .line 733
    .line 734
    .line 735
    invoke-direct {v1, v2, v3, v4}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 736
    .line 737
    .line 738
    iget-object v2, v0, Lׅ/m3;->В:[Lׅ/j3;

    .line 739
    .line 740
    array-length v3, v2

    .line 741
    :goto_f
    if-ge v5, v3, :cond_1a

    .line 742
    .line 743
    aget-object v4, v2, v5

    .line 744
    .line 745
    invoke-interface {v4, v1}, Lׅ/j3;->х(Lj$/util/concurrent/ConcurrentHashMap;)V

    .line 746
    .line 747
    .line 748
    add-int/lit8 v5, v5, 0x1

    .line 749
    .line 750
    goto :goto_f

    .line 751
    :cond_1a
    new-instance v2, Lׅ/l3;

    .line 752
    .line 753
    invoke-direct {v2, v0, v1}, Lׅ/l3;-><init>(Lׅ/m3;Lj$/util/concurrent/ConcurrentHashMap;)V

    .line 754
    .line 755
    .line 756
    return-object v2

    .line 757
    :pswitch_1b
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 758
    .line 759
    check-cast v0, Lׅ/w0;

    .line 760
    .line 761
    sget v1, Lׅ/w0;->Х:I

    .line 762
    .line 763
    iget-object v0, v0, Lׅ/w0;->A:Lkotlin/Lazy;

    .line 764
    .line 765
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    check-cast v0, Lׅ/z9;

    .line 770
    .line 771
    if-nez v0, :cond_1b

    .line 772
    .line 773
    goto :goto_10

    .line 774
    :cond_1b
    :try_start_4
    iget-object v0, v0, Lׅ/z9;->В:Ljava/lang/Object;

    .line 775
    .line 776
    const-string v1, "setStreamVolume"

    .line 777
    .line 778
    invoke-static {v2, v0, v1}, Lׅ/w0;->О(ILjava/lang/Object;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 779
    .line 780
    .line 781
    move-result-object v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 782
    goto :goto_10

    .line 783
    :catchall_2
    move-exception v0

    .line 784
    const-string v1, "AbsVolShellService"

    .line 785
    .line 786
    const-string v2, "resolve setStreamVolume FAIL"

    .line 787
    .line 788
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 789
    .line 790
    .line 791
    :goto_10
    return-object v6

    .line 792
    :pswitch_1c
    iget-object v0, p0, Lׅ/О;->A:Ljava/lang/Object;

    .line 793
    .line 794
    check-cast v0, Lׅ/С;

    .line 795
    .line 796
    iget-object v1, v0, Lׅ/sd;->B:Lׅ/g21;

    .line 797
    .line 798
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 799
    .line 800
    .line 801
    move-result-object v1

    .line 802
    check-cast v1, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 803
    .line 804
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 805
    .line 806
    iget-object v2, v0, Lׅ/sd;->р:Lׅ/aj0;

    .line 807
    .line 808
    move-object v3, v2

    .line 809
    check-cast v3, Lׅ/P;

    .line 810
    .line 811
    iget v3, v3, Lׅ/P;->r:I

    .line 812
    .line 813
    invoke-virtual {v1, v2, v3}, Lׅ/ej0;->y(Lׅ/aj0;I)Lׅ/s51;

    .line 814
    .line 815
    .line 816
    move-result-object v1

    .line 817
    if-eqz v1, :cond_1c

    .line 818
    .line 819
    iget-object v0, v0, Lׅ/sd;->B:Lׅ/g21;

    .line 820
    .line 821
    invoke-interface {v0}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 826
    .line 827
    invoke-virtual {v0, v1}, Lׅ/vl0;->m0(Lׅ/s51;)V

    .line 828
    .line 829
    .line 830
    :cond_1c
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 831
    .line 832
    return-object v0

    .line 833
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
