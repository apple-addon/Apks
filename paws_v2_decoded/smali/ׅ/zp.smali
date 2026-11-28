.class public final Lׅ/zp;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:J

.field public final B:Landroid/database/sqlite/SQLiteDatabase;

.field public final C:Landroid/database/sqlite/SQLiteStatement;

.field public final H:[J

.field public final K:Ljava/lang/StringBuilder;

.field public final O:Landroid/database/sqlite/SQLiteStatement;

.field public final P:Lׅ/ka1;

.field public final X:Z

.field public final a:Landroid/database/sqlite/SQLiteStatement;

.field public final b:Landroid/database/sqlite/SQLiteStatement;

.field public final c:Landroid/database/sqlite/SQLiteStatement;

.field public final d:Landroid/database/sqlite/SQLiteStatement;

.field public final e:Landroid/database/sqlite/SQLiteStatement;

.field public final o:Landroid/database/sqlite/SQLiteStatement;

.field public final p:Landroid/database/sqlite/SQLiteStatement;

.field public x:I

.field public y:I

.field public final О:Landroid/database/sqlite/SQLiteStatement;

.field public final Р:Lׅ/pp;

.field public final С:Landroid/database/sqlite/SQLiteStatement;

.field public final о:Landroid/database/sqlite/SQLiteStatement;

.field public final р:Lׅ/ka1;

.field public final с:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/bf1;Lׅ/uj;JZ)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/zp;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    iput-wide p5, p0, Lׅ/zp;->A:J

    .line 7
    .line 8
    iput-boolean p7, p0, Lׅ/zp;->X:Z

    .line 9
    .line 10
    new-instance p7, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p7}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p7, p0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const/4 p7, 0x4

    .line 18
    new-array p7, p7, [J

    .line 19
    .line 20
    iput-object p7, p0, Lׅ/zp;->H:[J

    .line 21
    .line 22
    new-instance v0, Lׅ/pp;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v6, p3

    .line 27
    move-object v5, p4

    .line 28
    move-wide v1, p5

    .line 29
    invoke-direct/range {v0 .. v6}, Lׅ/pp;-><init>(JLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/uj;Lׅ/bf1;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lׅ/zp;->Р:Lׅ/pp;

    .line 33
    .line 34
    new-instance p1, Lׅ/ka1;

    .line 35
    .line 36
    const/16 p2, 0x8

    .line 37
    .line 38
    invoke-direct {p1, v3, p2}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lׅ/zp;->P:Lׅ/ka1;

    .line 42
    .line 43
    new-instance p1, Lׅ/b0;

    .line 44
    .line 45
    const/4 p2, 0x6

    .line 46
    invoke-direct {p1, p2}, Lׅ/b0;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lׅ/zp;->р:Lׅ/ka1;

    .line 54
    .line 55
    const-string p1, "DELETE FROM folders WHERE _id=?"

    .line 56
    .line 57
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lׅ/zp;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 62
    .line 63
    const-string p1, "UPDATE cue_parse_states SET state=?, virtual_folder_id=NULL WHERE _id=? AND state=0 AND cue_mtime=? AND cue_size=?"

    .line 64
    .line 65
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 70
    .line 71
    const-string p1, "DELETE FROM cue_parse_states WHERE _id=?"

    .line 72
    .line 73
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, Lׅ/zp;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 78
    .line 79
    const-string p1, "UPDATE folder_files SET cue_folder_id=NULL WHERE cue_folder_id=?"

    .line 80
    .line 81
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lׅ/zp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 86
    .line 87
    const-string p1, "UPDATE folder_files SET cue_folder_id=NULL WHERE cue_folder_id IS NOT NULL AND NOT EXISTS (SELECT 1 FROM cue_parse_states WHERE state=0 AND virtual_folder_id=folder_files.cue_folder_id) AND NOT EXISTS (SELECT 1 FROM folder_files AS cue_track INNER JOIN folders AS cue_folder ON cue_folder._id=cue_track.folder_id WHERE cue_track.folder_id=folder_files.cue_folder_id AND cue_folder.is_cue>=1 AND cue_track.name=folder_files.name COLLATE NOCASE)"

    .line 88
    .line 89
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, Lׅ/zp;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 94
    .line 95
    const-string p1, "DELETE FROM embedded_cue_handoffs WHERE EXISTS (SELECT 1 FROM folder_files INNER JOIN folders ON folders._id=folder_files.cue_folder_id WHERE folder_files._id=embedded_cue_handoffs.source_file_id AND folders.is_cue=1)"

    .line 96
    .line 97
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p1, p0, Lׅ/zp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 102
    .line 103
    const-string p1, "DELETE FROM folders WHERE is_cue=2 AND NOT EXISTS (SELECT 1 FROM folder_files WHERE folder_files.cue_folder_id=folders._id)"

    .line 104
    .line 105
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object p1, p0, Lׅ/zp;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 110
    .line 111
    const-string p1, "DELETE FROM embedded_cue_handoffs"

    .line 112
    .line 113
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iput-object p1, p0, Lׅ/zp;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 118
    .line 119
    const-string p1, "SELECT IFNULL((SELECT folder_files.name FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE is_cue=0 AND folders._id=? AND folder_files.name LIKE ? ESCAPE \'\\\' COLLATE NOCASE), \'\')"

    .line 120
    .line 121
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iput-object p1, p0, Lׅ/zp;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 126
    .line 127
    const-string p1, "SELECT COUNT(*) FROM folder_files WHERE folder_id=?"

    .line 128
    .line 129
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, Lׅ/zp;->a:Landroid/database/sqlite/SQLiteStatement;

    .line 134
    .line 135
    const-string p1, "SELECT IFNULL((SELECT folder_files.name FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE is_cue=0 AND folders._id=? LIMIT 1), \'\')"

    .line 136
    .line 137
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iput-object p1, p0, Lׅ/zp;->b:Landroid/database/sqlite/SQLiteStatement;

    .line 142
    .line 143
    const-string p1, "SELECT IFNULL((SELECT folder_files._id||\'|\'||IFNULL(folder_files.tag_status, 0)||\'|\'||IFNULL(folder_files.duration, 0)||\'|\'||IFNULL(folder_files.aa_status, 0)||\'|\'||IFNULL(folder_files.meta, \'\') FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE (folder_files.cue_folder_id IS NULL OR folder_files.cue_folder_id=? OR EXISTS (SELECT 1 FROM folders AS claimed_folder WHERE claimed_folder._id=folder_files.cue_folder_id AND claimed_folder.is_cue=2)) AND is_cue=0 AND folders.path=? COLLATE NOCASE AND folder_files.name=? COLLATE NOCASE), \'\')"

    .line 144
    .line 145
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iput-object p1, p0, Lׅ/zp;->d:Landroid/database/sqlite/SQLiteStatement;

    .line 150
    .line 151
    const-string p1, "SELECT IFNULL((SELECT folder_files._id||\'|\'||IFNULL(folder_files.tag_status, 0)||\'|\'||IFNULL(folder_files.duration, 0)||\'|\'||IFNULL(folder_files.aa_status, 0)||\'|\'||IFNULL(folder_files.meta, \'\') FROM folder_files INNER JOIN folders ON folders._id=folder_files.folder_id WHERE folders.is_cue=0 AND folder_files._id=? AND (folder_files.cue_folder_id IS NULL OR EXISTS (SELECT 1 FROM folders AS claimed_folder WHERE claimed_folder._id=folder_files.cue_folder_id AND claimed_folder.is_cue=2)) AND folders.path=? COLLATE NOCASE AND folder_files.name=? COLLATE NOCASE), \'\')"

    .line 152
    .line 153
    invoke-virtual {v4, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    iput-object p1, p0, Lׅ/zp;->e:Landroid/database/sqlite/SQLiteStatement;

    .line 158
    .line 159
    return-void
.end method

.method public static B()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 2
    .line 3
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method


# virtual methods
.method public final A(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/gk1;)Lׅ/yp;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-static {}, Lׅ/zp;->B()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sget-object v2, Lׅ/yp;->A:Lׅ/yp;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v2

    .line 12
    :cond_0
    const-string v0, "SELECT folders._id, folders.path, folders.name, IFNULL(cue_parse_states.cue_mtime, folders.dir_modified_at), folders.parent_id,(SELECT thumb FROM folders AS folders2 WHERE folders2._id=folders.parent_id), IFNULL(cue_parse_states._id, 0), IFNULL(cue_parse_states.state, -1), IFNULL(cue_parse_states.cue_size, 0) FROM folders LEFT JOIN cue_parse_states AS cue_parse_states ON cue_parse_states.virtual_folder_id=folders._id WHERE folders.is_cue=1 AND (folders.num_files=0 OR folders.updated_at=-1)"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object/from16 v4, p1

    .line 16
    .line 17
    invoke-virtual {v4, v0, v3}, Lcom/maxmpz/audioplayer/rest/RestProvider;->х(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    return-object v2

    .line 24
    :cond_1
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-instance v5, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    :goto_0
    :try_start_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v7, 0x0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    new-instance v8, Lׅ/pw1;

    .line 42
    .line 43
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 44
    .line 45
    .line 46
    move-result-wide v9

    .line 47
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v11

    .line 51
    const/4 v0, 0x2

    .line 52
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v12

    .line 56
    const/4 v0, 0x3

    .line 57
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 58
    .line 59
    .line 60
    move-result-wide v13

    .line 61
    const/4 v0, 0x4

    .line 62
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 63
    .line 64
    .line 65
    move-result-wide v15

    .line 66
    const/4 v0, 0x5

    .line 67
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v17

    .line 71
    const/4 v0, 0x6

    .line 72
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v18

    .line 76
    const/4 v0, 0x7

    .line 77
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 78
    .line 79
    .line 80
    const/16 v0, 0x8

    .line 81
    .line 82
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 83
    .line 84
    .line 85
    move-result-wide v20

    .line 86
    invoke-direct/range {v8 .. v21}, Lׅ/pw1;-><init>(JLjava/lang/String;Ljava/lang/String;JJLjava/lang/String;JJ)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catchall_0
    move-exception v0

    .line 94
    move-object v2, v0

    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_2
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 98
    .line 99
    .line 100
    iget-object v0, v1, Lׅ/zp;->P:Lׅ/ka1;

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_3

    .line 110
    .line 111
    goto/16 :goto_3

    .line 112
    .line 113
    :cond_3
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-ne v3, v6, :cond_4

    .line 118
    .line 119
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Lׅ/pw1;

    .line 124
    .line 125
    iget-object v6, v3, Lׅ/pw1;->x:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v8, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v8, Lׅ/ka1;

    .line 130
    .line 131
    invoke-virtual {v8}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    check-cast v8, Lׅ/xp;

    .line 136
    .line 137
    move-object/from16 v9, p2

    .line 138
    .line 139
    invoke-virtual {v0, v6, v9, v8}, Lׅ/ka1;->у(Ljava/lang/String;Lׅ/gk1;Lׅ/xp;)Lׅ/uw1;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iput-object v0, v3, Lׅ/pw1;->y:Lׅ/uw1;

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_4
    sget v3, Lׅ/vw1;->В:I

    .line 147
    .line 148
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    invoke-static {v3, v6}, Ljava/lang/Math;->min(II)I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    new-instance v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 157
    .line 158
    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 159
    .line 160
    .line 161
    new-instance v8, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 162
    .line 163
    invoke-direct {v8}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 164
    .line 165
    .line 166
    new-instance v9, Lׅ/tn0;

    .line 167
    .line 168
    const/4 v10, 0x2

    .line 169
    invoke-direct {v9, v10, v8}, Lׅ/tn0;-><init>(ILjava/io/Serializable;)V

    .line 170
    .line 171
    .line 172
    invoke-static {v3, v9}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    :try_start_1
    new-instance v9, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-direct {v9, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    const/4 v11, 0x0

    .line 186
    :goto_1
    if-ge v11, v3, :cond_5

    .line 187
    .line 188
    new-instance v12, Lׅ/gr0;

    .line 189
    .line 190
    invoke-direct {v12, v10, v6, v5, v0}, Lׅ/gr0;-><init>(Ljava/lang/Thread;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Lׅ/ka1;)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v8, v12}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    add-int/lit8 v11, v11, 0x1

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :catchall_1
    move-exception v0

    .line 204
    goto/16 :goto_5

    .line 205
    .line 206
    :cond_5
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    const/4 v3, 0x0

    .line 211
    :goto_2
    if-ge v3, v0, :cond_6

    .line 212
    .line 213
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    add-int/lit8 v3, v3, 0x1

    .line 218
    .line 219
    check-cast v6, Ljava/util/concurrent/Future;

    .line 220
    .line 221
    invoke-interface {v6}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_6
    invoke-interface {v8}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 226
    .line 227
    .line 228
    :goto_3
    invoke-static {}, Lׅ/zp;->B()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_7

    .line 233
    .line 234
    return-object v2

    .line 235
    :cond_7
    iget-object v3, v1, Lׅ/zp;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 236
    .line 237
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 238
    .line 239
    .line 240
    :try_start_2
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    :cond_8
    if-ge v7, v0, :cond_c

    .line 245
    .line 246
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    add-int/lit8 v7, v7, 0x1

    .line 251
    .line 252
    check-cast v6, Lׅ/pw1;

    .line 253
    .line 254
    invoke-static {}, Lׅ/zp;->B()Z

    .line 255
    .line 256
    .line 257
    move-result v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 258
    if-eqz v8, :cond_a

    .line 259
    .line 260
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_9

    .line 265
    .line 266
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 267
    .line 268
    .line 269
    :cond_9
    return-object v2

    .line 270
    :cond_a
    :try_start_3
    invoke-virtual {v1, v6}, Lׅ/zp;->X(Lׅ/pw1;)V

    .line 271
    .line 272
    .line 273
    invoke-static {}, Lׅ/zp;->B()Z

    .line 274
    .line 275
    .line 276
    move-result v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 277
    if-eqz v6, :cond_8

    .line 278
    .line 279
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eqz v0, :cond_b

    .line 284
    .line 285
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 286
    .line 287
    .line 288
    :cond_b
    return-object v2

    .line 289
    :catchall_2
    move-exception v0

    .line 290
    goto :goto_4

    .line 291
    :cond_c
    :try_start_4
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 292
    .line 293
    .line 294
    iget-object v0, v1, Lׅ/zp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 295
    .line 296
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 297
    .line 298
    .line 299
    invoke-static {}, Lׅ/zp;->B()Z

    .line 300
    .line 301
    .line 302
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 303
    if-eqz v0, :cond_e

    .line 304
    .line 305
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    if-eqz v0, :cond_d

    .line 310
    .line 311
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 312
    .line 313
    .line 314
    :cond_d
    return-object v2

    .line 315
    :cond_e
    :try_start_5
    invoke-virtual/range {p0 .. p1}, Lׅ/zp;->Х(Lcom/maxmpz/audioplayer/rest/RestProvider;)Z

    .line 316
    .line 317
    .line 318
    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 319
    if-nez v0, :cond_10

    .line 320
    .line 321
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_f

    .line 326
    .line 327
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 328
    .line 329
    .line 330
    :cond_f
    return-object v2

    .line 331
    :cond_10
    :try_start_6
    invoke-static {}, Lׅ/zp;->B()Z

    .line 332
    .line 333
    .line 334
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 335
    if-eqz v0, :cond_12

    .line 336
    .line 337
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    if-eqz v0, :cond_11

    .line 342
    .line 343
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 344
    .line 345
    .line 346
    :cond_11
    return-object v2

    .line 347
    :cond_12
    :try_start_7
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 348
    .line 349
    .line 350
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-eqz v0, :cond_13

    .line 355
    .line 356
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 357
    .line 358
    .line 359
    :cond_13
    sget-object v0, Lׅ/yp;->B:Lׅ/yp;

    .line 360
    .line 361
    return-object v0

    .line 362
    :goto_4
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-eqz v2, :cond_14

    .line 367
    .line 368
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 369
    .line 370
    .line 371
    :cond_14
    throw v0

    .line 372
    :goto_5
    invoke-interface {v8}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 373
    .line 374
    .line 375
    throw v0

    .line 376
    :goto_6
    :try_start_8
    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 377
    :catchall_3
    move-exception v0

    .line 378
    invoke-static {v3, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 379
    .line 380
    .line 381
    throw v0
.end method

.method public final X(Lׅ/pw1;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    iget-wide v1, v9, Lׅ/pw1;->В:J

    .line 6
    .line 7
    iget-object v8, v9, Lׅ/pw1;->B:Ljava/lang/String;

    .line 8
    .line 9
    iget-wide v10, v9, Lׅ/pw1;->А:J

    .line 10
    .line 11
    iget-wide v6, v9, Lׅ/pw1;->A:J

    .line 12
    .line 13
    iget-object v3, v9, Lׅ/pw1;->х:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v4, v9, Lׅ/pw1;->x:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v5, v0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const/4 v12, 0x0

    .line 20
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 21
    .line 22
    .line 23
    iget-object v5, v0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v5, v0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    new-instance v13, Lׅ/sp;

    .line 35
    .line 36
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-wide v14, v13, Lׅ/sp;->B:J

    .line 40
    .line 41
    const-wide/16 v16, 0x0

    .line 42
    .line 43
    cmp-long v18, v14, v16

    .line 44
    .line 45
    if-nez v18, :cond_14

    .line 46
    .line 47
    iput-wide v1, v13, Lׅ/sp;->B:J

    .line 48
    .line 49
    const/4 v14, 0x1

    .line 50
    iput v14, v13, Lׅ/sp;->В:I

    .line 51
    .line 52
    iput-object v3, v13, Lׅ/sp;->y:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v1, v9, Lׅ/pw1;->y:Lׅ/uw1;

    .line 55
    .line 56
    instance-of v2, v1, Lׅ/tw1;

    .line 57
    .line 58
    const/16 v18, -0x1

    .line 59
    .line 60
    if-eqz v2, :cond_b

    .line 61
    .line 62
    check-cast v1, Lׅ/tw1;

    .line 63
    .line 64
    iget-object v2, v1, Lׅ/tw1;->В:Lׅ/aq;

    .line 65
    .line 66
    iget-object v1, v2, Lׅ/aq;->X:Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v12

    .line 72
    const/4 v15, 0x0

    .line 73
    :goto_0
    if-ge v15, v12, :cond_a

    .line 74
    .line 75
    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v19

    .line 79
    add-int/lit8 v15, v15, 0x1

    .line 80
    .line 81
    move-object/from16 v14, v19

    .line 82
    .line 83
    check-cast v14, Lׅ/rp;

    .line 84
    .line 85
    iget-object v3, v14, Lׅ/rp;->В:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v14, v14, Lׅ/rp;->B:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_0

    .line 94
    .line 95
    :goto_1
    const/4 v14, 0x1

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    move-object/from16 v20, v1

    .line 102
    .line 103
    const/4 v1, 0x2

    .line 104
    if-ge v3, v1, :cond_1

    .line 105
    .line 106
    move-object/from16 v1, v20

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    const/16 v19, 0x0

    .line 114
    .line 115
    move-object/from16 v1, v19

    .line 116
    .line 117
    move-object/from16 v19, v2

    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    :goto_2
    if-ge v2, v3, :cond_4

    .line 121
    .line 122
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v21

    .line 126
    add-int/lit8 v2, v2, 0x1

    .line 127
    .line 128
    move/from16 v22, v2

    .line 129
    .line 130
    move-object/from16 v2, v21

    .line 131
    .line 132
    check-cast v2, Lׅ/bq;

    .line 133
    .line 134
    move/from16 v21, v3

    .line 135
    .line 136
    iget-object v3, v2, Lׅ/bq;->x:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-nez v3, :cond_3

    .line 143
    .line 144
    if-eqz v1, :cond_2

    .line 145
    .line 146
    invoke-virtual {v2}, Lׅ/bq;->X()I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    invoke-virtual {v1}, Lׅ/bq;->X()I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-le v3, v1, :cond_2

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_2
    move-object v1, v2

    .line 158
    :cond_3
    move/from16 v3, v21

    .line 159
    .line 160
    move/from16 v2, v22

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_4
    if-eqz v1, :cond_9

    .line 164
    .line 165
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->О(Ljava/util/List;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    if-ne v1, v2, :cond_9

    .line 170
    .line 171
    :goto_3
    const/4 v1, 0x0

    .line 172
    move v3, v5

    .line 173
    iget-object v5, v0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 174
    .line 175
    move-object/from16 v2, v19

    .line 176
    .line 177
    const/4 v14, 0x2

    .line 178
    invoke-virtual/range {v0 .. v7}, Lׅ/zp;->y(ZLׅ/aq;ILjava/lang/String;Ljava/lang/StringBuilder;J)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_8

    .line 183
    .line 184
    const-wide/16 v6, 0x0

    .line 185
    .line 186
    move-object v4, v8

    .line 187
    const/4 v8, 0x0

    .line 188
    move-object/from16 v0, p0

    .line 189
    .line 190
    move-object v3, v2

    .line 191
    move-wide v1, v10

    .line 192
    move-object v5, v13

    .line 193
    invoke-virtual/range {v0 .. v8}, Lׅ/zp;->x(JLׅ/aq;Ljava/lang/String;Lׅ/sp;JI)I

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    if-lez v12, :cond_6

    .line 198
    .line 199
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 200
    .line 201
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 202
    .line 203
    if-nez v1, :cond_6

    .line 204
    .line 205
    iget-object v1, v0, Lׅ/zp;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 206
    .line 207
    iget-wide v2, v9, Lׅ/pw1;->Х:J

    .line 208
    .line 209
    cmp-long v4, v2, v16

    .line 210
    .line 211
    if-gtz v4, :cond_5

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_5
    const/4 v4, 0x1

    .line 215
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_6
    if-nez v12, :cond_7

    .line 223
    .line 224
    const/4 v3, 0x3

    .line 225
    goto :goto_7

    .line 226
    :cond_7
    :goto_4
    const/4 v3, -0x1

    .line 227
    goto :goto_7

    .line 228
    :cond_8
    move-object/from16 v0, p0

    .line 229
    .line 230
    move-object v5, v13

    .line 231
    const/4 v3, 0x3

    .line 232
    :goto_5
    const/4 v12, 0x0

    .line 233
    goto :goto_7

    .line 234
    :cond_9
    move-object v3, v4

    .line 235
    move-object v4, v8

    .line 236
    move-wide v1, v10

    .line 237
    const/4 v14, 0x2

    .line 238
    move v8, v5

    .line 239
    move-object v5, v13

    .line 240
    move-wide v10, v1

    .line 241
    move-object v13, v5

    .line 242
    move v5, v8

    .line 243
    move-object/from16 v2, v19

    .line 244
    .line 245
    move-object/from16 v1, v20

    .line 246
    .line 247
    const/4 v14, 0x1

    .line 248
    move-object v8, v4

    .line 249
    move-object v4, v3

    .line 250
    goto/16 :goto_0

    .line 251
    .line 252
    :cond_a
    move-object v5, v13

    .line 253
    const/4 v14, 0x2

    .line 254
    const/4 v3, 0x2

    .line 255
    goto :goto_5

    .line 256
    :cond_b
    move-object v5, v13

    .line 257
    const/4 v14, 0x2

    .line 258
    sget-object v2, Lׅ/sw1;->В:Lׅ/sw1;

    .line 259
    .line 260
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_c

    .line 265
    .line 266
    const/4 v3, 0x1

    .line 267
    goto :goto_5

    .line 268
    :cond_c
    sget-object v2, Lׅ/rw1;->В:Lׅ/rw1;

    .line 269
    .line 270
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_d

    .line 275
    .line 276
    goto :goto_6

    .line 277
    :cond_d
    sget-object v2, Lׅ/qw1;->В:Lׅ/qw1;

    .line 278
    .line 279
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-eqz v1, :cond_13

    .line 284
    .line 285
    :goto_6
    const/4 v3, -0x1

    .line 286
    goto :goto_5

    .line 287
    :goto_7
    if-ltz v3, :cond_10

    .line 288
    .line 289
    iget-wide v1, v9, Lׅ/pw1;->Х:J

    .line 290
    .line 291
    cmp-long v4, v1, v16

    .line 292
    .line 293
    if-lez v4, :cond_10

    .line 294
    .line 295
    iget-wide v1, v9, Lׅ/pw1;->А:J

    .line 296
    .line 297
    cmp-long v4, v1, v16

    .line 298
    .line 299
    if-ltz v4, :cond_10

    .line 300
    .line 301
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 302
    .line 303
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 304
    .line 305
    if-eqz v1, :cond_e

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_e
    iget-object v1, v0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 309
    .line 310
    int-to-long v2, v3

    .line 311
    const/4 v4, 0x1

    .line 312
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 313
    .line 314
    .line 315
    iget-object v1, v0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 316
    .line 317
    iget-wide v2, v9, Lׅ/pw1;->Х:J

    .line 318
    .line 319
    invoke-virtual {v1, v14, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 320
    .line 321
    .line 322
    iget-object v1, v0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 323
    .line 324
    iget-wide v2, v9, Lׅ/pw1;->А:J

    .line 325
    .line 326
    const/4 v4, 0x3

    .line 327
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 328
    .line 329
    .line 330
    iget-object v1, v0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 331
    .line 332
    iget-wide v2, v9, Lׅ/pw1;->X:J

    .line 333
    .line 334
    const/4 v4, 0x4

    .line 335
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 336
    .line 337
    .line 338
    iget-object v1, v0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 339
    .line 340
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-nez v1, :cond_f

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_f
    iget-object v1, v0, Lׅ/zp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 348
    .line 349
    iget-wide v2, v9, Lׅ/pw1;->В:J

    .line 350
    .line 351
    const/4 v4, 0x1

    .line 352
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 353
    .line 354
    .line 355
    iget-object v1, v0, Lׅ/zp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 356
    .line 357
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 358
    .line 359
    .line 360
    iget-object v1, v0, Lׅ/zp;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 361
    .line 362
    iget-wide v2, v9, Lׅ/pw1;->В:J

    .line 363
    .line 364
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 365
    .line 366
    .line 367
    iget-object v1, v0, Lׅ/zp;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 368
    .line 369
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 370
    .line 371
    .line 372
    :cond_10
    :goto_8
    if-gtz v12, :cond_12

    .line 373
    .line 374
    const/4 v1, -0x2

    .line 375
    if-ne v12, v1, :cond_11

    .line 376
    .line 377
    goto :goto_9

    .line 378
    :cond_11
    iget-wide v1, v9, Lׅ/pw1;->Х:J

    .line 379
    .line 380
    cmp-long v3, v1, v16

    .line 381
    .line 382
    if-gtz v3, :cond_12

    .line 383
    .line 384
    iget-boolean v1, v0, Lׅ/zp;->X:Z

    .line 385
    .line 386
    if-eqz v1, :cond_12

    .line 387
    .line 388
    iget-object v1, v0, Lׅ/zp;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 389
    .line 390
    iget-wide v2, v5, Lׅ/sp;->B:J

    .line 391
    .line 392
    const/4 v4, 0x1

    .line 393
    invoke-virtual {v1, v4, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 394
    .line 395
    .line 396
    iget-object v1, v0, Lׅ/zp;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 397
    .line 398
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 399
    .line 400
    .line 401
    :cond_12
    :goto_9
    return-void

    .line 402
    :cond_13
    new-instance v1, Lׅ/zm;

    .line 403
    .line 404
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 405
    .line 406
    .line 407
    throw v1

    .line 408
    :cond_14
    move-object v5, v13

    .line 409
    new-instance v1, Ljava/lang/AssertionError;

    .line 410
    .line 411
    invoke-direct {v1, v5}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    throw v1
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zp;->Р:Lׅ/pp;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/pp;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/zp;->p:Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/zp;->О:Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/zp;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lׅ/zp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lׅ/zp;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lׅ/zp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lׅ/zp;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lׅ/zp;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lׅ/zp;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lׅ/zp;->a:Landroid/database/sqlite/SQLiteStatement;

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lׅ/zp;->b:Landroid/database/sqlite/SQLiteStatement;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lׅ/zp;->d:Landroid/database/sqlite/SQLiteStatement;

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lׅ/zp;->e:Landroid/database/sqlite/SQLiteStatement;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final x(JLׅ/aq;Ljava/lang/String;Lׅ/sp;JI)I
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p5

    .line 4
    .line 5
    move-wide/from16 v13, p6

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const-wide/16 v16, 0x0

    .line 9
    .line 10
    cmp-long v2, v13, v16

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    const/16 v18, 0x1

    .line 15
    .line 16
    :goto_0
    move-object/from16 v6, p3

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/16 v18, 0x0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :goto_1
    iget-object v2, v6, Lׅ/aq;->X:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/16 v19, 0x0

    .line 31
    .line 32
    :goto_2
    if-ge v7, v3, :cond_1b

    .line 33
    .line 34
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v9

    .line 38
    add-int/lit8 v20, v7, 0x1

    .line 39
    .line 40
    move-object v7, v9

    .line 41
    check-cast v7, Lׅ/rp;

    .line 42
    .line 43
    iget-boolean v9, v7, Lׅ/rp;->А:Z

    .line 44
    .line 45
    if-nez v9, :cond_1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    iget-object v9, v7, Lׅ/rp;->B:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v10

    .line 54
    if-nez v10, :cond_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_2
    if-ne v10, v1, :cond_3

    .line 58
    .line 59
    :goto_3
    move/from16 v7, v20

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    iget-wide v10, v5, Lׅ/sp;->B:J

    .line 63
    .line 64
    if-nez v18, :cond_4

    .line 65
    .line 66
    iget-object v12, v0, Lׅ/zp;->d:Landroid/database/sqlite/SQLiteStatement;

    .line 67
    .line 68
    invoke-virtual {v12, v1, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 69
    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    iget-object v12, v0, Lׅ/zp;->e:Landroid/database/sqlite/SQLiteStatement;

    .line 73
    .line 74
    invoke-virtual {v12, v1, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 75
    .line 76
    .line 77
    :goto_4
    const/4 v10, 0x2

    .line 78
    move-object/from16 v11, p4

    .line 79
    .line 80
    invoke-virtual {v12, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const/16 v21, 0x2

    .line 84
    .line 85
    iget-object v10, v7, Lׅ/rp;->Х:Ljava/lang/String;

    .line 86
    .line 87
    const/16 v22, 0x0

    .line 88
    .line 89
    const/4 v15, 0x3

    .line 90
    invoke-virtual {v12, v15, v10}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    if-nez v10, :cond_5

    .line 98
    .line 99
    const-string v10, ""

    .line 100
    .line 101
    :cond_5
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    if-nez v12, :cond_7

    .line 106
    .line 107
    if-nez v18, :cond_6

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    move v1, v4

    .line 111
    :goto_5
    move v4, v1

    .line 112
    :goto_6
    const/4 v10, -0x1

    .line 113
    goto/16 :goto_d

    .line 114
    .line 115
    :cond_7
    iget-object v12, v0, Lׅ/zp;->H:[J

    .line 116
    .line 117
    const/16 v30, 0x3

    .line 118
    .line 119
    array-length v15, v12

    .line 120
    const/4 v8, 0x4

    .line 121
    if-lt v15, v8, :cond_1a

    .line 122
    .line 123
    const/4 v1, 0x0

    .line 124
    const/4 v15, 0x0

    .line 125
    const/16 v31, 0x1

    .line 126
    .line 127
    :goto_7
    if-ge v15, v8, :cond_a

    .line 128
    .line 129
    move-object/from16 v32, v2

    .line 130
    .line 131
    const/16 v2, 0x7c

    .line 132
    .line 133
    invoke-static {v10, v2, v1, v8}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-le v2, v1, :cond_9

    .line 138
    .line 139
    sub-int v25, v2, v1

    .line 140
    .line 141
    const-wide/high16 v27, -0x8000000000000000L

    .line 142
    .line 143
    const/16 v29, 0x0

    .line 144
    .line 145
    const/16 v26, 0xa

    .line 146
    .line 147
    move/from16 v24, v1

    .line 148
    .line 149
    move-object/from16 v23, v10

    .line 150
    .line 151
    invoke-static/range {v23 .. v29}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 152
    .line 153
    .line 154
    move-result-wide v24

    .line 155
    const-wide/high16 v26, -0x8000000000000000L

    .line 156
    .line 157
    cmp-long v1, v24, v26

    .line 158
    .line 159
    if-eqz v1, :cond_8

    .line 160
    .line 161
    aput-wide v24, v12, v15

    .line 162
    .line 163
    add-int/lit8 v1, v2, 0x1

    .line 164
    .line 165
    add-int/lit8 v15, v15, 0x1

    .line 166
    .line 167
    move-object/from16 v2, v32

    .line 168
    .line 169
    goto :goto_7

    .line 170
    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 171
    .line 172
    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v1

    .line 176
    :cond_9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 177
    .line 178
    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw v1

    .line 182
    :cond_a
    move-object/from16 v32, v2

    .line 183
    .line 184
    aget-wide v23, v12, v22

    .line 185
    .line 186
    cmp-long v2, v23, v16

    .line 187
    .line 188
    if-lez v2, :cond_19

    .line 189
    .line 190
    move v8, v3

    .line 191
    aget-wide v2, v12, v31

    .line 192
    .line 193
    long-to-int v3, v2

    .line 194
    move v2, v4

    .line 195
    aget-wide v4, v12, v21

    .line 196
    .line 197
    long-to-int v5, v4

    .line 198
    move v15, v5

    .line 199
    aget-wide v4, v12, v30

    .line 200
    .line 201
    long-to-int v12, v4

    .line 202
    invoke-virtual {v10, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    const/4 v1, 0x1

    .line 207
    if-nez v18, :cond_c

    .line 208
    .line 209
    if-ne v3, v1, :cond_b

    .line 210
    .line 211
    if-gez v15, :cond_c

    .line 212
    .line 213
    :cond_b
    const/16 v21, 0x1

    .line 214
    .line 215
    goto :goto_8

    .line 216
    :cond_c
    move/from16 v21, v2

    .line 217
    .line 218
    :goto_8
    if-gez v12, :cond_d

    .line 219
    .line 220
    move/from16 v4, v21

    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_d
    if-nez v18, :cond_e

    .line 224
    .line 225
    if-gez v15, :cond_f

    .line 226
    .line 227
    iget-object v2, v7, Lׅ/rp;->A:Ljava/lang/String;

    .line 228
    .line 229
    const-string v3, "saveCueTracks !duration for="

    .line 230
    .line 231
    const-string v5, "CueProcessor"

    .line 232
    .line 233
    invoke-static {v3, v2, v5}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const/4 v15, 0x0

    .line 237
    goto :goto_9

    .line 238
    :cond_e
    move/from16 v15, p8

    .line 239
    .line 240
    :cond_f
    :goto_9
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    const/4 v3, 0x0

    .line 245
    const/4 v5, 0x0

    .line 246
    const/16 v25, 0x0

    .line 247
    .line 248
    :goto_a
    iget-object v13, v0, Lׅ/zp;->Р:Lׅ/pp;

    .line 249
    .line 250
    if-ge v5, v2, :cond_14

    .line 251
    .line 252
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v14

    .line 256
    add-int/lit8 v26, v5, 0x1

    .line 257
    .line 258
    check-cast v14, Lׅ/bq;

    .line 259
    .line 260
    iget-object v5, v14, Lׅ/bq;->x:Ljava/util/ArrayList;

    .line 261
    .line 262
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    if-nez v5, :cond_13

    .line 267
    .line 268
    if-eqz v3, :cond_11

    .line 269
    .line 270
    invoke-virtual {v3}, Lׅ/bq;->X()I

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    invoke-virtual {v14}, Lׅ/bq;->X()I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    const/4 v10, -0x1

    .line 279
    if-eq v1, v10, :cond_11

    .line 280
    .line 281
    sub-int/2addr v1, v5

    .line 282
    if-lez v1, :cond_11

    .line 283
    .line 284
    move v11, v1

    .line 285
    iget-object v1, v0, Lׅ/zp;->Р:Lׅ/pp;

    .line 286
    .line 287
    move-object/from16 v5, p5

    .line 288
    .line 289
    move/from16 v27, v2

    .line 290
    .line 291
    move-object/from16 v28, v14

    .line 292
    .line 293
    const/16 v14, 0x100

    .line 294
    .line 295
    const/16 v31, 0x1

    .line 296
    .line 297
    move v10, v8

    .line 298
    move-object v8, v3

    .line 299
    move-wide/from16 v2, v23

    .line 300
    .line 301
    move/from16 v23, v10

    .line 302
    .line 303
    move-object/from16 v24, v9

    .line 304
    .line 305
    move-wide/from16 v9, p1

    .line 306
    .line 307
    invoke-virtual/range {v1 .. v12}, Lׅ/pp;->В(JLjava/lang/String;Lׅ/sp;Lׅ/aq;Lׅ/rp;Lׅ/bq;JII)Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    iget-object v5, v13, Lׅ/pp;->y:Lׅ/c7;

    .line 312
    .line 313
    iget v5, v5, Lׅ/c7;->B:I

    .line 314
    .line 315
    if-ne v5, v14, :cond_10

    .line 316
    .line 317
    invoke-virtual {v0}, Lׅ/zp;->В()V

    .line 318
    .line 319
    .line 320
    :cond_10
    if-eqz v1, :cond_12

    .line 321
    .line 322
    add-int/lit8 v25, v25, 0x1

    .line 323
    .line 324
    goto :goto_b

    .line 325
    :cond_11
    move/from16 v27, v2

    .line 326
    .line 327
    move-object/from16 v28, v14

    .line 328
    .line 329
    move-wide/from16 v2, v23

    .line 330
    .line 331
    const/16 v31, 0x1

    .line 332
    .line 333
    move/from16 v23, v8

    .line 334
    .line 335
    move-object/from16 v24, v9

    .line 336
    .line 337
    :cond_12
    :goto_b
    move-object/from16 v6, p3

    .line 338
    .line 339
    move-object/from16 v11, p4

    .line 340
    .line 341
    move-wide/from16 v13, p6

    .line 342
    .line 343
    move/from16 v8, v23

    .line 344
    .line 345
    move-object/from16 v9, v24

    .line 346
    .line 347
    move/from16 v5, v26

    .line 348
    .line 349
    const/4 v1, 0x1

    .line 350
    move-wide/from16 v23, v2

    .line 351
    .line 352
    move/from16 v2, v27

    .line 353
    .line 354
    move-object/from16 v3, v28

    .line 355
    .line 356
    goto :goto_a

    .line 357
    :cond_13
    move/from16 v27, v2

    .line 358
    .line 359
    move/from16 v33, v8

    .line 360
    .line 361
    move-object v8, v3

    .line 362
    move-wide/from16 v2, v23

    .line 363
    .line 364
    move/from16 v23, v33

    .line 365
    .line 366
    move-wide v5, v2

    .line 367
    move-object v3, v8

    .line 368
    move/from16 v8, v23

    .line 369
    .line 370
    move-wide/from16 v23, v5

    .line 371
    .line 372
    move-object/from16 v6, p3

    .line 373
    .line 374
    move-object/from16 v11, p4

    .line 375
    .line 376
    move-wide/from16 v13, p6

    .line 377
    .line 378
    move/from16 v5, v26

    .line 379
    .line 380
    move/from16 v2, v27

    .line 381
    .line 382
    goto/16 :goto_a

    .line 383
    .line 384
    :cond_14
    move v14, v8

    .line 385
    move-object v8, v3

    .line 386
    move-wide/from16 v2, v23

    .line 387
    .line 388
    move/from16 v23, v14

    .line 389
    .line 390
    move-object/from16 v24, v9

    .line 391
    .line 392
    const/16 v14, 0x100

    .line 393
    .line 394
    const/16 v31, 0x1

    .line 395
    .line 396
    if-eqz v8, :cond_16

    .line 397
    .line 398
    invoke-static/range {v24 .. v24}, Lkotlin/collections/CollectionsKt;->О(Ljava/util/List;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    if-ne v8, v1, :cond_16

    .line 403
    .line 404
    invoke-virtual {v8}, Lׅ/bq;->X()I

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    const/4 v10, -0x1

    .line 409
    if-eq v15, v10, :cond_16

    .line 410
    .line 411
    sub-int v11, v15, v1

    .line 412
    .line 413
    if-lez v11, :cond_16

    .line 414
    .line 415
    iget-object v1, v0, Lׅ/zp;->Р:Lׅ/pp;

    .line 416
    .line 417
    move-wide/from16 v9, p1

    .line 418
    .line 419
    move-object/from16 v6, p3

    .line 420
    .line 421
    move-object/from16 v5, p5

    .line 422
    .line 423
    invoke-virtual/range {v1 .. v12}, Lׅ/pp;->В(JLjava/lang/String;Lׅ/sp;Lׅ/aq;Lׅ/rp;Lׅ/bq;JII)Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    iget-object v4, v13, Lׅ/pp;->y:Lׅ/c7;

    .line 428
    .line 429
    iget v4, v4, Lׅ/c7;->B:I

    .line 430
    .line 431
    if-ne v4, v14, :cond_15

    .line 432
    .line 433
    invoke-virtual {v0}, Lׅ/zp;->В()V

    .line 434
    .line 435
    .line 436
    :cond_15
    if-eqz v1, :cond_17

    .line 437
    .line 438
    add-int/lit8 v25, v25, 0x1

    .line 439
    .line 440
    goto :goto_c

    .line 441
    :cond_16
    move-object/from16 v5, p5

    .line 442
    .line 443
    :cond_17
    :goto_c
    if-lez v25, :cond_18

    .line 444
    .line 445
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 446
    .line 447
    .line 448
    new-instance v1, Lׅ/qp;

    .line 449
    .line 450
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 451
    .line 452
    .line 453
    iput-wide v2, v1, Lׅ/qp;->В:J

    .line 454
    .line 455
    iput-object v5, v1, Lׅ/qp;->B:Lׅ/sp;

    .line 456
    .line 457
    iget-object v2, v13, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 458
    .line 459
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    add-int/lit8 v19, v19, 0x1

    .line 463
    .line 464
    :cond_18
    move-object/from16 v6, p3

    .line 465
    .line 466
    move-wide/from16 v13, p6

    .line 467
    .line 468
    move/from16 v7, v20

    .line 469
    .line 470
    move/from16 v4, v21

    .line 471
    .line 472
    move/from16 v3, v23

    .line 473
    .line 474
    move-object/from16 v2, v32

    .line 475
    .line 476
    const/4 v1, 0x1

    .line 477
    goto/16 :goto_2

    .line 478
    .line 479
    :cond_19
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 480
    .line 481
    invoke-direct {v1, v10}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    throw v1

    .line 485
    :cond_1a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 486
    .line 487
    array-length v2, v12

    .line 488
    const-string v3, "values.size="

    .line 489
    .line 490
    invoke-static {v2, v3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    throw v1

    .line 498
    :cond_1b
    move v2, v4

    .line 499
    goto/16 :goto_6

    .line 500
    .line 501
    :goto_d
    if-nez v18, :cond_1c

    .line 502
    .line 503
    invoke-virtual {v0}, Lׅ/zp;->В()V

    .line 504
    .line 505
    .line 506
    :cond_1c
    if-nez v4, :cond_1d

    .line 507
    .line 508
    return v19

    .line 509
    :cond_1d
    if-nez v19, :cond_1e

    .line 510
    .line 511
    return v10

    .line 512
    :cond_1e
    const/4 v1, -0x2

    .line 513
    return v1
.end method

.method public final y(ZLׅ/aq;ILjava/lang/String;Ljava/lang/StringBuilder;J)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-wide/from16 v3, p6

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/aq;->X:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-nez v5, :cond_0

    .line 16
    .line 17
    const/16 p2, 0x0

    .line 18
    .line 19
    goto/16 :goto_a

    .line 20
    .line 21
    :cond_0
    const/4 v5, 0x1

    .line 22
    iget-object v7, v0, Lׅ/zp;->с:Landroid/database/sqlite/SQLiteStatement;

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v7, v5, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v10, 0x0

    .line 35
    :goto_0
    if-ge v10, v8, :cond_10

    .line 36
    .line 37
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    add-int/lit8 v10, v10, 0x1

    .line 42
    .line 43
    check-cast v11, Lׅ/rp;

    .line 44
    .line 45
    iget-object v12, v11, Lׅ/rp;->В:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v12}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v13

    .line 55
    if-nez v13, :cond_2

    .line 56
    .line 57
    :goto_1
    move/from16 v14, p3

    .line 58
    .line 59
    const/16 p2, 0x0

    .line 60
    .line 61
    goto/16 :goto_8

    .line 62
    .line 63
    :cond_2
    iget-object v13, v11, Lׅ/rp;->B:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v13

    .line 69
    if-ge v13, v5, :cond_3

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    sget-object v13, Lׅ/z30;->P:[Ljava/lang/String;

    .line 73
    .line 74
    array-length v13, v13

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    invoke-static/range {p4 .. p4}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v12

    .line 81
    invoke-static/range {p4 .. p4}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    move-object/from16 v6, p4

    .line 86
    .line 87
    move-object v5, v14

    .line 88
    const/16 p2, 0x0

    .line 89
    .line 90
    move/from16 v14, p3

    .line 91
    .line 92
    goto/16 :goto_7

    .line 93
    .line 94
    :cond_4
    move/from16 v14, p3

    .line 95
    .line 96
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 97
    .line 98
    .line 99
    invoke-static {v12}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    const/16 v16, -0x1

    .line 104
    .line 105
    const/16 p2, 0x0

    .line 106
    .line 107
    const/4 v6, 0x2

    .line 108
    const-string v17, ""

    .line 109
    .line 110
    if-ltz v15, :cond_7

    .line 111
    .line 112
    if-ge v15, v13, :cond_7

    .line 113
    .line 114
    invoke-static {v12}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v7, v6, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    if-nez v5, :cond_5

    .line 126
    .line 127
    move-object/from16 v5, v17

    .line 128
    .line 129
    :cond_5
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 130
    .line 131
    .line 132
    move-result v18

    .line 133
    if-lez v18, :cond_6

    .line 134
    .line 135
    move-object v12, v5

    .line 136
    goto :goto_2

    .line 137
    :cond_6
    const/4 v15, -0x1

    .line 138
    :cond_7
    :goto_2
    if-ltz v15, :cond_9

    .line 139
    .line 140
    if-lt v15, v13, :cond_8

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_8
    move-object v5, v12

    .line 144
    move v12, v15

    .line 145
    goto :goto_6

    .line 146
    :cond_9
    :goto_3
    invoke-static {v12}, Lׅ/vp0;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-static {v5}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    new-instance v15, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v12, ".%"

    .line 163
    .line 164
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    invoke-virtual {v7, v6, v12}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    if-nez v6, :cond_a

    .line 179
    .line 180
    move-object/from16 v6, v17

    .line 181
    .line 182
    :cond_a
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    if-lez v12, :cond_b

    .line 187
    .line 188
    invoke-static {v6}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    move v12, v5

    .line 193
    move-object v5, v6

    .line 194
    goto :goto_6

    .line 195
    :cond_b
    iget-object v6, v0, Lׅ/zp;->a:Landroid/database/sqlite/SQLiteStatement;

    .line 196
    .line 197
    const/4 v12, 0x1

    .line 198
    invoke-virtual {v6, v12, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 199
    .line 200
    .line 201
    move-object v15, v5

    .line 202
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 203
    .line 204
    .line 205
    move-result-wide v5

    .line 206
    long-to-int v6, v5

    .line 207
    if-ne v6, v12, :cond_d

    .line 208
    .line 209
    iget-object v5, v0, Lׅ/zp;->b:Landroid/database/sqlite/SQLiteStatement;

    .line 210
    .line 211
    invoke-virtual {v5, v12, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    if-nez v5, :cond_c

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_c
    move-object/from16 v17, v5

    .line 222
    .line 223
    :goto_4
    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    if-lez v5, :cond_d

    .line 228
    .line 229
    invoke-static/range {v17 .. v17}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    move-result v16

    .line 233
    if-ltz v16, :cond_d

    .line 234
    .line 235
    move-object/from16 v5, v17

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_d
    move-object v5, v15

    .line 239
    :goto_5
    move/from16 v12, v16

    .line 240
    .line 241
    :goto_6
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    :goto_7
    if-nez p1, :cond_e

    .line 249
    .line 250
    if-ltz v12, :cond_f

    .line 251
    .line 252
    if-ge v12, v13, :cond_f

    .line 253
    .line 254
    :cond_e
    const/4 v13, 0x1

    .line 255
    goto :goto_9

    .line 256
    :cond_f
    :goto_8
    const/4 v5, 0x1

    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :goto_9
    iput-boolean v13, v11, Lׅ/rp;->А:Z

    .line 260
    .line 261
    iput-object v6, v11, Lׅ/rp;->A:Ljava/lang/String;

    .line 262
    .line 263
    iput v12, v11, Lׅ/rp;->х:I

    .line 264
    .line 265
    iput-object v5, v11, Lׅ/rp;->Х:Ljava/lang/String;

    .line 266
    .line 267
    add-int/lit8 v9, v9, 0x1

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_10
    const/16 p2, 0x0

    .line 271
    .line 272
    const/4 v13, 0x1

    .line 273
    if-nez v9, :cond_11

    .line 274
    .line 275
    :goto_a
    return p2

    .line 276
    :cond_11
    return v13
.end method

.method public final А()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "folder_files"

    .line 3
    .line 4
    iget-object v2, p0, Lׅ/zp;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    iget-boolean v3, p0, Lׅ/zp;->X:Z

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    new-instance v4, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v5, "updated_at<"

    .line 13
    .line 14
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v5, p0, Lׅ/zp;->A:J

    .line 18
    .line 19
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v5, " AND folder_id IN (SELECT _id FROM folders WHERE is_cue>=1) AND folder_id NOT IN (SELECT virtual_folder_id FROM cue_parse_states WHERE state=0 AND virtual_folder_id IS NOT NULL)"

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v2, v1, v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x0

    .line 37
    :goto_0
    const-string v5, "folder_id IN (SELECT _id FROM folders WHERE is_cue>=1) AND EXISTS(SELECT 1 FROM folder_files AS t2 WHERE t2.folder_id=folder_files.folder_id AND t2.track_number=folder_files.track_number AND folder_files._id > t2._id)"

    .line 38
    .line 39
    invoke-virtual {v2, v1, v5, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, Lׅ/zp;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/2addr v0, v4

    .line 51
    iput v0, p0, Lׅ/zp;->y:I

    .line 52
    .line 53
    return-void
.end method

.method public final В()V
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/zp;->Р:Lׅ/pp;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/pp;->y:Lׅ/c7;

    .line 6
    .line 7
    iget v2, v2, Lׅ/c7;->B:I

    .line 8
    .line 9
    if-nez v2, :cond_1

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    iget-object v1, v0, Lׅ/zp;->Р:Lׅ/pp;

    .line 22
    .line 23
    iget-boolean v2, v0, Lׅ/zp;->X:Z

    .line 24
    .line 25
    iget-object v3, v1, Lׅ/pp;->y:Lׅ/c7;

    .line 26
    .line 27
    iget v3, v3, Lׅ/c7;->B:I

    .line 28
    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    iget-object v5, v1, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_2

    .line 38
    .line 39
    :goto_1
    const/4 v4, 0x0

    .line 40
    goto/16 :goto_15

    .line 41
    .line 42
    :cond_2
    sget-boolean v5, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 43
    .line 44
    sget-boolean v5, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 45
    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    const/4 v5, 0x0

    .line 50
    const/4 v6, 0x0

    .line 51
    :goto_2
    if-ge v5, v3, :cond_16

    .line 52
    .line 53
    iget-object v11, v1, Lׅ/pp;->y:Lׅ/c7;

    .line 54
    .line 55
    iget-object v11, v11, Lׅ/c7;->А:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v11, [Ljava/lang/Object;

    .line 58
    .line 59
    aget-object v11, v11, v5

    .line 60
    .line 61
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;

    .line 62
    .line 63
    if-nez v11, :cond_4

    .line 64
    .line 65
    move/from16 v19, v2

    .line 66
    .line 67
    move/from16 v32, v3

    .line 68
    .line 69
    move/from16 v20, v5

    .line 70
    .line 71
    move/from16 v21, v6

    .line 72
    .line 73
    goto/16 :goto_12

    .line 74
    .line 75
    :cond_4
    iget-object v12, v1, Lׅ/pp;->X:Lׅ/uj;

    .line 76
    .line 77
    iget-wide v13, v1, Lׅ/pp;->A:J

    .line 78
    .line 79
    iget-object v15, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->B:Lׅ/sp;

    .line 80
    .line 81
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const-wide/16 v16, 0x0

    .line 85
    .line 86
    iget-wide v7, v15, Lׅ/sp;->B:J

    .line 87
    .line 88
    iget-object v4, v15, Lׅ/sp;->y:Ljava/lang/String;

    .line 89
    .line 90
    iget v9, v15, Lׅ/sp;->В:I

    .line 91
    .line 92
    const/4 v10, 0x3

    .line 93
    if-eqz v9, :cond_8

    .line 94
    .line 95
    move/from16 v19, v2

    .line 96
    .line 97
    const/4 v2, 0x1

    .line 98
    if-eq v9, v2, :cond_6

    .line 99
    .line 100
    if-eq v9, v10, :cond_5

    .line 101
    .line 102
    move/from16 v20, v5

    .line 103
    .line 104
    move/from16 v21, v6

    .line 105
    .line 106
    :goto_3
    const/4 v2, 0x0

    .line 107
    goto/16 :goto_7

    .line 108
    .line 109
    :cond_5
    move/from16 v20, v5

    .line 110
    .line 111
    move/from16 v21, v6

    .line 112
    .line 113
    goto/16 :goto_7

    .line 114
    .line 115
    :cond_6
    iget-object v9, v1, Lׅ/pp;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 116
    .line 117
    move/from16 v20, v5

    .line 118
    .line 119
    move/from16 v21, v6

    .line 120
    .line 121
    iget-wide v5, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->X:J

    .line 122
    .line 123
    invoke-virtual {v9, v2, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 124
    .line 125
    .line 126
    const/4 v2, 0x2

    .line 127
    invoke-virtual {v9, v2, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 128
    .line 129
    .line 130
    if-nez v4, :cond_7

    .line 131
    .line 132
    invoke-virtual {v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 133
    .line 134
    .line 135
    :goto_4
    const/4 v4, 0x4

    .line 136
    goto :goto_5

    .line 137
    :cond_7
    invoke-virtual {v9, v10, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :goto_5
    invoke-virtual {v9, v4, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v9}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 145
    .line 146
    .line 147
    iput v2, v15, Lׅ/sp;->В:I

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    move/from16 v19, v2

    .line 151
    .line 152
    move/from16 v20, v5

    .line 153
    .line 154
    move/from16 v21, v6

    .line 155
    .line 156
    const/4 v2, 0x2

    .line 157
    iget-object v5, v1, Lׅ/pp;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 158
    .line 159
    iget-object v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 160
    .line 161
    const/4 v7, 0x1

    .line 162
    invoke-virtual {v5, v7, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 163
    .line 164
    .line 165
    iget-object v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v5, v2, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 168
    .line 169
    .line 170
    iget-object v2, v15, Lׅ/sp;->A:Ljava/lang/String;

    .line 171
    .line 172
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5, v10, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 179
    .line 180
    new-instance v7, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    const/4 v7, 0x4

    .line 196
    invoke-virtual {v5, v7, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-wide v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->X:J

    .line 200
    .line 201
    const/4 v8, 0x5

    .line 202
    invoke-virtual {v5, v8, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 203
    .line 204
    .line 205
    const/4 v6, 0x6

    .line 206
    invoke-virtual {v5, v6, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 207
    .line 208
    .line 209
    const-wide/16 v6, 0x2

    .line 210
    .line 211
    const/4 v8, 0x7

    .line 212
    invoke-virtual {v5, v8, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 213
    .line 214
    .line 215
    invoke-static {v2}, Lׅ/vp0;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    const/16 v6, 0x8

    .line 220
    .line 221
    invoke-virtual {v5, v6, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iget-object v2, v15, Lׅ/sp;->х:Ljava/lang/String;

    .line 225
    .line 226
    if-nez v2, :cond_9

    .line 227
    .line 228
    const-string v2, ""

    .line 229
    .line 230
    :cond_9
    const/16 v6, 0x9

    .line 231
    .line 232
    invoke-virtual {v5, v6, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-wide v6, v15, Lׅ/sp;->Х:J

    .line 236
    .line 237
    const/16 v2, 0xa

    .line 238
    .line 239
    invoke-virtual {v5, v2, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 240
    .line 241
    .line 242
    const/16 v2, 0xb

    .line 243
    .line 244
    invoke-virtual {v5, v2, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 245
    .line 246
    .line 247
    if-nez v4, :cond_a

    .line 248
    .line 249
    const/16 v2, 0xc

    .line 250
    .line 251
    invoke-virtual {v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 252
    .line 253
    .line 254
    goto :goto_6

    .line 255
    :cond_a
    const/16 v2, 0xc

    .line 256
    .line 257
    invoke-virtual {v5, v2, v4}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 258
    .line 259
    .line 260
    :goto_6
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 261
    .line 262
    .line 263
    move-result-wide v7

    .line 264
    iget-wide v4, v15, Lׅ/sp;->B:J

    .line 265
    .line 266
    cmp-long v2, v4, v16

    .line 267
    .line 268
    if-nez v2, :cond_15

    .line 269
    .line 270
    iput-wide v7, v15, Lׅ/sp;->B:J

    .line 271
    .line 272
    iput v10, v15, Lׅ/sp;->В:I

    .line 273
    .line 274
    const/4 v2, 0x1

    .line 275
    :goto_7
    iget-object v4, v1, Lׅ/pp;->Р:Lׅ/dx;

    .line 276
    .line 277
    iget-object v5, v1, Lׅ/pp;->P:Lׅ/dx;

    .line 278
    .line 279
    iget-object v6, v1, Lׅ/pp;->р:Lׅ/dx;

    .line 280
    .line 281
    iget-object v9, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Х:Ljava/lang/String;

    .line 282
    .line 283
    if-eqz v9, :cond_b

    .line 284
    .line 285
    goto :goto_8

    .line 286
    :cond_b
    iget-object v9, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 287
    .line 288
    :goto_8
    iget-object v15, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->у:Ljava/lang/String;

    .line 289
    .line 290
    iget-object v10, v12, Lׅ/uj;->p:Lׅ/mz;

    .line 291
    .line 292
    move/from16 v22, v2

    .line 293
    .line 294
    move/from16 v32, v3

    .line 295
    .line 296
    invoke-virtual {v12, v15, v10, v5}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 297
    .line 298
    .line 299
    move-result-wide v2

    .line 300
    iget-object v10, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->К:Ljava/lang/String;

    .line 301
    .line 302
    move-object v15, v9

    .line 303
    invoke-virtual {v12, v10, v2, v3}, Lׅ/uj;->B(Ljava/lang/String;J)J

    .line 304
    .line 305
    .line 306
    move-result-wide v9

    .line 307
    move-object/from16 v28, v5

    .line 308
    .line 309
    iget-object v5, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->y:Ljava/lang/String;

    .line 310
    .line 311
    move-object/from16 v23, v15

    .line 312
    .line 313
    iget-object v15, v12, Lׅ/uj;->р:Lׅ/mz;

    .line 314
    .line 315
    move-wide/from16 v26, v9

    .line 316
    .line 317
    invoke-virtual {v12, v5, v15, v4}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 318
    .line 319
    .line 320
    move-result-wide v9

    .line 321
    iget-object v5, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 322
    .line 323
    iget-object v15, v12, Lׅ/uj;->O:Lׅ/mz;

    .line 324
    .line 325
    invoke-virtual {v12, v5, v15, v6}, Lׅ/uj;->А(Ljava/lang/String;Lׅ/mz;Lׅ/dx;)J

    .line 326
    .line 327
    .line 328
    if-nez v22, :cond_d

    .line 329
    .line 330
    iget-object v5, v1, Lׅ/pp;->O:Landroid/database/sqlite/SQLiteStatement;

    .line 331
    .line 332
    const/4 v12, 0x1

    .line 333
    invoke-virtual {v5, v12, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 334
    .line 335
    .line 336
    iget v12, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 337
    .line 338
    move-object/from16 v31, v6

    .line 339
    .line 340
    move-wide/from16 v33, v7

    .line 341
    .line 342
    int-to-long v6, v12

    .line 343
    const/4 v8, 0x2

    .line 344
    invoke-virtual {v5, v8, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 348
    .line 349
    .line 350
    move-result-wide v5

    .line 351
    cmp-long v7, v5, v16

    .line 352
    .line 353
    if-nez v7, :cond_c

    .line 354
    .line 355
    const/4 v7, 0x1

    .line 356
    goto :goto_9

    .line 357
    :cond_c
    const/4 v7, 0x0

    .line 358
    :goto_9
    move/from16 v22, v7

    .line 359
    .line 360
    move-wide v7, v5

    .line 361
    goto :goto_a

    .line 362
    :cond_d
    move-object/from16 v31, v6

    .line 363
    .line 364
    move-wide/from16 v33, v7

    .line 365
    .line 366
    move-wide/from16 v7, v16

    .line 367
    .line 368
    :goto_a
    if-nez v22, :cond_11

    .line 369
    .line 370
    iget-object v15, v1, Lׅ/pp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 371
    .line 372
    iget-object v5, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 373
    .line 374
    const/4 v6, 0x1

    .line 375
    invoke-virtual {v15, v6, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const/4 v5, 0x2

    .line 379
    invoke-virtual {v15, v5, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 380
    .line 381
    .line 382
    move-object/from16 v5, v23

    .line 383
    .line 384
    const/4 v6, 0x3

    .line 385
    invoke-virtual {v15, v6, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 386
    .line 387
    .line 388
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->x:I

    .line 389
    .line 390
    move-wide/from16 v35, v13

    .line 391
    .line 392
    int-to-long v12, v6

    .line 393
    const/4 v6, 0x4

    .line 394
    invoke-virtual {v15, v6, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 395
    .line 396
    .line 397
    const/4 v6, 0x5

    .line 398
    invoke-virtual {v15, v6, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 399
    .line 400
    .line 401
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Н:I

    .line 402
    .line 403
    int-to-long v12, v6

    .line 404
    const/4 v6, 0x6

    .line 405
    invoke-virtual {v15, v6, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 406
    .line 407
    .line 408
    iget-object v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Р:Ljava/lang/String;

    .line 409
    .line 410
    const/4 v12, 0x7

    .line 411
    invoke-virtual {v15, v12, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 412
    .line 413
    .line 414
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->P:I

    .line 415
    .line 416
    int-to-long v12, v6

    .line 417
    const/16 v6, 0x8

    .line 418
    .line 419
    invoke-virtual {v15, v6, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 420
    .line 421
    .line 422
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 423
    .line 424
    int-to-long v12, v6

    .line 425
    const/16 v6, 0x9

    .line 426
    .line 427
    invoke-virtual {v15, v6, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 428
    .line 429
    .line 430
    const/16 v6, 0xa

    .line 431
    .line 432
    invoke-virtual {v15, v6, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 433
    .line 434
    .line 435
    const/16 v6, 0xb

    .line 436
    .line 437
    invoke-virtual {v15, v6, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 438
    .line 439
    .line 440
    move-wide/from16 v12, v26

    .line 441
    .line 442
    const/16 v6, 0xc

    .line 443
    .line 444
    invoke-virtual {v15, v6, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 445
    .line 446
    .line 447
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->H:I

    .line 448
    .line 449
    int-to-long v12, v6

    .line 450
    const/16 v14, 0xd

    .line 451
    .line 452
    invoke-virtual {v15, v14, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 453
    .line 454
    .line 455
    iget-object v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->р:Ljava/lang/String;

    .line 456
    .line 457
    if-nez v6, :cond_e

    .line 458
    .line 459
    const/16 v12, 0xe

    .line 460
    .line 461
    invoke-virtual {v15, v12}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 462
    .line 463
    .line 464
    :goto_b
    const/16 v6, 0xf

    .line 465
    .line 466
    goto :goto_c

    .line 467
    :cond_e
    const/16 v12, 0xe

    .line 468
    .line 469
    invoke-virtual {v15, v12, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 470
    .line 471
    .line 472
    goto :goto_b

    .line 473
    :goto_c
    invoke-virtual {v15, v6, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v15}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 477
    .line 478
    .line 479
    move-result v6

    .line 480
    if-nez v6, :cond_f

    .line 481
    .line 482
    const/4 v6, 0x1

    .line 483
    goto :goto_d

    .line 484
    :cond_f
    const/4 v6, 0x0

    .line 485
    :goto_d
    if-nez v6, :cond_10

    .line 486
    .line 487
    if-eqz v19, :cond_10

    .line 488
    .line 489
    iget-object v12, v1, Lׅ/pp;->p:Lׅ/w30;

    .line 490
    .line 491
    iget-object v13, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Х:Ljava/lang/String;

    .line 492
    .line 493
    const/16 v30, 0x0

    .line 494
    .line 495
    move-object/from16 v29, v4

    .line 496
    .line 497
    move-wide/from16 v23, v7

    .line 498
    .line 499
    move-object/from16 v22, v12

    .line 500
    .line 501
    move-object/from16 v25, v13

    .line 502
    .line 503
    invoke-virtual/range {v22 .. v31}, Lׅ/w30;->В(JLjava/lang/String;JLׅ/dx;Lׅ/dx;Lׅ/dx;Lׅ/dx;)V

    .line 504
    .line 505
    .line 506
    :goto_e
    move-wide/from16 v12, v26

    .line 507
    .line 508
    goto :goto_f

    .line 509
    :cond_10
    move-object/from16 v29, v4

    .line 510
    .line 511
    goto :goto_e

    .line 512
    :cond_11
    move-object/from16 v29, v4

    .line 513
    .line 514
    move-wide/from16 v35, v13

    .line 515
    .line 516
    move-object/from16 v5, v23

    .line 517
    .line 518
    move-wide/from16 v12, v26

    .line 519
    .line 520
    move/from16 v6, v22

    .line 521
    .line 522
    :goto_f
    if-eqz v6, :cond_13

    .line 523
    .line 524
    iget-object v4, v1, Lׅ/pp;->o:Landroid/database/sqlite/SQLiteStatement;

    .line 525
    .line 526
    move-wide/from16 v7, v33

    .line 527
    .line 528
    const/4 v15, 0x1

    .line 529
    invoke-virtual {v4, v15, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 530
    .line 531
    .line 532
    iget-object v7, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 533
    .line 534
    const/4 v8, 0x2

    .line 535
    invoke-virtual {v4, v8, v7}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 536
    .line 537
    .line 538
    move-wide/from16 v7, v35

    .line 539
    .line 540
    const/4 v15, 0x3

    .line 541
    invoke-virtual {v4, v15, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 542
    .line 543
    .line 544
    iget v15, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->A:I

    .line 545
    .line 546
    int-to-long v14, v15

    .line 547
    move/from16 v18, v6

    .line 548
    .line 549
    const/4 v6, 0x4

    .line 550
    invoke-virtual {v4, v6, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 551
    .line 552
    .line 553
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 554
    .line 555
    int-to-long v14, v6

    .line 556
    const/4 v6, 0x5

    .line 557
    invoke-virtual {v4, v6, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 558
    .line 559
    .line 560
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 561
    .line 562
    int-to-long v14, v6

    .line 563
    const/4 v6, 0x6

    .line 564
    invoke-virtual {v4, v6, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 565
    .line 566
    .line 567
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->х:I

    .line 568
    .line 569
    int-to-long v14, v6

    .line 570
    const/4 v6, 0x7

    .line 571
    invoke-virtual {v4, v6, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 572
    .line 573
    .line 574
    const/16 v6, 0x8

    .line 575
    .line 576
    invoke-virtual {v4, v6, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 577
    .line 578
    .line 579
    iget-wide v14, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->X:J

    .line 580
    .line 581
    const/16 v6, 0x9

    .line 582
    .line 583
    invoke-virtual {v4, v6, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 584
    .line 585
    .line 586
    iget v6, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->x:I

    .line 587
    .line 588
    int-to-long v14, v6

    .line 589
    const/16 v6, 0xa

    .line 590
    .line 591
    invoke-virtual {v4, v6, v14, v15}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 592
    .line 593
    .line 594
    const/16 v6, 0xb

    .line 595
    .line 596
    invoke-virtual {v4, v6, v5}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 597
    .line 598
    .line 599
    iget v5, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Н:I

    .line 600
    .line 601
    int-to-long v5, v5

    .line 602
    const/16 v14, 0xc

    .line 603
    .line 604
    invoke-virtual {v4, v14, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 605
    .line 606
    .line 607
    const/16 v14, 0xd

    .line 608
    .line 609
    invoke-virtual {v4, v14, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 610
    .line 611
    .line 612
    const/16 v5, 0xe

    .line 613
    .line 614
    invoke-virtual {v4, v5, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 615
    .line 616
    .line 617
    const/16 v6, 0xf

    .line 618
    .line 619
    invoke-virtual {v4, v6, v12, v13}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 620
    .line 621
    .line 622
    iget v2, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->H:I

    .line 623
    .line 624
    int-to-long v2, v2

    .line 625
    const/16 v5, 0x10

    .line 626
    .line 627
    invoke-virtual {v4, v5, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 628
    .line 629
    .line 630
    const/16 v2, 0x11

    .line 631
    .line 632
    invoke-virtual {v4, v2, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 633
    .line 634
    .line 635
    iget-object v2, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Р:Ljava/lang/String;

    .line 636
    .line 637
    const/16 v3, 0x12

    .line 638
    .line 639
    invoke-virtual {v4, v3, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 640
    .line 641
    .line 642
    iget v2, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->P:I

    .line 643
    .line 644
    int-to-long v2, v2

    .line 645
    const/16 v5, 0x13

    .line 646
    .line 647
    invoke-virtual {v4, v5, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 648
    .line 649
    .line 650
    iget-object v2, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->р:Ljava/lang/String;

    .line 651
    .line 652
    const/16 v3, 0x14

    .line 653
    .line 654
    if-nez v2, :cond_12

    .line 655
    .line 656
    invoke-virtual {v4, v3}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 657
    .line 658
    .line 659
    goto :goto_10

    .line 660
    :cond_12
    invoke-virtual {v4, v3, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 661
    .line 662
    .line 663
    :goto_10
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 664
    .line 665
    .line 666
    move-result-wide v23

    .line 667
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 668
    .line 669
    .line 670
    iget-object v2, v1, Lׅ/pp;->p:Lׅ/w30;

    .line 671
    .line 672
    iget-object v3, v11, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Х:Ljava/lang/String;

    .line 673
    .line 674
    const/16 v30, 0x0

    .line 675
    .line 676
    move-object/from16 v22, v2

    .line 677
    .line 678
    move-object/from16 v25, v3

    .line 679
    .line 680
    move-wide/from16 v26, v12

    .line 681
    .line 682
    invoke-virtual/range {v22 .. v31}, Lׅ/w30;->В(JLjava/lang/String;JLׅ/dx;Lׅ/dx;Lׅ/dx;Lׅ/dx;)V

    .line 683
    .line 684
    .line 685
    goto :goto_11

    .line 686
    :cond_13
    move/from16 v18, v6

    .line 687
    .line 688
    :goto_11
    if-eqz v18, :cond_14

    .line 689
    .line 690
    add-int/lit8 v6, v21, 0x1

    .line 691
    .line 692
    goto :goto_13

    .line 693
    :cond_14
    :goto_12
    move/from16 v6, v21

    .line 694
    .line 695
    :goto_13
    add-int/lit8 v5, v20, 0x1

    .line 696
    .line 697
    move/from16 v2, v19

    .line 698
    .line 699
    move/from16 v3, v32

    .line 700
    .line 701
    goto/16 :goto_2

    .line 702
    .line 703
    :cond_15
    new-instance v1, Ljava/lang/AssertionError;

    .line 704
    .line 705
    invoke-direct {v1, v15}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 706
    .line 707
    .line 708
    throw v1

    .line 709
    :cond_16
    move/from16 v21, v6

    .line 710
    .line 711
    const-wide/16 v16, 0x0

    .line 712
    .line 713
    iget-object v2, v1, Lׅ/pp;->y:Lׅ/c7;

    .line 714
    .line 715
    const/4 v3, 0x0

    .line 716
    iput v3, v2, Lׅ/c7;->B:I

    .line 717
    .line 718
    iget-object v2, v1, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 719
    .line 720
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 721
    .line 722
    .line 723
    move-result v4

    .line 724
    const/4 v5, 0x0

    .line 725
    :cond_17
    :goto_14
    if-ge v5, v4, :cond_18

    .line 726
    .line 727
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v6

    .line 731
    add-int/lit8 v5, v5, 0x1

    .line 732
    .line 733
    check-cast v6, Lׅ/qp;

    .line 734
    .line 735
    iget-object v7, v6, Lׅ/qp;->B:Lׅ/sp;

    .line 736
    .line 737
    iget-wide v7, v7, Lׅ/sp;->B:J

    .line 738
    .line 739
    cmp-long v9, v7, v16

    .line 740
    .line 741
    if-eqz v9, :cond_17

    .line 742
    .line 743
    iget-object v9, v1, Lׅ/pp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 744
    .line 745
    const/4 v15, 0x1

    .line 746
    invoke-virtual {v9, v15, v7, v8}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 747
    .line 748
    .line 749
    iget-object v7, v1, Lׅ/pp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 750
    .line 751
    iget-wide v8, v6, Lׅ/qp;->В:J

    .line 752
    .line 753
    const/4 v6, 0x2

    .line 754
    invoke-virtual {v7, v6, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 755
    .line 756
    .line 757
    iget-object v7, v1, Lׅ/pp;->C:Landroid/database/sqlite/SQLiteStatement;

    .line 758
    .line 759
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 760
    .line 761
    .line 762
    goto :goto_14

    .line 763
    :cond_18
    iget-object v1, v1, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 764
    .line 765
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 766
    .line 767
    .line 768
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 769
    .line 770
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 771
    .line 772
    if-eqz v1, :cond_19

    .line 773
    .line 774
    goto/16 :goto_1

    .line 775
    .line 776
    :cond_19
    move/from16 v4, v21

    .line 777
    .line 778
    :goto_15
    iget v1, v0, Lׅ/zp;->x:I

    .line 779
    .line 780
    add-int/2addr v1, v4

    .line 781
    iput v1, v0, Lׅ/zp;->x:I

    .line 782
    .line 783
    return-void
.end method

.method public final Х(Lcom/maxmpz/audioplayer/rest/RestProvider;)Z
    .locals 15

    .line 1
    iget-object v0, p0, Lׅ/zp;->о:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "SELECT handoff.source_file_id, handoff.cue_sheet, handoff.duration_ms, handoff.file_year, source.name, source.file_created_at, IFNULL((SELECT linked._id FROM folders AS linked WHERE linked._id=source.cue_folder_id AND linked.is_cue=2), 0), source.folder_id, parent.path, parent.name, parent.thumb FROM embedded_cue_handoffs AS handoff CROSS JOIN folder_files AS source CROSS JOIN folders AS parent WHERE source._id=handoff.source_file_id AND parent._id=source.folder_id ORDER BY handoff.source_file_id"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move-object/from16 v4, p1

    .line 9
    .line 10
    invoke-virtual {v4, v2, v3}, Lcom/maxmpz/audioplayer/rest/RestProvider;->х(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    const/16 p1, 0x0

    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    const/4 v4, 0x0

    .line 22
    :goto_0
    :try_start_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    const/4 v6, 0x1

    .line 27
    if-eqz v5, :cond_5

    .line 28
    .line 29
    invoke-static {}, Lׅ/zp;->B()Z

    .line 30
    .line 31
    .line 32
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 36
    .line 37
    .line 38
    return v3

    .line 39
    :cond_1
    const/16 v5, 0x8

    .line 40
    .line 41
    :try_start_1
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    if-nez v5, :cond_2

    .line 46
    .line 47
    const-string v5, ""

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    move-object v1, v0

    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :cond_2
    :goto_1
    invoke-static {v5}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    const/4 v7, 0x4

    .line 59
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    new-instance v11, Lׅ/sp;

    .line 64
    .line 65
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 66
    .line 67
    .line 68
    iput v3, v11, Lׅ/sp;->В:I

    .line 69
    .line 70
    const/4 v8, 0x3

    .line 71
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    iput v8, v11, Lׅ/sp;->x:I

    .line 76
    .line 77
    const/4 v8, 0x7

    .line 78
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v8

    .line 82
    iput-wide v8, v11, Lׅ/sp;->Х:J

    .line 83
    .line 84
    iput-object v5, v11, Lׅ/sp;->A:Ljava/lang/String;

    .line 85
    .line 86
    iput-object v7, v11, Lׅ/sp;->А:Ljava/lang/String;

    .line 87
    .line 88
    const/4 v8, 0x5

    .line 89
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 90
    .line 91
    .line 92
    move-result-wide v8

    .line 93
    iput-wide v8, v11, Lׅ/sp;->X:J

    .line 94
    .line 95
    const/16 v8, 0x9

    .line 96
    .line 97
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    iput-object v8, v11, Lׅ/sp;->х:Ljava/lang/String;

    .line 102
    .line 103
    const/16 v8, 0xa

    .line 104
    .line 105
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    iput-object v8, v11, Lׅ/sp;->y:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v12

    .line 124
    const/4 v5, 0x6

    .line 125
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 126
    .line 127
    .line 128
    move-result-wide v7

    .line 129
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    const/4 v5, 0x2

    .line 138
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    move v5, v4

    .line 143
    move-wide v3, v7

    .line 144
    const/16 p1, 0x0

    .line 145
    .line 146
    move-object v8, p0

    .line 147
    invoke-virtual/range {v8 .. v14}, Lׅ/zp;->х(JLׅ/sp;Ljava/lang/String;Ljava/lang/String;I)Lׅ/cy;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-static {}, Lׅ/zp;->B()Z

    .line 152
    .line 153
    .line 154
    move-result v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 155
    if-eqz v9, :cond_3

    .line 156
    .line 157
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 158
    .line 159
    .line 160
    return p1

    .line 161
    :cond_3
    :try_start_2
    sget-object v9, Lׅ/cy;->A:Lׅ/cy;

    .line 162
    .line 163
    if-ne v7, v9, :cond_4

    .line 164
    .line 165
    const-wide/16 v9, 0x0

    .line 166
    .line 167
    cmp-long v7, v3, v9

    .line 168
    .line 169
    if-lez v7, :cond_4

    .line 170
    .line 171
    invoke-virtual {v0, v6, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 175
    .line 176
    .line 177
    :cond_4
    add-int/lit8 v4, v5, 0x1

    .line 178
    .line 179
    const/4 v3, 0x0

    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_5
    move v5, v4

    .line 183
    const/16 p1, 0x0

    .line 184
    .line 185
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lׅ/zp;->B()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_6

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_6
    invoke-virtual {p0}, Lׅ/zp;->В()V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lׅ/zp;->Р:Lׅ/pp;

    .line 199
    .line 200
    iget-object v1, v0, Lׅ/pp;->y:Lׅ/c7;

    .line 201
    .line 202
    iget v1, v1, Lׅ/c7;->B:I

    .line 203
    .line 204
    if-nez v1, :cond_b

    .line 205
    .line 206
    iget-object v0, v0, Lׅ/pp;->x:Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_7

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_7
    invoke-static {}, Lׅ/zp;->B()Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_8

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_8
    if-lez v5, :cond_9

    .line 223
    .line 224
    iget-object v0, p0, Lׅ/zp;->С:Landroid/database/sqlite/SQLiteStatement;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 227
    .line 228
    .line 229
    :cond_9
    invoke-static {}, Lׅ/zp;->B()Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_a

    .line 234
    .line 235
    :goto_2
    return p1

    .line 236
    :cond_a
    iget-object v0, p0, Lׅ/zp;->c:Landroid/database/sqlite/SQLiteStatement;

    .line 237
    .line 238
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 239
    .line 240
    .line 241
    return v6

    .line 242
    :cond_b
    :goto_3
    return p1

    .line 243
    :goto_4
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 244
    :catchall_1
    move-exception v0

    .line 245
    invoke-static {v2, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 246
    .line 247
    .line 248
    throw v0
.end method

.method public final х(JLׅ/sp;Ljava/lang/String;Ljava/lang/String;I)Lׅ/cy;
    .locals 10

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    :try_start_0
    iget-object v0, p0, Lׅ/zp;->р:Lׅ/ka1;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lׅ/xp;

    .line 10
    .line 11
    iget-object v5, v0, Lׅ/xp;->А:Lׅ/s52;

    .line 12
    .line 13
    iput-boolean v3, v5, Lׅ/s52;->В:Z

    .line 14
    .line 15
    iput-object v4, v0, Lׅ/xp;->х:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    iput-boolean v5, v0, Lׅ/xp;->A:Z

    .line 19
    .line 20
    iput-object v4, v0, Lׅ/xp;->В:Lׅ/rp;

    .line 21
    .line 22
    iput-object v4, v0, Lׅ/xp;->B:Lׅ/bq;

    .line 23
    .line 24
    new-instance v5, Lׅ/vp;

    .line 25
    .line 26
    new-instance v6, Ljava/io/StringReader;

    .line 27
    .line 28
    invoke-direct {v6, p5}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v5, v6}, Lׅ/vp;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 32
    .line 33
    .line 34
    :try_start_1
    invoke-virtual {v0, v5}, Lׅ/xp;->B(Lׅ/vp;)Lׅ/aq;

    .line 35
    .line 36
    .line 37
    move-result-object v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_1
    move-exception v0

    .line 45
    new-instance v5, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v6, "Failed to parse cue="

    .line 48
    .line 49
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const-string v5, "CueProcessor"

    .line 60
    .line 61
    invoke-static {v5, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .line 63
    .line 64
    :goto_0
    if-eqz v4, :cond_0

    .line 65
    .line 66
    iput-object p4, v4, Lׅ/aq;->P:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v6, p0, Lׅ/zp;->K:Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p3, Lׅ/sp;->A:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    move-object v3, v4

    .line 82
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    const-wide/16 v7, 0x0

    .line 87
    .line 88
    const/4 v2, 0x1

    .line 89
    move-object v1, p0

    .line 90
    move-object v5, p4

    .line 91
    invoke-virtual/range {v1 .. v8}, Lׅ/zp;->y(ZLׅ/aq;ILjava/lang/String;Ljava/lang/StringBuilder;J)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    move-object v4, v3

    .line 96
    move v3, v0

    .line 97
    :cond_0
    sget-object v0, Lׅ/cy;->A:Lׅ/cy;

    .line 98
    .line 99
    if-eqz v3, :cond_2

    .line 100
    .line 101
    if-nez v4, :cond_1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    iget-wide v2, p3, Lׅ/sp;->X:J

    .line 105
    .line 106
    iget-object v5, p3, Lׅ/sp;->A:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    move-object v1, p0

    .line 112
    move-wide v7, p1

    .line 113
    move-object v6, p3

    .line 114
    move/from16 v9, p6

    .line 115
    .line 116
    invoke-virtual/range {v1 .. v9}, Lׅ/zp;->x(JLׅ/aq;Ljava/lang/String;Lׅ/sp;JI)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-lez v2, :cond_2

    .line 121
    .line 122
    sget-object v0, Lׅ/cy;->B:Lׅ/cy;

    .line 123
    .line 124
    :cond_2
    :goto_1
    return-object v0
.end method
