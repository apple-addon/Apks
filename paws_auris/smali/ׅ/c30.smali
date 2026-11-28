.class public final Lׅ/c30;
.super Lׅ/d30;
.source "_"


# direct methods
.method public static B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V
    .locals 1

    .line 1
    invoke-interface {p2, p3}, Landroid/database/Cursor;->isNull(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p2, p3}, Landroid/database/Cursor;->getLong(I)J

    .line 12
    .line 13
    .line 14
    move-result-wide p2

    .line 15
    invoke-virtual {p0, p1, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/y40;Lׅ/m50;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, v0}, Lׅ/y40;->К(Z)Ljava/util/LinkedHashMap;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-static {p0, p1, p2, p3}, Lׅ/c30;->Р(Landroid/database/sqlite/SQLiteDatabase;ILjava/util/HashMap;Lׅ/m50;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static X(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    const-string v0, "CREATE TABLE IF NOT EXISTS "

    .line 5
    .line 6
    const-string v1, "prefs"

    .line 7
    .line 8
    const-string v2, " ("

    .line 9
    .line 10
    const-string v3, "_id INTEGER PRIMARY KEY, "

    .line 11
    .line 12
    const-string v4, "file INTEGER,"

    .line 13
    .line 14
    const-string v5, "name TEXT, "

    .line 15
    .line 16
    const-string v6, "type TEXT,"

    .line 17
    .line 18
    const-string v7, "value TEXT)"

    .line 19
    .line 20
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public static x(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    const-string v0, "DROP TABLE IF EXISTS "

    .line 5
    .line 6
    filled-new-array {v0, p1}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public static y([B)[B
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    const-class v0, Lcom/auris/audioplayer/Sync;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    const-string v1, "eS"

    .line 10
    .line 11
    invoke-static {v1}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v1, p0}, Lcom/auris/audioplayer/Sync;->В(ILjava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    const/4 p0, -0x1

    .line 19
    invoke-static {p0}, Lcom/auris/audioplayer/Sync;->native_lock(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {v1}, Lcom/auris/audioplayer/Sync;->native_close(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    monitor-exit v0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return-object p0

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    monitor-exit v0

    .line 40
    throw p0
.end method

.method public static А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/zip/ZipOutputStream;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ljava/util/zip/ZipOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    new-instance v2, Ljava/io/FileInputStream;

    .line 12
    .line 13
    invoke-direct {v2, p0}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 14
    .line 15
    .line 16
    :try_start_1
    new-instance v3, Ljava/util/zip/ZipEntry;

    .line 17
    .line 18
    const-string v4, "/"

    .line 19
    .line 20
    const/4 v5, 0x6

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-static {v6, p0, v5, v4}, Lkotlin/text/StringsKt;->p(ILjava/lang/String;ILjava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    invoke-virtual {p0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-direct {v3, p0}, Ljava/util/zip/ZipEntry;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/util/zip/ZipOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, Ljava/io/BufferedInputStream;

    .line 39
    .line 40
    const/16 v3, 0x2000

    .line 41
    .line 42
    invoke-direct {p0, v2, v3}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 43
    .line 44
    .line 45
    :try_start_2
    new-array v4, v3, [B

    .line 46
    .line 47
    :goto_0
    invoke-virtual {p0, v4, v6, v3}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    const/4 v7, -0x1

    .line 52
    if-eq v5, v7, :cond_0

    .line 53
    .line 54
    invoke-virtual {v1, v4, v6, v5}, Ljava/util/zip/ZipOutputStream;->write([BII)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    :try_start_3
    invoke-virtual {p0}, Ljava/io/BufferedInputStream;->close()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/util/zip/ZipOutputStream;->closeEntry()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 64
    .line 65
    .line 66
    :try_start_4
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/util/zip/ZipOutputStream;->close()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0}, Lׅ/c30;->y([B)[B

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-eqz p0, :cond_1

    .line 81
    .line 82
    new-instance v0, Ljava/io/FileOutputStream;

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 89
    .line 90
    .line 91
    :try_start_5
    invoke-virtual {v0, p0}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :catchall_1
    move-exception p0

    .line 99
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 100
    :catchall_2
    move-exception p1

    .line 101
    invoke-static {v0, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_1
    return-void

    .line 106
    :catchall_3
    move-exception p0

    .line 107
    goto :goto_3

    .line 108
    :catchall_4
    move-exception p0

    .line 109
    goto :goto_2

    .line 110
    :goto_1
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 111
    :catchall_5
    move-exception v0

    .line 112
    :try_start_8
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 116
    :goto_2
    :try_start_9
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 117
    :catchall_6
    move-exception p1

    .line 118
    :try_start_a
    invoke-static {v2, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    throw p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 122
    :goto_3
    :try_start_b
    throw p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 123
    :catchall_7
    move-exception p1

    .line 124
    invoke-static {v1, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    throw p1
.end method

.method public static Н(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    const-string v0, "CREATE TABLE IF NOT EXISTS "

    .line 5
    .line 6
    const-string v1, "folders"

    .line 7
    .line 8
    const-string v2, " ("

    .line 9
    .line 10
    const-string v3, "_id INTEGER PRIMARY KEY, "

    .line 11
    .line 12
    const-string v4, "name TEXT NOT NULL,parent_name TEXT NOT NULL,keep_list_pos INTEGER NOT NULL,"

    .line 13
    .line 14
    const-string v5, "keep_track_pos INTEGER NOT NULL"

    .line 15
    .line 16
    const-string v6, ")"

    .line 17
    .line 18
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 33
    .line 34
    .line 35
    const-string v7, ") "

    .line 36
    .line 37
    const-string v8, "VALUES (?, ?, ?, ?)"

    .line 38
    .line 39
    const-string v1, "INSERT INTO folders "

    .line 40
    .line 41
    const-string v2, "("

    .line 42
    .line 43
    const-string v3, "name, "

    .line 44
    .line 45
    const-string v4, "parent_name, "

    .line 46
    .line 47
    const-string v5, "keep_list_pos, "

    .line 48
    .line 49
    const-string v6, "keep_track_pos "

    .line 50
    .line 51
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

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
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :try_start_1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    .line 65
    .line 66
    :try_start_2
    const-string v2, "SELECT "

    .line 67
    .line 68
    const-string v3, "folders.name, "

    .line 69
    .line 70
    const-string v4, "folders.parent_name, "

    .line 71
    .line 72
    const-string v5, "folders.keep_list_pos, "

    .line 73
    .line 74
    const-string v6, "folders.keep_track_pos "

    .line 75
    .line 76
    const-string v7, "FROM folders "

    .line 77
    .line 78
    const-string v8, " WHERE folders.keep_list_pos!=0 OR folders.keep_track_pos!=0"

    .line 79
    .line 80
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-virtual {p1, v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 90
    .line 91
    .line 92
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 93
    :cond_0
    :goto_0
    :try_start_3
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    const/4 v0, 0x0

    .line 100
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/4 v3, 0x1

    .line 105
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    if-eqz v0, :cond_0

    .line 110
    .line 111
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    if-eqz v4, :cond_0

    .line 119
    .line 120
    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_2

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    invoke-virtual {v1, v3, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const/4 v0, 0x2

    .line 131
    invoke-virtual {v1, v0, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 135
    .line 136
    .line 137
    move-result-wide v3

    .line 138
    const/4 v0, 0x3

    .line 139
    invoke-virtual {v1, v0, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 143
    .line 144
    .line 145
    move-result-wide v3

    .line 146
    const/4 v0, 0x4

    .line 147
    invoke-virtual {v1, v0, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 151
    .line 152
    .line 153
    move-result-wide v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    const-wide/16 v5, 0x0

    .line 155
    .line 156
    cmp-long v0, v3, v5

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :catchall_0
    move-exception v0

    .line 160
    move-object v2, v0

    .line 161
    goto :goto_1

    .line 162
    :cond_3
    :try_start_4
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 166
    .line 167
    .line 168
    :try_start_5
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 169
    .line 170
    .line 171
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :catchall_1
    move-exception v0

    .line 176
    move-object p0, v0

    .line 177
    goto :goto_3

    .line 178
    :catchall_2
    move-exception v0

    .line 179
    move-object p1, v0

    .line 180
    goto :goto_2

    .line 181
    :goto_1
    :try_start_6
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 182
    :catchall_3
    move-exception v0

    .line 183
    :try_start_7
    invoke-static {p1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 184
    .line 185
    .line 186
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 187
    :goto_2
    :try_start_8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 188
    .line 189
    .line 190
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 191
    :goto_3
    :try_start_9
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 192
    :catchall_4
    move-exception v0

    .line 193
    move-object p1, v0

    .line 194
    invoke-static {v1, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :catchall_5
    move-exception v0

    .line 199
    move-object p1, v0

    .line 200
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 201
    .line 202
    .line 203
    throw p1
.end method

.method public static Р(Landroid/database/sqlite/SQLiteDatabase;ILjava/util/HashMap;Lׅ/m50;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    const-string v0, "INSERT INTO "

    .line 5
    .line 6
    const-string v1, "prefs"

    .line 7
    .line 8
    const-string v2, "(file, name, type, value)"

    .line 9
    .line 10
    const-string v3, "VALUES"

    .line 11
    .line 12
    const-string v4, "(?, ?, ?, ?)"

    .line 13
    .line 14
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_f

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    const-string v3, "__migrated"

    .line 47
    .line 48
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    if-eqz v2, :cond_0

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    if-eqz p3, :cond_3

    .line 65
    .line 66
    invoke-interface {p3, v2}, Lׅ/m50;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    if-nez v3, :cond_4

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    goto/16 :goto_4

    .line 75
    .line 76
    :cond_3
    move-object v3, v2

    .line 77
    :cond_4
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-nez v4, :cond_5

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_5
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 85
    .line 86
    .line 87
    int-to-long v5, p1

    .line 88
    const/4 v7, 0x1

    .line 89
    invoke-virtual {v0, v7, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 90
    .line 91
    .line 92
    const/4 v5, 0x2

    .line 93
    invoke-virtual {v0, v5, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 94
    .line 95
    .line 96
    instance-of v5, v4, Ljava/lang/String;

    .line 97
    .line 98
    const-wide/16 v6, 0x0

    .line 99
    .line 100
    const/4 v8, 0x3

    .line 101
    const/4 v9, 0x4

    .line 102
    if-eqz v5, :cond_6

    .line 103
    .line 104
    const-string v2, "s"

    .line 105
    .line 106
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v4, Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v0, v9, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_3

    .line 115
    .line 116
    :cond_6
    instance-of v5, v4, Ljava/lang/Long;

    .line 117
    .line 118
    if-eqz v5, :cond_7

    .line 119
    .line 120
    const-string v2, "l"

    .line 121
    .line 122
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 123
    .line 124
    .line 125
    check-cast v4, Ljava/lang/Number;

    .line 126
    .line 127
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    invoke-virtual {v0, v9, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 132
    .line 133
    .line 134
    goto/16 :goto_3

    .line 135
    .line 136
    :cond_7
    instance-of v5, v4, Ljava/lang/Integer;

    .line 137
    .line 138
    if-eqz v5, :cond_8

    .line 139
    .line 140
    const-string v2, "i"

    .line 141
    .line 142
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 143
    .line 144
    .line 145
    check-cast v4, Ljava/lang/Number;

    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    int-to-long v2, v2

    .line 152
    invoke-virtual {v0, v9, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_3

    .line 156
    .line 157
    :cond_8
    instance-of v5, v4, Ljava/lang/Boolean;

    .line 158
    .line 159
    if-eqz v5, :cond_a

    .line 160
    .line 161
    const-string v2, "b"

    .line 162
    .line 163
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 164
    .line 165
    .line 166
    check-cast v4, Ljava/lang/Boolean;

    .line 167
    .line 168
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_9

    .line 173
    .line 174
    const-wide/16 v2, 0x1

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_9
    move-wide v2, v6

    .line 178
    :goto_1
    invoke-virtual {v0, v9, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 179
    .line 180
    .line 181
    goto/16 :goto_3

    .line 182
    .line 183
    :cond_a
    instance-of v5, v4, Ljava/lang/Float;

    .line 184
    .line 185
    if-eqz v5, :cond_b

    .line 186
    .line 187
    const-string v2, "f"

    .line 188
    .line 189
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 190
    .line 191
    .line 192
    check-cast v4, Ljava/lang/Number;

    .line 193
    .line 194
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    float-to-double v2, v2

    .line 199
    invoke-virtual {v0, v9, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindDouble(ID)V

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_b
    instance-of v5, v4, [I

    .line 204
    .line 205
    if-eqz v5, :cond_d

    .line 206
    .line 207
    const-string v2, "[i"

    .line 208
    .line 209
    invoke-virtual {v0, v8, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 210
    .line 211
    .line 212
    move-object v2, v4

    .line 213
    check-cast v2, [I

    .line 214
    .line 215
    array-length v2, v2

    .line 216
    mul-int/lit8 v2, v2, 0x4

    .line 217
    .line 218
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 223
    .line 224
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    check-cast v4, [I

    .line 229
    .line 230
    array-length v3, v4

    .line 231
    const/4 v5, 0x0

    .line 232
    :goto_2
    if-ge v5, v3, :cond_c

    .line 233
    .line 234
    aget v8, v4, v5

    .line 235
    .line 236
    invoke-virtual {v2, v8}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 237
    .line 238
    .line 239
    add-int/lit8 v5, v5, 0x1

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_c
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-virtual {v0, v9, v2}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V

    .line 247
    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_d
    instance-of v5, v4, Ljava/util/Map;

    .line 251
    .line 252
    if-nez v5, :cond_e

    .line 253
    .line 254
    const-string v5, "ExporterImpl"

    .line 255
    .line 256
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    new-instance v9, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 263
    .line 264
    .line 265
    const-string v10, "Unsupported value keyToSave="

    .line 266
    .line 267
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    const-string v3, " key="

    .line 274
    .line 275
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    const-string v2, " type="

    .line 282
    .line 283
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    const-string v2, " val="

    .line 290
    .line 291
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-static {v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 302
    .line 303
    .line 304
    :cond_e
    :goto_3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 305
    .line 306
    .line 307
    move-result-wide v2

    .line 308
    cmp-long v4, v2, v6

    .line 309
    .line 310
    goto/16 :goto_0

    .line 311
    .line 312
    :cond_f
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 319
    .line 320
    .line 321
    return-void

    .line 322
    :goto_4
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 323
    .line 324
    .line 325
    throw p1
.end method

.method public static Х(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v2, "CREATE TABLE IF NOT EXISTS "

    .line 7
    .line 8
    const-string v3, "playlists"

    .line 9
    .line 10
    const-string v4, " ("

    .line 11
    .line 12
    const-string v5, "_id INTEGER PRIMARY KEY, "

    .line 13
    .line 14
    const-string v6, "name TEXT NOT NULL,keep_list_pos INTEGER NOT NULL,"

    .line 15
    .line 16
    const-string v7, "keep_track_pos INTEGER NOT NULL"

    .line 17
    .line 18
    const-string v8, ")"

    .line 19
    .line 20
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v2, "CREATE TABLE IF NOT EXISTS "

    .line 32
    .line 33
    const-string v3, "tracks"

    .line 34
    .line 35
    const-string v4, " ("

    .line 36
    .line 37
    const-string v5, "_id INTEGER PRIMARY KEY, "

    .line 38
    .line 39
    const-string v6, "playlist_id INTEGER,"

    .line 40
    .line 41
    const-string v7, "path TEXT NOT NULL, "

    .line 42
    .line 43
    const-string v8, "readable_name TEXT, "

    .line 44
    .line 45
    const-string v9, "file_type INTEGER, "

    .line 46
    .line 47
    const-string v10, "cue_offset_ms INTEGER, "

    .line 48
    .line 49
    const-string v11, "rating INTEGER, "

    .line 50
    .line 51
    const-string v12, "played_at INTEGER, "

    .line 52
    .line 53
    const-string v13, "played_fully_at INTEGER, "

    .line 54
    .line 55
    const-string v14, "played_times INTEGER, "

    .line 56
    .line 57
    const-string v15, "last_pos INTEGER, "

    .line 58
    .line 59
    const-string v16, "export_type INTEGER NOT NULL, "

    .line 60
    .line 61
    const-string v17, "preset_id INTEGER, "

    .line 62
    .line 63
    const-string v18, "total_played_times INTEGER"

    .line 64
    .line 65
    const-string v19, ")"

    .line 66
    .line 67
    filled-new-array/range {v2 .. v19}, [Ljava/lang/String;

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

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 87
    .line 88
    .line 89
    throw v0
.end method

.method public static о(Lׅ/ac2;Ljava/io/File;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 2
    .line 3
    new-instance v1, Ljava/io/FileInputStream;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x2000

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    long-to-int v2, v1

    .line 18
    new-array v1, v2, [B

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/io/InputStream;->read([B)I

    .line 21
    .line 22
    .line 23
    invoke-static {v1}, Lׅ/c30;->y([B)[B

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object p0, p0, Lׅ/ac2;->B:Lcom/auris/audioplayer/jni/Zip;

    .line 34
    .line 35
    invoke-virtual {p0, p1, v1}, Lcom/auris/audioplayer/jni/Zip;->В(Ljava/lang/String;[B)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v2, "zipPath="

    .line 47
    .line 48
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/io/BufferedInputStream;->close()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :goto_1
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    :catchall_1
    move-exception p1

    .line 70
    invoke-static {v0, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    throw p1
.end method


# virtual methods
.method public final A(Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget v1, Lׅ/rs;->X:I

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v0, p1, v1, v2}, Landroid/content/Context;->openOrCreateDatabase(Ljava/lang/String;ILandroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/sqlite/SQLiteDatabase;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v1, "PRAGMA journal_mode=memory;"

    .line 29
    .line 30
    invoke-virtual {p1, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-class v1, Lcom/auris/app/base/BaseApplication;

    .line 42
    .line 43
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->setVersion(I)V

    .line 54
    .line 55
    .line 56
    return-object p1
.end method

.method public final H(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Z)V
    .locals 11

    .line 1
    invoke-static {p1}, Lׅ/c30;->Х(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "INSERT INTO playlists (name, keep_list_pos, keep_track_pos) VALUES (?, ?, ?)"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    const-string v1, "SELECT playlists._id, playlists.playlist, playlists.keep_list_pos, playlists.keep_track_pos FROM playlists ORDER BY _id"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p2, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 17
    .line 18
    .line 19
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 20
    :cond_0
    :goto_0
    :try_start_1
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_4

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    const/4 v4, 0x1

    .line 32
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-wide/16 v6, 0x0

    .line 37
    .line 38
    cmp-long v8, v2, v6

    .line 39
    .line 40
    if-eqz v8, :cond_0

    .line 41
    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-nez v6, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/4 v5, 0x2

    .line 55
    invoke-interface {v1, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 56
    .line 57
    .line 58
    move-result-wide v6

    .line 59
    invoke-virtual {v0, v5, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 60
    .line 61
    .line 62
    const/4 v5, 0x3

    .line 63
    invoke-interface {v1, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 64
    .line 65
    .line 66
    move-result-wide v6

    .line 67
    invoke-virtual {v0, v5, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    if-eqz p4, :cond_2

    .line 75
    .line 76
    const-string v7, "eq_preset_songs.preset_id"

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_0
    move-exception p2

    .line 80
    goto :goto_3

    .line 81
    :cond_2
    const-string v7, "NULL"

    .line 82
    .line 83
    :goto_1
    if-eqz p4, :cond_3

    .line 84
    .line 85
    const-string v8, "LEFT JOIN eq_preset_songs ON eq_preset_songs.file_id=folder_files._id "

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    const-string v8, ""

    .line 89
    .line 90
    :goto_2
    new-instance v9, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v10, "SELECT COALESCE(COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name), COALESCE(\'\', folder_path)||file_name), COALESCE(title_tag, file_name), file_type, COALESCE(folder_files.offset_ms, playlist_entries.cue_offset_ms), rating, playlist_entries.played_at, folder_files.played_fully_at, folder_files.played_times, last_pos, "

    .line 96
    .line 97
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v7, ", "

    .line 104
    .line 105
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v9, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v5, ", folder_files.total_played_times FROM playlist_entries LEFT JOIN folder_files ON folder_file_id=folder_files._id LEFT JOIN folders ON folders._id=folder_id "

    .line 112
    .line 113
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v5, "WHERE playlist_id=? ORDER BY sort "

    .line 120
    .line 121
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    filled-new-array {v2}, [Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {p2, v5, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 137
    .line 138
    .line 139
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    :try_start_2
    invoke-virtual {p0, p1, p3, v2, v4}, Lׅ/c30;->O(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Landroid/database/Cursor;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 141
    .line 142
    .line 143
    :try_start_3
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :catchall_1
    move-exception p2

    .line 148
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 149
    :catchall_2
    move-exception p3

    .line 150
    :try_start_5
    invoke-static {v2, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    throw p3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 154
    :cond_4
    :try_start_6
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :catchall_3
    move-exception p2

    .line 168
    goto :goto_4

    .line 169
    :goto_3
    :try_start_7
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 170
    :catchall_4
    move-exception p3

    .line 171
    :try_start_8
    invoke-static {v1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    throw p3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 175
    :goto_4
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 179
    .line 180
    .line 181
    throw p2
.end method

.method public final K(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Z)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v13, "sort INTEGER DEFAULT 0"

    .line 6
    .line 7
    const-string v14, ")"

    .line 8
    .line 9
    const-string v3, "CREATE TABLE IF NOT EXISTS "

    .line 10
    .line 11
    const-string v4, "eq_presets"

    .line 12
    .line 13
    const-string v5, " ("

    .line 14
    .line 15
    const-string v6, "_id INTEGER PRIMARY KEY,"

    .line 16
    .line 17
    const-string v7, "preset INTEGER,"

    .line 18
    .line 19
    const-string v8, "_data TEXT NOT NULL,"

    .line 20
    .line 21
    const-string v9, "name TEXT,"

    .line 22
    .line 23
    const-string v10, "bind_flags INTEGER DEFAULT 0,"

    .line 24
    .line 25
    const-string v11, "data_blob BLOB,"

    .line 26
    .line 27
    const-string v12, "parametric INTEGER DEFAULT 0,"

    .line 28
    .line 29
    filled-new-array/range {v3 .. v14}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v3, "eq_presets"

    .line 38
    .line 39
    invoke-static {v2, v3, v0}, Lׅ/c30;->x(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    if-nez p3, :cond_0

    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    const-string v11, "device_address TEXT NOT NULL"

    .line 46
    .line 47
    const-string v12, ")"

    .line 48
    .line 49
    const-string v4, "CREATE TABLE IF NOT EXISTS "

    .line 50
    .line 51
    const-string v5, "eq_preset_devices"

    .line 52
    .line 53
    const-string v6, " ("

    .line 54
    .line 55
    const-string v7, "_id INTEGER PRIMARY KEY,"

    .line 56
    .line 57
    const-string v8, "preset_id INTEGER,"

    .line 58
    .line 59
    const-string v9, "device INTEGER,"

    .line 60
    .line 61
    const-string v10, "device_name TEXT NOT NULL,"

    .line 62
    .line 63
    filled-new-array/range {v4 .. v12}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v4, "eq_preset_devices"

    .line 72
    .line 73
    invoke-static {v2, v4, v0}, Lׅ/c30;->x(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string v0, "(_id, preset, _data, name, bind_flags, data_blob, parametric, sort)"

    .line 77
    .line 78
    const-string v5, "(?, ?, ?, ?, ?, ?, ?, ?)"

    .line 79
    .line 80
    const-string v6, "INSERT INTO "

    .line 81
    .line 82
    const-string v7, "VALUES"

    .line 83
    .line 84
    filled-new-array {v6, v3, v0, v7, v5}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 97
    .line 98
    .line 99
    :try_start_0
    iget-object v0, v1, Lׅ/d30;->B:Landroid/content/Context;

    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    iget-object v0, v1, Lׅ/d30;->А:Lׅ/mg1;

    .line 106
    .line 107
    invoke-virtual {v0}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v5, "exportableOnly"

    .line 120
    .line 121
    const-string v9, "1"

    .line 122
    .line 123
    invoke-virtual {v0, v5, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    const-string v10, "_id"

    .line 132
    .line 133
    const-string v11, "preset"

    .line 134
    .line 135
    const-string v12, "_data"

    .line 136
    .line 137
    const-string v13, "name"

    .line 138
    .line 139
    const-string v14, "bind_to_speaker"

    .line 140
    .line 141
    const-string v15, "bind_to_wired"

    .line 142
    .line 143
    const-string v16, "bind_to_bt"

    .line 144
    .line 145
    const-string v17, "bind_to_usb"

    .line 146
    .line 147
    const-string v18, "bind_to_other"

    .line 148
    .line 149
    const-string v19, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 150
    .line 151
    const-string v20, "parametric"

    .line 152
    .line 153
    const-string v21, "sort"

    .line 154
    .line 155
    filled-new-array/range {v10 .. v21}, [Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    const-string v13, "_id"

    .line 160
    .line 161
    const/4 v11, 0x0

    .line 162
    const/4 v12, 0x0

    .line 163
    invoke-virtual/range {v8 .. v13}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    const/4 v5, 0x5

    .line 168
    const/4 v8, 0x3

    .line 169
    const/4 v9, 0x4

    .line 170
    const/4 v10, 0x2

    .line 171
    const/4 v11, 0x1

    .line 172
    const/4 v12, 0x0

    .line 173
    const/4 v13, 0x0

    .line 174
    if-eqz v0, :cond_c

    .line 175
    .line 176
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 177
    .line 178
    .line 179
    move-result v14

    .line 180
    if-eqz v14, :cond_b

    .line 181
    .line 182
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 183
    .line 184
    .line 185
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 186
    .line 187
    .line 188
    move-result-wide v14

    .line 189
    invoke-virtual {v3, v11, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v0, v11}, Landroid/database/Cursor;->isNull(I)Z

    .line 193
    .line 194
    .line 195
    move-result v14

    .line 196
    if-eqz v14, :cond_1

    .line 197
    .line 198
    invoke-virtual {v3, v10}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :catchall_0
    move-exception v0

    .line 203
    goto/16 :goto_d

    .line 204
    .line 205
    :cond_1
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    int-to-long v14, v14

    .line 210
    invoke-virtual {v3, v10, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 211
    .line 212
    .line 213
    :goto_1
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v14

    .line 217
    if-nez v14, :cond_2

    .line 218
    .line 219
    invoke-virtual {v3, v8}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 220
    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_2
    invoke-virtual {v3, v8, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 224
    .line 225
    .line 226
    :goto_2
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    if-nez v14, :cond_3

    .line 231
    .line 232
    invoke-virtual {v3, v9}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 233
    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_3
    invoke-virtual {v3, v9, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 237
    .line 238
    .line 239
    :goto_3
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 240
    .line 241
    .line 242
    move-result v14

    .line 243
    if-eqz v14, :cond_4

    .line 244
    .line 245
    const/4 v14, 0x1

    .line 246
    goto :goto_4

    .line 247
    :cond_4
    const/4 v14, 0x0

    .line 248
    :goto_4
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 249
    .line 250
    .line 251
    move-result v15

    .line 252
    if-eqz v15, :cond_5

    .line 253
    .line 254
    const/4 v15, 0x2

    .line 255
    goto :goto_5

    .line 256
    :cond_5
    const/4 v15, 0x0

    .line 257
    :goto_5
    or-int/2addr v14, v15

    .line 258
    const/4 v15, 0x6

    .line 259
    invoke-interface {v0, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 260
    .line 261
    .line 262
    move-result v16

    .line 263
    if-eqz v16, :cond_6

    .line 264
    .line 265
    const/16 v16, 0x4

    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_6
    const/16 v16, 0x0

    .line 269
    .line 270
    :goto_6
    or-int v14, v14, v16

    .line 271
    .line 272
    const/4 v9, 0x7

    .line 273
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 274
    .line 275
    .line 276
    move-result v16

    .line 277
    const/16 v8, 0x8

    .line 278
    .line 279
    if-eqz v16, :cond_7

    .line 280
    .line 281
    const/16 v16, 0x8

    .line 282
    .line 283
    goto :goto_7

    .line 284
    :cond_7
    const/16 v16, 0x0

    .line 285
    .line 286
    :goto_7
    or-int v14, v14, v16

    .line 287
    .line 288
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 289
    .line 290
    .line 291
    move-result v16

    .line 292
    if-eqz v16, :cond_8

    .line 293
    .line 294
    const/16 v16, 0x10

    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_8
    const/16 v16, 0x0

    .line 298
    .line 299
    :goto_8
    or-int v14, v14, v16

    .line 300
    .line 301
    int-to-long v10, v14

    .line 302
    invoke-virtual {v3, v5, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 303
    .line 304
    .line 305
    const/16 v10, 0x9

    .line 306
    .line 307
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 308
    .line 309
    .line 310
    move-result-object v10

    .line 311
    if-eqz v10, :cond_9

    .line 312
    .line 313
    invoke-virtual {v3, v15, v10}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V

    .line 314
    .line 315
    .line 316
    goto :goto_9

    .line 317
    :cond_9
    invoke-virtual {v3, v15}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 318
    .line 319
    .line 320
    :goto_9
    const/16 v10, 0xa

    .line 321
    .line 322
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 323
    .line 324
    .line 325
    move-result v10

    .line 326
    int-to-long v10, v10

    .line 327
    invoke-virtual {v3, v9, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 328
    .line 329
    .line 330
    const/16 v9, 0xb

    .line 331
    .line 332
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 333
    .line 334
    .line 335
    move-result v9

    .line 336
    int-to-long v9, v9

    .line 337
    invoke-virtual {v3, v8, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 341
    .line 342
    .line 343
    move-result-wide v8

    .line 344
    const-wide/16 v10, 0x0

    .line 345
    .line 346
    cmp-long v14, v8, v10

    .line 347
    .line 348
    if-ltz v14, :cond_a

    .line 349
    .line 350
    add-int/lit8 v13, v13, 0x1

    .line 351
    .line 352
    :cond_a
    const/4 v8, 0x3

    .line 353
    const/4 v9, 0x4

    .line 354
    const/4 v10, 0x2

    .line 355
    const/4 v11, 0x1

    .line 356
    goto/16 :goto_0

    .line 357
    .line 358
    :cond_b
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 359
    .line 360
    .line 361
    :cond_c
    const-string v0, "(_id, preset_id, device, device_name, device_address)"

    .line 362
    .line 363
    const-string v8, "(?, ?, ?, ?, ?)"

    .line 364
    .line 365
    filled-new-array {v6, v4, v0, v7, v8}, [Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-static {v0}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 374
    .line 375
    .line 376
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 377
    :try_start_1
    const-string v0, "SELECT _id, preset_id, device, device_name, device_address FROM eq_preset_devices"

    .line 378
    .line 379
    const/4 v6, 0x0

    .line 380
    move-object/from16 v7, p2

    .line 381
    .line 382
    invoke-virtual {v7, v0, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 383
    .line 384
    .line 385
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 386
    :goto_a
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    if-eqz v0, :cond_d

    .line 391
    .line 392
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 393
    .line 394
    .line 395
    move-result-wide v8

    .line 396
    const/4 v0, 0x1

    .line 397
    invoke-virtual {v4, v0, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 398
    .line 399
    .line 400
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 401
    .line 402
    .line 403
    move-result-wide v8

    .line 404
    const/4 v10, 0x2

    .line 405
    invoke-virtual {v4, v10, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 406
    .line 407
    .line 408
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 409
    .line 410
    .line 411
    move-result-wide v8

    .line 412
    const/4 v11, 0x3

    .line 413
    invoke-virtual {v4, v11, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 414
    .line 415
    .line 416
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v8

    .line 420
    const/4 v9, 0x4

    .line 421
    invoke-virtual {v4, v9, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 422
    .line 423
    .line 424
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v8

    .line 428
    invoke-virtual {v4, v5, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 432
    .line 433
    .line 434
    goto :goto_a

    .line 435
    :catchall_1
    move-exception v0

    .line 436
    move-object v5, v0

    .line 437
    goto :goto_b

    .line 438
    :cond_d
    :try_start_3
    invoke-interface {v7}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 439
    .line 440
    .line 441
    :try_start_4
    invoke-static {v4, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 445
    .line 446
    .line 447
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 451
    .line 452
    .line 453
    new-instance v0, Ljava/lang/StringBuilder;

    .line 454
    .line 455
    const-string v2, "Exported Eq presets="

    .line 456
    .line 457
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    const-string v2, "ExporterImpl"

    .line 468
    .line 469
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 470
    .line 471
    .line 472
    return-void

    .line 473
    :catchall_2
    move-exception v0

    .line 474
    move-object v5, v0

    .line 475
    goto :goto_c

    .line 476
    :goto_b
    :try_start_5
    throw v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 477
    :catchall_3
    move-exception v0

    .line 478
    :try_start_6
    invoke-static {v7, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 479
    .line 480
    .line 481
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 482
    :goto_c
    :try_start_7
    throw v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 483
    :catchall_4
    move-exception v0

    .line 484
    :try_start_8
    invoke-static {v4, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 485
    .line 486
    .line 487
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 488
    :goto_d
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 492
    .line 493
    .line 494
    throw v0
.end method

.method public final O(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Landroid/database/Cursor;I)V
    .locals 6

    .line 1
    const-string v0, "INSERT INTO tracks (path, readable_name, file_type, cue_offset_ms, rating,played_at, played_fully_at, played_times, last_pos, preset_id, playlist_id, export_type, total_played_times ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    :goto_0
    :try_start_0
    invoke-interface {p3}, Landroid/database/Cursor;->moveToNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_8

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-interface {p3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    invoke-interface {p3, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/16 v3, 0x17

    .line 33
    .line 34
    if-ne v2, v3, :cond_4

    .line 35
    .line 36
    invoke-static {v0}, Lׅ/u31;->a(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    invoke-static {v0}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    if-eqz p2, :cond_4

    .line 49
    .line 50
    iget-object v2, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 51
    .line 52
    sget-object v3, Lׅ/zk;->B:Ljava/nio/charset/Charset;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 53
    .line 54
    :try_start_1
    new-instance v4, Ljava/io/BufferedReader;

    .line 55
    .line 56
    new-instance v5, Lׅ/w42;

    .line 57
    .line 58
    invoke-virtual {p2, v2, v0}, Lׅ/sl1;->р(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {v5, v0, v3}, Lׅ/w42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 63
    .line 64
    .line 65
    const/high16 v0, 0x10000

    .line 66
    .line 67
    invoke-direct {v4, v5, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 68
    .line 69
    .line 70
    :try_start_2
    invoke-static {v4}, Lkotlin/io/CloseableKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    :try_start_3
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :catch_0
    move-exception v0

    .line 79
    goto :goto_1

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 82
    :catchall_1
    move-exception v2

    .line 83
    :try_start_5
    invoke-static {v4, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    throw v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 87
    :goto_1
    :try_start_6
    const-string v2, "PlaylistHelper"

    .line 88
    .line 89
    const-string v3, ""

    .line 90
    .line 91
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 92
    .line 93
    .line 94
    const/4 v0, 0x0

    .line 95
    :goto_2
    if-eqz v0, :cond_3

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_2

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v3, "data:application/x-mpegurl;base64,"

    .line 107
    .line 108
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sget-object v3, Lׅ/zk;->B:Ljava/nio/charset/Charset;

    .line 112
    .line 113
    invoke-virtual {v0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :cond_3
    :goto_3
    if-eqz v0, :cond_0

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_4

    .line 135
    .line 136
    goto/16 :goto_0

    .line 137
    .line 138
    :catchall_2
    move-exception p2

    .line 139
    goto :goto_6

    .line 140
    :cond_4
    const/4 v2, 0x1

    .line 141
    invoke-virtual {p1, v2, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {p3, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 151
    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_5
    invoke-interface {p3, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_7

    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-nez v2, :cond_6

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_6
    invoke-virtual {p1, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 168
    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_7
    :goto_4
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 172
    .line 173
    .line 174
    :goto_5
    const/4 v0, 0x3

    .line 175
    invoke-static {p1, v0, p3, v1}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 176
    .line 177
    .line 178
    const/4 v1, 0x4

    .line 179
    invoke-static {p1, v1, p3, v0}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 180
    .line 181
    .line 182
    const/4 v0, 0x5

    .line 183
    invoke-static {p1, v0, p3, v1}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 184
    .line 185
    .line 186
    const/4 v1, 0x6

    .line 187
    invoke-static {p1, v1, p3, v0}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 188
    .line 189
    .line 190
    const/4 v0, 0x7

    .line 191
    invoke-static {p1, v0, p3, v1}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 192
    .line 193
    .line 194
    const/16 v1, 0x8

    .line 195
    .line 196
    invoke-static {p1, v1, p3, v0}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 197
    .line 198
    .line 199
    const/16 v0, 0x9

    .line 200
    .line 201
    invoke-static {p1, v0, p3, v1}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 202
    .line 203
    .line 204
    const/16 v1, 0xa

    .line 205
    .line 206
    invoke-static {p1, v1, p3, v0}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 207
    .line 208
    .line 209
    const/16 v0, 0xb

    .line 210
    .line 211
    invoke-static {p1, v0, p3, v1}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 212
    .line 213
    .line 214
    int-to-long v1, p4

    .line 215
    const/16 v3, 0xc

    .line 216
    .line 217
    invoke-virtual {p1, v3, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 218
    .line 219
    .line 220
    const/16 v1, 0xd

    .line 221
    .line 222
    invoke-static {p1, v1, p3, v0}, Lׅ/c30;->B(Landroid/database/sqlite/SQLiteStatement;ILandroid/database/Cursor;I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 226
    .line 227
    .line 228
    goto/16 :goto_0

    .line 229
    .line 230
    :cond_8
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :goto_6
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 235
    .line 236
    .line 237
    throw p2
.end method

.method public final p(Landroid/database/sqlite/SQLiteDatabase;Z)V
    .locals 9

    .line 1
    const-string v0, "reverb_presets"

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "DROP TABLE IF EXISTS "

    .line 7
    .line 8
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v2, "CREATE TABLE IF NOT EXISTS "

    .line 20
    .line 21
    const-string v3, "reverb_presets"

    .line 22
    .line 23
    const-string v4, " ("

    .line 24
    .line 25
    const-string v5, "_id INTEGER PRIMARY KEY,"

    .line 26
    .line 27
    const-string v6, "_data TEXT NOT NULL,"

    .line 28
    .line 29
    const-string v7, "name TEXT"

    .line 30
    .line 31
    const-string v8, ")"

    .line 32
    .line 33
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 48
    .line 49
    .line 50
    if-nez p2, :cond_0

    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    const-string p2, "VALUES"

    .line 54
    .line 55
    const-string v1, "(?, ?, ?)"

    .line 56
    .line 57
    const-string v2, "INSERT INTO "

    .line 58
    .line 59
    const-string v3, "(_id, _data, name)"

    .line 60
    .line 61
    filled-new-array {v2, v0, v3, p2, v1}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-static {p2}, Lׅ/l2;->z([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 74
    .line 75
    .line 76
    :try_start_1
    iget-object v0, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v0, p0, Lׅ/d30;->А:Lׅ/mg1;

    .line 83
    .line 84
    invoke-virtual {v0}, Lׅ/mg1;->getReverbPresets()Lׅ/gj1;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    const-string v0, "_id"

    .line 93
    .line 94
    const-string v3, "_data"

    .line 95
    .line 96
    const-string v4, "name"

    .line 97
    .line 98
    filled-new-array {v0, v3, v4}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const-string v6, "_id"

    .line 103
    .line 104
    const/4 v4, 0x0

    .line 105
    const/4 v5, 0x0

    .line 106
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/4 v1, 0x0

    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    :cond_1
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_4

    .line 119
    .line 120
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 121
    .line 122
    .line 123
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 124
    .line 125
    .line 126
    move-result-wide v3

    .line 127
    const/4 v5, 0x1

    .line 128
    invoke-virtual {p2, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    const/4 v4, 0x2

    .line 136
    if-nez v3, :cond_2

    .line 137
    .line 138
    invoke-virtual {p2, v4}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :catchall_0
    move-exception v0

    .line 143
    move-object p2, v0

    .line 144
    goto :goto_3

    .line 145
    :cond_2
    invoke-virtual {p2, v4, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_1
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    const/4 v4, 0x3

    .line 153
    if-nez v3, :cond_3

    .line 154
    .line 155
    invoke-virtual {p2, v4}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_3
    invoke-virtual {p2, v4, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 160
    .line 161
    .line 162
    :goto_2
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 163
    .line 164
    .line 165
    move-result-wide v3

    .line 166
    const-wide/16 v5, 0x0

    .line 167
    .line 168
    cmp-long v7, v3, v5

    .line 169
    .line 170
    if-ltz v7, :cond_1

    .line 171
    .line 172
    add-int/lit8 v2, v2, 0x1

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 176
    .line 177
    .line 178
    move v1, v2

    .line 179
    :cond_5
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 186
    .line 187
    .line 188
    new-instance p1, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    const-string p2, "Exported Reverb presets="

    .line 191
    .line 192
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const-string p2, "ExporterImpl"

    .line 203
    .line 204
    invoke-static {p2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :goto_3
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 209
    .line 210
    .line 211
    throw p2

    .line 212
    :catchall_1
    move-exception v0

    .line 213
    move-object p2, v0

    .line 214
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 215
    .line 216
    .line 217
    throw p2
.end method

.method public final К(Landroid/database/sqlite/SQLiteDatabase;Z)V
    .locals 6

    .line 1
    new-instance v0, Lׅ/vb1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/vb1;-><init>(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x4

    .line 15
    invoke-virtual {v0, v2, v1}, Lׅ/vb1;->О(ILjava/util/ArrayList;)V

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Lׅ/vb1;->p(ILjava/util/ArrayList;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-ge v0, p2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    check-cast v2, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v2, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->d:Ljava/lang/String;

    .line 46
    .line 47
    sget-object v3, Lׅ/pv1;->B:Lׅ/pv1;

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3}, Lׅ/x30;->getAll()Ljava/util/Map;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    new-instance v4, Lׅ/z20;

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-direct {v4, v2, v5}, Lׅ/z20;-><init>(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    check-cast v3, Ljava/util/HashMap;

    .line 64
    .line 65
    const/4 v2, 0x1

    .line 66
    invoke-static {p1, v2, v3, v4}, Lׅ/c30;->Р(Landroid/database/sqlite/SQLiteDatabase;ILjava/util/HashMap;Lׅ/m50;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    return-void
.end method

.method public final О(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Z)V
    .locals 4

    .line 1
    const-string v0, "SELECT folder_files.name, title_tag, file_type, NULL, rating, folder_files.played_at, folder_files.played_fully_at, folder_files.played_times, last_pos,"

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/c30;->Х(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "INSERT INTO tracks (path, readable_name, file_type, cue_offset_ms, rating,played_at, played_fully_at, played_times, last_pos, preset_id, playlist_id, export_type, total_played_times ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 13
    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    :try_start_0
    const-string v2, "eq_preset_songs.preset_id, "

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p2

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    const-string v2, "NULL, "

    .line 23
    .line 24
    :goto_0
    if-eqz p4, :cond_1

    .line 25
    .line 26
    const-string p4, "LEFT JOIN eq_preset_songs ON eq_preset_songs.file_id=folder_files._id "

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const-string p4, ""

    .line 30
    .line 31
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, "NULL, folder_files.total_played_times FROM folder_files "

    .line 40
    .line 41
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p4, "WHERE file_type=23"

    .line 48
    .line 49
    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p4

    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p2, p4, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 58
    .line 59
    .line 60
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    const/4 p4, 0x2

    .line 62
    :try_start_1
    invoke-virtual {p0, p1, p3, p2, p4}, Lׅ/c30;->O(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Landroid/database/Cursor;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    .line 64
    .line 65
    :try_start_2
    invoke-interface {p2}, Ljava/io/Closeable;->close()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :catchall_1
    move-exception p3

    .line 79
    :try_start_3
    throw p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 80
    :catchall_2
    move-exception p4

    .line 81
    :try_start_4
    invoke-static {p2, p3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    throw p4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 85
    :goto_2
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 89
    .line 90
    .line 91
    throw p2
.end method

.method public final р(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Z)V
    .locals 4

    .line 1
    const-string v0, "SELECT COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name), title_tag, file_type, folder_files.offset_ms, rating, folder_files.played_at, folder_files.played_fully_at, folder_files.played_times, last_pos,"

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/c30;->Х(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "INSERT INTO tracks (path, readable_name, file_type, cue_offset_ms, rating,played_at, played_fully_at, played_times, last_pos, preset_id, playlist_id, export_type, total_played_times ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 13
    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    :try_start_0
    const-string v2, "eq_preset_songs.preset_id, "

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p2

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    const-string v2, "NULL, "

    .line 23
    .line 24
    :goto_0
    if-eqz p4, :cond_1

    .line 25
    .line 26
    const-string p4, "LEFT JOIN eq_preset_songs ON eq_preset_songs.file_id=folder_files._id "

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const-string p4, ""

    .line 30
    .line 31
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, "NULL, folder_files.total_played_times FROM folder_files LEFT JOIN folders ON folders._id=folder_id "

    .line 40
    .line 41
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p4

    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p2, p4, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 53
    .line 54
    .line 55
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    const/4 p4, 0x3

    .line 57
    :try_start_1
    invoke-virtual {p0, p1, p3, p2, p4}, Lׅ/c30;->O(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Landroid/database/Cursor;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    .line 59
    .line 60
    :try_start_2
    invoke-interface {p2}, Ljava/io/Closeable;->close()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :catchall_1
    move-exception p3

    .line 74
    :try_start_3
    throw p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 75
    :catchall_2
    move-exception p4

    .line 76
    :try_start_4
    invoke-static {p2, p3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    throw p4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 80
    :goto_2
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 84
    .line 85
    .line 86
    throw p2
.end method

.method public final у(Lׅ/ac2;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/qq0;->о(Landroid/content/Context;)[Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v1}, Lׅ/qq0;->o(Landroid/content/Context;)[Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/ArraysKt;->О([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [Ljava/io/File;

    .line 18
    .line 19
    sget-object v1, Lׅ/qq0;->A:[Ljava/lang/String;

    .line 20
    .line 21
    new-instance v2, Lׅ/b30;

    .line 22
    .line 23
    invoke-direct {v2, p0, p1, v1}, Lׅ/b30;-><init>(Lׅ/c30;Lׅ/ac2;[Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    array-length p1, v0

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    if-ge v1, p1, :cond_0

    .line 29
    .line 30
    aget-object v3, v0, v1

    .line 31
    .line 32
    iget-boolean v4, p0, Lׅ/d30;->A:Z

    .line 33
    .line 34
    if-nez v4, :cond_0

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Lcom/auris/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const/4 p1, 0x0

    .line 49
    invoke-static {v2, p1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 54
    :catchall_1
    move-exception v0

    .line 55
    invoke-static {v2, p1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    throw v0
.end method

.method public final х(Ljava/io/File;Landroid/os/ParcelFileDescriptor;Lׅ/s;)V
    .locals 11

    .line 1
    new-instance v0, Lׅ/ac2;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lׅ/ac2;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-static {v0, p1}, Lׅ/c30;->о(Lׅ/ac2;Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto/16 :goto_9

    .line 14
    .line 15
    :cond_0
    :goto_0
    iget-boolean p1, p0, Lׅ/d30;->A:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-static {v0, p2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    :try_start_1
    invoke-virtual {p3}, Lׅ/s;->K()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x1

    .line 30
    const v3, 0x7f0801f0

    .line 31
    .line 32
    .line 33
    if-eqz p1, :cond_9

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 36
    .line 37
    const-string v4, "__RestProvider"

    .line 38
    .line 39
    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v4, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 44
    .line 45
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast p1, Lcom/auris/audioplayer/rest/RestProvider;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lׅ/sl1;

    .line 58
    .line 59
    invoke-direct {v4}, Lׅ/sl1;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    :try_start_2
    const-string v5, "lists-export"

    .line 63
    .line 64
    invoke-virtual {p0, v5}, Lׅ/c30;->A(Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->getPath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 72
    :try_start_3
    iget-object v7, p3, Lׅ/s;->H:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v7, Lׅ/w20;

    .line 75
    .line 76
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_2

    .line 81
    .line 82
    iget-object v7, p0, Lׅ/d30;->В:Lׅ/f30;

    .line 83
    .line 84
    iget-object v8, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 85
    .line 86
    const v9, 0x7f0809cd

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    invoke-virtual {v7, v8}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object v7, p3, Lׅ/s;->А:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v7, Lׅ/w20;

    .line 99
    .line 100
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    invoke-virtual {p0, v5, p1, v4, v7}, Lׅ/c30;->р(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :catchall_1
    move-exception p1

    .line 109
    goto/16 :goto_6

    .line 110
    .line 111
    :cond_2
    :goto_1
    iget-object v7, p3, Lׅ/s;->Н:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v7, Lׅ/w20;

    .line 114
    .line 115
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-eqz v7, :cond_3

    .line 120
    .line 121
    iget-object v7, p0, Lׅ/d30;->В:Lׅ/f30;

    .line 122
    .line 123
    iget-object v8, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 124
    .line 125
    const v9, 0x7f080927

    .line 126
    .line 127
    .line 128
    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    new-array v10, v2, [Ljava/lang/Object;

    .line 133
    .line 134
    aput-object v9, v10, v1

    .line 135
    .line 136
    invoke-virtual {v8, v3, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v7, v8}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iget-object v7, p3, Lׅ/s;->А:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v7, Lׅ/w20;

    .line 146
    .line 147
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    invoke-virtual {p0, v5, p1, v4, v7}, Lׅ/c30;->О(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Z)V

    .line 152
    .line 153
    .line 154
    :cond_3
    iget-object v7, p3, Lׅ/s;->K:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v7, Lׅ/w20;

    .line 157
    .line 158
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    if-eqz v7, :cond_4

    .line 163
    .line 164
    iget-object v7, p0, Lׅ/d30;->В:Lׅ/f30;

    .line 165
    .line 166
    iget-object v8, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 167
    .line 168
    const v9, 0x7f08049d

    .line 169
    .line 170
    .line 171
    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    new-array v10, v2, [Ljava/lang/Object;

    .line 176
    .line 177
    aput-object v9, v10, v1

    .line 178
    .line 179
    invoke-virtual {v8, v3, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    invoke-virtual {v7, v8}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    iget-object v7, p3, Lׅ/s;->А:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v7, Lׅ/w20;

    .line 189
    .line 190
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    invoke-virtual {p0, v5, p1, v4, v7}, Lׅ/c30;->H(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Z)V

    .line 195
    .line 196
    .line 197
    :cond_4
    iget-object v7, p3, Lׅ/s;->B:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v7, Lׅ/w20;

    .line 200
    .line 201
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 202
    .line 203
    .line 204
    move-result v7

    .line 205
    if-eqz v7, :cond_5

    .line 206
    .line 207
    iget-object v7, p0, Lׅ/d30;->В:Lׅ/f30;

    .line 208
    .line 209
    iget-object v8, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 210
    .line 211
    iget-object v9, p3, Lׅ/s;->B:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast v9, Lׅ/w20;

    .line 214
    .line 215
    iget v9, v9, Lׅ/w20;->B:I

    .line 216
    .line 217
    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v9

    .line 221
    new-array v10, v2, [Ljava/lang/Object;

    .line 222
    .line 223
    aput-object v9, v10, v1

    .line 224
    .line 225
    invoke-virtual {v8, v3, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    invoke-virtual {v7, v8}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-static {v5}, Lׅ/c30;->Х(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 236
    .line 237
    .line 238
    :try_start_4
    const-string v7, "SELECT folders.short_name||\'/\'||folder_files.name, title_tag, file_type, folder_files.offset_ms, 0, 0, 0, 0, bookmarks.offset_ms,NULL, NULL, 0 FROM bookmarks INNER JOIN folder_files ON folder_files._id=bookmarks.folder_file_id INNER JOIN folders ON folders._id=folder_id ORDER BY bookmarks.sort"

    .line 239
    .line 240
    invoke-virtual {p1, v7, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 241
    .line 242
    .line 243
    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 244
    const/4 v8, 0x4

    .line 245
    :try_start_5
    invoke-virtual {p0, v5, p2, v7, v8}, Lׅ/c30;->O(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sl1;Landroid/database/Cursor;I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 246
    .line 247
    .line 248
    :try_start_6
    invoke-interface {v7}, Ljava/io/Closeable;->close()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 252
    .line 253
    .line 254
    :try_start_7
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :catchall_2
    move-exception p1

    .line 259
    goto :goto_2

    .line 260
    :catchall_3
    move-exception p1

    .line 261
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 262
    :catchall_4
    move-exception p2

    .line 263
    :try_start_9
    invoke-static {v7, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 264
    .line 265
    .line 266
    throw p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 267
    :goto_2
    :try_start_a
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 268
    .line 269
    .line 270
    throw p1

    .line 271
    :cond_5
    :goto_3
    iget-object v7, p3, Lׅ/s;->Р:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast v7, Lׅ/w20;

    .line 274
    .line 275
    invoke-virtual {v7}, Lׅ/w20;->В()Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-eqz v7, :cond_6

    .line 280
    .line 281
    iget-object v7, p0, Lׅ/d30;->В:Lׅ/f30;

    .line 282
    .line 283
    iget-object v8, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 284
    .line 285
    const v9, 0x7f080301

    .line 286
    .line 287
    .line 288
    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    new-array v10, v2, [Ljava/lang/Object;

    .line 293
    .line 294
    aput-object v9, v10, v1

    .line 295
    .line 296
    invoke-virtual {v8, v3, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v8

    .line 300
    invoke-virtual {v7, v8}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-static {v5, p1}, Lׅ/c30;->Н(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 304
    .line 305
    .line 306
    :cond_6
    :try_start_b
    const-string p1, "VACUUM"

    .line 307
    .line 308
    invoke-virtual {v5, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_b
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 309
    .line 310
    .line 311
    goto :goto_4

    .line 312
    :catch_0
    move-exception p1

    .line 313
    :try_start_c
    const-string v7, "ExporterImpl"

    .line 314
    .line 315
    const-string v8, ""

    .line 316
    .line 317
    invoke-static {v7, v8, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 318
    .line 319
    .line 320
    :goto_4
    :try_start_d
    invoke-interface {v5}, Ljava/io/Closeable;->close()V

    .line 321
    .line 322
    .line 323
    iget-boolean p1, p0, Lׅ/d30;->A:Z
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 324
    .line 325
    if-eqz p1, :cond_7

    .line 326
    .line 327
    :try_start_e
    invoke-static {v4, p2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 328
    .line 329
    .line 330
    invoke-static {v0, p2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 331
    .line 332
    .line 333
    return-void

    .line 334
    :cond_7
    if-eqz v6, :cond_8

    .line 335
    .line 336
    :try_start_f
    invoke-static {v6}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    const/4 v5, 0x5

    .line 341
    invoke-virtual {v0, v5, p1, v6}, Lׅ/ac2;->В(ILjava/lang/String;Ljava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 342
    .line 343
    .line 344
    goto :goto_5

    .line 345
    :catchall_5
    move-exception p1

    .line 346
    goto :goto_7

    .line 347
    :cond_8
    :goto_5
    :try_start_10
    invoke-static {v4, p2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 348
    .line 349
    .line 350
    goto :goto_8

    .line 351
    :goto_6
    :try_start_11
    throw p1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 352
    :catchall_6
    move-exception p2

    .line 353
    :try_start_12
    invoke-static {v5, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    throw p2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_5

    .line 357
    :goto_7
    :try_start_13
    throw p1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    .line 358
    :catchall_7
    move-exception p2

    .line 359
    :try_start_14
    invoke-static {v4, p1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 360
    .line 361
    .line 362
    throw p2

    .line 363
    :cond_9
    move-object v6, p2

    .line 364
    :goto_8
    iget-boolean p1, p0, Lׅ/d30;->A:Z
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    .line 365
    .line 366
    if-eqz p1, :cond_a

    .line 367
    .line 368
    invoke-static {v0, p2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 369
    .line 370
    .line 371
    return-void

    .line 372
    :cond_a
    :try_start_15
    iget-object p1, p3, Lׅ/s;->К:Ljava/lang/Object;

    .line 373
    .line 374
    check-cast p1, Lׅ/w20;

    .line 375
    .line 376
    iget-boolean p1, p1, Lׅ/w20;->A:Z

    .line 377
    .line 378
    if-eqz p1, :cond_b

    .line 379
    .line 380
    iget-object p1, p0, Lׅ/d30;->В:Lׅ/f30;

    .line 381
    .line 382
    iget-object p3, p0, Lׅ/d30;->B:Landroid/content/Context;

    .line 383
    .line 384
    const v4, 0x7f08000c

    .line 385
    .line 386
    .line 387
    invoke-virtual {p3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    new-array v2, v2, [Ljava/lang/Object;

    .line 392
    .line 393
    aput-object v4, v2, v1

    .line 394
    .line 395
    invoke-virtual {p3, v3, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object p3

    .line 399
    invoke-virtual {p1, p3}, Lׅ/f30;->B(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {p0, v0}, Lׅ/c30;->у(Lׅ/ac2;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    .line 403
    .line 404
    .line 405
    :cond_b
    invoke-static {v0, p2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 406
    .line 407
    .line 408
    if-eqz v6, :cond_c

    .line 409
    .line 410
    new-instance p1, Ljava/io/File;

    .line 411
    .line 412
    invoke-direct {p1, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 416
    .line 417
    .line 418
    :cond_c
    return-void

    .line 419
    :goto_9
    :try_start_16
    throw p1
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_8

    .line 420
    :catchall_8
    move-exception p2

    .line 421
    invoke-static {v0, p1}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 422
    .line 423
    .line 424
    throw p2
.end method
