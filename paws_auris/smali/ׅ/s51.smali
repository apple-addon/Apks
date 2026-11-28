.class public final synthetic Lׅ/s51;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/v51;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/v51;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/s51;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/s51;->A:Lׅ/v51;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/s51;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/s51;->A:Lׅ/v51;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    const-string v1, "DELETE FROM playlist_entries WHERE playlist_id=?"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :pswitch_0
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 18
    .line 19
    const-string v1, "UPDATE folder_files SET rating=? WHERE _id=?"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :pswitch_1
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 27
    .line 28
    const-string v1, "SELECT IFNULL((SELECT folder_files._id FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE folders.is_cue=0 AND folder_files.name=? COLLATE NOCASE), 0)"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :pswitch_2
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 36
    .line 37
    const/16 v1, 0xd

    .line 38
    .line 39
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    const-string v3, "SELECT"

    .line 43
    .line 44
    aput-object v3, v1, v2

    .line 45
    .line 46
    const-string v2, "IFNULL(("

    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    aput-object v2, v1, v4

    .line 50
    .line 51
    const/4 v2, 0x2

    .line 52
    aput-object v3, v1, v2

    .line 53
    .line 54
    const-string v2, "_id"

    .line 55
    .line 56
    const/4 v3, 0x3

    .line 57
    aput-object v2, v1, v3

    .line 58
    .line 59
    const-string v2, "FROM"

    .line 60
    .line 61
    const/4 v3, 0x4

    .line 62
    aput-object v2, v1, v3

    .line 63
    .line 64
    const-string v2, "folder_files"

    .line 65
    .line 66
    const/4 v3, 0x5

    .line 67
    aput-object v2, v1, v3

    .line 68
    .line 69
    const-string v2, "WHERE"

    .line 70
    .line 71
    const/4 v3, 0x6

    .line 72
    aput-object v2, v1, v3

    .line 73
    .line 74
    const-string v2, "folder_files.file_path"

    .line 75
    .line 76
    const/4 v3, 0x7

    .line 77
    aput-object v2, v1, v3

    .line 78
    .line 79
    const-string v2, "=?"

    .line 80
    .line 81
    const/16 v3, 0x8

    .line 82
    .line 83
    aput-object v2, v1, v3

    .line 84
    .line 85
    const-string v2, "COLLATE NOCASE"

    .line 86
    .line 87
    const/16 v3, 0x9

    .line 88
    .line 89
    aput-object v2, v1, v3

    .line 90
    .line 91
    const-string v2, "),"

    .line 92
    .line 93
    const/16 v3, 0xa

    .line 94
    .line 95
    aput-object v2, v1, v3

    .line 96
    .line 97
    const-string v2, "0"

    .line 98
    .line 99
    const/16 v3, 0xb

    .line 100
    .line 101
    aput-object v2, v1, v3

    .line 102
    .line 103
    const-string v2, ")"

    .line 104
    .line 105
    const/16 v3, 0xc

    .line 106
    .line 107
    aput-object v2, v1, v3

    .line 108
    .line 109
    invoke-static {v1}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0

    .line 118
    :pswitch_3
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 119
    .line 120
    const-string v1, "SELECT IFNULL((SELECT folder_files._id FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE folders.is_cue=0 AND folder_files.name=? COLLATE NOCASE AND (folders.parent_name=? COLLATE NOCASE AND folders.short_name=? COLLATE NOCASE)), 0)"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    return-object v0

    .line 127
    :pswitch_4
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 128
    .line 129
    const-string v1, "INSERT INTO playlist_entries (playlist_id, folder_file_id, sort, file_name, played_at) VALUES (?, ?, ?, ?, ?)"

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    return-object v0

    .line 136
    :pswitch_5
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 137
    .line 138
    const-string v1, "UPDATE folder_files SET updated_at=? WHERE _id=?"

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    return-object v0

    .line 145
    :pswitch_6
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 146
    .line 147
    const-string v1, "UPDATE folder_files SET name=?, title_tag=?, name_without_number=?, artist_tag=?, album_tag=?, updated_at=?, file_created_at=?, created_at=?, meta=?, rating=COALESCE(?, rating), user_added=CASE ? WHEN 1 THEN 1 ELSE user_added END WHERE _id=?"

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    return-object v0

    .line 154
    :pswitch_7
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 155
    .line 156
    const-string v1, "INSERT INTO folder_files   (name, title_tag, name_without_number, artist_tag, album_tag, track_number, tag_status, track_tag, track_number_alt,     duration, updated_at, file_type,                 file_created_at, created_at, meta, rating, user_added) VALUES (?,    ?,         ?,\t\t\t\t   ?,\t\t   ?,         0, 1, 0,         0,0,        ?, 23, ?,               ?,          ?,    ?, ?)"

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    return-object v0

    .line 163
    :pswitch_8
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 164
    .line 165
    const-string v1, "SELECT IFNULL((SELECT _id FROM folder_files WHERE file_type=23 AND name=? COLLATE NOCASE), 0) AS _id"

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    return-object v0

    .line 172
    :pswitch_9
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 173
    .line 174
    const-string v1, "UPDATE playlists SET mtime=? WHERE _id=?"

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    return-object v0

    .line 181
    :pswitch_a
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 182
    .line 183
    const-string v1, "INSERT INTO playlist_entries (playlist_id, folder_file_id, sort, folder_path, file_name, played_at, cue_offset_ms) VALUES (?, ?, ?, ?, ?, ?, ?)"

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    return-object v0

    .line 190
    :pswitch_b
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 191
    .line 192
    const-string v1, "INSERT INTO playlist_entries (playlist_id, folder_file_id, sort, played_at, cue_offset_ms, folder_path, file_name) VALUES (?, ?, ?, ?, (SELECT offset_ms FROM folder_files WHERE _id=?), (SELECT path FROM folders INNER JOIN folder_files ON folder_files.folder_id=folders._id WHERE folder_files._id=?), (SELECT name FROM folder_files WHERE _id=?))"

    .line 193
    .line 194
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    return-object v0

    .line 199
    :pswitch_c
    iget-object v0, v1, Lׅ/v51;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 200
    .line 201
    const-string v1, "SELECT IFNULL((SELECT folder_files._id FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE folders.is_cue=0 AND folder_files.name=? COLLATE NOCASE AND (folders.short_name=? COLLATE NOCASE OR folders.path=? COLLATE NOCASE)), 0)"

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    return-object v0

    .line 208
    nop

    .line 209
    :pswitch_data_0
    .packed-switch 0x0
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
