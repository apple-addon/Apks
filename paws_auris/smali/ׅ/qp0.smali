.class public final Lׅ/qp0;
.super Lׅ/uh;
.source "_"


# instance fields
.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/qp0;->K:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final A0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 31

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "ALTER TABLE "

    .line 4
    .line 5
    const-string v2, "artists"

    .line 6
    .line 7
    const-string v3, " ADD COLUMN "

    .line 8
    .line 9
    const-string v4, "is_unsplit"

    .line 10
    .line 11
    const-string v5, " INTEGER NOT NULL DEFAULT 0"

    .line 12
    .line 13
    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v2, "album_artists"

    .line 21
    .line 22
    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v2, "composers"

    .line 30
    .line 31
    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v9, "artist_id INTEGER NOT NULL"

    .line 39
    .line 40
    const-string v10, ")"

    .line 41
    .line 42
    const-string v4, "CREATE TABLE "

    .line 43
    .line 44
    const-string v5, "multi_artists"

    .line 45
    .line 46
    const-string v6, " ("

    .line 47
    .line 48
    const-string v7, "_id INTEGER PRIMARY KEY,"

    .line 49
    .line 50
    const-string v8, "file_id INTEGER NOT NULL,"

    .line 51
    .line 52
    filled-new-array/range {v4 .. v10}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v9, "album_artist_id INTEGER NOT NULL"

    .line 60
    .line 61
    const-string v10, ")"

    .line 62
    .line 63
    const-string v4, "CREATE TABLE "

    .line 64
    .line 65
    const-string v5, "multi_album_artists"

    .line 66
    .line 67
    const-string v6, " ("

    .line 68
    .line 69
    const-string v7, "_id INTEGER PRIMARY KEY,"

    .line 70
    .line 71
    const-string v8, "file_id INTEGER NOT NULL,"

    .line 72
    .line 73
    filled-new-array/range {v4 .. v10}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v9, "composer_id INTEGER NOT NULL"

    .line 81
    .line 82
    const-string v10, ")"

    .line 83
    .line 84
    const-string v4, "CREATE TABLE "

    .line 85
    .line 86
    const-string v5, "multi_composers"

    .line 87
    .line 88
    const-string v6, " ("

    .line 89
    .line 90
    const-string v7, "_id INTEGER PRIMARY KEY,"

    .line 91
    .line 92
    const-string v8, "file_id INTEGER NOT NULL,"

    .line 93
    .line 94
    filled-new-array/range {v4 .. v10}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v2, "(file_id, artist_id)"

    .line 102
    .line 103
    const-string v4, "CREATE UNIQUE INDEX IF NOT EXISTS "

    .line 104
    .line 105
    const-string v5, "multi_artists_index on "

    .line 106
    .line 107
    const-string v6, "multi_artists"

    .line 108
    .line 109
    filled-new-array {v4, v5, v6, v2}, [Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string v2, "(file_id, album_artist_id)"

    .line 117
    .line 118
    const-string v5, "multi_album_artists_index on "

    .line 119
    .line 120
    const-string v7, "multi_album_artists"

    .line 121
    .line 122
    filled-new-array {v4, v5, v7, v2}, [Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const-string v2, "(file_id, composer_id)"

    .line 130
    .line 131
    const-string v5, "multi_composers_index on "

    .line 132
    .line 133
    const-string v8, "multi_composers"

    .line 134
    .line 135
    filled-new-array {v4, v5, v8, v2}, [Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v2, "DELETE FROM "

    .line 143
    .line 144
    filled-new-array {v2, v6}, [Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-static {v0, v4}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const-string v18, " AND "

    .line 152
    .line 153
    const-string v19, "file_type!=23"

    .line 154
    .line 155
    const-string v9, "INSERT INTO "

    .line 156
    .line 157
    const-string v10, "multi_artists"

    .line 158
    .line 159
    const-string v11, "(file_id, artist_id) "

    .line 160
    .line 161
    const-string v12, "SELECT "

    .line 162
    .line 163
    const-string v13, "_id, artist_id"

    .line 164
    .line 165
    const-string v14, " FROM "

    .line 166
    .line 167
    const-string v15, "folder_files"

    .line 168
    .line 169
    const-string v16, " WHERE "

    .line 170
    .line 171
    const-string v17, "artist_id IS NOT NULL"

    .line 172
    .line 173
    filled-new-array/range {v9 .. v19}, [Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-static {v0, v4}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    filled-new-array {v2, v7}, [Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-static {v0, v4}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    const-string v18, " AND "

    .line 188
    .line 189
    const-string v19, "file_type!=23"

    .line 190
    .line 191
    const-string v9, "INSERT INTO "

    .line 192
    .line 193
    const-string v10, "multi_album_artists"

    .line 194
    .line 195
    const-string v11, "(file_id, album_artist_id) "

    .line 196
    .line 197
    const-string v12, "SELECT "

    .line 198
    .line 199
    const-string v13, "_id, album_artist_id"

    .line 200
    .line 201
    const-string v14, " FROM "

    .line 202
    .line 203
    const-string v15, "folder_files"

    .line 204
    .line 205
    const-string v16, " WHERE "

    .line 206
    .line 207
    const-string v17, "album_artist_id IS NOT NULL"

    .line 208
    .line 209
    filled-new-array/range {v9 .. v19}, [Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    invoke-static {v0, v4}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    filled-new-array {v2, v8}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const-string v13, " AND "

    .line 224
    .line 225
    const-string v14, "file_type!=23"

    .line 226
    .line 227
    const-string v4, "INSERT INTO "

    .line 228
    .line 229
    const-string v5, "multi_composers"

    .line 230
    .line 231
    const-string v6, "(file_id, composer_id) "

    .line 232
    .line 233
    const-string v7, "SELECT "

    .line 234
    .line 235
    const-string v8, "_id, composer_id"

    .line 236
    .line 237
    const-string v9, " FROM "

    .line 238
    .line 239
    const-string v10, "folder_files"

    .line 240
    .line 241
    const-string v11, " WHERE "

    .line 242
    .line 243
    const-string v12, "composer_id IS NOT NULL"

    .line 244
    .line 245
    filled-new-array/range {v4 .. v14}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    const-string v2, "DROP TRIGGER IF EXISTS "

    .line 253
    .line 254
    const-string v4, "folder_files_trigger"

    .line 255
    .line 256
    filled-new-array {v2, v4}, [Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    const-string v29, " WHERE file_id = old._id;"

    .line 264
    .line 265
    const-string v30, "END"

    .line 266
    .line 267
    const-string v4, "CREATE TRIGGER "

    .line 268
    .line 269
    const-string v5, "folder_files_trigger"

    .line 270
    .line 271
    const-string v6, " BEFORE DELETE ON "

    .line 272
    .line 273
    const-string v7, "folder_files"

    .line 274
    .line 275
    const-string v8, " BEGIN "

    .line 276
    .line 277
    const-string v9, "DELETE FROM "

    .line 278
    .line 279
    const-string v10, "queue"

    .line 280
    .line 281
    const-string v11, " WHERE folder_file_id = old._id;"

    .line 282
    .line 283
    const-string v12, "DELETE FROM "

    .line 284
    .line 285
    const-string v13, "genre_entries"

    .line 286
    .line 287
    const-string v14, " WHERE folder_file_id = old._id;"

    .line 288
    .line 289
    const-string v15, "DELETE FROM "

    .line 290
    .line 291
    const-string v16, "eq_preset_songs"

    .line 292
    .line 293
    const-string v17, " WHERE file_id = old._id;"

    .line 294
    .line 295
    const-string v18, "DELETE FROM "

    .line 296
    .line 297
    const-string v19, "bookmarks"

    .line 298
    .line 299
    const-string v20, " WHERE folder_file_id = old._id;"

    .line 300
    .line 301
    const-string v21, "DELETE FROM "

    .line 302
    .line 303
    const-string v22, "multi_artists"

    .line 304
    .line 305
    const-string v23, " WHERE file_id = old._id;"

    .line 306
    .line 307
    const-string v24, "DELETE FROM "

    .line 308
    .line 309
    const-string v25, "multi_album_artists"

    .line 310
    .line 311
    const-string v26, " WHERE file_id = old._id;"

    .line 312
    .line 313
    const-string v27, "DELETE FROM "

    .line 314
    .line 315
    const-string v28, "multi_composers"

    .line 316
    .line 317
    filled-new-array/range {v4 .. v30}, [Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-static {v0, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    const-string v2, "replay_gain"

    .line 325
    .line 326
    const-string v4, " TEXT"

    .line 327
    .line 328
    const-string v5, "folder_files"

    .line 329
    .line 330
    filled-new-array {v1, v5, v3, v2, v4}, [Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    return-void
.end method

.method private final B0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 4

    .line 1
    const-string p2, "DELETE FROM "

    .line 2
    .line 3
    const-string p3, "multi_artists"

    .line 4
    .line 5
    const-string v0, " WHERE file_id=0"

    .line 6
    .line 7
    filled-new-array {p2, p3, v0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p1, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "multi_album_artists"

    .line 15
    .line 16
    filled-new-array {p2, v1, v0}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {p1, v2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "multi_composers"

    .line 24
    .line 25
    filled-new-array {p2, v2, v0}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string p2, "multi_artists_artist_id_index on "

    .line 33
    .line 34
    const-string v0, "(artist_id)"

    .line 35
    .line 36
    const-string v3, "CREATE INDEX IF NOT EXISTS "

    .line 37
    .line 38
    filled-new-array {v3, p2, p3, v0}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string p2, "multi_album_artists_album_artist_id_index on "

    .line 46
    .line 47
    const-string p3, "(album_artist_id)"

    .line 48
    .line 49
    filled-new-array {v3, p2, v1, p3}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p2, "multi_composers_composer_id_index on "

    .line 57
    .line 58
    const-string p3, "(composer_id)"

    .line 59
    .line 60
    filled-new-array {v3, p2, v2, p3}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string p2, "played_fully_at"

    .line 68
    .line 69
    const-string p3, " INTEGER NOT NULL DEFAULT 0"

    .line 70
    .line 71
    const-string v0, "ALTER TABLE "

    .line 72
    .line 73
    const-string v1, "folder_files"

    .line 74
    .line 75
    const-string v2, " ADD COLUMN "

    .line 76
    .line 77
    filled-new-array {v0, v1, v2, p2, p3}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string p2, "UPDATE "

    .line 85
    .line 86
    const-string p3, " SET played_fully_at=played_at"

    .line 87
    .line 88
    filled-new-array {p2, v1, p3}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string p2, "folder_files_played_at on "

    .line 96
    .line 97
    const-string p3, "(played_at)"

    .line 98
    .line 99
    filled-new-array {v3, p2, v1, p3}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string p2, "folder_files_played_fully_at on "

    .line 107
    .line 108
    const-string p3, "(played_fully_at)"

    .line 109
    .line 110
    filled-new-array {v3, p2, v1, p3}, [Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method private final C0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 9

    .line 1
    const-string p2, "eq_presets.data_blob"

    .line 2
    .line 3
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const-string p3, "ALTER TABLE "

    .line 8
    .line 9
    const-string v0, "eq_presets"

    .line 10
    .line 11
    const-string v1, " ADD COLUMN "

    .line 12
    .line 13
    const-string v2, " BLOB"

    .line 14
    .line 15
    filled-new-array {p3, v0, v1, p2, v2}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p2, "parametric"

    .line 23
    .line 24
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    const-string v3, " INTEGER NOT NULL DEFAULT 0"

    .line 29
    .line 30
    filled-new-array {p3, v0, v1, p2, v3}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p2, "sort"

    .line 38
    .line 39
    filled-new-array {p3, v0, v1, p2, v3}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p2, "updated_at"

    .line 47
    .line 48
    filled-new-array {p3, v0, v1, p2, v3}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string p2, "share_blob_updated_at"

    .line 56
    .line 57
    const-string v3, " INTEGER NOT NULL DEFAULT -1"

    .line 58
    .line 59
    filled-new-array {p3, v0, v1, p2, v3}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p2, "share_blob"

    .line 67
    .line 68
    filled-new-array {p3, v0, v1, p2, v2}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string p2, "UPDATE "

    .line 76
    .line 77
    const-string p3, " SET updated_at=strftime(\'%s\',\'now\')"

    .line 78
    .line 79
    filled-new-array {p2, v0, p3}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p2, "DROP TRIGGER IF EXISTS "

    .line 87
    .line 88
    const-string p3, "eq_presets_updated_at"

    .line 89
    .line 90
    filled-new-array {p2, p3}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string v7, " UPDATE eq_presets SET updated_at=strftime(\'%s\',\'now\') WHERE _id=old._id; "

    .line 98
    .line 99
    const-string v8, " END "

    .line 100
    .line 101
    const-string v0, "CREATE TRIGGER "

    .line 102
    .line 103
    const-string v1, "eq_presets_updated_at"

    .line 104
    .line 105
    const-string v2, " AFTER UPDATE OF "

    .line 106
    .line 107
    const-string v3, "name, _data, data_blob, parametric"

    .line 108
    .line 109
    const-string v4, " ON "

    .line 110
    .line 111
    const-string v5, "eq_presets"

    .line 112
    .line 113
    const-string v6, " BEGIN "

    .line 114
    .line 115
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string v4, "eq_presets"

    .line 123
    .line 124
    const-string v5, "(name, parametric)"

    .line 125
    .line 126
    const-string v0, "CREATE INDEX IF NOT EXISTS "

    .line 127
    .line 128
    const-string v1, "eq_presets"

    .line 129
    .line 130
    const-string v2, "_name_parametric"

    .line 131
    .line 132
    const-string v3, " on "

    .line 133
    .line 134
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method private final D0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 9

    .line 1
    const-string p2, "DROP INDEX "

    .line 2
    .line 3
    const-string p3, "queue_shuffle_order"

    .line 4
    .line 5
    filled-new-array {p2, p3}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v7, "sort"

    .line 13
    .line 14
    const-string v8, ")"

    .line 15
    .line 16
    const-string v0, "CREATE INDEX "

    .line 17
    .line 18
    const-string v1, "queue_shuffle_order"

    .line 19
    .line 20
    const-string v2, " ON "

    .line 21
    .line 22
    const-string v3, "queue"

    .line 23
    .line 24
    const-string v4, "("

    .line 25
    .line 26
    const-string v5, "shuffle_order"

    .line 27
    .line 28
    const-string v6, ","

    .line 29
    .line 30
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p2, "album_artists.played_at"

    .line 38
    .line 39
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    const-string v8, ")"

    .line 44
    .line 45
    const-string v0, "CREATE INDEX "

    .line 46
    .line 47
    const-string v1, "album_artists"

    .line 48
    .line 49
    const-string v2, "_"

    .line 50
    .line 51
    const-string v3, "played_at"

    .line 52
    .line 53
    const-string v4, " ON "

    .line 54
    .line 55
    const-string v5, "album_artists"

    .line 56
    .line 57
    const-string v6, "("

    .line 58
    .line 59
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p2, "albums.played_at"

    .line 67
    .line 68
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    const-string v8, ")"

    .line 73
    .line 74
    const-string v0, "CREATE INDEX "

    .line 75
    .line 76
    const-string v1, "albums"

    .line 77
    .line 78
    const-string v2, "_"

    .line 79
    .line 80
    const-string v3, "played_at"

    .line 81
    .line 82
    const-string v4, " ON "

    .line 83
    .line 84
    const-string v5, "albums"

    .line 85
    .line 86
    const-string v6, "("

    .line 87
    .line 88
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string p2, "artist_albums.played_at"

    .line 96
    .line 97
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    const-string v8, ")"

    .line 102
    .line 103
    const-string v0, "CREATE INDEX "

    .line 104
    .line 105
    const-string v1, "artist_albums"

    .line 106
    .line 107
    const-string v2, "_"

    .line 108
    .line 109
    const-string v3, "played_at"

    .line 110
    .line 111
    const-string v4, " ON "

    .line 112
    .line 113
    const-string v5, "artist_albums"

    .line 114
    .line 115
    const-string v6, "("

    .line 116
    .line 117
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const-string p2, "artists.played_at"

    .line 125
    .line 126
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    const-string v8, ")"

    .line 131
    .line 132
    const-string v0, "CREATE INDEX "

    .line 133
    .line 134
    const-string v1, "artists"

    .line 135
    .line 136
    const-string v2, "_"

    .line 137
    .line 138
    const-string v3, "played_at"

    .line 139
    .line 140
    const-string v4, " ON "

    .line 141
    .line 142
    const-string v5, "artists"

    .line 143
    .line 144
    const-string v6, "("

    .line 145
    .line 146
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string p2, "composers.played_at"

    .line 154
    .line 155
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    const-string v8, ")"

    .line 160
    .line 161
    const-string v0, "CREATE INDEX "

    .line 162
    .line 163
    const-string v1, "composers"

    .line 164
    .line 165
    const-string v2, "_"

    .line 166
    .line 167
    const-string v3, "played_at"

    .line 168
    .line 169
    const-string v4, " ON "

    .line 170
    .line 171
    const-string v5, "composers"

    .line 172
    .line 173
    const-string v6, "("

    .line 174
    .line 175
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const-string p2, "folders.played_at"

    .line 183
    .line 184
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    const-string v8, ")"

    .line 189
    .line 190
    const-string v0, "CREATE INDEX "

    .line 191
    .line 192
    const-string v1, "folders"

    .line 193
    .line 194
    const-string v2, "_"

    .line 195
    .line 196
    const-string v3, "played_at"

    .line 197
    .line 198
    const-string v4, " ON "

    .line 199
    .line 200
    const-string v5, "folders"

    .line 201
    .line 202
    const-string v6, "("

    .line 203
    .line 204
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    const-string p2, "genres.played_at"

    .line 212
    .line 213
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    const-string v8, ")"

    .line 218
    .line 219
    const-string v0, "CREATE INDEX "

    .line 220
    .line 221
    const-string v1, "genres"

    .line 222
    .line 223
    const-string v2, "_"

    .line 224
    .line 225
    const-string v3, "played_at"

    .line 226
    .line 227
    const-string v4, " ON "

    .line 228
    .line 229
    const-string v5, "genres"

    .line 230
    .line 231
    const-string v6, "("

    .line 232
    .line 233
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    const-string p2, "playlists.played_at"

    .line 241
    .line 242
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    const-string v8, ")"

    .line 247
    .line 248
    const-string v0, "CREATE INDEX "

    .line 249
    .line 250
    const-string v1, "playlists"

    .line 251
    .line 252
    const-string v2, "_"

    .line 253
    .line 254
    const-string v3, "played_at"

    .line 255
    .line 256
    const-string v4, " ON "

    .line 257
    .line 258
    const-string v5, "playlists"

    .line 259
    .line 260
    const-string v6, "("

    .line 261
    .line 262
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    const-string p2, "years.played_at"

    .line 270
    .line 271
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    const-string v8, ")"

    .line 276
    .line 277
    const-string v0, "CREATE INDEX "

    .line 278
    .line 279
    const-string v1, "years"

    .line 280
    .line 281
    const-string v2, "_"

    .line 282
    .line 283
    const-string v3, "played_at"

    .line 284
    .line 285
    const-string v4, " ON "

    .line 286
    .line 287
    const-string v5, "years"

    .line 288
    .line 289
    const-string v6, "("

    .line 290
    .line 291
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p2

    .line 295
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    return-void
.end method

.method private final E0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 61

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "lrc_files_id"

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "ALTER TABLE"

    .line 10
    .line 11
    const-string v4, "folder_files"

    .line 12
    .line 13
    const-string v5, "ADD COLUMN "

    .line 14
    .line 15
    const-string v6, "INTEGER"

    .line 16
    .line 17
    filled-new-array {v3, v4, v5, v2, v6}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    const-string v2, "lrc_files_prio"

    .line 25
    .line 26
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const-string v8, "INTEGER NOT NULL DEFAULT 0"

    .line 31
    .line 32
    filled-new-array {v3, v4, v5, v7, v8}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    invoke-static {v0, v7}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    const-string v7, "has_lyrics_tag"

    .line 40
    .line 41
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v11

    .line 45
    const-string v12, "INTEGER"

    .line 46
    .line 47
    const-string v13, "NOT NULL DEFAULT 0"

    .line 48
    .line 49
    const-string v8, "ALTER TABLE"

    .line 50
    .line 51
    const-string v9, "folder_files"

    .line 52
    .line 53
    const-string v10, "ADD COLUMN "

    .line 54
    .line 55
    filled-new-array/range {v8 .. v13}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-static {v0, v7}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    const-string v7, "cached_lyrics_id"

    .line 63
    .line 64
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    filled-new-array {v3, v4, v5, v8, v6}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    invoke-static {v0, v8}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    const-string v8, "cached_lyrics_loading_started_at"

    .line 76
    .line 77
    invoke-static {v8}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    filled-new-array {v3, v4, v5, v9, v6}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    invoke-static {v0, v4, v1}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v0, v4, v7}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v0, v4, v2}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string v3, "file_type"

    .line 98
    .line 99
    invoke-static {v0, v4, v3}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v3, "DROP INDEX IF EXISTS"

    .line 103
    .line 104
    const-string v4, "raw_files_id"

    .line 105
    .line 106
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    const-string v3, "raw_files"

    .line 114
    .line 115
    const-string v4, "DROP TABLE IF EXISTS"

    .line 116
    .line 117
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    const-string v16, "WHERE"

    .line 125
    .line 126
    const-string v17, "0"

    .line 127
    .line 128
    const-string v9, "CREATE TABLE"

    .line 129
    .line 130
    const-string v10, "raw_files"

    .line 131
    .line 132
    const-string v11, "AS"

    .line 133
    .line 134
    const-string v12, "SELECT"

    .line 135
    .line 136
    const-string v13, "*"

    .line 137
    .line 138
    const-string v14, "FROM"

    .line 139
    .line 140
    const-string v15, "folder_files"

    .line 141
    .line 142
    filled-new-array/range {v9 .. v17}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    const-string v3, "folder_files._id"

    .line 150
    .line 151
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    const-string v15, ")"

    .line 156
    .line 157
    const-string v9, "CREATE UNIQUE INDEX"

    .line 158
    .line 159
    const-string v10, "raw_files_id"

    .line 160
    .line 161
    const-string v11, "ON"

    .line 162
    .line 163
    const-string v12, "raw_files"

    .line 164
    .line 165
    const-string v13, "("

    .line 166
    .line 167
    filled-new-array/range {v9 .. v15}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    const-string v3, "cached_lyrics"

    .line 175
    .line 176
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    const-string v3, "cached_lyrics.created_at"

    .line 184
    .line 185
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    const-string v3, "cached_lyrics.updated_at"

    .line 190
    .line 191
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v17

    .line 195
    const-string v3, "cached_lyrics.created_by_pak"

    .line 196
    .line 197
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v21

    .line 201
    const-string v3, "cached_lyrics.info_line"

    .line 202
    .line 203
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v24

    .line 207
    const-string v3, "cached_lyrics.content"

    .line 208
    .line 209
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v27

    .line 213
    const-string v28, "TEXT"

    .line 214
    .line 215
    const-string v29, ")"

    .line 216
    .line 217
    const-string v9, "CREATE TABLE"

    .line 218
    .line 219
    const-string v10, "cached_lyrics"

    .line 220
    .line 221
    const-string v11, "("

    .line 222
    .line 223
    const-string v12, "_id INTEGER PRIMARY KEY,"

    .line 224
    .line 225
    const-string v14, "INTEGER"

    .line 226
    .line 227
    const-string v15, "NOT NULL"

    .line 228
    .line 229
    const-string v16, ","

    .line 230
    .line 231
    const-string v18, "INTEGER"

    .line 232
    .line 233
    const-string v19, "NOT NULL"

    .line 234
    .line 235
    const-string v20, ","

    .line 236
    .line 237
    const-string v22, "TEXT"

    .line 238
    .line 239
    const-string v23, ","

    .line 240
    .line 241
    const-string v25, "TEXT"

    .line 242
    .line 243
    const-string v26, ","

    .line 244
    .line 245
    filled-new-array/range {v9 .. v29}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    const-string v3, "cached_lyrics_folder_files_trigger"

    .line 253
    .line 254
    const-string v5, "DROP TRIGGER"

    .line 255
    .line 256
    const-string v6, "IF EXISTS"

    .line 257
    .line 258
    filled-new-array {v5, v6, v3}, [Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 263
    .line 264
    .line 265
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v17

    .line 269
    invoke-static {v8}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v21

    .line 273
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v25

    .line 277
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v32

    .line 281
    invoke-static {v8}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v36

    .line 285
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v40

    .line 289
    const-string v43, ";"

    .line 290
    .line 291
    const-string v44, "END"

    .line 292
    .line 293
    const-string v9, "CREATE TRIGGER"

    .line 294
    .line 295
    const-string v10, "cached_lyrics_folder_files_trigger"

    .line 296
    .line 297
    const-string v11, "BEFORE DELETE ON"

    .line 298
    .line 299
    const-string v12, "cached_lyrics"

    .line 300
    .line 301
    const-string v13, "BEGIN"

    .line 302
    .line 303
    const-string v14, "UPDATE"

    .line 304
    .line 305
    const-string v15, "folder_files"

    .line 306
    .line 307
    const-string v16, "SET"

    .line 308
    .line 309
    const-string v18, "="

    .line 310
    .line 311
    const-string v19, "NULL"

    .line 312
    .line 313
    const-string v20, ","

    .line 314
    .line 315
    const-string v22, "="

    .line 316
    .line 317
    const-string v23, "NULL"

    .line 318
    .line 319
    const-string v24, "WHERE"

    .line 320
    .line 321
    const-string v26, "="

    .line 322
    .line 323
    const-string v27, "old._id"

    .line 324
    .line 325
    const-string v28, ";"

    .line 326
    .line 327
    const-string v29, "UPDATE"

    .line 328
    .line 329
    const-string v30, "raw_files"

    .line 330
    .line 331
    const-string v31, "SET"

    .line 332
    .line 333
    const-string v33, "="

    .line 334
    .line 335
    const-string v34, "NULL"

    .line 336
    .line 337
    const-string v35, ","

    .line 338
    .line 339
    const-string v37, "="

    .line 340
    .line 341
    const-string v38, "NULL"

    .line 342
    .line 343
    const-string v39, "WHERE"

    .line 344
    .line 345
    const-string v41, "="

    .line 346
    .line 347
    const-string v42, "old._id"

    .line 348
    .line 349
    filled-new-array/range {v9 .. v44}, [Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 354
    .line 355
    .line 356
    const-string v3, "lrc_files"

    .line 357
    .line 358
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 363
    .line 364
    .line 365
    const-string v3, "lrc_files.created_at"

    .line 366
    .line 367
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v11

    .line 371
    const-string v3, "lrc_files.updated_at"

    .line 372
    .line 373
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v15

    .line 377
    const-string v3, "lrc_files.mtime"

    .line 378
    .line 379
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v19

    .line 383
    const-string v3, "lrc_files.title"

    .line 384
    .line 385
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v23

    .line 389
    const-string v4, "lrc_files.artist"

    .line 390
    .line 391
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v26

    .line 395
    const-string v57, "lrc_files.album"

    .line 396
    .line 397
    invoke-static/range {v57 .. v57}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v29

    .line 401
    const-string v7, "lrc_files.length"

    .line 402
    .line 403
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v32

    .line 407
    const-string v58, "lrc_files.simple_filename"

    .line 408
    .line 409
    invoke-static/range {v58 .. v58}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v35

    .line 413
    const-string v59, "lrc_files.extension"

    .line 414
    .line 415
    invoke-static/range {v59 .. v59}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v39

    .line 419
    const-string v60, "lrc_files.folder_path"

    .line 420
    .line 421
    invoke-static/range {v60 .. v60}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v43

    .line 425
    const-string v7, "lrc_files.is_utf8"

    .line 426
    .line 427
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v47

    .line 431
    const-string v7, "lrc_files.tag_status"

    .line 432
    .line 433
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v52

    .line 437
    const-string v55, "DEFAULT 0"

    .line 438
    .line 439
    const-string v56, ")"

    .line 440
    .line 441
    const-string v7, "CREATE TABLE"

    .line 442
    .line 443
    const-string v8, "lrc_files"

    .line 444
    .line 445
    const-string v9, "("

    .line 446
    .line 447
    const-string v10, "_id INTEGER PRIMARY KEY,"

    .line 448
    .line 449
    const-string v12, "INTEGER"

    .line 450
    .line 451
    const-string v13, "NOT NULL"

    .line 452
    .line 453
    const-string v14, ","

    .line 454
    .line 455
    const-string v16, "INTEGER"

    .line 456
    .line 457
    const-string v17, "NOT NULL"

    .line 458
    .line 459
    const-string v18, ","

    .line 460
    .line 461
    const-string v20, "INTEGER"

    .line 462
    .line 463
    const-string v21, "NOT NULL DEFAULT 0"

    .line 464
    .line 465
    const-string v22, ","

    .line 466
    .line 467
    const-string v24, "TEXT"

    .line 468
    .line 469
    const-string v25, ","

    .line 470
    .line 471
    const-string v27, "TEXT"

    .line 472
    .line 473
    const-string v28, ","

    .line 474
    .line 475
    const-string v30, "TEXT"

    .line 476
    .line 477
    const-string v31, ","

    .line 478
    .line 479
    const-string v33, "INTEGER"

    .line 480
    .line 481
    const-string v34, ","

    .line 482
    .line 483
    const-string v36, "TEXT"

    .line 484
    .line 485
    const-string v37, "NOT NULL"

    .line 486
    .line 487
    const-string v38, ","

    .line 488
    .line 489
    const-string v40, "TEXT"

    .line 490
    .line 491
    const-string v41, "NOT NULL"

    .line 492
    .line 493
    const-string v42, ","

    .line 494
    .line 495
    const-string v44, "TEXT"

    .line 496
    .line 497
    const-string v45, "NOT NULL"

    .line 498
    .line 499
    const-string v46, ","

    .line 500
    .line 501
    const-string v48, "INTEGER"

    .line 502
    .line 503
    const-string v49, "NOT NULL"

    .line 504
    .line 505
    const-string v50, "DEFAULT 0"

    .line 506
    .line 507
    const-string v51, ","

    .line 508
    .line 509
    const-string v53, "INTEGER"

    .line 510
    .line 511
    const-string v54, "NOT NULL"

    .line 512
    .line 513
    filled-new-array/range {v7 .. v56}, [Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    invoke-static {v0, v7}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 518
    .line 519
    .line 520
    invoke-static/range {v60 .. v60}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v14

    .line 524
    invoke-static/range {v58 .. v58}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v17

    .line 528
    invoke-static/range {v59 .. v59}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v20

    .line 532
    const-string v21, "COLLATE NOCASE"

    .line 533
    .line 534
    const-string v22, ")"

    .line 535
    .line 536
    const-string v8, "CREATE UNIQUE INDEX"

    .line 537
    .line 538
    const-string v9, "IF NOT EXISTS"

    .line 539
    .line 540
    const-string v10, "lrc_files_full_path_index"

    .line 541
    .line 542
    const-string v11, "ON"

    .line 543
    .line 544
    const-string v12, "lrc_files"

    .line 545
    .line 546
    const-string v13, "("

    .line 547
    .line 548
    const-string v15, "COLLATE NOCASE"

    .line 549
    .line 550
    const-string v16, ","

    .line 551
    .line 552
    const-string v18, "COLLATE NOCASE"

    .line 553
    .line 554
    const-string v19, ","

    .line 555
    .line 556
    filled-new-array/range {v8 .. v22}, [Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v7

    .line 560
    invoke-static {v0, v7}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 561
    .line 562
    .line 563
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v14

    .line 567
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v17

    .line 571
    invoke-static/range {v57 .. v57}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v20

    .line 575
    const-string v21, "COLLATE NOCASE"

    .line 576
    .line 577
    const-string v22, ")"

    .line 578
    .line 579
    const-string v8, "CREATE INDEX"

    .line 580
    .line 581
    const-string v9, "IF NOT EXISTS"

    .line 582
    .line 583
    const-string v10, "lrc_files_title_artist_album"

    .line 584
    .line 585
    const-string v11, "ON"

    .line 586
    .line 587
    const-string v12, "lrc_files"

    .line 588
    .line 589
    const-string v13, "("

    .line 590
    .line 591
    const-string v15, "COLLATE NOCASE"

    .line 592
    .line 593
    const-string v16, ","

    .line 594
    .line 595
    const-string v18, "COLLATE NOCASE"

    .line 596
    .line 597
    const-string v19, ","

    .line 598
    .line 599
    filled-new-array/range {v8 .. v22}, [Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 604
    .line 605
    .line 606
    invoke-static/range {v60 .. v60}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v13

    .line 610
    invoke-static/range {v58 .. v58}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v16

    .line 614
    const-string v17, "COLLATE NOCASE"

    .line 615
    .line 616
    const-string v18, ")"

    .line 617
    .line 618
    const-string v7, "CREATE INDEX"

    .line 619
    .line 620
    const-string v8, "IF NOT EXISTS"

    .line 621
    .line 622
    const-string v9, "lrc_files_folder_path_simple_filename"

    .line 623
    .line 624
    const-string v10, "ON"

    .line 625
    .line 626
    const-string v11, "lrc_files"

    .line 627
    .line 628
    const-string v12, "("

    .line 629
    .line 630
    const-string v14, "COLLATE NOCASE"

    .line 631
    .line 632
    const-string v15, ","

    .line 633
    .line 634
    filled-new-array/range {v7 .. v18}, [Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 639
    .line 640
    .line 641
    const-string v3, "lrc_files_folder_files_trigger"

    .line 642
    .line 643
    filled-new-array {v5, v6, v3}, [Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v3

    .line 647
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 648
    .line 649
    .line 650
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v12

    .line 654
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v16

    .line 658
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v20

    .line 662
    const-string v23, ";"

    .line 663
    .line 664
    const-string v24, "END"

    .line 665
    .line 666
    const-string v4, "CREATE TRIGGER"

    .line 667
    .line 668
    const-string v5, "lrc_files_folder_files_trigger"

    .line 669
    .line 670
    const-string v6, "BEFORE DELETE ON"

    .line 671
    .line 672
    const-string v7, "lrc_files"

    .line 673
    .line 674
    const-string v8, "BEGIN"

    .line 675
    .line 676
    const-string v9, "UPDATE"

    .line 677
    .line 678
    const-string v10, "folder_files"

    .line 679
    .line 680
    const-string v11, "SET"

    .line 681
    .line 682
    const-string v13, "="

    .line 683
    .line 684
    const-string v14, "NULL"

    .line 685
    .line 686
    const-string v15, ","

    .line 687
    .line 688
    const-string v17, "="

    .line 689
    .line 690
    const-string v18, "0"

    .line 691
    .line 692
    const-string v19, "WHERE"

    .line 693
    .line 694
    const-string v21, "="

    .line 695
    .line 696
    const-string v22, "old._id"

    .line 697
    .line 698
    filled-new-array/range {v4 .. v24}, [Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 703
    .line 704
    .line 705
    const-string v1, "playlists"

    .line 706
    .line 707
    const-string v2, "playlists.playlist_path"

    .line 708
    .line 709
    invoke-static {v0, v1, v2}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    const-string v1, "folders"

    .line 713
    .line 714
    const-string v2, "folders.updated_at"

    .line 715
    .line 716
    invoke-static {v0, v1, v2}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    return-void
.end method

.method private final F0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 12

    .line 1
    const-string v8, "TEXT NOT NULL"

    .line 2
    .line 3
    const-string v9, ")"

    .line 4
    .line 5
    const-string v0, "CREATE TABLE"

    .line 6
    .line 7
    const-string v1, "IF NOT EXISTS"

    .line 8
    .line 9
    const-string v2, "known_devices"

    .line 10
    .line 11
    const-string v3, "("

    .line 12
    .line 13
    const-string v4, "_id"

    .line 14
    .line 15
    const-string v5, "INTEGER PRIMARY KEY"

    .line 16
    .line 17
    const-string v6, ","

    .line 18
    .line 19
    const-string v7, "device_name"

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    new-instance p3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v0, "known_devices_"

    .line 31
    .line 32
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "known_devices.device_name"

    .line 36
    .line 37
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    const-string v9, "COLLATE NOCASE"

    .line 53
    .line 54
    const-string v10, ")"

    .line 55
    .line 56
    const-string v2, "CREATE UNIQUE INDEX"

    .line 57
    .line 58
    const-string v3, "IF NOT EXISTS "

    .line 59
    .line 60
    const-string v5, "ON"

    .line 61
    .line 62
    const-string v6, "known_devices"

    .line 63
    .line 64
    const-string v7, "("

    .line 65
    .line 66
    filled-new-array/range {v2 .. v10}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    const-string p3, "eq_presets.default_blob"

    .line 74
    .line 75
    invoke-static {p3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    const-string v0, "BLOB"

    .line 80
    .line 81
    const-string v1, "ALTER TABLE"

    .line 82
    .line 83
    const-string v2, "eq_presets"

    .line 84
    .line 85
    const-string v3, "ADD COLUMN "

    .line 86
    .line 87
    filled-new-array {v1, v2, v3, p3, v0}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    const-string p3, "eq_presets.type"

    .line 95
    .line 96
    invoke-static {p3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v4, "INTEGER NOT NULL DEFAULT 0"

    .line 101
    .line 102
    filled-new-array {v1, v2, v3, v0, v4}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {p1, v0}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    invoke-static {p3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {p1, v2, v0}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string v0, "eq_presets.meta"

    .line 117
    .line 118
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const-string v4, "TEXT"

    .line 123
    .line 124
    filled-new-array {v1, v2, v3, v0, v4}, [Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {p1, v0}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    invoke-static {p3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    const/16 p3, 0xa

    .line 136
    .line 137
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    const-string p3, "preset"

    .line 142
    .line 143
    invoke-static {p3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    const-string v11, ">0"

    .line 148
    .line 149
    const-string v3, "UPDATE"

    .line 150
    .line 151
    const-string v4, "eq_presets"

    .line 152
    .line 153
    const-string v5, "SET"

    .line 154
    .line 155
    const-string v7, "="

    .line 156
    .line 157
    const-string v9, "WHERE"

    .line 158
    .line 159
    filled-new-array/range {v3 .. v11}, [Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 167
    .line 168
    .line 169
    move-result-wide v0

    .line 170
    const-wide/16 v3, 0x3e8

    .line 171
    .line 172
    div-long/2addr v0, v3

    .line 173
    const-string p3, "eq_presets.updated_at"

    .line 174
    .line 175
    invoke-static {p3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    const-string v10, "<="

    .line 180
    .line 181
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    const-string v3, "UPDATE"

    .line 186
    .line 187
    const-string v4, "eq_presets"

    .line 188
    .line 189
    const-string v5, "SET"

    .line 190
    .line 191
    const-string v7, "=updated_at*1000"

    .line 192
    .line 193
    const-string v8, "WHERE"

    .line 194
    .line 195
    const-string v9, "updated_at"

    .line 196
    .line 197
    filled-new-array/range {v3 .. v11}, [Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p3

    .line 201
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 202
    .line 203
    .line 204
    const-string p3, "DROP INDEX"

    .line 205
    .line 206
    const-string v0, "eq_presets_name_parametric"

    .line 207
    .line 208
    filled-new-array {p3, v0}, [Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 213
    .line 214
    .line 215
    const-string p3, "(name COLLATE NOCASE, parametric)"

    .line 216
    .line 217
    const-string v1, "CREATE INDEX IF NOT EXISTS"

    .line 218
    .line 219
    const-string v3, "ON"

    .line 220
    .line 221
    filled-new-array {v1, v0, v3, v2, p3}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p3

    .line 225
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 226
    .line 227
    .line 228
    const-string p3, "eq_preset_songs"

    .line 229
    .line 230
    const-string v0, "eq_preset_songs.preset_id"

    .line 231
    .line 232
    invoke-static {p1, p3, v0}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    const-string p3, "eq_preset_devices"

    .line 236
    .line 237
    const-string v0, "eq_preset_devices.preset_id"

    .line 238
    .line 239
    invoke-static {p1, p3, v0}, Lׅ/uh;->о(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    const-string p3, "eq_presets_type_parametric"

    .line 243
    .line 244
    const-string v0, "(type, parametric)"

    .line 245
    .line 246
    filled-new-array {v1, p3, v3, v2, v0}, [Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p3

    .line 250
    invoke-static {p1, p3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 251
    .line 252
    .line 253
    const/4 p3, 0x0

    .line 254
    invoke-static {p2, p1, p3}, Lׅ/qq0;->T(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 255
    .line 256
    .line 257
    invoke-static {p2, p1, p3}, Lׅ/qq0;->К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 258
    .line 259
    .line 260
    const/4 p3, 0x1

    .line 261
    invoke-static {p2, p1, p3}, Lׅ/qq0;->К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 262
    .line 263
    .line 264
    return-void
.end method

.method private final G0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v7

    .line 9
    const-string v2, "DELETE FROM"

    .line 10
    .line 11
    const-string v3, "eq_presets"

    .line 12
    .line 13
    const-string v4, "WHERE"

    .line 14
    .line 15
    const-string v5, "eq_presets.type"

    .line 16
    .line 17
    const-string v6, "="

    .line 18
    .line 19
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    const-string v1, "eq_presets_sort"

    .line 27
    .line 28
    const-string v2, "DROP INDEX IF EXISTS"

    .line 29
    .line 30
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    const-string v1, "eq_presets_type"

    .line 38
    .line 39
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    const-string v1, "eq_preset_devices_"

    .line 47
    .line 48
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    const-string v1, "eq_presets_type_name"

    .line 56
    .line 57
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    const-string v1, "eq_preset_devices_preset_id_index"

    .line 65
    .line 66
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    const-string v1, "eq_preset_devices_preset_id_device"

    .line 74
    .line 75
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v2, "eq_presets"

    .line 88
    .line 89
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v3, "_"

    .line 97
    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v4, "eq_presets.type"

    .line 102
    .line 103
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v3, "eq_presets.name"

    .line 114
    .line 115
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    const-string v15, "COLLATE NOCASE"

    .line 135
    .line 136
    const-string v16, ")"

    .line 137
    .line 138
    const-string v6, "CREATE INDEX"

    .line 139
    .line 140
    const-string v8, "ON"

    .line 141
    .line 142
    const-string v9, "eq_presets"

    .line 143
    .line 144
    const-string v10, "("

    .line 145
    .line 146
    const-string v12, "DESC"

    .line 147
    .line 148
    const-string v13, ","

    .line 149
    .line 150
    filled-new-array/range {v6 .. v16}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    const-string v7, "eq_presets.name"

    .line 158
    .line 159
    const-string v8, "COLLATE NOCASE"

    .line 160
    .line 161
    const-string v3, "eq_presets.type"

    .line 162
    .line 163
    const-string v4, ""

    .line 164
    .line 165
    const-string v5, "preset"

    .line 166
    .line 167
    const-string v6, "DESC"

    .line 168
    .line 169
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-static {v0, v2, v1}, Lׅ/uh;->O(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const-string v1, ""

    .line 177
    .line 178
    const-string v3, "device"

    .line 179
    .line 180
    const-string v4, "eq_preset_devices.preset_id"

    .line 181
    .line 182
    filled-new-array {v4, v1, v3, v1}, [Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    const-string v3, "eq_preset_devices"

    .line 187
    .line 188
    invoke-static {v0, v3, v1}, Lׅ/uh;->O(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    const-string v1, "meta_bound_devices"

    .line 192
    .line 193
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    const-string v3, "ALTER TABLE"

    .line 198
    .line 199
    const-string v4, "ADD COLUMN "

    .line 200
    .line 201
    const-string v5, "TEXT"

    .line 202
    .line 203
    filled-new-array {v3, v2, v4, v1, v5}, [Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    const-string v1, "meta_bound_device_name"

    .line 211
    .line 212
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    filled-new-array {v3, v2, v4, v1, v5}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    const-string v1, "UPDATE eq_presets SET meta_bound_devices=(SELECT GROUP_CONCAT(device) FROM eq_preset_devices WHERE preset_id=eq_presets._id), meta_bound_device_name=(SELECT device||\'-\'||device_name FROM eq_preset_devices WHERE preset_id=eq_presets._id LIMIT 1)"

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method private final m0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 32

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v2, "playlists"

    .line 4
    .line 5
    const-string v3, "(shuffle_order)"

    .line 6
    .line 7
    const-string v4, "_shuffle_order ON "

    .line 8
    .line 9
    const-string v5, "genres"

    .line 10
    .line 11
    const-string v6, "albums"

    .line 12
    .line 13
    const-string v7, "composers"

    .line 14
    .line 15
    const-string v8, "artists"

    .line 16
    .line 17
    const-string v9, "album_artists"

    .line 18
    .line 19
    const-string v10, "folders"

    .line 20
    .line 21
    const-string v11, "playlist_entries"

    .line 22
    .line 23
    const-string v12, "DROP VIEW IF EXISTS "

    .line 24
    .line 25
    const-string v13, "CREATE INDEX IF NOT EXISTS "

    .line 26
    .line 27
    const-string v14, "aa_status"

    .line 28
    .line 29
    const-string v15, "num_all_files"

    .line 30
    .line 31
    move-object/from16 p2, v12

    .line 32
    .line 33
    const-string v12, " INTEGER NOT NULL DEFAULT 0"

    .line 34
    .line 35
    move-object/from16 p3, v2

    .line 36
    .line 37
    const-string v2, " ADD COLUMN "

    .line 38
    .line 39
    move-object/from16 v16, v3

    .line 40
    .line 41
    const-string v3, "ALTER TABLE "

    .line 42
    .line 43
    move-object/from16 v17, v4

    .line 44
    .line 45
    const-string v4, ""

    .line 46
    .line 47
    move-object/from16 v18, v13

    .line 48
    .line 49
    const-string v13, "M83_beta"

    .line 50
    .line 51
    :try_start_0
    filled-new-array {v3, v10, v2, v15, v12}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception v0

    .line 64
    :try_start_1
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_18

    .line 65
    .line 66
    .line 67
    :goto_0
    :try_start_2
    filled-new-array {v3, v10, v2, v14, v12}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catch_1
    move-exception v0

    .line 80
    :try_start_3
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_18

    .line 81
    .line 82
    .line 83
    :goto_1
    :try_start_4
    filled-new-array {v3, v6, v2, v14, v12}, [Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catch_2
    move-exception v0

    .line 96
    :try_start_5
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_18

    .line 97
    .line 98
    .line 99
    :goto_2
    :try_start_6
    filled-new-array {v3, v6, v2, v15, v12}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :catch_3
    move-exception v0

    .line 112
    :try_start_7
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_18

    .line 113
    .line 114
    .line 115
    :goto_3
    :try_start_8
    filled-new-array {v3, v9, v2, v14, v12}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :catch_4
    move-exception v0

    .line 128
    :try_start_9
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_18

    .line 129
    .line 130
    .line 131
    :goto_4
    :try_start_a
    filled-new-array {v3, v9, v2, v15, v12}, [Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :catch_5
    move-exception v0

    .line 144
    :try_start_b
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_18

    .line 145
    .line 146
    .line 147
    :goto_5
    :try_start_c
    filled-new-array {v3, v8, v2, v14, v12}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_6

    .line 156
    .line 157
    .line 158
    goto :goto_6

    .line 159
    :catch_6
    move-exception v0

    .line 160
    :try_start_d
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_18

    .line 161
    .line 162
    .line 163
    :goto_6
    :try_start_e
    filled-new-array {v3, v8, v2, v15, v12}, [Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_7

    .line 172
    .line 173
    .line 174
    goto :goto_7

    .line 175
    :catch_7
    move-exception v0

    .line 176
    :try_start_f
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_18

    .line 177
    .line 178
    .line 179
    :goto_7
    :try_start_10
    const-string v0, "artist_albums"

    .line 180
    .line 181
    filled-new-array {v3, v0, v2, v15, v12}, [Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_8

    .line 190
    .line 191
    .line 192
    goto :goto_8

    .line 193
    :catch_8
    move-exception v0

    .line 194
    :try_start_11
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_18

    .line 195
    .line 196
    .line 197
    :goto_8
    :try_start_12
    filled-new-array {v3, v7, v2, v14, v12}, [Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_9

    .line 206
    .line 207
    .line 208
    goto :goto_9

    .line 209
    :catch_9
    move-exception v0

    .line 210
    :try_start_13
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_18

    .line 211
    .line 212
    .line 213
    :goto_9
    :try_start_14
    filled-new-array {v3, v7, v2, v15, v12}, [Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_a

    .line 222
    .line 223
    .line 224
    goto :goto_a

    .line 225
    :catch_a
    move-exception v0

    .line 226
    :try_start_15
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_18

    .line 227
    .line 228
    .line 229
    :goto_a
    :try_start_16
    filled-new-array {v3, v5, v2, v14, v12}, [Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_b

    .line 238
    .line 239
    .line 240
    goto :goto_b

    .line 241
    :catch_b
    move-exception v0

    .line 242
    :try_start_17
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_18

    .line 243
    .line 244
    .line 245
    :goto_b
    :try_start_18
    filled-new-array {v3, v5, v2, v15, v12}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_c

    .line 254
    .line 255
    .line 256
    goto :goto_c

    .line 257
    :catch_c
    move-exception v0

    .line 258
    :try_start_19
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_18

    .line 259
    .line 260
    .line 261
    :goto_c
    :try_start_1a
    const-string v0, "UPDATE "

    .line 262
    .line 263
    const-string v5, " SET parent_name=\'/\' WHERE parent_name=\'\'"

    .line 264
    .line 265
    filled-new-array {v0, v10, v5}, [Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_d

    .line 274
    .line 275
    .line 276
    goto :goto_d

    .line 277
    :catch_d
    move-exception v0

    .line 278
    :try_start_1b
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_18

    .line 279
    .line 280
    .line 281
    :goto_d
    :try_start_1c
    const-string v0, "DROP TABLE IF EXISTS "

    .line 282
    .line 283
    const-string v5, "shuffle_session_ids"

    .line 284
    .line 285
    filled-new-array {v0, v5}, [Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_e

    .line 294
    .line 295
    .line 296
    goto :goto_e

    .line 297
    :catch_e
    move-exception v0

    .line 298
    :try_start_1d
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_18

    .line 299
    .line 300
    .line 301
    :goto_e
    :try_start_1e
    const-string v19, "CREATE TABLE "

    .line 302
    .line 303
    const-string v20, "playlists"

    .line 304
    .line 305
    const-string v21, "("

    .line 306
    .line 307
    const-string v22, "_id INTEGER PRIMARY KEY,"

    .line 308
    .line 309
    const-string v23, "playlist TEXT,"

    .line 310
    .line 311
    const-string v24, "mtime INTEGER DEFAULT 0,"

    .line 312
    .line 313
    const-string v25, "created_at INTEGER DEFAULT 0,"

    .line 314
    .line 315
    const-string v26, "updated_at INTEGER,"

    .line 316
    .line 317
    const-string v27, "playlist_path TEXT,"

    .line 318
    .line 319
    const-string v28, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 320
    .line 321
    const-string v29, "aa_status INTEGER NOT NULL DEFAULT 0,"

    .line 322
    .line 323
    const-string v30, "num_files INTEGER DEFAULT 0,"

    .line 324
    .line 325
    const-string v31, "shuffle_order INTEGER DEFAULT 0)"

    .line 326
    .line 327
    filled-new-array/range {v19 .. v31}, [Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_f

    .line 336
    .line 337
    .line 338
    goto :goto_f

    .line 339
    :catch_f
    move-exception v0

    .line 340
    :try_start_1f
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 341
    .line 342
    .line 343
    :goto_f
    const-string v19, "INSERT INTO "

    .line 344
    .line 345
    const-string v20, "playlists"

    .line 346
    .line 347
    const-string v21, "(_id, playlist, mtime, created_at, updated_at, playlist_path, played_at)"

    .line 348
    .line 349
    const-string v22, " SELECT "

    .line 350
    .line 351
    const-string v23, "_id, name, mtime, created_at, updated_at, path, played_at"

    .line 352
    .line 353
    const-string v24, " FROM folder_playlists"

    .line 354
    .line 355
    filled-new-array/range {v19 .. v24}, [Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_18

    .line 359
    :try_start_20
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_0

    .line 364
    .line 365
    .line 366
    :catchall_0
    :try_start_21
    const-string v0, "DROP TABLE IF EXIST "

    .line 367
    .line 368
    const-string v5, "folder_playlists"

    .line 369
    .line 370
    filled-new-array {v0, v5}, [Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v0
    :try_end_21
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_18

    .line 374
    :try_start_22
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_1

    .line 379
    .line 380
    .line 381
    :catchall_1
    :try_start_23
    const-string v0, "folder_playlist_entries"

    .line 382
    .line 383
    const-string v5, " RENAME TO "

    .line 384
    .line 385
    filled-new-array {v3, v0, v5, v11}, [Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0
    :try_end_23
    .catch Ljava/lang/Exception; {:try_start_23 .. :try_end_23} :catch_18

    .line 389
    :try_start_24
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_2

    .line 394
    .line 395
    .line 396
    :catchall_2
    :try_start_25
    const-string v0, "shuffle_order"

    .line 397
    .line 398
    const-string v5, " INTEGER DEFAULT 0"

    .line 399
    .line 400
    filled-new-array {v3, v11, v2, v0, v5}, [Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_25 .. :try_end_25} :catch_11

    .line 409
    .line 410
    .line 411
    move-object/from16 v2, v16

    .line 412
    .line 413
    move-object/from16 v3, v17

    .line 414
    .line 415
    move-object/from16 v5, v18

    .line 416
    .line 417
    :try_start_26
    filled-new-array {v5, v11, v3, v11, v2}, [Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_26
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_26} :catch_10

    .line 426
    .line 427
    .line 428
    :goto_10
    move-object/from16 v6, p3

    .line 429
    .line 430
    goto :goto_12

    .line 431
    :catch_10
    move-exception v0

    .line 432
    goto :goto_11

    .line 433
    :catch_11
    move-exception v0

    .line 434
    move-object/from16 v2, v16

    .line 435
    .line 436
    move-object/from16 v3, v17

    .line 437
    .line 438
    move-object/from16 v5, v18

    .line 439
    .line 440
    :goto_11
    :try_start_27
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_27
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_27} :catch_18

    .line 441
    .line 442
    .line 443
    goto :goto_10

    .line 444
    :goto_12
    :try_start_28
    filled-new-array {v5, v6, v3, v6, v2}, [Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    const-string v14, "CREATE TRIGGER IF NOT EXISTS "

    .line 456
    .line 457
    const-string v15, "playlists_trigger DELETE ON "

    .line 458
    .line 459
    const-string v16, "playlists"

    .line 460
    .line 461
    const-string v17, " BEGIN "

    .line 462
    .line 463
    const-string v18, "DELETE FROM "

    .line 464
    .line 465
    const-string v19, "playlist_entries"

    .line 466
    .line 467
    const-string v20, " WHERE playlist_id = old._id;"

    .line 468
    .line 469
    const-string v21, "END"

    .line 470
    .line 471
    filled-new-array/range {v14 .. v21}, [Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_28
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_12

    .line 480
    .line 481
    .line 482
    goto :goto_13

    .line 483
    :catch_12
    move-exception v0

    .line 484
    :try_start_29
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_29
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_18

    .line 485
    .line 486
    .line 487
    :goto_13
    :try_start_2a
    const-string v0, "files_most_played"

    .line 488
    .line 489
    move-object/from16 v2, p2

    .line 490
    .line 491
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    const-string v0, "files_top_rated"

    .line 503
    .line 504
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    const-string v0, "files_recently_added"

    .line 516
    .line 517
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    const-string v0, "files_recently_added_fs"

    .line 529
    .line 530
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    const-string v0, "files_recently_played"

    .line 542
    .line 543
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2a
    .catch Ljava/lang/Exception; {:try_start_2a .. :try_end_2a} :catch_13

    .line 552
    .line 553
    .line 554
    goto :goto_14

    .line 555
    :catch_13
    move-exception v0

    .line 556
    :try_start_2b
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2b
    .catch Ljava/lang/Exception; {:try_start_2b .. :try_end_2b} :catch_18

    .line 557
    .line 558
    .line 559
    :goto_14
    :try_start_2c
    const-string v0, "folder_files_aa_status ON "

    .line 560
    .line 561
    const-string v2, "folder_files"

    .line 562
    .line 563
    const-string v3, "(aa_status)"

    .line 564
    .line 565
    filled-new-array {v5, v0, v2, v3}, [Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2c
    .catch Ljava/lang/Exception; {:try_start_2c .. :try_end_2c} :catch_14

    .line 574
    .line 575
    .line 576
    goto :goto_15

    .line 577
    :catch_14
    move-exception v0

    .line 578
    :try_start_2d
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_2d .. :try_end_2d} :catch_18

    .line 579
    .line 580
    .line 581
    :goto_15
    :try_start_2e
    const-string v0, "artists_artist ON "

    .line 582
    .line 583
    const-string v2, "(artist COLLATE NOCASE)"

    .line 584
    .line 585
    filled-new-array {v5, v0, v8, v2}, [Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2e
    .catch Ljava/lang/Exception; {:try_start_2e .. :try_end_2e} :catch_15

    .line 594
    .line 595
    .line 596
    goto :goto_16

    .line 597
    :catch_15
    move-exception v0

    .line 598
    :try_start_2f
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2f
    .catch Ljava/lang/Exception; {:try_start_2f .. :try_end_2f} :catch_18

    .line 599
    .line 600
    .line 601
    :goto_16
    :try_start_30
    const-string v0, "album_artists_artist ON "

    .line 602
    .line 603
    const-string v2, "(album_artist COLLATE NOCASE)"

    .line 604
    .line 605
    filled-new-array {v5, v0, v9, v2}, [Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_30
    .catch Ljava/lang/Exception; {:try_start_30 .. :try_end_30} :catch_16

    .line 614
    .line 615
    .line 616
    goto :goto_17

    .line 617
    :catch_16
    move-exception v0

    .line 618
    :try_start_31
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_31
    .catch Ljava/lang/Exception; {:try_start_31 .. :try_end_31} :catch_18

    .line 619
    .line 620
    .line 621
    :goto_17
    :try_start_32
    const-string v0, "composers_composer ON "

    .line 622
    .line 623
    const-string v2, "(composer COLLATE NOCASE)"

    .line 624
    .line 625
    filled-new-array {v5, v0, v7, v2}, [Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_32
    .catch Ljava/lang/Exception; {:try_start_32 .. :try_end_32} :catch_17

    .line 634
    .line 635
    .line 636
    goto :goto_18

    .line 637
    :catch_17
    move-exception v0

    .line 638
    :try_start_33
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_33
    .catch Ljava/lang/Exception; {:try_start_33 .. :try_end_33} :catch_18

    .line 639
    .line 640
    .line 641
    goto :goto_18

    .line 642
    :catch_18
    move-exception v0

    .line 643
    invoke-static {v13, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 644
    .line 645
    .line 646
    :goto_18
    return-void
.end method

.method private final n0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 6

    .line 1
    const-string p2, ""

    .line 2
    .line 3
    const-string p3, "M92_folders_short_name"

    .line 4
    .line 5
    const-string v0, "short_name"

    .line 6
    .line 7
    const-string v1, " TEXT"

    .line 8
    .line 9
    const-string v2, "ALTER TABLE "

    .line 10
    .line 11
    const-string v3, "folders"

    .line 12
    .line 13
    const-string v4, " ADD COLUMN "

    .line 14
    .line 15
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, " ON "

    .line 23
    .line 24
    const-string v1, "(short_name COLLATE NOCASE)"

    .line 25
    .line 26
    const-string v2, "CREATE INDEX "

    .line 27
    .line 28
    const-string v4, "folders_short_name_index"

    .line 29
    .line 30
    filled-new-array {v2, v4, v0, v3, v1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :try_start_0
    const-string v1, "UPDATE "

    .line 39
    .line 40
    const-string v2, " SET short_name=? WHERE _id=?"

    .line 41
    .line 42
    filled-new-array {v1, v3, v2}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 51
    .line 52
    .line 53
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 54
    :try_start_1
    const-string v2, "SELECT _id, name FROM "

    .line 55
    .line 56
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v2}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {p1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-nez v5, :cond_0

    .line 91
    .line 92
    invoke-static {v4}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    goto :goto_1

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    move-object v0, v1

    .line 99
    goto :goto_2

    .line 100
    :cond_0
    :goto_1
    invoke-virtual {v1, v0, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const/4 v0, 0x2

    .line 104
    invoke-virtual {v1, v0, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    .line 106
    .line 107
    :try_start_2
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    :try_start_3
    invoke-static {p3, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 117
    .line 118
    .line 119
    :cond_2
    invoke-static {v1}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :catchall_2
    move-exception p1

    .line 124
    :goto_2
    :try_start_4
    invoke-static {p3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 125
    .line 126
    .line 127
    invoke-static {v0}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 128
    .line 129
    .line 130
    :goto_3
    return-void

    .line 131
    :catchall_3
    move-exception p1

    .line 132
    invoke-static {v0}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 133
    .line 134
    .line 135
    throw p1
.end method

.method private final o0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v15, "dur_all_meta STRING"

    .line 4
    .line 5
    const-string v16, ")"

    .line 6
    .line 7
    const-string v1, "CREATE TABLE IF NOT EXISTS "

    .line 8
    .line 9
    const-string v2, "years"

    .line 10
    .line 11
    const-string v3, " ("

    .line 12
    .line 13
    const-string v4, "_id INTEGER PRIMARY KEY,"

    .line 14
    .line 15
    const-string v5, "year INTEGER NOT NULL,"

    .line 16
    .line 17
    const-string v6, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 18
    .line 19
    const-string v7, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 20
    .line 21
    const-string v8, "created_at INTEGER,"

    .line 22
    .line 23
    const-string v9, "shuffle_order INTEGER DEFAULT 0,"

    .line 24
    .line 25
    const-string v10, "aa_status INTEGER NOT NULL DEFAULT 0,"

    .line 26
    .line 27
    const-string v11, "num_all_files INTEGER NOT NULL DEFAULT 0,"

    .line 28
    .line 29
    const-string v12, "duration INTEGER NOT NULL DEFAULT 0,"

    .line 30
    .line 31
    const-string v13, "duration_all INTEGER NOT NULL DEFAULT 0,"

    .line 32
    .line 33
    const-string v14, "dur_meta STRING,"

    .line 34
    .line 35
    filled-new-array/range {v1 .. v16}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v1, "(year)"

    .line 43
    .line 44
    const-string v2, "CREATE UNIQUE INDEX IF NOT EXISTS "

    .line 45
    .line 46
    const-string v3, "years"

    .line 47
    .line 48
    const-string v4, "_year ON "

    .line 49
    .line 50
    filled-new-array {v2, v3, v4, v3, v1}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v1, "_shuffle_order ON "

    .line 58
    .line 59
    const-string v5, "(shuffle_order)"

    .line 60
    .line 61
    const-string v6, "CREATE INDEX IF NOT EXISTS "

    .line 62
    .line 63
    filled-new-array {v6, v3, v1, v3, v5}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "(album_year)"

    .line 71
    .line 72
    const-string v3, "albums"

    .line 73
    .line 74
    filled-new-array {v6, v3, v4, v3, v1}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v1, " existing_years"

    .line 82
    .line 83
    const-string v4, " AS SELECT DISTINCT album_year AS year FROM "

    .line 84
    .line 85
    const-string v5, "CREATE VIEW IF NOT EXISTS "

    .line 86
    .line 87
    filled-new-array {v5, v1, v4, v3}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v1, "(file_id)"

    .line 95
    .line 96
    const-string v3, "eq_preset_song_file_id_index"

    .line 97
    .line 98
    const-string v4, " on "

    .line 99
    .line 100
    const-string v5, "eq_preset_songs"

    .line 101
    .line 102
    filled-new-array {v2, v3, v4, v5, v1}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string v1, "eq_preset_song_preset_id_file_id_index"

    .line 110
    .line 111
    const-string v3, "(file_id, preset_id)"

    .line 112
    .line 113
    filled-new-array {v2, v1, v4, v5, v3}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    const-string v14, "device_address TEXT NOT NULL"

    .line 121
    .line 122
    const-string v15, ")"

    .line 123
    .line 124
    const-string v7, "CREATE TABLE IF NOT EXISTS "

    .line 125
    .line 126
    const-string v8, "eq_preset_devices"

    .line 127
    .line 128
    const-string v9, " ("

    .line 129
    .line 130
    const-string v10, "_id INTEGER PRIMARY KEY,"

    .line 131
    .line 132
    const-string v11, "preset_id INTEGER,"

    .line 133
    .line 134
    const-string v12, "device INTEGER,"

    .line 135
    .line 136
    const-string v13, "device_name TEXT NOT NULL,"

    .line 137
    .line 138
    filled-new-array/range {v7 .. v15}, [Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const-string v1, "_device_device_address_index on "

    .line 146
    .line 147
    const-string v3, "(device, device_address COLLATE NOCASE)"

    .line 148
    .line 149
    const-string v4, "eq_preset_devices"

    .line 150
    .line 151
    filled-new-array {v2, v4, v1, v4, v3}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-string v1, "_preset_id_index on "

    .line 159
    .line 160
    const-string v2, "(preset_id)"

    .line 161
    .line 162
    filled-new-array {v6, v4, v1, v4, v2}, [Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    const-string v1, "DROP TRIGGER IF EXISTS "

    .line 170
    .line 171
    const-string v2, "eq_presets_trigger"

    .line 172
    .line 173
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v12, " WHERE preset_id = old._id;"

    .line 181
    .line 182
    const-string v13, "END"

    .line 183
    .line 184
    const-string v2, "CREATE TRIGGER IF NOT EXISTS "

    .line 185
    .line 186
    const-string v3, "eq_presets_trigger"

    .line 187
    .line 188
    const-string v4, " DELETE ON "

    .line 189
    .line 190
    const-string v5, "eq_presets"

    .line 191
    .line 192
    const-string v6, " BEGIN "

    .line 193
    .line 194
    const-string v7, "DELETE FROM "

    .line 195
    .line 196
    const-string v8, "eq_preset_songs"

    .line 197
    .line 198
    const-string v9, " WHERE preset_id = old._id;"

    .line 199
    .line 200
    const-string v10, "DELETE FROM "

    .line 201
    .line 202
    const-string v11, "eq_preset_devices"

    .line 203
    .line 204
    filled-new-array/range {v2 .. v13}, [Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    const-string v9, " WHERE preset_id = old._id;"

    .line 212
    .line 213
    const-string v10, "END"

    .line 214
    .line 215
    const-string v2, "CREATE TRIGGER IF NOT EXISTS "

    .line 216
    .line 217
    const-string v3, "eq_presets_trigger"

    .line 218
    .line 219
    const-string v4, " DELETE ON "

    .line 220
    .line 221
    const-string v5, "eq_presets"

    .line 222
    .line 223
    const-string v6, " BEGIN "

    .line 224
    .line 225
    const-string v7, "DELETE FROM "

    .line 226
    .line 227
    const-string v8, "eq_preset_songs"

    .line 228
    .line 229
    filled-new-array/range {v2 .. v10}, [Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method private final p0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 12

    .line 1
    const/16 p2, 0x2710

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    const-string v5, ",1000) OR track_tag<0 or track_tag IS NULL"

    .line 8
    .line 9
    const-string v0, "UPDATE "

    .line 10
    .line 11
    const-string v1, "folder_files"

    .line 12
    .line 13
    const-string v2, " SET track_tag=0"

    .line 14
    .line 15
    const-string v3, " WHERE track_tag IN("

    .line 16
    .line 17
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-static {p1, p3}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p3, " SET track_number=track_tag"

    .line 25
    .line 26
    const-string v0, " WHERE track_tag!=0"

    .line 27
    .line 28
    const-string v1, "UPDATE "

    .line 29
    .line 30
    const-string v2, "folder_files"

    .line 31
    .line 32
    filled-new-array {v1, v2, p3, v0}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-static {p1, p3}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    const-string v8, ")"

    .line 44
    .line 45
    const-string v3, "UPDATE "

    .line 46
    .line 47
    const-string v4, "folder_files"

    .line 48
    .line 49
    const-string v5, " SET track_tag=track_number"

    .line 50
    .line 51
    const-string v6, " WHERE track_number NOT IN(0, 1000, "

    .line 52
    .line 53
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string p2, " SET track_tag=track_tag%1000"

    .line 61
    .line 62
    const-string p3, " WHERE track_tag>1000"

    .line 63
    .line 64
    filled-new-array {v1, v2, p2, p3}, [Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p2, "DROP INDEX IF EXISTS "

    .line 72
    .line 73
    const-string p3, "_track_tag"

    .line 74
    .line 75
    filled-new-array {p2, v2, p3}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string p2, "track_number"

    .line 83
    .line 84
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    const-string v11, ")"

    .line 93
    .line 94
    const-string v3, "CREATE INDEX IF NOT EXISTS "

    .line 95
    .line 96
    const-string v4, "folder_files"

    .line 97
    .line 98
    const-string v5, "_"

    .line 99
    .line 100
    const-string v7, " on "

    .line 101
    .line 102
    const-string v8, "folder_files"

    .line 103
    .line 104
    const-string v9, "("

    .line 105
    .line 106
    filled-new-array/range {v3 .. v11}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const/16 p2, 0x17

    .line 114
    .line 115
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    const-string p3, " SET track_tag=0, track_number=0 WHERE file_type="

    .line 120
    .line 121
    filled-new-array {v1, v2, p3, p2}, [Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method private final q0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 8

    .line 1
    const-string p2, "disc"

    .line 2
    .line 3
    const-string p3, " INTEGER NOT NULL DEFAULT 0"

    .line 4
    .line 5
    const-string v0, "ALTER TABLE "

    .line 6
    .line 7
    const-string v1, "folder_files"

    .line 8
    .line 9
    const-string v2, " ADD COLUMN "

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, p2, p3}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v6, "folder_files"

    .line 19
    .line 20
    const-string v7, "(disc, track_number)"

    .line 21
    .line 22
    const-string v2, "CREATE INDEX IF NOT EXISTS "

    .line 23
    .line 24
    const-string v3, "folder_files"

    .line 25
    .line 26
    const-string v4, "_disc_track_number"

    .line 27
    .line 28
    const-string v5, " on "

    .line 29
    .line 30
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/16 p2, 0x2710

    .line 38
    .line 39
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const-string p3, ", 1000)"

    .line 44
    .line 45
    const-string v0, "UPDATE "

    .line 46
    .line 47
    const-string v2, " SET disc=track_number/1000 WHERE track_number > 0 AND track_number NOT IN ("

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, p2, p3}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private final r0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    const-string v2, "eq_presets_autoeq_import"

    .line 6
    .line 7
    const-string v3, "DROP INDEX IF EXISTS"

    .line 8
    .line 9
    const-string v4, "up fromDbVersion="

    .line 10
    .line 11
    const-string v5, " th="

    .line 12
    .line 13
    invoke-static {v0, v4, v5}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    const-string v5, "MB_1002_Autoeq"

    .line 29
    .line 30
    invoke-static {v5, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    if-lez v0, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    const/4 v4, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    if-eqz v4, :cond_1

    .line 41
    .line 42
    const-string v0, "eq_presets.type"

    .line 43
    .line 44
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    const-string v0, "eq_presets.name"

    .line 49
    .line 50
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v12

    .line 54
    const-string v0, "eq_presets.meta"

    .line 55
    .line 56
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v15

    .line 60
    const-string v0, "parametric"

    .line 61
    .line 62
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v18

    .line 66
    const-string v19, ")"

    .line 67
    .line 68
    const-string v5, "CREATE INDEX IF NOT EXISTS"

    .line 69
    .line 70
    const-string v6, "eq_presets_autoeq_import"

    .line 71
    .line 72
    const-string v7, "ON"

    .line 73
    .line 74
    const-string v8, "eq_presets"

    .line 75
    .line 76
    const-string v9, "("

    .line 77
    .line 78
    const-string v11, ","

    .line 79
    .line 80
    const-string v13, "COLLATE NOCASE"

    .line 81
    .line 82
    const-string v14, ","

    .line 83
    .line 84
    const-string v16, "COLLATE NOCASE"

    .line 85
    .line 86
    const-string v17, ","

    .line 87
    .line 88
    filled-new-array/range {v5 .. v19}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v1, v0}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    :cond_1
    :try_start_0
    new-instance v0, Lׅ/ha;

    .line 96
    .line 97
    move-object/from16 v5, p2

    .line 98
    .line 99
    invoke-direct {v0, v5, v1}, Lׅ/ha;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v4}, Lׅ/ha;->A(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    .line 105
    if-eqz v4, :cond_2

    .line 106
    .line 107
    filled-new-array {v3, v2}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v1, v0}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 112
    .line 113
    .line 114
    :cond_2
    const-string v0, "UPDATE eq_presets SET meta_bound_devices=(SELECT GROUP_CONCAT(device) FROM eq_preset_devices WHERE preset_id=eq_presets._id), meta_bound_device_name=(SELECT device||\'-\'||device_name FROM eq_preset_devices WHERE preset_id=eq_presets._id LIMIT 1)"

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    if-eqz v4, :cond_3

    .line 122
    .line 123
    filled-new-array {v3, v2}, [Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v1, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    :cond_3
    throw v0
.end method

.method private final s0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "up fromDbVersion="

    .line 4
    .line 5
    const-string v2, " th="

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    invoke-static {v3, v1, v2}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "MB_1026_ScanningOpts"

    .line 25
    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    const-string v1, "folder_files_aa_status"

    .line 30
    .line 31
    const-string v2, "DROP INDEX"

    .line 32
    .line 33
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    const-string v1, "folder_files_user_added"

    .line 41
    .line 42
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    const-string v1, "folder_files_lrc_files_prio"

    .line 50
    .line 51
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    const-string v1, " "

    .line 59
    .line 60
    const-string v3, "folder_files_tag_status"

    .line 61
    .line 62
    filled-new-array {v2, v1, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    const-string v1, "tag_status"

    .line 70
    .line 71
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const-string v1, "folder_files_"

    .line 76
    .line 77
    invoke-static {v1, v8}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const-string v11, "WHERE"

    .line 82
    .line 83
    const-string v12, " "

    .line 84
    .line 85
    const-string v2, "CREATE INDEX"

    .line 86
    .line 87
    const-string v3, "IF NOT EXISTS"

    .line 88
    .line 89
    const-string v5, "ON"

    .line 90
    .line 91
    const-string v6, "folder_files"

    .line 92
    .line 93
    const-string v7, "("

    .line 94
    .line 95
    const-string v9, ")"

    .line 96
    .line 97
    const-string v10, " "

    .line 98
    .line 99
    const-string v13, "tag_status=0"

    .line 100
    .line 101
    filled-new-array/range {v2 .. v13}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    sget-object v1, Lׅ/l50;->Р:Lׅ/cc0;

    .line 109
    .line 110
    const/16 v1, 0x14

    .line 111
    .line 112
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    const/16 v1, 0x13

    .line 117
    .line 118
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    const/16 v1, 0x9

    .line 123
    .line 124
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v14

    .line 128
    const-string v15, ")"

    .line 129
    .line 130
    const-string v2, "UPDATE"

    .line 131
    .line 132
    const-string v3, "folder_files"

    .line 133
    .line 134
    const-string v4, "SET"

    .line 135
    .line 136
    const-string v5, "tag_status"

    .line 137
    .line 138
    const-string v6, "=0"

    .line 139
    .line 140
    const-string v7, "WHERE"

    .line 141
    .line 142
    const-string v8, "file_type"

    .line 143
    .line 144
    const-string v9, "IN("

    .line 145
    .line 146
    const-string v11, ","

    .line 147
    .line 148
    const-string v13, ","

    .line 149
    .line 150
    filled-new-array/range {v2 .. v15}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method private final t0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const-string v13, "INTEGER NOT NULL"

    .line 6
    .line 7
    const-string v14, ")"

    .line 8
    .line 9
    const-string v2, "CREATE TABLE"

    .line 10
    .line 11
    const-string v3, "IF NOT EXISTS"

    .line 12
    .line 13
    const-string v4, "embedded_cue_handoffs"

    .line 14
    .line 15
    const-string v5, "("

    .line 16
    .line 17
    const-string v6, "source_file_id"

    .line 18
    .line 19
    const-string v7, "INTEGER PRIMARY KEY,"

    .line 20
    .line 21
    const-string v8, "cue_sheet"

    .line 22
    .line 23
    const-string v9, "TEXT NOT NULL,"

    .line 24
    .line 25
    const-string v10, "duration_ms"

    .line 26
    .line 27
    const-string v11, "INTEGER NOT NULL,"

    .line 28
    .line 29
    const-string v12, "file_year"

    .line 30
    .line 31
    filled-new-array/range {v2 .. v14}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    const-string v13, "=OLD._id;"

    .line 39
    .line 40
    const-string v14, "END"

    .line 41
    .line 42
    const-string v3, "CREATE TRIGGER"

    .line 43
    .line 44
    const-string v4, "IF NOT EXISTS"

    .line 45
    .line 46
    const-string v5, "embedded_cue_handoffs_source_delete"

    .line 47
    .line 48
    const-string v6, "AFTER DELETE ON"

    .line 49
    .line 50
    const-string v7, "folder_files"

    .line 51
    .line 52
    const-string v8, "BEGIN"

    .line 53
    .line 54
    const-string v9, "DELETE FROM"

    .line 55
    .line 56
    const-string v10, "embedded_cue_handoffs"

    .line 57
    .line 58
    const-string v11, "WHERE"

    .line 59
    .line 60
    const-string v12, "source_file_id"

    .line 61
    .line 62
    filled-new-array/range {v3 .. v14}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    const/16 v2, 0xf7

    .line 70
    .line 71
    if-lt v1, v2, :cond_0

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v3, "playlists_"

    .line 77
    .line 78
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v4, "playlists.playlist_path"

    .line 82
    .line 83
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    const-string v5, "DROP INDEX"

    .line 95
    .line 96
    const-string v6, "IF EXISTS"

    .line 97
    .line 98
    filled-new-array {v5, v6, v2}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v11

    .line 109
    invoke-static {v3, v11}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    const-string v12, "COLLATE NOCASE"

    .line 114
    .line 115
    const-string v13, ")"

    .line 116
    .line 117
    const-string v5, "CREATE INDEX"

    .line 118
    .line 119
    const-string v6, "IF NOT EXISTS"

    .line 120
    .line 121
    const-string v8, "ON"

    .line 122
    .line 123
    const-string v9, "playlists"

    .line 124
    .line 125
    const-string v10, "("

    .line 126
    .line 127
    filled-new-array/range {v5 .. v13}, [Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 132
    .line 133
    .line 134
    const-string v2, "playlists.file_mtime"

    .line 135
    .line 136
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    const-string v3, "INTEGER NOT NULL DEFAULT 0"

    .line 141
    .line 142
    const-string v4, "ALTER TABLE"

    .line 143
    .line 144
    const-string v5, "playlists"

    .line 145
    .line 146
    const-string v6, "ADD COLUMN"

    .line 147
    .line 148
    filled-new-array {v4, v5, v6, v2, v3}, [Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    const/16 v2, 0xf6

    .line 156
    .line 157
    if-lt v1, v2, :cond_1

    .line 158
    .line 159
    :goto_0
    return-void

    .line 160
    :cond_1
    const-string v1, "DROP TRIGGER IF EXISTS"

    .line 161
    .line 162
    const-string v2, "cue_parse_states_folders_delete"

    .line 163
    .line 164
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-static {v0, v3}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    const-string v3, "cue_parse_states_virtual_folder_delete"

    .line 172
    .line 173
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 178
    .line 179
    .line 180
    const-string v1, "DROP TABLE IF EXISTS"

    .line 181
    .line 182
    const-string v4, "cue_parse_states"

    .line 183
    .line 184
    filled-new-array {v1, v4}, [Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    const-string v12, "SELECT 1 FROM folders f1 WHERE f1.is_cue=1 AND f1.parent_id=f2.parent_id "

    .line 192
    .line 193
    const-string v13, "AND f1.name=f2.name COLLATE NOCASE AND f1._id<f2._id))"

    .line 194
    .line 195
    const-string v5, "UPDATE"

    .line 196
    .line 197
    const-string v6, "folder_files"

    .line 198
    .line 199
    const-string v7, "SET"

    .line 200
    .line 201
    const-string v8, "cue_folder_id=NULL"

    .line 202
    .line 203
    const-string v9, "WHERE"

    .line 204
    .line 205
    const-string v10, "cue_folder_id IN ("

    .line 206
    .line 207
    const-string v11, "SELECT f2._id FROM folders f2 WHERE f2.is_cue=1 AND EXISTS ("

    .line 208
    .line 209
    filled-new-array/range {v5 .. v13}, [Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    const-string v9, "SELECT 1 FROM folders f1 WHERE f1.is_cue=1 AND f1.parent_id=folders.parent_id "

    .line 217
    .line 218
    const-string v10, "AND f1.name=folders.name COLLATE NOCASE AND f1._id<folders._id)"

    .line 219
    .line 220
    const-string v5, "DELETE FROM"

    .line 221
    .line 222
    const-string v6, "folders"

    .line 223
    .line 224
    const-string v7, "WHERE"

    .line 225
    .line 226
    const-string v8, "is_cue=1 AND EXISTS ("

    .line 227
    .line 228
    filled-new-array/range {v5 .. v10}, [Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 233
    .line 234
    .line 235
    const-string v1, "CREATE TABLE"

    .line 236
    .line 237
    const-string v5, "(_id INTEGER PRIMARY KEY,parent_folder_id INTEGER NOT NULL,virtual_folder_id INTEGER,cue_name TEXT NOT NULL COLLATE NOCASE,cue_mtime INTEGER NOT NULL,cue_size INTEGER NOT NULL,state INTEGER NOT NULL CHECK(state IN (0,1,2,3)))"

    .line 238
    .line 239
    filled-new-array {v1, v4, v5}, [Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    const-string v1, "cue_parse_states_parent_name"

    .line 247
    .line 248
    const-string v5, "(parent_folder_id, cue_name COLLATE NOCASE)"

    .line 249
    .line 250
    const-string v6, "CREATE UNIQUE INDEX"

    .line 251
    .line 252
    const-string v7, "ON"

    .line 253
    .line 254
    filled-new-array {v6, v1, v7, v4, v5}, [Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 259
    .line 260
    .line 261
    const-string v1, "cue_parse_states_virtual_folder"

    .line 262
    .line 263
    const-string v5, "(virtual_folder_id) WHERE virtual_folder_id IS NOT NULL"

    .line 264
    .line 265
    const-string v6, "CREATE INDEX"

    .line 266
    .line 267
    filled-new-array {v6, v1, v7, v4, v5}, [Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 272
    .line 273
    .line 274
    const-string v1, "AFTER DELETE ON folders BEGIN DELETE FROM"

    .line 275
    .line 276
    const-string v5, "WHERE parent_folder_id=OLD._id;END"

    .line 277
    .line 278
    const-string v6, "CREATE TRIGGER"

    .line 279
    .line 280
    filled-new-array {v6, v2, v1, v4, v5}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 285
    .line 286
    .line 287
    const-string v1, " AFTER DELETE ON folders BEGIN UPDATE "

    .line 288
    .line 289
    const-string v2, " SET virtual_folder_id=NULL WHERE virtual_folder_id=OLD._id;END"

    .line 290
    .line 291
    const-string v5, "CREATE TRIGGER "

    .line 292
    .line 293
    filled-new-array {v5, v3, v1, v4, v2}, [Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    invoke-static {v0, v1}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 298
    .line 299
    .line 300
    return-void
.end method

.method private final u0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 3

    .line 1
    const-string p2, "url"

    .line 2
    .line 3
    const-string p3, " TEXT"

    .line 4
    .line 5
    const-string v0, "ALTER TABLE "

    .line 6
    .line 7
    const-string v1, "folder_files"

    .line 8
    .line 9
    const-string v2, " ADD COLUMN "

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, p2, p3}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private final v0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 7

    .line 1
    const-string p2, "ALTER TABLE "

    .line 2
    .line 3
    const-string p3, "folder_files"

    .line 4
    .line 5
    const-string v0, " ADD COLUMN "

    .line 6
    .line 7
    const-string v1, "file_path"

    .line 8
    .line 9
    const-string v2, " TEXT"

    .line 10
    .line 11
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {p1, v3}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v3, "_file_path_index on "

    .line 19
    .line 20
    const-string v4, "(file_path COLLATE NOCASE)"

    .line 21
    .line 22
    const-string v5, "CREATE INDEX "

    .line 23
    .line 24
    filled-new-array {v5, p3, v3, p3, v4}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {p1, v3}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v3, "bit_rate"

    .line 32
    .line 33
    const-string v4, " INTEGER"

    .line 34
    .line 35
    filled-new-array {p2, p3, v0, v3, v4}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-static {p1, p3}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p3, "raw_files"

    .line 43
    .line 44
    const-string v5, "last_pos"

    .line 45
    .line 46
    const-string v6, " INTEGER NOT NULL DEFAULT 0"

    .line 47
    .line 48
    filled-new-array {p2, p3, v0, v5, v6}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-static {p1, v5}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v5, "folder_files.user_added"

    .line 56
    .line 57
    invoke-static {v5}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    filled-new-array {p2, p3, v0, v5, v6}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-static {p1, v5}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {p1, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    filled-new-array {p2, p3, v0, v3, v4}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {p1, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v1, "disc"

    .line 83
    .line 84
    filled-new-array {p2, p3, v0, v1, v6}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method private final w0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 11

    .line 1
    const-string p2, "DROP TABLE IF EXISTS "

    .line 2
    .line 3
    const-string p3, "cat_stats"

    .line 4
    .line 5
    filled-new-array {p2, p3}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v9, "dur_meta STRING"

    .line 13
    .line 14
    const-string v10, ")"

    .line 15
    .line 16
    const-string v0, "CREATE TABLE "

    .line 17
    .line 18
    const-string v1, "cat_stats"

    .line 19
    .line 20
    const-string v2, " ("

    .line 21
    .line 22
    const-string v3, "_id INTEGER PRIMARY KEY,"

    .line 23
    .line 24
    const-string v4, "type INTEGER NOT NULL,"

    .line 25
    .line 26
    const-string v5, "ref_id INTEGER NOT NULL,"

    .line 27
    .line 28
    const-string v6, "ref_id2 INTEGER NOT NULL,"

    .line 29
    .line 30
    const-string v7, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 31
    .line 32
    const-string v8, "duration INTEGER NOT NULL DEFAULT 0,"

    .line 33
    .line 34
    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p2, "_unique ON "

    .line 42
    .line 43
    const-string v0, "(type, ref_id, ref_id2)"

    .line 44
    .line 45
    const-string v1, "CREATE UNIQUE INDEX "

    .line 46
    .line 47
    filled-new-array {v1, p3, p2, p3, v0}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string p2, "_year ON "

    .line 55
    .line 56
    const-string p3, "(year)"

    .line 57
    .line 58
    const-string v0, "CREATE INDEX "

    .line 59
    .line 60
    const-string v1, "folder_files"

    .line 61
    .line 62
    filled-new-array {v0, v1, p2, v1, p3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private final x0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 3

    .line 1
    const-string p2, "sort_order"

    .line 2
    .line 3
    const-string p3, " INTEGER"

    .line 4
    .line 5
    const-string v0, "ALTER TABLE "

    .line 6
    .line 7
    const-string v1, "folders"

    .line 8
    .line 9
    const-string v2, " ADD COLUMN "

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, p2, p3}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p2, "_sort_order_path ON "

    .line 19
    .line 20
    const-string p3, "(sort_order, path COLLATE NOCASE)"

    .line 21
    .line 22
    const-string v0, "CREATE INDEX "

    .line 23
    .line 24
    filled-new-array {v0, v1, p2, v1, p3}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private final y0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 3

    .line 1
    const-string p2, "track_number_alt"

    .line 2
    .line 3
    const-string p3, " INTEGER"

    .line 4
    .line 5
    const-string v0, "ALTER TABLE "

    .line 6
    .line 7
    const-string v1, "folder_files"

    .line 8
    .line 9
    const-string v2, " ADD COLUMN "

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, p2, p3}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p2, " SET track_number_alt=track_number"

    .line 19
    .line 20
    const-string p3, "UPDATE "

    .line 21
    .line 22
    filled-new-array {p3, v1, p2}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string p2, "DROP INDEX "

    .line 30
    .line 31
    const-string v0, "folder_files_track_number"

    .line 32
    .line 33
    filled-new-array {p2, v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p2, "_track_number_title_tag ON "

    .line 41
    .line 42
    const-string v0, "(track_number, title_tag COLLATE NOCASE)"

    .line 43
    .line 44
    const-string v2, "CREATE INDEX "

    .line 45
    .line 46
    filled-new-array {v2, v1, p2, v1, v0}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string p2, "_track_number_alt_title_tag ON "

    .line 54
    .line 55
    const-string v0, "(track_number_alt, title_tag COLLATE NOCASE)"

    .line 56
    .line 57
    filled-new-array {v2, v1, p2, v1, v0}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string p2, "folders"

    .line 65
    .line 66
    const-string v0, " SET sort_order=NULL"

    .line 67
    .line 68
    filled-new-array {p3, p2, v0}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p1, p2}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private final z0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "DROP TABLE IF EXISTS "

    .line 4
    .line 5
    const-string v2, "bookmarks"

    .line 6
    .line 7
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v12, "created_at INTEGER"

    .line 15
    .line 16
    const-string v13, ")"

    .line 17
    .line 18
    const-string v3, "CREATE TABLE "

    .line 19
    .line 20
    const-string v4, "bookmarks"

    .line 21
    .line 22
    const-string v5, " ("

    .line 23
    .line 24
    const-string v6, "_id INTEGER PRIMARY KEY,"

    .line 25
    .line 26
    const-string v7, "folder_file_id INTEGER,"

    .line 27
    .line 28
    const-string v8, "offset_ms INTEGER,"

    .line 29
    .line 30
    const-string v9, "meta TEXT,"

    .line 31
    .line 32
    const-string v10, "sort INTEGER,"

    .line 33
    .line 34
    const-string v11, "shuffle_order INTEGER DEFAULT 0,"

    .line 35
    .line 36
    filled-new-array/range {v3 .. v13}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v1, "bookmark_folder_file_id_index on "

    .line 44
    .line 45
    const-string v3, "(folder_file_id)"

    .line 46
    .line 47
    const-string v4, "CREATE INDEX IF NOT EXISTS "

    .line 48
    .line 49
    filled-new-array {v4, v1, v2, v3}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string v1, "bookmark_sort_index on "

    .line 57
    .line 58
    const-string v3, "(sort)"

    .line 59
    .line 60
    filled-new-array {v4, v1, v2, v3}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "_shuffle_order ON "

    .line 68
    .line 69
    const-string v3, "(shuffle_order)"

    .line 70
    .line 71
    filled-new-array {v4, v2, v1, v2, v3}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v1, "DROP TRIGGER IF EXISTS "

    .line 79
    .line 80
    const-string v2, " folder_files_trigger"

    .line 81
    .line 82
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v18, " WHERE folder_file_id = old._id;"

    .line 90
    .line 91
    const-string v19, "END"

    .line 92
    .line 93
    const-string v2, "CREATE TRIGGER "

    .line 94
    .line 95
    const-string v3, " folder_files_trigger"

    .line 96
    .line 97
    const-string v4, " BEFORE DELETE ON "

    .line 98
    .line 99
    const-string v5, "folder_files"

    .line 100
    .line 101
    const-string v6, " BEGIN "

    .line 102
    .line 103
    const-string v7, "DELETE FROM "

    .line 104
    .line 105
    const-string v8, "queue"

    .line 106
    .line 107
    const-string v9, " WHERE folder_file_id = old._id;"

    .line 108
    .line 109
    const-string v10, "DELETE FROM "

    .line 110
    .line 111
    const-string v11, "genre_entries"

    .line 112
    .line 113
    const-string v12, " WHERE folder_file_id = old._id;"

    .line 114
    .line 115
    const-string v13, "DELETE FROM "

    .line 116
    .line 117
    const-string v14, "eq_preset_songs"

    .line 118
    .line 119
    const-string v15, " WHERE file_id = old._id;"

    .line 120
    .line 121
    const-string v16, "DELETE FROM "

    .line 122
    .line 123
    const-string v17, "bookmarks"

    .line 124
    .line 125
    filled-new-array/range {v2 .. v19}, [Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-static {v0, v1}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    return-void
.end method


# virtual methods
.method public Z()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/qp0;->K:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/uh;->Z()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0

    .line 11
    :pswitch_0
    const/4 v0, 0x0

    .line 12
    throw v0

    .line 13
    :pswitch_1
    const/4 v0, 0x0

    .line 14
    throw v0

    .line 15
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final l0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 32

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p0

    .line 4
    .line 5
    iget v0, v2, Lׅ/qp0;->K:I

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    if-lez p3, :cond_0

    .line 11
    .line 12
    const-string v21, "Headphonecom harman over-ear 2018"

    .line 13
    .line 14
    const-string v22, "Headphone.com Legacy over-ear"

    .line 15
    .line 16
    const-string v3, "Harman over-ear 2018"

    .line 17
    .line 18
    const-string v4, "Oratory1990 over-ear"

    .line 19
    .line 20
    const-string v5, "Harman in-ear 2019v2"

    .line 21
    .line 22
    const-string v6, "Crinacle 711 in-ear"

    .line 23
    .line 24
    const-string v7, "Rtings harman over-ear 2018"

    .line 25
    .line 26
    const-string v8, "Rtings over-ear"

    .line 27
    .line 28
    const-string v9, "Rtings harman in-ear 2019v2"

    .line 29
    .line 30
    const-string v10, "Rtings in-ear"

    .line 31
    .line 32
    const-string v11, "Gras 43ag-7 harman over-ear 2018"

    .line 33
    .line 34
    const-string v12, "Crinacle GRAS 43AG-7 over-ear"

    .line 35
    .line 36
    const-string v13, "Ears-711 harman over-ear 2018"

    .line 37
    .line 38
    const-string v14, "Crinacle EARS + 711 over-ear"

    .line 39
    .line 40
    const-string v15, "Innerfidelity harman over-ear 2018"

    .line 41
    .line 42
    const-string v16, "Innerfidelity over-ear"

    .line 43
    .line 44
    const-string v17, "Innerfidelity harman in-ear 2019v2"

    .line 45
    .line 46
    const-string v18, "Innerfidelity in-ear"

    .line 47
    .line 48
    const-string v19, "Headphonecom harman in-ear 2019v2"

    .line 49
    .line 50
    const-string v20, "Headphone.com Legacy in-ear"

    .line 51
    .line 52
    filled-new-array/range {v3 .. v22}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v3, 0x0

    .line 57
    :goto_0
    const/16 v4, 0x14

    .line 58
    .line 59
    if-ge v3, v4, :cond_0

    .line 60
    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v5, "SET meta="

    .line 64
    .line 65
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    add-int/lit8 v5, v3, 0x1

    .line 69
    .line 70
    aget-object v5, v0, v5

    .line 71
    .line 72
    invoke-static {v5}, Landroid/database/DatabaseUtils;->sqlEscapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v5, " WHERE meta="

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    aget-object v5, v0, v3

    .line 85
    .line 86
    invoke-static {v5}, Landroid/database/DatabaseUtils;->sqlEscapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const-string v5, "UPDATE"

    .line 98
    .line 99
    const-string v6, "eq_presets"

    .line 100
    .line 101
    filled-new-array {v5, v6, v4}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-static {v1, v4}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    add-int/lit8 v3, v3, 0x2

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_0
    return-void

    .line 112
    :pswitch_0
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->G0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_1
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->F0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_2
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->E0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :pswitch_3
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->D0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :pswitch_4
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->C0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :pswitch_5
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->B0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :pswitch_6
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->A0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :pswitch_7
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->z0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :pswitch_8
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->y0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :pswitch_9
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->x0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :pswitch_a
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->w0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :pswitch_b
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->v0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :pswitch_c
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->u0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :pswitch_d
    const-string v8, "folder_files"

    .line 165
    .line 166
    const-string v9, "(title_tag COLLATE NOCASE)"

    .line 167
    .line 168
    const-string v4, "CREATE INDEX IF NOT EXISTS "

    .line 169
    .line 170
    const-string v5, "folder_files"

    .line 171
    .line 172
    const-string v6, "_title_tag"

    .line 173
    .line 174
    const-string v7, " on "

    .line 175
    .line 176
    filled-new-array/range {v4 .. v9}, [Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :pswitch_e
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->t0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :pswitch_f
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->s0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :pswitch_10
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->r0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :pswitch_11
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->q0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :pswitch_12
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->p0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :pswitch_13
    const-string v0, "=1 WHERE folder_id IS NULL AND file_type=23 AND (SELECT _id FROM playlist_entries WHERE folder_file_id=folder_files._id) IS NULL"

    .line 205
    .line 206
    const-string v3, "UPDATE folder_files SET "

    .line 207
    .line 208
    const-string v4, "folder_files.user_added"

    .line 209
    .line 210
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    const-string v6, " INTEGER NOT NULL DEFAULT 0"

    .line 215
    .line 216
    const-string v7, "ALTER TABLE "

    .line 217
    .line 218
    const-string v8, "folder_files"

    .line 219
    .line 220
    const-string v9, " ADD COLUMN "

    .line 221
    .line 222
    filled-new-array {v7, v8, v9, v5, v6}, [Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    invoke-static {v1, v5}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v9

    .line 233
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v13

    .line 237
    const-string v14, ")"

    .line 238
    .line 239
    const-string v6, "CREATE INDEX IF NOT EXISTS "

    .line 240
    .line 241
    const-string v7, "folder_files"

    .line 242
    .line 243
    const-string v8, "_"

    .line 244
    .line 245
    const-string v10, " on "

    .line 246
    .line 247
    const-string v11, "folder_files"

    .line 248
    .line 249
    const-string v12, "("

    .line 250
    .line 251
    filled-new-array/range {v6 .. v14}, [Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    invoke-static {v1, v5}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 278
    .line 279
    .line 280
    goto :goto_1

    .line 281
    :catchall_0
    move-exception v0

    .line 282
    const-string v3, "M96"

    .line 283
    .line 284
    const-string v4, ""

    .line 285
    .line 286
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 287
    .line 288
    .line 289
    :goto_1
    const-string v0, "genre_entries"

    .line 290
    .line 291
    const-string v3, "(SELECT COUNT(*) FROM folder_files WHERE folder_file_id=folder_files._id)=0"

    .line 292
    .line 293
    const/4 v4, 0x0

    .line 294
    invoke-virtual {v1, v0, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    const-string v5, "folder_file_id IN (SELECT _id FROM folder_files WHERE file_type=23)"

    .line 298
    .line 299
    invoke-virtual {v1, v0, v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 300
    .line 301
    .line 302
    const-string v0, "queue"

    .line 303
    .line 304
    invoke-virtual {v1, v0, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 305
    .line 306
    .line 307
    const-string v0, "eq_preset_songs"

    .line 308
    .line 309
    const-string v3, "(SELECT COUNT(*) FROM folder_files WHERE file_id=folder_files._id)=0"

    .line 310
    .line 311
    invoke-virtual {v1, v0, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :pswitch_14
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->o0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :pswitch_15
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->n0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 320
    .line 321
    .line 322
    return-void

    .line 323
    :pswitch_16
    const-string v3, ""

    .line 324
    .line 325
    const-string v4, "M90_playlists"

    .line 326
    .line 327
    const-string v5, "ALTER TABLE "

    .line 328
    .line 329
    const-string v0, "folders"

    .line 330
    .line 331
    const-string v6, " ADD COLUMN "

    .line 332
    .line 333
    const-string v7, "parent_label"

    .line 334
    .line 335
    const-string v8, " TEXT"

    .line 336
    .line 337
    filled-new-array {v5, v0, v6, v7, v8}, [Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    invoke-static {v1, v7}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    const-string v7, " SET parent_label=parent_name"

    .line 345
    .line 346
    const-string v9, "UPDATE "

    .line 347
    .line 348
    filled-new-array {v9, v0, v7}, [Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v7

    .line 352
    invoke-static {v1, v7}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    const/4 v7, 0x0

    .line 356
    :try_start_1
    const-string v10, " SET parent_name=? WHERE _id=?"

    .line 357
    .line 358
    filled-new-array {v9, v0, v10}, [Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 367
    .line 368
    .line 369
    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 370
    :try_start_2
    const-string v0, "SELECT "

    .line 371
    .line 372
    const-string v10, "_id"

    .line 373
    .line 374
    const-string v11, ", "

    .line 375
    .line 376
    const-string v12, "path"

    .line 377
    .line 378
    const-string v13, " FROM folders"

    .line 379
    .line 380
    filled-new-array {v0, v10, v11, v12, v13}, [Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v1, v0, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    if-eqz v7, :cond_3

    .line 393
    .line 394
    :goto_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    if-eqz v0, :cond_2

    .line 399
    .line 400
    const/4 v0, 0x0

    .line 401
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 402
    .line 403
    .line 404
    move-result-wide v10

    .line 405
    const/4 v0, 0x1

    .line 406
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v12

    .line 410
    invoke-static {v12}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 411
    .line 412
    .line 413
    move-result v13

    .line 414
    if-nez v13, :cond_1

    .line 415
    .line 416
    invoke-static {v12}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v12

    .line 420
    goto :goto_3

    .line 421
    :catchall_1
    move-exception v0

    .line 422
    move-object v7, v9

    .line 423
    goto :goto_4

    .line 424
    :cond_1
    const-string v12, "/"

    .line 425
    .line 426
    :goto_3
    invoke-virtual {v9, v0, v12}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 427
    .line 428
    .line 429
    const/4 v0, 0x2

    .line 430
    invoke-virtual {v9, v0, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 431
    .line 432
    .line 433
    :try_start_3
    invoke-virtual {v9}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 434
    .line 435
    .line 436
    goto :goto_2

    .line 437
    :catchall_2
    move-exception v0

    .line 438
    :try_start_4
    invoke-static {v4, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 439
    .line 440
    .line 441
    goto :goto_2

    .line 442
    :cond_2
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 443
    .line 444
    .line 445
    :cond_3
    invoke-static {v9}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 446
    .line 447
    .line 448
    goto :goto_5

    .line 449
    :catchall_3
    move-exception v0

    .line 450
    :goto_4
    :try_start_5
    invoke-static {v4, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 451
    .line 452
    .line 453
    invoke-static {v7}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 454
    .line 455
    .line 456
    :goto_5
    const-string v0, "folder_path"

    .line 457
    .line 458
    const-string v3, "playlist_entries"

    .line 459
    .line 460
    filled-new-array {v5, v3, v6, v0, v8}, [Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-static {v1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    const-string v0, "file_name"

    .line 468
    .line 469
    filled-new-array {v5, v3, v6, v0, v8}, [Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    invoke-static {v1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    const-string v0, "cue_offset_ms"

    .line 477
    .line 478
    const-string v4, " INTEGER"

    .line 479
    .line 480
    filled-new-array {v5, v3, v6, v0, v4}, [Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-static {v1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    const-string v11, "folder_files"

    .line 488
    .line 489
    const-string v12, " ON folder_id=folders._id WHERE folder_files._id=folder_file_id)"

    .line 490
    .line 491
    const-string v3, "UPDATE "

    .line 492
    .line 493
    const-string v4, "playlist_entries"

    .line 494
    .line 495
    const-string v5, " SET file_name=(SELECT name FROM "

    .line 496
    .line 497
    const-string v6, "folder_files"

    .line 498
    .line 499
    const-string v7, " WHERE _id=folder_file_id), "

    .line 500
    .line 501
    const-string v8, "folder_path=(SELECT path FROM "

    .line 502
    .line 503
    const-string v9, "folders"

    .line 504
    .line 505
    const-string v10, " INNER JOIN "

    .line 506
    .line 507
    filled-new-array/range {v3 .. v12}, [Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    invoke-static {v1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    const-string v7, "folder_files"

    .line 515
    .line 516
    const-string v8, " INNER JOIN folders ON folders._id=folder_files.folder_id AND folders.is_cue!=0 WHERE folder_files._id=folder_file_id)"

    .line 517
    .line 518
    const-string v3, "UPDATE "

    .line 519
    .line 520
    const-string v4, "playlist_entries"

    .line 521
    .line 522
    const-string v5, " SET cue_offset_ms=("

    .line 523
    .line 524
    const-string v6, "SELECT offset_ms FROM "

    .line 525
    .line 526
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-static {v1, v0}, Lׅ/uh;->c0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    return-void

    .line 534
    :catchall_4
    move-exception v0

    .line 535
    invoke-static {v7}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 536
    .line 537
    .line 538
    throw v0

    .line 539
    :pswitch_17
    const-string v0, " ADD COLUMN "

    .line 540
    .line 541
    const-string v3, "ALTER TABLE "

    .line 542
    .line 543
    const-string v4, "folders"

    .line 544
    .line 545
    const-string v5, ""

    .line 546
    .line 547
    const-string v6, "M85"

    .line 548
    .line 549
    :try_start_6
    const-string v7, "playlists"

    .line 550
    .line 551
    const-string v8, "num_all_files"

    .line 552
    .line 553
    const-string v9, " INTEGER NOT NULL DEFAULT 0"

    .line 554
    .line 555
    filled-new-array {v3, v7, v0, v8, v9}, [Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v7

    .line 559
    invoke-static {v7}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v7

    .line 563
    invoke-virtual {v1, v7}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 564
    .line 565
    .line 566
    goto :goto_6

    .line 567
    :catch_0
    invoke-static {v6, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 568
    .line 569
    .line 570
    :goto_6
    :try_start_7
    const-string v7, "sort_path"

    .line 571
    .line 572
    const-string v8, " TEXT"

    .line 573
    .line 574
    filled-new-array {v3, v4, v0, v7, v8}, [Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 583
    .line 584
    .line 585
    goto :goto_7

    .line 586
    :catch_1
    invoke-static {v6, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 587
    .line 588
    .line 589
    :goto_7
    :try_start_8
    const-string v0, "CREATE INDEX "

    .line 590
    .line 591
    const-string v3, "folders_sort_path_index"

    .line 592
    .line 593
    const-string v7, " ON "

    .line 594
    .line 595
    const-string v8, "(sort_path COLLATE NOCASE)"

    .line 596
    .line 597
    filled-new-array {v0, v3, v7, v4, v8}, [Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    .line 606
    .line 607
    .line 608
    goto :goto_8

    .line 609
    :catch_2
    invoke-static {v6, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 610
    .line 611
    .line 612
    :goto_8
    :try_start_9
    const-string v0, "UPDATE "

    .line 613
    .line 614
    const-string v3, " SET "

    .line 615
    .line 616
    const-string v7, "sort_path="

    .line 617
    .line 618
    const-string v8, "(CASE is_cue WHEN 0 THEN path WHEN 1 THEN path||name||\'/\' ELSE path||name END)"

    .line 619
    .line 620
    filled-new-array {v0, v4, v3, v7, v8}, [Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v0

    .line 628
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    .line 629
    .line 630
    .line 631
    goto :goto_9

    .line 632
    :catch_3
    invoke-static {v6, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 633
    .line 634
    .line 635
    :goto_9
    return-void

    .line 636
    :pswitch_18
    invoke-direct/range {p0 .. p3}, Lׅ/qp0;->m0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 637
    .line 638
    .line 639
    return-void

    .line 640
    :pswitch_19
    const-string v3, "composers"

    .line 641
    .line 642
    const-string v4, "genres"

    .line 643
    .line 644
    const-string v5, "artist_albums"

    .line 645
    .line 646
    const-string v6, "album_artists"

    .line 647
    .line 648
    const-string v7, "artists"

    .line 649
    .line 650
    const-string v8, "albums"

    .line 651
    .line 652
    const-string v9, "folders"

    .line 653
    .line 654
    const-string v10, "queue"

    .line 655
    .line 656
    const-string v0, "folder_files"

    .line 657
    .line 658
    const-string v11, ""

    .line 659
    .line 660
    const-string v12, "M80_beta30"

    .line 661
    .line 662
    const-string v13, "(shuffle_order)"

    .line 663
    .line 664
    const-string v14, "_shuffle_order ON "

    .line 665
    .line 666
    const-string v15, "CREATE INDEX IF NOT EXISTS "

    .line 667
    .line 668
    const-string v2, " INTEGER DEFAULT 0"

    .line 669
    .line 670
    move-object/from16 p2, v3

    .line 671
    .line 672
    const-string v3, "shuffle_order"

    .line 673
    .line 674
    move-object/from16 p3, v4

    .line 675
    .line 676
    const-string v4, " ADD COLUMN "

    .line 677
    .line 678
    move-object/from16 v16, v5

    .line 679
    .line 680
    const-string v5, "ALTER TABLE "

    .line 681
    .line 682
    :try_start_a
    filled-new-array {v5, v0, v4, v3, v2}, [Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v17
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    .line 686
    move-object/from16 v18, v6

    .line 687
    .line 688
    :try_start_b
    invoke-static/range {v17 .. v17}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v6

    .line 692
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    filled-new-array {v15, v0, v14, v0, v13}, [Ljava/lang/String;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4

    .line 704
    .line 705
    .line 706
    goto :goto_b

    .line 707
    :catch_4
    move-exception v0

    .line 708
    goto :goto_a

    .line 709
    :catch_5
    move-exception v0

    .line 710
    move-object/from16 v18, v6

    .line 711
    .line 712
    :goto_a
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 713
    .line 714
    .line 715
    :goto_b
    :try_start_c
    filled-new-array {v5, v10, v4, v3, v2}, [Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    filled-new-array {v15, v10, v14, v10, v13}, [Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v0

    .line 730
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_6

    .line 735
    .line 736
    .line 737
    goto :goto_c

    .line 738
    :catch_6
    move-exception v0

    .line 739
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 740
    .line 741
    .line 742
    :goto_c
    :try_start_d
    filled-new-array {v5, v9, v4, v3, v2}, [Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v0

    .line 750
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 751
    .line 752
    .line 753
    filled-new-array {v15, v9, v14, v9, v13}, [Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v0

    .line 757
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_7

    .line 762
    .line 763
    .line 764
    goto :goto_d

    .line 765
    :catch_7
    move-exception v0

    .line 766
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 767
    .line 768
    .line 769
    :goto_d
    :try_start_e
    filled-new-array {v5, v8, v4, v3, v2}, [Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 778
    .line 779
    .line 780
    filled-new-array {v15, v8, v14, v8, v13}, [Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_8

    .line 789
    .line 790
    .line 791
    goto :goto_e

    .line 792
    :catch_8
    move-exception v0

    .line 793
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 794
    .line 795
    .line 796
    :goto_e
    :try_start_f
    filled-new-array {v5, v7, v4, v3, v2}, [Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    filled-new-array {v15, v7, v14, v7, v13}, [Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    move-result-object v0

    .line 811
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 812
    .line 813
    .line 814
    move-result-object v0

    .line 815
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_9

    .line 816
    .line 817
    .line 818
    :goto_f
    move-object/from16 v6, v18

    .line 819
    .line 820
    goto :goto_10

    .line 821
    :catch_9
    move-exception v0

    .line 822
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 823
    .line 824
    .line 825
    goto :goto_f

    .line 826
    :goto_10
    :try_start_10
    filled-new-array {v5, v6, v4, v3, v2}, [Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v0

    .line 830
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 831
    .line 832
    .line 833
    move-result-object v0

    .line 834
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    filled-new-array {v15, v6, v14, v6, v13}, [Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v0

    .line 841
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 842
    .line 843
    .line 844
    move-result-object v0

    .line 845
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_a

    .line 846
    .line 847
    .line 848
    :goto_11
    move-object/from16 v6, v16

    .line 849
    .line 850
    goto :goto_12

    .line 851
    :catch_a
    move-exception v0

    .line 852
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 853
    .line 854
    .line 855
    goto :goto_11

    .line 856
    :goto_12
    :try_start_11
    filled-new-array {v5, v6, v4, v3, v2}, [Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 865
    .line 866
    .line 867
    filled-new-array {v15, v6, v14, v6, v13}, [Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_b

    .line 876
    .line 877
    .line 878
    :goto_13
    move-object/from16 v6, p3

    .line 879
    .line 880
    goto :goto_14

    .line 881
    :catch_b
    move-exception v0

    .line 882
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 883
    .line 884
    .line 885
    goto :goto_13

    .line 886
    :goto_14
    :try_start_12
    filled-new-array {v5, v6, v4, v3, v2}, [Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 895
    .line 896
    .line 897
    filled-new-array {v15, v6, v14, v6, v13}, [Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_c

    .line 906
    .line 907
    .line 908
    :goto_15
    move-object/from16 v6, p2

    .line 909
    .line 910
    goto :goto_16

    .line 911
    :catch_c
    move-exception v0

    .line 912
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 913
    .line 914
    .line 915
    goto :goto_15

    .line 916
    :goto_16
    :try_start_13
    filled-new-array {v5, v6, v4, v3, v2}, [Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v0

    .line 920
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 921
    .line 922
    .line 923
    move-result-object v0

    .line 924
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 925
    .line 926
    .line 927
    filled-new-array {v15, v6, v14, v6, v13}, [Ljava/lang/String;

    .line 928
    .line 929
    .line 930
    move-result-object v0

    .line 931
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v0

    .line 935
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_d

    .line 936
    .line 937
    .line 938
    goto :goto_17

    .line 939
    :catch_d
    move-exception v0

    .line 940
    invoke-static {v12, v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 941
    .line 942
    .line 943
    :goto_17
    return-void

    .line 944
    :pswitch_1a
    const-string v0, "album_artists"

    .line 945
    .line 946
    const-string v2, "CREATE INDEX "

    .line 947
    .line 948
    const-string v3, " INTEGER"

    .line 949
    .line 950
    const-string v4, "album_artist_id"

    .line 951
    .line 952
    const-string v5, " ADD COLUMN "

    .line 953
    .line 954
    const-string v6, "ALTER TABLE "

    .line 955
    .line 956
    const-string v7, "albums"

    .line 957
    .line 958
    const-string v8, "folder_files"

    .line 959
    .line 960
    :try_start_14
    filled-new-array {v6, v8, v5, v4, v3}, [Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    move-result-object v9

    .line 964
    invoke-static {v9}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v9

    .line 968
    invoke-virtual {v1, v9}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 969
    .line 970
    .line 971
    const-string v9, "CREATE INDEX IF NOT EXISTS "

    .line 972
    .line 973
    const-string v10, "_album_artist_id_id ON "

    .line 974
    .line 975
    const-string v11, "(album_artist_id)"

    .line 976
    .line 977
    filled-new-array {v9, v8, v10, v8, v11}, [Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v9

    .line 981
    invoke-static {v9}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v9

    .line 985
    invoke-virtual {v1, v9}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    const-string v10, "CREATE TABLE IF NOT EXISTS "

    .line 989
    .line 990
    const-string v11, "album_artists"

    .line 991
    .line 992
    const-string v12, " ("

    .line 993
    .line 994
    const-string v13, "_id INTEGER PRIMARY KEY,"

    .line 995
    .line 996
    const-string v14, "album_artist TEXT NOT NULL,"

    .line 997
    .line 998
    const-string v15, "album_artist_sort TEXT NOT NULL,"

    .line 999
    .line 1000
    const-string v16, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 1001
    .line 1002
    const-string v17, "ssid INTEGER NOT NULL DEFAULT 0,"

    .line 1003
    .line 1004
    const-string v18, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 1005
    .line 1006
    const-string v19, "created_at INTEGER"

    .line 1007
    .line 1008
    const-string v20, ")"

    .line 1009
    .line 1010
    filled-new-array/range {v10 .. v20}, [Ljava/lang/String;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v9

    .line 1014
    invoke-static {v9}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v9

    .line 1018
    invoke-virtual {v1, v9}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1019
    .line 1020
    .line 1021
    const-string v9, "_album_artist_sort ON "

    .line 1022
    .line 1023
    const-string v10, "(album_artist_sort COLLATE NOCASE)"

    .line 1024
    .line 1025
    filled-new-array {v2, v0, v9, v0, v10}, [Ljava/lang/String;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v0

    .line 1029
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v0

    .line 1033
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1034
    .line 1035
    .line 1036
    const-string v0, "_album ON "

    .line 1037
    .line 1038
    const-string v9, "(album COLLATE NOCASE)"

    .line 1039
    .line 1040
    filled-new-array {v2, v7, v0, v7, v9}, [Ljava/lang/String;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v0

    .line 1044
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v0

    .line 1048
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1049
    .line 1050
    .line 1051
    const-string v0, "UPDATE "

    .line 1052
    .line 1053
    const-string v2, " SET tag_status=0"

    .line 1054
    .line 1055
    filled-new-array {v0, v8, v2}, [Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v0

    .line 1059
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    filled-new-array {v6, v7, v5, v4, v3}, [Ljava/lang/String;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v0

    .line 1070
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v0

    .line 1074
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_e

    .line 1075
    .line 1076
    .line 1077
    goto :goto_18

    .line 1078
    :catch_e
    move-exception v0

    .line 1079
    const-string v1, "M76_alpha"

    .line 1080
    .line 1081
    const-string v2, ""

    .line 1082
    .line 1083
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1084
    .line 1085
    .line 1086
    :goto_18
    return-void

    .line 1087
    :pswitch_1b
    const-string v0, "(file_id)"

    .line 1088
    .line 1089
    const-string v2, " eq_preset_song_file_id_index on "

    .line 1090
    .line 1091
    const-string v3, "CREATE UNIQUE INDEX"

    .line 1092
    .line 1093
    const-string v4, "DELETE FROM "

    .line 1094
    .line 1095
    const-string v5, "artist_albums"

    .line 1096
    .line 1097
    const-string v6, "genres"

    .line 1098
    .line 1099
    const-string v7, "composers"

    .line 1100
    .line 1101
    const-string v8, "artists"

    .line 1102
    .line 1103
    const-string v9, "albums"

    .line 1104
    .line 1105
    const-string v10, "queue"

    .line 1106
    .line 1107
    const-string v11, "DROP INDEX IF EXISTS"

    .line 1108
    .line 1109
    const-string v12, "created_at"

    .line 1110
    .line 1111
    const-string v13, "played_at"

    .line 1112
    .line 1113
    const-string v14, "eq_preset_songs"

    .line 1114
    .line 1115
    const-string v15, "genre_entries"

    .line 1116
    .line 1117
    move-object/from16 p2, v0

    .line 1118
    .line 1119
    const-string v0, " INTEGER NOT NULL DEFAULT 0"

    .line 1120
    .line 1121
    move-object/from16 p3, v2

    .line 1122
    .line 1123
    const-string v2, "folders"

    .line 1124
    .line 1125
    move-object/from16 v16, v3

    .line 1126
    .line 1127
    const-string v3, " INTEGER"

    .line 1128
    .line 1129
    move-object/from16 v17, v4

    .line 1130
    .line 1131
    const-string v4, " ADD COLUMN "

    .line 1132
    .line 1133
    move-object/from16 v18, v14

    .line 1134
    .line 1135
    const-string v14, "ALTER TABLE "

    .line 1136
    .line 1137
    move-object/from16 v19, v5

    .line 1138
    .line 1139
    const-string v5, "CREATE INDEX IF NOT EXISTS "

    .line 1140
    .line 1141
    move-object/from16 v20, v15

    .line 1142
    .line 1143
    const-string v15, "folder_files"

    .line 1144
    .line 1145
    move-object/from16 v21, v6

    .line 1146
    .line 1147
    :try_start_15
    const-string v6, "_name ON "

    .line 1148
    .line 1149
    move-object/from16 v22, v7

    .line 1150
    .line 1151
    const-string v7, "(name)"

    .line 1152
    .line 1153
    filled-new-array {v5, v2, v6, v2, v7}, [Ljava/lang/String;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v6

    .line 1157
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v6

    .line 1161
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1162
    .line 1163
    .line 1164
    const-string v6, " folders_is_cue ON "

    .line 1165
    .line 1166
    const-string v7, "(is_cue)"

    .line 1167
    .line 1168
    filled-new-array {v5, v6, v2, v7}, [Ljava/lang/String;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v6

    .line 1172
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v6

    .line 1176
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1177
    .line 1178
    .line 1179
    filled-new-array {v14, v2, v4, v13, v0}, [Ljava/lang/String;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v6

    .line 1183
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v6

    .line 1187
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1188
    .line 1189
    .line 1190
    const-string v6, "rating"

    .line 1191
    .line 1192
    filled-new-array {v14, v15, v4, v6, v0}, [Ljava/lang/String;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v6

    .line 1196
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v6

    .line 1200
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1201
    .line 1202
    .line 1203
    const-string v6, "played_times"

    .line 1204
    .line 1205
    filled-new-array {v14, v15, v4, v6, v0}, [Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v6

    .line 1209
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v6

    .line 1213
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1214
    .line 1215
    .line 1216
    const-string v6, "album_id"

    .line 1217
    .line 1218
    filled-new-array {v14, v15, v4, v6, v3}, [Ljava/lang/String;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v6

    .line 1222
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v6

    .line 1226
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1227
    .line 1228
    .line 1229
    const-string v6, "artist_id"

    .line 1230
    .line 1231
    filled-new-array {v14, v15, v4, v6, v3}, [Ljava/lang/String;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v6

    .line 1235
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v6

    .line 1239
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1240
    .line 1241
    .line 1242
    const-string v6, "composer_id"

    .line 1243
    .line 1244
    filled-new-array {v14, v15, v4, v6, v3}, [Ljava/lang/String;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v6

    .line 1248
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v6

    .line 1252
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1253
    .line 1254
    .line 1255
    const-string v6, "aa_status"

    .line 1256
    .line 1257
    filled-new-array {v14, v15, v4, v6, v3}, [Ljava/lang/String;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v6

    .line 1261
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v6

    .line 1265
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1266
    .line 1267
    .line 1268
    const-string v6, "year"

    .line 1269
    .line 1270
    filled-new-array {v14, v15, v4, v6, v3}, [Ljava/lang/String;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v6

    .line 1274
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v6

    .line 1278
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1279
    .line 1280
    .line 1281
    filled-new-array {v14, v15, v4, v13, v0}, [Ljava/lang/String;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v0

    .line 1285
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v0

    .line 1289
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1290
    .line 1291
    .line 1292
    filled-new-array {v14, v15, v4, v12, v3}, [Ljava/lang/String;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v0

    .line 1296
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v0

    .line 1300
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1301
    .line 1302
    .line 1303
    const-string v0, "_album_id ON "

    .line 1304
    .line 1305
    const-string v6, "(album_id)"

    .line 1306
    .line 1307
    filled-new-array {v5, v15, v0, v15, v6}, [Ljava/lang/String;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v0

    .line 1311
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v0

    .line 1315
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1316
    .line 1317
    .line 1318
    const-string v0, "_artist_id ON "

    .line 1319
    .line 1320
    const-string v6, "(artist_id)"

    .line 1321
    .line 1322
    filled-new-array {v5, v15, v0, v15, v6}, [Ljava/lang/String;

    .line 1323
    .line 1324
    .line 1325
    move-result-object v0

    .line 1326
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v0

    .line 1330
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1331
    .line 1332
    .line 1333
    const-string v0, "_composer_id ON "

    .line 1334
    .line 1335
    const-string v6, "(composer_id)"

    .line 1336
    .line 1337
    filled-new-array {v5, v15, v0, v15, v6}, [Ljava/lang/String;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v0

    .line 1341
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v0

    .line 1345
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1346
    .line 1347
    .line 1348
    const-string v0, " folder_files_index1"

    .line 1349
    .line 1350
    filled-new-array {v11, v0}, [Ljava/lang/String;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v0

    .line 1354
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v0

    .line 1358
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1359
    .line 1360
    .line 1361
    const-string v0, "_track_tag ON "

    .line 1362
    .line 1363
    const-string v6, "(track_tag)"

    .line 1364
    .line 1365
    filled-new-array {v5, v15, v0, v15, v6}, [Ljava/lang/String;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v0

    .line 1369
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v0

    .line 1373
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1374
    .line 1375
    .line 1376
    const-string v0, "_folder_id ON "

    .line 1377
    .line 1378
    const-string v6, "(folder_id)"

    .line 1379
    .line 1380
    filled-new-array {v5, v15, v0, v15, v6}, [Ljava/lang/String;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v0

    .line 1384
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v0

    .line 1388
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1389
    .line 1390
    .line 1391
    filled-new-array {v14, v2, v4, v12, v3}, [Ljava/lang/String;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v0

    .line 1395
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v0

    .line 1399
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1400
    .line 1401
    .line 1402
    const-string v0, "DROP TABLE "

    .line 1403
    .line 1404
    filled-new-array {v0, v10}, [Ljava/lang/String;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v0

    .line 1408
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1409
    .line 1410
    .line 1411
    move-result-object v0

    .line 1412
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1413
    .line 1414
    .line 1415
    const-string v23, "CREATE TABLE "

    .line 1416
    .line 1417
    const-string v24, "queue"

    .line 1418
    .line 1419
    const-string v25, " ("

    .line 1420
    .line 1421
    const-string v26, "_id INTEGER PRIMARY KEY,"

    .line 1422
    .line 1423
    const-string v27, "folder_file_id INTEGER,"

    .line 1424
    .line 1425
    const-string v28, "created_at INTEGER NOT NULL DEFAULT 0,"

    .line 1426
    .line 1427
    const-string v29, "sort INTEGER"

    .line 1428
    .line 1429
    const-string v30, ")"

    .line 1430
    .line 1431
    filled-new-array/range {v23 .. v30}, [Ljava/lang/String;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v0

    .line 1435
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v0

    .line 1439
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1440
    .line 1441
    .line 1442
    const-string v0, " queue_sort_index on "

    .line 1443
    .line 1444
    const-string v2, "(sort)"

    .line 1445
    .line 1446
    filled-new-array {v5, v0, v10, v2}, [Ljava/lang/String;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v0

    .line 1450
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v0

    .line 1454
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1455
    .line 1456
    .line 1457
    const-string v23, "CREATE TABLE IF NOT EXISTS "

    .line 1458
    .line 1459
    const-string v24, "albums"

    .line 1460
    .line 1461
    const-string v25, " ("

    .line 1462
    .line 1463
    const-string v26, "_id INTEGER PRIMARY KEY,"

    .line 1464
    .line 1465
    const-string v27, "album TEXT NOT NULL,"

    .line 1466
    .line 1467
    const-string v28, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 1468
    .line 1469
    const-string v29, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 1470
    .line 1471
    const-string v30, "created_at INTEGER"

    .line 1472
    .line 1473
    const-string v31, ")"

    .line 1474
    .line 1475
    filled-new-array/range {v23 .. v31}, [Ljava/lang/String;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v0

    .line 1479
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v0

    .line 1483
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1484
    .line 1485
    .line 1486
    const-string v0, "_album ON "

    .line 1487
    .line 1488
    const-string v2, "(album COLLATE NOCASE)"

    .line 1489
    .line 1490
    filled-new-array {v5, v9, v0, v9, v2}, [Ljava/lang/String;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v0

    .line 1494
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1495
    .line 1496
    .line 1497
    move-result-object v0

    .line 1498
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1499
    .line 1500
    .line 1501
    const-string v23, "CREATE TABLE IF NOT EXISTS "

    .line 1502
    .line 1503
    const-string v24, "artists"

    .line 1504
    .line 1505
    const-string v25, " ("

    .line 1506
    .line 1507
    const-string v26, "_id INTEGER PRIMARY KEY,"

    .line 1508
    .line 1509
    const-string v27, "artist TEXT NOT NULL,"

    .line 1510
    .line 1511
    const-string v28, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 1512
    .line 1513
    const-string v29, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 1514
    .line 1515
    const-string v30, "created_at INTEGER"

    .line 1516
    .line 1517
    const-string v31, ")"

    .line 1518
    .line 1519
    filled-new-array/range {v23 .. v31}, [Ljava/lang/String;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v0

    .line 1523
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v0

    .line 1527
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1528
    .line 1529
    .line 1530
    const-string v0, "_artist ON "

    .line 1531
    .line 1532
    const-string v2, "(artist COLLATE NOCASE)"

    .line 1533
    .line 1534
    filled-new-array {v5, v8, v0, v8, v2}, [Ljava/lang/String;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v0

    .line 1538
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v0

    .line 1542
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1543
    .line 1544
    .line 1545
    const-string v23, "CREATE TABLE IF NOT EXISTS "

    .line 1546
    .line 1547
    const-string v24, "composers"

    .line 1548
    .line 1549
    const-string v25, " ("

    .line 1550
    .line 1551
    const-string v26, "_id INTEGER PRIMARY KEY,"

    .line 1552
    .line 1553
    const-string v27, "composer TEXT NOT NULL,"

    .line 1554
    .line 1555
    const-string v28, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 1556
    .line 1557
    const-string v29, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 1558
    .line 1559
    const-string v30, "created_at INTEGER"

    .line 1560
    .line 1561
    const-string v31, ")"

    .line 1562
    .line 1563
    filled-new-array/range {v23 .. v31}, [Ljava/lang/String;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v0

    .line 1567
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1568
    .line 1569
    .line 1570
    move-result-object v0

    .line 1571
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1572
    .line 1573
    .line 1574
    const-string v0, "_composer ON "

    .line 1575
    .line 1576
    const-string v2, "(composer COLLATE NOCASE)"

    .line 1577
    .line 1578
    move-object/from16 v3, v22

    .line 1579
    .line 1580
    filled-new-array {v5, v3, v0, v3, v2}, [Ljava/lang/String;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v0

    .line 1584
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v0

    .line 1588
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1589
    .line 1590
    .line 1591
    const-string v22, "CREATE TABLE IF NOT EXISTS "

    .line 1592
    .line 1593
    const-string v23, "genres"

    .line 1594
    .line 1595
    const-string v24, " ("

    .line 1596
    .line 1597
    const-string v25, "_id INTEGER PRIMARY KEY,"

    .line 1598
    .line 1599
    const-string v26, "genre TEXT NOT NULL,"

    .line 1600
    .line 1601
    const-string v27, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 1602
    .line 1603
    const-string v28, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 1604
    .line 1605
    const-string v29, "created_at INTEGER"

    .line 1606
    .line 1607
    const-string v30, ")"

    .line 1608
    .line 1609
    filled-new-array/range {v22 .. v30}, [Ljava/lang/String;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v0

    .line 1613
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1614
    .line 1615
    .line 1616
    move-result-object v0

    .line 1617
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1618
    .line 1619
    .line 1620
    const-string v0, "_genre ON "

    .line 1621
    .line 1622
    const-string v2, "(genre COLLATE NOCASE)"

    .line 1623
    .line 1624
    move-object/from16 v3, v21

    .line 1625
    .line 1626
    filled-new-array {v5, v3, v0, v3, v2}, [Ljava/lang/String;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v0

    .line 1630
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v0

    .line 1634
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1635
    .line 1636
    .line 1637
    const-string v21, "CREATE TABLE IF NOT EXISTS "

    .line 1638
    .line 1639
    const-string v22, "genre_entries"

    .line 1640
    .line 1641
    const-string v23, " ("

    .line 1642
    .line 1643
    const-string v24, "_id INTEGER PRIMARY KEY,"

    .line 1644
    .line 1645
    const-string v25, "genre_id INTEGER,"

    .line 1646
    .line 1647
    const-string v26, "folder_file_id INTEGER"

    .line 1648
    .line 1649
    const-string v27, ")"

    .line 1650
    .line 1651
    filled-new-array/range {v21 .. v27}, [Ljava/lang/String;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v0

    .line 1655
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1656
    .line 1657
    .line 1658
    move-result-object v0

    .line 1659
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1660
    .line 1661
    .line 1662
    const-string v0, "_genre_id ON "

    .line 1663
    .line 1664
    const-string v2, "(genre_id)"

    .line 1665
    .line 1666
    move-object/from16 v3, v20

    .line 1667
    .line 1668
    filled-new-array {v5, v3, v0, v3, v2}, [Ljava/lang/String;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v0

    .line 1672
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v0

    .line 1676
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1677
    .line 1678
    .line 1679
    const-string v0, "_folder_file_id ON "

    .line 1680
    .line 1681
    const-string v2, "(folder_file_id)"

    .line 1682
    .line 1683
    filled-new-array {v5, v3, v0, v3, v2}, [Ljava/lang/String;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v0

    .line 1687
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1688
    .line 1689
    .line 1690
    move-result-object v0

    .line 1691
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1692
    .line 1693
    .line 1694
    const-string v20, "CREATE TABLE "

    .line 1695
    .line 1696
    const-string v21, "artist_albums"

    .line 1697
    .line 1698
    const-string v22, " ("

    .line 1699
    .line 1700
    const-string v23, "_id INTEGER PRIMARY KEY,"

    .line 1701
    .line 1702
    const-string v24, "artist_id INTEGER,"

    .line 1703
    .line 1704
    const-string v25, "album_id INTEGER,"

    .line 1705
    .line 1706
    const-string v26, "num_files INTEGER NOT NULL DEFAULT 0,"

    .line 1707
    .line 1708
    const-string v27, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 1709
    .line 1710
    const-string v28, "created_at INTEGER"

    .line 1711
    .line 1712
    const-string v29, ")"

    .line 1713
    .line 1714
    filled-new-array/range {v20 .. v29}, [Ljava/lang/String;

    .line 1715
    .line 1716
    .line 1717
    move-result-object v0

    .line 1718
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1719
    .line 1720
    .line 1721
    move-result-object v0

    .line 1722
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1723
    .line 1724
    .line 1725
    const-string v0, "CREATE UNIQUE INDEX "

    .line 1726
    .line 1727
    const-string v2, "_unique ON "

    .line 1728
    .line 1729
    const-string v3, "(artist_id, album_id)"

    .line 1730
    .line 1731
    move-object/from16 v4, v19

    .line 1732
    .line 1733
    filled-new-array {v0, v4, v2, v4, v3}, [Ljava/lang/String;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v0

    .line 1737
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v0

    .line 1741
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1742
    .line 1743
    .line 1744
    const-string v2, "CREATE TRIGGER "

    .line 1745
    .line 1746
    const-string v3, " albums_trigger BEFORE DELETE ON "

    .line 1747
    .line 1748
    const-string v4, "albums"

    .line 1749
    .line 1750
    const-string v5, " BEGIN "

    .line 1751
    .line 1752
    const-string v6, "DELETE FROM "

    .line 1753
    .line 1754
    const-string v7, "artist_albums"

    .line 1755
    .line 1756
    const-string v8, " WHERE album_id = old._id;"

    .line 1757
    .line 1758
    const-string v9, " END "

    .line 1759
    .line 1760
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 1761
    .line 1762
    .line 1763
    move-result-object v0

    .line 1764
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v0

    .line 1768
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1769
    .line 1770
    .line 1771
    const-string v2, "CREATE TRIGGER "

    .line 1772
    .line 1773
    const-string v3, " artists_trigger BEFORE DELETE ON "

    .line 1774
    .line 1775
    const-string v4, "artists"

    .line 1776
    .line 1777
    const-string v5, " BEGIN "

    .line 1778
    .line 1779
    const-string v6, "DELETE FROM "

    .line 1780
    .line 1781
    const-string v7, "artist_albums"

    .line 1782
    .line 1783
    const-string v8, " WHERE artist_id = old._id;"

    .line 1784
    .line 1785
    const-string v9, " END "

    .line 1786
    .line 1787
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v0

    .line 1791
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1792
    .line 1793
    .line 1794
    move-result-object v0

    .line 1795
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1796
    .line 1797
    .line 1798
    const-string v2, "CREATE TRIGGER "

    .line 1799
    .line 1800
    const-string v3, " genres_trigger BEFORE DELETE ON "

    .line 1801
    .line 1802
    const-string v4, "genres"

    .line 1803
    .line 1804
    const-string v5, " BEGIN "

    .line 1805
    .line 1806
    const-string v6, "DELETE FROM "

    .line 1807
    .line 1808
    const-string v7, "genre_entries"

    .line 1809
    .line 1810
    const-string v8, " WHERE genre_id = old._id;"

    .line 1811
    .line 1812
    const-string v9, " END "

    .line 1813
    .line 1814
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 1815
    .line 1816
    .line 1817
    move-result-object v0

    .line 1818
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1819
    .line 1820
    .line 1821
    move-result-object v0

    .line 1822
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1823
    .line 1824
    .line 1825
    const-string v0, " eq_preset_song_file_id_index"

    .line 1826
    .line 1827
    filled-new-array {v11, v0}, [Ljava/lang/String;

    .line 1828
    .line 1829
    .line 1830
    move-result-object v0

    .line 1831
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1832
    .line 1833
    .line 1834
    move-result-object v0

    .line 1835
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_10

    .line 1836
    .line 1837
    .line 1838
    move-object/from16 v0, v17

    .line 1839
    .line 1840
    move-object/from16 v2, v18

    .line 1841
    .line 1842
    :try_start_16
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 1843
    .line 1844
    .line 1845
    move-result-object v3

    .line 1846
    invoke-static {v3}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1847
    .line 1848
    .line 1849
    move-result-object v3

    .line 1850
    invoke-virtual {v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    .line 1851
    .line 1852
    .line 1853
    :catchall_5
    move-object/from16 v3, p2

    .line 1854
    .line 1855
    move-object/from16 v4, p3

    .line 1856
    .line 1857
    move-object/from16 v5, v16

    .line 1858
    .line 1859
    :try_start_17
    filled-new-array {v5, v4, v2, v3}, [Ljava/lang/String;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v6

    .line 1863
    invoke-static {v6}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1864
    .line 1865
    .line 1866
    move-result-object v6

    .line 1867
    invoke-virtual {v1, v6}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_f

    .line 1868
    .line 1869
    .line 1870
    goto :goto_19

    .line 1871
    :catch_f
    :try_start_18
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 1872
    .line 1873
    .line 1874
    move-result-object v0

    .line 1875
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1876
    .line 1877
    .line 1878
    move-result-object v0

    .line 1879
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1880
    .line 1881
    .line 1882
    filled-new-array {v5, v4, v2, v3}, [Ljava/lang/String;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v0

    .line 1886
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1887
    .line 1888
    .line 1889
    move-result-object v0

    .line 1890
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1891
    .line 1892
    .line 1893
    :goto_19
    const-string v0, "DELETE FROM folder_files WHERE folder_id=(SELECT _id FROM folders WHERE is_cue=1)"

    .line 1894
    .line 1895
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1896
    .line 1897
    .line 1898
    const-string v0, "DELETE FROM folders WHERE is_cue=1"

    .line 1899
    .line 1900
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1901
    .line 1902
    .line 1903
    const-string v0, "UPDATE folder_files SET title_tag=NULL, album_tag=NULL, artist_tag=NULL, cue_folder_id=NULL, tag_status=0"

    .line 1904
    .line 1905
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_10

    .line 1906
    .line 1907
    .line 1908
    goto :goto_1a

    .line 1909
    :catch_10
    move-exception v0

    .line 1910
    const-string v1, ""

    .line 1911
    .line 1912
    invoke-static {v1, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1913
    .line 1914
    .line 1915
    :goto_1a
    return-void

    .line 1916
    nop

    .line 1917
    :pswitch_data_0
    .packed-switch 0x0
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
