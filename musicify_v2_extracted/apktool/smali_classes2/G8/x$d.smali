.class public final LG8/x$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG8/x;->i(LC8/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T1:",
        "Ljava/lang/Object;",
        "T2:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/b;"
    }
.end annotation


# instance fields
.field public final synthetic a:LG8/x;

.field public final synthetic b:LC8/c;


# direct methods
.method public constructor <init>(LG8/x;LC8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG8/x$d;->a:LG8/x;

    .line 5
    .line 6
    iput-object p2, p0, LG8/x$d;->b:LC8/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/io/Serializable;Ljava/lang/Object;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v2, p2

    .line 5
    .line 6
    check-cast v2, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Throwable;

    .line 11
    .line 12
    iget-object v4, v0, LG8/x$d;->a:LG8/x;

    .line 13
    .line 14
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, LG8/x$d;->b:LC8/c;

    .line 18
    .line 19
    iget-object v5, v0, LC8/c;->b:LH8/b;

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    invoke-virtual {v5}, Lcom/apple/android/music/model/BasePlaybackItem;->getFileSize()J

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {v4}, LG8/x;->h()I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    iget-object v7, v4, LG8/x;->a:LXh/b;

    .line 31
    .line 32
    if-nez v6, :cond_1

    .line 33
    .line 34
    new-instance v8, LC8/h;

    .line 35
    .line 36
    sget-object v9, LC8/h$a;->ON_START_SANITIZER:LC8/h$a;

    .line 37
    .line 38
    const/4 v11, 0x0

    .line 39
    const/4 v12, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    const/16 v13, 0xe

    .line 42
    .line 43
    invoke-direct/range {v8 .. v13}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v7, v8}, LXh/b;->c(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object v13, v0, LC8/c;->b:LH8/b;

    .line 50
    .line 51
    if-eqz v13, :cond_2

    .line 52
    .line 53
    new-instance v9, LC8/h;

    .line 54
    .line 55
    sget-object v10, LC8/h$a;->ON_DOWNLOAD_AUDIO_ANALYSIS:LC8/h$a;

    .line 56
    .line 57
    const/4 v11, 0x0

    .line 58
    const/4 v12, 0x0

    .line 59
    const/4 v14, 0x6

    .line 60
    invoke-direct/range {v9 .. v14}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v7, v9}, LXh/b;->c(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v5}, Lcom/apple/android/music/model/BasePlaybackItem;->hasLyrics()Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_2

    .line 71
    .line 72
    new-instance v8, LC8/h;

    .line 73
    .line 74
    sget-object v9, LC8/h$a;->ON_DOWNLOAD_LYRICS:LC8/h$a;

    .line 75
    .line 76
    const/4 v11, 0x0

    .line 77
    iget-object v12, v0, LC8/c;->b:LH8/b;

    .line 78
    .line 79
    const/4 v10, 0x0

    .line 80
    const/4 v13, 0x6

    .line 81
    invoke-direct/range {v8 .. v13}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7, v8}, LXh/b;->c(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v4, v0, v1}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4}, LG8/x;->h()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-lez v0, :cond_3

    .line 99
    .line 100
    invoke-virtual {v4}, LG8/x;->r()V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    new-instance v8, LC8/h;

    .line 105
    .line 106
    sget-object v9, LC8/h$a;->ON_QUEUE_CONSUMED:LC8/h$a;

    .line 107
    .line 108
    const/4 v10, 0x0

    .line 109
    const/16 v13, 0xe

    .line 110
    .line 111
    const/4 v11, 0x0

    .line 112
    const/4 v12, 0x0

    .line 113
    invoke-direct/range {v8 .. v13}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7, v8}, LXh/b;->c(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :goto_0
    const-wide/16 v8, 0x0

    .line 120
    .line 121
    if-eqz v5, :cond_4

    .line 122
    .line 123
    iget-wide v10, v5, LH8/b;->g:J

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_4
    move-wide v10, v8

    .line 127
    :goto_1
    cmp-long v0, v10, v8

    .line 128
    .line 129
    const/4 v6, 0x0

    .line 130
    const-string v12, "rawQuery(...)"

    .line 131
    .line 132
    if-eqz v0, :cond_8

    .line 133
    .line 134
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    new-instance v5, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    const-string v7, "SELECT COUNT(*) FROM  downloadable_item WHERE playlist_persistent_id = "

    .line 141
    .line 142
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v5, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {v0, v5, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {v0, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 160
    .line 161
    .line 162
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    iget-object v7, v4, LG8/x;->e:Ljava/util/LinkedHashSet;

    .line 167
    .line 168
    iget-object v8, v4, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 169
    .line 170
    if-nez v5, :cond_5

    .line 171
    .line 172
    new-instance v5, LG8/o;

    .line 173
    .line 174
    invoke-direct {v5, v10, v11, v4}, LG8/o;-><init>(JLG8/x;)V

    .line 175
    .line 176
    .line 177
    new-instance v9, LG8/p;

    .line 178
    .line 179
    invoke-direct {v9, v4, v1}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 180
    .line 181
    .line 182
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-interface {v7, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 190
    .line 191
    sget-object v7, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 192
    .line 193
    new-instance v13, LM6/d;

    .line 194
    .line 195
    invoke-direct {v13, v1, v7, v10, v11}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_7

    .line 203
    .line 204
    new-instance v12, LM6/a;

    .line 205
    .line 206
    const/16 v19, 0x0

    .line 207
    .line 208
    const/16 v23, 0x7e

    .line 209
    .line 210
    const/4 v14, 0x0

    .line 211
    const-wide/16 v15, 0x0

    .line 212
    .line 213
    const-wide/16 v17, 0x0

    .line 214
    .line 215
    const/16 v20, 0x0

    .line 216
    .line 217
    const-wide/16 v21, 0x0

    .line 218
    .line 219
    invoke-direct/range {v12 .. v23}, LM6/a;-><init>(LM6/d;Ljava/lang/String;JJLcom/apple/android/music/model/AudioCapability;LM6/b;JI)V

    .line 220
    .line 221
    .line 222
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 223
    .line 224
    invoke-virtual {v1, v12}, Lcom/apple/android/medialibrary/library/a;->s0(LM6/a;)Lzh/m;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    sget-object v7, LWh/a;->a:LOh/o;

    .line 229
    .line 230
    new-instance v7, LOh/d;

    .line 231
    .line 232
    invoke-direct {v7, v8}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1, v7}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v1, v5, v9}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 240
    .line 241
    .line 242
    goto/16 :goto_3

    .line 243
    .line 244
    :cond_5
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-interface {v7, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    if-nez v1, :cond_7

    .line 253
    .line 254
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-interface {v7, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    new-instance v1, LG8/l;

    .line 262
    .line 263
    invoke-direct {v1, v10, v11, v4}, LG8/l;-><init>(JLG8/x;)V

    .line 264
    .line 265
    .line 266
    new-instance v5, LG8/m;

    .line 267
    .line 268
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 269
    .line 270
    .line 271
    sget-object v7, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 272
    .line 273
    sget-object v9, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 274
    .line 275
    new-instance v14, LM6/d;

    .line 276
    .line 277
    invoke-direct {v14, v7, v9, v10, v11}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 278
    .line 279
    .line 280
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    if-eqz v7, :cond_7

    .line 285
    .line 286
    check-cast v7, Lcom/apple/android/medialibrary/library/a;

    .line 287
    .line 288
    invoke-virtual {v7}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 289
    .line 290
    .line 291
    move-result v9

    .line 292
    if-eqz v9, :cond_6

    .line 293
    .line 294
    iget-object v13, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 295
    .line 296
    new-instance v12, LI6/j;

    .line 297
    .line 298
    sget-object v16, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->SourceLibraryPage:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 299
    .line 300
    iget-object v9, v7, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 301
    .line 302
    iget-object v9, v9, LE5/b;->a:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v9, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 305
    .line 306
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 307
    .line 308
    .line 309
    move-result v18

    .line 310
    const/4 v15, 0x2

    .line 311
    move-object/from16 v17, v7

    .line 312
    .line 313
    invoke-direct/range {v12 .. v18}, LI6/j;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;ILcom/apple/android/medialibrary/library/MediaLibrary$d;Lcom/apple/android/medialibrary/library/a;I)V

    .line 314
    .line 315
    .line 316
    sget-object v9, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 317
    .line 318
    sget-object v10, LWh/a;->a:LOh/o;

    .line 319
    .line 320
    new-instance v10, LOh/d;

    .line 321
    .line 322
    invoke-direct {v10, v9}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v12, v10}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 326
    .line 327
    .line 328
    move-result-object v9

    .line 329
    new-instance v10, LG6/i;

    .line 330
    .line 331
    iget-object v7, v7, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 332
    .line 333
    invoke-direct {v10, v12, v7}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 334
    .line 335
    .line 336
    new-instance v11, LMh/f;

    .line 337
    .line 338
    invoke-direct {v11, v9, v10}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 339
    .line 340
    .line 341
    new-instance v9, LG6/h;

    .line 342
    .line 343
    invoke-direct {v9, v12, v7}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 344
    .line 345
    .line 346
    new-instance v10, LMh/d;

    .line 347
    .line 348
    invoke-direct {v10, v11, v9}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 349
    .line 350
    .line 351
    new-instance v9, LG6/j;

    .line 352
    .line 353
    invoke-direct {v9, v12, v7}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 354
    .line 355
    .line 356
    new-instance v7, LMh/g;

    .line 357
    .line 358
    invoke-direct {v7, v10, v9}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 359
    .line 360
    .line 361
    goto :goto_2

    .line 362
    :cond_6
    new-instance v9, LA6/b;

    .line 363
    .line 364
    new-instance v10, Ljava/lang/StringBuilder;

    .line 365
    .line 366
    const-string v11, "setCollectionPartiallyDownloaded error, state = "

    .line 367
    .line 368
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    iget-object v7, v7, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 372
    .line 373
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    invoke-direct {v9, v7}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    invoke-static {v9}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 384
    .line 385
    .line 386
    move-result-object v7

    .line 387
    :goto_2
    sget-object v9, LWh/a;->a:LOh/o;

    .line 388
    .line 389
    new-instance v9, LOh/d;

    .line 390
    .line 391
    invoke-direct {v9, v8}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v7, v9}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 395
    .line 396
    .line 397
    move-result-object v7

    .line 398
    invoke-virtual {v7, v1, v5}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 399
    .line 400
    .line 401
    :cond_7
    :goto_3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 402
    .line 403
    .line 404
    goto :goto_6

    .line 405
    :cond_8
    if-eqz v5, :cond_9

    .line 406
    .line 407
    iget-wide v10, v5, LH8/b;->f:J

    .line 408
    .line 409
    goto :goto_4

    .line 410
    :cond_9
    move-wide v10, v8

    .line 411
    :goto_4
    cmp-long v0, v10, v8

    .line 412
    .line 413
    if-eqz v0, :cond_c

    .line 414
    .line 415
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    new-instance v5, Ljava/lang/StringBuilder;

    .line 420
    .line 421
    const-string v8, "SELECT COUNT(*) FROM  downloadable_album WHERE persistent_id = "

    .line 422
    .line 423
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v5, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    invoke-virtual {v0, v5, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-static {v0, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 441
    .line 442
    .line 443
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    iget-object v5, v4, LG8/x;->f:Ljava/util/LinkedHashSet;

    .line 448
    .line 449
    if-nez v1, :cond_a

    .line 450
    .line 451
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    invoke-interface {v5, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    new-instance v1, Lcom/apple/android/music/model/Album;

    .line 459
    .line 460
    invoke-direct {v1}, Lcom/apple/android/music/model/Album;-><init>()V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v1, v10, v11}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 464
    .line 465
    .line 466
    new-instance v12, LC8/h;

    .line 467
    .line 468
    sget-object v13, LC8/h$a;->ON_COLLECTION_DOWNLOADED:LC8/h$a;

    .line 469
    .line 470
    const/4 v15, 0x0

    .line 471
    const/16 v17, 0x6

    .line 472
    .line 473
    const/4 v14, 0x0

    .line 474
    move-object/from16 v16, v1

    .line 475
    .line 476
    invoke-direct/range {v12 .. v17}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v7, v12}, LXh/b;->c(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    goto :goto_5

    .line 483
    :cond_a
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 484
    .line 485
    .line 486
    move-result-object v1

    .line 487
    invoke-interface {v5, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v1

    .line 491
    if-nez v1, :cond_b

    .line 492
    .line 493
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    invoke-interface {v5, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    new-instance v8, LC8/h;

    .line 501
    .line 502
    sget-object v9, LC8/h$a;->ON_COLLECTIONS_DOWNLOADING_REFRESH:LC8/h$a;

    .line 503
    .line 504
    const/4 v10, 0x0

    .line 505
    const/16 v13, 0xe

    .line 506
    .line 507
    const/4 v11, 0x0

    .line 508
    const/4 v12, 0x0

    .line 509
    invoke-direct/range {v8 .. v13}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v7, v8}, LXh/b;->c(Ljava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    :cond_b
    :goto_5
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 516
    .line 517
    .line 518
    :cond_c
    :goto_6
    if-nez v3, :cond_f

    .line 519
    .line 520
    if-eqz v2, :cond_d

    .line 521
    .line 522
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    goto :goto_7

    .line 527
    :cond_d
    move-object v0, v6

    .line 528
    :goto_7
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 529
    .line 530
    if-eq v0, v1, :cond_e

    .line 531
    .line 532
    goto :goto_8

    .line 533
    :cond_e
    return-void

    .line 534
    :cond_f
    :goto_8
    if-eqz v2, :cond_10

    .line 535
    .line 536
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    goto :goto_9

    .line 541
    :cond_10
    move-object v0, v6

    .line 542
    :goto_9
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    if-eqz v2, :cond_11

    .line 546
    .line 547
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 548
    .line 549
    .line 550
    move-result-object v6

    .line 551
    :cond_11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 552
    .line 553
    const-string v1, "Error when setting the item to downloaded after download complete errorCode: "

    .line 554
    .line 555
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    invoke-virtual {v4, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    return-void
.end method
