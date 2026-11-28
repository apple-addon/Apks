.class public final Lcom/apple/android/music/download/controller/DownloadService$d;
.super Landroid/os/Binder;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/download/controller/DownloadService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final f:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/download/controller/DownloadService;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/download/controller/DownloadService;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 9
    .line 10
    if-eqz p0, :cond_8

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v1, "item"

    .line 18
    .line 19
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LE8/e;->f:LG8/x;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, LG8/x;->c(Lcom/apple/android/music/model/BaseContentItem;)LG8/A;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    sget-object v3, LG8/A;->NONE:LG8/A;

    .line 29
    .line 30
    if-ne v2, v3, :cond_0

    .line 31
    .line 32
    new-instance v2, Lt8/b;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 39
    .line 40
    .line 41
    move-result-wide v5

    .line 42
    invoke-direct {v2, v4, v5, v6}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 46
    .line 47
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    monitor-enter p0

    .line 57
    :try_start_0
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iget-object v5, p0, LC8/d;->b:Ljava/util/HashMap;

    .line 62
    .line 63
    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    monitor-exit p0

    .line 72
    throw p1

    .line 73
    :cond_0
    :goto_0
    invoke-virtual {v1, p1}, LG8/x;->c(Lcom/apple/android/music/model/BaseContentItem;)LG8/A;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    instance-of v2, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 78
    .line 79
    const/4 v4, 0x1

    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    move-object v5, p1

    .line 83
    check-cast v5, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 84
    .line 85
    invoke-virtual {v5}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-nez v5, :cond_2

    .line 90
    .line 91
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isFromCollaborativeContainer()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_3

    .line 96
    .line 97
    :cond_2
    move v5, v4

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    move v5, v0

    .line 100
    :goto_1
    if-eqz v2, :cond_4

    .line 101
    .line 102
    move-object v2, p1

    .line 103
    check-cast v2, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 104
    .line 105
    invoke-virtual {v2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    goto :goto_2

    .line 114
    :cond_4
    const/4 v2, -0x1

    .line 115
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isFromCollaborativeContainer()Z

    .line 120
    .line 121
    .line 122
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    if-eq p0, v3, :cond_5

    .line 129
    .line 130
    if-eqz v5, :cond_7

    .line 131
    .line 132
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 140
    .line 141
    .line 142
    iget-object v2, v1, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 143
    .line 144
    const/16 v3, 0x1b

    .line 145
    .line 146
    if-eq p0, v3, :cond_6

    .line 147
    .line 148
    const/16 v3, 0x1e

    .line 149
    .line 150
    if-eq p0, v3, :cond_6

    .line 151
    .line 152
    const/16 v3, 0x24

    .line 153
    .line 154
    if-eq p0, v3, :cond_6

    .line 155
    .line 156
    packed-switch p0, :pswitch_data_0

    .line 157
    .line 158
    .line 159
    goto/16 :goto_3

    .line 160
    .line 161
    :pswitch_0
    new-instance p0, LG8/d;

    .line 162
    .line 163
    invoke-direct {p0, v1, p2, p1}, LG8/d;-><init>(LG8/x;ZLcom/apple/android/music/model/BaseContentItem;)V

    .line 164
    .line 165
    .line 166
    new-instance p2, LG8/e;

    .line 167
    .line 168
    invoke-direct {p2, v1, v0}, LG8/e;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    new-instance v0, LN6/f$a;

    .line 172
    .line 173
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 174
    .line 175
    .line 176
    iput-boolean v4, v0, LN6/f$a;->n:Z

    .line 177
    .line 178
    iput-boolean v4, v0, LN6/h$a;->f:Z

    .line 179
    .line 180
    sget-object v1, LN6/g$a;->None:LN6/g$a;

    .line 181
    .line 182
    iput-object v1, v0, LN6/h$a;->c:LN6/g$a;

    .line 183
    .line 184
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    if-eqz v1, :cond_7

    .line 189
    .line 190
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 191
    .line 192
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 195
    .line 196
    .line 197
    move-result-wide v5

    .line 198
    new-instance p1, LM6/d;

    .line 199
    .line 200
    invoke-direct {p1, v3, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 201
    .line 202
    .line 203
    new-instance v3, LN6/f;

    .line 204
    .line 205
    invoke-direct {v3, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 206
    .line 207
    .line 208
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 209
    .line 210
    invoke-virtual {v1, p1, v3}, Lcom/apple/android/medialibrary/library/a;->k(LM6/d;LN6/g;)Lzh/m;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    sget-object v0, LWh/a;->a:LOh/o;

    .line 215
    .line 216
    new-instance v0, LOh/d;

    .line 217
    .line 218
    invoke-direct {v0, v2}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1, p0, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :pswitch_1
    new-instance p0, LG8/f;

    .line 230
    .line 231
    invoke-direct {p0, v1, p2, p1}, LG8/f;-><init>(LG8/x;ZLcom/apple/android/music/model/BaseContentItem;)V

    .line 232
    .line 233
    .line 234
    new-instance p2, LG8/g;

    .line 235
    .line 236
    invoke-direct {p2, v1, v0}, LG8/g;-><init>(Ljava/lang/Object;I)V

    .line 237
    .line 238
    .line 239
    new-instance v1, LN6/f$a;

    .line 240
    .line 241
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 242
    .line 243
    .line 244
    iput-boolean v4, v1, LN6/f$a;->n:Z

    .line 245
    .line 246
    iput-boolean v0, v1, LN6/h$a;->f:Z

    .line 247
    .line 248
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 249
    .line 250
    iput-object v0, v1, LN6/h$a;->c:LN6/g$a;

    .line 251
    .line 252
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    if-eqz v0, :cond_7

    .line 257
    .line 258
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 259
    .line 260
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 261
    .line 262
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 263
    .line 264
    .line 265
    move-result-wide v5

    .line 266
    new-instance p1, LM6/d;

    .line 267
    .line 268
    invoke-direct {p1, v3, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 269
    .line 270
    .line 271
    new-instance v3, LN6/f;

    .line 272
    .line 273
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 274
    .line 275
    .line 276
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 277
    .line 278
    invoke-virtual {v0, p1, v3}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    sget-object v0, LWh/a;->a:LOh/o;

    .line 283
    .line 284
    new-instance v0, LOh/d;

    .line 285
    .line 286
    invoke-direct {v0, v2}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    invoke-virtual {p1, p0, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :pswitch_2
    new-instance p0, LG8/j;

    .line 298
    .line 299
    invoke-direct {p0, v1, p2, p1}, LG8/j;-><init>(LG8/x;ZLcom/apple/android/music/model/BaseContentItem;)V

    .line 300
    .line 301
    .line 302
    new-instance p2, LG8/k;

    .line 303
    .line 304
    invoke-direct {p2, v1}, LG8/k;-><init>(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    new-instance v0, LN6/f$a;

    .line 308
    .line 309
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 310
    .line 311
    .line 312
    iput-boolean v4, v0, LN6/f$a;->n:Z

    .line 313
    .line 314
    iput-boolean v4, v0, LN6/h$a;->f:Z

    .line 315
    .line 316
    sget-object v1, LN6/g$a;->None:LN6/g$a;

    .line 317
    .line 318
    iput-object v1, v0, LN6/h$a;->c:LN6/g$a;

    .line 319
    .line 320
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    if-eqz v1, :cond_7

    .line 325
    .line 326
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 327
    .line 328
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 329
    .line 330
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 331
    .line 332
    .line 333
    move-result-wide v5

    .line 334
    new-instance p1, LM6/d;

    .line 335
    .line 336
    invoke-direct {p1, v3, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 337
    .line 338
    .line 339
    new-instance v3, LN6/f;

    .line 340
    .line 341
    invoke-direct {v3, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 342
    .line 343
    .line 344
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 345
    .line 346
    invoke-virtual {v1, p1, v3}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    sget-object v0, LWh/a;->a:LOh/o;

    .line 351
    .line 352
    new-instance v0, LOh/d;

    .line 353
    .line 354
    invoke-direct {v0, v2}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-virtual {p1, p0, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 362
    .line 363
    .line 364
    return-void

    .line 365
    :cond_6
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 366
    .line 367
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 368
    .line 369
    .line 370
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 374
    .line 375
    .line 376
    new-instance p0, LG8/h;

    .line 377
    .line 378
    invoke-direct {p0, v1, p1, p2}, LG8/h;-><init>(LG8/x;Lcom/apple/android/music/model/BasePlaybackItem;Z)V

    .line 379
    .line 380
    .line 381
    new-instance p2, LG8/i;

    .line 382
    .line 383
    invoke-direct {p2, v1, v0}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 384
    .line 385
    .line 386
    new-instance v1, LN6/f$a;

    .line 387
    .line 388
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 389
    .line 390
    .line 391
    iput-boolean v4, v1, LN6/f$a;->n:Z

    .line 392
    .line 393
    iput-boolean v0, v1, LN6/h$a;->f:Z

    .line 394
    .line 395
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 396
    .line 397
    iput-object v0, v1, LN6/h$a;->c:LN6/g$a;

    .line 398
    .line 399
    sget-object v0, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 400
    .line 401
    invoke-virtual {v1, v0}, LN6/f$a;->b(LN6/g$c;)V

    .line 402
    .line 403
    .line 404
    sget-object v0, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 405
    .line 406
    invoke-virtual {v1, v0}, LN6/f$a;->b(LN6/g$c;)V

    .line 407
    .line 408
    .line 409
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    if-eqz v0, :cond_7

    .line 414
    .line 415
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 416
    .line 417
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 418
    .line 419
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 420
    .line 421
    .line 422
    move-result-wide v5

    .line 423
    new-instance p1, LM6/d;

    .line 424
    .line 425
    invoke-direct {p1, v3, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 426
    .line 427
    .line 428
    new-instance v3, LN6/f;

    .line 429
    .line 430
    invoke-direct {v3, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 431
    .line 432
    .line 433
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 434
    .line 435
    invoke-virtual {v0, p1, v3}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 436
    .line 437
    .line 438
    move-result-object p1

    .line 439
    sget-object v0, LWh/a;->a:LOh/o;

    .line 440
    .line 441
    new-instance v0, LOh/d;

    .line 442
    .line 443
    invoke-direct {v0, v2}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {p1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    invoke-virtual {p1, p0, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 451
    .line 452
    .line 453
    :cond_7
    :goto_3
    return-void

    .line 454
    :cond_8
    sget p0, Lcom/apple/android/music/download/controller/DownloadService;->M:I

    .line 455
    .line 456
    return-void

    .line 457
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    :try_start_0
    sget-object p1, Lja/J;->a:Lja/J;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    sget-object v2, Lja/J;->h:LO2/e$a;

    .line 16
    .line 17
    invoke-virtual {p1, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    goto :goto_0

    .line 32
    :catch_0
    sget p1, Lcom/apple/android/music/download/controller/DownloadService;->M:I

    .line 33
    .line 34
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/download/controller/DownloadService;->M:I

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 43
    .line 44
    if-eqz p0, :cond_2

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, LE8/e;->g(Z)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public final c(LB8/b;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->b:Ls8/a;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const-string v0, "listener"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Ls8/a;->a:Landroid/util/ArrayMap;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/util/ArrayMap;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, Ls8/a;->b:LIh/t;

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    new-instance v1, Ls8/a$a;

    .line 36
    .line 37
    invoke-direct {v1, p1}, Ls8/a$a;-><init>(LB8/b;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lzh/c;->g(Lzh/f;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p1, v1}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, LAh/b;

    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public final d(Lt8/c;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ls8/g;->g(Lt8/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->H:Lcom/apple/android/music/download/controller/DownloadService$e;

    .line 12
    .line 13
    iget-boolean v1, v0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Landroid/content/IntentFilter;

    .line 22
    .line 23
    const-string v3, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 24
    .line 25
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v0, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 32
    .line 33
    iget-object v1, v0, Ls8/g;->c:LIh/e$b;

    .line 34
    .line 35
    iget-object v1, v1, LIh/e$b;->b:LEh/e;

    .line 36
    .line 37
    invoke-virtual {v1}, LEh/e;->e()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    sget-object v1, Lt8/d;->SERVICE_CONNECTED:Lt8/d;

    .line 44
    .line 45
    iput-object v1, v0, Ls8/g;->k:Lt8/d;

    .line 46
    .line 47
    iget-object v0, v0, Ls8/g;->c:LIh/e$b;

    .line 48
    .line 49
    new-instance v2, Lw2/b;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-direct {v2, v3, v1}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v2}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;

    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->L:Lcom/apple/android/music/download/controller/DownloadService$b;

    .line 65
    .line 66
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 70
    .line 71
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object v2, v1, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a:Ljava/lang/ref/WeakReference;

    .line 75
    .line 76
    iget-object p0, v0, Llh/b;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 77
    .line 78
    monitor-enter p0

    .line 79
    :try_start_0
    iget-object v2, v0, Llh/b;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 80
    .line 81
    const-class v3, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;

    .line 82
    .line 83
    invoke-virtual {v2, v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    throw v0

    .line 94
    :cond_2
    return-void
.end method
