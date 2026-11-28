.class public final Lp9/j;
.super Landroidx/room/x;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lp9/j;->a:Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;

    .line 2
    .line 3
    const-string p1, "42b610f1f5587bba8be0c92991b3219a"

    .line 4
    .line 5
    const/4 v0, 0x5

    .line 6
    const-string v1, "eac697c005f5bee97e6bf50de12f65db"

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Landroidx/room/x;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final createAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `cached_entity` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `data` TEXT, `dataSize` INTEGER, `customPath` TEXT, PRIMARY KEY(`id`, `type`))"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_cached_entity_customPath` ON `cached_entity` (`customPath`)"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TABLE IF NOT EXISTS `cached_recommendation` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `parentId` TEXT NOT NULL, `index` INTEGER NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `parentExpiration` INTEGER, `parentMeta` TEXT, `data` TEXT, `dataSize` INTEGER, PRIMARY KEY(`id`, `type`, `parentId`))"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_cached_recommendation_parentId` ON `cached_recommendation` (`parentId`)"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 27
    .line 28
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'eac697c005f5bee97e6bf50de12f65db\')"

    .line 32
    .line 33
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final dropAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `cached_entity`"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE IF EXISTS `cached_recommendation`"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onCreate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onOpen(Lo5/a;)V
    .locals 1

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lp9/j;->a:Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/room/w;->internalInitInvalidationTracker(Lo5/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onPostMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPreMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lue/a;->g(Lo5/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onValidateSchema(Lo5/a;)Landroidx/room/x$a;
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "connection"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Lj5/j$a;

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    const/4 v3, 0x1

    .line 17
    const-string v4, "id"

    .line 18
    .line 19
    const-string v5, "TEXT"

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v8, 0x1

    .line 23
    invoke-direct/range {v2 .. v8}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 24
    .line 25
    .line 26
    const-string v3, "id"

    .line 27
    .line 28
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance v4, Lj5/j$a;

    .line 32
    .line 33
    const/4 v9, 0x1

    .line 34
    const/4 v5, 0x2

    .line 35
    const-string v6, "type"

    .line 36
    .line 37
    const-string v7, "TEXT"

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v10, 0x1

    .line 41
    invoke-direct/range {v4 .. v10}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 42
    .line 43
    .line 44
    const-string v2, "type"

    .line 45
    .line 46
    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    new-instance v5, Lj5/j$a;

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const-string v7, "urlParamsHash"

    .line 53
    .line 54
    const-string v8, "INTEGER"

    .line 55
    .line 56
    const/4 v9, 0x0

    .line 57
    const/4 v11, 0x1

    .line 58
    invoke-direct/range {v5 .. v11}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 59
    .line 60
    .line 61
    const-string v4, "urlParamsHash"

    .line 62
    .line 63
    invoke-interface {v1, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    new-instance v6, Lj5/j$a;

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    const/4 v7, 0x0

    .line 70
    const-string v8, "expiration"

    .line 71
    .line 72
    const-string v9, "INTEGER"

    .line 73
    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v12, 0x1

    .line 76
    invoke-direct/range {v6 .. v12}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 77
    .line 78
    .line 79
    const-string v5, "expiration"

    .line 80
    .line 81
    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    new-instance v7, Lj5/j$a;

    .line 85
    .line 86
    const/4 v12, 0x0

    .line 87
    const/4 v8, 0x0

    .line 88
    const-string v9, "data"

    .line 89
    .line 90
    const-string v10, "TEXT"

    .line 91
    .line 92
    const/4 v11, 0x0

    .line 93
    const/4 v13, 0x1

    .line 94
    invoke-direct/range {v7 .. v13}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 95
    .line 96
    .line 97
    const-string v6, "data"

    .line 98
    .line 99
    invoke-interface {v1, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    new-instance v8, Lj5/j$a;

    .line 103
    .line 104
    const/4 v13, 0x0

    .line 105
    const/4 v9, 0x0

    .line 106
    const-string v10, "dataSize"

    .line 107
    .line 108
    const-string v11, "INTEGER"

    .line 109
    .line 110
    const/4 v12, 0x0

    .line 111
    const/4 v14, 0x1

    .line 112
    invoke-direct/range {v8 .. v14}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 113
    .line 114
    .line 115
    const-string v7, "dataSize"

    .line 116
    .line 117
    invoke-interface {v1, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    new-instance v9, Lj5/j$a;

    .line 121
    .line 122
    const/4 v14, 0x0

    .line 123
    const/4 v10, 0x0

    .line 124
    const-string v11, "customPath"

    .line 125
    .line 126
    const-string v12, "TEXT"

    .line 127
    .line 128
    const/4 v13, 0x0

    .line 129
    const/4 v15, 0x1

    .line 130
    invoke-direct/range {v9 .. v15}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 131
    .line 132
    .line 133
    const-string v8, "customPath"

    .line 134
    .line 135
    invoke-interface {v1, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    new-instance v9, Ljava/util/LinkedHashSet;

    .line 139
    .line 140
    invoke-direct {v9}, Ljava/util/LinkedHashSet;-><init>()V

    .line 141
    .line 142
    .line 143
    new-instance v10, Ljava/util/LinkedHashSet;

    .line 144
    .line 145
    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    .line 146
    .line 147
    .line 148
    new-instance v11, Lj5/j$d;

    .line 149
    .line 150
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    const-string v12, "ASC"

    .line 155
    .line 156
    invoke-static {v12}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v13

    .line 160
    const-string v14, "index_cached_entity_customPath"

    .line 161
    .line 162
    const/4 v15, 0x0

    .line 163
    invoke-direct {v11, v14, v15, v8, v13}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v10, v11}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    new-instance v8, Lj5/j;

    .line 170
    .line 171
    const-string v11, "cached_entity"

    .line 172
    .line 173
    invoke-direct {v8, v11, v1, v9, v10}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 174
    .line 175
    .line 176
    invoke-static {v11, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v8, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v9

    .line 184
    const-string v10, "\n Found:\n"

    .line 185
    .line 186
    if-nez v9, :cond_0

    .line 187
    .line 188
    new-instance v0, Landroidx/room/x$a;

    .line 189
    .line 190
    new-instance v2, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    const-string v3, "cached_entity(com.apple.android.music.mediaapi.cache.CachedEntity).\n Expected:\n"

    .line 193
    .line 194
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-direct {v0, v15, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 211
    .line 212
    .line 213
    return-object v0

    .line 214
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 215
    .line 216
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 217
    .line 218
    .line 219
    new-instance v16, Lj5/j$a;

    .line 220
    .line 221
    const/16 v21, 0x1

    .line 222
    .line 223
    const/16 v17, 0x1

    .line 224
    .line 225
    const-string v18, "id"

    .line 226
    .line 227
    const-string v19, "TEXT"

    .line 228
    .line 229
    const/16 v20, 0x0

    .line 230
    .line 231
    const/16 v22, 0x1

    .line 232
    .line 233
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v8, v16

    .line 237
    .line 238
    invoke-interface {v1, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    new-instance v16, Lj5/j$a;

    .line 242
    .line 243
    const/16 v17, 0x2

    .line 244
    .line 245
    const-string v18, "type"

    .line 246
    .line 247
    const-string v19, "TEXT"

    .line 248
    .line 249
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v3, v16

    .line 253
    .line 254
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    new-instance v16, Lj5/j$a;

    .line 258
    .line 259
    const/16 v17, 0x3

    .line 260
    .line 261
    const-string v18, "parentId"

    .line 262
    .line 263
    const-string v19, "TEXT"

    .line 264
    .line 265
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 266
    .line 267
    .line 268
    move-object/from16 v2, v16

    .line 269
    .line 270
    const-string v3, "parentId"

    .line 271
    .line 272
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    new-instance v16, Lj5/j$a;

    .line 276
    .line 277
    const/16 v17, 0x0

    .line 278
    .line 279
    const-string v18, "index"

    .line 280
    .line 281
    const-string v19, "INTEGER"

    .line 282
    .line 283
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 284
    .line 285
    .line 286
    move-object/from16 v2, v16

    .line 287
    .line 288
    const-string v8, "index"

    .line 289
    .line 290
    invoke-interface {v1, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    new-instance v16, Lj5/j$a;

    .line 294
    .line 295
    const-string v18, "urlParamsHash"

    .line 296
    .line 297
    const-string v19, "INTEGER"

    .line 298
    .line 299
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 300
    .line 301
    .line 302
    move-object/from16 v2, v16

    .line 303
    .line 304
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    new-instance v16, Lj5/j$a;

    .line 308
    .line 309
    const/16 v21, 0x0

    .line 310
    .line 311
    const-string v18, "expiration"

    .line 312
    .line 313
    const-string v19, "INTEGER"

    .line 314
    .line 315
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 316
    .line 317
    .line 318
    move-object/from16 v2, v16

    .line 319
    .line 320
    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    new-instance v16, Lj5/j$a;

    .line 324
    .line 325
    const-string v18, "parentExpiration"

    .line 326
    .line 327
    const-string v19, "INTEGER"

    .line 328
    .line 329
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 330
    .line 331
    .line 332
    move-object/from16 v2, v16

    .line 333
    .line 334
    const-string v4, "parentExpiration"

    .line 335
    .line 336
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    new-instance v16, Lj5/j$a;

    .line 340
    .line 341
    const-string v18, "parentMeta"

    .line 342
    .line 343
    const-string v19, "TEXT"

    .line 344
    .line 345
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 346
    .line 347
    .line 348
    move-object/from16 v2, v16

    .line 349
    .line 350
    const-string v4, "parentMeta"

    .line 351
    .line 352
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    new-instance v16, Lj5/j$a;

    .line 356
    .line 357
    const-string v18, "data"

    .line 358
    .line 359
    const-string v19, "TEXT"

    .line 360
    .line 361
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 362
    .line 363
    .line 364
    move-object/from16 v2, v16

    .line 365
    .line 366
    invoke-interface {v1, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    new-instance v16, Lj5/j$a;

    .line 370
    .line 371
    const-string v18, "dataSize"

    .line 372
    .line 373
    const-string v19, "INTEGER"

    .line 374
    .line 375
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 376
    .line 377
    .line 378
    move-object/from16 v2, v16

    .line 379
    .line 380
    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 384
    .line 385
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 386
    .line 387
    .line 388
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 389
    .line 390
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 391
    .line 392
    .line 393
    new-instance v5, Lj5/j$d;

    .line 394
    .line 395
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    invoke-static {v12}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v6

    .line 403
    const-string v7, "index_cached_recommendation_parentId"

    .line 404
    .line 405
    invoke-direct {v5, v7, v15, v3, v6}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 406
    .line 407
    .line 408
    invoke-interface {v4, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    new-instance v3, Lj5/j;

    .line 412
    .line 413
    const-string v5, "cached_recommendation"

    .line 414
    .line 415
    invoke-direct {v3, v5, v1, v2, v4}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 416
    .line 417
    .line 418
    invoke-static {v5, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-virtual {v3, v0}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    if-nez v1, :cond_1

    .line 427
    .line 428
    new-instance v1, Landroidx/room/x$a;

    .line 429
    .line 430
    new-instance v2, Ljava/lang/StringBuilder;

    .line 431
    .line 432
    const-string v4, "cached_recommendation(com.apple.android.music.mediaapi.cache.CachedRecommendation).\n Expected:\n"

    .line 433
    .line 434
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    invoke-direct {v1, v15, v0}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 451
    .line 452
    .line 453
    return-object v1

    .line 454
    :cond_1
    new-instance v0, Landroidx/room/x$a;

    .line 455
    .line 456
    const/4 v1, 0x1

    .line 457
    const/4 v2, 0x0

    .line 458
    invoke-direct {v0, v1, v2}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 459
    .line 460
    .line 461
    return-object v0
.end method
