.class public final synthetic LG8/j;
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
    iput-object p1, p0, LG8/j;->a:LG8/x;

    .line 5
    .line 6
    iput-boolean p2, p0, LG8/j;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LG8/j;->c:Lcom/apple/android/music/model/BaseContentItem;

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
    iget-object v2, v0, LG8/j;->a:LG8/x;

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
    if-eqz v3, :cond_b

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 25
    .line 26
    .line 27
    instance-of v3, v1, Lcom/apple/android/medialibrary/results/d;

    .line 28
    .line 29
    if-eqz v3, :cond_a

    .line 30
    .line 31
    check-cast v1, Lcom/apple/android/medialibrary/results/d;

    .line 32
    .line 33
    iget-object v3, v1, Lcom/apple/android/medialibrary/results/d;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    instance-of v4, v3, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 36
    .line 37
    if-eqz v4, :cond_9

    .line 38
    .line 39
    iget-object v4, v1, Lcom/apple/android/medialibrary/results/d;->g:Lcom/apple/android/medialibrary/results/l;

    .line 40
    .line 41
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    invoke-static {}, Lja/U;->c()Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    new-instance v7, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    const/4 v9, 0x0

    .line 55
    const/4 v10, 0x0

    .line 56
    const/4 v11, 0x0

    .line 57
    :goto_0
    const/4 v12, 0x1

    .line 58
    iget-object v13, v0, LG8/j;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 59
    .line 60
    if-ge v9, v5, :cond_4

    .line 61
    .line 62
    invoke-virtual {v4, v9}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 63
    .line 64
    .line 65
    move-result-object v14

    .line 66
    if-eqz v14, :cond_2

    .line 67
    .line 68
    check-cast v14, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 69
    .line 70
    invoke-virtual {v14}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v15

    .line 74
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 78
    .line 79
    .line 80
    move-result v15

    .line 81
    if-nez v15, :cond_1

    .line 82
    .line 83
    invoke-virtual {v14}, Lcom/apple/android/music/model/BasePlaybackItem;->isAvailable()Z

    .line 84
    .line 85
    .line 86
    move-result v15

    .line 87
    if-eqz v15, :cond_1

    .line 88
    .line 89
    if-nez v6, :cond_0

    .line 90
    .line 91
    invoke-virtual {v14}, Lcom/apple/android/music/model/BasePlaybackItem;->isExplicit()Z

    .line 92
    .line 93
    .line 94
    move-result v15

    .line 95
    if-eqz v15, :cond_0

    .line 96
    .line 97
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move v11, v12

    .line 101
    :cond_0
    move v15, v9

    .line 102
    const-wide/16 v8, 0x0

    .line 103
    .line 104
    iget-boolean v12, v0, LG8/j;->b:Z

    .line 105
    .line 106
    invoke-virtual {v2, v14, v8, v9, v12}, LG8/x;->j(Lcom/apple/android/music/model/BasePlaybackItem;JZ)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_3

    .line 111
    .line 112
    invoke-virtual {v2, v14, v13}, LG8/x;->n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/music/model/BaseContentItem;)V

    .line 113
    .line 114
    .line 115
    add-int/lit8 v10, v10, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    move v15, v9

    .line 119
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {v14}, Lcom/apple/android/music/model/BasePlaybackItem;->isAvailable()Z

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    move v15, v9

    .line 127
    :cond_3
    :goto_1
    add-int/lit8 v9, v15, 0x1

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    sget-object v0, Ln9/d;->d:Ln9/d;

    .line 131
    .line 132
    if-nez v0, :cond_5

    .line 133
    .line 134
    new-instance v0, Ln9/d;

    .line 135
    .line 136
    invoke-direct {v0}, Ln9/d;-><init>()V

    .line 137
    .line 138
    .line 139
    sput-object v0, Ln9/d;->d:Ln9/d;

    .line 140
    .line 141
    :cond_5
    sget-object v0, Ln9/d;->d:Ln9/d;

    .line 142
    .line 143
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    sget-object v5, Lo9/g;->DOWNLOAD:Lo9/g;

    .line 147
    .line 148
    invoke-virtual {v0, v7, v5}, Ln9/d;->d(Ljava/util/List;Lo9/g;)V

    .line 149
    .line 150
    .line 151
    check-cast v3, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 160
    .line 161
    .line 162
    if-lez v10, :cond_6

    .line 163
    .line 164
    new-instance v0, Landroid/content/ContentValues;

    .line 165
    .line 166
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 170
    .line 171
    .line 172
    move-result-wide v5

    .line 173
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    const-string v6, "persistent_id"

    .line 178
    .line 179
    invoke-virtual {v0, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 180
    .line 181
    .line 182
    const-string v5, "store_id"

    .line 183
    .line 184
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-virtual {v0, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    const-string v5, "title"

    .line 192
    .line 193
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-virtual {v0, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    const-string v5, "artist_name"

    .line 201
    .line 202
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getArtistName()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual {v0, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    const-string v4, "track_count"

    .line 218
    .line 219
    invoke-virtual {v0, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    const-string v4, "disc_count"

    .line 227
    .line 228
    invoke-virtual {v0, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 229
    .line 230
    .line 231
    sget-object v3, LG8/A;->DOWNLOADING:LG8/A;

    .line 232
    .line 233
    invoke-virtual {v3}, LG8/A;->a()I

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    const-string v4, "download_state"

    .line 242
    .line 243
    invoke-virtual {v0, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 244
    .line 245
    .line 246
    const-string v3, "artwork_token"

    .line 247
    .line 248
    const-string v4, ""

    .line 249
    .line 250
    invoke-virtual {v0, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    const-string v4, "downloadable_album"

    .line 258
    .line 259
    const/4 v5, 0x0

    .line 260
    invoke-virtual {v3, v4, v5, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    const/4 v3, 0x0

    .line 268
    invoke-virtual {v2, v0, v3}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v10}, LG8/x;->p(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v13}, LG8/x;->l(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 275
    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_6
    const/4 v3, 0x0

    .line 279
    invoke-virtual {v2}, LG8/x;->h()I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-nez v0, :cond_7

    .line 284
    .line 285
    invoke-virtual {v2, v3}, LG8/x;->p(I)V

    .line 286
    .line 287
    .line 288
    :cond_7
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/d;->release()V

    .line 289
    .line 290
    .line 291
    if-eqz v11, :cond_8

    .line 292
    .line 293
    invoke-virtual {v2}, LG8/x;->m()V

    .line 294
    .line 295
    .line 296
    :cond_8
    return-void

    .line 297
    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 298
    .line 299
    const-string v1, "addDownloadableAlbum ERROR invalid collection EntityType "

    .line 300
    .line 301
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {v2, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :cond_a
    const-string v0, "addDownloadableAlbum ERROR invalid collection results type"

    .line 316
    .line 317
    invoke-virtual {v2, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :cond_b
    const-string v0, "addDownloadableAlbum ERROR writeDatabase is not open"

    .line 322
    .line 323
    invoke-virtual {v2, v0}, LG8/x;->k(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    return-void
.end method
