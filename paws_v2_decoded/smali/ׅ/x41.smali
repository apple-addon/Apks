.class public final Lׅ/x41;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public В:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic constructor <init>(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/x41;->В:Z

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public B(Landroid/content/Context;Lׅ/gk1;Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;Ljava/io/File;Lׅ/g7;)Z
    .locals 9

    .line 1
    const-string v7, "PlaylistSavingHelper"

    .line 2
    .line 3
    const-string v0, "invalid playlist ext="

    .line 4
    .line 5
    if-nez p7, :cond_1

    .line 6
    .line 7
    if-eqz p8, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 13
    .line 14
    .line 15
    throw p1

    .line 16
    :cond_1
    :goto_0
    invoke-static {p6}, Lׅ/vp0;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v8, 0x0

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_2
    :try_start_0
    const-string v2, "SELECT COALESCE(COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name), folder_path||file_name, file_name) AS _path, COALESCE(folder_files.title_tag, folder_files.name, file_name) AS _title, folder_files.duration, folder_files.rating, folder_files.file_type, folder_files.name_without_number FROM playlist_entries LEFT JOIN folder_files ON folder_files._id=folder_file_id LEFT JOIN folders ON folders._id=folder_files.folder_id WHERE playlist_id=? ORDER BY sort"

    .line 36
    .line 37
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p4

    .line 41
    filled-new-array {p4}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    invoke-virtual {p3, v2, p4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_7

    .line 50
    .line 51
    invoke-static {p6}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    sparse-switch p3, :sswitch_data_0

    .line 60
    .line 61
    .line 62
    :goto_1
    move-object/from16 v2, p7

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :sswitch_0
    const-string p3, "m3u8"

    .line 66
    .line 67
    invoke-virtual {v1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    if-nez p3, :cond_3

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 v6, 0x1

    .line 75
    move-object v0, p1

    .line 76
    move-object v1, p2

    .line 77
    move-object/from16 v2, p7

    .line 78
    .line 79
    move-object/from16 v3, p8

    .line 80
    .line 81
    invoke-static/range {v0 .. v6}, Lׅ/ya0;->B(Landroid/content/Context;Lׅ/gk1;Ljava/io/File;Lׅ/g7;Landroid/database/Cursor;Ljava/lang/String;Z)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    goto :goto_3

    .line 86
    :catch_0
    move-exception v0

    .line 87
    move-object p1, v0

    .line 88
    goto :goto_5

    .line 89
    :sswitch_1
    move-object/from16 v2, p7

    .line 90
    .line 91
    move-object/from16 v3, p8

    .line 92
    .line 93
    const-string p1, "wpl"

    .line 94
    .line 95
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_4

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    invoke-static {v2, v3, v4, v5}, Lׅ/ya0;->A(Ljava/io/File;Lׅ/g7;Landroid/database/Cursor;Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    goto :goto_3

    .line 107
    :sswitch_2
    move-object/from16 v2, p7

    .line 108
    .line 109
    move-object/from16 v3, p8

    .line 110
    .line 111
    const-string p1, "pls"

    .line 112
    .line 113
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_5

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    invoke-static {v2, v3, v4, v5}, Lׅ/ya0;->А(Ljava/io/File;Lׅ/g7;Landroid/database/Cursor;Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    goto :goto_3

    .line 125
    :sswitch_3
    move-object/from16 v2, p7

    .line 126
    .line 127
    move-object/from16 v3, p8

    .line 128
    .line 129
    const-string p3, "m3u"

    .line 130
    .line 131
    invoke-virtual {v1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p3

    .line 135
    if-nez p3, :cond_6

    .line 136
    .line 137
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string p2, " for="

    .line 146
    .line 147
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-static {v7, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    const/4 p1, 0x0

    .line 161
    goto :goto_3

    .line 162
    :cond_6
    iget-boolean v6, p0, Lׅ/x41;->В:Z

    .line 163
    .line 164
    move-object v0, p1

    .line 165
    move-object v1, p2

    .line 166
    invoke-static/range {v0 .. v6}, Lׅ/ya0;->B(Landroid/content/Context;Lׅ/gk1;Ljava/io/File;Lׅ/g7;Landroid/database/Cursor;Ljava/lang/String;Z)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    :goto_3
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 171
    .line 172
    .line 173
    return p1

    .line 174
    :cond_7
    :goto_4
    return v8

    .line 175
    :goto_5
    const-string p2, ""

    .line 176
    .line 177
    invoke-static {v7, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 178
    .line 179
    .line 180
    return v8

    .line 181
    :sswitch_data_0
    .sparse-switch
        0x19fcf -> :sswitch_3
        0x1b1f7 -> :sswitch_2
        0x1ccb3 -> :sswitch_1
        0x325a49 -> :sswitch_0
    .end sparse-switch
.end method

.method public В(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;J)V
    .locals 22

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v4, p2

    .line 4
    .line 5
    const-string v10, "FAILED to rename pathToWrite="

    .line 6
    .line 7
    const-string v0, "savePlaylist FAIL path="

    .line 8
    .line 9
    invoke-static/range {p3 .. p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    filled-new-array {v1}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v3, "SELECT playlists.playlist_path, mtime FROM playlists WHERE _id=?"

    .line 18
    .line 19
    invoke-virtual {v4, v3, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v11, 0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v5, v12

    .line 43
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 44
    .line 45
    .line 46
    move-object v7, v5

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v7, v12

    .line 49
    :goto_1
    if-eqz v7, :cond_15

    .line 50
    .line 51
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    goto/16 :goto_12

    .line 58
    .line 59
    :cond_2
    invoke-static {v7}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    const-string v13, "PlaylistSavingHelper"

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    const-string v0, "bad path="

    .line 68
    .line 69
    invoke-virtual {v0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v13, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    invoke-static {v7}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    const-wide/16 v14, 0x3e8

    .line 82
    .line 83
    const/4 v5, 0x2

    .line 84
    const/4 v6, 0x3

    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    new-instance v1, Lׅ/gk1;

    .line 88
    .line 89
    invoke-direct {v1}, Lׅ/gk1;-><init>()V

    .line 90
    .line 91
    .line 92
    :try_start_0
    invoke-virtual {v1, v2, v7}, Lׅ/gk1;->H(Landroid/content/Context;Ljava/lang/String;)J

    .line 93
    .line 94
    .line 95
    move-result-wide v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    invoke-virtual {v1}, Lׅ/gk1;->close()V

    .line 97
    .line 98
    .line 99
    div-long/2addr v8, v14

    .line 100
    move-wide/from16 v19, v8

    .line 101
    .line 102
    move-object v8, v12

    .line 103
    move-wide/from16 v17, v14

    .line 104
    .line 105
    const/4 v1, 0x2

    .line 106
    :goto_2
    move-object v15, v7

    .line 107
    move-object v14, v8

    .line 108
    goto :goto_4

    .line 109
    :catchall_0
    move-exception v0

    .line 110
    move-object v2, v0

    .line 111
    :try_start_1
    invoke-virtual {v1}, Lׅ/gk1;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :catchall_1
    move-exception v0

    .line 116
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    :goto_3
    throw v2

    .line 120
    :cond_4
    new-instance v1, Ljava/io/File;

    .line 121
    .line 122
    invoke-direct {v1, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/io/File;->canWrite()Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-nez v8, :cond_5

    .line 130
    .line 131
    invoke-virtual {v1, v11}, Ljava/io/File;->setWritable(Z)Z

    .line 132
    .line 133
    .line 134
    :cond_5
    invoke-virtual {v1}, Ljava/io/File;->canWrite()Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-nez v8, :cond_6

    .line 139
    .line 140
    invoke-static {v2, v7}, Lׅ/fk1;->Н(Landroid/content/Context;Ljava/lang/String;)J

    .line 141
    .line 142
    .line 143
    move-result-wide v8

    .line 144
    div-long/2addr v8, v14

    .line 145
    move-wide/from16 v19, v8

    .line 146
    .line 147
    move-object v8, v12

    .line 148
    move-wide/from16 v17, v14

    .line 149
    .line 150
    const/4 v1, 0x3

    .line 151
    goto :goto_2

    .line 152
    :cond_6
    invoke-static {v7}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v8

    .line 156
    invoke-static {v7}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    const-string v3, "."

    .line 161
    .line 162
    move-wide/from16 v17, v14

    .line 163
    .line 164
    const-string v14, "-temp"

    .line 165
    .line 166
    invoke-static {v3, v8, v14}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    invoke-static {v9, v3}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    new-instance v8, Ljava/io/File;

    .line 175
    .line 176
    invoke-direct {v8, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/io/File;->lastModified()J

    .line 180
    .line 181
    .line 182
    move-result-wide v14

    .line 183
    div-long v14, v14, v17

    .line 184
    .line 185
    move-wide/from16 v19, v14

    .line 186
    .line 187
    move-object v14, v1

    .line 188
    move-object v15, v3

    .line 189
    const/4 v1, 0x1

    .line 190
    :goto_4
    :try_start_2
    new-instance v3, Lׅ/gk1;

    .line 191
    .line 192
    invoke-direct {v3}, Lׅ/gk1;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_c

    .line 193
    .line 194
    .line 195
    if-eq v1, v5, :cond_b

    .line 196
    .line 197
    if-ne v1, v6, :cond_7

    .line 198
    .line 199
    goto :goto_8

    .line 200
    :cond_7
    if-eqz v14, :cond_a

    .line 201
    .line 202
    if-eqz v8, :cond_a

    .line 203
    .line 204
    :try_start_3
    invoke-virtual {v8}, Ljava/io/File;->createNewFile()Z

    .line 205
    .line 206
    .line 207
    move-result v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 208
    if-nez v9, :cond_8

    .line 209
    .line 210
    :try_start_4
    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    .line 211
    .line 212
    .line 213
    move-result v16

    .line 214
    if-eqz v16, :cond_8

    .line 215
    .line 216
    invoke-virtual {v8}, Ljava/io/File;->canWrite()Z

    .line 217
    .line 218
    .line 219
    move-result v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 220
    goto :goto_5

    .line 221
    :catchall_2
    nop

    .line 222
    goto :goto_5

    .line 223
    :catchall_3
    nop

    .line 224
    const/4 v9, 0x0

    .line 225
    :cond_8
    :goto_5
    if-eqz v9, :cond_9

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_9
    move-object v8, v14

    .line 229
    :goto_6
    move/from16 v16, v9

    .line 230
    .line 231
    move-object v9, v12

    .line 232
    goto :goto_9

    .line 233
    :cond_a
    move-object v9, v12

    .line 234
    :goto_7
    const/16 v16, 0x0

    .line 235
    .line 236
    goto :goto_9

    .line 237
    :cond_b
    :goto_8
    :try_start_5
    new-instance v9, Lׅ/g7;

    .line 238
    .line 239
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    const/16 v6, 0x1c

    .line 244
    .line 245
    invoke-direct {v9, v5, v6, v15}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    .line 246
    .line 247
    .line 248
    goto :goto_7

    .line 249
    :goto_9
    if-nez v9, :cond_c

    .line 250
    .line 251
    if-nez v8, :cond_c

    .line 252
    .line 253
    :try_start_6
    invoke-virtual {v0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-instance v1, Ljava/lang/Exception;

    .line 258
    .line 259
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-static {v13, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 263
    .line 264
    .line 265
    :try_start_7
    invoke-static {v3, v12}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 266
    .line 267
    .line 268
    goto/16 :goto_12

    .line 269
    .line 270
    :catchall_4
    move-exception v0

    .line 271
    move-object v1, v0

    .line 272
    move/from16 v3, v16

    .line 273
    .line 274
    goto/16 :goto_10

    .line 275
    .line 276
    :catchall_5
    move-exception v0

    .line 277
    move-object v1, v0

    .line 278
    goto/16 :goto_f

    .line 279
    .line 280
    :cond_c
    move-wide/from16 v5, p3

    .line 281
    .line 282
    move/from16 v21, v1

    .line 283
    .line 284
    move-object/from16 v1, p0

    .line 285
    .line 286
    :try_start_8
    invoke-virtual/range {v1 .. v9}, Lׅ/x41;->B(Landroid/content/Context;Lׅ/gk1;Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;Ljava/io/File;Lׅ/g7;)Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_13

    .line 291
    .line 292
    if-eqz v16, :cond_e

    .line 293
    .line 294
    invoke-static {v7}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 298
    if-eqz v8, :cond_d

    .line 299
    .line 300
    if-eqz v14, :cond_d

    .line 301
    .line 302
    :try_start_9
    invoke-virtual {v8, v14}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    goto :goto_b

    .line 307
    :catchall_6
    move-exception v0

    .line 308
    goto :goto_a

    .line 309
    :cond_d
    invoke-virtual {v3, v2, v7}, Lׅ/gk1;->B(Landroid/content/Context;Ljava/lang/String;)I

    .line 310
    .line 311
    .line 312
    invoke-virtual {v3, v2, v15, v1}, Lׅ/gk1;->O(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 313
    .line 314
    .line 315
    move-result v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 316
    goto :goto_b

    .line 317
    :goto_a
    :try_start_a
    const-string v5, "PlaylistSavingHelper"

    .line 318
    .line 319
    const-string v6, "tempPath="

    .line 320
    .line 321
    const-string v9, " newName="

    .line 322
    .line 323
    const-string v11, " tempFile="

    .line 324
    .line 325
    invoke-static {v6, v15, v9, v1, v11}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    const-string v6, " file="

    .line 333
    .line 334
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-static {v5, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 345
    .line 346
    .line 347
    const/4 v0, 0x0

    .line 348
    :goto_b
    if-nez v0, :cond_e

    .line 349
    .line 350
    new-instance v0, Ljava/lang/StringBuilder;

    .line 351
    .line 352
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    const-string v1, " to path="

    .line 359
    .line 360
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    new-instance v1, Ljava/lang/Exception;

    .line 371
    .line 372
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-static {v13, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 376
    .line 377
    .line 378
    :try_start_b
    invoke-static {v3, v12}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 379
    .line 380
    .line 381
    if-eqz v16, :cond_15

    .line 382
    .line 383
    if-eqz v8, :cond_15

    .line 384
    .line 385
    :goto_c
    invoke-virtual {v8}, Ljava/io/File;->delete()Z

    .line 386
    .line 387
    .line 388
    goto/16 :goto_12

    .line 389
    .line 390
    :cond_e
    move/from16 v11, v21

    .line 391
    .line 392
    const/4 v1, 0x1

    .line 393
    if-ne v11, v1, :cond_f

    .line 394
    .line 395
    if-eqz v14, :cond_12

    .line 396
    .line 397
    :try_start_c
    invoke-virtual {v14}, Ljava/io/File;->lastModified()J

    .line 398
    .line 399
    .line 400
    move-result-wide v0

    .line 401
    div-long v19, v0, v17

    .line 402
    .line 403
    goto :goto_e

    .line 404
    :cond_f
    const/4 v1, 0x2

    .line 405
    if-ne v11, v1, :cond_10

    .line 406
    .line 407
    new-instance v1, Lׅ/gk1;

    .line 408
    .line 409
    invoke-direct {v1}, Lׅ/gk1;-><init>()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 410
    .line 411
    .line 412
    :try_start_d
    invoke-virtual {v1, v2, v7}, Lׅ/gk1;->H(Landroid/content/Context;Ljava/lang/String;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v5
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 416
    :try_start_e
    invoke-virtual {v1}, Lׅ/gk1;->close()V

    .line 417
    .line 418
    .line 419
    div-long v19, v5, v17
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 420
    .line 421
    goto :goto_e

    .line 422
    :catchall_7
    move-exception v0

    .line 423
    move-object v2, v0

    .line 424
    :try_start_f
    invoke-virtual {v1}, Lׅ/gk1;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 425
    .line 426
    .line 427
    goto :goto_d

    .line 428
    :catchall_8
    move-exception v0

    .line 429
    :try_start_10
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 430
    .line 431
    .line 432
    :goto_d
    throw v2

    .line 433
    :cond_10
    const/4 v1, 0x3

    .line 434
    if-ne v11, v1, :cond_11

    .line 435
    .line 436
    invoke-static {v2, v7}, Lׅ/fk1;->Н(Landroid/content/Context;Ljava/lang/String;)J

    .line 437
    .line 438
    .line 439
    move-result-wide v0

    .line 440
    div-long v19, v0, v17

    .line 441
    .line 442
    goto :goto_e

    .line 443
    :cond_11
    if-eqz v14, :cond_12

    .line 444
    .line 445
    invoke-virtual {v14}, Ljava/io/File;->lastModified()J

    .line 446
    .line 447
    .line 448
    move-result-wide v0

    .line 449
    div-long v19, v0, v17

    .line 450
    .line 451
    :cond_12
    :goto_e
    const-string v0, "UPDATE playlists SET mtime=? WHERE _id=?"

    .line 452
    .line 453
    invoke-static/range {v19 .. v20}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    invoke-static/range {p3 .. p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    invoke-virtual {v4, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 466
    .line 467
    .line 468
    :try_start_11
    invoke-static {v3, v12}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 469
    .line 470
    .line 471
    if-eqz v16, :cond_15

    .line 472
    .line 473
    if-eqz v8, :cond_15

    .line 474
    .line 475
    goto :goto_c

    .line 476
    :cond_13
    invoke-static {v3, v12}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 477
    .line 478
    .line 479
    if-eqz v16, :cond_15

    .line 480
    .line 481
    if-eqz v8, :cond_15

    .line 482
    .line 483
    :try_start_12
    invoke-virtual {v8}, Ljava/io/File;->delete()Z
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 484
    .line 485
    .line 486
    goto :goto_12

    .line 487
    :catchall_9
    move-exception v0

    .line 488
    invoke-virtual {v8}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-static {v13, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 493
    .line 494
    .line 495
    goto :goto_12

    .line 496
    :catchall_a
    move-exception v0

    .line 497
    move-object v1, v0

    .line 498
    const/16 v16, 0x0

    .line 499
    .line 500
    :goto_f
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    .line 501
    :catchall_b
    move-exception v0

    .line 502
    :try_start_14
    invoke-static {v3, v1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 503
    .line 504
    .line 505
    throw v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    .line 506
    :catchall_c
    move-exception v0

    .line 507
    move-object v1, v0

    .line 508
    const/4 v3, 0x0

    .line 509
    :goto_10
    if-eqz v3, :cond_14

    .line 510
    .line 511
    if-eqz v8, :cond_14

    .line 512
    .line 513
    :try_start_15
    invoke-virtual {v8}, Ljava/io/File;->delete()Z
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_d

    .line 514
    .line 515
    .line 516
    goto :goto_11

    .line 517
    :catchall_d
    move-exception v0

    .line 518
    invoke-virtual {v8}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    invoke-static {v13, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 523
    .line 524
    .line 525
    :cond_14
    :goto_11
    throw v1

    .line 526
    :cond_15
    :goto_12
    return-void
.end method
