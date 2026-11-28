.class public final Lׅ/sp0;
.super Lׅ/uh;
.source "_"


# instance fields
.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/sp0;->K:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final l0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 41

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget v2, v1, Lׅ/sp0;->K:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string v2, "drop index IF EXISTS folder_files_shuffle_order"

    .line 11
    .line 12
    filled-new-array {v2}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    const-string v2, "drop index IF EXISTS folders_shuffle_order"

    .line 20
    .line 21
    filled-new-array {v2}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    const-string v2, "drop index IF EXISTS albums_shuffle_order"

    .line 29
    .line 30
    filled-new-array {v2}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    const-string v2, "drop index IF EXISTS artists_shuffle_order"

    .line 38
    .line 39
    filled-new-array {v2}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    const-string v2, "drop index IF EXISTS album_artists_shuffle_order"

    .line 47
    .line 48
    filled-new-array {v2}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    const-string v2, "drop index IF EXISTS artist_albums_shuffle_order"

    .line 56
    .line 57
    filled-new-array {v2}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    const-string v2, "drop index IF EXISTS genres_shuffle_order"

    .line 65
    .line 66
    filled-new-array {v2}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    const-string v2, "drop index IF EXISTS composers_shuffle_order"

    .line 74
    .line 75
    filled-new-array {v2}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    const-string v2, "drop index IF EXISTS playlist_entries_shuffle_order"

    .line 83
    .line 84
    filled-new-array {v2}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    const-string v2, "drop index IF EXISTS playlists_shuffle_order"

    .line 92
    .line 93
    filled-new-array {v2}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    const-string v2, "drop index IF EXISTS milk_presets_shuffle_order"

    .line 101
    .line 102
    filled-new-array {v2}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    const-string v2, "drop index IF EXISTS years_shuffle_order"

    .line 110
    .line 111
    filled-new-array {v2}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    const-string v2, "drop index IF EXISTS bookmarks_shuffle_order"

    .line 119
    .line 120
    filled-new-array {v2}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    const-string v2, "drop index IF EXISTS queue_shuffle_order"

    .line 128
    .line 129
    filled-new-array {v2}, [Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    const-string v12, "INTEGER NOT NULL"

    .line 137
    .line 138
    const-string v13, ")"

    .line 139
    .line 140
    const-string v3, "CREATE TABLE"

    .line 141
    .line 142
    const-string v4, "settings_search_history"

    .line 143
    .line 144
    const-string v5, "("

    .line 145
    .line 146
    const-string v6, "_id INTEGER PRIMARY KEY"

    .line 147
    .line 148
    const-string v7, ","

    .line 149
    .line 150
    const-string v8, "term"

    .line 151
    .line 152
    const-string v9, "TEXT NOT NULL COLLATE NOCASE"

    .line 153
    .line 154
    const-string v10, ","

    .line 155
    .line 156
    const-string v11, "updated_at"

    .line 157
    .line 158
    filled-new-array/range {v3 .. v13}, [Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 163
    .line 164
    .line 165
    const-string v8, "updated_at"

    .line 166
    .line 167
    const-string v9, ")"

    .line 168
    .line 169
    const-string v3, "CREATE INDEX IF NOT EXISTS"

    .line 170
    .line 171
    const-string v4, "settings_search_history_updated_at"

    .line 172
    .line 173
    const-string v5, "on"

    .line 174
    .line 175
    const-string v6, "settings_search_history"

    .line 176
    .line 177
    const-string v7, "("

    .line 178
    .line 179
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    const-string v7, "term"

    .line 187
    .line 188
    const-string v8, ")"

    .line 189
    .line 190
    const-string v3, "CREATE UNIQUE INDEX IF NOT EXISTS"

    .line 191
    .line 192
    const-string v4, "settings_search_history_term  on "

    .line 193
    .line 194
    const-string v5, "settings_search_history"

    .line 195
    .line 196
    const-string v6, "("

    .line 197
    .line 198
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-static {v0, v2}, Lׅ/uh;->d0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :pswitch_0
    :try_start_0
    const-string v2, "DROP TABLE IF EXISTS "

    .line 207
    .line 208
    const-string v3, "raw_files"

    .line 209
    .line 210
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-static {v2}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    const-string v3, "CREATE TABLE "

    .line 222
    .line 223
    const-string v4, "raw_files"

    .line 224
    .line 225
    const-string v5, " ("

    .line 226
    .line 227
    const-string v6, "_id INTEGER PRIMARY KEY,"

    .line 228
    .line 229
    const-string v7, "name TEXT,"

    .line 230
    .line 231
    const-string v8, "track_number INTEGER NOT NULL,"

    .line 232
    .line 233
    const-string v9, "name_without_number TEXT,"

    .line 234
    .line 235
    const-string v10, "tag_status INTEGER NOT NULL DEFAULT 0,"

    .line 236
    .line 237
    const-string v11, "track_tag INTEGER,"

    .line 238
    .line 239
    const-string v12, "folder_id INTEGER,"

    .line 240
    .line 241
    const-string v13, "artist_tag TEXT,"

    .line 242
    .line 243
    const-string v14, "artist TEXT,"

    .line 244
    .line 245
    const-string v15, "album_tag TEXT,"

    .line 246
    .line 247
    const-string v16, "album TEXT,"

    .line 248
    .line 249
    const-string v17, "title_tag TEXT,"

    .line 250
    .line 251
    const-string v18, "duration INTEGER,"

    .line 252
    .line 253
    const-string v19, "updated_at INTEGER,"

    .line 254
    .line 255
    const-string v20, "file_type INTEGER,"

    .line 256
    .line 257
    const-string v21, "file_created_at INTEGER,"

    .line 258
    .line 259
    const-string v22, "offset_ms INTEGER DEFAULT 0,"

    .line 260
    .line 261
    const-string v23, "cue_folder_id INTEGER,"

    .line 262
    .line 263
    const-string v24, "rating INTEGER NOT NULL DEFAULT 0,"

    .line 264
    .line 265
    const-string v25, "played_times INTEGER NOT NULL DEFAULT 0,"

    .line 266
    .line 267
    const-string v26, "album_id INTEGER,"

    .line 268
    .line 269
    const-string v27, "artist_id INTEGER,"

    .line 270
    .line 271
    const-string v28, "composer_id INTEGER,"

    .line 272
    .line 273
    const-string v29, "aa_status INTEGER NOT NULL,"

    .line 274
    .line 275
    const-string v30, "year INTEGER,"

    .line 276
    .line 277
    const-string v31, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 278
    .line 279
    const-string v32, "path TEXT,"

    .line 280
    .line 281
    const-string v33, "thumb_status INT,"

    .line 282
    .line 283
    const-string v34, "thumb TEXT,"

    .line 284
    .line 285
    const-string v35, "created_at INTEGER,"

    .line 286
    .line 287
    const-string v36, "album_artist_id INTEGER,"

    .line 288
    .line 289
    const-string v37, "shuffle_order INTEGER DEFAULT 0,"

    .line 290
    .line 291
    const-string v38, "meta TEXT,"

    .line 292
    .line 293
    const-string v39, "wave BLOB"

    .line 294
    .line 295
    const-string v40, ")"

    .line 296
    .line 297
    filled-new-array/range {v3 .. v40}, [Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-static {v2}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 306
    .line 307
    .line 308
    goto :goto_0

    .line 309
    :catch_0
    move-exception v0

    .line 310
    const-string v2, "M_RawFiles"

    .line 311
    .line 312
    const-string v3, ""

    .line 313
    .line 314
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 315
    .line 316
    .line 317
    :goto_0
    return-void

    .line 318
    nop

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
