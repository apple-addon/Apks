.class public final Lׅ/pp;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:J

.field public final B:Lׅ/bf1;

.field public final C:Landroid/database/sqlite/SQLiteStatement;

.field public final H:Ljava/lang/StringBuilder;

.field public final K:Ljava/lang/String;

.field public final O:Landroid/database/sqlite/SQLiteStatement;

.field public final P:Lׅ/dx;

.field public final X:Lׅ/uj;

.field public final c:Landroid/database/sqlite/SQLiteStatement;

.field public final o:Landroid/database/sqlite/SQLiteStatement;

.field public final p:Lׅ/w30;

.field public final x:Ljava/util/ArrayList;

.field public final y:Lׅ/c7;

.field public final О:Ljava/lang/String;

.field public final Р:Lׅ/dx;

.field public final С:Landroid/database/sqlite/SQLiteStatement;

.field public final о:Landroid/database/sqlite/SQLiteStatement;

.field public final р:Lׅ/dx;

.field public final с:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(JLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/uj;Lׅ/bf1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p6, p0, Lׅ/pp;->B:Lׅ/bf1;

    .line 5
    .line 6
    iput-wide p1, p0, Lׅ/pp;->A:J

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/pp;->X:Lׅ/uj;

    .line 9
    .line 10
    new-instance p5, Ljava/util/ArrayList;

    .line 11
    .line 12
    const/16 p6, 0x64

    .line 13
    .line 14
    invoke-direct {p5, p6}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object p5, p0, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 18
    .line 19
    new-instance p5, Lׅ/c7;

    .line 20
    .line 21
    const-class p6, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;

    .line 22
    .line 23
    invoke-direct {p5, p6}, Lׅ/c7;-><init>(Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    iput-object p5, p0, Lׅ/pp;->y:Lׅ/c7;

    .line 27
    .line 28
    new-instance p5, Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {p5}, Ljava/lang/String;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p5, p0, Lׅ/pp;->K:Ljava/lang/String;

    .line 34
    .line 35
    new-instance p5, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p5, p0, Lׅ/pp;->H:Ljava/lang/StringBuilder;

    .line 41
    .line 42
    new-instance p5, Lׅ/dx;

    .line 43
    .line 44
    const/16 p6, 0x8

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-direct {p5, p6, v0}, Lׅ/dx;-><init>(IZ)V

    .line 48
    .line 49
    .line 50
    iput-object p5, p0, Lׅ/pp;->Р:Lׅ/dx;

    .line 51
    .line 52
    new-instance p5, Lׅ/dx;

    .line 53
    .line 54
    invoke-direct {p5, p6, v0}, Lׅ/dx;-><init>(IZ)V

    .line 55
    .line 56
    .line 57
    iput-object p5, p0, Lׅ/pp;->P:Lׅ/dx;

    .line 58
    .line 59
    new-instance p5, Lׅ/dx;

    .line 60
    .line 61
    invoke-direct {p5, p6, v0}, Lׅ/dx;-><init>(IZ)V

    .line 62
    .line 63
    .line 64
    iput-object p5, p0, Lׅ/pp;->р:Lׅ/dx;

    .line 65
    .line 66
    new-instance p5, Lׅ/w30;

    .line 67
    .line 68
    invoke-direct {p5, p4, p1, p2}, Lׅ/w30;-><init>(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 69
    .line 70
    .line 71
    iput-object p5, p0, Lׅ/pp;->p:Lׅ/w30;

    .line 72
    .line 73
    const p1, 0x7f0801e4

    .line 74
    .line 75
    .line 76
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lׅ/pp;->О:Ljava/lang/String;

    .line 81
    .line 82
    const-string p1, "SELECT IFNULL((SELECT _id FROM folder_files WHERE cue_folder_id IS NULL AND folder_id=? AND track_number=?), 0)"

    .line 83
    .line 84
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lׅ/pp;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 89
    .line 90
    const-string p1, "UPDATE folder_files SET name=?, updated_at=?, name_without_number=?, offset_ms=?, tag_status=1, title_tag=?, duration=?, meta=?, aa_status=?, track_tag=?, artist_id=?, album_artist_id=?, album_id=?, year=?, replay_gain=? WHERE _id=?"

    .line 91
    .line 92
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iput-object p1, p0, Lׅ/pp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 97
    .line 98
    const-string p1, "INSERT INTO folder_files (folder_id, name, updated_at, file_type, track_number, track_number_alt, track_tag, name_without_number, file_created_at, offset_ms, tag_status, title_tag, duration, artist_id, album_artist_id, album_id, composer_id, year, created_at, meta, aa_status, shuffle_order, replay_gain) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1, ?, ?, ?, ?, ?, 1000, ?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())), ?)"

    .line 99
    .line 100
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Lׅ/pp;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 105
    .line 106
    const-string p1, "UPDATE folder_files SET cue_folder_id=? WHERE _id=?"

    .line 107
    .line 108
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iput-object p1, p0, Lׅ/pp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 113
    .line 114
    const-string p1, "INSERT INTO folders (name, short_name, path, sort_path, dir_modified_at, updated_at, is_cue, num_files, num_all_files, parent_name, parent_label, parent_id, created_at, thumb, shuffle_order) VALUES (?, ?, ?, ?, ?, ?, ?, 0, 0, ?, ?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 115
    .line 116
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iput-object p1, p0, Lׅ/pp;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 121
    .line 122
    const-string p1, "UPDATE folders SET dir_modified_at=?, updated_at=?, thumb=? WHERE _id=?"

    .line 123
    .line 124
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iput-object p1, p0, Lׅ/pp;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 129
    .line 130
    const-string p1, "SELECT group_concat(genres.genre, \';\') FROM genres LEFT JOIN genre_entries ON genres._id=genre_entries.genre_id WHERE genre_entries.folder_file_id=?"

    .line 131
    .line 132
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput-object p1, p0, Lׅ/pp;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 137
    .line 138
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pp;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/pp;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/pp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/pp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lׅ/pp;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lׅ/pp;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lׅ/pp;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final В(JLjava/lang/String;Lׅ/sp;Lׅ/aq;Lׅ/rp;Lׅ/bq;JII)Z
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v5, p5

    .line 8
    .line 9
    move-object/from16 v0, p6

    .line 10
    .line 11
    move-object/from16 v6, p7

    .line 12
    .line 13
    iget-object v7, v6, Lׅ/bq;->x:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget v8, v6, Lׅ/bq;->X:I

    .line 16
    .line 17
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v9

    .line 21
    const-string v10, " CUE image="

    .line 22
    .line 23
    const-string v11, "CueBatchProcessor"

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-nez v9, :cond_0

    .line 27
    .line 28
    iget-object v0, v0, Lׅ/rp;->Х:Ljava/lang/String;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v3, "addTrackToBatch SKIP as no CIE indicies track="

    .line 33
    .line 34
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    return v12

    .line 54
    :cond_0
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v13

    .line 58
    check-cast v13, Lׅ/up;

    .line 59
    .line 60
    const/4 v14, 0x1

    .line 61
    if-ne v9, v14, :cond_1

    .line 62
    .line 63
    invoke-virtual {v13}, Lׅ/up;->В()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget v9, v13, Lׅ/up;->B:I

    .line 69
    .line 70
    if-nez v9, :cond_2

    .line 71
    .line 72
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Lׅ/up;

    .line 77
    .line 78
    invoke-virtual {v7}, Lׅ/up;->В()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {v13}, Lׅ/up;->В()I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    :goto_0
    if-lez v8, :cond_12

    .line 88
    .line 89
    const/16 v9, 0x3e7

    .line 90
    .line 91
    if-le v8, v9, :cond_3

    .line 92
    .line 93
    goto/16 :goto_9

    .line 94
    .line 95
    :cond_3
    iget-object v9, v1, Lׅ/pp;->y:Lׅ/c7;

    .line 96
    .line 97
    invoke-virtual {v9}, Lׅ/c7;->X()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    check-cast v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;

    .line 102
    .line 103
    if-nez v9, :cond_4

    .line 104
    .line 105
    return v12

    .line 106
    :cond_4
    iput-wide v2, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->В:J

    .line 107
    .line 108
    iput-object v4, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->B:Lׅ/sp;

    .line 109
    .line 110
    iget-object v10, v0, Lׅ/rp;->Х:Ljava/lang/String;

    .line 111
    .line 112
    iput-object v10, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 113
    .line 114
    iget v0, v0, Lׅ/rp;->х:I

    .line 115
    .line 116
    iput v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->A:I

    .line 117
    .line 118
    iput v8, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 119
    .line 120
    iget-object v0, v6, Lׅ/r6;->A:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Ljava/lang/String;

    .line 123
    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-nez v8, :cond_6

    .line 131
    .line 132
    :cond_5
    iget v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 133
    .line 134
    const-string v8, "Track "

    .line 135
    .line 136
    invoke-static {v0, v8}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    :cond_6
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Х:Ljava/lang/String;

    .line 141
    .line 142
    move-wide/from16 v12, p8

    .line 143
    .line 144
    iput-wide v12, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->X:J

    .line 145
    .line 146
    iput v7, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->x:I

    .line 147
    .line 148
    iget-object v0, v6, Lׅ/r6;->B:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v0, Ljava/lang/String;

    .line 151
    .line 152
    if-eqz v0, :cond_7

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    if-nez v7, :cond_8

    .line 159
    .line 160
    :cond_7
    iget-object v0, v5, Lׅ/r6;->B:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v0, Ljava/lang/String;

    .line 163
    .line 164
    :cond_8
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->y:Ljava/lang/String;

    .line 165
    .line 166
    iget-object v0, v5, Lׅ/r6;->B:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v0, Ljava/lang/String;

    .line 169
    .line 170
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->у:Ljava/lang/String;

    .line 171
    .line 172
    iget-object v0, v5, Lׅ/r6;->A:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v0, Ljava/lang/String;

    .line 175
    .line 176
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->К:Ljava/lang/String;

    .line 177
    .line 178
    iget-object v0, v5, Lׅ/aq;->y:Ljava/lang/String;

    .line 179
    .line 180
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v0, :cond_a

    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-nez v0, :cond_9

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_9
    :goto_1
    move/from16 v2, p10

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_a
    :goto_2
    iget-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 195
    .line 196
    iget-object v7, v1, Lׅ/pp;->K:Ljava/lang/String;

    .line 197
    .line 198
    if-eq v0, v7, :cond_9

    .line 199
    .line 200
    iget-object v0, v1, Lׅ/pp;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 201
    .line 202
    invoke-virtual {v0, v14, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 203
    .line 204
    .line 205
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 210
    .line 211
    goto :goto_3

    .line 212
    :catchall_0
    move-exception v0

    .line 213
    const-string v2, ""

    .line 214
    .line 215
    invoke-static {v11, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 216
    .line 217
    .line 218
    :goto_3
    iget-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 219
    .line 220
    if-eqz v0, :cond_b

    .line 221
    .line 222
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-nez v0, :cond_c

    .line 227
    .line 228
    :cond_b
    iput-object v7, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 229
    .line 230
    :cond_c
    iget-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 231
    .line 232
    iput-object v0, v5, Lׅ/aq;->y:Ljava/lang/String;

    .line 233
    .line 234
    goto :goto_1

    .line 235
    :goto_4
    iput v2, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Н:I

    .line 236
    .line 237
    iget v0, v5, Lׅ/aq;->x:I

    .line 238
    .line 239
    if-lez v0, :cond_d

    .line 240
    .line 241
    iput v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->H:I

    .line 242
    .line 243
    :goto_5
    move/from16 v2, p11

    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_d
    iget v0, v4, Lׅ/sp;->x:I

    .line 247
    .line 248
    if-lez v0, :cond_e

    .line 249
    .line 250
    iput v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->H:I

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_e
    const/16 v0, 0x2710

    .line 254
    .line 255
    iput v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->H:I

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :goto_6
    iput v2, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->P:I

    .line 259
    .line 260
    iget-object v0, v1, Lׅ/pp;->H:Ljava/lang/StringBuilder;

    .line 261
    .line 262
    const/4 v15, 0x0

    .line 263
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 264
    .line 265
    .line 266
    iget-object v2, v1, Lׅ/pp;->B:Lׅ/bf1;

    .line 267
    .line 268
    invoke-virtual {v2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    iget v3, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Н:I

    .line 273
    .line 274
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    iget-object v2, v1, Lׅ/pp;->О:Ljava/lang/String;

    .line 278
    .line 279
    move-object/from16 v4, p3

    .line 280
    .line 281
    invoke-static {v0, v4, v2, v3}, Lׅ/je1;->a1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;I)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Р:Ljava/lang/String;

    .line 289
    .line 290
    iget-boolean v0, v5, Lׅ/aq;->K:Z

    .line 291
    .line 292
    iget-boolean v2, v6, Lׅ/bq;->y:Z

    .line 293
    .line 294
    if-eqz v2, :cond_f

    .line 295
    .line 296
    const/4 v12, 0x2

    .line 297
    goto :goto_7

    .line 298
    :cond_f
    const/4 v12, 0x0

    .line 299
    :goto_7
    or-int/2addr v0, v12

    .line 300
    const/4 v2, 0x0

    .line 301
    if-eqz v0, :cond_11

    .line 302
    .line 303
    iget v3, v5, Lׅ/aq;->H:F

    .line 304
    .line 305
    iget v4, v5, Lׅ/aq;->Р:F

    .line 306
    .line 307
    iget v5, v6, Lׅ/bq;->K:F

    .line 308
    .line 309
    iget v6, v6, Lׅ/bq;->H:F

    .line 310
    .line 311
    if-eqz v0, :cond_10

    .line 312
    .line 313
    new-instance v2, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    const-string v0, ","

    .line 322
    .line 323
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    :cond_10
    iput-object v2, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->р:Ljava/lang/String;

    .line 352
    .line 353
    goto :goto_8

    .line 354
    :cond_11
    iput-object v2, v9, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->р:Ljava/lang/String;

    .line 355
    .line 356
    :goto_8
    return v14

    .line 357
    :cond_12
    :goto_9
    iget-object v0, v0, Lׅ/rp;->Х:Ljava/lang/String;

    .line 358
    .line 359
    new-instance v2, Ljava/lang/StringBuilder;

    .line 360
    .line 361
    const-string v3, "addTrackToBatch SKIP bad CUE track number="

    .line 362
    .line 363
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 380
    .line 381
    .line 382
    const/4 v15, 0x0

    .line 383
    return v15
.end method
