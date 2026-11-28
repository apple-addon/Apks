.class public final Lׅ/y30;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:Landroid/database/sqlite/SQLiteDatabase;

.field public final B:Lׅ/bf1;

.field public final C:Landroid/database/sqlite/SQLiteStatement;

.field public final H:Ljava/lang/String;

.field public final K:Ljava/lang/StringBuilder;

.field public final O:Lׅ/dx;

.field public final P:Ljava/lang/String;

.field public final X:Lׅ/uj;

.field public final o:Landroid/database/sqlite/SQLiteStatement;

.field public final p:Lׅ/dx;

.field public final x:Lׅ/w30;

.field public final y:Lׅ/c7;

.field public final О:Lׅ/dx;

.field public final Р:Ljava/lang/String;

.field public final о:Landroid/database/sqlite/SQLiteStatement;

.field public final р:Lׅ/dx;


# direct methods
.method public constructor <init>(JLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/uj;Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p6, p0, Lׅ/y30;->B:Lׅ/bf1;

    .line 5
    .line 6
    iput-object p4, p0, Lׅ/y30;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/y30;->X:Lׅ/uj;

    .line 9
    .line 10
    new-instance p5, Lׅ/w30;

    .line 11
    .line 12
    invoke-direct {p5, p4, p1, p2}, Lׅ/w30;-><init>(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 13
    .line 14
    .line 15
    iput-object p5, p0, Lׅ/y30;->x:Lׅ/w30;

    .line 16
    .line 17
    new-instance p1, Lׅ/c7;

    .line 18
    .line 19
    const-class p2, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;

    .line 20
    .line 21
    invoke-direct {p1, p2}, Lׅ/c7;-><init>(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lׅ/y30;->y:Lׅ/c7;

    .line 25
    .line 26
    new-instance p1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lׅ/y30;->K:Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const p1, 0x7f080126

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lׅ/y30;->H:Ljava/lang/String;

    .line 41
    .line 42
    const p1, 0x7f080361

    .line 43
    .line 44
    .line 45
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lׅ/y30;->Р:Ljava/lang/String;

    .line 50
    .line 51
    const p1, 0x7f0809e6

    .line 52
    .line 53
    .line 54
    invoke-virtual {p3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lׅ/y30;->P:Ljava/lang/String;

    .line 59
    .line 60
    new-instance p1, Lׅ/dx;

    .line 61
    .line 62
    const/16 p2, 0x8

    .line 63
    .line 64
    const/4 p3, 0x0

    .line 65
    invoke-direct {p1, p2, p3}, Lׅ/dx;-><init>(IZ)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lׅ/y30;->р:Lׅ/dx;

    .line 69
    .line 70
    new-instance p1, Lׅ/dx;

    .line 71
    .line 72
    invoke-direct {p1, p2, p3}, Lׅ/dx;-><init>(IZ)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lׅ/y30;->p:Lׅ/dx;

    .line 76
    .line 77
    new-instance p1, Lׅ/dx;

    .line 78
    .line 79
    invoke-direct {p1, p2, p3}, Lׅ/dx;-><init>(IZ)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lׅ/y30;->О:Lׅ/dx;

    .line 83
    .line 84
    new-instance p1, Lׅ/dx;

    .line 85
    .line 86
    invoke-direct {p1, p2, p3}, Lׅ/dx;-><init>(IZ)V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, Lׅ/y30;->O:Lׅ/dx;

    .line 90
    .line 91
    const-string p1, "UPDATE folder_files SET title_tag=?, duration=?, track_number=?, track_number_alt=?, track_tag=?, disc=?, artist_id=?, album_artist_id=?, album_id=?, composer_id=?, aa_status=?, year=?, tag_status=1, meta=?, wave=?, bit_rate=?, has_lyrics_tag=?, file_type=?, cue_folder_id=CASE WHEN cue_folder_id IS NULL THEN NULL WHEN ?=1 THEN cue_folder_id WHEN EXISTS(SELECT 1 FROM folders WHERE folders._id=folder_files.cue_folder_id AND folders.is_cue=2) THEN NULL ELSE cue_folder_id END WHERE _id=?"

    .line 92
    .line 93
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, Lׅ/y30;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 98
    .line 99
    const-string p1, "DELETE FROM folder_files WHERE _id=?"

    .line 100
    .line 101
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p0, Lׅ/y30;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 106
    .line 107
    const-string p1, "INSERT OR REPLACE INTO embedded_cue_handoffs(source_file_id,cue_sheet,duration_ms,file_year) SELECT _id,?,?,? FROM folder_files WHERE _id=?"

    .line 108
    .line 109
    invoke-virtual {p4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, Lׅ/y30;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 114
    .line 115
    return-void
.end method

.method public static final B(ILׅ/y30;)I
    .locals 29

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/y30;->y:Lׅ/c7;

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    :goto_0
    move/from16 v3, p0

    .line 8
    .line 9
    if-ge v4, v3, :cond_a

    .line 10
    .line 11
    iget-object v6, v1, Lׅ/c7;->А:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v6, [Ljava/lang/Object;

    .line 14
    .line 15
    aget-object v6, v6, v4

    .line 16
    .line 17
    check-cast v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;

    .line 18
    .line 19
    if-nez v6, :cond_0

    .line 20
    .line 21
    :goto_1
    move/from16 v24, v4

    .line 22
    .line 23
    move/from16 v25, v5

    .line 24
    .line 25
    goto/16 :goto_7

    .line 26
    .line 27
    :cond_0
    iget-wide v7, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->В:J

    .line 28
    .line 29
    const-wide/16 v9, -0x1

    .line 30
    .line 31
    cmp-long v11, v7, v9

    .line 32
    .line 33
    if-nez v11, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v9, v0, Lׅ/y30;->X:Lׅ/uj;

    .line 37
    .line 38
    iget-object v10, v0, Lׅ/y30;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    iget-object v11, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->К:Ljava/lang/String;

    .line 41
    .line 42
    const/4 v12, 0x0

    .line 43
    iput-object v12, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->К:Ljava/lang/String;

    .line 44
    .line 45
    iget-boolean v12, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->O:Z

    .line 46
    .line 47
    if-nez v12, :cond_7

    .line 48
    .line 49
    iget-object v7, v0, Lׅ/y30;->р:Lׅ/dx;

    .line 50
    .line 51
    iget-object v8, v0, Lׅ/y30;->p:Lׅ/dx;

    .line 52
    .line 53
    iget-object v12, v0, Lׅ/y30;->О:Lׅ/dx;

    .line 54
    .line 55
    iget-object v14, v0, Lׅ/y30;->O:Lׅ/dx;

    .line 56
    .line 57
    iget-object v15, v0, Lׅ/y30;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 58
    .line 59
    iget-object v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->A:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v13, v9, Lׅ/uj;->p:Lׅ/mz;

    .line 62
    .line 63
    invoke-virtual {v9, v2, v13, v8}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    iget-object v13, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->х:Ljava/lang/String;

    .line 68
    .line 69
    move/from16 v24, v4

    .line 70
    .line 71
    move/from16 v25, v5

    .line 72
    .line 73
    invoke-virtual {v9, v13, v2, v3}, Lׅ/uj;->B(Ljava/lang/String;J)J

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    iget-object v13, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->А:Ljava/lang/String;

    .line 78
    .line 79
    move-object/from16 v20, v8

    .line 80
    .line 81
    iget-object v8, v9, Lׅ/uj;->р:Lׅ/mz;

    .line 82
    .line 83
    move-object/from16 v26, v10

    .line 84
    .line 85
    move-object/from16 v27, v11

    .line 86
    .line 87
    invoke-virtual {v9, v13, v8, v7}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v10

    .line 91
    iget-object v8, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->x:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v13, v9, Lׅ/uj;->О:Lׅ/mz;

    .line 94
    .line 95
    move-object/from16 v21, v7

    .line 96
    .line 97
    invoke-virtual {v9, v8, v13, v12}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v7

    .line 101
    iget-object v13, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->X:Ljava/lang/String;

    .line 102
    .line 103
    move-object/from16 v22, v12

    .line 104
    .line 105
    iget-object v12, v9, Lׅ/uj;->O:Lׅ/mz;

    .line 106
    .line 107
    invoke-virtual {v9, v13, v12, v14}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 108
    .line 109
    .line 110
    iget-object v9, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    .line 111
    .line 112
    if-eqz v9, :cond_2

    .line 113
    .line 114
    const/4 v12, 0x1

    .line 115
    invoke-virtual {v15, v12, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_2
    const/4 v12, 0x1

    .line 120
    invoke-virtual {v15, v12}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 121
    .line 122
    .line 123
    :goto_2
    iget v9, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->у:I

    .line 124
    .line 125
    int-to-long v12, v9

    .line 126
    const/4 v9, 0x2

    .line 127
    invoke-virtual {v15, v9, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 128
    .line 129
    .line 130
    iget v12, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    .line 131
    .line 132
    int-to-long v12, v12

    .line 133
    const/4 v9, 0x3

    .line 134
    invoke-virtual {v15, v9, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 135
    .line 136
    .line 137
    iget v12, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->P:I

    .line 138
    .line 139
    int-to-long v12, v12

    .line 140
    const/4 v9, 0x4

    .line 141
    invoke-virtual {v15, v9, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 142
    .line 143
    .line 144
    iget v12, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    .line 145
    .line 146
    int-to-long v12, v12

    .line 147
    const/16 v28, 0x4

    .line 148
    .line 149
    const/4 v9, 0x5

    .line 150
    invoke-virtual {v15, v9, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 151
    .line 152
    .line 153
    iget v9, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->р:I

    .line 154
    .line 155
    int-to-long v12, v9

    .line 156
    const/4 v9, 0x6

    .line 157
    invoke-virtual {v15, v9, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 158
    .line 159
    .line 160
    const/4 v9, 0x7

    .line 161
    invoke-virtual {v15, v9, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 162
    .line 163
    .line 164
    const/16 v9, 0x8

    .line 165
    .line 166
    invoke-virtual {v15, v9, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 167
    .line 168
    .line 169
    const/16 v2, 0x9

    .line 170
    .line 171
    invoke-virtual {v15, v2, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 172
    .line 173
    .line 174
    const/16 v2, 0xa

    .line 175
    .line 176
    invoke-virtual {v15, v2, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 177
    .line 178
    .line 179
    iget v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->p:I

    .line 180
    .line 181
    int-to-long v2, v2

    .line 182
    const/16 v7, 0xb

    .line 183
    .line 184
    invoke-virtual {v15, v7, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 185
    .line 186
    .line 187
    iget v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->О:I

    .line 188
    .line 189
    int-to-long v2, v2

    .line 190
    const/16 v7, 0xc

    .line 191
    .line 192
    invoke-virtual {v15, v7, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 193
    .line 194
    .line 195
    iget-object v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->y:Ljava/lang/String;

    .line 196
    .line 197
    const/16 v3, 0xd

    .line 198
    .line 199
    invoke-virtual {v15, v3, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-object v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->о:[F

    .line 203
    .line 204
    const/16 v3, 0xe

    .line 205
    .line 206
    if-nez v2, :cond_3

    .line 207
    .line 208
    invoke-virtual {v15, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 209
    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_3
    array-length v7, v2

    .line 213
    if-nez v7, :cond_4

    .line 214
    .line 215
    const/4 v7, 0x0

    .line 216
    new-array v2, v7, [B

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_4
    array-length v7, v2

    .line 220
    mul-int/lit8 v7, v7, 0x4

    .line 221
    .line 222
    invoke-static {v7}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    invoke-virtual {v8, v2}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->array()[B

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    :goto_3
    invoke-virtual {v15, v3, v2}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V

    .line 238
    .line 239
    .line 240
    :goto_4
    iget v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Н:I

    .line 241
    .line 242
    int-to-long v2, v2

    .line 243
    const/16 v7, 0xf

    .line 244
    .line 245
    invoke-virtual {v15, v7, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 246
    .line 247
    .line 248
    iget-boolean v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->o:Z

    .line 249
    .line 250
    const-wide/16 v7, 0x0

    .line 251
    .line 252
    const-wide/16 v9, 0x1

    .line 253
    .line 254
    if-eqz v2, :cond_5

    .line 255
    .line 256
    move-wide v2, v9

    .line 257
    goto :goto_5

    .line 258
    :cond_5
    move-wide v2, v7

    .line 259
    :goto_5
    const/16 v11, 0x10

    .line 260
    .line 261
    invoke-virtual {v15, v11, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 262
    .line 263
    .line 264
    iget v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->B:I

    .line 265
    .line 266
    int-to-long v2, v2

    .line 267
    const/16 v11, 0x11

    .line 268
    .line 269
    invoke-virtual {v15, v11, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 270
    .line 271
    .line 272
    iget-boolean v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->K:Z

    .line 273
    .line 274
    if-eqz v2, :cond_6

    .line 275
    .line 276
    move-wide v7, v9

    .line 277
    :cond_6
    const/16 v2, 0x12

    .line 278
    .line 279
    invoke-virtual {v15, v2, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 280
    .line 281
    .line 282
    iget-wide v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->В:J

    .line 283
    .line 284
    const/16 v7, 0x13

    .line 285
    .line 286
    invoke-virtual {v15, v7, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 293
    .line 294
    .line 295
    move-object/from16 v23, v14

    .line 296
    .line 297
    iget-object v14, v0, Lׅ/y30;->x:Lׅ/w30;

    .line 298
    .line 299
    iget-wide v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->В:J

    .line 300
    .line 301
    iget-object v7, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    .line 302
    .line 303
    move-wide v15, v2

    .line 304
    move-wide/from16 v18, v4

    .line 305
    .line 306
    move-object/from16 v17, v7

    .line 307
    .line 308
    invoke-virtual/range {v14 .. v23}, Lׅ/w30;->В(JLjava/lang/String;JLׅ/dx;Lׅ/dx;Lׅ/dx;Lׅ/dx;)V

    .line 309
    .line 310
    .line 311
    if-eqz v27, :cond_8

    .line 312
    .line 313
    move-object/from16 v2, v26

    .line 314
    .line 315
    move-object/from16 v3, v27

    .line 316
    .line 317
    const/4 v12, 0x1

    .line 318
    :try_start_0
    invoke-virtual {v2, v12, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 319
    .line 320
    .line 321
    iget v3, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->у:I

    .line 322
    .line 323
    int-to-long v3, v3

    .line 324
    const/4 v5, 0x2

    .line 325
    invoke-virtual {v2, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 326
    .line 327
    .line 328
    iget v3, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->О:I

    .line 329
    .line 330
    int-to-long v3, v3

    .line 331
    const/4 v5, 0x3

    .line 332
    invoke-virtual {v2, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 333
    .line 334
    .line 335
    iget-wide v3, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->В:J

    .line 336
    .line 337
    const/4 v5, 0x4

    .line 338
    invoke-virtual {v2, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 345
    .line 346
    .line 347
    goto :goto_6

    .line 348
    :catchall_0
    move-exception v0

    .line 349
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 350
    .line 351
    .line 352
    throw v0

    .line 353
    :cond_7
    move/from16 v24, v4

    .line 354
    .line 355
    move/from16 v25, v5

    .line 356
    .line 357
    iget-object v2, v0, Lׅ/y30;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 358
    .line 359
    const/4 v12, 0x1

    .line 360
    invoke-virtual {v2, v12, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 364
    .line 365
    .line 366
    :cond_8
    :goto_6
    iget-boolean v2, v6, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->O:Z

    .line 367
    .line 368
    if-nez v2, :cond_9

    .line 369
    .line 370
    add-int/lit8 v5, v25, 0x1

    .line 371
    .line 372
    goto :goto_8

    .line 373
    :cond_9
    :goto_7
    move/from16 v5, v25

    .line 374
    .line 375
    :goto_8
    add-int/lit8 v4, v24, 0x1

    .line 376
    .line 377
    goto/16 :goto_0

    .line 378
    .line 379
    :cond_a
    move/from16 v25, v5

    .line 380
    .line 381
    const/4 v7, 0x0

    .line 382
    iput v7, v1, Lׅ/c7;->B:I

    .line 383
    .line 384
    return v25
.end method

.method public static А(I)Z
    .locals 1

    .line 1
    if-lez p0, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x3e8

    .line 4
    .line 5
    if-ge p0, v0, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x2710

    .line 8
    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/y30;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/y30;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/y30;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/y30;->x:Lׅ/w30;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/w30;->close()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final В(Z)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/y30;->y:Lׅ/c7;

    .line 2
    .line 3
    iget v0, v0, Lׅ/c7;->B:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-boolean v2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 10
    .line 11
    sget-boolean v2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    :goto_0
    return v1

    .line 16
    :cond_1
    iget-object v2, p0, Lׅ/y30;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 17
    .line 18
    if-eqz p1, :cond_5

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    :try_start_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    new-instance v3, Lׅ/y22;

    .line 26
    .line 27
    invoke-static {v0, p0}, Lׅ/y30;->B(ILׅ/y30;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {v3, v0, v1}, Lׅ/y22;-><init>(Ljava/lang/Object;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 36
    .line 37
    .line 38
    :try_start_1
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    .line 40
    .line 41
    :try_start_2
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_2

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    goto :goto_1

    .line 49
    :catchall_2
    move-exception v0

    .line 50
    move-object v3, p1

    .line 51
    move-object p1, v0

    .line 52
    :goto_1
    if-eqz v1, :cond_2

    .line 53
    .line 54
    :try_start_3
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_3
    move-exception v0

    .line 59
    invoke-static {p1, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_2
    if-nez p1, :cond_4

    .line 63
    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    iget-object p1, v3, Lׅ/y22;->В:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, Ljava/lang/Number;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    return p1

    .line 75
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 76
    .line 77
    const-string v0, "Required value was null."

    .line 78
    .line 79
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p1

    .line 83
    :cond_4
    throw p1

    .line 84
    :cond_5
    invoke-static {v0, p0}, Lׅ/y30;->B(ILׅ/y30;)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    return p1
.end method
