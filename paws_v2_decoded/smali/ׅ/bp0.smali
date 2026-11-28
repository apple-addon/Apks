.class public final Lׅ/bp0;
.super Lׅ/vp0;
.source "_"


# instance fields
.field public final synthetic о:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/bp0;->о:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 41

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget v2, v1, Lׅ/bp0;->о:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    :try_start_0
    const-string v2, "DROP TABLE IF EXISTS "

    .line 11
    .line 12
    const-string v3, "raw_files"

    .line 13
    .line 14
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v2}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v3, "CREATE TABLE "

    .line 26
    .line 27
    const-string v4, "raw_files"

    .line 28
    .line 29
    const-string v5, " ("

    .line 30
    .line 31
    const-string v6, "_id INTEGER PRIMARY KEY,"

    .line 32
    .line 33
    const-string v7, "name TEXT,"

    .line 34
    .line 35
    const-string v8, "track_number INTEGER NOT NULL,"

    .line 36
    .line 37
    const-string v9, "name_without_number TEXT,"

    .line 38
    .line 39
    const-string v10, "tag_status INTEGER NOT NULL DEFAULT 0,"

    .line 40
    .line 41
    const-string v11, "track_tag INTEGER,"

    .line 42
    .line 43
    const-string v12, "folder_id INTEGER,"

    .line 44
    .line 45
    const-string v13, "artist_tag TEXT,"

    .line 46
    .line 47
    const-string v14, "artist TEXT,"

    .line 48
    .line 49
    const-string v15, "album_tag TEXT,"

    .line 50
    .line 51
    const-string v16, "album TEXT,"

    .line 52
    .line 53
    const-string v17, "title_tag TEXT,"

    .line 54
    .line 55
    const-string v18, "duration INTEGER,"

    .line 56
    .line 57
    const-string v19, "updated_at INTEGER,"

    .line 58
    .line 59
    const-string v20, "file_type INTEGER,"

    .line 60
    .line 61
    const-string v21, "file_created_at INTEGER,"

    .line 62
    .line 63
    const-string v22, "offset_ms INTEGER DEFAULT 0,"

    .line 64
    .line 65
    const-string v23, "cue_folder_id INTEGER,"

    .line 66
    .line 67
    const-string v24, "rating INTEGER NOT NULL DEFAULT 0,"

    .line 68
    .line 69
    const-string v25, "played_times INTEGER NOT NULL DEFAULT 0,"

    .line 70
    .line 71
    const-string v26, "album_id INTEGER,"

    .line 72
    .line 73
    const-string v27, "artist_id INTEGER,"

    .line 74
    .line 75
    const-string v28, "composer_id INTEGER,"

    .line 76
    .line 77
    const-string v29, "aa_status INTEGER NOT NULL,"

    .line 78
    .line 79
    const-string v30, "year INTEGER,"

    .line 80
    .line 81
    const-string v31, "played_at INTEGER NOT NULL DEFAULT 0,"

    .line 82
    .line 83
    const-string v32, "path TEXT,"

    .line 84
    .line 85
    const-string v33, "thumb_status INT,"

    .line 86
    .line 87
    const-string v34, "thumb TEXT,"

    .line 88
    .line 89
    const-string v35, "created_at INTEGER,"

    .line 90
    .line 91
    const-string v36, "album_artist_id INTEGER,"

    .line 92
    .line 93
    const-string v37, "shuffle_order INTEGER DEFAULT 0,"

    .line 94
    .line 95
    const-string v38, "meta TEXT,"

    .line 96
    .line 97
    const-string v39, "wave BLOB"

    .line 98
    .line 99
    const-string v40, ")"

    .line 100
    .line 101
    filled-new-array/range {v3 .. v40}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v2}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :catch_0
    move-exception v0

    .line 114
    const-string v2, "M_RawFiles"

    .line 115
    .line 116
    const-string v3, ""

    .line 117
    .line 118
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 119
    .line 120
    .line 121
    :goto_0
    return-void

    .line 122
    :pswitch_0
    const-string v2, "drop index IF EXISTS folder_files_shuffle_order"

    .line 123
    .line 124
    filled-new-array {v2}, [Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    const-string v2, "drop index IF EXISTS folders_shuffle_order"

    .line 132
    .line 133
    filled-new-array {v2}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    const-string v2, "drop index IF EXISTS albums_shuffle_order"

    .line 141
    .line 142
    filled-new-array {v2}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    const-string v2, "drop index IF EXISTS artists_shuffle_order"

    .line 150
    .line 151
    filled-new-array {v2}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    const-string v2, "drop index IF EXISTS album_artists_shuffle_order"

    .line 159
    .line 160
    filled-new-array {v2}, [Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 165
    .line 166
    .line 167
    const-string v2, "drop index IF EXISTS artist_albums_shuffle_order"

    .line 168
    .line 169
    filled-new-array {v2}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 174
    .line 175
    .line 176
    const-string v2, "drop index IF EXISTS genres_shuffle_order"

    .line 177
    .line 178
    filled-new-array {v2}, [Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    const-string v2, "drop index IF EXISTS composers_shuffle_order"

    .line 186
    .line 187
    filled-new-array {v2}, [Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 192
    .line 193
    .line 194
    const-string v2, "drop index IF EXISTS playlist_entries_shuffle_order"

    .line 195
    .line 196
    filled-new-array {v2}, [Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    const-string v2, "drop index IF EXISTS playlists_shuffle_order"

    .line 204
    .line 205
    filled-new-array {v2}, [Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 210
    .line 211
    .line 212
    const-string v2, "drop index IF EXISTS milk_presets_shuffle_order"

    .line 213
    .line 214
    filled-new-array {v2}, [Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    const-string v2, "drop index IF EXISTS years_shuffle_order"

    .line 222
    .line 223
    filled-new-array {v2}, [Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    const-string v2, "drop index IF EXISTS bookmarks_shuffle_order"

    .line 231
    .line 232
    filled-new-array {v2}, [Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 237
    .line 238
    .line 239
    const-string v2, "drop index IF EXISTS queue_shuffle_order"

    .line 240
    .line 241
    filled-new-array {v2}, [Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 246
    .line 247
    .line 248
    const-string v12, "INTEGER NOT NULL"

    .line 249
    .line 250
    const-string v13, ")"

    .line 251
    .line 252
    const-string v3, "CREATE TABLE"

    .line 253
    .line 254
    const-string v4, "settings_search_history"

    .line 255
    .line 256
    const-string v5, "("

    .line 257
    .line 258
    const-string v6, "_id INTEGER PRIMARY KEY"

    .line 259
    .line 260
    const-string v7, ","

    .line 261
    .line 262
    const-string v8, "term"

    .line 263
    .line 264
    const-string v9, "TEXT NOT NULL COLLATE NOCASE"

    .line 265
    .line 266
    const-string v10, ","

    .line 267
    .line 268
    const-string v11, "updated_at"

    .line 269
    .line 270
    filled-new-array/range {v3 .. v13}, [Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 275
    .line 276
    .line 277
    const-string v8, "updated_at"

    .line 278
    .line 279
    const-string v9, ")"

    .line 280
    .line 281
    const-string v3, "CREATE INDEX IF NOT EXISTS"

    .line 282
    .line 283
    const-string v4, "settings_search_history_updated_at"

    .line 284
    .line 285
    const-string v5, "on"

    .line 286
    .line 287
    const-string v6, "settings_search_history"

    .line 288
    .line 289
    const-string v7, "("

    .line 290
    .line 291
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    const-string v7, "term"

    .line 299
    .line 300
    const-string v8, ")"

    .line 301
    .line 302
    const-string v3, "CREATE UNIQUE INDEX IF NOT EXISTS"

    .line 303
    .line 304
    const-string v4, "settings_search_history_term  on "

    .line 305
    .line 306
    const-string v5, "settings_search_history"

    .line 307
    .line 308
    const-string v6, "("

    .line 309
    .line 310
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    invoke-static {v0, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    nop

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
