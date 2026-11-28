.class public abstract Lׅ/na;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public volatile B:Z

.field public final В:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/na;->В:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public B(Landroid/database/sqlite/SQLiteDatabase;)Landroid/database/sqlite/SQLiteStatement;
    .locals 6

    .line 1
    const-string v0, "eq_presets._id"

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x1c

    .line 8
    .line 9
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, "SELECT"

    .line 13
    .line 14
    aput-object v3, v1, v2

    .line 15
    .line 16
    const-string v2, "IFNULL"

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    aput-object v2, v1, v4

    .line 20
    .line 21
    const-string v2, "(("

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    aput-object v2, v1, v4

    .line 25
    .line 26
    const/4 v2, 0x3

    .line 27
    aput-object v3, v1, v2

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    aput-object v0, v1, v2

    .line 31
    .line 32
    const-string v0, "FROM"

    .line 33
    .line 34
    const/4 v2, 0x5

    .line 35
    aput-object v0, v1, v2

    .line 36
    .line 37
    const-string v0, "eq_presets"

    .line 38
    .line 39
    const/4 v2, 0x6

    .line 40
    aput-object v0, v1, v2

    .line 41
    .line 42
    const-string v0, "WHERE"

    .line 43
    .line 44
    const/4 v2, 0x7

    .line 45
    aput-object v0, v1, v2

    .line 46
    .line 47
    const-string v0, "eq_presets.name"

    .line 48
    .line 49
    const/16 v2, 0x8

    .line 50
    .line 51
    aput-object v0, v1, v2

    .line 52
    .line 53
    const/16 v0, 0x9

    .line 54
    .line 55
    const-string v2, "=?"

    .line 56
    .line 57
    aput-object v2, v1, v0

    .line 58
    .line 59
    const/16 v0, 0xa

    .line 60
    .line 61
    const-string v3, "COLLATE NOCASE"

    .line 62
    .line 63
    aput-object v3, v1, v0

    .line 64
    .line 65
    const/16 v0, 0xb

    .line 66
    .line 67
    const-string v4, "AND"

    .line 68
    .line 69
    aput-object v4, v1, v0

    .line 70
    .line 71
    const-string v0, "eq_presets.meta"

    .line 72
    .line 73
    const/16 v5, 0xc

    .line 74
    .line 75
    aput-object v0, v1, v5

    .line 76
    .line 77
    const/16 v0, 0xd

    .line 78
    .line 79
    aput-object v2, v1, v0

    .line 80
    .line 81
    const/16 v0, 0xe

    .line 82
    .line 83
    aput-object v3, v1, v0

    .line 84
    .line 85
    const/16 v0, 0xf

    .line 86
    .line 87
    aput-object v4, v1, v0

    .line 88
    .line 89
    const-string v0, "eq_presets.type"

    .line 90
    .line 91
    const/16 v3, 0x10

    .line 92
    .line 93
    aput-object v0, v1, v3

    .line 94
    .line 95
    const-string v0, "="

    .line 96
    .line 97
    const/16 v3, 0x11

    .line 98
    .line 99
    aput-object v0, v1, v3

    .line 100
    .line 101
    const-string v0, "20"

    .line 102
    .line 103
    const/16 v3, 0x12

    .line 104
    .line 105
    aput-object v0, v1, v3

    .line 106
    .line 107
    const/16 v0, 0x13

    .line 108
    .line 109
    aput-object v4, v1, v0

    .line 110
    .line 111
    const-string v0, "parametric"

    .line 112
    .line 113
    const/16 v3, 0x14

    .line 114
    .line 115
    aput-object v0, v1, v3

    .line 116
    .line 117
    const/16 v0, 0x15

    .line 118
    .line 119
    aput-object v2, v1, v0

    .line 120
    .line 121
    const/16 v0, 0x16

    .line 122
    .line 123
    const-string v2, ")"

    .line 124
    .line 125
    aput-object v2, v1, v0

    .line 126
    .line 127
    const-string v0, ","

    .line 128
    .line 129
    const/16 v3, 0x17

    .line 130
    .line 131
    aput-object v0, v1, v3

    .line 132
    .line 133
    const-string v0, "0"

    .line 134
    .line 135
    const/16 v3, 0x18

    .line 136
    .line 137
    aput-object v0, v1, v3

    .line 138
    .line 139
    const/16 v0, 0x19

    .line 140
    .line 141
    aput-object v2, v1, v0

    .line 142
    .line 143
    const-string v0, "AS"

    .line 144
    .line 145
    const/16 v2, 0x1a

    .line 146
    .line 147
    aput-object v0, v1, v2

    .line 148
    .line 149
    const-string v0, "_id"

    .line 150
    .line 151
    const/16 v2, 0x1b

    .line 152
    .line 153
    aput-object v0, v1, v2

    .line 154
    .line 155
    invoke-static {v1}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    return-object p1
.end method

.method public final А(Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;Ljava/lang/String;Z[B)Z
    .locals 13

    .line 1
    move-object/from16 v1, p3

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    const-wide/16 v3, 0x1

    .line 6
    .line 7
    const/4 v5, 0x3

    .line 8
    const/4 v6, 0x2

    .line 9
    const/4 v7, 0x0

    .line 10
    const-wide/16 v8, 0x0

    .line 11
    .line 12
    const/4 v10, 0x1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p1, v10, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v6, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-eqz p5, :cond_0

    .line 22
    .line 23
    move-wide v11, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-wide v11, v8

    .line 26
    :goto_0
    invoke-virtual {p1, v5, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 30
    .line 31
    .line 32
    move-result-wide v11

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    move-object p1, v0

    .line 36
    goto :goto_4

    .line 37
    :cond_1
    move-wide v11, v8

    .line 38
    :goto_1
    cmp-long p1, v11, v8

    .line 39
    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p2, v10}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {p2, v10, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 47
    .line 48
    .line 49
    :goto_2
    invoke-virtual {p2, v6, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    if-eqz p5, :cond_3

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_3
    move-wide v3, v8

    .line 59
    :goto_3
    const/4 p1, 0x4

    .line 60
    invoke-virtual {p2, p1, v3, v4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x5

    .line 64
    move-object/from16 v1, p6

    .line 65
    .line 66
    invoke-virtual {p2, p1, v1}, Landroid/database/sqlite/SQLiteProgram;->bindBlob(I[B)V

    .line 67
    .line 68
    .line 69
    iget-boolean p1, p0, Lׅ/na;->B:Z

    .line 70
    .line 71
    if-eqz p1, :cond_4

    .line 72
    .line 73
    return v7

    .line 74
    :cond_4
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    return v10

    .line 78
    :goto_4
    const-string v0, "AutoEqImporterHelperBase"

    .line 79
    .line 80
    const-string v1, ""

    .line 81
    .line 82
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 83
    .line 84
    .line 85
    return v7
.end method

.method public В(Landroid/database/sqlite/SQLiteDatabase;Z)Landroid/database/sqlite/SQLiteStatement;
    .locals 13

    .line 1
    const-string v0, "eq_presets._id"

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "eq_presets.name"

    .line 8
    .line 9
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "eq_presets.meta"

    .line 14
    .line 15
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "eq_presets.type"

    .line 20
    .line 21
    invoke-static {v3}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "parametric"

    .line 26
    .line 27
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const-string p2, "eq_presets.default_blob"

    .line 34
    .line 35
    :goto_0
    invoke-static {p2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-string p2, "eq_presets.data_blob"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :goto_1
    const-string v5, "eq_presets.updated_at"

    .line 44
    .line 45
    invoke-static {v5}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, "eq_presets._data"

    .line 50
    .line 51
    invoke-static {v6}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    const/16 v7, 0x8

    .line 56
    .line 57
    new-array v8, v7, [Ljava/lang/CharSequence;

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    aput-object v0, v8, v9

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    aput-object v1, v8, v0

    .line 64
    .line 65
    const/4 v1, 0x2

    .line 66
    aput-object v2, v8, v1

    .line 67
    .line 68
    const/4 v2, 0x3

    .line 69
    aput-object v3, v8, v2

    .line 70
    .line 71
    const/4 v3, 0x4

    .line 72
    aput-object v4, v8, v3

    .line 73
    .line 74
    const/4 v4, 0x5

    .line 75
    aput-object p2, v8, v4

    .line 76
    .line 77
    const/4 p2, 0x6

    .line 78
    aput-object v5, v8, p2

    .line 79
    .line 80
    const/4 v5, 0x7

    .line 81
    aput-object v6, v8, v5

    .line 82
    .line 83
    invoke-static {v8}, Lׅ/l2;->A([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 88
    .line 89
    .line 90
    move-result-wide v10

    .line 91
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    new-array v10, v7, [Ljava/lang/CharSequence;

    .line 96
    .line 97
    const-string v11, "?"

    .line 98
    .line 99
    aput-object v11, v10, v9

    .line 100
    .line 101
    aput-object v11, v10, v0

    .line 102
    .line 103
    aput-object v11, v10, v1

    .line 104
    .line 105
    const-string v12, "20"

    .line 106
    .line 107
    aput-object v12, v10, v2

    .line 108
    .line 109
    aput-object v11, v10, v3

    .line 110
    .line 111
    aput-object v11, v10, v4

    .line 112
    .line 113
    aput-object v8, v10, p2

    .line 114
    .line 115
    const-string v8, "\'\'"

    .line 116
    .line 117
    aput-object v8, v10, v5

    .line 118
    .line 119
    invoke-static {v10}, Lׅ/l2;->A([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    const/16 v10, 0x9

    .line 124
    .line 125
    new-array v10, v10, [Ljava/lang/CharSequence;

    .line 126
    .line 127
    const-string v11, "REPLACE INTO"

    .line 128
    .line 129
    aput-object v11, v10, v9

    .line 130
    .line 131
    const-string v9, "eq_presets"

    .line 132
    .line 133
    aput-object v9, v10, v0

    .line 134
    .line 135
    const-string v0, "("

    .line 136
    .line 137
    aput-object v0, v10, v1

    .line 138
    .line 139
    aput-object v6, v10, v2

    .line 140
    .line 141
    const-string v1, ")"

    .line 142
    .line 143
    aput-object v1, v10, v3

    .line 144
    .line 145
    const-string v2, "VALUES"

    .line 146
    .line 147
    aput-object v2, v10, v4

    .line 148
    .line 149
    aput-object v0, v10, p2

    .line 150
    .line 151
    aput-object v8, v10, v5

    .line 152
    .line 153
    aput-object v1, v10, v7

    .line 154
    .line 155
    invoke-static {v10}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    return-object p1
.end method
