.class public final synthetic LG8/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:LG8/x;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/model/BaseContentItem;


# direct methods
.method public synthetic constructor <init>(LG8/x;ZLcom/apple/android/music/model/BaseContentItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG8/f;->a:LG8/x;

    .line 5
    .line 6
    iput-boolean p2, p0, LG8/f;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LG8/f;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    const-string v2, "it"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, LG8/f;->a:LG8/x;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_f

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    instance-of v3, v1, Lcom/apple/android/medialibrary/results/d;

    .line 31
    .line 32
    if-eqz v3, :cond_e

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    check-cast v3, Lcom/apple/android/medialibrary/results/d;

    .line 36
    .line 37
    iget-object v4, v3, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    instance-of v5, v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 40
    .line 41
    if-eqz v5, :cond_d

    .line 42
    .line 43
    iget-object v5, v3, Lcom/apple/android/medialibrary/results/d;->g:Lcom/apple/android/medialibrary/results/l;

    .line 44
    .line 45
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    check-cast v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 50
    .line 51
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 52
    .line 53
    .line 54
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lja/U;->c()Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    sget-object v8, Ln9/d;->d:Ln9/d;

    .line 62
    .line 63
    if-nez v8, :cond_0

    .line 64
    .line 65
    new-instance v8, Ln9/d;

    .line 66
    .line 67
    invoke-direct {v8}, Ln9/d;-><init>()V

    .line 68
    .line 69
    .line 70
    sput-object v8, Ln9/d;->d:Ln9/d;

    .line 71
    .line 72
    :cond_0
    sget-object v8, Ln9/d;->d:Ln9/d;

    .line 73
    .line 74
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->j()[J

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v9, "itemsSubscriptionStoreIDs(...)"

    .line 82
    .line 83
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget-object v9, Lo9/g;->DOWNLOAD:Lo9/g;

    .line 87
    .line 88
    const-string v10, "source"

    .line 89
    .line 90
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v10, Ljava/util/ArrayList;

    .line 94
    .line 95
    array-length v11, v1

    .line 96
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 97
    .line 98
    .line 99
    array-length v11, v1

    .line 100
    const/4 v12, 0x0

    .line 101
    move v13, v12

    .line 102
    :goto_0
    if-ge v13, v11, :cond_1

    .line 103
    .line 104
    aget-wide v14, v1, v13

    .line 105
    .line 106
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v14

    .line 110
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    add-int/lit8 v13, v13, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    invoke-virtual {v8, v10, v9}, Ln9/d;->d(Ljava/util/List;Lo9/g;)V

    .line 117
    .line 118
    .line 119
    move v1, v12

    .line 120
    move v8, v1

    .line 121
    move v9, v8

    .line 122
    :goto_1
    iget-object v11, v0, LG8/f;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 123
    .line 124
    if-ge v1, v6, :cond_5

    .line 125
    .line 126
    invoke-virtual {v5, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 127
    .line 128
    .line 129
    move-result-object v13

    .line 130
    if-eqz v13, :cond_4

    .line 131
    .line 132
    check-cast v13, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 133
    .line 134
    invoke-virtual {v2, v13}, LG8/x;->c(Lcom/apple/android/music/model/BaseContentItem;)LG8/A;

    .line 135
    .line 136
    .line 137
    move-result-object v14

    .line 138
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 142
    .line 143
    .line 144
    invoke-virtual {v13}, Lcom/apple/android/music/model/BasePlaybackItem;->isAvailable()Z

    .line 145
    .line 146
    .line 147
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    if-nez v15, :cond_4

    .line 155
    .line 156
    invoke-virtual {v13}, Lcom/apple/android/music/model/BasePlaybackItem;->isAvailable()Z

    .line 157
    .line 158
    .line 159
    move-result v15

    .line 160
    if-eqz v15, :cond_4

    .line 161
    .line 162
    sget-object v15, LG8/A;->NONE:LG8/A;

    .line 163
    .line 164
    if-eq v14, v15, :cond_2

    .line 165
    .line 166
    sget-object v15, LG8/A;->IDLE:LG8/A;

    .line 167
    .line 168
    if-ne v14, v15, :cond_4

    .line 169
    .line 170
    :cond_2
    if-nez v7, :cond_3

    .line 171
    .line 172
    invoke-virtual {v13}, Lcom/apple/android/music/model/BasePlaybackItem;->isExplicit()Z

    .line 173
    .line 174
    .line 175
    move-result v14

    .line 176
    if-eqz v14, :cond_3

    .line 177
    .line 178
    invoke-virtual {v13}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    const/4 v9, 0x1

    .line 182
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 183
    .line 184
    .line 185
    move-result-wide v14

    .line 186
    iget-boolean v10, v0, LG8/f;->b:Z

    .line 187
    .line 188
    invoke-virtual {v2, v13, v14, v15, v10}, LG8/x;->j(Lcom/apple/android/music/model/BasePlaybackItem;JZ)Z

    .line 189
    .line 190
    .line 191
    move-result v10

    .line 192
    if-eqz v10, :cond_4

    .line 193
    .line 194
    invoke-virtual {v2, v13, v11}, LG8/x;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/music/model/BaseContentItem;)V

    .line 195
    .line 196
    .line 197
    add-int/lit8 v8, v8, 0x1

    .line 198
    .line 199
    rem-int/lit8 v10, v8, 0x32

    .line 200
    .line 201
    if-nez v10, :cond_4

    .line 202
    .line 203
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    invoke-virtual {v2, v10, v12}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 208
    .line 209
    .line 210
    const/16 v10, 0x32

    .line 211
    .line 212
    invoke-virtual {v2, v10}, LG8/x;->p(I)V

    .line 213
    .line 214
    .line 215
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_5
    const/4 v0, 0x0

    .line 219
    if-lez v8, :cond_7

    .line 220
    .line 221
    new-instance v1, Landroid/content/ContentValues;

    .line 222
    .line 223
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 227
    .line 228
    .line 229
    move-result-wide v6

    .line 230
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    const-string v7, "persistent_id"

    .line 235
    .line 236
    invoke-virtual {v1, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 237
    .line 238
    .line 239
    const-string v6, "subscription_global_id"

    .line 240
    .line 241
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    invoke-virtual {v1, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    const-string v6, "title"

    .line 249
    .line 250
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-virtual {v1, v6, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    const-string v5, "track_count"

    .line 266
    .line 267
    invoke-virtual {v1, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 268
    .line 269
    .line 270
    sget-object v4, LG8/A;->DOWNLOADING:LG8/A;

    .line 271
    .line 272
    invoke-virtual {v4}, LG8/A;->a()I

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    const-string v5, "download_state"

    .line 281
    .line 282
    invoke-virtual {v1, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 283
    .line 284
    .line 285
    const-string v4, "artwork_token"

    .line 286
    .line 287
    const-string v5, ""

    .line 288
    .line 289
    invoke-virtual {v1, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    const-string v5, "downloadable_playlist"

    .line 297
    .line 298
    invoke-virtual {v4, v5, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-virtual {v2, v0, v12}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 306
    .line 307
    .line 308
    const/16 v10, 0x32

    .line 309
    .line 310
    rem-int/2addr v8, v10

    .line 311
    if-lez v8, :cond_6

    .line 312
    .line 313
    invoke-virtual {v2, v8}, LG8/x;->p(I)V

    .line 314
    .line 315
    .line 316
    :cond_6
    invoke-virtual {v2, v11}, LG8/x;->l(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 317
    .line 318
    .line 319
    goto :goto_3

    .line 320
    :cond_7
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    invoke-virtual {v2, v1, v12}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 325
    .line 326
    .line 327
    if-lez v8, :cond_8

    .line 328
    .line 329
    const/16 v10, 0x32

    .line 330
    .line 331
    rem-int/2addr v8, v10

    .line 332
    if-lez v8, :cond_b

    .line 333
    .line 334
    invoke-virtual {v2, v8}, LG8/x;->p(I)V

    .line 335
    .line 336
    .line 337
    goto :goto_3

    .line 338
    :cond_8
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    if-eqz v1, :cond_9

    .line 343
    .line 344
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    const-string v4, "SELECT * FROM  downloadable_item "

    .line 349
    .line 350
    invoke-virtual {v1, v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    :cond_9
    if-eqz v0, :cond_a

    .line 355
    .line 356
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 357
    .line 358
    .line 359
    move-result v0

    .line 360
    goto :goto_2

    .line 361
    :cond_a
    move v0, v12

    .line 362
    :goto_2
    if-nez v0, :cond_b

    .line 363
    .line 364
    invoke-virtual {v2, v12}, LG8/x;->p(I)V

    .line 365
    .line 366
    .line 367
    :cond_b
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/d;->release()V

    .line 368
    .line 369
    .line 370
    if-eqz v9, :cond_c

    .line 371
    .line 372
    invoke-virtual {v2}, LG8/x;->m()V

    .line 373
    .line 374
    .line 375
    :cond_c
    return-void

    .line 376
    :cond_d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    const-string v1, "addDownloadablePlaylist ERROR invalid collection EntityType "

    .line 379
    .line 380
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    invoke-virtual {v2, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    return-void

    .line 394
    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 395
    .line 396
    const-string v3, "addDownloadablePlaylist ERROR invalid collection results type "

    .line 397
    .line 398
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-virtual {v2, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    return-void

    .line 412
    :cond_f
    const-string v0, "addDownloadablePlaylist ERROR DB is not open"

    .line 413
    .line 414
    invoke-virtual {v2, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    return-void
.end method
