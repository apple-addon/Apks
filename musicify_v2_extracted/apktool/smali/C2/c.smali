.class public final synthetic LC2/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;
.implements LDh/c;
.implements LC3/w$a;
.implements LJ4/e1$c;
.implements LC3/o;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/b0;
.implements Lcom/airbnb/epoxy/i0;
.implements LD3/j$b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LC2/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC2/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LC2/c;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LC2/c;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Throwable;

    .line 12
    .line 13
    invoke-static {v1, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->l(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 18
    .line 19
    sget p0, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->c:I

    .line 20
    .line 21
    check-cast v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-lez p0, :cond_8

    .line 28
    .line 29
    new-instance p0, Ljava/io/File;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-string v3, "downloaded_asset_file_size_migration.json"

    .line 40
    .line 41
    invoke-direct {p0, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput-object p0, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->b:Ljava/io/File;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object v2, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 51
    .line 52
    const-string v2, "context"

    .line 53
    .line 54
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    new-instance v3, Lgk/e;

    .line 62
    .line 63
    invoke-direct {v3}, Lgk/e;-><init>()V

    .line 64
    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    move v5, v4

    .line 68
    :goto_0
    if-ge v5, v2, :cond_4

    .line 69
    .line 70
    invoke-virtual {p1, v5}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    instance-of v7, v6, Lcom/apple/android/music/model/PlaybackItem;

    .line 75
    .line 76
    if-eqz v7, :cond_3

    .line 77
    .line 78
    check-cast v6, Lcom/apple/android/music/model/PlaybackItem;

    .line 79
    .line 80
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    sget-object v8, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 85
    .line 86
    const/4 v8, 0x2

    .line 87
    if-eq v7, v8, :cond_1

    .line 88
    .line 89
    const/16 v8, 0x1e

    .line 90
    .line 91
    if-eq v7, v8, :cond_1

    .line 92
    .line 93
    const/16 v8, 0x1b

    .line 94
    .line 95
    if-ne v7, v8, :cond_0

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_0
    invoke-static {p0, v6}, Lcom/apple/android/music/download/a;->a(Landroid/content/Context;Lcom/apple/android/music/model/PlaybackItem;)Ljava/io/File;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    goto :goto_2

    .line 103
    :cond_1
    :goto_1
    new-instance v7, Ljava/io/File;

    .line 104
    .line 105
    invoke-static {p0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    const-string v10, ".m4v"

    .line 114
    .line 115
    invoke-static {v9, v10}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    invoke-direct {v7, v8, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    :goto_2
    if-eqz v7, :cond_2

    .line 123
    .line 124
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_2

    .line 129
    .line 130
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    invoke-interface {v6}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 134
    .line 135
    .line 136
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 137
    .line 138
    .line 139
    invoke-virtual {v7}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7}, Ljava/io/File;->length()J

    .line 143
    .line 144
    .line 145
    move-result-wide v8

    .line 146
    invoke-static {p0, v8, v9}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    new-instance v8, Lgk/z;

    .line 150
    .line 151
    invoke-direct {v8}, Lgk/z;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-interface {v6}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 155
    .line 156
    .line 157
    move-result-wide v9

    .line 158
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    invoke-static {v6}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    const-string v9, "item_pid"

    .line 167
    .line 168
    invoke-virtual {v8, v6, v9}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v7}, Ljava/io/File;->length()J

    .line 172
    .line 173
    .line 174
    move-result-wide v6

    .line 175
    const/16 v9, 0x3e8

    .line 176
    .line 177
    int-to-long v9, v9

    .line 178
    div-long/2addr v6, v9

    .line 179
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    invoke-static {v6}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    const-string v7, "file_size"

    .line 188
    .line 189
    invoke-virtual {v8, v6, v7}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v8}, Lgk/z;->a()Lgk/y;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    invoke-virtual {v3, v6}, Lgk/e;->a(Lgk/l;)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_2
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    invoke-interface {v6}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 204
    .line 205
    .line 206
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 207
    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_3
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 214
    .line 215
    .line 216
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 217
    .line 218
    .line 219
    :goto_3
    add-int/2addr v5, v0

    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_4
    invoke-virtual {v3}, Lgk/e;->b()Lgk/d;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    new-instance v2, Lgk/z;

    .line 227
    .line 228
    invoke-direct {v2}, Lgk/z;-><init>()V

    .line 229
    .line 230
    .line 231
    const-string v3, "assets"

    .line 232
    .line 233
    invoke-virtual {v2, p0, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2}, Lgk/z;->a()Lgk/y;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    :try_start_0
    new-instance v2, Ljava/io/BufferedWriter;

    .line 245
    .line 246
    new-instance v3, Ljava/io/FileWriter;

    .line 247
    .line 248
    iget-object v5, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->b:Ljava/io/File;

    .line 249
    .line 250
    invoke-direct {v3, v5}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    .line 251
    .line 252
    .line 253
    invoke-direct {v2, v3}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2, p0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2}, Ljava/io/Writer;->flush()V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/io/Writer;->close()V

    .line 263
    .line 264
    .line 265
    iput-boolean v0, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->a:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    .line 267
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 268
    .line 269
    .line 270
    goto :goto_5

    .line 271
    :catchall_0
    move-exception p0

    .line 272
    goto/16 :goto_7

    .line 273
    .line 274
    :catch_0
    move-exception p0

    .line 275
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    iput-boolean v4, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 279
    .line 280
    goto :goto_4

    .line 281
    :goto_5
    iget-boolean p0, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->a:Z

    .line 282
    .line 283
    if-eqz p0, :cond_7

    .line 284
    .line 285
    iget-object p1, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->b:Ljava/io/File;

    .line 286
    .line 287
    if-eqz p1, :cond_7

    .line 288
    .line 289
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    if-nez p0, :cond_5

    .line 297
    .line 298
    goto/16 :goto_8

    .line 299
    .line 300
    :cond_5
    iget-object p1, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->b:Ljava/io/File;

    .line 301
    .line 302
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 307
    .line 308
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_6

    .line 313
    .line 314
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 315
    .line 316
    new-instance v1, LI6/N;

    .line 317
    .line 318
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 319
    .line 320
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 323
    .line 324
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    const-string v3, "N"

    .line 329
    .line 330
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 331
    .line 332
    .line 333
    iput-object v0, v1, LI6/N;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 334
    .line 335
    iput-object p1, v1, LI6/N;->g:Ljava/lang/String;

    .line 336
    .line 337
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 338
    .line 339
    sget-object v0, LWh/a;->a:LOh/o;

    .line 340
    .line 341
    new-instance v0, LOh/d;

    .line 342
    .line 343
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    new-instance v0, LG6/i;

    .line 351
    .line 352
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 353
    .line 354
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 355
    .line 356
    .line 357
    new-instance v2, LMh/f;

    .line 358
    .line 359
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 360
    .line 361
    .line 362
    new-instance p1, LG6/h;

    .line 363
    .line 364
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 365
    .line 366
    .line 367
    new-instance v0, LMh/d;

    .line 368
    .line 369
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 370
    .line 371
    .line 372
    new-instance p1, LG6/j;

    .line 373
    .line 374
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 375
    .line 376
    .line 377
    new-instance p0, LMh/g;

    .line 378
    .line 379
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 380
    .line 381
    .line 382
    goto :goto_6

    .line 383
    :cond_6
    new-instance p1, LA6/b;

    .line 384
    .line 385
    new-instance v0, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    const-string v1, "updateEntitiesMetadata error, state = "

    .line 388
    .line 389
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 393
    .line 394
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 405
    .line 406
    .line 407
    move-result-object p0

    .line 408
    :goto_6
    new-instance p1, LF9/b;

    .line 409
    .line 410
    const/4 v0, 0x4

    .line 411
    invoke-direct {p1, v0}, LF9/b;-><init>(I)V

    .line 412
    .line 413
    .line 414
    sget-object v0, LFh/a;->e:LFh/a$j;

    .line 415
    .line 416
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 417
    .line 418
    .line 419
    goto :goto_8

    .line 420
    :cond_7
    if-eqz p0, :cond_9

    .line 421
    .line 422
    sget-object p0, Lja/J;->a:Lja/J;

    .line 423
    .line 424
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 425
    .line 426
    sget-object p0, LXj/b;->b:LXj/b;

    .line 427
    .line 428
    new-instance p1, Lja/H;

    .line 429
    .line 430
    const/4 v1, 0x0

    .line 431
    invoke-direct {p1, v0, v1}, Lja/H;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 432
    .line 433
    .line 434
    invoke-static {p0, p1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    goto :goto_8

    .line 438
    :goto_7
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 439
    .line 440
    .line 441
    throw p0

    .line 442
    :cond_8
    iput-boolean v0, v1, Lcom/apple/android/music/settings/services/DownloadManagerMigrationStepService;->a:Z

    .line 443
    .line 444
    :cond_9
    :goto_8
    return-void

    .line 445
    :pswitch_1
    check-cast p1, LJ4/n4;

    .line 446
    .line 447
    check-cast v1, Lz3/y;

    .line 448
    .line 449
    invoke-virtual {p1, v1}, LJ4/n4;->E(Lz3/y;)V

    .line 450
    .line 451
    .line 452
    return-void

    .line 453
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, LH8/b;

    .line 3
    .line 4
    check-cast p2, Lz8/f;

    .line 5
    .line 6
    const-string p1, "queueItem"

    .line 7
    .line 8
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "assetDownloadable"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    instance-of p1, p2, Lz8/d;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    move-object p1, p2

    .line 27
    check-cast p1, Lz8/d;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object p1, v0

    .line 31
    :goto_0
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget-object p1, p1, Lz8/d;->y:Lz8/a;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object p1, v0

    .line 37
    :goto_1
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget-object v3, p1, Lz8/a;->m:LF8/h;

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_2
    :goto_2
    move-object v4, v3

    .line 45
    goto :goto_4

    .line 46
    :cond_3
    :goto_3
    sget-object v3, LF8/h;->STORE_ERROR:LF8/h;

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :goto_4
    if-eqz p1, :cond_4

    .line 50
    .line 51
    iget-object v3, p1, Lz8/a;->g:Ljava/lang/String;

    .line 52
    .line 53
    goto :goto_5

    .line 54
    :cond_4
    move-object v3, v0

    .line 55
    :goto_5
    if-eqz v3, :cond_5

    .line 56
    .line 57
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    iget-object p2, p1, Lz8/a;->g:Ljava/lang/String;

    .line 61
    .line 62
    :goto_6
    move-object p2, v0

    .line 63
    goto :goto_7

    .line 64
    :cond_5
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    goto :goto_6

    .line 68
    :goto_7
    new-instance v0, Lz8/h;

    .line 69
    .line 70
    if-eqz p1, :cond_6

    .line 71
    .line 72
    iget-object p1, p1, Lz8/a;->n:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;

    .line 73
    .line 74
    move-object v5, p1

    .line 75
    goto :goto_8

    .line 76
    :cond_6
    move-object v5, p2

    .line 77
    :goto_8
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v3, p0

    .line 80
    check-cast v3, Ls8/a;

    .line 81
    .line 82
    invoke-direct/range {v0 .. v5}, Lz8/h;-><init>(LH8/b;Ljava/util/ArrayList;Ls8/a;LF8/h;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;)V

    .line 83
    .line 84
    .line 85
    return-object v0
.end method

.method public b(JLC3/K;)V
    .locals 0

    .line 1
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lt4/d;

    .line 4
    .line 5
    iget-object p0, p0, Lt4/d;->J:[LZ3/M;

    .line 6
    .line 7
    invoke-static {p1, p2, p3, p0}, LZ3/f;->a(JLC3/K;[LZ3/M;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->X2(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/L;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->k(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LC2/c;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1$c;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 13
    .line 14
    iget-boolean p0, p0, LJ4/m4;->v:Z

    .line 15
    .line 16
    const/4 v0, 0x4

    .line 17
    invoke-interface {p1, p0, v0}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lz3/W;

    .line 24
    .line 25
    invoke-interface {p1, p0}, Lz3/F$c;->onVideoSizeChanged(Lz3/W;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/I;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->c(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget v0, Landroidx/credentials/playservices/HiddenActivity;->c:I

    .line 2
    .line 3
    iget-object p0, p0, LC2/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LC2/j;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LC2/j;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
