.class public final Lׅ/w30;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:J

.field public final H:Landroid/database/sqlite/SQLiteStatement;

.field public final K:Landroid/database/sqlite/SQLiteStatement;

.field public final P:Landroid/database/sqlite/SQLiteStatement;

.field public final X:Landroid/database/sqlite/SQLiteStatement;

.field public final p:Landroid/database/sqlite/SQLiteStatement;

.field public final x:Landroid/database/sqlite/SQLiteStatement;

.field public final y:Landroid/database/sqlite/SQLiteStatement;

.field public final Р:Landroid/database/sqlite/SQLiteStatement;

.field public final р:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lׅ/w30;->B:J

    .line 5
    .line 6
    new-instance p2, Ljava/lang/Object;

    .line 7
    .line 8
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lׅ/w30;->A:Ljava/lang/Object;

    .line 12
    .line 13
    const-string p2, "DELETE FROM genre_entries WHERE folder_file_id=?"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iput-object p2, p0, Lׅ/w30;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 20
    .line 21
    const-string p2, "INSERT INTO genre_entries (genre_id, folder_file_id) VALUES (?, ?)"

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iput-object p2, p0, Lׅ/w30;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 28
    .line 29
    const-string p2, "DELETE FROM multi_artists WHERE file_id=?"

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iput-object p2, p0, Lׅ/w30;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 36
    .line 37
    const-string p2, "DELETE FROM multi_album_artists WHERE file_id=?"

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iput-object p2, p0, Lׅ/w30;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 44
    .line 45
    const-string p2, "DELETE FROM multi_composers WHERE file_id=?"

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iput-object p2, p0, Lׅ/w30;->H:Landroid/database/sqlite/SQLiteStatement;

    .line 52
    .line 53
    const-string p2, "INSERT INTO multi_artists (artist_id, file_id) VALUES (?, ?)"

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iput-object p2, p0, Lׅ/w30;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 60
    .line 61
    const-string p2, "INSERT INTO multi_album_artists (album_artist_id, file_id) VALUES (?, ?)"

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iput-object p2, p0, Lׅ/w30;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 68
    .line 69
    const-string p2, "INSERT INTO multi_composers (composer_id, file_id) VALUES (?, ?)"

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iput-object p2, p0, Lׅ/w30;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 76
    .line 77
    const-string p2, "INSERT OR IGNORE INTO artist_albums(artist_id, album_id, created_at, shuffle_order) VALUES (?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 84
    .line 85
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w30;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/w30;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lׅ/w30;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lׅ/w30;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lׅ/w30;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lׅ/w30;->H:Landroid/database/sqlite/SQLiteStatement;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lׅ/w30;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lׅ/w30;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lׅ/w30;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    monitor-exit v0

    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception v1

    .line 52
    monitor-exit v0

    .line 53
    throw v1
.end method

.method public final В(JLjava/lang/String;JLׅ/dx;Lׅ/dx;Lׅ/dx;Lׅ/dx;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p6

    .line 6
    .line 7
    move-object/from16 v4, p7

    .line 8
    .line 9
    move-object/from16 v5, p8

    .line 10
    .line 11
    move-object/from16 v6, p9

    .line 12
    .line 13
    const-string v7, "fileId="

    .line 14
    .line 15
    const-wide/16 v8, 0x0

    .line 16
    .line 17
    cmp-long v10, v2, v8

    .line 18
    .line 19
    if-nez v10, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v10, v1, Lׅ/w30;->A:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v10

    .line 25
    :try_start_0
    iget-object v11, v1, Lׅ/w30;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 26
    .line 27
    const/4 v12, 0x1

    .line 28
    invoke-virtual {v11, v12, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 29
    .line 30
    .line 31
    iget-object v11, v1, Lׅ/w30;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 32
    .line 33
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 34
    .line 35
    .line 36
    iget-object v11, v1, Lׅ/w30;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 37
    .line 38
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 39
    .line 40
    .line 41
    iget-object v11, v1, Lׅ/w30;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 42
    .line 43
    invoke-virtual {v11, v12, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 44
    .line 45
    .line 46
    iget-object v11, v1, Lׅ/w30;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 47
    .line 48
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 49
    .line 50
    .line 51
    iget-object v11, v1, Lׅ/w30;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 52
    .line 53
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 54
    .line 55
    .line 56
    iget-object v11, v1, Lׅ/w30;->H:Landroid/database/sqlite/SQLiteStatement;

    .line 57
    .line 58
    invoke-virtual {v11, v12, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 59
    .line 60
    .line 61
    iget-object v11, v1, Lׅ/w30;->H:Landroid/database/sqlite/SQLiteStatement;

    .line 62
    .line 63
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 64
    .line 65
    .line 66
    iget-object v11, v1, Lׅ/w30;->H:Landroid/database/sqlite/SQLiteStatement;

    .line 67
    .line 68
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 69
    .line 70
    .line 71
    iget-object v11, v1, Lׅ/w30;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 72
    .line 73
    invoke-virtual {v11, v12, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 74
    .line 75
    .line 76
    iget-object v11, v1, Lׅ/w30;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 77
    .line 78
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 79
    .line 80
    .line 81
    iget-object v11, v1, Lׅ/w30;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 82
    .line 83
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 84
    .line 85
    .line 86
    iget-object v11, v4, Lׅ/dx;->B:[J

    .line 87
    .line 88
    const/4 v13, 0x0

    .line 89
    aget-wide v14, v11, v13

    .line 90
    .line 91
    cmp-long v11, v14, v8

    .line 92
    .line 93
    if-eqz v11, :cond_6

    .line 94
    .line 95
    iget-object v7, v1, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 96
    .line 97
    const/4 v8, 0x2

    .line 98
    move-wide/from16 v14, p4

    .line 99
    .line 100
    invoke-virtual {v7, v8, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 101
    .line 102
    .line 103
    iget-object v7, v1, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 104
    .line 105
    iget-wide v14, v1, Lׅ/w30;->B:J

    .line 106
    .line 107
    const/4 v9, 0x3

    .line 108
    invoke-virtual {v7, v9, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 109
    .line 110
    .line 111
    iget-object v7, v1, Lׅ/w30;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 112
    .line 113
    invoke-virtual {v7, v8, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 114
    .line 115
    .line 116
    iget v7, v4, Lׅ/dx;->A:I

    .line 117
    .line 118
    const/4 v9, 0x0

    .line 119
    :goto_0
    if-ge v9, v7, :cond_1

    .line 120
    .line 121
    iget-object v11, v4, Lׅ/dx;->B:[J

    .line 122
    .line 123
    aget-wide v14, v11, v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    :try_start_1
    iget-object v11, v1, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 126
    .line 127
    invoke-virtual {v11, v12, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 128
    .line 129
    .line 130
    iget-object v11, v1, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 131
    .line 132
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :catchall_0
    move-exception v0

    .line 137
    goto/16 :goto_5

    .line 138
    .line 139
    :catch_0
    :goto_1
    :try_start_2
    iget-object v11, v1, Lׅ/w30;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 140
    .line 141
    invoke-virtual {v11, v12, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 142
    .line 143
    .line 144
    iget-object v11, v1, Lׅ/w30;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 145
    .line 146
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 147
    .line 148
    .line 149
    :catch_1
    add-int/lit8 v9, v9, 0x1

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_1
    :try_start_3
    iget-object v4, v1, Lׅ/w30;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 153
    .line 154
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 155
    .line 156
    .line 157
    iget-object v4, v1, Lׅ/w30;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 158
    .line 159
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 160
    .line 161
    .line 162
    iget-object v4, v1, Lׅ/w30;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 163
    .line 164
    invoke-virtual {v4, v8, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 165
    .line 166
    .line 167
    iget v4, v0, Lׅ/dx;->A:I

    .line 168
    .line 169
    const/4 v7, 0x0

    .line 170
    :goto_2
    if-ge v7, v4, :cond_2

    .line 171
    .line 172
    iget-object v9, v0, Lׅ/dx;->B:[J

    .line 173
    .line 174
    aget-wide v14, v9, v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 175
    .line 176
    :try_start_4
    iget-object v9, v1, Lׅ/w30;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 177
    .line 178
    invoke-virtual {v9, v12, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 179
    .line 180
    .line 181
    iget-object v9, v1, Lׅ/w30;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 182
    .line 183
    invoke-virtual {v9}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 184
    .line 185
    .line 186
    :catch_2
    add-int/lit8 v7, v7, 0x1

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_2
    :try_start_5
    iget-object v0, v1, Lׅ/w30;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 190
    .line 191
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 192
    .line 193
    .line 194
    if-eqz v5, :cond_4

    .line 195
    .line 196
    iget-object v0, v1, Lׅ/w30;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 197
    .line 198
    invoke-virtual {v0, v8, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 199
    .line 200
    .line 201
    iget v0, v5, Lׅ/dx;->A:I

    .line 202
    .line 203
    const/4 v4, 0x0

    .line 204
    :goto_3
    if-ge v4, v0, :cond_3

    .line 205
    .line 206
    iget-object v7, v5, Lׅ/dx;->B:[J

    .line 207
    .line 208
    aget-wide v14, v7, v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 209
    .line 210
    :try_start_6
    iget-object v7, v1, Lׅ/w30;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 211
    .line 212
    invoke-virtual {v7, v12, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 213
    .line 214
    .line 215
    iget-object v7, v1, Lׅ/w30;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 216
    .line 217
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_6
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 218
    .line 219
    .line 220
    :catch_3
    add-int/lit8 v4, v4, 0x1

    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_3
    :try_start_7
    iget-object v0, v1, Lׅ/w30;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 224
    .line 225
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 226
    .line 227
    .line 228
    :cond_4
    iget-object v0, v1, Lׅ/w30;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 229
    .line 230
    invoke-virtual {v0, v8, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 231
    .line 232
    .line 233
    iget v0, v6, Lׅ/dx;->A:I

    .line 234
    .line 235
    :goto_4
    if-ge v13, v0, :cond_5

    .line 236
    .line 237
    iget-object v2, v6, Lׅ/dx;->B:[J

    .line 238
    .line 239
    aget-wide v3, v2, v13
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 240
    .line 241
    :try_start_8
    iget-object v2, v1, Lׅ/w30;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 242
    .line 243
    invoke-virtual {v2, v12, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 244
    .line 245
    .line 246
    iget-object v2, v1, Lׅ/w30;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 247
    .line 248
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_8
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 249
    .line 250
    .line 251
    :catch_4
    add-int/lit8 v13, v13, 0x1

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_5
    :try_start_9
    iget-object v0, v1, Lׅ/w30;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 255
    .line 256
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 257
    .line 258
    .line 259
    monitor-exit v10

    .line 260
    return-void

    .line 261
    :cond_6
    :try_start_a
    new-instance v0, Ljava/lang/AssertionError;

    .line 262
    .line 263
    new-instance v4, Ljava/lang/StringBuilder;

    .line 264
    .line 265
    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    const-string v2, " debugTitle="

    .line 272
    .line 273
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    move-object/from16 v2, p3

    .line 277
    .line 278
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 289
    :goto_5
    monitor-exit v10

    .line 290
    throw v0
.end method
