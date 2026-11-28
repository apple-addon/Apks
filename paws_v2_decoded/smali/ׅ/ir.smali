.class public final Lׅ/ir;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "_"

# interfaces
.implements Lׅ/hr;
.implements Lׅ/ut0;


# static fields
.field public static final synthetic X:I


# instance fields
.field public A:I

.field public final B:Lcom/maxmpz/app/base/BaseApplication;


# direct methods
.method public constructor <init>(Lcom/maxmpz/app/base/BaseApplication;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0xfb

    .line 3
    .line 4
    const-string v2, "folders.db"

    .line 5
    .line 6
    invoke-direct {p0, p1, v2, v0, v1}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/ir;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final declared-synchronized close()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    throw v0
.end method

.method public final onConfigure(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->onConfigure(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x37

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->setMaxSqlCacheSize(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lׅ/ir;->A:I

    .line 14
    .line 15
    return-void
.end method

.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0xfb

    .line 3
    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lׅ/ir;->onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDowngrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->onOpen(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getDatabaseName()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sget-char v3, Ljava/io/File;->separatorChar:C

    .line 14
    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Ljava/io/File;

    .line 26
    .line 27
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Ljava/io/File;

    .line 39
    .line 40
    invoke-direct {v1, v2, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v1, p0, Lׅ/ir;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    :goto_0
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/io/File;->mkdir()Z

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iget v1, p0, Lׅ/ir;->A:I

    .line 68
    .line 69
    if-lt v1, v0, :cond_2

    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    iput v0, p0, Lׅ/ir;->A:I

    .line 73
    .line 74
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    const-string v2, "VACUUM"

    .line 79
    .line 80
    filled-new-array {v2}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {p1, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v3, "VACUUM in="

    .line 90
    .line 91
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 95
    .line 96
    .line 97
    move-result-wide v3

    .line 98
    sub-long/2addr v3, v0

    .line 99
    const-wide/16 v0, 0x3e8

    .line 100
    .line 101
    div-long/2addr v3, v0

    .line 102
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    const-string v3, "DbHelper"

    .line 110
    .line 111
    invoke-static {v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 115
    .line 116
    .line 117
    move-result-wide v4

    .line 118
    const-string v2, "ANALYZE"

    .line 119
    .line 120
    filled-new-array {v2}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-static {p1, v2}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    new-instance p1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v2, "ANALYZE in="

    .line 130
    .line 131
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 135
    .line 136
    .line 137
    move-result-wide v6

    .line 138
    sub-long/2addr v6, v4

    .line 139
    div-long/2addr v6, v0

    .line 140
    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 33

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v3, p2

    .line 4
    .line 5
    if-eqz v2, :cond_3e

    .line 6
    .line 7
    const-string v4, "playlist_entries"

    .line 8
    .line 9
    const-string v6, "CREATE INDEX IF NOT EXISTS "

    .line 10
    .line 11
    const-string v8, ""

    .line 12
    .line 13
    if-gtz v3, :cond_0

    .line 14
    .line 15
    :try_start_0
    const-string v9, "CREATE TABLE IF NOT EXISTS "

    .line 16
    .line 17
    const-string v10, "folders"

    .line 18
    .line 19
    const-string v11, " ("

    .line 20
    .line 21
    const-string v12, "_id INTEGER PRIMARY KEY, "

    .line 22
    .line 23
    const-string v13, "volume_id INTEGER,"

    .line 24
    .line 25
    const-string v14, "name TEXT,"

    .line 26
    .line 27
    const-string v15, "parent_name TEXT, "

    .line 28
    .line 29
    const-string v16, "path TEXT,"

    .line 30
    .line 31
    const-string v17, "thumb TEXT,"

    .line 32
    .line 33
    const-string v18, "thumb_status INTEGER,"

    .line 34
    .line 35
    const-string v19, "num_files INTEGER,"

    .line 36
    .line 37
    const-string v20, "dir_modified_at INTEGER,"

    .line 38
    .line 39
    const-string v21, "updated_at INTEGER)"

    .line 40
    .line 41
    filled-new-array/range {v9 .. v21}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v0, " folder_volume_id_index on folders(volume_id)"

    .line 53
    .line 54
    filled-new-array {v6, v0}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v0, " folders_path_index on folders(path)"

    .line 66
    .line 67
    filled-new-array {v6, v0}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v9, "CREATE TRIGGER IF NOT EXISTS "

    .line 79
    .line 80
    const-string v10, " folders_trigger DELETE ON "

    .line 81
    .line 82
    const-string v11, "folders"

    .line 83
    .line 84
    const-string v12, " BEGIN "

    .line 85
    .line 86
    const-string v13, "DELETE FROM "

    .line 87
    .line 88
    const-string v14, "folder_files"

    .line 89
    .line 90
    const-string v15, " WHERE folder_files.folder_id=old._id;"

    .line 91
    .line 92
    const-string v16, "END"

    .line 93
    .line 94
    filled-new-array/range {v9 .. v16}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v9, "CREATE TABLE IF NOT EXISTS "

    .line 106
    .line 107
    const-string v10, "folder_files"

    .line 108
    .line 109
    const-string v11, " ("

    .line 110
    .line 111
    const-string v12, "_id INTEGER PRIMARY KEY,"

    .line 112
    .line 113
    const-string v13, "name TEXT,"

    .line 114
    .line 115
    const-string v14, "track_number INTEGER NOT NULL,"

    .line 116
    .line 117
    const-string v15, "name_without_number TEXT,"

    .line 118
    .line 119
    const-string v16, "tag_status INTEGER NOT NULL DEFAULT 0,"

    .line 120
    .line 121
    const-string v17, "track_tag INTEGER,"

    .line 122
    .line 123
    const-string v18, "folder_id INTEGER,"

    .line 124
    .line 125
    const-string v19, "artist_tag TEXT,"

    .line 126
    .line 127
    const-string v20, "album_tag TEXT,"

    .line 128
    .line 129
    const-string v21, "title_tag TEXT,"

    .line 130
    .line 131
    const-string v22, "duration INTEGER,"

    .line 132
    .line 133
    const-string v23, "updated_at INTEGER,"

    .line 134
    .line 135
    const-string v24, "file_type INTEGER,"

    .line 136
    .line 137
    const-string v25, "file_created_at INTEGER"

    .line 138
    .line 139
    const-string v26, ")"

    .line 140
    .line 141
    filled-new-array/range {v9 .. v26}, [Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-string v0, " folder_files_folder_id ON folder_files(folder_id)"

    .line 153
    .line 154
    filled-new-array {v6, v0}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    const-string v0, " folder_files_index2 ON folder_files(name)"

    .line 166
    .line 167
    filled-new-array {v6, v0}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const-string v9, "CREATE TABLE IF NOT EXISTS "

    .line 179
    .line 180
    const-string v10, "eq_presets"

    .line 181
    .line 182
    const-string v11, " ("

    .line 183
    .line 184
    const-string v12, "_id INTEGER PRIMARY KEY,"

    .line 185
    .line 186
    const-string v13, "preset INTEGER,"

    .line 187
    .line 188
    const-string v14, "_data TEXT NOT NULL"

    .line 189
    .line 190
    const-string v15, ")"

    .line 191
    .line 192
    filled-new-array/range {v9 .. v15}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    const-string v9, "CREATE TABLE IF NOT EXISTS "

    .line 204
    .line 205
    const-string v10, "playlist_entries"

    .line 206
    .line 207
    const-string v11, " ("

    .line 208
    .line 209
    const-string v12, "_id INTEGER PRIMARY KEY,"

    .line 210
    .line 211
    const-string v13, "folder_file_id INTEGER,"

    .line 212
    .line 213
    const-string v14, "playlist_id INTEGER"

    .line 214
    .line 215
    const-string v15, ")"

    .line 216
    .line 217
    filled-new-array/range {v9 .. v15}, [Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const-string v0, "_index1 ON "

    .line 229
    .line 230
    const-string v9, "(playlist_id)"

    .line 231
    .line 232
    filled-new-array {v6, v4, v0, v4, v9}, [Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    const-string v0, "_index2 ON "

    .line 244
    .line 245
    const-string v9, "(folder_file_id)"

    .line 246
    .line 247
    filled-new-array {v6, v4, v0, v4, v9}, [Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 256
    .line 257
    .line 258
    goto :goto_0

    .line 259
    :catch_0
    move-exception v0

    .line 260
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 261
    .line 262
    .line 263
    :goto_0
    const/4 v9, 0x1

    .line 264
    goto :goto_1

    .line 265
    :cond_0
    const/4 v9, 0x0

    .line 266
    :goto_1
    const/16 v0, 0xc

    .line 267
    .line 268
    if-ge v3, v0, :cond_1

    .line 269
    .line 270
    :try_start_1
    const-string v10, "CREATE TABLE IF NOT EXISTS "

    .line 271
    .line 272
    const-string v11, "storages"

    .line 273
    .line 274
    const-string v12, " ("

    .line 275
    .line 276
    const-string v13, "_id INTEGER PRIMARY KEY, "

    .line 277
    .line 278
    const-string v14, "path TEXT, "

    .line 279
    .line 280
    const-string v15, "path_hash TEXT,"

    .line 281
    .line 282
    const-string v16, "updated_at INTEGER)"

    .line 283
    .line 284
    filled-new-array/range {v10 .. v16}, [Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 293
    .line 294
    .line 295
    goto :goto_2

    .line 296
    :catch_1
    move-exception v0

    .line 297
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 298
    .line 299
    .line 300
    :cond_1
    :goto_2
    const/16 v0, 0x14

    .line 301
    .line 302
    if-ge v3, v0, :cond_2

    .line 303
    .line 304
    const-string v0, "DROP INDEX IF EXISTS "

    .line 305
    .line 306
    :try_start_2
    const-string v10, " folders_path_index"

    .line 307
    .line 308
    filled-new-array {v0, v10}, [Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-static {v10}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v10

    .line 316
    invoke-virtual {v2, v10}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    const-string v10, " folders_path_index on folders(path COLLATE NOCASE)"

    .line 320
    .line 321
    filled-new-array {v6, v10}, [Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v10

    .line 325
    invoke-static {v10}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v10

    .line 329
    invoke-virtual {v2, v10}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    const-string v10, " folder_files_index2"

    .line 333
    .line 334
    filled-new-array {v0, v10}, [Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    const-string v0, " folder_files_index2 ON folder_files(name COLLATE NOCASE)"

    .line 346
    .line 347
    filled-new-array {v6, v0}, [Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 356
    .line 357
    .line 358
    goto :goto_3

    .line 359
    :catch_2
    move-exception v0

    .line 360
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 361
    .line 362
    .line 363
    :cond_2
    :goto_3
    const/16 v0, 0x19

    .line 364
    .line 365
    const-string v10, " INTEGER"

    .line 366
    .line 367
    const-string v11, "folders"

    .line 368
    .line 369
    const-string v12, "eq_presets"

    .line 370
    .line 371
    const-string v13, " INTEGER DEFAULT 0"

    .line 372
    .line 373
    const-string v14, "ALTER TABLE "

    .line 374
    .line 375
    const-string v15, " ADD COLUMN "

    .line 376
    .line 377
    if-ge v3, v0, :cond_3

    .line 378
    .line 379
    :try_start_3
    const-string v0, "parent_id"

    .line 380
    .line 381
    filled-new-array {v14, v11, v15, v0, v10}, [Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    const-string v0, "num_subfolders"

    .line 393
    .line 394
    filled-new-array {v14, v11, v15, v0, v10}, [Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    const-string v0, " folder_parent_id_index on "

    .line 406
    .line 407
    const-string v9, "folders(parent_id)"

    .line 408
    .line 409
    filled-new-array {v6, v0, v9}, [Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    const-string v0, " folder_num_files_index on "

    .line 421
    .line 422
    const-string v9, "folders(num_files)"

    .line 423
    .line 424
    filled-new-array {v6, v0, v9}, [Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    const-string v16, "CREATE TABLE "

    .line 436
    .line 437
    const-string v17, "queue"

    .line 438
    .line 439
    const-string v18, " ("

    .line 440
    .line 441
    const-string v19, "_id INTEGER PRIMARY KEY,"

    .line 442
    .line 443
    const-string v20, "type INTEGER,"

    .line 444
    .line 445
    const-string v21, "folder_file_id INTEGER,"

    .line 446
    .line 447
    const-string v22, "library_media_id INTEGER,"

    .line 448
    .line 449
    const-string v23, "title_tag TEXT,"

    .line 450
    .line 451
    const-string v24, "album_tag TEXT,"

    .line 452
    .line 453
    const-string v25, "artist_tag TEXT,"

    .line 454
    .line 455
    const-string v26, "duration INTEGER,"

    .line 456
    .line 457
    const-string v27, "path TEXT,"

    .line 458
    .line 459
    const-string v28, "played INTEGER NOT NULL DEFAULT 0"

    .line 460
    .line 461
    const-string v29, ")"

    .line 462
    .line 463
    filled-new-array/range {v16 .. v29}, [Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    const-string v0, "name TEXT"

    .line 475
    .line 476
    filled-new-array {v14, v12, v15, v0}, [Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    const-string v0, "bind_to_speaker"

    .line 488
    .line 489
    filled-new-array {v14, v12, v15, v0, v13}, [Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    const-string v0, "bind_to_wired"

    .line 501
    .line 502
    filled-new-array {v14, v12, v15, v0, v13}, [Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    const-string v0, "bind_to_bt"

    .line 514
    .line 515
    filled-new-array {v14, v12, v15, v0, v13}, [Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    const-string v16, "CREATE TABLE "

    .line 527
    .line 528
    const-string v17, "eq_preset_songs"

    .line 529
    .line 530
    const-string v18, " ("

    .line 531
    .line 532
    const-string v19, "_id INTEGER PRIMARY KEY,"

    .line 533
    .line 534
    const-string v20, "file_id INTEGER,"

    .line 535
    .line 536
    const-string v21, "preset_id INTEGER"

    .line 537
    .line 538
    const-string v22, ")"

    .line 539
    .line 540
    filled-new-array/range {v16 .. v22}, [Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 549
    .line 550
    .line 551
    goto :goto_4

    .line 552
    :catch_3
    move-exception v0

    .line 553
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 554
    .line 555
    .line 556
    :goto_4
    const/4 v9, 0x1

    .line 557
    :cond_3
    const/16 v0, 0x1e

    .line 558
    .line 559
    const-string v5, "UPDATE "

    .line 560
    .line 561
    if-ge v3, v0, :cond_4

    .line 562
    .line 563
    const-string v0, " SET sort=_id"

    .line 564
    .line 565
    const-string v7, "(sort)"

    .line 566
    .line 567
    move/from16 v17, v9

    .line 568
    .line 569
    const-string v9, "sort"

    .line 570
    .line 571
    move-object/from16 v18, v12

    .line 572
    .line 573
    const-string v12, "queue"

    .line 574
    .line 575
    :try_start_4
    filled-new-array {v14, v4, v15, v9, v10}, [Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v19

    .line 579
    invoke-static/range {v19 .. v19}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v1

    .line 583
    invoke-virtual {v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    const-string v1, " folder_playlists_sort_index on "

    .line 587
    .line 588
    filled-new-array {v6, v1, v4, v7}, [Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v1

    .line 592
    invoke-static {v1}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    invoke-virtual {v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    filled-new-array {v5, v4, v0}, [Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    invoke-static {v1}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    invoke-virtual {v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    filled-new-array {v14, v12, v15, v9, v10}, [Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-static {v1}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    invoke-virtual {v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    const-string v1, " queue_sort_index on "

    .line 622
    .line 623
    filled-new-array {v6, v1, v12, v7}, [Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    invoke-static {v1}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v1

    .line 631
    invoke-virtual {v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    filled-new-array {v5, v12, v0}, [Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 643
    .line 644
    .line 645
    goto :goto_5

    .line 646
    :catch_4
    move-exception v0

    .line 647
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 648
    .line 649
    .line 650
    goto :goto_5

    .line 651
    :cond_4
    move/from16 v17, v9

    .line 652
    .line 653
    move-object/from16 v18, v12

    .line 654
    .line 655
    :goto_5
    const/16 v0, 0x23

    .line 656
    .line 657
    const-string v1, "DROP INDEX IF EXISTS"

    .line 658
    .line 659
    const-string v7, "folder_files"

    .line 660
    .line 661
    if-ge v3, v0, :cond_5

    .line 662
    .line 663
    :try_start_5
    const-string v0, "is_cue"

    .line 664
    .line 665
    filled-new-array {v14, v11, v15, v0, v13}, [Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    const-string v0, "offset_ms"

    .line 677
    .line 678
    filled-new-array {v14, v7, v15, v0, v13}, [Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    const-string v0, " SET duration=0, tag_status=0"

    .line 690
    .line 691
    filled-new-array {v5, v7, v0}, [Ljava/lang/String;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    const-string v0, " eq_preset_song_file_id_index"

    .line 703
    .line 704
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v0

    .line 708
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 713
    .line 714
    .line 715
    goto :goto_6

    .line 716
    :catch_5
    move-exception v0

    .line 717
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 718
    .line 719
    .line 720
    :goto_6
    const/4 v9, 0x1

    .line 721
    goto :goto_7

    .line 722
    :cond_5
    move/from16 v9, v17

    .line 723
    .line 724
    :goto_7
    const/16 v0, 0x25

    .line 725
    .line 726
    if-ge v3, v0, :cond_6

    .line 727
    .line 728
    :try_start_6
    const-string v0, "cue_folder_id"

    .line 729
    .line 730
    filled-new-array {v14, v7, v15, v0, v10}, [Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    .line 739
    .line 740
    .line 741
    goto :goto_8

    .line 742
    :catch_6
    move-exception v0

    .line 743
    invoke-static {v8, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 744
    .line 745
    .line 746
    :goto_8
    const/4 v9, 0x1

    .line 747
    :cond_6
    const/16 v0, 0x28

    .line 748
    .line 749
    move-object/from16 v10, p0

    .line 750
    .line 751
    iget-object v12, v10, Lׅ/ir;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 752
    .line 753
    if-ge v3, v0, :cond_7

    .line 754
    .line 755
    new-instance v0, Lׅ/zo0;

    .line 756
    .line 757
    const/4 v9, 0x0

    .line 758
    invoke-direct {v0, v9}, Lׅ/zo0;-><init>(I)V

    .line 759
    .line 760
    .line 761
    invoke-virtual {v0, v2, v12, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 762
    .line 763
    .line 764
    const/4 v9, 0x1

    .line 765
    :cond_7
    const/16 v0, 0x29

    .line 766
    .line 767
    move/from16 v17, v9

    .line 768
    .line 769
    const-string v9, "albums"

    .line 770
    .line 771
    const-string v10, " TEXT"

    .line 772
    .line 773
    move-object/from16 v19, v4

    .line 774
    .line 775
    const-string v4, "CREATE INDEX "

    .line 776
    .line 777
    move-object/from16 v20, v11

    .line 778
    .line 779
    const-string v11, "DELETE FROM "

    .line 780
    .line 781
    if-ge v3, v0, :cond_8

    .line 782
    .line 783
    const-string v0, " WHERE _id!=1000"

    .line 784
    .line 785
    move-object/from16 v21, v6

    .line 786
    .line 787
    const-string v6, "DROP INDEX "

    .line 788
    .line 789
    move-object/from16 v22, v13

    .line 790
    .line 791
    const-string v13, "composers"

    .line 792
    .line 793
    move-object/from16 v23, v12

    .line 794
    .line 795
    const-string v12, "M41_Beta2"

    .line 796
    .line 797
    move-object/from16 v24, v1

    .line 798
    .line 799
    const-string v1, "artists"

    .line 800
    .line 801
    :try_start_7
    const-string v3, " SET title_tag=NULL, album_tag=NULL, artist_tag=NULL, cue_folder_id=NULL, tag_status=0"

    .line 802
    .line 803
    filled-new-array {v5, v7, v3}, [Ljava/lang/String;

    .line 804
    .line 805
    .line 806
    move-result-object v3

    .line 807
    invoke-static {v3}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 808
    .line 809
    .line 810
    move-result-object v3

    .line 811
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 812
    .line 813
    .line 814
    filled-new-array {v11, v9, v0}, [Ljava/lang/String;

    .line 815
    .line 816
    .line 817
    move-result-object v3

    .line 818
    invoke-static {v3}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v3

    .line 822
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    filled-new-array {v11, v1, v0}, [Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v0

    .line 829
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v0

    .line 833
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_a

    .line 834
    .line 835
    .line 836
    :try_start_8
    const-string v0, "album_sort"

    .line 837
    .line 838
    filled-new-array {v14, v9, v15, v0, v10}, [Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 847
    .line 848
    .line 849
    const-string v0, "_album"

    .line 850
    .line 851
    filled-new-array {v6, v9, v0}, [Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v0

    .line 855
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v0

    .line 859
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 860
    .line 861
    .line 862
    const-string v0, "_album_sort ON "

    .line 863
    .line 864
    const-string v3, "(album_sort COLLATE NOCASE)"

    .line 865
    .line 866
    filled-new-array {v4, v9, v0, v9, v3}, [Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v0

    .line 870
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v0

    .line 874
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7

    .line 875
    .line 876
    .line 877
    goto :goto_9

    .line 878
    :catch_7
    move-exception v0

    .line 879
    :try_start_9
    invoke-static {v12, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_a

    .line 880
    .line 881
    .line 882
    :goto_9
    :try_start_a
    const-string v0, "artist_sort"

    .line 883
    .line 884
    filled-new-array {v14, v1, v15, v0, v10}, [Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 893
    .line 894
    .line 895
    const-string v0, "_artist"

    .line 896
    .line 897
    filled-new-array {v6, v1, v0}, [Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 906
    .line 907
    .line 908
    const-string v0, "_artist_sort ON "

    .line 909
    .line 910
    const-string v3, "(artist_sort COLLATE NOCASE)"

    .line 911
    .line 912
    filled-new-array {v4, v1, v0, v1, v3}, [Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v0

    .line 920
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_8

    .line 921
    .line 922
    .line 923
    goto :goto_a

    .line 924
    :catch_8
    move-exception v0

    .line 925
    :try_start_b
    invoke-static {v12, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_a

    .line 926
    .line 927
    .line 928
    :goto_a
    :try_start_c
    const-string v0, "composer_sort"

    .line 929
    .line 930
    filled-new-array {v14, v13, v15, v0, v10}, [Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v0

    .line 934
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v0

    .line 938
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 939
    .line 940
    .line 941
    const-string v0, "_composer"

    .line 942
    .line 943
    filled-new-array {v6, v13, v0}, [Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 948
    .line 949
    .line 950
    move-result-object v0

    .line 951
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 952
    .line 953
    .line 954
    const-string v0, "_composer_sort ON "

    .line 955
    .line 956
    const-string v1, "(composer_sort COLLATE NOCASE)"

    .line 957
    .line 958
    filled-new-array {v4, v13, v0, v13, v1}, [Ljava/lang/String;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_9

    .line 967
    .line 968
    .line 969
    goto :goto_b

    .line 970
    :catch_9
    move-exception v0

    .line 971
    :try_start_d
    invoke-static {v12, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_a

    .line 972
    .line 973
    .line 974
    goto :goto_b

    .line 975
    :catch_a
    move-exception v0

    .line 976
    invoke-static {v12, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 977
    .line 978
    .line 979
    :goto_b
    const/16 v17, 0x1

    .line 980
    .line 981
    goto :goto_c

    .line 982
    :cond_8
    move-object/from16 v24, v1

    .line 983
    .line 984
    move-object/from16 v21, v6

    .line 985
    .line 986
    move-object/from16 v23, v12

    .line 987
    .line 988
    move-object/from16 v22, v13

    .line 989
    .line 990
    :goto_c
    const/16 v0, 0x37

    .line 991
    .line 992
    move/from16 v3, p2

    .line 993
    .line 994
    if-ge v3, v0, :cond_9

    .line 995
    .line 996
    :try_start_e
    const-string v0, " folder_volume_id_index"
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_c

    .line 997
    .line 998
    move-object/from16 v1, v24

    .line 999
    .line 1000
    :try_start_f
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v0

    .line 1004
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v0

    .line 1008
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_b

    .line 1009
    .line 1010
    .line 1011
    goto :goto_e

    .line 1012
    :catch_b
    move-exception v0

    .line 1013
    goto :goto_d

    .line 1014
    :catch_c
    move-exception v0

    .line 1015
    move-object/from16 v1, v24

    .line 1016
    .line 1017
    :goto_d
    const-string v6, "M55_b206"

    .line 1018
    .line 1019
    invoke-static {v6, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1020
    .line 1021
    .line 1022
    goto :goto_e

    .line 1023
    :cond_9
    move-object/from16 v1, v24

    .line 1024
    .line 1025
    :goto_e
    const/16 v0, 0x39

    .line 1026
    .line 1027
    if-ge v3, v0, :cond_a

    .line 1028
    .line 1029
    :try_start_10
    const-string v0, " folders_name"

    .line 1030
    .line 1031
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v0

    .line 1035
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v0

    .line 1039
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1040
    .line 1041
    .line 1042
    const-string v0, "CREATE INDEX"

    .line 1043
    .line 1044
    const-string v1, " folders_name ON folders(name COLLATE NOCASE)"

    .line 1045
    .line 1046
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v0

    .line 1050
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v0

    .line 1054
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_d

    .line 1055
    .line 1056
    .line 1057
    goto :goto_f

    .line 1058
    :catch_d
    move-exception v0

    .line 1059
    const-string v1, "M57_caseless"

    .line 1060
    .line 1061
    invoke-static {v1, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1062
    .line 1063
    .line 1064
    :cond_a
    :goto_f
    const/16 v0, 0x49

    .line 1065
    .line 1066
    if-ge v3, v0, :cond_b

    .line 1067
    .line 1068
    :try_start_11
    const-string v24, "CREATE TABLE IF NOT EXISTS "

    .line 1069
    .line 1070
    const-string v25, "reverb_presets"

    .line 1071
    .line 1072
    const-string v26, " ("

    .line 1073
    .line 1074
    const-string v27, "_id INTEGER PRIMARY KEY,"

    .line 1075
    .line 1076
    const-string v28, "name TEXT NOT NULL,"

    .line 1077
    .line 1078
    const-string v29, "_data TEXT NOT NULL"

    .line 1079
    .line 1080
    const-string v30, ")"

    .line 1081
    .line 1082
    filled-new-array/range {v24 .. v30}, [Ljava/lang/String;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v0

    .line 1086
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v0

    .line 1090
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_f

    .line 1091
    .line 1092
    .line 1093
    move-object/from16 v1, v23

    .line 1094
    .line 1095
    :try_start_12
    invoke-static {v1, v2}, Lׅ/tt0;->К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_e

    .line 1096
    .line 1097
    .line 1098
    goto :goto_11

    .line 1099
    :catch_e
    move-exception v0

    .line 1100
    goto :goto_10

    .line 1101
    :catch_f
    move-exception v0

    .line 1102
    move-object/from16 v1, v23

    .line 1103
    .line 1104
    :goto_10
    const-string v6, "M70_alpha3"

    .line 1105
    .line 1106
    invoke-static {v6, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1107
    .line 1108
    .line 1109
    goto :goto_11

    .line 1110
    :cond_b
    move-object/from16 v1, v23

    .line 1111
    .line 1112
    :goto_11
    const/16 v0, 0x4b

    .line 1113
    .line 1114
    if-ge v3, v0, :cond_c

    .line 1115
    .line 1116
    :try_start_13
    const-string v0, "bind_to_usb"
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_11

    .line 1117
    .line 1118
    move-object/from16 v6, v18

    .line 1119
    .line 1120
    move-object/from16 v12, v22

    .line 1121
    .line 1122
    :try_start_14
    filled-new-array {v14, v6, v15, v0, v12}, [Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v0

    .line 1126
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v0

    .line 1130
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1131
    .line 1132
    .line 1133
    const-string v0, "bind_to_other"

    .line 1134
    .line 1135
    filled-new-array {v14, v6, v15, v0, v12}, [Ljava/lang/String;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v0

    .line 1139
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v0

    .line 1143
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_10

    .line 1144
    .line 1145
    .line 1146
    goto :goto_13

    .line 1147
    :catch_10
    move-exception v0

    .line 1148
    goto :goto_12

    .line 1149
    :catch_11
    move-exception v0

    .line 1150
    move-object/from16 v6, v18

    .line 1151
    .line 1152
    move-object/from16 v12, v22

    .line 1153
    .line 1154
    :goto_12
    const-string v13, "M71_alpha"

    .line 1155
    .line 1156
    invoke-static {v13, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1157
    .line 1158
    .line 1159
    goto :goto_13

    .line 1160
    :cond_c
    move-object/from16 v6, v18

    .line 1161
    .line 1162
    move-object/from16 v12, v22

    .line 1163
    .line 1164
    :goto_13
    const/16 v0, 0x4c

    .line 1165
    .line 1166
    if-ge v3, v0, :cond_d

    .line 1167
    .line 1168
    new-instance v0, Lׅ/zo0;

    .line 1169
    .line 1170
    const/4 v13, 0x1

    .line 1171
    invoke-direct {v0, v13}, Lׅ/zo0;-><init>(I)V

    .line 1172
    .line 1173
    .line 1174
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1175
    .line 1176
    .line 1177
    :cond_d
    const/16 v0, 0x57

    .line 1178
    .line 1179
    if-ge v3, v0, :cond_e

    .line 1180
    .line 1181
    new-instance v0, Lׅ/zo0;

    .line 1182
    .line 1183
    const/4 v13, 0x2

    .line 1184
    invoke-direct {v0, v13}, Lׅ/zo0;-><init>(I)V

    .line 1185
    .line 1186
    .line 1187
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1188
    .line 1189
    .line 1190
    const-string v13, "M82_beta31"

    .line 1191
    .line 1192
    :try_start_15
    const-string v0, "meta"

    .line 1193
    .line 1194
    filled-new-array {v14, v7, v15, v0, v10}, [Ljava/lang/String;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v0

    .line 1198
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v0

    .line 1202
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_12

    .line 1203
    .line 1204
    .line 1205
    goto :goto_14

    .line 1206
    :catch_12
    move-exception v0

    .line 1207
    invoke-static {v13, v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1208
    .line 1209
    .line 1210
    :goto_14
    :try_start_16
    const-string v0, "wave"

    .line 1211
    .line 1212
    const-string v10, " BLOB"

    .line 1213
    .line 1214
    filled-new-array {v14, v7, v15, v0, v10}, [Ljava/lang/String;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v0

    .line 1218
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v0

    .line 1222
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_13

    .line 1223
    .line 1224
    .line 1225
    goto :goto_15

    .line 1226
    :catch_13
    move-exception v0

    .line 1227
    invoke-static {v13, v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1228
    .line 1229
    .line 1230
    :goto_15
    invoke-static {v2}, Lׅ/pl2;->J(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 1231
    .line 1232
    .line 1233
    :try_start_17
    const-string v0, "milk_presets_parent_id_fragment_index on "

    .line 1234
    .line 1235
    const-string v10, "milk_presets(parent_id, fragment)"
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_15

    .line 1236
    .line 1237
    move-object/from16 v13, v21

    .line 1238
    .line 1239
    :try_start_18
    filled-new-array {v13, v0, v10}, [Ljava/lang/String;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v0

    .line 1243
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v0

    .line 1247
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_14

    .line 1248
    .line 1249
    .line 1250
    goto :goto_17

    .line 1251
    :catch_14
    move-exception v0

    .line 1252
    goto :goto_16

    .line 1253
    :catch_15
    move-exception v0

    .line 1254
    move-object/from16 v13, v21

    .line 1255
    .line 1256
    :goto_16
    const-string v10, "M02_Indexes"

    .line 1257
    .line 1258
    invoke-static {v10, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1259
    .line 1260
    .line 1261
    goto :goto_17

    .line 1262
    :cond_e
    move-object/from16 v13, v21

    .line 1263
    .line 1264
    :goto_17
    const/16 v0, 0x6a

    .line 1265
    .line 1266
    if-ge v3, v0, :cond_f

    .line 1267
    .line 1268
    new-instance v0, Lׅ/bp0;

    .line 1269
    .line 1270
    const/4 v10, 0x1

    .line 1271
    invoke-direct {v0, v10}, Lׅ/bp0;-><init>(I)V

    .line 1272
    .line 1273
    .line 1274
    invoke-virtual {v0, v2, v1, v3}, Lׅ/bp0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1275
    .line 1276
    .line 1277
    new-instance v0, Lׅ/zo0;

    .line 1278
    .line 1279
    const/4 v10, 0x3

    .line 1280
    invoke-direct {v0, v10}, Lׅ/zo0;-><init>(I)V

    .line 1281
    .line 1282
    .line 1283
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1284
    .line 1285
    .line 1286
    const-string v0, "milk_presets"

    .line 1287
    .line 1288
    :try_start_19
    const-string v10, "shuffle_order"

    .line 1289
    .line 1290
    filled-new-array {v14, v0, v15, v10, v12}, [Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v10

    .line 1294
    invoke-static {v10}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v10

    .line 1298
    invoke-virtual {v2, v10}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 1299
    .line 1300
    .line 1301
    const-string v10, "_shuffle_order ON "
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_16

    .line 1302
    .line 1303
    move-object/from16 v18, v4

    .line 1304
    .line 1305
    :try_start_1a
    const-string v4, "(shuffle_order)"

    .line 1306
    .line 1307
    filled-new-array {v13, v0, v10, v0, v4}, [Ljava/lang/String;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v0

    .line 1311
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v0

    .line 1315
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_17

    .line 1316
    .line 1317
    .line 1318
    goto :goto_18

    .line 1319
    :catch_16
    move-object/from16 v18, v4

    .line 1320
    .line 1321
    :catch_17
    const-string v0, "M03_Beta3"

    .line 1322
    .line 1323
    invoke-static {v0, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1324
    .line 1325
    .line 1326
    :goto_18
    const/16 v17, 0x1

    .line 1327
    .line 1328
    const/16 v23, 0x1

    .line 1329
    .line 1330
    goto :goto_19

    .line 1331
    :cond_f
    move-object/from16 v18, v4

    .line 1332
    .line 1333
    const/16 v23, 0x0

    .line 1334
    .line 1335
    :goto_19
    const/16 v0, 0x6b

    .line 1336
    .line 1337
    if-ge v3, v0, :cond_10

    .line 1338
    .line 1339
    :try_start_1b
    const-string v0, " SET is_cue="

    .line 1340
    .line 1341
    const/4 v4, 0x2

    .line 1342
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v4

    .line 1346
    const-string v10, " WHERE is_cue=1 AND name NOT LIKE \'%.cue\' COLLATE NOCASE"
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_19

    .line 1347
    .line 1348
    move-object/from16 v21, v13

    .line 1349
    .line 1350
    move-object/from16 v13, v20

    .line 1351
    .line 1352
    :try_start_1c
    filled-new-array {v5, v13, v0, v4, v10}, [Ljava/lang/String;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v0

    .line 1356
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v0

    .line 1360
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_18

    .line 1361
    .line 1362
    .line 1363
    goto :goto_1b

    .line 1364
    :catch_18
    move-exception v0

    .line 1365
    goto :goto_1a

    .line 1366
    :catch_19
    move-exception v0

    .line 1367
    move-object/from16 v21, v13

    .line 1368
    .line 1369
    move-object/from16 v13, v20

    .line 1370
    .line 1371
    :goto_1a
    const-string v4, "M84"

    .line 1372
    .line 1373
    invoke-static {v4, v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1374
    .line 1375
    .line 1376
    goto :goto_1b

    .line 1377
    :cond_10
    move-object/from16 v21, v13

    .line 1378
    .line 1379
    move-object/from16 v13, v20

    .line 1380
    .line 1381
    :goto_1b
    const/16 v0, 0x6d

    .line 1382
    .line 1383
    const-string v4, " WHERE uri=\'compiled:\'"

    .line 1384
    .line 1385
    const-string v10, "milk_preset_containers"

    .line 1386
    .line 1387
    if-ge v3, v0, :cond_11

    .line 1388
    .line 1389
    :try_start_1d
    filled-new-array {v11, v10, v4}, [Ljava/lang/String;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v0

    .line 1393
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v0

    .line 1397
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_1a

    .line 1398
    .line 1399
    .line 1400
    goto :goto_1c

    .line 1401
    :catch_1a
    const-string v0, "M04"

    .line 1402
    .line 1403
    invoke-static {v0, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1404
    .line 1405
    .line 1406
    :cond_11
    :goto_1c
    const/16 v0, 0x70

    .line 1407
    .line 1408
    if-ge v3, v0, :cond_12

    .line 1409
    .line 1410
    new-instance v0, Lׅ/zo0;

    .line 1411
    .line 1412
    move-object/from16 v20, v5

    .line 1413
    .line 1414
    const/4 v5, 0x4

    .line 1415
    invoke-direct {v0, v5}, Lׅ/zo0;-><init>(I)V

    .line 1416
    .line 1417
    .line 1418
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1419
    .line 1420
    .line 1421
    goto :goto_1d

    .line 1422
    :cond_12
    move-object/from16 v20, v5

    .line 1423
    .line 1424
    :goto_1d
    const/16 v0, 0x71

    .line 1425
    .line 1426
    if-ge v3, v0, :cond_13

    .line 1427
    .line 1428
    :try_start_1e
    const-string v0, "album_year"

    .line 1429
    .line 1430
    const-string v5, " INTEGER NOT NULL DEFAULT 10000"

    .line 1431
    .line 1432
    filled-new-array {v14, v9, v15, v0, v5}, [Ljava/lang/String;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v0

    .line 1436
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v0

    .line 1440
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_1b

    .line 1441
    .line 1442
    .line 1443
    goto :goto_1e

    .line 1444
    :catch_1b
    const-string v0, "M85"

    .line 1445
    .line 1446
    invoke-static {v0, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1447
    .line 1448
    .line 1449
    :cond_13
    :goto_1e
    const/16 v0, 0x72

    .line 1450
    .line 1451
    const-string v5, " INTEGER NOT NULL DEFAULT 0"

    .line 1452
    .line 1453
    if-ge v3, v0, :cond_14

    .line 1454
    .line 1455
    :try_start_1f
    const-string v0, "last_pos"

    .line 1456
    .line 1457
    filled-new-array {v14, v7, v15, v0, v5}, [Ljava/lang/String;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v0

    .line 1461
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v0

    .line 1465
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_1c

    .line 1466
    .line 1467
    .line 1468
    goto :goto_1f

    .line 1469
    :catch_1c
    const-string v0, "M87_last_position"

    .line 1470
    .line 1471
    invoke-static {v0, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1472
    .line 1473
    .line 1474
    :cond_14
    :goto_1f
    const/16 v0, 0x73

    .line 1475
    .line 1476
    if-ge v3, v0, :cond_15

    .line 1477
    .line 1478
    :try_start_20
    const-string v0, "bind_to_cc"

    .line 1479
    .line 1480
    filled-new-array {v14, v6, v15, v0, v12}, [Ljava/lang/String;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v0

    .line 1484
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v0

    .line 1488
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_1d

    .line 1489
    .line 1490
    .line 1491
    goto :goto_20

    .line 1492
    :catch_1d
    move-exception v0

    .line 1493
    const-string v9, "M88_bind_to_cc"

    .line 1494
    .line 1495
    invoke-static {v9, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1496
    .line 1497
    .line 1498
    :cond_15
    :goto_20
    const/16 v0, 0x76

    .line 1499
    .line 1500
    const-string v9, "playlists"

    .line 1501
    .line 1502
    if-ge v3, v0, :cond_16

    .line 1503
    .line 1504
    const-string v0, "played_at"

    .line 1505
    .line 1506
    move-object/from16 v12, v19

    .line 1507
    .line 1508
    filled-new-array {v14, v12, v15, v0, v5}, [Ljava/lang/String;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v0

    .line 1512
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1513
    .line 1514
    .line 1515
    const-string v0, "_played_at ON "

    .line 1516
    .line 1517
    move-object/from16 v19, v7

    .line 1518
    .line 1519
    const-string v7, "(played_at)"

    .line 1520
    .line 1521
    move-object/from16 v22, v6

    .line 1522
    .line 1523
    move-object/from16 v6, v18

    .line 1524
    .line 1525
    filled-new-array {v6, v12, v0, v12, v7}, [Ljava/lang/String;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v0

    .line 1529
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1530
    .line 1531
    .line 1532
    const-string v0, "keep_list_pos"

    .line 1533
    .line 1534
    filled-new-array {v14, v9, v15, v0, v5}, [Ljava/lang/String;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v6

    .line 1538
    invoke-static {v2, v6}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1539
    .line 1540
    .line 1541
    const-string v6, "keep_track_pos"

    .line 1542
    .line 1543
    filled-new-array {v14, v9, v15, v6, v5}, [Ljava/lang/String;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v7

    .line 1547
    invoke-static {v2, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1548
    .line 1549
    .line 1550
    filled-new-array {v14, v13, v15, v0, v5}, [Ljava/lang/String;

    .line 1551
    .line 1552
    .line 1553
    move-result-object v0

    .line 1554
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1555
    .line 1556
    .line 1557
    filled-new-array {v14, v13, v15, v6, v5}, [Ljava/lang/String;

    .line 1558
    .line 1559
    .line 1560
    move-result-object v0

    .line 1561
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1562
    .line 1563
    .line 1564
    goto :goto_21

    .line 1565
    :cond_16
    move-object/from16 v22, v6

    .line 1566
    .line 1567
    move-object/from16 v19, v7

    .line 1568
    .line 1569
    :goto_21
    const/16 v0, 0x7c

    .line 1570
    .line 1571
    if-ge v3, v0, :cond_17

    .line 1572
    .line 1573
    new-instance v0, Lׅ/zo0;

    .line 1574
    .line 1575
    const/4 v6, 0x5

    .line 1576
    invoke-direct {v0, v6}, Lׅ/zo0;-><init>(I)V

    .line 1577
    .line 1578
    .line 1579
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1580
    .line 1581
    .line 1582
    :cond_17
    const/16 v0, 0x7d

    .line 1583
    .line 1584
    if-ge v3, v0, :cond_18

    .line 1585
    .line 1586
    const-string v0, "duration"

    .line 1587
    .line 1588
    filled-new-array {v14, v9, v15, v0, v5}, [Ljava/lang/String;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v0

    .line 1592
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1593
    .line 1594
    .line 1595
    :cond_18
    const/16 v0, 0x7e

    .line 1596
    .line 1597
    if-ge v3, v0, :cond_19

    .line 1598
    .line 1599
    new-instance v0, Lׅ/zo0;

    .line 1600
    .line 1601
    const/4 v6, 0x6

    .line 1602
    invoke-direct {v0, v6}, Lׅ/zo0;-><init>(I)V

    .line 1603
    .line 1604
    .line 1605
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1606
    .line 1607
    .line 1608
    :cond_19
    const/16 v0, 0x87

    .line 1609
    .line 1610
    if-ge v3, v0, :cond_1a

    .line 1611
    .line 1612
    new-instance v0, Lׅ/ap0;

    .line 1613
    .line 1614
    invoke-direct {v0}, Lׅ/ap0;-><init>()V

    .line 1615
    .line 1616
    .line 1617
    invoke-virtual {v0, v2, v1, v3}, Lׅ/ap0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1618
    .line 1619
    .line 1620
    invoke-virtual {v0}, Lׅ/ap0;->N()Z

    .line 1621
    .line 1622
    .line 1623
    move-result v0

    .line 1624
    or-int v17, v17, v0

    .line 1625
    .line 1626
    :cond_1a
    const/16 v0, 0x8c

    .line 1627
    .line 1628
    const-string v6, "pref_search"

    .line 1629
    .line 1630
    if-ge v3, v0, :cond_1b

    .line 1631
    .line 1632
    const-string v0, "DROP TABLE IF EXISTS "

    .line 1633
    .line 1634
    filled-new-array {v0, v6}, [Ljava/lang/String;

    .line 1635
    .line 1636
    .line 1637
    move-result-object v7

    .line 1638
    invoke-static {v2, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1639
    .line 1640
    .line 1641
    const-string v31, "icon INTEGER NOT NULL DEFAULT 0"

    .line 1642
    .line 1643
    const-string v32, ")"

    .line 1644
    .line 1645
    const-string v24, "CREATE TABLE "

    .line 1646
    .line 1647
    const-string v25, "pref_search"

    .line 1648
    .line 1649
    const-string v26, " ("

    .line 1650
    .line 1651
    const-string v27, "_id INTEGER PRIMARY KEY,"

    .line 1652
    .line 1653
    const-string v28, "breadcrumb TEXT,"

    .line 1654
    .line 1655
    const-string v29, "pref_uri TEXT,"

    .line 1656
    .line 1657
    const-string v30, "pref_key TEXT,"

    .line 1658
    .line 1659
    filled-new-array/range {v24 .. v32}, [Ljava/lang/String;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v7

    .line 1663
    invoke-static {v2, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1664
    .line 1665
    .line 1666
    const-string v7, "pref_search_fts"

    .line 1667
    .line 1668
    filled-new-array {v0, v7}, [Ljava/lang/String;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v0

    .line 1672
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1673
    .line 1674
    .line 1675
    const-string v29, "summary"

    .line 1676
    .line 1677
    const-string v30, ")"

    .line 1678
    .line 1679
    const-string v24, "CREATE VIRTUAL TABLE "

    .line 1680
    .line 1681
    const-string v25, "pref_search_fts"

    .line 1682
    .line 1683
    const-string v26, " USING fts4(tokenize=unicode61, "

    .line 1684
    .line 1685
    const-string v27, "title"

    .line 1686
    .line 1687
    const-string v28, ","

    .line 1688
    .line 1689
    filled-new-array/range {v24 .. v30}, [Ljava/lang/String;

    .line 1690
    .line 1691
    .line 1692
    move-result-object v0

    .line 1693
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1694
    .line 1695
    .line 1696
    :cond_1b
    const/16 v0, 0x91

    .line 1697
    .line 1698
    if-ge v3, v0, :cond_1c

    .line 1699
    .line 1700
    new-instance v0, Lׅ/zo0;

    .line 1701
    .line 1702
    const/4 v7, 0x7

    .line 1703
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1704
    .line 1705
    .line 1706
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1707
    .line 1708
    .line 1709
    const/16 v17, 0x1

    .line 1710
    .line 1711
    :cond_1c
    const/16 v0, 0x95

    .line 1712
    .line 1713
    if-ge v3, v0, :cond_1d

    .line 1714
    .line 1715
    new-instance v0, Lׅ/zo0;

    .line 1716
    .line 1717
    const/16 v7, 0x8

    .line 1718
    .line 1719
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1720
    .line 1721
    .line 1722
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1723
    .line 1724
    .line 1725
    const/16 v17, 0x1

    .line 1726
    .line 1727
    :cond_1d
    const/16 v0, 0x96

    .line 1728
    .line 1729
    if-ge v3, v0, :cond_1e

    .line 1730
    .line 1731
    new-instance v0, Lׅ/zo0;

    .line 1732
    .line 1733
    const/16 v7, 0x9

    .line 1734
    .line 1735
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1736
    .line 1737
    .line 1738
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1739
    .line 1740
    .line 1741
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1742
    .line 1743
    .line 1744
    move-result v0

    .line 1745
    or-int v17, v17, v0

    .line 1746
    .line 1747
    :cond_1e
    const/16 v0, 0x9a

    .line 1748
    .line 1749
    if-ge v3, v0, :cond_1f

    .line 1750
    .line 1751
    new-instance v0, Lׅ/zo0;

    .line 1752
    .line 1753
    const/16 v7, 0xa

    .line 1754
    .line 1755
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1756
    .line 1757
    .line 1758
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1759
    .line 1760
    .line 1761
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1762
    .line 1763
    .line 1764
    move-result v0

    .line 1765
    or-int v17, v17, v0

    .line 1766
    .line 1767
    :cond_1f
    const/16 v0, 0x9b

    .line 1768
    .line 1769
    if-ge v3, v0, :cond_20

    .line 1770
    .line 1771
    new-instance v0, Lׅ/zo0;

    .line 1772
    .line 1773
    const/16 v7, 0xf

    .line 1774
    .line 1775
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1776
    .line 1777
    .line 1778
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1779
    .line 1780
    .line 1781
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1782
    .line 1783
    .line 1784
    move-result v0

    .line 1785
    or-int v17, v17, v0

    .line 1786
    .line 1787
    :cond_20
    const/16 v0, 0x9c

    .line 1788
    .line 1789
    if-ge v3, v0, :cond_21

    .line 1790
    .line 1791
    new-instance v0, Lׅ/zo0;

    .line 1792
    .line 1793
    const/16 v7, 0x10

    .line 1794
    .line 1795
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1796
    .line 1797
    .line 1798
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1799
    .line 1800
    .line 1801
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1802
    .line 1803
    .line 1804
    move-result v0

    .line 1805
    or-int v17, v17, v0

    .line 1806
    .line 1807
    :cond_21
    const/16 v0, 0xa0

    .line 1808
    .line 1809
    if-ge v3, v0, :cond_22

    .line 1810
    .line 1811
    new-instance v0, Lׅ/zo0;

    .line 1812
    .line 1813
    const/16 v7, 0x11

    .line 1814
    .line 1815
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1816
    .line 1817
    .line 1818
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1819
    .line 1820
    .line 1821
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1822
    .line 1823
    .line 1824
    move-result v0

    .line 1825
    or-int v17, v17, v0

    .line 1826
    .line 1827
    :cond_22
    const/16 v0, 0xaa

    .line 1828
    .line 1829
    if-ge v3, v0, :cond_23

    .line 1830
    .line 1831
    new-instance v0, Lׅ/zo0;

    .line 1832
    .line 1833
    const/16 v7, 0x12

    .line 1834
    .line 1835
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1836
    .line 1837
    .line 1838
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1839
    .line 1840
    .line 1841
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1842
    .line 1843
    .line 1844
    move-result v0

    .line 1845
    or-int v17, v17, v0

    .line 1846
    .line 1847
    :cond_23
    const/16 v0, 0xab

    .line 1848
    .line 1849
    if-ge v3, v0, :cond_24

    .line 1850
    .line 1851
    new-instance v0, Lׅ/zo0;

    .line 1852
    .line 1853
    const/16 v7, 0x13

    .line 1854
    .line 1855
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1856
    .line 1857
    .line 1858
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1859
    .line 1860
    .line 1861
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1862
    .line 1863
    .line 1864
    move-result v0

    .line 1865
    or-int v17, v17, v0

    .line 1866
    .line 1867
    :cond_24
    const/16 v0, 0xad

    .line 1868
    .line 1869
    if-ge v3, v0, :cond_25

    .line 1870
    .line 1871
    new-instance v0, Lׅ/zo0;

    .line 1872
    .line 1873
    const/16 v7, 0x14

    .line 1874
    .line 1875
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1876
    .line 1877
    .line 1878
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1879
    .line 1880
    .line 1881
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1882
    .line 1883
    .line 1884
    move-result v0

    .line 1885
    or-int v17, v17, v0

    .line 1886
    .line 1887
    :cond_25
    const/16 v0, 0xb0

    .line 1888
    .line 1889
    if-ge v3, v0, :cond_26

    .line 1890
    .line 1891
    new-instance v0, Lׅ/zo0;

    .line 1892
    .line 1893
    const/16 v7, 0x15

    .line 1894
    .line 1895
    invoke-direct {v0, v7}, Lׅ/zo0;-><init>(I)V

    .line 1896
    .line 1897
    .line 1898
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1899
    .line 1900
    .line 1901
    invoke-virtual {v0}, Lׅ/vp0;->N()Z

    .line 1902
    .line 1903
    .line 1904
    move-result v0

    .line 1905
    or-int v17, v17, v0

    .line 1906
    .line 1907
    :cond_26
    const/16 v0, 0xbd

    .line 1908
    .line 1909
    if-ge v3, v0, :cond_27

    .line 1910
    .line 1911
    :try_start_21
    filled-new-array {v11, v10, v4}, [Ljava/lang/String;

    .line 1912
    .line 1913
    .line 1914
    move-result-object v0

    .line 1915
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 1916
    .line 1917
    .line 1918
    move-result-object v0

    .line 1919
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_21
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_1e

    .line 1920
    .line 1921
    .line 1922
    goto :goto_22

    .line 1923
    :catch_1e
    const-string v0, "M_milk_889"

    .line 1924
    .line 1925
    invoke-static {v0, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1926
    .line 1927
    .line 1928
    :cond_27
    :goto_22
    const/16 v0, 0xc7

    .line 1929
    .line 1930
    if-ge v3, v0, :cond_28

    .line 1931
    .line 1932
    new-instance v0, Lׅ/zo0;

    .line 1933
    .line 1934
    const/16 v4, 0x16

    .line 1935
    .line 1936
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 1937
    .line 1938
    .line 1939
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1940
    .line 1941
    .line 1942
    :cond_28
    const/16 v0, 0xcf

    .line 1943
    .line 1944
    if-ge v3, v0, :cond_29

    .line 1945
    .line 1946
    new-instance v0, Lׅ/zo0;

    .line 1947
    .line 1948
    const/16 v4, 0x17

    .line 1949
    .line 1950
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 1951
    .line 1952
    .line 1953
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1954
    .line 1955
    .line 1956
    :cond_29
    const/16 v0, 0xd6

    .line 1957
    .line 1958
    if-ge v3, v0, :cond_2a

    .line 1959
    .line 1960
    new-instance v0, Lׅ/zo0;

    .line 1961
    .line 1962
    const/16 v4, 0x18

    .line 1963
    .line 1964
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 1965
    .line 1966
    .line 1967
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 1968
    .line 1969
    .line 1970
    :cond_2a
    const/16 v0, 0xd8

    .line 1971
    .line 1972
    if-ge v3, v0, :cond_2b

    .line 1973
    .line 1974
    const-string v12, "updated_at INTEGER NOT NULL"

    .line 1975
    .line 1976
    const-string v13, ")"

    .line 1977
    .line 1978
    const-string v7, "CREATE TABLE "

    .line 1979
    .line 1980
    const-string v8, "search_history"

    .line 1981
    .line 1982
    const-string v9, " ("

    .line 1983
    .line 1984
    const-string v10, "_id INTEGER PRIMARY KEY,"

    .line 1985
    .line 1986
    const-string v11, "term TEXT NOT NULL COLLATE NOCASE,"

    .line 1987
    .line 1988
    filled-new-array/range {v7 .. v13}, [Ljava/lang/String;

    .line 1989
    .line 1990
    .line 1991
    move-result-object v0

    .line 1992
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 1993
    .line 1994
    .line 1995
    const-string v0, "_updated_at  on "

    .line 1996
    .line 1997
    const-string v4, "(updated_at)"

    .line 1998
    .line 1999
    const-string v7, "search_history"

    .line 2000
    .line 2001
    move-object/from16 v13, v21

    .line 2002
    .line 2003
    filled-new-array {v13, v7, v0, v7, v4}, [Ljava/lang/String;

    .line 2004
    .line 2005
    .line 2006
    move-result-object v0

    .line 2007
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 2008
    .line 2009
    .line 2010
    const-string v0, "_term  on "

    .line 2011
    .line 2012
    const-string v4, "(term)"

    .line 2013
    .line 2014
    const-string v8, "CREATE UNIQUE INDEX IF NOT EXISTS "

    .line 2015
    .line 2016
    filled-new-array {v8, v7, v0, v7, v4}, [Ljava/lang/String;

    .line 2017
    .line 2018
    .line 2019
    move-result-object v0

    .line 2020
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 2021
    .line 2022
    .line 2023
    :cond_2b
    const/16 v0, 0xda

    .line 2024
    .line 2025
    if-ge v3, v0, :cond_2c

    .line 2026
    .line 2027
    const-string v0, "UPDATE eq_presets SET preset=NULL WHERE preset=0 AND NOT (INSTR(name, \'<\')==1 AND INSTR(name, \'>\')==LENGTH(name)) AND parametric=0"

    .line 2028
    .line 2029
    :try_start_22
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_0

    .line 2030
    .line 2031
    .line 2032
    goto :goto_23

    .line 2033
    :catchall_0
    move-exception v0

    .line 2034
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v0

    .line 2038
    const/4 v4, 0x0

    .line 2039
    const-string v7, "Migration"

    .line 2040
    .line 2041
    invoke-static {v7, v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2042
    .line 2043
    .line 2044
    :goto_23
    const-string v0, " WHERE preset=0 AND parametric=0"

    .line 2045
    .line 2046
    const-string v4, " ORDER BY updated_at DESC LIMIT 1"

    .line 2047
    .line 2048
    const-string v7, "SELECT _id FROM "

    .line 2049
    .line 2050
    move-object/from16 v8, v22

    .line 2051
    .line 2052
    filled-new-array {v7, v8, v0, v4}, [Ljava/lang/String;

    .line 2053
    .line 2054
    .line 2055
    move-result-object v0

    .line 2056
    invoke-static {v0}, Lׅ/i2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 2057
    .line 2058
    .line 2059
    move-result-object v0

    .line 2060
    const-wide/16 v9, -0x1

    .line 2061
    .line 2062
    const-string v4, "MB_911"

    .line 2063
    .line 2064
    invoke-static {v4, v2, v0, v9, v10}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 2065
    .line 2066
    .line 2067
    move-result-wide v9

    .line 2068
    const-string v0, " SET preset=NULL, name=\'Restored Preset \'||_id WHERE preset=0 AND parametric=0 AND _id!="

    .line 2069
    .line 2070
    invoke-static {v0, v9, v10}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 2071
    .line 2072
    .line 2073
    move-result-object v0

    .line 2074
    move-object/from16 v4, v20

    .line 2075
    .line 2076
    filled-new-array {v4, v8, v0}, [Ljava/lang/String;

    .line 2077
    .line 2078
    .line 2079
    move-result-object v0

    .line 2080
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 2081
    .line 2082
    .line 2083
    goto :goto_24

    .line 2084
    :cond_2c
    move-object/from16 v8, v22

    .line 2085
    .line 2086
    :goto_24
    const/16 v0, 0xdd

    .line 2087
    .line 2088
    if-ge v3, v0, :cond_2d

    .line 2089
    .line 2090
    new-instance v0, Lׅ/zo0;

    .line 2091
    .line 2092
    const/16 v4, 0x19

    .line 2093
    .line 2094
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2095
    .line 2096
    .line 2097
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2098
    .line 2099
    .line 2100
    :cond_2d
    const/16 v0, 0xde

    .line 2101
    .line 2102
    if-ge v3, v0, :cond_2e

    .line 2103
    .line 2104
    const-string v0, "type"

    .line 2105
    .line 2106
    filled-new-array {v14, v6, v15, v0, v5}, [Ljava/lang/String;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v0

    .line 2110
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 2111
    .line 2112
    .line 2113
    const-string v30, "type"

    .line 2114
    .line 2115
    const-string v31, ")"

    .line 2116
    .line 2117
    const-string v24, "CREATE INDEX IF NOT EXISTS "

    .line 2118
    .line 2119
    const-string v25, "pref_search"

    .line 2120
    .line 2121
    const-string v26, "_type"

    .line 2122
    .line 2123
    const-string v27, " ON "

    .line 2124
    .line 2125
    const-string v28, "pref_search"

    .line 2126
    .line 2127
    const-string v29, "("

    .line 2128
    .line 2129
    filled-new-array/range {v24 .. v31}, [Ljava/lang/String;

    .line 2130
    .line 2131
    .line 2132
    move-result-object v0

    .line 2133
    invoke-static {v2, v0}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 2134
    .line 2135
    .line 2136
    :cond_2e
    const/16 v0, 0xe5

    .line 2137
    .line 2138
    if-ge v3, v0, :cond_2f

    .line 2139
    .line 2140
    new-instance v0, Lׅ/zo0;

    .line 2141
    .line 2142
    const/16 v4, 0x1a

    .line 2143
    .line 2144
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2145
    .line 2146
    .line 2147
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2148
    .line 2149
    .line 2150
    :cond_2f
    const/16 v0, 0xe7

    .line 2151
    .line 2152
    if-ge v3, v0, :cond_30

    .line 2153
    .line 2154
    new-instance v0, Lׅ/zo0;

    .line 2155
    .line 2156
    const/16 v4, 0x1b

    .line 2157
    .line 2158
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2159
    .line 2160
    .line 2161
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2162
    .line 2163
    .line 2164
    :cond_30
    const/16 v0, 0xe8

    .line 2165
    .line 2166
    if-ge v3, v0, :cond_31

    .line 2167
    .line 2168
    new-instance v0, Lׅ/zo0;

    .line 2169
    .line 2170
    const/16 v4, 0x1c

    .line 2171
    .line 2172
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2173
    .line 2174
    .line 2175
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2176
    .line 2177
    .line 2178
    :cond_31
    const/16 v0, 0xea

    .line 2179
    .line 2180
    if-ge v3, v0, :cond_32

    .line 2181
    .line 2182
    new-instance v0, Lׅ/zo0;

    .line 2183
    .line 2184
    const/16 v4, 0x1d

    .line 2185
    .line 2186
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2187
    .line 2188
    .line 2189
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2190
    .line 2191
    .line 2192
    :cond_32
    const/16 v0, 0xec

    .line 2193
    .line 2194
    if-ge v3, v0, :cond_33

    .line 2195
    .line 2196
    new-instance v0, Lׅ/bp0;

    .line 2197
    .line 2198
    const/4 v4, 0x0

    .line 2199
    invoke-direct {v0, v4}, Lׅ/bp0;-><init>(I)V

    .line 2200
    .line 2201
    .line 2202
    invoke-virtual {v0, v2, v1, v3}, Lׅ/bp0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2203
    .line 2204
    .line 2205
    :cond_33
    const/16 v0, 0xee

    .line 2206
    .line 2207
    const-string v4, "ADD COLUMN "

    .line 2208
    .line 2209
    const-string v5, "ALTER TABLE"

    .line 2210
    .line 2211
    if-ge v3, v0, :cond_34

    .line 2212
    .line 2213
    const-string v0, "uri"

    .line 2214
    .line 2215
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 2216
    .line 2217
    .line 2218
    move-result-object v0

    .line 2219
    const-string v6, "TEXT"

    .line 2220
    .line 2221
    const-string v7, "settings_search_history"

    .line 2222
    .line 2223
    filled-new-array {v5, v7, v4, v0, v6}, [Ljava/lang/String;

    .line 2224
    .line 2225
    .line 2226
    move-result-object v0

    .line 2227
    invoke-static {v2, v0}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 2228
    .line 2229
    .line 2230
    :cond_34
    const/16 v0, 0xf1

    .line 2231
    .line 2232
    const-string v6, "SET"

    .line 2233
    .line 2234
    const-string v7, "UPDATE"

    .line 2235
    .line 2236
    const-string v9, "INTEGER NOT NULL DEFAULT 0"

    .line 2237
    .line 2238
    if-ge v3, v0, :cond_35

    .line 2239
    .line 2240
    const-string v0, "folder_files.total_played_times"

    .line 2241
    .line 2242
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 2243
    .line 2244
    .line 2245
    move-result-object v0

    .line 2246
    move-object/from16 v10, v19

    .line 2247
    .line 2248
    filled-new-array {v5, v10, v4, v0, v9}, [Ljava/lang/String;

    .line 2249
    .line 2250
    .line 2251
    move-result-object v0

    .line 2252
    invoke-static {v2, v0}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 2253
    .line 2254
    .line 2255
    const-string v0, "total_played_times=played_times"

    .line 2256
    .line 2257
    filled-new-array {v7, v10, v6, v0}, [Ljava/lang/String;

    .line 2258
    .line 2259
    .line 2260
    move-result-object v0

    .line 2261
    invoke-static {v2, v0}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 2262
    .line 2263
    .line 2264
    goto :goto_25

    .line 2265
    :cond_35
    move-object/from16 v10, v19

    .line 2266
    .line 2267
    :goto_25
    const/16 v0, 0xf2

    .line 2268
    .line 2269
    if-ge v3, v0, :cond_36

    .line 2270
    .line 2271
    const-string v0, "in_playlist"

    .line 2272
    .line 2273
    filled-new-array {v5, v10, v4, v0, v9}, [Ljava/lang/String;

    .line 2274
    .line 2275
    .line 2276
    move-result-object v0

    .line 2277
    invoke-static {v2, v0}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 2278
    .line 2279
    .line 2280
    const-string v0, "in_playlist=EXISTS(SELECT 1 FROM playlist_entries WHERE folder_file_id=folder_files._id)"

    .line 2281
    .line 2282
    filled-new-array {v7, v10, v6, v0}, [Ljava/lang/String;

    .line 2283
    .line 2284
    .line 2285
    move-result-object v0

    .line 2286
    invoke-static {v2, v0}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 2287
    .line 2288
    .line 2289
    :cond_36
    const/16 v0, 0xf5

    .line 2290
    .line 2291
    if-ge v3, v0, :cond_37

    .line 2292
    .line 2293
    new-instance v0, Lׅ/zo0;

    .line 2294
    .line 2295
    const/16 v4, 0xb

    .line 2296
    .line 2297
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2298
    .line 2299
    .line 2300
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2301
    .line 2302
    .line 2303
    const/4 v5, 0x1

    .line 2304
    goto :goto_26

    .line 2305
    :cond_37
    const/4 v5, 0x0

    .line 2306
    :goto_26
    const/16 v0, 0xf8

    .line 2307
    .line 2308
    if-ge v3, v0, :cond_38

    .line 2309
    .line 2310
    new-instance v0, Lׅ/zo0;

    .line 2311
    .line 2312
    const/16 v4, 0xc

    .line 2313
    .line 2314
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2315
    .line 2316
    .line 2317
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2318
    .line 2319
    .line 2320
    :cond_38
    const/16 v0, 0xf9

    .line 2321
    .line 2322
    if-ge v3, v0, :cond_39

    .line 2323
    .line 2324
    new-instance v0, Lׅ/zo0;

    .line 2325
    .line 2326
    const/16 v4, 0xd

    .line 2327
    .line 2328
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2329
    .line 2330
    .line 2331
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2332
    .line 2333
    .line 2334
    :cond_39
    const/16 v0, 0xfa

    .line 2335
    .line 2336
    if-ge v3, v0, :cond_3a

    .line 2337
    .line 2338
    const-string v0, "bind_to_usb, bind_to_cc, bind_to_other) WHERE"

    .line 2339
    .line 2340
    const-string v4, "(bind_to_wired=1 OR bind_to_speaker=1 OR bind_to_bt=1 OR bind_to_usb=1 OR bind_to_cc=1 OR bind_to_other=1)"

    .line 2341
    .line 2342
    const-string v6, "CREATE INDEX IF NOT EXISTS eq_presets_generic_device_bindings ON"

    .line 2343
    .line 2344
    const-string v7, "(name COLLATE NOCASE, parametric, _id, bind_to_wired, bind_to_speaker, bind_to_bt,"

    .line 2345
    .line 2346
    filled-new-array {v6, v8, v7, v0, v4}, [Ljava/lang/String;

    .line 2347
    .line 2348
    .line 2349
    move-result-object v0

    .line 2350
    invoke-static {v2, v0}, Lׅ/vp0;->U(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Z

    .line 2351
    .line 2352
    .line 2353
    :cond_3a
    const/16 v0, 0xfb

    .line 2354
    .line 2355
    if-ge v3, v0, :cond_3b

    .line 2356
    .line 2357
    new-instance v0, Lׅ/zo0;

    .line 2358
    .line 2359
    const/16 v4, 0xe

    .line 2360
    .line 2361
    invoke-direct {v0, v4}, Lׅ/zo0;-><init>(I)V

    .line 2362
    .line 2363
    .line 2364
    invoke-virtual {v0, v2, v1, v3}, Lׅ/zo0;->c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V

    .line 2365
    .line 2366
    .line 2367
    :cond_3b
    if-eqz v17, :cond_3c

    .line 2368
    .line 2369
    const/16 v28, 0x0

    .line 2370
    .line 2371
    const/16 v29, 0x1

    .line 2372
    .line 2373
    move-object/from16 v1, p0

    .line 2374
    .line 2375
    iget-object v0, v1, Lׅ/ir;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 2376
    .line 2377
    const-string v22, "db migration"

    .line 2378
    .line 2379
    move/from16 v24, v23

    .line 2380
    .line 2381
    const/16 v23, 0x0

    .line 2382
    .line 2383
    const/16 v25, 0x0

    .line 2384
    .line 2385
    const/16 v26, 0x0

    .line 2386
    .line 2387
    const/16 v27, 0x0

    .line 2388
    .line 2389
    move-object/from16 v21, v0

    .line 2390
    .line 2391
    invoke-static/range {v21 .. v29}, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->В(Landroid/content/Context;Ljava/lang/String;ZZZZZZZ)V

    .line 2392
    .line 2393
    .line 2394
    goto :goto_27

    .line 2395
    :cond_3c
    move-object/from16 v1, p0

    .line 2396
    .line 2397
    move/from16 v24, v23

    .line 2398
    .line 2399
    if-eqz v5, :cond_3d

    .line 2400
    .line 2401
    const/16 v25, 0x0

    .line 2402
    .line 2403
    const/16 v26, 0x0

    .line 2404
    .line 2405
    iget-object v0, v1, Lׅ/ir;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 2406
    .line 2407
    const-string v22, "db migration"

    .line 2408
    .line 2409
    move/from16 v23, v24

    .line 2410
    .line 2411
    const/16 v24, 0x0

    .line 2412
    .line 2413
    move-object/from16 v21, v0

    .line 2414
    .line 2415
    invoke-static/range {v21 .. v26}, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 2416
    .line 2417
    .line 2418
    :cond_3d
    :goto_27
    return-void

    .line 2419
    :cond_3e
    move-object/from16 v1, p0

    .line 2420
    .line 2421
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2422
    .line 2423
    const-string v2, "db"

    .line 2424
    .line 2425
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2426
    .line 2427
    .line 2428
    throw v0
.end method

.method public final В()Landroid/database/sqlite/SQLiteDatabase;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method
