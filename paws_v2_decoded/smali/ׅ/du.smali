.class public final Lׅ/du;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Z

.field public final B:Lׅ/sx1;

.field public final C:Landroid/database/sqlite/SQLiteStatement;

.field public final H:Ljava/lang/String;

.field public final K:Landroid/database/sqlite/SQLiteStatement;

.field public final O:Landroid/database/sqlite/SQLiteStatement;

.field public final P:Landroid/database/sqlite/SQLiteStatement;

.field public final X:Ljava/lang/Object;

.field public final a:Landroid/database/sqlite/SQLiteStatement;

.field public final b:Landroid/database/sqlite/SQLiteStatement;

.field public final c:Landroid/database/sqlite/SQLiteStatement;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Landroid/database/sqlite/SQLiteStatement;

.field public final g:Landroid/database/sqlite/SQLiteStatement;

.field public final h:Landroid/database/sqlite/SQLiteStatement;

.field public final i:Landroid/database/sqlite/SQLiteStatement;

.field public final j:Landroid/database/sqlite/SQLiteStatement;

.field public final k:Ljava/util/HashSet;

.field public final l:Landroid/database/sqlite/SQLiteStatement;

.field public final m:Landroid/database/sqlite/SQLiteStatement;

.field public final n:Landroid/database/sqlite/SQLiteStatement;

.field public final o:Landroid/database/sqlite/SQLiteStatement;

.field public final p:Landroid/database/sqlite/SQLiteStatement;

.field public final q:Landroid/database/sqlite/SQLiteStatement;

.field public final r:Ljava/util/HashMap;

.field public final s:Lׅ/xu1;

.field public final t:Lׅ/xu1;

.field public final u:Lׅ/xu1;

.field public final v:Lׅ/xu1;

.field public final w:Lׅ/xu1;

.field public final x:Landroid/database/sqlite/SQLiteStatement;

.field public final y:Landroid/database/sqlite/SQLiteStatement;

.field public final z:Lׅ/xu1;

.field public final А:J

.field public final В:Landroid/database/sqlite/SQLiteDatabase;

.field public final К:Landroid/database/sqlite/SQLiteStatement;

.field public final Н:Landroid/database/sqlite/SQLiteStatement;

.field public final О:Landroid/database/sqlite/SQLiteStatement;

.field public final Р:Landroid/database/sqlite/SQLiteStatement;

.field public final С:Landroid/database/sqlite/SQLiteStatement;

.field public final Х:Z

.field public final о:Landroid/database/sqlite/SQLiteStatement;

.field public final р:Landroid/database/sqlite/SQLiteStatement;

.field public final с:Landroid/database/sqlite/SQLiteStatement;

.field public final у:Landroid/database/sqlite/SQLiteStatement;

.field public final х:Z


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;Lׅ/sx1;JZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/du;->B:Lׅ/sx1;

    .line 7
    .line 8
    iput-wide p3, p0, Lׅ/du;->А:J

    .line 9
    .line 10
    iput-boolean p5, p0, Lׅ/du;->A:Z

    .line 11
    .line 12
    iput-boolean p6, p0, Lׅ/du;->х:Z

    .line 13
    .line 14
    iput-boolean p7, p0, Lׅ/du;->Х:Z

    .line 15
    .line 16
    new-instance p2, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lׅ/du;->X:Ljava/lang/Object;

    .line 22
    .line 23
    const-string p2, "UPDATE folders SET name=?, short_name=?, thumb=?, updated_at=?, parent_name=?, parent_label=?, parent_id=?, dir_modified_at=?, sort_order=? WHERE _id=?"

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iput-object p2, p0, Lׅ/du;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 30
    .line 31
    const-string p2, "INSERT INTO folders (name, short_name, path, sort_path, updated_at, is_cue, created_at, shuffle_order, sort_order) VALUES (?, ?, ?, ?, ?, 0, ?, ABS(MAX(-9223372036854775807, RANDOM())), ?)"

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iput-object p2, p0, Lׅ/du;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 38
    .line 39
    const-string p2, "UPDATE folders SET updated_at=?, name=?, short_name=?, parent_name=?, parent_label=?, parent_id=?, sort_order=? WHERE _id=?"

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iput-object p2, p0, Lׅ/du;->у:Landroid/database/sqlite/SQLiteStatement;

    .line 46
    .line 47
    const-string p2, "SELECT changes()"

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    iput-object p2, p0, Lׅ/du;->К:Landroid/database/sqlite/SQLiteStatement;

    .line 54
    .line 55
    const-string p2, "INSERT INTO folder_files (folder_id, file_path, name, updated_at, file_type, track_number, track_number_alt, name_without_number, file_created_at, created_at, title_tag, url, shuffle_order) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    iput-object p2, p0, Lׅ/du;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 62
    .line 63
    const-string p2, "DELETE FROM folder_files WHERE folder_id=? AND updated_at<?"

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    iput-object p2, p0, Lׅ/du;->Н:Landroid/database/sqlite/SQLiteStatement;

    .line 70
    .line 71
    const-string p2, "SELECT _id FROM folder_files WHERE folder_id=? ORDER BY _id"

    .line 72
    .line 73
    iput-object p2, p0, Lׅ/du;->H:Ljava/lang/String;

    .line 74
    .line 75
    const-string p2, "DELETE FROM folder_files WHERE _id=?"

    .line 76
    .line 77
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iput-object p2, p0, Lׅ/du;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 82
    .line 83
    const-string p2, "SELECT IFNULL(group_concat(_id) || \'|\' || sum(((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR (file_created_at IS NOT ?) OR (url IS NOT ?)), \'\') FROM folder_files WHERE folder_id=? AND name=? COLLATE NOCASE"

    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    iput-object p2, p0, Lׅ/du;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 90
    .line 91
    const-string p2, "SELECT IFNULL(group_concat(_id) || \'|\' || sum(((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR (file_created_at IS NOT ?) OR (url IS NOT ?)) || \'|\' || sum(((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR (file_created_at IS NOT ?)), \'\') FROM folder_files WHERE folder_id=? AND name=? COLLATE NOCASE"

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iput-object p2, p0, Lׅ/du;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 98
    .line 99
    const-string p2, "SELECT IFNULL(group_concat(_id) || \'|\' || sum(((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR (file_created_at IS NOT ?) OR (url IS NOT ?) OR (name_without_number IS NOT ?) OR (title_tag IS NOT ?) OR (track_number IS NOT ?) OR (track_number_alt IS NOT ?)), \'\') FROM folder_files WHERE folder_id=? AND name=? COLLATE NOCASE"

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iput-object p2, p0, Lׅ/du;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 106
    .line 107
    const-string p2, "SELECT IFNULL(group_concat(_id) || \'|\' || sum(((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR (file_created_at IS NOT ?) OR (url IS NOT ?) OR (name_without_number IS NOT ?) OR (title_tag IS NOT ?) OR (track_number IS NOT ?) OR (track_number_alt IS NOT ?)) || \'|\' || sum(((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR (file_created_at IS NOT ?)), \'\') FROM folder_files WHERE folder_id=? AND name=? COLLATE NOCASE"

    .line 108
    .line 109
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    iput-object p2, p0, Lׅ/du;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 114
    .line 115
    const-string p2, "UPDATE folder_files SET updated_at=?, file_type=(CASE WHEN file_created_at IS NOT ? OR tag_status = 0 OR file_type IS NULL OR file_type < 0 THEN ? ELSE file_type END), file_created_at=?, tag_status=(CASE WHEN file_created_at IS NOT ? THEN 0 ELSE tag_status END), url=?  WHERE folder_id=? AND name=? COLLATE NOCASE AND (((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR file_created_at IS NOT ? OR url IS NOT ?)"

    .line 116
    .line 117
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iput-object p2, p0, Lׅ/du;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 122
    .line 123
    const-string p2, "UPDATE folder_files SET name_without_number=?, title_tag=?, track_number=?, track_number_alt=?, updated_at=?, file_type=(CASE WHEN file_created_at IS NOT ? OR tag_status = 0 OR file_type IS NULL OR file_type < 0 THEN ? ELSE file_type END), file_created_at=?, tag_status=(CASE WHEN file_created_at IS NOT ? THEN 0 ELSE tag_status END), url=?  WHERE folder_id=? AND name=? COLLATE NOCASE AND (name_without_number IS NOT ? OR title_tag IS NOT ? OR track_number IS NOT ? OR track_number_alt IS NOT ? OR ((tag_status = 0 OR file_type IS NULL OR file_type < 0) AND file_type IS NOT ?) OR file_created_at IS NOT ? OR url IS NOT ?)"

    .line 124
    .line 125
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    iput-object p2, p0, Lׅ/du;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 130
    .line 131
    const-string p2, "UPDATE folder_files SET name_without_number=?, title_tag=?, track_number=?, track_number_alt=?, updated_at=?, file_type=?, file_created_at=?, tag_status=(CASE WHEN file_created_at != ? THEN 0 ELSE tag_status END), url=?  WHERE file_path=? COLLATE NOCASE"

    .line 132
    .line 133
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    iput-object p2, p0, Lׅ/du;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 138
    .line 139
    const-string p2, "UPDATE folders SET updated_at=? WHERE _id=?"

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    iput-object p2, p0, Lׅ/du;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 146
    .line 147
    const-string p2, "UPDATE folders SET updated_at=? WHERE _id=? AND parent_id=? AND name=? COLLATE NOCASE AND is_cue=1"

    .line 148
    .line 149
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    iput-object p2, p0, Lׅ/du;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 154
    .line 155
    const-string p2, "SELECT IFNULL((SELECT _id||\'|\'||IFNULL(virtual_folder_id,0)||\'|\'||cue_mtime||\'|\'||cue_size||\'|\'||state FROM cue_parse_states WHERE parent_folder_id=? AND cue_name=? COLLATE NOCASE), \'\')"

    .line 156
    .line 157
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    iput-object p2, p0, Lׅ/du;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 162
    .line 163
    const-string p2, "INSERT OR IGNORE INTO cue_parse_states (parent_folder_id, virtual_folder_id, cue_name, cue_mtime, cue_size, state) VALUES (?, ?, ?, ?, ?, 0)"

    .line 164
    .line 165
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    iput-object p2, p0, Lׅ/du;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 170
    .line 171
    const-string p2, "UPDATE cue_parse_states SET cue_name=?, cue_mtime=?, cue_size=?, state=0, virtual_folder_id=? WHERE _id=? AND (cue_name IS NOT ? COLLATE NOCASE OR cue_mtime IS NOT ? OR cue_size IS NOT ? OR state!=0 OR virtual_folder_id IS NOT ?)"

    .line 172
    .line 173
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    iput-object p2, p0, Lׅ/du;->a:Landroid/database/sqlite/SQLiteStatement;

    .line 178
    .line 179
    const-string p2, "DELETE FROM cue_parse_states WHERE _id=?"

    .line 180
    .line 181
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    iput-object p2, p0, Lׅ/du;->b:Landroid/database/sqlite/SQLiteStatement;

    .line 186
    .line 187
    const-string p2, "SELECT _id, IFNULL(virtual_folder_id,0) FROM cue_parse_states WHERE parent_folder_id=? ORDER BY _id"

    .line 188
    .line 189
    iput-object p2, p0, Lׅ/du;->d:Ljava/lang/String;

    .line 190
    .line 191
    const-string p2, "SELECT _id, cue_name, cue_mtime, cue_size, IFNULL(virtual_folder_id,0) FROM cue_parse_states WHERE parent_folder_id=? AND state=3"

    .line 192
    .line 193
    iput-object p2, p0, Lׅ/du;->e:Ljava/lang/String;

    .line 194
    .line 195
    const-string p2, "SELECT IFNULL((SELECT _id FROM folders WHERE parent_id=? AND name=? COLLATE NOCASE AND is_cue=1 LIMIT 1), 0)"

    .line 196
    .line 197
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    iput-object p2, p0, Lׅ/du;->f:Landroid/database/sqlite/SQLiteStatement;

    .line 202
    .line 203
    const-string p2, "UPDATE folder_files SET cue_folder_id=NULL WHERE cue_folder_id=? AND folder_id=?"

    .line 204
    .line 205
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    iput-object p2, p0, Lׅ/du;->g:Landroid/database/sqlite/SQLiteStatement;

    .line 210
    .line 211
    const-string p2, "DELETE FROM folders WHERE _id=?"

    .line 212
    .line 213
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    iput-object p2, p0, Lׅ/du;->h:Landroid/database/sqlite/SQLiteStatement;

    .line 218
    .line 219
    const-string p2, "INSERT INTO folders (name, short_name, path, sort_path, dir_modified_at, updated_at, is_cue, num_files, num_all_files, parent_name, parent_label, parent_id, created_at, shuffle_order) VALUES (?, ?, ?, ?, ?, ?, 1, 0, 0, ?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 220
    .line 221
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    iput-object p2, p0, Lׅ/du;->i:Landroid/database/sqlite/SQLiteStatement;

    .line 226
    .line 227
    const-string p2, "DELETE FROM folders WHERE is_cue=1 AND parent_id=? AND updated_at<? AND updated_at!=-1"

    .line 228
    .line 229
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    iput-object p2, p0, Lׅ/du;->j:Landroid/database/sqlite/SQLiteStatement;

    .line 234
    .line 235
    new-instance p2, Ljava/util/HashSet;

    .line 236
    .line 237
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 238
    .line 239
    .line 240
    const-string p3, "SELECT DISTINCT parent_folder_id FROM cue_parse_states"

    .line 241
    .line 242
    const/4 p4, 0x0

    .line 243
    invoke-virtual {p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    :goto_0
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 248
    .line 249
    .line 250
    move-result p3

    .line 251
    if-eqz p3, :cond_0

    .line 252
    .line 253
    const/4 p3, 0x0

    .line 254
    invoke-interface {p1, p3}, Landroid/database/Cursor;->getLong(I)J

    .line 255
    .line 256
    .line 257
    move-result-wide p3

    .line 258
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 259
    .line 260
    .line 261
    move-result-object p3

    .line 262
    invoke-virtual {p2, p3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 263
    .line 264
    .line 265
    goto :goto_0

    .line 266
    :catchall_0
    move-exception p2

    .line 267
    goto/16 :goto_1

    .line 268
    .line 269
    :cond_0
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 270
    .line 271
    .line 272
    iput-object p2, p0, Lׅ/du;->k:Ljava/util/HashSet;

    .line 273
    .line 274
    iget-object p1, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 275
    .line 276
    const-string p2, "playlists.file_mtime"

    .line 277
    .line 278
    invoke-static {p2}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p3

    .line 282
    new-instance p4, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    const-string p5, "INSERT INTO playlists (playlist, playlist_path, "

    .line 285
    .line 286
    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    const-string p3, ", created_at, updated_at, shuffle_order) VALUES (?, ?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 293
    .line 294
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p3

    .line 301
    invoke-virtual {p1, p3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    iput-object p1, p0, Lׅ/du;->l:Landroid/database/sqlite/SQLiteStatement;

    .line 306
    .line 307
    iget-object p1, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 308
    .line 309
    invoke-static {p2}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object p3

    .line 313
    invoke-static {p2}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    new-instance p4, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    const-string p5, "UPDATE playlists SET playlist=?, updated_at=?, "

    .line 320
    .line 321
    invoke-direct {p4, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string p3, "=CASE WHEN ?3>0 THEN ?3 ELSE "

    .line 328
    .line 329
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    const-string p2, " END WHERE playlist_path=?4 COLLATE NOCASE"

    .line 336
    .line 337
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object p2

    .line 344
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    iput-object p1, p0, Lׅ/du;->m:Landroid/database/sqlite/SQLiteStatement;

    .line 349
    .line 350
    iget-object p1, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 351
    .line 352
    const-string p2, "DELETE FROM folder_files WHERE folder_id IN (SELECT _id FROM folders WHERE path LIKE ? ESCAPE \'\\\' COLLATE NOCASE AND is_cue=0)"

    .line 353
    .line 354
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    iput-object p1, p0, Lׅ/du;->n:Landroid/database/sqlite/SQLiteStatement;

    .line 359
    .line 360
    iget-object p1, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 361
    .line 362
    const-string p2, "DELETE FROM folders WHERE path LIKE ? ESCAPE \'\\\' COLLATE NOCASE AND is_cue=0"

    .line 363
    .line 364
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 365
    .line 366
    .line 367
    move-result-object p1

    .line 368
    iput-object p1, p0, Lׅ/du;->q:Landroid/database/sqlite/SQLiteStatement;

    .line 369
    .line 370
    new-instance p1, Ljava/util/HashMap;

    .line 371
    .line 372
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 373
    .line 374
    .line 375
    iput-object p1, p0, Lׅ/du;->r:Ljava/util/HashMap;

    .line 376
    .line 377
    new-instance p1, Lׅ/xu1;

    .line 378
    .line 379
    const-class p2, Lׅ/zt;

    .line 380
    .line 381
    const/16 p3, 0x7d0

    .line 382
    .line 383
    invoke-direct {p1, p3, p2}, Lׅ/xu1;-><init>(ILjava/lang/Class;)V

    .line 384
    .line 385
    .line 386
    iput-object p1, p0, Lׅ/du;->s:Lׅ/xu1;

    .line 387
    .line 388
    new-instance p1, Lׅ/xu1;

    .line 389
    .line 390
    const-class p2, Lׅ/v30;

    .line 391
    .line 392
    invoke-direct {p1, p3, p2}, Lׅ/xu1;-><init>(ILjava/lang/Class;)V

    .line 393
    .line 394
    .line 395
    iput-object p1, p0, Lׅ/du;->t:Lׅ/xu1;

    .line 396
    .line 397
    new-instance p1, Lׅ/xu1;

    .line 398
    .line 399
    const-class p2, Lׅ/r51;

    .line 400
    .line 401
    invoke-direct {p1, p3, p2}, Lׅ/xu1;-><init>(ILjava/lang/Class;)V

    .line 402
    .line 403
    .line 404
    iput-object p1, p0, Lׅ/du;->u:Lׅ/xu1;

    .line 405
    .line 406
    new-instance p1, Lׅ/xu1;

    .line 407
    .line 408
    const-class p2, Lׅ/tp;

    .line 409
    .line 410
    const/16 p3, 0xc8

    .line 411
    .line 412
    invoke-direct {p1, p3, p2}, Lׅ/xu1;-><init>(ILjava/lang/Class;)V

    .line 413
    .line 414
    .line 415
    iput-object p1, p0, Lׅ/du;->v:Lׅ/xu1;

    .line 416
    .line 417
    new-instance p1, Lׅ/xu1;

    .line 418
    .line 419
    const-class p2, Lׅ/i41;

    .line 420
    .line 421
    invoke-direct {p1, p3, p2}, Lׅ/xu1;-><init>(ILjava/lang/Class;)V

    .line 422
    .line 423
    .line 424
    iput-object p1, p0, Lׅ/du;->w:Lׅ/xu1;

    .line 425
    .line 426
    new-instance p1, Lׅ/xu1;

    .line 427
    .line 428
    const-class p2, Lׅ/mn0;

    .line 429
    .line 430
    invoke-direct {p1, p3, p2}, Lׅ/xu1;-><init>(ILjava/lang/Class;)V

    .line 431
    .line 432
    .line 433
    iput-object p1, p0, Lׅ/du;->z:Lׅ/xu1;

    .line 434
    .line 435
    return-void

    .line 436
    :goto_1
    :try_start_1
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 437
    :catchall_1
    move-exception p3

    .line 438
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 439
    .line 440
    .line 441
    throw p3
.end method

.method public static A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :goto_0
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    return p1
.end method

.method public static А(Lׅ/zt;J)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-lez v2, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/zt;->O:Lׅ/dx;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lׅ/dx;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-direct {v0, v2, v1}, Lׅ/dx;-><init>(IZ)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/zt;->O:Lׅ/dx;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {v0, p1, p2}, Lׅ/dx;->В(J)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string v0, "stateId="

    .line 27
    .line 28
    invoke-static {v0, p1, p2}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method

.method public static х(Landroid/database/sqlite/SQLiteStatement;II)I
    .locals 2

    .line 1
    if-lez p2, :cond_0

    .line 2
    .line 3
    int-to-long v0, p2

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 9
    .line 10
    .line 11
    :goto_0
    add-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    return p1
.end method


# virtual methods
.method public final B(Lׅ/zt;Ljava/lang/String;JZLׅ/gk1;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lׅ/du;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Lׅ/du;->z:Lׅ/xu1;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/xu1;->y()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0, p6}, Lׅ/du;->Х(ZLׅ/gk1;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    move-object p1, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    iget-object p6, p0, Lׅ/du;->z:Lׅ/xu1;

    .line 21
    .line 22
    new-instance v2, Lׅ/mn0;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-wide v5, p3

    .line 27
    move v7, p5

    .line 28
    invoke-direct/range {v2 .. v7}, Lׅ/mn0;-><init>(Lׅ/zt;Ljava/lang/String;JZ)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p6, v2}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit v1

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v1

    .line 37
    throw p1
.end method

.method public final H(Lׅ/r51;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/r51;->В:Lׅ/zt;

    .line 6
    .line 7
    iget-object v3, v2, Lׅ/zt;->X:Lׅ/zt;

    .line 8
    .line 9
    iget-object v4, v2, Lׅ/zt;->Х:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, v2, Lׅ/zt;->X:Lׅ/zt;

    .line 12
    .line 13
    iget v6, v2, Lׅ/zt;->y:I

    .line 14
    .line 15
    iget-object v7, v2, Lׅ/zt;->х:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v2, Lׅ/zt;->A:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v2, Lׅ/zt;->А:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    iget-wide v10, v3, Lׅ/zt;->В:J

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-wide/16 v10, 0x0

    .line 27
    .line 28
    :goto_0
    iget v0, v0, Lׅ/r51;->B:I

    .line 29
    .line 30
    const-string v3, "/"

    .line 31
    .line 32
    iget-wide v13, v1, Lׅ/du;->А:J

    .line 33
    .line 34
    const/4 v15, 0x2

    .line 35
    const/4 v12, 0x1

    .line 36
    if-eq v0, v12, :cond_14

    .line 37
    .line 38
    if-eq v0, v15, :cond_2

    .line 39
    .line 40
    const/4 v15, 0x3

    .line 41
    if-eq v0, v15, :cond_1

    .line 42
    .line 43
    iget-wide v2, v2, Lׅ/zt;->В:J

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v4, "invalid TYPE_ for dirContext="

    .line 48
    .line 49
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, " "

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v2, "DirWalkerDbOps"

    .line 68
    .line 69
    invoke-static {v2, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    invoke-virtual {v1, v2}, Lׅ/du;->р(Lׅ/zt;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    iget-object v0, v1, Lׅ/du;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 78
    .line 79
    invoke-virtual {v0, v12, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 v8, 0x2

    .line 83
    invoke-virtual {v0, v8, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object v7, v2, Lׅ/zt;->у:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    iget-object v7, v2, Lׅ/zt;->у:Ljava/lang/String;

    .line 91
    .line 92
    const/4 v15, 0x3

    .line 93
    invoke-virtual {v0, v15, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :goto_1
    const/4 v7, 0x4

    .line 97
    goto :goto_2

    .line 98
    :cond_3
    const/4 v15, 0x3

    .line 99
    invoke-virtual {v0, v15}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :goto_2
    invoke-virtual {v0, v7, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 104
    .line 105
    .line 106
    if-nez v5, :cond_4

    .line 107
    .line 108
    move-object v7, v3

    .line 109
    :goto_3
    const/4 v8, 0x5

    .line 110
    goto :goto_4

    .line 111
    :cond_4
    iget-object v7, v5, Lׅ/zt;->х:Ljava/lang/String;

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :goto_4
    invoke-virtual {v0, v8, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 115
    .line 116
    .line 117
    if-eqz v4, :cond_5

    .line 118
    .line 119
    :goto_5
    const/4 v3, 0x6

    .line 120
    goto :goto_6

    .line 121
    :cond_5
    if-nez v5, :cond_6

    .line 122
    .line 123
    move-object v4, v3

    .line 124
    goto :goto_5

    .line 125
    :cond_6
    iget-object v4, v5, Lׅ/zt;->A:Ljava/lang/String;

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :goto_6
    invoke-virtual {v0, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const/4 v3, 0x7

    .line 132
    invoke-virtual {v0, v3, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 133
    .line 134
    .line 135
    iget-wide v3, v2, Lׅ/zt;->x:J

    .line 136
    .line 137
    const/16 v5, 0x8

    .line 138
    .line 139
    invoke-virtual {v0, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 140
    .line 141
    .line 142
    const/16 v3, 0x9

    .line 143
    .line 144
    if-ltz v6, :cond_7

    .line 145
    .line 146
    int-to-long v4, v6

    .line 147
    invoke-virtual {v0, v3, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 148
    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_7
    invoke-virtual {v0, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 152
    .line 153
    .line 154
    :goto_7
    const/16 v3, 0xa

    .line 155
    .line 156
    iget-wide v4, v2, Lׅ/zt;->В:J

    .line 157
    .line 158
    invoke-virtual {v0, v3, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 162
    .line 163
    .line 164
    iget v0, v2, Lׅ/zt;->B:I

    .line 165
    .line 166
    if-eqz v0, :cond_13

    .line 167
    .line 168
    invoke-static {v9}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_8

    .line 173
    .line 174
    iget-wide v3, v2, Lׅ/zt;->В:J

    .line 175
    .line 176
    iget-object v0, v1, Lׅ/du;->Н:Landroid/database/sqlite/SQLiteStatement;

    .line 177
    .line 178
    invoke-virtual {v0, v12, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 179
    .line 180
    .line 181
    const/4 v8, 0x2

    .line 182
    invoke-virtual {v0, v8, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    goto/16 :goto_b

    .line 190
    .line 191
    :cond_8
    iget-object v0, v2, Lׅ/zt;->О:Lׅ/dx;

    .line 192
    .line 193
    const/4 v3, 0x0

    .line 194
    if-eqz v0, :cond_9

    .line 195
    .line 196
    iget-object v4, v0, Lׅ/dx;->B:[J

    .line 197
    .line 198
    iget v5, v0, Lׅ/dx;->A:I

    .line 199
    .line 200
    invoke-static {v4, v3, v5}, Ljava/util/Arrays;->sort([JII)V

    .line 201
    .line 202
    .line 203
    :cond_9
    iget-wide v4, v2, Lׅ/zt;->В:J

    .line 204
    .line 205
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    filled-new-array {v4}, [Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    iget-object v5, v1, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 214
    .line 215
    iget-object v6, v1, Lׅ/du;->H:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v5, v6, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    const/4 v5, 0x0

    .line 222
    const/4 v6, 0x0

    .line 223
    :cond_a
    :goto_8
    :try_start_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 224
    .line 225
    .line 226
    move-result v7

    .line 227
    if-eqz v7, :cond_f

    .line 228
    .line 229
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 230
    .line 231
    .line 232
    move-result-wide v7

    .line 233
    if-eqz v0, :cond_b

    .line 234
    .line 235
    :goto_9
    iget v9, v0, Lׅ/dx;->A:I

    .line 236
    .line 237
    if-ge v6, v9, :cond_b

    .line 238
    .line 239
    iget-object v9, v0, Lׅ/dx;->B:[J

    .line 240
    .line 241
    aget-wide v10, v9, v6

    .line 242
    .line 243
    cmp-long v9, v10, v7

    .line 244
    .line 245
    if-gez v9, :cond_b

    .line 246
    .line 247
    add-int/lit8 v6, v6, 0x1

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :catchall_0
    move-exception v0

    .line 251
    move-object v2, v0

    .line 252
    goto :goto_c

    .line 253
    :cond_b
    if-eqz v0, :cond_d

    .line 254
    .line 255
    iget v9, v0, Lׅ/dx;->A:I

    .line 256
    .line 257
    if-ge v6, v9, :cond_d

    .line 258
    .line 259
    iget-object v9, v0, Lׅ/dx;->B:[J

    .line 260
    .line 261
    aget-wide v10, v9, v6

    .line 262
    .line 263
    cmp-long v9, v10, v7

    .line 264
    .line 265
    if-nez v9, :cond_d

    .line 266
    .line 267
    :cond_c
    add-int/2addr v6, v12

    .line 268
    iget v9, v0, Lׅ/dx;->A:I

    .line 269
    .line 270
    if-ge v6, v9, :cond_a

    .line 271
    .line 272
    iget-object v9, v0, Lׅ/dx;->B:[J

    .line 273
    .line 274
    aget-wide v10, v9, v6

    .line 275
    .line 276
    cmp-long v9, v10, v7

    .line 277
    .line 278
    if-eqz v9, :cond_c

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_d
    if-nez v5, :cond_e

    .line 282
    .line 283
    new-instance v5, Lׅ/dx;

    .line 284
    .line 285
    const/16 v9, 0x8

    .line 286
    .line 287
    invoke-direct {v5, v9, v3}, Lׅ/dx;-><init>(IZ)V

    .line 288
    .line 289
    .line 290
    :cond_e
    move-object v9, v5

    .line 291
    invoke-virtual {v5, v7, v8}, Lׅ/dx;->В(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 292
    .line 293
    .line 294
    move-object v5, v9

    .line 295
    goto :goto_8

    .line 296
    :cond_f
    invoke-interface {v4}, Ljava/io/Closeable;->close()V

    .line 297
    .line 298
    .line 299
    if-eqz v5, :cond_11

    .line 300
    .line 301
    iget v0, v5, Lׅ/dx;->A:I

    .line 302
    .line 303
    const/4 v4, 0x0

    .line 304
    :goto_a
    if-ge v3, v0, :cond_10

    .line 305
    .line 306
    iget-object v6, v5, Lׅ/dx;->B:[J

    .line 307
    .line 308
    aget-wide v7, v6, v3

    .line 309
    .line 310
    iget-object v6, v1, Lׅ/du;->Р:Landroid/database/sqlite/SQLiteStatement;

    .line 311
    .line 312
    invoke-virtual {v6, v12, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 316
    .line 317
    .line 318
    move-result v6

    .line 319
    add-int/2addr v4, v6

    .line 320
    add-int/lit8 v3, v3, 0x1

    .line 321
    .line 322
    goto :goto_a

    .line 323
    :cond_10
    move v0, v4

    .line 324
    goto :goto_b

    .line 325
    :cond_11
    const/4 v0, 0x0

    .line 326
    :goto_b
    if-lez v0, :cond_12

    .line 327
    .line 328
    iput-boolean v12, v2, Lׅ/zt;->С:Z

    .line 329
    .line 330
    :cond_12
    invoke-virtual {v1, v2}, Lׅ/du;->р(Lׅ/zt;)V

    .line 331
    .line 332
    .line 333
    iget-wide v2, v2, Lׅ/zt;->В:J

    .line 334
    .line 335
    iget-object v0, v1, Lׅ/du;->j:Landroid/database/sqlite/SQLiteStatement;

    .line 336
    .line 337
    invoke-virtual {v0, v12, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 338
    .line 339
    .line 340
    const/4 v8, 0x2

    .line 341
    invoke-virtual {v0, v8, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 345
    .line 346
    .line 347
    return-void

    .line 348
    :goto_c
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 349
    :catchall_1
    move-exception v0

    .line 350
    invoke-static {v4, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 351
    .line 352
    .line 353
    throw v0

    .line 354
    :cond_13
    return-void

    .line 355
    :cond_14
    iget-object v0, v1, Lׅ/du;->у:Landroid/database/sqlite/SQLiteStatement;

    .line 356
    .line 357
    invoke-virtual {v0, v12, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 358
    .line 359
    .line 360
    const/4 v9, 0x2

    .line 361
    invoke-virtual {v0, v9, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 362
    .line 363
    .line 364
    const/4 v15, 0x3

    .line 365
    invoke-virtual {v0, v15, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 366
    .line 367
    .line 368
    if-nez v5, :cond_15

    .line 369
    .line 370
    move-object v7, v3

    .line 371
    :goto_d
    const/4 v8, 0x4

    .line 372
    goto :goto_e

    .line 373
    :cond_15
    iget-object v7, v5, Lׅ/zt;->х:Ljava/lang/String;

    .line 374
    .line 375
    goto :goto_d

    .line 376
    :goto_e
    invoke-virtual {v0, v8, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 377
    .line 378
    .line 379
    if-eqz v4, :cond_16

    .line 380
    .line 381
    :goto_f
    const/4 v8, 0x5

    .line 382
    goto :goto_10

    .line 383
    :cond_16
    if-nez v5, :cond_17

    .line 384
    .line 385
    move-object v4, v3

    .line 386
    goto :goto_f

    .line 387
    :cond_17
    iget-object v4, v5, Lׅ/zt;->A:Ljava/lang/String;

    .line 388
    .line 389
    goto :goto_f

    .line 390
    :goto_10
    invoke-virtual {v0, v8, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const/4 v3, 0x6

    .line 394
    invoke-virtual {v0, v3, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 395
    .line 396
    .line 397
    if-ltz v6, :cond_18

    .line 398
    .line 399
    int-to-long v3, v6

    .line 400
    const/4 v5, 0x7

    .line 401
    invoke-virtual {v0, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 402
    .line 403
    .line 404
    goto :goto_11

    .line 405
    :cond_18
    const/4 v5, 0x7

    .line 406
    invoke-virtual {v0, v5}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 407
    .line 408
    .line 409
    :goto_11
    iget-wide v3, v2, Lׅ/zt;->В:J

    .line 410
    .line 411
    const/16 v5, 0x8

    .line 412
    .line 413
    invoke-virtual {v0, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v1, v2}, Lׅ/du;->р(Lׅ/zt;)V

    .line 420
    .line 421
    .line 422
    return-void
.end method

.method public final K(Lׅ/zt;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lׅ/zt;->В()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p1, Lׅ/zt;->А:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p1, Lׅ/zt;->A:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/du;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    invoke-virtual {v2, v3, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Lׅ/zt;->х:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-virtual {v2, v3, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    invoke-virtual {v2, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    invoke-virtual {v2, v0, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x5

    .line 33
    iget-wide v4, p0, Lׅ/du;->А:J

    .line 34
    .line 35
    invoke-virtual {v2, v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x6

    .line 39
    invoke-virtual {v2, v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 40
    .line 41
    .line 42
    iget v0, p1, Lׅ/zt;->y:I

    .line 43
    .line 44
    const/4 v1, 0x7

    .line 45
    if-ltz v0, :cond_1

    .line 46
    .line 47
    int-to-long v4, v0

    .line 48
    invoke-virtual {v2, v1, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {v2, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    iput-wide v0, p1, Lׅ/zt;->В:J

    .line 60
    .line 61
    iget-object p1, p1, Lׅ/zt;->X:Lׅ/zt;

    .line 62
    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    iget-boolean v2, p0, Lׅ/du;->A:Z

    .line 66
    .line 67
    if-eqz v2, :cond_3

    .line 68
    .line 69
    iget v2, p1, Lׅ/zt;->B:I

    .line 70
    .line 71
    if-ne v2, v3, :cond_3

    .line 72
    .line 73
    iget-boolean v2, p1, Lׅ/zt;->р:Z

    .line 74
    .line 75
    if-nez v2, :cond_3

    .line 76
    .line 77
    iget-object v2, p1, Lׅ/zt;->o:Lׅ/dx;

    .line 78
    .line 79
    if-nez v2, :cond_2

    .line 80
    .line 81
    new-instance v2, Lׅ/dx;

    .line 82
    .line 83
    const/16 v3, 0x8

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-direct {v2, v3, v4}, Lׅ/dx;-><init>(IZ)V

    .line 87
    .line 88
    .line 89
    iput-object v2, p1, Lׅ/zt;->o:Lׅ/dx;

    .line 90
    .line 91
    :cond_2
    invoke-virtual {v2, v0, v1}, Lׅ/dx;->В(J)V

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_1
    return-void
.end method

.method public final P(Ljava/lang/String;J)Lׅ/wp;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/du;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    move-wide/from16 v3, p2

    .line 7
    .line 8
    invoke-virtual {v1, v2, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    move-object/from16 v4, p1

    .line 13
    .line 14
    invoke-virtual {v1, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    const-string v1, ""

    .line 24
    .line 25
    :cond_0
    move-object v3, v1

    .line 26
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    return-object v1

    .line 34
    :cond_1
    const/4 v1, 0x6

    .line 35
    const/16 v4, 0x7c

    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    invoke-static {v3, v4, v10, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    const-string v1, "Unexpected CUE state lookup result="

    .line 43
    .line 44
    if-lez v5, :cond_8

    .line 45
    .line 46
    add-int/lit8 v11, v5, 0x1

    .line 47
    .line 48
    const/4 v6, 0x4

    .line 49
    invoke-static {v3, v4, v11, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    if-le v12, v11, :cond_7

    .line 54
    .line 55
    add-int/lit8 v13, v12, 0x1

    .line 56
    .line 57
    invoke-static {v3, v4, v13, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 58
    .line 59
    .line 60
    move-result v14

    .line 61
    if-le v14, v13, :cond_6

    .line 62
    .line 63
    add-int/lit8 v15, v14, 0x1

    .line 64
    .line 65
    invoke-static {v3, v4, v15, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-le v7, v15, :cond_5

    .line 70
    .line 71
    invoke-static {v3}, Lkotlin/text/StringsKt;->H(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eq v7, v8, :cond_5

    .line 76
    .line 77
    add-int/lit8 v8, v7, 0x1

    .line 78
    .line 79
    invoke-static {v3, v4, v8, v6}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-gez v4, :cond_5

    .line 84
    .line 85
    move v4, v7

    .line 86
    move v6, v8

    .line 87
    const-wide/high16 v7, -0x8000000000000000L

    .line 88
    .line 89
    const/4 v9, 0x0

    .line 90
    move/from16 v16, v4

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    move/from16 v17, v6

    .line 94
    .line 95
    const/16 v6, 0xa

    .line 96
    .line 97
    invoke-static/range {v3 .. v9}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 98
    .line 99
    .line 100
    move-result-wide v19

    .line 101
    sub-int/2addr v12, v5

    .line 102
    add-int/lit8 v5, v12, -0x1

    .line 103
    .line 104
    move v4, v11

    .line 105
    invoke-static/range {v3 .. v9}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 106
    .line 107
    .line 108
    move-result-wide v21

    .line 109
    sub-int v5, v14, v13

    .line 110
    .line 111
    move v4, v13

    .line 112
    invoke-static/range {v3 .. v9}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 113
    .line 114
    .line 115
    move-result-wide v23

    .line 116
    move v12, v4

    .line 117
    move v11, v5

    .line 118
    sub-int v7, v16, v14

    .line 119
    .line 120
    add-int/lit8 v5, v7, -0x1

    .line 121
    .line 122
    const-wide/high16 v7, -0x8000000000000000L

    .line 123
    .line 124
    move v4, v15

    .line 125
    invoke-static/range {v3 .. v9}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 126
    .line 127
    .line 128
    move-result-wide v25

    .line 129
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    sub-int v4, v4, v16

    .line 134
    .line 135
    add-int/lit8 v5, v4, -0x1

    .line 136
    .line 137
    move/from16 v4, v17

    .line 138
    .line 139
    invoke-static/range {v3 .. v9}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 140
    .line 141
    .line 142
    move-result-wide v4

    .line 143
    const-wide/high16 v6, -0x8000000000000000L

    .line 144
    .line 145
    cmp-long v8, v23, v6

    .line 146
    .line 147
    if-nez v8, :cond_2

    .line 148
    .line 149
    const/16 v6, 0x14

    .line 150
    .line 151
    if-ne v11, v6, :cond_3

    .line 152
    .line 153
    const-string v7, "-9223372036854775808"

    .line 154
    .line 155
    invoke-static {v3, v12, v7, v10, v6}, Lkotlin/text/StringsKt;->C(Ljava/lang/String;ILjava/lang/String;II)Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-nez v6, :cond_2

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_2
    const/4 v2, 0x0

    .line 163
    :cond_3
    :goto_0
    const-wide/16 v6, 0x0

    .line 164
    .line 165
    cmp-long v8, v19, v6

    .line 166
    .line 167
    if-lez v8, :cond_4

    .line 168
    .line 169
    cmp-long v8, v21, v6

    .line 170
    .line 171
    if-ltz v8, :cond_4

    .line 172
    .line 173
    if-nez v2, :cond_4

    .line 174
    .line 175
    cmp-long v2, v25, v6

    .line 176
    .line 177
    if-ltz v2, :cond_4

    .line 178
    .line 179
    cmp-long v2, v6, v4

    .line 180
    .line 181
    if-gtz v2, :cond_4

    .line 182
    .line 183
    const-wide/16 v6, 0x4

    .line 184
    .line 185
    cmp-long v2, v4, v6

    .line 186
    .line 187
    if-gez v2, :cond_4

    .line 188
    .line 189
    new-instance v18, Lׅ/wp;

    .line 190
    .line 191
    long-to-int v1, v4

    .line 192
    move/from16 v27, v1

    .line 193
    .line 194
    invoke-direct/range {v18 .. v27}, Lׅ/wp;-><init>(JJJJI)V

    .line 195
    .line 196
    .line 197
    return-object v18

    .line 198
    :cond_4
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 199
    .line 200
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v2

    .line 208
    :cond_5
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 209
    .line 210
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v2

    .line 218
    :cond_6
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 219
    .line 220
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v2

    .line 228
    :cond_7
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 229
    .line 230
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw v2

    .line 238
    :cond_8
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 239
    .line 240
    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v2
.end method

.method public final X(JJLjava/lang/String;Lׅ/zt;)J
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v3, p5

    .line 6
    .line 7
    move-object/from16 v4, p6

    .line 8
    .line 9
    iget-wide v5, v4, Lׅ/zt;->В:J

    .line 10
    .line 11
    iget-object v7, v4, Lׅ/zt;->А:Ljava/lang/String;

    .line 12
    .line 13
    const-wide/16 v8, 0x0

    .line 14
    .line 15
    cmp-long v10, v5, v8

    .line 16
    .line 17
    if-eqz v10, :cond_3

    .line 18
    .line 19
    const-wide/16 v10, -0x1

    .line 20
    .line 21
    iget-object v12, v0, Lׅ/du;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    const/4 v13, 0x4

    .line 24
    const/4 v14, 0x3

    .line 25
    const/4 v15, 0x2

    .line 26
    move-wide/from16 v16, v8

    .line 27
    .line 28
    const/4 v8, 0x1

    .line 29
    cmp-long v9, v1, v16

    .line 30
    .line 31
    if-lez v9, :cond_0

    .line 32
    .line 33
    invoke-virtual {v12, v8, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v12, v15, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v12, v14, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v12, v13, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    if-ne v9, v8, :cond_0

    .line 50
    .line 51
    return-wide v1

    .line 52
    :cond_0
    iget-object v1, v0, Lׅ/du;->f:Landroid/database/sqlite/SQLiteStatement;

    .line 53
    .line 54
    invoke-virtual {v1, v8, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v15, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 61
    .line 62
    .line 63
    move-result-wide v1

    .line 64
    cmp-long v9, v1, v16

    .line 65
    .line 66
    if-lez v9, :cond_1

    .line 67
    .line 68
    invoke-virtual {v12, v8, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v12, v15, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v12, v14, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v12, v13, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-ne v9, v8, :cond_1

    .line 85
    .line 86
    return-wide v1

    .line 87
    :cond_1
    iget-object v1, v0, Lׅ/du;->i:Landroid/database/sqlite/SQLiteStatement;

    .line 88
    .line 89
    invoke-virtual {v1, v8, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v15, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v14, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v1, v13, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const/4 v2, 0x5

    .line 117
    move-wide/from16 v8, p1

    .line 118
    .line 119
    invoke-virtual {v1, v2, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 120
    .line 121
    .line 122
    const/4 v2, 0x6

    .line 123
    iget-wide v8, v0, Lׅ/du;->А:J

    .line 124
    .line 125
    invoke-virtual {v1, v2, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 126
    .line 127
    .line 128
    invoke-static {v7}, Lׅ/vp0;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const/4 v10, 0x7

    .line 133
    invoke-virtual {v1, v10, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v2, v4, Lׅ/zt;->A:Ljava/lang/String;

    .line 137
    .line 138
    const/16 v4, 0x8

    .line 139
    .line 140
    invoke-virtual {v1, v4, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const/16 v2, 0x9

    .line 144
    .line 145
    invoke-virtual {v1, v2, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 146
    .line 147
    .line 148
    const/16 v2, 0xa

    .line 149
    .line 150
    invoke-virtual {v1, v2, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 154
    .line 155
    .line 156
    move-result-wide v1

    .line 157
    cmp-long v4, v1, v16

    .line 158
    .line 159
    if-lez v4, :cond_2

    .line 160
    .line 161
    return-wide v1

    .line 162
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 163
    .line 164
    const-string v2, "Failed to insert CUE folder for "

    .line 165
    .line 166
    invoke-static {v2, v7, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v1

    .line 174
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 175
    .line 176
    const-string v2, "No parent ID for "

    .line 177
    .line 178
    invoke-static {v2, v7, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v1
.end method

.method public final p(JLjava/lang/String;JJJ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/du;->a:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-virtual {v0, v1, p4, p5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-virtual {v0, v1, p6, p7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    invoke-virtual {v0, v1, p8, p9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    invoke-virtual {v0, v1, p1, p2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x6

    .line 24
    invoke-virtual {v0, p1, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x7

    .line 28
    invoke-virtual {v0, p1, p4, p5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 29
    .line 30
    .line 31
    const/16 p1, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, p1, p6, p7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 34
    .line 35
    .line 36
    const/16 p1, 0x9

    .line 37
    .line 38
    invoke-virtual {v0, p1, p8, p9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final x()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/du;->u:Lׅ/xu1;

    .line 2
    .line 3
    iget v1, v0, Lׅ/bx;->A:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    .line 8
    iget-object v3, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 9
    .line 10
    aget-object v3, v3, v2

    .line 11
    .line 12
    check-cast v3, Lׅ/r51;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-object v3, v3, Lׅ/r51;->В:Lׅ/zt;

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    iput-object v4, v3, Lׅ/zt;->О:Lׅ/dx;

    .line 22
    .line 23
    iput-object v4, v3, Lׅ/zt;->O:Lׅ/dx;

    .line 24
    .line 25
    iput-object v4, v3, Lׅ/zt;->о:Lׅ/dx;

    .line 26
    .line 27
    iput-object v4, v3, Lׅ/zt;->o:Lׅ/dx;

    .line 28
    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v1, p0, Lׅ/du;->s:Lׅ/xu1;

    .line 33
    .line 34
    invoke-virtual {v1}, Lׅ/bx;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lׅ/du;->t:Lׅ/xu1;

    .line 38
    .line 39
    invoke-virtual {v1}, Lׅ/bx;->clear()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/bx;->clear()V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lׅ/du;->v:Lׅ/xu1;

    .line 46
    .line 47
    invoke-virtual {v0}, Lׅ/bx;->clear()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lׅ/du;->w:Lׅ/xu1;

    .line 51
    .line 52
    invoke-virtual {v0}, Lׅ/bx;->clear()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lׅ/du;->z:Lׅ/xu1;

    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/bx;->clear()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final y(Lׅ/tp;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    iget-object v3, v7, Lׅ/tp;->Х:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v3, :cond_17

    .line 8
    .line 9
    iget-object v6, v7, Lׅ/tp;->В:Lׅ/zt;

    .line 10
    .line 11
    iget-boolean v1, v7, Lׅ/tp;->X:Z

    .line 12
    .line 13
    const/4 v8, 0x2

    .line 14
    const/4 v9, 0x1

    .line 15
    if-nez v1, :cond_7

    .line 16
    .line 17
    iput-boolean v9, v7, Lׅ/tp;->X:Z

    .line 18
    .line 19
    iget-object v1, v6, Lׅ/zt;->C:Ljava/util/ArrayList;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v6, Lׅ/zt;->C:Ljava/util/ArrayList;

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x0

    .line 36
    :goto_0
    if-ge v5, v4, :cond_6

    .line 37
    .line 38
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v10

    .line 42
    add-int/lit8 v5, v5, 0x1

    .line 43
    .line 44
    check-cast v10, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v11

    .line 50
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v12

    .line 54
    if-eq v11, v12, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v11

    .line 61
    const/4 v12, 0x0

    .line 62
    :goto_1
    if-ge v12, v11, :cond_5

    .line 63
    .line 64
    invoke-virtual {v10, v12}, Ljava/lang/String;->charAt(I)C

    .line 65
    .line 66
    .line 67
    move-result v13

    .line 68
    invoke-virtual {v3, v12}, Ljava/lang/String;->charAt(I)C

    .line 69
    .line 70
    .line 71
    move-result v14

    .line 72
    if-eq v13, v14, :cond_4

    .line 73
    .line 74
    const/16 v15, 0x5b

    .line 75
    .line 76
    const/16 v2, 0x41

    .line 77
    .line 78
    if-gt v2, v13, :cond_2

    .line 79
    .line 80
    if-ge v13, v15, :cond_2

    .line 81
    .line 82
    add-int/lit8 v13, v13, 0x20

    .line 83
    .line 84
    :cond_2
    if-gt v2, v14, :cond_3

    .line 85
    .line 86
    if-ge v14, v15, :cond_3

    .line 87
    .line 88
    add-int/lit8 v14, v14, 0x20

    .line 89
    .line 90
    :cond_3
    if-eq v13, v14, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    add-int/lit8 v12, v12, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    const/4 v1, 0x0

    .line 97
    goto :goto_3

    .line 98
    :cond_6
    :goto_2
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    :goto_3
    xor-int/2addr v1, v9

    .line 103
    iput-boolean v1, v7, Lׅ/tp;->x:Z

    .line 104
    .line 105
    :cond_7
    iget-boolean v1, v7, Lׅ/tp;->x:Z

    .line 106
    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    goto/16 :goto_8

    .line 110
    .line 111
    :cond_8
    iget-wide v10, v6, Lׅ/zt;->В:J

    .line 112
    .line 113
    const-wide/16 v12, 0x0

    .line 114
    .line 115
    cmp-long v1, v10, v12

    .line 116
    .line 117
    if-eqz v1, :cond_16

    .line 118
    .line 119
    invoke-virtual {v0, v3, v10, v11}, Lׅ/du;->P(Ljava/lang/String;J)Lׅ/wp;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    if-eqz v14, :cond_9

    .line 124
    .line 125
    iget-wide v1, v14, Lׅ/wp;->В:J

    .line 126
    .line 127
    invoke-static {v6, v1, v2}, Lׅ/du;->А(Lׅ/zt;J)V

    .line 128
    .line 129
    .line 130
    :cond_9
    const/4 v15, 0x3

    .line 131
    if-eqz v14, :cond_11

    .line 132
    .line 133
    iget-wide v1, v6, Lׅ/zt;->x:J

    .line 134
    .line 135
    cmp-long v4, v1, v12

    .line 136
    .line 137
    if-lez v4, :cond_a

    .line 138
    .line 139
    iget v1, v6, Lׅ/zt;->B:I

    .line 140
    .line 141
    if-eq v1, v9, :cond_a

    .line 142
    .line 143
    const/4 v2, 0x1

    .line 144
    goto :goto_4

    .line 145
    :cond_a
    const/4 v2, 0x0

    .line 146
    :goto_4
    iget v1, v14, Lׅ/wp;->х:I

    .line 147
    .line 148
    iget-wide v4, v14, Lׅ/wp;->А:J

    .line 149
    .line 150
    iget-wide v8, v14, Lׅ/wp;->A:J

    .line 151
    .line 152
    iget-wide v10, v7, Lׅ/tp;->A:J

    .line 153
    .line 154
    move-wide/from16 v16, v12

    .line 155
    .line 156
    iget-wide v12, v7, Lׅ/tp;->х:J

    .line 157
    .line 158
    if-nez v1, :cond_b

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_b
    cmp-long v18, v4, v16

    .line 162
    .line 163
    if-ltz v18, :cond_f

    .line 164
    .line 165
    cmp-long v18, v8, v12

    .line 166
    .line 167
    if-eqz v18, :cond_c

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_c
    cmp-long v8, v10, v16

    .line 171
    .line 172
    if-lez v8, :cond_d

    .line 173
    .line 174
    cmp-long v8, v4, v10

    .line 175
    .line 176
    if-eqz v8, :cond_d

    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_d
    iget-boolean v4, v0, Lׅ/du;->Х:Z

    .line 180
    .line 181
    if-eqz v4, :cond_e

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_e
    if-ne v1, v15, :cond_14

    .line 185
    .line 186
    if-eqz v2, :cond_14

    .line 187
    .line 188
    :cond_f
    :goto_5
    iget-wide v1, v7, Lׅ/tp;->А:J

    .line 189
    .line 190
    cmp-long v4, v1, v16

    .line 191
    .line 192
    if-nez v4, :cond_10

    .line 193
    .line 194
    iget-wide v1, v14, Lׅ/wp;->B:J

    .line 195
    .line 196
    cmp-long v4, v1, v16

    .line 197
    .line 198
    if-lez v4, :cond_10

    .line 199
    .line 200
    iput-wide v1, v7, Lׅ/tp;->А:J

    .line 201
    .line 202
    :cond_10
    move-object v5, v3

    .line 203
    iget-wide v3, v7, Lׅ/tp;->А:J

    .line 204
    .line 205
    move-wide v1, v10

    .line 206
    invoke-virtual/range {v0 .. v6}, Lׅ/du;->X(JJLjava/lang/String;Lׅ/zt;)J

    .line 207
    .line 208
    .line 209
    move-result-wide v8

    .line 210
    iput-wide v8, v7, Lׅ/tp;->А:J

    .line 211
    .line 212
    iget-wide v1, v14, Lׅ/wp;->В:J

    .line 213
    .line 214
    move-object v3, v5

    .line 215
    iget-wide v4, v7, Lׅ/tp;->A:J

    .line 216
    .line 217
    iget-wide v6, v7, Lׅ/tp;->х:J

    .line 218
    .line 219
    move-object/from16 v0, p0

    .line 220
    .line 221
    invoke-virtual/range {v0 .. v9}, Lׅ/du;->p(JLjava/lang/String;JJJ)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_11
    move-object v5, v3

    .line 226
    move-wide/from16 v16, v12

    .line 227
    .line 228
    iget v1, v7, Lׅ/tp;->B:I

    .line 229
    .line 230
    if-ne v1, v9, :cond_12

    .line 231
    .line 232
    iget-wide v1, v0, Lׅ/du;->А:J

    .line 233
    .line 234
    iget-object v3, v0, Lׅ/du;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 235
    .line 236
    invoke-virtual {v3, v9, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 237
    .line 238
    .line 239
    iget-wide v1, v7, Lׅ/tp;->А:J

    .line 240
    .line 241
    invoke-virtual {v3, v8, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :cond_12
    iget-wide v1, v7, Lׅ/tp;->A:J

    .line 249
    .line 250
    iget-wide v3, v7, Lׅ/tp;->А:J

    .line 251
    .line 252
    invoke-virtual/range {v0 .. v6}, Lׅ/du;->X(JJLjava/lang/String;Lׅ/zt;)J

    .line 253
    .line 254
    .line 255
    move-result-wide v1

    .line 256
    iput-wide v1, v7, Lׅ/tp;->А:J

    .line 257
    .line 258
    iget-object v3, v0, Lׅ/du;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 259
    .line 260
    invoke-virtual {v3, v9, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3, v8, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v3, v15, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 267
    .line 268
    .line 269
    iget-wide v8, v7, Lׅ/tp;->A:J

    .line 270
    .line 271
    const/4 v4, 0x4

    .line 272
    invoke-virtual {v3, v4, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 273
    .line 274
    .line 275
    iget-wide v8, v7, Lׅ/tp;->х:J

    .line 276
    .line 277
    const/4 v4, 0x5

    .line 278
    invoke-virtual {v3, v4, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 282
    .line 283
    .line 284
    move-result-wide v19

    .line 285
    cmp-long v3, v19, v16

    .line 286
    .line 287
    if-lez v3, :cond_13

    .line 288
    .line 289
    new-instance v18, Lׅ/wp;

    .line 290
    .line 291
    iget-wide v8, v7, Lׅ/tp;->A:J

    .line 292
    .line 293
    iget-wide v12, v7, Lׅ/tp;->х:J

    .line 294
    .line 295
    const/16 v27, 0x0

    .line 296
    .line 297
    move-wide/from16 v21, v1

    .line 298
    .line 299
    move-wide/from16 v23, v8

    .line 300
    .line 301
    move-wide/from16 v25, v12

    .line 302
    .line 303
    invoke-direct/range {v18 .. v27}, Lׅ/wp;-><init>(JJJJI)V

    .line 304
    .line 305
    .line 306
    :goto_6
    move-object/from16 v1, v18

    .line 307
    .line 308
    goto :goto_7

    .line 309
    :cond_13
    move-wide/from16 v21, v1

    .line 310
    .line 311
    invoke-virtual {v0, v5, v10, v11}, Lׅ/du;->P(Ljava/lang/String;J)Lׅ/wp;

    .line 312
    .line 313
    .line 314
    move-result-object v18

    .line 315
    if-eqz v18, :cond_15

    .line 316
    .line 317
    goto :goto_6

    .line 318
    :goto_7
    iget-object v2, v0, Lׅ/du;->k:Ljava/util/HashSet;

    .line 319
    .line 320
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    iget-wide v8, v1, Lׅ/wp;->В:J

    .line 328
    .line 329
    invoke-static {v6, v8, v9}, Lׅ/du;->А(Lׅ/zt;J)V

    .line 330
    .line 331
    .line 332
    if-gtz v3, :cond_14

    .line 333
    .line 334
    iget-wide v1, v1, Lׅ/wp;->В:J

    .line 335
    .line 336
    move-object v3, v5

    .line 337
    iget-wide v4, v7, Lׅ/tp;->A:J

    .line 338
    .line 339
    iget-wide v6, v7, Lׅ/tp;->х:J

    .line 340
    .line 341
    move-wide/from16 v8, v21

    .line 342
    .line 343
    invoke-virtual/range {v0 .. v9}, Lׅ/du;->p(JLjava/lang/String;JJJ)V

    .line 344
    .line 345
    .line 346
    :cond_14
    :goto_8
    return-void

    .line 347
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 348
    .line 349
    new-instance v1, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    const-string v2, "Failed to resolve CUE state after conflict for "

    .line 352
    .line 353
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v0

    .line 367
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 368
    .line 369
    new-instance v1, Ljava/lang/StringBuilder;

    .line 370
    .line 371
    const-string v2, "No parent ID for "

    .line 372
    .line 373
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw v0

    .line 387
    :cond_17
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 388
    .line 389
    new-instance v1, Ljava/lang/StringBuilder;

    .line 390
    .line 391
    const-string v2, "No CUE name in "

    .line 392
    .line 393
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    throw v0
.end method

.method public final В(Lׅ/v30;Lׅ/gk1;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/du;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/du;->t:Lׅ/xu1;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/xu1;->y()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v1, p2}, Lׅ/du;->Х(ZLׅ/gk1;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    iget-object p2, p0, Lׅ/du;->t:Lׅ/xu1;

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit v0

    .line 27
    throw p1
.end method

.method public final К(Lׅ/mn0;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/mn0;->B:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v2}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/16 v4, 0x2e

    .line 12
    .line 13
    invoke-virtual {v2, v4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-ltz v4, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v4, ""

    .line 25
    .line 26
    :goto_0
    iget-object v5, v1, Lׅ/du;->r:Ljava/util/HashMap;

    .line 27
    .line 28
    const-string v6, "UPDATE lrc_files SET updated_at=?, mtime=?, tag_status=(CASE WHEN mtime!=? THEN 0 ELSE tag_status END) WHERE folder_path=? COLLATE NOCASE AND simple_filename=? COLLATE NOCASE AND extension=? COLLATE NOCASE"

    .line 29
    .line 30
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    check-cast v7, Landroid/database/sqlite/SQLiteStatement;

    .line 35
    .line 36
    iget-object v8, v1, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 37
    .line 38
    if-nez v7, :cond_1

    .line 39
    .line 40
    invoke-virtual {v8, v6}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v6, 0x1

    .line 51
    iget-wide v9, v1, Lׅ/du;->А:J

    .line 52
    .line 53
    invoke-virtual {v7, v6, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 54
    .line 55
    .line 56
    iget-wide v11, v0, Lׅ/mn0;->А:J

    .line 57
    .line 58
    const/4 v13, 0x2

    .line 59
    invoke-virtual {v7, v13, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 60
    .line 61
    .line 62
    const/4 v14, 0x3

    .line 63
    invoke-virtual {v7, v14, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 64
    .line 65
    .line 66
    iget-object v15, v0, Lׅ/mn0;->В:Lׅ/zt;

    .line 67
    .line 68
    iget-object v14, v15, Lׅ/zt;->А:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v15, v15, Lׅ/zt;->А:Ljava/lang/String;

    .line 71
    .line 72
    const/4 v13, 0x4

    .line 73
    invoke-virtual {v7, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const/4 v14, 0x5

    .line 77
    invoke-virtual {v7, v14, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 v14, 0x6

    .line 81
    invoke-virtual {v7, v14, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-nez v7, :cond_4

    .line 89
    .line 90
    const-string v7, "INSERT INTO lrc_files (created_at, updated_at, mtime, folder_path, simple_filename, extension, is_utf8) VALUES (?, ?, ?, ?, ?, ?, ?)"

    .line 91
    .line 92
    invoke-virtual {v5, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v16

    .line 96
    check-cast v16, Landroid/database/sqlite/SQLiteStatement;

    .line 97
    .line 98
    if-nez v16, :cond_2

    .line 99
    .line 100
    invoke-virtual {v8, v7}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    move-object/from16 v8, v16

    .line 109
    .line 110
    :goto_1
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8, v6, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 114
    .line 115
    .line 116
    const/4 v5, 0x2

    .line 117
    invoke-virtual {v8, v5, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 118
    .line 119
    .line 120
    const/4 v5, 0x3

    .line 121
    invoke-virtual {v8, v5, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8, v13, v15}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const/4 v5, 0x5

    .line 128
    invoke-virtual {v8, v5, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v8, v14, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-boolean v0, v0, Lׅ/mn0;->A:Z

    .line 135
    .line 136
    if-eqz v0, :cond_3

    .line 137
    .line 138
    const-wide/16 v3, 0x1

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    const-wide/16 v3, 0x0

    .line 142
    .line 143
    :goto_2
    const/4 v0, 0x7

    .line 144
    invoke-virtual {v8, v0, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 145
    .line 146
    .line 147
    :try_start_0
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :catch_0
    move-exception v0

    .line 152
    new-instance v3, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const-string v3, "DirWalkerDbOps"

    .line 168
    .line 169
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 170
    .line 171
    .line 172
    :cond_4
    return-void
.end method

.method public final Н(Lׅ/i41;)V
    .locals 10

    .line 1
    iget-object v0, p1, Lׅ/i41;->B:Ljava/lang/String;

    .line 2
    .line 3
    iget-wide v1, p1, Lׅ/i41;->А:J

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/i41;->В:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-lez v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    iget-object v3, p0, Lׅ/du;->m:Landroid/database/sqlite/SQLiteStatement;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    invoke-virtual {v3, v4, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v5, 0x2

    .line 25
    iget-wide v6, p0, Lׅ/du;->А:J

    .line 26
    .line 27
    invoke-virtual {v3, v5, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 28
    .line 29
    .line 30
    const/4 v8, 0x3

    .line 31
    invoke-virtual {v3, v8, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 32
    .line 33
    .line 34
    const/4 v9, 0x4

    .line 35
    invoke-virtual {v3, v9, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_2

    .line 43
    .line 44
    iget-object v3, p0, Lׅ/du;->l:Landroid/database/sqlite/SQLiteStatement;

    .line 45
    .line 46
    invoke-virtual {v3, v4, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v5, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-wide/16 v4, 0x0

    .line 53
    .line 54
    cmp-long p1, v1, v4

    .line 55
    .line 56
    if-lez p1, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move-wide v1, v6

    .line 60
    :goto_1
    invoke-virtual {v3, v8, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v9, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x5

    .line 67
    invoke-virtual {v3, p1, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 68
    .line 69
    .line 70
    :try_start_0
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :catch_0
    move-exception p1

    .line 75
    const-string v0, "DirWalkerDbOps"

    .line 76
    .line 77
    const-string v1, ""

    .line 78
    .line 79
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 80
    .line 81
    .line 82
    :cond_2
    return-void
.end method

.method public final Р(Lׅ/r51;Lׅ/gk1;)V
    .locals 9

    .line 1
    iget-object v0, p1, Lׅ/r51;->В:Lׅ/zt;

    .line 2
    .line 3
    iget p1, p1, Lׅ/r51;->B:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne p1, v1, :cond_d

    .line 7
    .line 8
    iget-boolean p1, p0, Lׅ/du;->A:Z

    .line 9
    .line 10
    if-eqz p1, :cond_d

    .line 11
    .line 12
    iget p1, v0, Lׅ/zt;->B:I

    .line 13
    .line 14
    if-eq p1, v1, :cond_0

    .line 15
    .line 16
    iget-boolean p1, v0, Lׅ/zt;->p:Z

    .line 17
    .line 18
    if-eqz p1, :cond_d

    .line 19
    .line 20
    :cond_0
    iget-object p1, v0, Lׅ/zt;->А:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p0, Lׅ/du;->B:Lׅ/sx1;

    .line 23
    .line 24
    iget-wide v2, v0, Lׅ/zt;->x:J

    .line 25
    .line 26
    invoke-virtual {v1, p1, p2, v2, v3}, Lׅ/sx1;->A(Ljava/lang/String;Lׅ/gk1;J)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    const-string p2, "DirWalkerDbOps"

    .line 33
    .line 34
    const-string v0, "deleteMissingSubFoldersFastScan not mounted, skipping deletions="

    .line 35
    .line 36
    invoke-static {v0, p1, p2}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object p1, v0, Lׅ/zt;->о:Lׅ/dx;

    .line 41
    .line 42
    iget-object p2, v0, Lׅ/zt;->o:Lׅ/dx;

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    move-object p1, p2

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iget v2, p2, Lׅ/dx;->A:I

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    :goto_0
    if-ge v3, v2, :cond_3

    .line 55
    .line 56
    iget-object v4, p2, Lׅ/dx;->B:[J

    .line 57
    .line 58
    aget-wide v5, v4, v3

    .line 59
    .line 60
    invoke-virtual {p1, v5, v6}, Lׅ/dx;->В(J)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    :goto_1
    if-eqz p1, :cond_4

    .line 67
    .line 68
    iget-object p2, p1, Lׅ/dx;->B:[J

    .line 69
    .line 70
    iget v2, p1, Lׅ/dx;->A:I

    .line 71
    .line 72
    invoke-static {p2, v1, v2}, Ljava/util/Arrays;->sort([JII)V

    .line 73
    .line 74
    .line 75
    :cond_4
    iget-wide v2, v0, Lׅ/zt;->В:J

    .line 76
    .line 77
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    filled-new-array {p2}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    iget-object v0, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 86
    .line 87
    const-string v2, "SELECT _id, path FROM folders WHERE is_cue=0 AND parent_id=? ORDER BY _id"

    .line 88
    .line 89
    invoke-virtual {v0, v2, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    const/4 v0, 0x1

    .line 94
    const/4 v2, 0x0

    .line 95
    if-eqz p2, :cond_b

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    :cond_5
    :goto_2
    :try_start_0
    invoke-interface {p2}, Landroid/database/Cursor;->moveToNext()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_a

    .line 103
    .line 104
    invoke-interface {p2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 105
    .line 106
    .line 107
    move-result-wide v4

    .line 108
    if-eqz p1, :cond_6

    .line 109
    .line 110
    :goto_3
    iget v6, p1, Lׅ/dx;->A:I

    .line 111
    .line 112
    if-ge v3, v6, :cond_6

    .line 113
    .line 114
    iget-object v6, p1, Lׅ/dx;->B:[J

    .line 115
    .line 116
    aget-wide v7, v6, v3

    .line 117
    .line 118
    cmp-long v6, v7, v4

    .line 119
    .line 120
    if-gez v6, :cond_6

    .line 121
    .line 122
    add-int/lit8 v3, v3, 0x1

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    goto :goto_4

    .line 127
    :cond_6
    if-eqz p1, :cond_8

    .line 128
    .line 129
    iget v6, p1, Lׅ/dx;->A:I

    .line 130
    .line 131
    if-ge v3, v6, :cond_8

    .line 132
    .line 133
    iget-object v6, p1, Lׅ/dx;->B:[J

    .line 134
    .line 135
    aget-wide v7, v6, v3

    .line 136
    .line 137
    cmp-long v6, v7, v4

    .line 138
    .line 139
    if-nez v6, :cond_8

    .line 140
    .line 141
    :cond_7
    add-int/2addr v3, v0

    .line 142
    iget v6, p1, Lׅ/dx;->A:I

    .line 143
    .line 144
    if-ge v3, v6, :cond_5

    .line 145
    .line 146
    iget-object v6, p1, Lׅ/dx;->B:[J

    .line 147
    .line 148
    aget-wide v7, v6, v3

    .line 149
    .line 150
    cmp-long v6, v7, v4

    .line 151
    .line 152
    if-eqz v6, :cond_7

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_8
    if-nez v2, :cond_9

    .line 156
    .line 157
    new-instance v2, Ljava/util/ArrayList;

    .line 158
    .line 159
    const/4 v4, 0x4

    .line 160
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 161
    .line 162
    .line 163
    :cond_9
    move-object v4, v2

    .line 164
    invoke-interface {p2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    .line 170
    .line 171
    move-object v2, v4

    .line 172
    goto :goto_2

    .line 173
    :cond_a
    invoke-interface {p2}, Ljava/io/Closeable;->close()V

    .line 174
    .line 175
    .line 176
    goto :goto_5

    .line 177
    :goto_4
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 178
    :catchall_1
    move-exception v0

    .line 179
    invoke-static {p2, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    throw v0

    .line 183
    :cond_b
    :goto_5
    if-nez v2, :cond_c

    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_c
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    :goto_6
    if-ge v1, p1, :cond_d

    .line 191
    .line 192
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    add-int/lit8 v1, v1, 0x1

    .line 197
    .line 198
    check-cast p2, Ljava/lang/String;

    .line 199
    .line 200
    invoke-static {p2}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    new-instance v3, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string p2, "%"

    .line 213
    .line 214
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    iget-object v3, p0, Lׅ/du;->n:Landroid/database/sqlite/SQLiteStatement;

    .line 222
    .line 223
    invoke-virtual {v3, v0, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 227
    .line 228
    .line 229
    iget-object v3, p0, Lׅ/du;->q:Landroid/database/sqlite/SQLiteStatement;

    .line 230
    .line 231
    invoke-virtual {v3, v0, p2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 235
    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_d
    :goto_7
    return-void
.end method

.method public final Х(ZLׅ/gk1;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/du;->z:Lׅ/xu1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/du;->w:Lׅ/xu1;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/du;->t:Lׅ/xu1;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/du;->v:Lׅ/xu1;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/du;->s:Lׅ/xu1;

    .line 10
    .line 11
    iget-object v5, p0, Lׅ/du;->u:Lׅ/xu1;

    .line 12
    .line 13
    const-string v6, "DirWalkerDbOps"

    .line 14
    .line 15
    iget-object v7, p0, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const-string v8, "PRAGMA synchronous=0"

    .line 20
    .line 21
    invoke-static {v7, v6, v8}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 25
    .line 26
    .line 27
    :cond_0
    :try_start_0
    iget v8, v4, Lׅ/bx;->A:I

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v10, 0x0

    .line 31
    :goto_0
    if-ge v10, v8, :cond_2

    .line 32
    .line 33
    iget-object v11, v4, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 34
    .line 35
    aget-object v11, v11, v10

    .line 36
    .line 37
    check-cast v11, Lׅ/zt;

    .line 38
    .line 39
    if-eqz v11, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v11}, Lׅ/du;->K(Lׅ/zt;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p2

    .line 46
    goto/16 :goto_8

    .line 47
    .line 48
    :cond_1
    :goto_1
    add-int/lit8 v10, v10, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget v4, v3, Lׅ/bx;->A:I

    .line 52
    .line 53
    const/4 v8, 0x0

    .line 54
    :goto_2
    if-ge v8, v4, :cond_4

    .line 55
    .line 56
    iget-object v10, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 57
    .line 58
    aget-object v10, v10, v8

    .line 59
    .line 60
    check-cast v10, Lׅ/tp;

    .line 61
    .line 62
    if-eqz v10, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0, v10}, Lׅ/du;->y(Lׅ/tp;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    add-int/lit8 v8, v8, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    iget v3, v2, Lׅ/bx;->A:I

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    :goto_3
    if-ge v4, v3, :cond_6

    .line 74
    .line 75
    iget-object v8, v2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 76
    .line 77
    aget-object v8, v8, v4

    .line 78
    .line 79
    check-cast v8, Lׅ/v30;

    .line 80
    .line 81
    if-eqz v8, :cond_5

    .line 82
    .line 83
    invoke-virtual {p0, v8}, Lׅ/du;->у(Lׅ/v30;)V

    .line 84
    .line 85
    .line 86
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    iget v2, v1, Lׅ/bx;->A:I

    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    :goto_4
    if-ge v3, v2, :cond_8

    .line 93
    .line 94
    iget-object v4, v1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 95
    .line 96
    aget-object v4, v4, v3

    .line 97
    .line 98
    check-cast v4, Lׅ/i41;

    .line 99
    .line 100
    if-eqz v4, :cond_7

    .line 101
    .line 102
    invoke-virtual {p0, v4}, Lׅ/du;->Н(Lׅ/i41;)V

    .line 103
    .line 104
    .line 105
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_8
    iget v1, v0, Lׅ/bx;->A:I

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    :goto_5
    if-ge v2, v1, :cond_a

    .line 112
    .line 113
    iget-object v3, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 114
    .line 115
    aget-object v3, v3, v2

    .line 116
    .line 117
    check-cast v3, Lׅ/mn0;

    .line 118
    .line 119
    if-eqz v3, :cond_9

    .line 120
    .line 121
    invoke-virtual {p0, v3}, Lׅ/du;->К(Lׅ/mn0;)V

    .line 122
    .line 123
    .line 124
    :cond_9
    add-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_a
    iget v0, v5, Lׅ/bx;->A:I

    .line 128
    .line 129
    const/4 v1, 0x0

    .line 130
    :goto_6
    if-ge v1, v0, :cond_c

    .line 131
    .line 132
    iget-object v2, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 133
    .line 134
    aget-object v2, v2, v1

    .line 135
    .line 136
    check-cast v2, Lׅ/r51;

    .line 137
    .line 138
    if-eqz v2, :cond_b

    .line 139
    .line 140
    invoke-virtual {p0, v2}, Lׅ/du;->H(Lׅ/r51;)V

    .line 141
    .line 142
    .line 143
    :cond_b
    add-int/lit8 v1, v1, 0x1

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :cond_c
    :goto_7
    if-ge v9, v0, :cond_e

    .line 147
    .line 148
    iget-object v1, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 149
    .line 150
    aget-object v1, v1, v9

    .line 151
    .line 152
    check-cast v1, Lׅ/r51;

    .line 153
    .line 154
    if-eqz v1, :cond_d

    .line 155
    .line 156
    invoke-virtual {p0, v1, p2}, Lׅ/du;->Р(Lׅ/r51;Lׅ/gk1;)V

    .line 157
    .line 158
    .line 159
    :cond_d
    add-int/lit8 v9, v9, 0x1

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_e
    if-eqz p1, :cond_f

    .line 163
    .line 164
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    .line 167
    :cond_f
    if-eqz p1, :cond_10

    .line 168
    .line 169
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 170
    .line 171
    .line 172
    invoke-static {v6, v7}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 173
    .line 174
    .line 175
    :cond_10
    if-eqz p1, :cond_11

    .line 176
    .line 177
    invoke-virtual {p0}, Lׅ/du;->x()V

    .line 178
    .line 179
    .line 180
    :cond_11
    return-void

    .line 181
    :goto_8
    if-eqz p1, :cond_12

    .line 182
    .line 183
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 184
    .line 185
    .line 186
    invoke-static {v6, v7}, Lׅ/s21;->D(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 187
    .line 188
    .line 189
    :cond_12
    throw p2
.end method

.method public final р(Lׅ/zt;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    iget-boolean v0, v7, Lׅ/zt;->р:Z

    .line 6
    .line 7
    if-nez v0, :cond_f

    .line 8
    .line 9
    iget-object v0, v7, Lׅ/zt;->А:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_f

    .line 16
    .line 17
    iget-wide v2, v7, Lׅ/zt;->В:J

    .line 18
    .line 19
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v2, v1, Lׅ/du;->k:Ljava/util/HashSet;

    .line 24
    .line 25
    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto/16 :goto_b

    .line 32
    .line 33
    :cond_0
    iget-object v0, v7, Lׅ/zt;->O:Lׅ/dx;

    .line 34
    .line 35
    const/4 v11, 0x0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v2, v0, Lׅ/dx;->B:[J

    .line 39
    .line 40
    iget v3, v0, Lׅ/dx;->A:I

    .line 41
    .line 42
    invoke-static {v2, v11, v3}, Ljava/util/Arrays;->sort([JII)V

    .line 43
    .line 44
    .line 45
    :cond_1
    const/4 v12, 0x2

    .line 46
    new-array v2, v12, [J

    .line 47
    .line 48
    new-array v3, v12, [J

    .line 49
    .line 50
    iget-wide v4, v7, Lׅ/zt;->В:J

    .line 51
    .line 52
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    filled-new-array {v4}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    iget-object v5, v1, Lׅ/du;->В:Landroid/database/sqlite/SQLiteDatabase;

    .line 61
    .line 62
    iget-object v6, v1, Lׅ/du;->d:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v5, v6, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const/4 v6, 0x0

    .line 69
    const/4 v8, 0x0

    .line 70
    const/4 v9, 0x0

    .line 71
    :cond_2
    :goto_0
    :try_start_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    const/4 v15, 0x1

    .line 76
    if-eqz v10, :cond_9

    .line 77
    .line 78
    invoke-interface {v4, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v16

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    :goto_1
    iget v10, v0, Lׅ/dx;->A:I

    .line 85
    .line 86
    if-ge v6, v10, :cond_3

    .line 87
    .line 88
    iget-object v10, v0, Lׅ/dx;->B:[J

    .line 89
    .line 90
    aget-wide v18, v10, v6

    .line 91
    .line 92
    cmp-long v10, v18, v16

    .line 93
    .line 94
    if-gez v10, :cond_3

    .line 95
    .line 96
    add-int/lit8 v6, v6, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    move-object v1, v0

    .line 101
    goto/16 :goto_a

    .line 102
    .line 103
    :cond_3
    if-eqz v0, :cond_5

    .line 104
    .line 105
    iget v10, v0, Lׅ/dx;->A:I

    .line 106
    .line 107
    if-ge v6, v10, :cond_5

    .line 108
    .line 109
    iget-object v10, v0, Lׅ/dx;->B:[J

    .line 110
    .line 111
    aget-wide v18, v10, v6

    .line 112
    .line 113
    cmp-long v10, v18, v16

    .line 114
    .line 115
    if-nez v10, :cond_5

    .line 116
    .line 117
    :cond_4
    add-int/2addr v6, v15

    .line 118
    iget v10, v0, Lׅ/dx;->A:I

    .line 119
    .line 120
    if-ge v6, v10, :cond_2

    .line 121
    .line 122
    iget-object v10, v0, Lׅ/dx;->B:[J

    .line 123
    .line 124
    aget-wide v13, v10, v6

    .line 125
    .line 126
    cmp-long v10, v13, v16

    .line 127
    .line 128
    if-eqz v10, :cond_4

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    array-length v10, v2

    .line 132
    const/high16 v18, 0x3fe00000    # 1.75f

    .line 133
    .line 134
    const-wide/16 v19, 0x0

    .line 135
    .line 136
    const/16 v13, 0x8

    .line 137
    .line 138
    if-ne v8, v10, :cond_6

    .line 139
    .line 140
    int-to-float v10, v8

    .line 141
    mul-float v10, v10, v18

    .line 142
    .line 143
    float-to-int v10, v10

    .line 144
    invoke-static {v13, v10}, Ljava/lang/Math;->max(II)I

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    new-array v14, v10, [J

    .line 149
    .line 150
    invoke-static {v8, v10}, Ljava/lang/Math;->min(II)I

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    invoke-static {v2, v11, v14, v11, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 155
    .line 156
    .line 157
    move-object v2, v14

    .line 158
    goto :goto_2

    .line 159
    :cond_6
    move-object v14, v2

    .line 160
    :goto_2
    add-int/lit8 v10, v8, 0x1

    .line 161
    .line 162
    aput-wide v16, v2, v8

    .line 163
    .line 164
    invoke-interface {v4, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 165
    .line 166
    .line 167
    move-result-wide v15

    .line 168
    cmp-long v2, v15, v19

    .line 169
    .line 170
    if-lez v2, :cond_8

    .line 171
    .line 172
    array-length v2, v3

    .line 173
    if-ne v9, v2, :cond_7

    .line 174
    .line 175
    int-to-float v2, v9

    .line 176
    mul-float v2, v2, v18

    .line 177
    .line 178
    float-to-int v2, v2

    .line 179
    invoke-static {v13, v2}, Ljava/lang/Math;->max(II)I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    new-array v8, v2, [J

    .line 184
    .line 185
    invoke-static {v9, v2}, Ljava/lang/Math;->min(II)I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    invoke-static {v3, v11, v8, v11, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 190
    .line 191
    .line 192
    move-object v3, v8

    .line 193
    goto :goto_3

    .line 194
    :cond_7
    move-object v8, v3

    .line 195
    :goto_3
    add-int/lit8 v2, v9, 0x1

    .line 196
    .line 197
    aput-wide v15, v3, v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 198
    .line 199
    move v9, v2

    .line 200
    move-object v3, v8

    .line 201
    :cond_8
    move v8, v10

    .line 202
    move-object v2, v14

    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_9
    const-wide/16 v19, 0x0

    .line 206
    .line 207
    invoke-interface {v4}, Ljava/io/Closeable;->close()V

    .line 208
    .line 209
    .line 210
    const/4 v0, 0x0

    .line 211
    :goto_4
    if-ge v0, v8, :cond_a

    .line 212
    .line 213
    aget-wide v13, v2, v0

    .line 214
    .line 215
    iget-object v4, v1, Lׅ/du;->b:Landroid/database/sqlite/SQLiteStatement;

    .line 216
    .line 217
    invoke-virtual {v4, v15, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 221
    .line 222
    .line 223
    add-int/lit8 v0, v0, 0x1

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_a
    const/4 v0, 0x0

    .line 227
    :goto_5
    if-ge v0, v9, :cond_b

    .line 228
    .line 229
    aget-wide v13, v3, v0

    .line 230
    .line 231
    iget-object v2, v1, Lׅ/du;->g:Landroid/database/sqlite/SQLiteStatement;

    .line 232
    .line 233
    invoke-virtual {v2, v15, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 234
    .line 235
    .line 236
    move-object v6, v3

    .line 237
    iget-wide v3, v7, Lׅ/zt;->В:J

    .line 238
    .line 239
    invoke-virtual {v2, v12, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 243
    .line 244
    .line 245
    iget-object v2, v1, Lׅ/du;->h:Landroid/database/sqlite/SQLiteStatement;

    .line 246
    .line 247
    invoke-virtual {v2, v15, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 251
    .line 252
    .line 253
    add-int/lit8 v0, v0, 0x1

    .line 254
    .line 255
    move-object v3, v6

    .line 256
    goto :goto_5

    .line 257
    :cond_b
    iget-boolean v0, v7, Lׅ/zt;->С:Z

    .line 258
    .line 259
    if-nez v0, :cond_c

    .line 260
    .line 261
    goto/16 :goto_b

    .line 262
    .line 263
    :cond_c
    iget-wide v2, v7, Lׅ/zt;->В:J

    .line 264
    .line 265
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    filled-new-array {v0}, [Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    iget-object v2, v1, Lׅ/du;->e:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v5, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 276
    .line 277
    .line 278
    move-result-object v13

    .line 279
    :goto_6
    :try_start_1
    invoke-interface {v13}, Landroid/database/Cursor;->moveToNext()Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eqz v0, :cond_e

    .line 284
    .line 285
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 286
    .line 287
    .line 288
    move-result-wide v8

    .line 289
    invoke-interface {v13, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    invoke-interface {v13, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 294
    .line 295
    .line 296
    move-result-wide v2

    .line 297
    const/4 v0, 0x3

    .line 298
    invoke-interface {v13, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 299
    .line 300
    .line 301
    move-result-wide v16

    .line 302
    const/4 v0, 0x4

    .line 303
    invoke-interface {v13, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 304
    .line 305
    .line 306
    move-result-wide v5

    .line 307
    cmp-long v0, v5, v19

    .line 308
    .line 309
    if-gtz v0, :cond_d

    .line 310
    .line 311
    iget-wide v5, v7, Lׅ/zt;->В:J

    .line 312
    .line 313
    iget-object v0, v1, Lׅ/du;->f:Landroid/database/sqlite/SQLiteStatement;

    .line 314
    .line 315
    invoke-virtual {v0, v15, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0, v12, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 322
    .line 323
    .line 324
    move-result-wide v5

    .line 325
    :cond_d
    move-wide/from16 v21, v5

    .line 326
    .line 327
    move-object v6, v4

    .line 328
    move-wide/from16 v4, v21

    .line 329
    .line 330
    goto :goto_8

    .line 331
    :goto_7
    move-object v1, v0

    .line 332
    goto :goto_9

    .line 333
    :catchall_1
    move-exception v0

    .line 334
    goto :goto_7

    .line 335
    :goto_8
    invoke-virtual/range {v1 .. v7}, Lׅ/du;->X(JJLjava/lang/String;Lׅ/zt;)J

    .line 336
    .line 337
    .line 338
    move-result-wide v4

    .line 339
    move-object/from16 v1, p0

    .line 340
    .line 341
    move-wide/from16 v21, v4

    .line 342
    .line 343
    move-object v4, v6

    .line 344
    move-wide v5, v2

    .line 345
    move-wide v2, v8

    .line 346
    move-wide/from16 v7, v16

    .line 347
    .line 348
    move-wide/from16 v9, v21

    .line 349
    .line 350
    invoke-virtual/range {v1 .. v10}, Lׅ/du;->p(JLjava/lang/String;JJJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 351
    .line 352
    .line 353
    move-object/from16 v1, p0

    .line 354
    .line 355
    move-object/from16 v7, p1

    .line 356
    .line 357
    goto :goto_6

    .line 358
    :cond_e
    invoke-interface {v13}, Ljava/io/Closeable;->close()V

    .line 359
    .line 360
    .line 361
    return-void

    .line 362
    :goto_9
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 363
    :catchall_2
    move-exception v0

    .line 364
    invoke-static {v13, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 365
    .line 366
    .line 367
    throw v0

    .line 368
    :goto_a
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 369
    :catchall_3
    move-exception v0

    .line 370
    invoke-static {v4, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 371
    .line 372
    .line 373
    throw v0

    .line 374
    :cond_f
    :goto_b
    return-void
.end method

.method public final у(Lׅ/v30;)V
    .locals 45

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/v30;->В:Lׅ/zt;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/v30;->А:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, Lׅ/v30;->y:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v5, v0, Lׅ/v30;->x:J

    .line 12
    .line 13
    iget v7, v0, Lׅ/v30;->X:I

    .line 14
    .line 15
    iget v8, v0, Lׅ/v30;->Х:I

    .line 16
    .line 17
    iget v9, v0, Lׅ/v30;->х:I

    .line 18
    .line 19
    iget-object v10, v0, Lׅ/v30;->B:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/v30;->A:Ljava/lang/String;

    .line 22
    .line 23
    iget-wide v11, v2, Lׅ/zt;->В:J

    .line 24
    .line 25
    iget v13, v2, Lׅ/zt;->B:I

    .line 26
    .line 27
    const-wide/16 v14, 0x0

    .line 28
    .line 29
    cmp-long v16, v11, v14

    .line 30
    .line 31
    if-nez v16, :cond_0

    .line 32
    .line 33
    goto/16 :goto_e

    .line 34
    .line 35
    :cond_0
    move-wide/from16 v16, v14

    .line 36
    .line 37
    if-eqz v10, :cond_1

    .line 38
    .line 39
    const/16 v18, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/16 v18, 0x0

    .line 43
    .line 44
    :goto_0
    iget-wide v14, v1, Lׅ/du;->А:J

    .line 45
    .line 46
    move-wide/from16 v21, v11

    .line 47
    .line 48
    const/4 v12, 0x2

    .line 49
    if-eqz v13, :cond_23

    .line 50
    .line 51
    if-eqz v18, :cond_2

    .line 52
    .line 53
    iget-object v11, v1, Lׅ/du;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 54
    .line 55
    move/from16 v24, v13

    .line 56
    .line 57
    const/4 v13, 0x1

    .line 58
    invoke-virtual {v11, v13, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v11, v12, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    int-to-long v12, v9

    .line 65
    move-object/from16 v26, v3

    .line 66
    .line 67
    const/4 v3, 0x3

    .line 68
    invoke-virtual {v11, v3, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 69
    .line 70
    .line 71
    const/4 v3, 0x4

    .line 72
    invoke-static {v11, v3, v8}, Lׅ/du;->х(Landroid/database/sqlite/SQLiteStatement;II)I

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    add-int/lit8 v13, v12, 0x1

    .line 77
    .line 78
    invoke-virtual {v11, v12, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 79
    .line 80
    .line 81
    const/16 v23, 0x4

    .line 82
    .line 83
    add-int/lit8 v3, v12, 0x2

    .line 84
    .line 85
    move-wide/from16 v27, v14

    .line 86
    .line 87
    int-to-long v14, v7

    .line 88
    invoke-virtual {v11, v13, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v13, v12, 0x3

    .line 92
    .line 93
    invoke-virtual {v11, v3, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 v12, v12, 0x4

    .line 97
    .line 98
    invoke-virtual {v11, v13, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 99
    .line 100
    .line 101
    invoke-static {v11, v12, v4}, Lׅ/du;->A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v11, v3, v10}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v11}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-nez v3, :cond_25

    .line 116
    .line 117
    move-object v12, v2

    .line 118
    move-object/from16 v29, v10

    .line 119
    .line 120
    move-object/from16 v14, v26

    .line 121
    .line 122
    :goto_1
    move-wide v10, v5

    .line 123
    move-wide/from16 v5, v27

    .line 124
    .line 125
    goto/16 :goto_d

    .line 126
    .line 127
    :cond_2
    move-object/from16 v26, v3

    .line 128
    .line 129
    move/from16 v24, v13

    .line 130
    .line 131
    move-wide/from16 v27, v14

    .line 132
    .line 133
    iget-object v3, v1, Lׅ/du;->k:Ljava/util/HashSet;

    .line 134
    .line 135
    invoke-static/range {v21 .. v22}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    invoke-virtual {v3, v11}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    iget-boolean v11, v1, Lׅ/du;->х:Z

    .line 144
    .line 145
    if-eqz v11, :cond_3

    .line 146
    .line 147
    if-eqz v3, :cond_3

    .line 148
    .line 149
    iget-object v12, v1, Lׅ/du;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_3
    if-eqz v11, :cond_4

    .line 153
    .line 154
    iget-object v12, v1, Lׅ/du;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_4
    if-eqz v3, :cond_5

    .line 158
    .line 159
    iget-object v12, v1, Lׅ/du;->р:Landroid/database/sqlite/SQLiteStatement;

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    iget-object v12, v1, Lׅ/du;->P:Landroid/database/sqlite/SQLiteStatement;

    .line 163
    .line 164
    :goto_2
    int-to-long v13, v7

    .line 165
    const/4 v15, 0x1

    .line 166
    invoke-virtual {v12, v15, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 167
    .line 168
    .line 169
    const/4 v15, 0x2

    .line 170
    invoke-virtual {v12, v15, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 171
    .line 172
    .line 173
    move/from16 v21, v3

    .line 174
    .line 175
    const/4 v15, 0x3

    .line 176
    invoke-static {v12, v15, v4}, Lׅ/du;->A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-eqz v11, :cond_6

    .line 181
    .line 182
    add-int/lit8 v15, v3, 0x1

    .line 183
    .line 184
    invoke-virtual {v12, v3, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 185
    .line 186
    .line 187
    move/from16 v22, v3

    .line 188
    .line 189
    add-int/lit8 v3, v22, 0x2

    .line 190
    .line 191
    invoke-virtual {v12, v15, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 192
    .line 193
    .line 194
    add-int/lit8 v15, v22, 0x3

    .line 195
    .line 196
    move-object/from16 v29, v10

    .line 197
    .line 198
    move/from16 v30, v11

    .line 199
    .line 200
    int-to-long v10, v9

    .line 201
    invoke-virtual {v12, v3, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 202
    .line 203
    .line 204
    invoke-static {v12, v15, v8}, Lׅ/du;->х(Landroid/database/sqlite/SQLiteStatement;II)I

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    goto :goto_3

    .line 209
    :cond_6
    move/from16 v22, v3

    .line 210
    .line 211
    move-object/from16 v29, v10

    .line 212
    .line 213
    move/from16 v30, v11

    .line 214
    .line 215
    :goto_3
    if-eqz v21, :cond_7

    .line 216
    .line 217
    add-int/lit8 v10, v3, 0x1

    .line 218
    .line 219
    invoke-virtual {v12, v3, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 220
    .line 221
    .line 222
    add-int/lit8 v3, v3, 0x2

    .line 223
    .line 224
    invoke-virtual {v12, v10, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 225
    .line 226
    .line 227
    :cond_7
    add-int/lit8 v10, v3, 0x1

    .line 228
    .line 229
    move-wide/from16 v31, v13

    .line 230
    .line 231
    iget-wide v13, v2, Lׅ/zt;->В:J

    .line 232
    .line 233
    invoke-virtual {v12, v3, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 234
    .line 235
    .line 236
    move-object/from16 v3, v26

    .line 237
    .line 238
    invoke-virtual {v12, v10, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    if-eqz v10, :cond_22

    .line 246
    .line 247
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 248
    .line 249
    .line 250
    move-result v11

    .line 251
    if-nez v11, :cond_8

    .line 252
    .line 253
    move-object v12, v2

    .line 254
    move-object v14, v3

    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_8
    iget-object v7, v2, Lׅ/zt;->О:Lׅ/dx;

    .line 258
    .line 259
    if-nez v7, :cond_9

    .line 260
    .line 261
    new-instance v7, Lׅ/dx;

    .line 262
    .line 263
    const/16 v11, 0x10

    .line 264
    .line 265
    const/4 v12, 0x0

    .line 266
    invoke-direct {v7, v11, v12}, Lׅ/dx;-><init>(IZ)V

    .line 267
    .line 268
    .line 269
    iput-object v7, v2, Lׅ/zt;->О:Lׅ/dx;

    .line 270
    .line 271
    goto :goto_4

    .line 272
    :cond_9
    const/4 v12, 0x0

    .line 273
    :goto_4
    iget v11, v7, Lׅ/dx;->A:I

    .line 274
    .line 275
    const/4 v14, 0x6

    .line 276
    const/16 v15, 0x7c

    .line 277
    .line 278
    const-wide/32 v40, 0x7fffffff

    .line 279
    .line 280
    .line 281
    if-eqz v21, :cond_14

    .line 282
    .line 283
    :try_start_0
    invoke-static {v10, v15, v12, v14}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 284
    .line 285
    .line 286
    move-result v14

    .line 287
    if-lez v14, :cond_a

    .line 288
    .line 289
    add-int/lit8 v12, v14, -0x1

    .line 290
    .line 291
    const/4 v13, 0x4

    .line 292
    invoke-static {v10, v15, v12, v13}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 293
    .line 294
    .line 295
    move-result v12

    .line 296
    goto :goto_5

    .line 297
    :catchall_0
    move-exception v0

    .line 298
    goto/16 :goto_7

    .line 299
    .line 300
    :cond_a
    const/4 v12, -0x1

    .line 301
    :goto_5
    if-lez v12, :cond_12

    .line 302
    .line 303
    add-int/lit8 v13, v12, 0x1

    .line 304
    .line 305
    if-le v14, v13, :cond_12

    .line 306
    .line 307
    invoke-static {v10}, Lkotlin/text/StringsKt;->H(Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    move-result v15

    .line 311
    if-eq v14, v15, :cond_12

    .line 312
    .line 313
    sub-int v15, v14, v12

    .line 314
    .line 315
    const/16 v19, 0x1

    .line 316
    .line 317
    add-int/lit8 v35, v15, -0x1

    .line 318
    .line 319
    const-wide/high16 v37, -0x8000000000000000L

    .line 320
    .line 321
    const/16 v39, 0x0

    .line 322
    .line 323
    const/16 v36, 0xa

    .line 324
    .line 325
    move-object/from16 v33, v10

    .line 326
    .line 327
    move/from16 v34, v13

    .line 328
    .line 329
    invoke-static/range {v33 .. v39}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 330
    .line 331
    .line 332
    move-result-wide v20

    .line 333
    move/from16 v10, v34

    .line 334
    .line 335
    add-int/lit8 v34, v14, 0x1

    .line 336
    .line 337
    invoke-virtual/range {v33 .. v33}, Ljava/lang/String;->length()I

    .line 338
    .line 339
    .line 340
    move-result v13

    .line 341
    sub-int/2addr v13, v14

    .line 342
    add-int/lit8 v35, v13, -0x1

    .line 343
    .line 344
    const-wide/high16 v37, -0x8000000000000000L

    .line 345
    .line 346
    const/16 v39, 0x0

    .line 347
    .line 348
    const/16 v36, 0xa

    .line 349
    .line 350
    invoke-static/range {v33 .. v39}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 351
    .line 352
    .line 353
    move-result-wide v13

    .line 354
    move-object/from16 v15, v33

    .line 355
    .line 356
    cmp-long v22, v20, v16

    .line 357
    .line 358
    if-ltz v22, :cond_11

    .line 359
    .line 360
    cmp-long v22, v20, v40

    .line 361
    .line 362
    if-gtz v22, :cond_11

    .line 363
    .line 364
    cmp-long v22, v13, v16

    .line 365
    .line 366
    if-ltz v22, :cond_11

    .line 367
    .line 368
    cmp-long v22, v13, v20

    .line 369
    .line 370
    if-gtz v22, :cond_11

    .line 371
    .line 372
    move-wide/from16 v42, v13

    .line 373
    .line 374
    const/4 v13, 0x0

    .line 375
    const/4 v14, 0x0

    .line 376
    :goto_6
    if-ge v13, v12, :cond_f

    .line 377
    .line 378
    move-object/from16 v22, v2

    .line 379
    .line 380
    move-object/from16 v26, v3

    .line 381
    .line 382
    move-object/from16 v44, v4

    .line 383
    .line 384
    const/4 v2, 0x4

    .line 385
    const/16 v3, 0x2c

    .line 386
    .line 387
    invoke-static {v15, v3, v13, v2}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 388
    .line 389
    .line 390
    move-result v4

    .line 391
    if-ltz v4, :cond_b

    .line 392
    .line 393
    if-le v4, v12, :cond_c

    .line 394
    .line 395
    :cond_b
    move v4, v12

    .line 396
    :cond_c
    if-eq v4, v13, :cond_e

    .line 397
    .line 398
    sub-int v35, v4, v13

    .line 399
    .line 400
    const-wide/high16 v37, -0x8000000000000000L

    .line 401
    .line 402
    const/16 v39, 0x0

    .line 403
    .line 404
    const/16 v36, 0xa

    .line 405
    .line 406
    move/from16 v34, v13

    .line 407
    .line 408
    move-object/from16 v33, v15

    .line 409
    .line 410
    invoke-static/range {v33 .. v39}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 411
    .line 412
    .line 413
    move-result-wide v2

    .line 414
    move-object/from16 v13, v33

    .line 415
    .line 416
    cmp-long v15, v2, v16

    .line 417
    .line 418
    if-lez v15, :cond_d

    .line 419
    .line 420
    invoke-virtual {v7, v2, v3}, Lׅ/dx;->В(J)V

    .line 421
    .line 422
    .line 423
    add-int/lit8 v14, v14, 0x1

    .line 424
    .line 425
    add-int/lit8 v2, v4, 0x1

    .line 426
    .line 427
    move-object v15, v13

    .line 428
    move-object/from16 v3, v26

    .line 429
    .line 430
    move-object/from16 v4, v44

    .line 431
    .line 432
    move v13, v2

    .line 433
    move-object/from16 v2, v22

    .line 434
    .line 435
    goto :goto_6

    .line 436
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 437
    .line 438
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v0

    .line 442
    :cond_e
    move-object v13, v15

    .line 443
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 444
    .line 445
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    throw v0

    .line 449
    :cond_f
    move-object/from16 v22, v2

    .line 450
    .line 451
    move-object/from16 v26, v3

    .line 452
    .line 453
    move-object/from16 v44, v4

    .line 454
    .line 455
    move v2, v13

    .line 456
    move-object v13, v15

    .line 457
    if-eqz v14, :cond_10

    .line 458
    .line 459
    if-ne v2, v10, :cond_10

    .line 460
    .line 461
    int-to-long v2, v14

    .line 462
    cmp-long v4, v20, v2

    .line 463
    .line 464
    if-gtz v4, :cond_10

    .line 465
    .line 466
    const/16 v2, 0x20

    .line 467
    .line 468
    shl-long v3, v20, v2

    .line 469
    .line 470
    or-long v3, v3, v42

    .line 471
    .line 472
    ushr-long v10, v3, v2

    .line 473
    .line 474
    long-to-int v2, v10

    .line 475
    long-to-int v14, v3

    .line 476
    move-wide/from16 v40, v5

    .line 477
    .line 478
    goto/16 :goto_9

    .line 479
    .line 480
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 481
    .line 482
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    throw v0

    .line 486
    :cond_11
    move-object v13, v15

    .line 487
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 488
    .line 489
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    throw v0

    .line 493
    :cond_12
    move-object v13, v10

    .line 494
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 495
    .line 496
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 500
    :goto_7
    iget v2, v7, Lׅ/dx;->A:I

    .line 501
    .line 502
    if-le v2, v11, :cond_13

    .line 503
    .line 504
    iput v11, v7, Lׅ/dx;->A:I

    .line 505
    .line 506
    :cond_13
    throw v0

    .line 507
    :cond_14
    move-object/from16 v22, v2

    .line 508
    .line 509
    move-object/from16 v26, v3

    .line 510
    .line 511
    move-object/from16 v44, v4

    .line 512
    .line 513
    move-object v13, v10

    .line 514
    :try_start_1
    invoke-static {v13, v15, v12, v14}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 515
    .line 516
    .line 517
    move-result v2

    .line 518
    if-lez v2, :cond_20

    .line 519
    .line 520
    invoke-static {v13}, Lkotlin/text/StringsKt;->H(Ljava/lang/String;)I

    .line 521
    .line 522
    .line 523
    move-result v3

    .line 524
    if-eq v2, v3, :cond_20

    .line 525
    .line 526
    add-int/lit8 v34, v2, 0x1

    .line 527
    .line 528
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 529
    .line 530
    .line 531
    move-result v3

    .line 532
    sub-int/2addr v3, v2

    .line 533
    const/16 v19, 0x1

    .line 534
    .line 535
    add-int/lit8 v35, v3, -0x1

    .line 536
    .line 537
    const-wide/high16 v37, -0x8000000000000000L

    .line 538
    .line 539
    const/16 v39, 0x0

    .line 540
    .line 541
    const/16 v36, 0xa

    .line 542
    .line 543
    move-object/from16 v33, v13

    .line 544
    .line 545
    invoke-static/range {v33 .. v39}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 546
    .line 547
    .line 548
    move-result-wide v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 549
    move-object/from16 v15, v33

    .line 550
    .line 551
    move/from16 v10, v34

    .line 552
    .line 553
    cmp-long v12, v3, v16

    .line 554
    .line 555
    if-ltz v12, :cond_1f

    .line 556
    .line 557
    cmp-long v12, v3, v40

    .line 558
    .line 559
    if-gtz v12, :cond_1f

    .line 560
    .line 561
    const/4 v12, 0x0

    .line 562
    const/4 v13, 0x0

    .line 563
    :goto_8
    if-ge v12, v2, :cond_19

    .line 564
    .line 565
    move-wide/from16 v40, v5

    .line 566
    .line 567
    move/from16 v18, v11

    .line 568
    .line 569
    const/4 v11, 0x4

    .line 570
    const/16 v14, 0x2c

    .line 571
    .line 572
    :try_start_2
    invoke-static {v15, v14, v12, v11}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 573
    .line 574
    .line 575
    move-result v5

    .line 576
    if-ltz v5, :cond_15

    .line 577
    .line 578
    if-le v5, v2, :cond_16

    .line 579
    .line 580
    :cond_15
    move v5, v2

    .line 581
    :cond_16
    if-eq v5, v12, :cond_18

    .line 582
    .line 583
    sub-int v35, v5, v12

    .line 584
    .line 585
    const-wide/high16 v37, -0x8000000000000000L

    .line 586
    .line 587
    const/16 v39, 0x0

    .line 588
    .line 589
    const/16 v36, 0xa

    .line 590
    .line 591
    move/from16 v34, v12

    .line 592
    .line 593
    move-object/from16 v33, v15

    .line 594
    .line 595
    invoke-static/range {v33 .. v39}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 596
    .line 597
    .line 598
    move-result-wide v11

    .line 599
    cmp-long v6, v11, v16

    .line 600
    .line 601
    if-lez v6, :cond_17

    .line 602
    .line 603
    invoke-virtual {v7, v11, v12}, Lׅ/dx;->В(J)V

    .line 604
    .line 605
    .line 606
    add-int/lit8 v13, v13, 0x1

    .line 607
    .line 608
    add-int/lit8 v12, v5, 0x1

    .line 609
    .line 610
    move/from16 v11, v18

    .line 611
    .line 612
    move-wide/from16 v5, v40

    .line 613
    .line 614
    goto :goto_8

    .line 615
    :catchall_1
    move-exception v0

    .line 616
    goto/16 :goto_c

    .line 617
    .line 618
    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 619
    .line 620
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    throw v0

    .line 624
    :cond_18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 625
    .line 626
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 630
    :cond_19
    move-wide/from16 v40, v5

    .line 631
    .line 632
    move/from16 v18, v11

    .line 633
    .line 634
    if-eqz v13, :cond_1e

    .line 635
    .line 636
    if-ne v12, v10, :cond_1e

    .line 637
    .line 638
    int-to-long v5, v13

    .line 639
    cmp-long v2, v3, v5

    .line 640
    .line 641
    if-gtz v2, :cond_1e

    .line 642
    .line 643
    long-to-int v2, v3

    .line 644
    const/4 v14, 0x0

    .line 645
    :goto_9
    if-nez v2, :cond_1a

    .line 646
    .line 647
    goto/16 :goto_e

    .line 648
    .line 649
    :cond_1a
    if-eqz v30, :cond_1b

    .line 650
    .line 651
    iget-object v2, v1, Lׅ/du;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 652
    .line 653
    goto :goto_a

    .line 654
    :cond_1b
    iget-object v2, v1, Lׅ/du;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 655
    .line 656
    :goto_a
    if-eqz v30, :cond_1c

    .line 657
    .line 658
    const/4 v15, 0x1

    .line 659
    invoke-virtual {v2, v15, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 660
    .line 661
    .line 662
    const/4 v15, 0x2

    .line 663
    invoke-virtual {v2, v15, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 664
    .line 665
    .line 666
    int-to-long v3, v9

    .line 667
    const/4 v15, 0x3

    .line 668
    invoke-virtual {v2, v15, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 669
    .line 670
    .line 671
    const/4 v3, 0x4

    .line 672
    invoke-static {v2, v3, v8}, Lׅ/du;->х(Landroid/database/sqlite/SQLiteStatement;II)I

    .line 673
    .line 674
    .line 675
    move-result v3

    .line 676
    goto :goto_b

    .line 677
    :cond_1c
    const/4 v3, 0x1

    .line 678
    :goto_b
    add-int/lit8 v4, v3, 0x1

    .line 679
    .line 680
    move-wide/from16 v5, v27

    .line 681
    .line 682
    invoke-virtual {v2, v3, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 683
    .line 684
    .line 685
    add-int/lit8 v5, v3, 0x2

    .line 686
    .line 687
    move-wide/from16 v10, v40

    .line 688
    .line 689
    invoke-virtual {v2, v4, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 690
    .line 691
    .line 692
    add-int/lit8 v4, v3, 0x3

    .line 693
    .line 694
    move-wide/from16 v6, v31

    .line 695
    .line 696
    invoke-virtual {v2, v5, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 697
    .line 698
    .line 699
    add-int/lit8 v5, v3, 0x4

    .line 700
    .line 701
    invoke-virtual {v2, v4, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 702
    .line 703
    .line 704
    add-int/lit8 v3, v3, 0x5

    .line 705
    .line 706
    invoke-virtual {v2, v5, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 707
    .line 708
    .line 709
    move-object/from16 v4, v44

    .line 710
    .line 711
    invoke-static {v2, v3, v4}, Lׅ/du;->A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    add-int/lit8 v5, v3, 0x1

    .line 716
    .line 717
    move/from16 p1, v14

    .line 718
    .line 719
    move-object/from16 v12, v22

    .line 720
    .line 721
    iget-wide v13, v12, Lׅ/zt;->В:J

    .line 722
    .line 723
    invoke-virtual {v2, v3, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 724
    .line 725
    .line 726
    add-int/lit8 v13, v3, 0x2

    .line 727
    .line 728
    move-object/from16 v14, v26

    .line 729
    .line 730
    invoke-virtual {v2, v5, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 731
    .line 732
    .line 733
    if-eqz v30, :cond_1d

    .line 734
    .line 735
    add-int/lit8 v5, v3, 0x3

    .line 736
    .line 737
    invoke-virtual {v2, v13, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 738
    .line 739
    .line 740
    add-int/lit8 v13, v3, 0x4

    .line 741
    .line 742
    invoke-virtual {v2, v5, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 743
    .line 744
    .line 745
    add-int/lit8 v3, v3, 0x5

    .line 746
    .line 747
    int-to-long v14, v9

    .line 748
    invoke-virtual {v2, v13, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 749
    .line 750
    .line 751
    invoke-static {v2, v3, v8}, Lׅ/du;->х(Landroid/database/sqlite/SQLiteStatement;II)I

    .line 752
    .line 753
    .line 754
    move-result v13

    .line 755
    :cond_1d
    add-int/lit8 v0, v13, 0x1

    .line 756
    .line 757
    invoke-virtual {v2, v13, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 758
    .line 759
    .line 760
    const/16 v25, 0x2

    .line 761
    .line 762
    add-int/lit8 v13, v13, 0x2

    .line 763
    .line 764
    invoke-virtual {v2, v0, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 765
    .line 766
    .line 767
    invoke-static {v2, v13, v4}, Lׅ/du;->A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I

    .line 768
    .line 769
    .line 770
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 771
    .line 772
    .line 773
    if-lez p1, :cond_25

    .line 774
    .line 775
    const/4 v15, 0x1

    .line 776
    iput-boolean v15, v12, Lׅ/zt;->С:Z

    .line 777
    .line 778
    return-void

    .line 779
    :cond_1e
    :try_start_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 780
    .line 781
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    throw v0

    .line 785
    :cond_1f
    move/from16 v18, v11

    .line 786
    .line 787
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 788
    .line 789
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 790
    .line 791
    .line 792
    throw v0

    .line 793
    :catchall_2
    move-exception v0

    .line 794
    move/from16 v18, v11

    .line 795
    .line 796
    goto :goto_c

    .line 797
    :cond_20
    move/from16 v18, v11

    .line 798
    .line 799
    move-object v15, v13

    .line 800
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 801
    .line 802
    invoke-direct {v0, v15}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 803
    .line 804
    .line 805
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 806
    :goto_c
    iget v2, v7, Lׅ/dx;->A:I

    .line 807
    .line 808
    move/from16 v3, v18

    .line 809
    .line 810
    if-le v2, v3, :cond_21

    .line 811
    .line 812
    iput v3, v7, Lׅ/dx;->A:I

    .line 813
    .line 814
    :cond_21
    throw v0

    .line 815
    :cond_22
    move-object v14, v3

    .line 816
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 817
    .line 818
    const-string v2, "NULL file lookup result for "

    .line 819
    .line 820
    invoke-static {v2, v14}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v2

    .line 824
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 825
    .line 826
    .line 827
    throw v0

    .line 828
    :cond_23
    move-object v12, v2

    .line 829
    move-object/from16 v29, v10

    .line 830
    .line 831
    move/from16 v24, v13

    .line 832
    .line 833
    move-wide v10, v5

    .line 834
    move-wide v5, v14

    .line 835
    move-object v14, v3

    .line 836
    :goto_d
    iget-wide v2, v12, Lׅ/zt;->В:J

    .line 837
    .line 838
    iget-object v13, v1, Lׅ/du;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 839
    .line 840
    const/4 v15, 0x1

    .line 841
    invoke-virtual {v13, v15, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 842
    .line 843
    .line 844
    move-object/from16 v2, v29

    .line 845
    .line 846
    const/4 v15, 0x2

    .line 847
    invoke-static {v13, v15, v2}, Lׅ/du;->A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I

    .line 848
    .line 849
    .line 850
    move-result v2

    .line 851
    add-int/lit8 v3, v2, 0x1

    .line 852
    .line 853
    invoke-virtual {v13, v2, v14}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 854
    .line 855
    .line 856
    add-int/lit8 v15, v2, 0x2

    .line 857
    .line 858
    invoke-virtual {v13, v3, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 859
    .line 860
    .line 861
    add-int/lit8 v3, v2, 0x3

    .line 862
    .line 863
    move/from16 v21, v2

    .line 864
    .line 865
    int-to-long v1, v7

    .line 866
    invoke-virtual {v13, v15, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 867
    .line 868
    .line 869
    const/16 v23, 0x4

    .line 870
    .line 871
    add-int/lit8 v2, v21, 0x4

    .line 872
    .line 873
    move-object/from16 v26, v14

    .line 874
    .line 875
    int-to-long v14, v9

    .line 876
    invoke-virtual {v13, v3, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 877
    .line 878
    .line 879
    invoke-static {v13, v2, v8}, Lׅ/du;->х(Landroid/database/sqlite/SQLiteStatement;II)I

    .line 880
    .line 881
    .line 882
    move-result v1

    .line 883
    add-int/lit8 v2, v1, 0x1

    .line 884
    .line 885
    invoke-virtual {v13, v1, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 886
    .line 887
    .line 888
    add-int/lit8 v3, v1, 0x2

    .line 889
    .line 890
    invoke-virtual {v13, v2, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 891
    .line 892
    .line 893
    add-int/lit8 v2, v1, 0x3

    .line 894
    .line 895
    invoke-virtual {v13, v3, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 896
    .line 897
    .line 898
    const/16 v23, 0x4

    .line 899
    .line 900
    add-int/lit8 v1, v1, 0x4

    .line 901
    .line 902
    invoke-virtual {v13, v2, v0}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 903
    .line 904
    .line 905
    invoke-static {v13, v1, v4}, Lׅ/du;->A(Landroid/database/sqlite/SQLiteStatement;ILjava/lang/String;)I

    .line 906
    .line 907
    .line 908
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 909
    .line 910
    .line 911
    move-result-wide v0

    .line 912
    cmp-long v2, v0, v16

    .line 913
    .line 914
    if-lez v2, :cond_26

    .line 915
    .line 916
    if-nez v18, :cond_25

    .line 917
    .line 918
    if-eqz v24, :cond_25

    .line 919
    .line 920
    iget-object v2, v12, Lׅ/zt;->О:Lׅ/dx;

    .line 921
    .line 922
    if-nez v2, :cond_24

    .line 923
    .line 924
    new-instance v2, Lׅ/dx;

    .line 925
    .line 926
    const/4 v3, 0x0

    .line 927
    const/16 v11, 0x10

    .line 928
    .line 929
    invoke-direct {v2, v11, v3}, Lׅ/dx;-><init>(IZ)V

    .line 930
    .line 931
    .line 932
    iput-object v2, v12, Lׅ/zt;->О:Lׅ/dx;

    .line 933
    .line 934
    :cond_24
    invoke-virtual {v2, v0, v1}, Lׅ/dx;->В(J)V

    .line 935
    .line 936
    .line 937
    const/4 v15, 0x1

    .line 938
    iput-boolean v15, v12, Lׅ/zt;->С:Z

    .line 939
    .line 940
    :cond_25
    :goto_e
    return-void

    .line 941
    :cond_26
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 942
    .line 943
    iget-wide v1, v12, Lׅ/zt;->В:J

    .line 944
    .line 945
    new-instance v3, Ljava/lang/StringBuilder;

    .line 946
    .line 947
    const-string v4, "Failed to insert "

    .line 948
    .line 949
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 950
    .line 951
    .line 952
    move-object/from16 v14, v26

    .line 953
    .line 954
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 955
    .line 956
    .line 957
    const-string v4, " into folder "

    .line 958
    .line 959
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 960
    .line 961
    .line 962
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 963
    .line 964
    .line 965
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v1

    .line 969
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 970
    .line 971
    .line 972
    throw v0
.end method
