.class public abstract Lׅ/qq0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:[Ljava/lang/String;

.field public static B:Ljava/io/File; = null

.field public static final C:[Ljava/lang/Integer;

.field public static final H:Lׅ/g00;

.field public static final K:Lׅ/g00;

.field public static final O:[Ljava/lang/Integer;

.field public static final P:Lׅ/n00;

.field public static final X:Lׅ/xx;

.field public static a:Ljava/lang/reflect/Field; = null

.field public static b:Landroid/content/ComponentName; = null

.field public static c:Ljava/lang/reflect/Method; = null

.field public static d:Ljava/lang/Boolean; = null

.field public static final o:[Ljava/lang/Integer;

.field public static final p:Lׅ/s31;

.field public static final x:Lׅ/g00;

.field public static final y:Lׅ/g00;

.field public static final О:[Ljava/lang/Integer;

.field public static final Р:Lׅ/g00;

.field public static С:Z = false

.field public static final о:[Ljava/lang/Integer;

.field public static final р:Lׅ/n00;

.field public static с:Z = false


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 13

    .line 1
    const-string v0, "webp"

    .line 2
    .line 3
    const-string v1, "avif"

    .line 4
    .line 5
    const-string v2, "jpg"

    .line 6
    .line 7
    const-string v3, "jpeg"

    .line 8
    .line 9
    const-string v4, "png"

    .line 10
    .line 11
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/qq0;->A:[Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Lׅ/xx;

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    invoke-direct {v0, v1}, Lׅ/xx;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/qq0;->X:Lׅ/xx;

    .line 24
    .line 25
    new-instance v0, Lׅ/g00;

    .line 26
    .line 27
    const-string v2, "COMPLETING_ALREADY"

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    invoke-direct {v0, v2, v3}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lׅ/qq0;->x:Lׅ/g00;

    .line 34
    .line 35
    new-instance v0, Lׅ/g00;

    .line 36
    .line 37
    const-string v2, "COMPLETING_WAITING_CHILDREN"

    .line 38
    .line 39
    invoke-direct {v0, v2, v3}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lׅ/qq0;->y:Lׅ/g00;

    .line 43
    .line 44
    new-instance v0, Lׅ/g00;

    .line 45
    .line 46
    const-string v2, "COMPLETING_RETRY"

    .line 47
    .line 48
    invoke-direct {v0, v2, v3}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lׅ/qq0;->K:Lׅ/g00;

    .line 52
    .line 53
    new-instance v0, Lׅ/g00;

    .line 54
    .line 55
    const-string v2, "TOO_LATE_TO_CANCEL"

    .line 56
    .line 57
    invoke-direct {v0, v2, v3}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lׅ/qq0;->H:Lׅ/g00;

    .line 61
    .line 62
    new-instance v0, Lׅ/g00;

    .line 63
    .line 64
    const-string v2, "SEALED"

    .line 65
    .line 66
    invoke-direct {v0, v2, v3}, Lׅ/g00;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lׅ/qq0;->Р:Lׅ/g00;

    .line 70
    .line 71
    new-instance v0, Lׅ/n00;

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    invoke-direct {v0, v2}, Lׅ/n00;-><init>(Z)V

    .line 75
    .line 76
    .line 77
    sput-object v0, Lׅ/qq0;->P:Lׅ/n00;

    .line 78
    .line 79
    new-instance v0, Lׅ/n00;

    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    invoke-direct {v0, v4}, Lׅ/n00;-><init>(Z)V

    .line 83
    .line 84
    .line 85
    sput-object v0, Lׅ/qq0;->р:Lׅ/n00;

    .line 86
    .line 87
    new-instance v0, Lׅ/s31;

    .line 88
    .line 89
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 90
    .line 91
    .line 92
    sput-object v0, Lׅ/qq0;->p:Lׅ/s31;

    .line 93
    .line 94
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const/4 v5, 0x3

    .line 99
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    const/4 v10, 0x4

    .line 116
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v11

    .line 120
    const/4 v12, 0x6

    .line 121
    new-array v12, v12, [Ljava/lang/Integer;

    .line 122
    .line 123
    aput-object v0, v12, v2

    .line 124
    .line 125
    aput-object v6, v12, v4

    .line 126
    .line 127
    aput-object v7, v12, v3

    .line 128
    .line 129
    aput-object v8, v12, v5

    .line 130
    .line 131
    aput-object v9, v12, v10

    .line 132
    .line 133
    aput-object v11, v12, v1

    .line 134
    .line 135
    sput-object v12, Lׅ/qq0;->О:[Ljava/lang/Integer;

    .line 136
    .line 137
    new-array v1, v1, [Ljava/lang/Integer;

    .line 138
    .line 139
    aput-object v0, v1, v2

    .line 140
    .line 141
    aput-object v6, v1, v4

    .line 142
    .line 143
    aput-object v7, v1, v3

    .line 144
    .line 145
    aput-object v8, v1, v5

    .line 146
    .line 147
    aput-object v11, v1, v10

    .line 148
    .line 149
    sput-object v1, Lׅ/qq0;->O:[Ljava/lang/Integer;

    .line 150
    .line 151
    new-array v1, v3, [Ljava/lang/Integer;

    .line 152
    .line 153
    aput-object v0, v1, v2

    .line 154
    .line 155
    aput-object v6, v1, v4

    .line 156
    .line 157
    sput-object v1, Lׅ/qq0;->о:[Ljava/lang/Integer;

    .line 158
    .line 159
    new-array v1, v3, [Ljava/lang/Integer;

    .line 160
    .line 161
    aput-object v0, v1, v2

    .line 162
    .line 163
    aput-object v6, v1, v4

    .line 164
    .line 165
    sput-object v1, Lׅ/qq0;->o:[Ljava/lang/Integer;

    .line 166
    .line 167
    new-array v1, v3, [Ljava/lang/Integer;

    .line 168
    .line 169
    aput-object v0, v1, v2

    .line 170
    .line 171
    aput-object v6, v1, v4

    .line 172
    .line 173
    sput-object v1, Lׅ/qq0;->C:[Ljava/lang/Integer;

    .line 174
    .line 175
    return-void
.end method

.method public static A(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/vb1;

    .line 4
    .line 5
    const/16 v1, 0x1c

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, p0, v1, v2}, Lׅ/vb1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lׅ/vb1;->C(Lׅ/vb1;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v0, "applicationId cannot be null"

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static B(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public static C(Landroid/content/Context;)Landroid/content/ComponentName;
    .locals 3

    .line 1
    sget-object v0, Lׅ/qq0;->b:Landroid/content/ComponentName;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v1, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v2, "com.auris.equalizer.API_COMMAND"

    .line 12
    .line 13
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p0, v1, v2}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    new-instance v1, Landroid/content/ComponentName;

    .line 28
    .line 29
    iget-object p0, p0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 30
    .line 31
    iget-object v2, p0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 32
    .line 33
    iget-object p0, p0, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v1, v2, p0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sput-object v1, Lׅ/qq0;->b:Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    return-object v1

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    const-string v1, "PeqAPIHelper"

    .line 43
    .line 44
    const-string v2, ""

    .line 45
    .line 46
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 47
    .line 48
    .line 49
    :cond_0
    return-object v0
.end method

.method public static final D(Lcom/auris/audioplayer/rest/RestProvider;JLׅ/tf1;)Lׅ/z22;
    .locals 61

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    :goto_0
    return-object v1

    .line 16
    :cond_1
    invoke-static/range {p1 .. p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    filled-new-array {v3}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    move-object/from16 v4, p3

    .line 25
    .line 26
    invoke-virtual {v4, v0, v3}, Lׅ/uf1;->d1(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_f

    .line 31
    .line 32
    :try_start_0
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_f

    .line 37
    .line 38
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    goto/16 :goto_b

    .line 45
    .line 46
    :cond_2
    const/4 v0, 0x0

    .line 47
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    const-string v5, ""

    .line 52
    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    move-object v1, v5

    .line 56
    :cond_3
    const/4 v6, 0x6

    .line 57
    :try_start_1
    invoke-interface {v3, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-nez v7, :cond_4

    .line 62
    .line 63
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    :goto_1
    move/from16 v42, v7

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    move-object v1, v0

    .line 72
    goto/16 :goto_a

    .line 73
    .line 74
    :cond_4
    invoke-static {v2, v1}, Lׅ/u31;->l(Landroid/content/Context;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    goto :goto_1

    .line 79
    :goto_2
    const/4 v7, 0x1

    .line 80
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    const/4 v9, 0x2

    .line 85
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v29

    .line 89
    const/4 v9, 0x3

    .line 90
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v30

    .line 94
    const/16 v9, 0x13

    .line 95
    .line 96
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v31

    .line 100
    const/16 v9, 0xb

    .line 101
    .line 102
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 103
    .line 104
    .line 105
    move-result v35

    .line 106
    const/4 v9, 0x4

    .line 107
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 108
    .line 109
    .line 110
    move-result v32

    .line 111
    const/16 v9, 0x9

    .line 112
    .line 113
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_5

    .line 118
    .line 119
    const/16 v43, 0x1

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_5
    const/16 v43, 0x0

    .line 123
    .line 124
    :goto_3
    const/16 v9, 0xa

    .line 125
    .line 126
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 127
    .line 128
    .line 129
    move-result v44

    .line 130
    const/16 v9, 0xe

    .line 131
    .line 132
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 133
    .line 134
    .line 135
    move-result-wide v45

    .line 136
    const/16 v9, 0xf

    .line 137
    .line 138
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    int-to-long v9, v9

    .line 143
    const/16 v11, 0x12

    .line 144
    .line 145
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 146
    .line 147
    .line 148
    move-result v36

    .line 149
    const/4 v11, 0x7

    .line 150
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 151
    .line 152
    .line 153
    move-result-wide v11

    .line 154
    const/16 v13, 0xd

    .line 155
    .line 156
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 157
    .line 158
    .line 159
    move-result-wide v13

    .line 160
    const/16 v15, 0x14

    .line 161
    .line 162
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v15

    .line 166
    const/16 p0, 0x1

    .line 167
    .line 168
    const/16 v7, 0xc

    .line 169
    .line 170
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v17

    .line 174
    const/16 v7, 0x16

    .line 175
    .line 176
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 177
    .line 178
    .line 179
    move-result v34

    .line 180
    const/16 v7, 0x18

    .line 181
    .line 182
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 183
    .line 184
    .line 185
    move-result v33

    .line 186
    const/16 v7, 0x19

    .line 187
    .line 188
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v49

    .line 192
    const/16 v7, 0x1a

    .line 193
    .line 194
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    if-eqz v7, :cond_6

    .line 199
    .line 200
    const/16 v50, 0x1

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_6
    const/16 v50, 0x0

    .line 204
    .line 205
    :goto_4
    const/16 v7, 0x1b

    .line 206
    .line 207
    invoke-interface {v3, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 208
    .line 209
    .line 210
    move-result v19

    .line 211
    if-eqz v19, :cond_8

    .line 212
    .line 213
    :cond_7
    const/16 v52, 0x0

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_8
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    if-eqz v7, :cond_7

    .line 221
    .line 222
    const/16 v52, 0x1

    .line 223
    .line 224
    :goto_5
    invoke-virtual {v4}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 225
    .line 226
    .line 227
    move-result-object v47

    .line 228
    invoke-virtual {v4}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 229
    .line 230
    .line 231
    move-result-object v48

    .line 232
    if-eqz v8, :cond_a

    .line 233
    .line 234
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 235
    .line 236
    .line 237
    move-result v7

    .line 238
    if-nez v7, :cond_9

    .line 239
    .line 240
    goto :goto_6

    .line 241
    :cond_9
    move-object/from16 v28, v8

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_a
    :goto_6
    const v7, 0x7f080987

    .line 245
    .line 246
    .line 247
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    sget-object v8, Lׅ/m30;->с:Lׅ/xu1;

    .line 252
    .line 253
    iget-boolean v8, v8, Lׅ/ih;->А:Z

    .line 254
    .line 255
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 256
    .line 257
    .line 258
    move-result v8

    .line 259
    if-lez v8, :cond_d

    .line 260
    .line 261
    const/16 v5, 0x2f

    .line 262
    .line 263
    invoke-static {v1, v5, v0, v6}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    const/4 v5, -0x1

    .line 268
    if-eq v0, v5, :cond_c

    .line 269
    .line 270
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    add-int/lit8 v5, v5, -0x1

    .line 275
    .line 276
    if-ne v0, v5, :cond_b

    .line 277
    .line 278
    goto :goto_7

    .line 279
    :cond_b
    add-int/lit8 v0, v0, 0x1

    .line 280
    .line 281
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    goto :goto_8

    .line 286
    :cond_c
    :goto_7
    move-object v5, v1

    .line 287
    goto :goto_8

    .line 288
    :cond_d
    if-nez v7, :cond_e

    .line 289
    .line 290
    goto :goto_8

    .line 291
    :cond_e
    move-object v5, v7

    .line 292
    :goto_8
    move-object/from16 v28, v5

    .line 293
    .line 294
    :goto_9
    new-instance v4, Lׅ/z22;

    .line 295
    .line 296
    invoke-interface/range {p3 .. p3}, Lׅ/ci1;->k()I

    .line 297
    .line 298
    .line 299
    move-result v24

    .line 300
    invoke-interface/range {p3 .. p3}, Lׅ/lf1;->F0()I

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v25

    .line 308
    invoke-interface/range {p3 .. p3}, Lׅ/ci1;->Z()I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    invoke-static {v2, v0}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 313
    .line 314
    .line 315
    move-result v26

    .line 316
    sget-object v0, Lׅ/pi1;->mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 319
    .line 320
    .line 321
    move-result v51

    .line 322
    const/16 v59, 0x0

    .line 323
    .line 324
    const/16 v60, 0x0

    .line 325
    .line 326
    const/16 v41, 0x0

    .line 327
    .line 328
    move-wide/from16 v21, v9

    .line 329
    .line 330
    move-wide v9, v11

    .line 331
    move-wide v11, v13

    .line 332
    move-wide v13, v15

    .line 333
    move-wide/from16 v15, v17

    .line 334
    .line 335
    const/high16 v17, -0x80000000

    .line 336
    .line 337
    const/16 v18, 0x1

    .line 338
    .line 339
    const/16 v19, 0x0

    .line 340
    .line 341
    const-wide/16 v7, 0x0

    .line 342
    .line 343
    const/16 v23, 0x0

    .line 344
    .line 345
    const/16 v27, 0x0

    .line 346
    .line 347
    const/16 v37, 0x0

    .line 348
    .line 349
    const/16 v38, 0x0

    .line 350
    .line 351
    const/16 v39, 0x0

    .line 352
    .line 353
    const/16 v40, 0x0

    .line 354
    .line 355
    const-wide/16 v55, 0x0

    .line 356
    .line 357
    move-object/from16 v54, p3

    .line 358
    .line 359
    move-object/from16 v57, v47

    .line 360
    .line 361
    move-object/from16 v58, p3

    .line 362
    .line 363
    move-wide/from16 v5, p1

    .line 364
    .line 365
    move-object/from16 v53, p3

    .line 366
    .line 367
    move-object/from16 v20, v1

    .line 368
    .line 369
    invoke-direct/range {v4 .. v60}, Lׅ/z22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/ci1;Lׅ/tf1;JLandroid/net/Uri;Lׅ/ci1;Lׅ/iz0;[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 370
    .line 371
    .line 372
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 373
    .line 374
    .line 375
    return-object v4

    .line 376
    :goto_a
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 377
    :catchall_1
    move-exception v0

    .line 378
    invoke-static {v3, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 379
    .line 380
    .line 381
    throw v0

    .line 382
    :cond_f
    :goto_b
    invoke-static {v3, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 383
    .line 384
    .line 385
    return-object v1
.end method

.method public static E(Landroid/database/Cursor;JLׅ/tj1;Landroid/net/Uri;Z)J
    .locals 12

    .line 1
    const/4 v10, 0x0

    .line 2
    if-eqz p5, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    iget-object v1, p3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 7
    .line 8
    instance-of v1, v1, Lׅ/vg1;

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    const/4 v11, -0x1

    .line 13
    if-eqz v1, :cond_6

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    move-object/from16 v4, p4

    .line 17
    .line 18
    invoke-static {v1, v4}, Lׅ/n12;->К(ILandroid/net/Uri;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    cmp-long v6, v4, v2

    .line 23
    .line 24
    if-eqz v6, :cond_7

    .line 25
    .line 26
    cmp-long v6, p1, v2

    .line 27
    .line 28
    if-eqz v6, :cond_5

    .line 29
    .line 30
    invoke-interface {p0}, Landroid/database/Cursor;->getColumnCount()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-gtz v2, :cond_1

    .line 35
    .line 36
    :goto_0
    const/4 v1, -0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->getPosition()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-ltz v2, :cond_2

    .line 43
    .line 44
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-ge v2, v3, :cond_2

    .line 49
    .line 50
    invoke-interface {p0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    cmp-long v3, v6, p1

    .line 55
    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 59
    .line 60
    .line 61
    move-result-wide v6

    .line 62
    cmp-long v3, v6, v4

    .line 63
    .line 64
    if-nez v3, :cond_2

    .line 65
    .line 66
    invoke-interface {p0}, Landroid/database/Cursor;->getPosition()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    invoke-interface {p0, v11}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 72
    .line 73
    .line 74
    :cond_3
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    invoke-interface {p0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 81
    .line 82
    .line 83
    move-result-wide v6

    .line 84
    cmp-long v3, v6, p1

    .line 85
    .line 86
    if-nez v3, :cond_3

    .line 87
    .line 88
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 89
    .line 90
    .line 91
    move-result-wide v6

    .line 92
    cmp-long v3, v6, v4

    .line 93
    .line 94
    if-nez v3, :cond_3

    .line 95
    .line 96
    invoke-interface {p0}, Landroid/database/Cursor;->getPosition()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    goto :goto_1

    .line 101
    :cond_4
    invoke-interface {p0, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :goto_1
    if-eq v1, v11, :cond_7

    .line 106
    .line 107
    invoke-interface {p0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 108
    .line 109
    .line 110
    move-result-wide v0

    .line 111
    return-wide v0

    .line 112
    :cond_5
    const/4 v8, 0x0

    .line 113
    const/4 v9, 0x1

    .line 114
    const/4 v1, 0x1

    .line 115
    const/4 v2, 0x0

    .line 116
    move-wide v3, v4

    .line 117
    const/4 v5, -0x1

    .line 118
    const/4 v6, -0x1

    .line 119
    const/4 v7, -0x1

    .line 120
    move-object v0, p0

    .line 121
    invoke-static/range {v0 .. v9}, Lׅ/l2;->f(Landroid/database/Cursor;ILcom/auris/utils/IdsAndPosesMap;JIIIZZ)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eq v1, v11, :cond_7

    .line 126
    .line 127
    invoke-interface {p0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 128
    .line 129
    .line 130
    move-result-wide v0

    .line 131
    return-wide v0

    .line 132
    :cond_6
    cmp-long v1, p1, v2

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    const/4 v8, 0x0

    .line 137
    const/4 v9, 0x1

    .line 138
    const/4 v1, 0x0

    .line 139
    const/4 v2, 0x0

    .line 140
    const/4 v5, -0x1

    .line 141
    const/4 v6, -0x1

    .line 142
    const/4 v7, -0x1

    .line 143
    move-object v0, p0

    .line 144
    move-wide v3, p1

    .line 145
    invoke-static/range {v0 .. v9}, Lׅ/l2;->f(Landroid/database/Cursor;ILcom/auris/utils/IdsAndPosesMap;JIIIZZ)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eq v1, v11, :cond_7

    .line 150
    .line 151
    invoke-interface {p0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 152
    .line 153
    .line 154
    move-result-wide v0

    .line 155
    return-wide v0

    .line 156
    :cond_7
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_8

    .line 161
    .line 162
    invoke-interface {p0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v0

    .line 166
    return-wide v0

    .line 167
    :cond_8
    return-wide p1
.end method

.method public static F(Ljava/nio/ByteBuffer;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/nio/Buffer;->capacity()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    new-array p0, p0, [I

    .line 29
    .line 30
    invoke-virtual {v1, p0}, Ljava/nio/IntBuffer;->get([I)Ljava/nio/IntBuffer;

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Lׅ/qq0;->W([I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    new-instance v0, Lׅ/f61;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v2, "bad buf capacity="

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/nio/Buffer;->capacity()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public static G([I)Ljava/lang/String;
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    array-length v1, p0

    .line 3
    const/16 v2, 0x8

    .line 4
    .line 5
    if-lt v1, v2, :cond_0

    .line 6
    .line 7
    if-lt v0, v2, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Lׅ/qq0;->W([I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v1, Lׅ/f61;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v3, "bad buf length="

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    array-length p0, p0

    .line 24
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p0, " size="

    .line 28
    .line 29
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v1
.end method

.method public static H(Landroid/view/View;Landroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x1c

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lׅ/s72;->A:Ljava/util/ArrayList;

    .line 12
    .line 13
    const v0, 0x7f0d07f9

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lׅ/s72;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    new-instance v1, Lׅ/s72;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v2, v1, Lׅ/s72;->В:Ljava/util/WeakHashMap;

    .line 31
    .line 32
    iput-object v2, v1, Lׅ/s72;->B:Landroid/util/SparseArray;

    .line 33
    .line 34
    iput-object v2, v1, Lׅ/s72;->А:Ljava/lang/ref/WeakReference;

    .line 35
    .line 36
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p0, v1, Lׅ/s72;->А:Ljava/lang/ref/WeakReference;

    .line 40
    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-ne p0, p1, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p0, v1, Lׅ/s72;->А:Ljava/lang/ref/WeakReference;

    .line 56
    .line 57
    iget-object p0, v1, Lׅ/s72;->B:Landroid/util/SparseArray;

    .line 58
    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    new-instance p0, Landroid/util/SparseArray;

    .line 62
    .line 63
    invoke-direct {p0}, Landroid/util/SparseArray;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p0, v1, Lׅ/s72;->B:Landroid/util/SparseArray;

    .line 67
    .line 68
    :cond_3
    iget-object p0, v1, Lׅ/s72;->B:Landroid/util/SparseArray;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    const/4 v1, 0x1

    .line 75
    if-ne v0, v1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-ltz v0, :cond_4

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->removeAt(I)V

    .line 94
    .line 95
    .line 96
    :cond_4
    if-nez v2, :cond_5

    .line 97
    .line 98
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    move-object v2, p0

    .line 107
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 108
    .line 109
    :cond_5
    if-eqz v2, :cond_8

    .line 110
    .line 111
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Landroid/view/View;

    .line 116
    .line 117
    if-eqz p0, :cond_7

    .line 118
    .line 119
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_7

    .line 124
    .line 125
    const p1, 0x7f0d07fa

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    check-cast p0, Ljava/util/ArrayList;

    .line 133
    .line 134
    if-eqz p0, :cond_7

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    sub-int/2addr p1, v1

    .line 141
    if-gez p1, :cond_6

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_6
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    new-instance p0, Ljava/lang/ClassCastException;

    .line 152
    .line 153
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 154
    .line 155
    .line 156
    throw p0

    .line 157
    :cond_7
    :goto_0
    return v1

    .line 158
    :cond_8
    :goto_1
    const/4 p0, 0x0

    .line 159
    return p0
.end method

.method public static K(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;
    .locals 3

    .line 1
    const-string v0, "failed to create="

    .line 2
    .line 3
    const-string v1, "MilkUtils"

    .line 4
    .line 5
    new-instance v2, Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {v2, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 17
    .line 18
    .line 19
    new-instance p0, Ljava/io/File;

    .line 20
    .line 21
    const-string p1, ".nomedia"

    .line 22
    .line 23
    invoke-direct {p0, v2, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 27
    .line 28
    .line 29
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    :try_start_1
    invoke-virtual {p0}, Ljava/io/File;->createNewFile()Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    :try_start_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_1
    move-exception p0

    .line 53
    new-instance p1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v1, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 66
    .line 67
    .line 68
    :cond_0
    :goto_0
    return-object v2
.end method

.method public static L(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, " - "

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, -0x1

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eq v1, v3, :cond_0

    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x3

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_0
    const-string v1, "500 "

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    const/4 v1, 0x4

    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_1
    const-string v1, "unable to resolve host"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    move-object p1, v1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const-string v1, "request code="

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/4 v1, 0x0

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    const/16 v0, 0x3d

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eq v0, v3, :cond_4

    .line 77
    .line 78
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    const/16 v0, 0x5f

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    const/16 v2, 0x20

    .line 97
    .line 98
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-lez v0, :cond_4

    .line 103
    .line 104
    if-le v2, v0, :cond_4

    .line 105
    .line 106
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    :cond_4
    :goto_0
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p0}, Lׅ/qq0;->h(Landroid/content/Context;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    const-string v1, "ru"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_6

    .line 128
    .line 129
    const-string v1, "zh_cn"

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-nez v0, :cond_5

    .line 136
    .line 137
    const-string v0, "cms_records3"

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_5
    const-string v0, "cms_records5"

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    const-string v0, "cms_records4"

    .line 144
    .line 145
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    const-string v2, "https://forum.aurisapp.com/search/?&type="

    .line 148
    .line 149
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v0, "&q="

    .line 156
    .line 157
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string p1, "&search_and_or=and&sortby=relevancy"

    .line 164
    .line 165
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public static M(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "https://forum.aurisapp.com/kb/"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lׅ/qq0;->h(Landroid/content/Context;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "/purchase/"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static final N(Ljava/lang/String;)Lׅ/in1;
    .locals 21

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    move-object/from16 v2, p0

    .line 4
    .line 5
    invoke-static {v2, v1, v1, v0}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v3, -0x1

    .line 10
    sget-object v4, Lׅ/jn1;->X:Lׅ/jn1;

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    if-eq v0, v3, :cond_0

    .line 14
    .line 15
    new-instance v0, Lׅ/in1;

    .line 16
    .line 17
    invoke-direct {v0, v4, v5}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    new-instance v0, Lׅ/in1;

    .line 36
    .line 37
    invoke-direct {v0, v4, v5}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_1
    const/16 v2, 0x40

    .line 42
    .line 43
    invoke-static {v0, v2}, Lkotlin/text/StringsKt;->l(Ljava/lang/String;C)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const/4 v6, 0x1

    .line 48
    const-string v7, "%"

    .line 49
    .line 50
    const-string v8, ".."

    .line 51
    .line 52
    const-string v9, "."

    .line 53
    .line 54
    const/16 v10, 0x2f

    .line 55
    .line 56
    if-eqz v3, :cond_14

    .line 57
    .line 58
    const-string v3, "//"

    .line 59
    .line 60
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    :cond_2
    :goto_0
    move-object v11, v5

    .line 67
    goto/16 :goto_a

    .line 68
    .line 69
    :cond_3
    invoke-static {v0}, Lׅ/uh;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-le v3, v6, :cond_2

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eq v3, v2, :cond_4

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    new-array v2, v6, [C

    .line 87
    .line 88
    aput-char v10, v2, v1

    .line 89
    .line 90
    invoke-static {v0, v2}, Lkotlin/text/StringsKt;->g(Ljava/lang/String;[C)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    const/4 v3, 0x3

    .line 99
    if-gt v2, v3, :cond_2

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    :cond_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_8

    .line 117
    .line 118
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    if-nez v11, :cond_7

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_7
    invoke-virtual {v3, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    if-nez v11, :cond_2

    .line 136
    .line 137
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_6

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_8
    :goto_1
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    check-cast v2, Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v2, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_9

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_9
    const/4 v2, 0x0

    .line 162
    :goto_2
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-ge v2, v3, :cond_b

    .line 167
    .line 168
    invoke-virtual {v14, v2}, Ljava/lang/String;->charAt(I)C

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    invoke-static {v3}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    if-nez v8, :cond_a

    .line 177
    .line 178
    const/16 v8, 0x2e

    .line 179
    .line 180
    if-eq v3, v8, :cond_a

    .line 181
    .line 182
    const/16 v8, 0x5f

    .line 183
    .line 184
    if-eq v3, v8, :cond_a

    .line 185
    .line 186
    const/16 v8, 0x2d

    .line 187
    .line 188
    if-eq v3, v8, :cond_a

    .line 189
    .line 190
    :goto_3
    goto :goto_0

    .line 191
    :cond_a
    add-int/lit8 v2, v2, 0x1

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_b
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->К(Ljava/util/List;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    if-eqz v3, :cond_c

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_c
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    :cond_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_f

    .line 214
    .line 215
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    check-cast v3, Ljava/lang/String;

    .line 220
    .line 221
    const/4 v8, 0x0

    .line 222
    :goto_4
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 223
    .line 224
    .line 225
    move-result v9

    .line 226
    if-ge v8, v9, :cond_d

    .line 227
    .line 228
    invoke-virtual {v3, v8}, Ljava/lang/String;->charAt(I)C

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    invoke-static {v9}, Lkotlin/text/CharsKt;->Х(C)Z

    .line 233
    .line 234
    .line 235
    move-result v9

    .line 236
    if-eqz v9, :cond_e

    .line 237
    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :cond_f
    :goto_5
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->К(Ljava/util/List;)Ljava/util/List;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    const/4 v3, 0x2

    .line 252
    if-ne v2, v3, :cond_10

    .line 253
    .line 254
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-eqz v1, :cond_10

    .line 267
    .line 268
    invoke-static {v6, v0}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    :cond_10
    move-object v15, v0

    .line 273
    new-instance v0, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    const-string v1, "@"

    .line 276
    .line 277
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-nez v1, :cond_11

    .line 291
    .line 292
    const/16 v19, 0x0

    .line 293
    .line 294
    const/16 v20, 0x3e

    .line 295
    .line 296
    const-string v16, "/"

    .line 297
    .line 298
    const/16 v17, 0x0

    .line 299
    .line 300
    const/16 v18, 0x0

    .line 301
    .line 302
    invoke-static/range {v15 .. v20}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    :cond_11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v12

    .line 316
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    move-object v1, v15

    .line 321
    xor-int/lit8 v15, v0, 0x1

    .line 322
    .line 323
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-lt v1, v3, :cond_12

    .line 328
    .line 329
    invoke-static {v12}, Lׅ/uh;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    goto :goto_6

    .line 334
    :cond_12
    move-object v1, v12

    .line 335
    :goto_6
    new-instance v11, Lׅ/hn1;

    .line 336
    .line 337
    if-nez v0, :cond_13

    .line 338
    .line 339
    move-object/from16 v16, v12

    .line 340
    .line 341
    goto :goto_7

    .line 342
    :cond_13
    move-object/from16 v16, v5

    .line 343
    .line 344
    :goto_7
    invoke-static {v1}, Lׅ/l2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-static {v0, v7}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v17

    .line 352
    const/4 v13, 0x1

    .line 353
    invoke-direct/range {v11 .. v17}, Lׅ/hn1;-><init>(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_a

    .line 357
    .line 358
    :cond_14
    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-static {v0}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 367
    .line 368
    .line 369
    move-result v2

    .line 370
    if-nez v2, :cond_2

    .line 371
    .line 372
    invoke-static {v0}, Lׅ/rl1;->d(Ljava/lang/String;)Z

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    if-eqz v2, :cond_15

    .line 377
    .line 378
    goto/16 :goto_0

    .line 379
    .line 380
    :cond_15
    invoke-static {v0}, Lׅ/uh;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v12

    .line 384
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    if-nez v0, :cond_16

    .line 389
    .line 390
    goto :goto_8

    .line 391
    :cond_16
    const-string v0, "/"

    .line 392
    .line 393
    invoke-virtual {v12, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    if-eqz v0, :cond_17

    .line 398
    .line 399
    :goto_8
    goto/16 :goto_0

    .line 400
    .line 401
    :cond_17
    new-array v0, v6, [C

    .line 402
    .line 403
    aput-char v10, v0, v1

    .line 404
    .line 405
    invoke-static {v12, v0}, Lkotlin/text/StringsKt;->g(Ljava/lang/String;[C)Ljava/util/List;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    if-eqz v0, :cond_18

    .line 410
    .line 411
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-eqz v1, :cond_18

    .line 416
    .line 417
    goto :goto_9

    .line 418
    :cond_18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    :cond_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    if-eqz v1, :cond_1a

    .line 427
    .line 428
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v1

    .line 432
    check-cast v1, Ljava/lang/String;

    .line 433
    .line 434
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    if-nez v2, :cond_2

    .line 439
    .line 440
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    if-eqz v1, :cond_19

    .line 445
    .line 446
    goto/16 :goto_0

    .line 447
    .line 448
    :cond_1a
    :goto_9
    invoke-static {v12}, Lׅ/rl1;->b(Ljava/lang/String;)Z

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-nez v0, :cond_1b

    .line 453
    .line 454
    invoke-static {v12}, Lׅ/rl1;->g(Ljava/lang/String;)Z

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    if-nez v0, :cond_1b

    .line 459
    .line 460
    goto/16 :goto_0

    .line 461
    .line 462
    :cond_1b
    new-instance v11, Lׅ/hn1;

    .line 463
    .line 464
    invoke-static {v12}, Lׅ/l2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    invoke-static {v0, v7}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v17

    .line 472
    const/4 v13, 0x0

    .line 473
    const/4 v14, 0x0

    .line 474
    const/4 v15, 0x0

    .line 475
    const/16 v16, 0x0

    .line 476
    .line 477
    invoke-direct/range {v11 .. v17}, Lׅ/hn1;-><init>(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    :goto_a
    if-eqz v11, :cond_1c

    .line 481
    .line 482
    new-instance v0, Lׅ/in1;

    .line 483
    .line 484
    sget-object v1, Lׅ/jn1;->A:Lׅ/jn1;

    .line 485
    .line 486
    invoke-direct {v0, v1, v11}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 487
    .line 488
    .line 489
    return-object v0

    .line 490
    :cond_1c
    new-instance v0, Lׅ/in1;

    .line 491
    .line 492
    invoke-direct {v0, v4, v5}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 493
    .line 494
    .line 495
    return-object v0
.end method

.method public static final O(Landroid/database/Cursor;Z)J
    .locals 9

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-interface {p0, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 3
    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    move-wide v2, v0

    .line 8
    :cond_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    if-eqz v4, :cond_3

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-interface {p0, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 16
    .line 17
    .line 18
    move-result-wide v5

    .line 19
    cmp-long v7, v2, v0

    .line 20
    .line 21
    if-nez v7, :cond_1

    .line 22
    .line 23
    move-wide v2, v5

    .line 24
    :cond_1
    const/4 v7, 0x1

    .line 25
    invoke-interface {p0, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 26
    .line 27
    .line 28
    move-result v8

    .line 29
    if-eqz v8, :cond_2

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    :cond_2
    if-ne v4, p1, :cond_0

    .line 33
    .line 34
    return-wide v5

    .line 35
    :cond_3
    return-wide v2
.end method

.method public static final P(Lׅ/sj0;)Lׅ/l41;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sj0;->Н:Lׅ/l41;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    new-instance v0, Lׅ/l41;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lׅ/l41;-><init>(Lׅ/sj0;)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-object v0
.end method

.method public static final Q(Ljava/lang/String;Ljava/lang/String;)Lׅ/in1;
    .locals 5

    .line 1
    const/16 v0, 0x2f

    .line 2
    .line 3
    sget-object v1, Lׅ/jn1;->X:Lׅ/jn1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->х(Ljava/lang/CharSequence;C)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    :cond_0
    new-instance p0, Lׅ/in1;

    .line 21
    .line 22
    invoke-direct {p0, v1, v2}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    if-eqz p0, :cond_a

    .line 27
    .line 28
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p1, :cond_9

    .line 37
    .line 38
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_2
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const/16 v4, 0x40

    .line 54
    .line 55
    invoke-static {v3, v4}, Lkotlin/text/StringsKt;->l(Ljava/lang/String;C)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_6

    .line 60
    .line 61
    invoke-static {p1}, Lׅ/qq0;->N(Ljava/lang/String;)Lׅ/in1;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v0, p1, Lׅ/in1;->B:Lׅ/hn1;

    .line 66
    .line 67
    iget-object v3, p1, Lׅ/in1;->В:Lׅ/jn1;

    .line 68
    .line 69
    sget-object v4, Lׅ/jn1;->A:Lׅ/jn1;

    .line 70
    .line 71
    if-ne v3, v4, :cond_5

    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    iget-object v0, v0, Lׅ/hn1;->А:Ljava/lang/String;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    move-object v0, v2

    .line 79
    :goto_0
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-nez p0, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    return-object p1

    .line 87
    :cond_5
    :goto_1
    new-instance p0, Lׅ/in1;

    .line 88
    .line 89
    invoke-direct {p0, v1, v2}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 90
    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_7

    .line 98
    .line 99
    invoke-static {p0}, Lׅ/rl1;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    goto :goto_2

    .line 104
    :cond_7
    invoke-static {p1}, Lׅ/uh;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const/4 v1, 0x0

    .line 109
    const/4 v2, 0x6

    .line 110
    invoke-static {p1, v0, v1, v2}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    const/4 v1, -0x1

    .line 115
    if-eq v0, v1, :cond_8

    .line 116
    .line 117
    invoke-static {p0}, Lׅ/rl1;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {p0, p1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    goto :goto_2

    .line 126
    :cond_8
    invoke-static {p0}, Lׅ/rl1;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-static {p1}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p0, p1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    :goto_2
    invoke-static {p0}, Lׅ/qq0;->N(Ljava/lang/String;)Lׅ/in1;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_9
    :goto_3
    invoke-static {p0}, Lׅ/rl1;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-static {p0}, Lׅ/qq0;->N(Ljava/lang/String;)Lׅ/in1;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :cond_a
    if-nez p1, :cond_b

    .line 153
    .line 154
    new-instance p0, Lׅ/in1;

    .line 155
    .line 156
    sget-object p1, Lׅ/jn1;->B:Lׅ/jn1;

    .line 157
    .line 158
    invoke-direct {p0, p1, v2}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 159
    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_b
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_c

    .line 167
    .line 168
    new-instance p0, Lׅ/in1;

    .line 169
    .line 170
    invoke-direct {p0, v1, v2}, Lׅ/in1;-><init>(Lׅ/jn1;Lׅ/hn1;)V

    .line 171
    .line 172
    .line 173
    return-object p0

    .line 174
    :cond_c
    invoke-static {p1}, Lׅ/qq0;->N(Ljava/lang/String;)Lׅ/in1;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    return-object p0
.end method

.method public static final R(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "PRAGMA synchronous=1"

    .line 2
    .line 3
    invoke-static {p1, p0, v0}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static S(Lׅ/tf1;Landroid/net/Uri;I)Landroid/net/Uri;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {p1, v0}, Lׅ/n12;->Р(Ljava/lang/String;Landroid/net/Uri$Builder;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->query(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    const-string v1, "1"

    .line 24
    .line 25
    const-string v2, "shs"

    .line 26
    .line 27
    if-eq p2, p1, :cond_2

    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    if-eq p2, p0, :cond_3

    .line 31
    .line 32
    const/4 p0, 0x4

    .line 33
    if-eq p2, p0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    instance-of p0, p0, Lׅ/ui1;

    .line 41
    .line 42
    if-eqz p0, :cond_5

    .line 43
    .line 44
    sget-object p0, Lׅ/m30;->C:Lׅ/xu1;

    .line 45
    .line 46
    iget-boolean p0, p0, Lׅ/ih;->А:Z

    .line 47
    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    sget-object p0, Lׅ/b40;->U:Lׅ/xu1;

    .line 52
    .line 53
    iget-boolean p0, p0, Lׅ/ih;->А:Z

    .line 54
    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    const-string v1, "h"

    .line 58
    .line 59
    :cond_4
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 60
    .line 61
    .line 62
    :cond_5
    :goto_0
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public static T(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V
    .locals 17

    .line 1
    new-instance v2, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v6, "bass=0.15;31=0.39;62=0.39;125=0.2;250=0.0;500=-0.1;1K=-0.1;2K=0;4K=0;8K=0;16K=0;preamp=1"

    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    const v4, 0x7f0800ae

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/16 v7, 0xa

    .line 15
    .line 16
    move-object/from16 v0, p0

    .line 17
    .line 18
    move-object/from16 v1, p1

    .line 19
    .line 20
    move/from16 v9, p2

    .line 21
    .line 22
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 23
    .line 24
    .line 25
    const-string v6, "bass=0.60;31=0.4;62=0.4;125=0.33;250=0.0;500=-0.1;1K=-0.1;2K=0;4K=0;8K=0;16K=0;preamp=.8"

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    const v4, 0x7f0800af

    .line 29
    .line 30
    .line 31
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 32
    .line 33
    .line 34
    const-string v6, "bass=0.15;treble=0.20;31=0.39;62=0.39;125=0.2;250=0.0;500=-0.1;1K=-0.1;2K=0;4K=0.1;8K=0.39;16K=0.39;preamp=1"

    .line 35
    .line 36
    const/4 v3, 0x3

    .line 37
    const v4, 0x7f0800b1

    .line 38
    .line 39
    .line 40
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 41
    .line 42
    .line 43
    const-string v6, "31=0;62=0;125=0;250=0;500=0;1K=0;2K=-0.2;4K=-0.2;8K=-0.2;16K=-.3;preamp=1"

    .line 44
    .line 45
    const/4 v3, 0x6

    .line 46
    const v4, 0x7f08014d

    .line 47
    .line 48
    .line 49
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 50
    .line 51
    .line 52
    const-string v6, "31=0.39;62=0.21;125=0.141;250=0;500=0;1K=-0.178;2K=-0.132;4K=-0.146;8K=-0.04;16K=0.007;preamp=1"

    .line 53
    .line 54
    const/4 v3, 0x7

    .line 55
    const v4, 0x7f08018a

    .line 56
    .line 57
    .line 58
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 59
    .line 60
    .line 61
    const-string v6, "31=0;62=0;125=0;250=0;500=0;1K=0;2K=0;4K=0;8K=0;16K=0;preamp=1"

    .line 62
    .line 63
    const/4 v3, 0x5

    .line 64
    const v4, 0x7f08021a

    .line 65
    .line 66
    .line 67
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 68
    .line 69
    .line 70
    const-string v6, "31=-0.19;62=-0.19;125=0.169;250=0.241;500=0.317;1K=0.312;2K=0.399;4K=0.3999;8K=0.2;16K=0.2;preamp=1.6"

    .line 71
    .line 72
    const/16 v3, 0xa

    .line 73
    .line 74
    const v4, 0x7f08047c

    .line 75
    .line 76
    .line 77
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 78
    .line 79
    .line 80
    const-string v6, "31=0.39;62=0.213;125=0.086;250=-0.199;500=-0.15;1K=0.15;2K=0.24;4K=0.39;8K=0.39;16K=0.39;preamp=1"

    .line 81
    .line 82
    const/16 v3, 0x8

    .line 83
    .line 84
    const v4, 0x7f080812

    .line 85
    .line 86
    .line 87
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 88
    .line 89
    .line 90
    const-string v6, "31=0.39;62=0.39;125=0;250=-0.19;500=-0.143;1K=0;2K=0.24;4K=0.492;8K=0.516;16K=0.499;preamp=1"

    .line 91
    .line 92
    const/16 v3, 0x9

    .line 93
    .line 94
    const v4, 0x7f080964

    .line 95
    .line 96
    .line 97
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 98
    .line 99
    .line 100
    const-string v6, "31=-0.2;62=-0.2;125=-0.2;250=-0.2;500=-0.1;1K=-0.1;2K=0;4K=0.42;8K=.64;16K=.82;preamp=1"

    .line 101
    .line 102
    const/4 v3, 0x4

    .line 103
    const v4, 0x7f08097c

    .line 104
    .line 105
    .line 106
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 107
    .line 108
    .line 109
    const-string v6, "31=-0.30;62=-0.25;125=0.15;250=0.15;500=0.15;1K=0.15;2K=0.14;4K=0.1;8K=0.1;16K=0.1;preamp=1"

    .line 110
    .line 111
    const/16 v3, 0xb

    .line 112
    .line 113
    const v4, 0x7f08030b

    .line 114
    .line 115
    .line 116
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 117
    .line 118
    .line 119
    const-string v6, "31=-0.30;62=-0.3;125=-0.1;250=0.1;500=0.3;1K=0.3;2K=0.1;4K=0;8K=-0.3;16K=-0.4;preamp=1"

    .line 120
    .line 121
    const/16 v3, 0xc

    .line 122
    .line 123
    const v4, 0x7f080378

    .line 124
    .line 125
    .line 126
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 127
    .line 128
    .line 129
    const-string v6, "31=0.2;62=0.2;125=0.2;250=0.0;500=-0.2;1K=-0.2;2K=0;4K=0;8K=0;16K=0;preamp=1"

    .line 130
    .line 131
    const/16 v3, 0xf

    .line 132
    .line 133
    const v4, 0x7f08090d

    .line 134
    .line 135
    .line 136
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 137
    .line 138
    .line 139
    const-string v6, "31=0.1;62=0.3;125=0.39;250=0.2;500=0.1;1K=0.0;2K=0.0;4K=0.0;8K=0.1;16K=0.2;preamp=1"

    .line 140
    .line 141
    const/16 v3, 0xd

    .line 142
    .line 143
    const v4, 0x7f08049f

    .line 144
    .line 145
    .line 146
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 147
    .line 148
    .line 149
    const-string v6, "31=0.3691548;62=0.1653552;125=0.058627367;250=-0.17592722;500=-0.3307554;1K=-0.70558697;2K=-0.8295697;4K=-0.8890234;8K=-0.7044911;16K=-0.44787562;preamp=1"

    .line 150
    .line 151
    const/16 v3, 0xe

    .line 152
    .line 153
    const v4, 0x7f08090c

    .line 154
    .line 155
    .line 156
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 157
    .line 158
    .line 159
    const-string v6, "31=0.0;62=0.0;125=-0.3;250=-0.3;500=-0.3;1K=-0.3;2K=-0.2;4K=0.0;8K=0.3;16K=0.3;preamp=1"

    .line 160
    .line 161
    const/16 v3, 0x10

    .line 162
    .line 163
    const v4, 0x7f08090e

    .line 164
    .line 165
    .line 166
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 167
    .line 168
    .line 169
    new-instance v3, Lׅ/qr;

    .line 170
    .line 171
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 172
    .line 173
    .line 174
    new-instance v7, Lׅ/pr;

    .line 175
    .line 176
    const/16 v8, 0xa

    .line 177
    .line 178
    const/4 v9, -0x1

    .line 179
    invoke-direct {v7, v8, v9, v9}, Lׅ/pr;-><init>(III)V

    .line 180
    .line 181
    .line 182
    const/4 v10, 0x0

    .line 183
    invoke-virtual {v7, v8, v9, v9, v10}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iput-object v0, v7, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 188
    .line 189
    iget-object v0, v7, Lׅ/pr;->x:Lcom/auris/dsp/data/Band;

    .line 190
    .line 191
    const/high16 v11, 0x41000000    # 8.0f

    .line 192
    .line 193
    invoke-virtual {v0, v11}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 194
    .line 195
    .line 196
    const/16 v4, 0x13

    .line 197
    .line 198
    const v5, 0x7f080972

    .line 199
    .line 200
    .line 201
    move-object/from16 v0, p0

    .line 202
    .line 203
    move/from16 v6, p2

    .line 204
    .line 205
    invoke-static/range {v0 .. v7}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 206
    .line 207
    .line 208
    new-instance v7, Lׅ/pr;

    .line 209
    .line 210
    invoke-direct {v7, v8, v9, v9}, Lׅ/pr;-><init>(III)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v7, v8, v9, v9, v10}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    iput-object v0, v7, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 218
    .line 219
    iget-object v0, v7, Lׅ/pr;->y:Lcom/auris/dsp/data/Band;

    .line 220
    .line 221
    const/high16 v12, 0x40c00000    # 6.0f

    .line 222
    .line 223
    invoke-virtual {v0, v12}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 224
    .line 225
    .line 226
    const/16 v4, 0x14

    .line 227
    .line 228
    const v5, 0x7f080971

    .line 229
    .line 230
    .line 231
    move-object/from16 v0, p0

    .line 232
    .line 233
    invoke-static/range {v0 .. v7}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 234
    .line 235
    .line 236
    new-instance v7, Lׅ/pr;

    .line 237
    .line 238
    invoke-direct {v7, v8, v9, v9}, Lׅ/pr;-><init>(III)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7, v8, v9, v9, v10}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    iput-object v0, v7, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 246
    .line 247
    iget-object v0, v7, Lׅ/pr;->x:Lcom/auris/dsp/data/Band;

    .line 248
    .line 249
    invoke-virtual {v0, v11}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 250
    .line 251
    .line 252
    iget-object v0, v7, Lׅ/pr;->y:Lcom/auris/dsp/data/Band;

    .line 253
    .line 254
    invoke-virtual {v0, v12}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 255
    .line 256
    .line 257
    const/16 v4, 0x15

    .line 258
    .line 259
    const v5, 0x7f080973

    .line 260
    .line 261
    .line 262
    move-object/from16 v0, p0

    .line 263
    .line 264
    invoke-static/range {v0 .. v7}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 265
    .line 266
    .line 267
    new-instance v11, Landroid/content/ContentValues;

    .line 268
    .line 269
    invoke-direct {v11}, Landroid/content/ContentValues;-><init>()V

    .line 270
    .line 271
    .line 272
    const/high16 v0, 0x40c00000    # 6.0f

    .line 273
    .line 274
    new-instance v12, Lׅ/qr;

    .line 275
    .line 276
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 277
    .line 278
    .line 279
    new-instance v1, Lׅ/pr;

    .line 280
    .line 281
    invoke-direct {v1, v10, v9, v9}, Lׅ/pr;-><init>(III)V

    .line 282
    .line 283
    .line 284
    const/4 v2, 0x2

    .line 285
    invoke-virtual {v1, v2}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    array-length v4, v3

    .line 290
    const/4 v5, 0x0

    .line 291
    const/4 v6, 0x0

    .line 292
    :goto_0
    const/high16 v7, 0x40e00000    # 7.0f

    .line 293
    .line 294
    const v8, -0xffcd00

    .line 295
    .line 296
    .line 297
    const/4 v13, 0x3

    .line 298
    const/4 v14, 0x1

    .line 299
    if-ge v5, v4, :cond_2

    .line 300
    .line 301
    aget-object v15, v3, v5

    .line 302
    .line 303
    add-int/lit8 v16, v6, 0x1

    .line 304
    .line 305
    if-eq v6, v2, :cond_1

    .line 306
    .line 307
    if-eq v6, v13, :cond_0

    .line 308
    .line 309
    goto :goto_1

    .line 310
    :cond_0
    invoke-virtual {v15, v14}, Lcom/auris/dsp/data/Band;->H(I)V

    .line 311
    .line 312
    .line 313
    const/16 v6, 0x1f40

    .line 314
    .line 315
    invoke-virtual {v15, v6}, Lcom/auris/dsp/data/Band;->X(I)V

    .line 316
    .line 317
    .line 318
    const v6, 0x40c66666    # 6.2f

    .line 319
    .line 320
    .line 321
    invoke-virtual {v15, v6}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 322
    .line 323
    .line 324
    const v6, 0x3f547ae1    # 0.83f

    .line 325
    .line 326
    .line 327
    invoke-virtual {v15, v6}, Lcom/auris/dsp/data/Band;->K(F)V

    .line 328
    .line 329
    .line 330
    iput v8, v15, Lcom/auris/dsp/data/Band;->у:I

    .line 331
    .line 332
    goto :goto_1

    .line 333
    :cond_1
    invoke-virtual {v15, v10}, Lcom/auris/dsp/data/Band;->H(I)V

    .line 334
    .line 335
    .line 336
    const/16 v6, 0x64

    .line 337
    .line 338
    invoke-virtual {v15, v6}, Lcom/auris/dsp/data/Band;->X(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v15, v7}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 342
    .line 343
    .line 344
    const v6, 0x3f83d70a    # 1.03f

    .line 345
    .line 346
    .line 347
    invoke-virtual {v15, v6}, Lcom/auris/dsp/data/Band;->K(F)V

    .line 348
    .line 349
    .line 350
    const/high16 v6, -0xab0000

    .line 351
    .line 352
    iput v6, v15, Lcom/auris/dsp/data/Band;->у:I

    .line 353
    .line 354
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 355
    .line 356
    move/from16 v6, v16

    .line 357
    .line 358
    goto :goto_0

    .line 359
    :cond_2
    iput-object v3, v1, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 360
    .line 361
    const/4 v3, 0x3

    .line 362
    const/4 v13, 0x3

    .line 363
    const/4 v4, 0x1

    .line 364
    const v14, 0x7f0800b1

    .line 365
    .line 366
    .line 367
    move-object/from16 v9, p0

    .line 368
    .line 369
    move-object/from16 v10, p1

    .line 370
    .line 371
    move/from16 v15, p2

    .line 372
    .line 373
    move-object/from16 v16, v1

    .line 374
    .line 375
    const/4 v0, 0x0

    .line 376
    const/4 v1, -0x1

    .line 377
    const/high16 v3, 0x40c00000    # 6.0f

    .line 378
    .line 379
    const/4 v4, 0x3

    .line 380
    const/4 v5, 0x1

    .line 381
    invoke-static/range {v9 .. v16}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 382
    .line 383
    .line 384
    new-instance v6, Lׅ/pr;

    .line 385
    .line 386
    invoke-direct {v6, v0, v1, v1}, Lׅ/pr;-><init>(III)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v6, v5}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 390
    .line 391
    .line 392
    move-result-object v9

    .line 393
    array-length v10, v9

    .line 394
    const/4 v13, 0x0

    .line 395
    const/4 v14, 0x0

    .line 396
    :goto_2
    if-ge v13, v10, :cond_4

    .line 397
    .line 398
    aget-object v15, v9, v13

    .line 399
    .line 400
    add-int/lit8 v16, v14, 0x1

    .line 401
    .line 402
    if-ne v14, v2, :cond_3

    .line 403
    .line 404
    invoke-virtual {v15, v0}, Lcom/auris/dsp/data/Band;->H(I)V

    .line 405
    .line 406
    .line 407
    const/16 v14, 0x8e

    .line 408
    .line 409
    invoke-virtual {v15, v14}, Lcom/auris/dsp/data/Band;->X(I)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v15, v7}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 413
    .line 414
    .line 415
    const v14, 0x3ffeb852    # 1.99f

    .line 416
    .line 417
    .line 418
    invoke-virtual {v15, v14}, Lcom/auris/dsp/data/Band;->K(F)V

    .line 419
    .line 420
    .line 421
    iput v8, v15, Lcom/auris/dsp/data/Band;->у:I

    .line 422
    .line 423
    :cond_3
    add-int/lit8 v13, v13, 0x1

    .line 424
    .line 425
    move/from16 v14, v16

    .line 426
    .line 427
    goto :goto_2

    .line 428
    :cond_4
    iput-object v9, v6, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 429
    .line 430
    const/16 v13, 0x11

    .line 431
    .line 432
    const v14, 0x7f0807bb

    .line 433
    .line 434
    .line 435
    move-object/from16 v9, p0

    .line 436
    .line 437
    move-object/from16 v10, p1

    .line 438
    .line 439
    move/from16 v15, p2

    .line 440
    .line 441
    move-object/from16 v16, v6

    .line 442
    .line 443
    invoke-static/range {v9 .. v16}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 444
    .line 445
    .line 446
    new-instance v6, Lׅ/pr;

    .line 447
    .line 448
    invoke-direct {v6, v0, v1, v1}, Lׅ/pr;-><init>(III)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v6, v5}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    array-length v8, v7

    .line 456
    const/4 v9, 0x0

    .line 457
    const/4 v10, 0x0

    .line 458
    :goto_3
    const/4 v13, 0x4

    .line 459
    if-ge v10, v8, :cond_6

    .line 460
    .line 461
    aget-object v14, v7, v10

    .line 462
    .line 463
    add-int/lit8 v15, v9, 0x1

    .line 464
    .line 465
    if-ne v9, v2, :cond_5

    .line 466
    .line 467
    invoke-virtual {v14, v13}, Lcom/auris/dsp/data/Band;->H(I)V

    .line 468
    .line 469
    .line 470
    const/16 v9, 0x83

    .line 471
    .line 472
    invoke-virtual {v14, v9}, Lcom/auris/dsp/data/Band;->X(I)V

    .line 473
    .line 474
    .line 475
    const v9, 0x40c9999a    # 6.3f

    .line 476
    .line 477
    .line 478
    invoke-virtual {v14, v9}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 479
    .line 480
    .line 481
    const v9, 0x3f7851ec    # 0.97f

    .line 482
    .line 483
    .line 484
    invoke-virtual {v14, v9}, Lcom/auris/dsp/data/Band;->K(F)V

    .line 485
    .line 486
    .line 487
    const v9, -0x77ef00

    .line 488
    .line 489
    .line 490
    iput v9, v14, Lcom/auris/dsp/data/Band;->у:I

    .line 491
    .line 492
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 493
    .line 494
    move v9, v15

    .line 495
    goto :goto_3

    .line 496
    :cond_6
    iput-object v7, v6, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 497
    .line 498
    const/4 v7, 0x4

    .line 499
    const/16 v13, 0xf

    .line 500
    .line 501
    const v14, 0x7f08090d

    .line 502
    .line 503
    .line 504
    move-object/from16 v9, p0

    .line 505
    .line 506
    move-object/from16 v10, p1

    .line 507
    .line 508
    move/from16 v15, p2

    .line 509
    .line 510
    move-object/from16 v16, v6

    .line 511
    .line 512
    invoke-static/range {v9 .. v16}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 513
    .line 514
    .line 515
    new-instance v6, Lׅ/pr;

    .line 516
    .line 517
    invoke-direct {v6, v0, v1, v1}, Lׅ/pr;-><init>(III)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v6, v5}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 521
    .line 522
    .line 523
    move-result-object v8

    .line 524
    array-length v9, v8

    .line 525
    const/4 v10, 0x0

    .line 526
    const/4 v13, 0x0

    .line 527
    :goto_4
    if-ge v10, v9, :cond_8

    .line 528
    .line 529
    aget-object v14, v8, v10

    .line 530
    .line 531
    add-int/lit8 v15, v13, 0x1

    .line 532
    .line 533
    if-ne v13, v2, :cond_7

    .line 534
    .line 535
    invoke-virtual {v14, v5}, Lcom/auris/dsp/data/Band;->H(I)V

    .line 536
    .line 537
    .line 538
    const/16 v13, 0xd16

    .line 539
    .line 540
    invoke-virtual {v14, v13}, Lcom/auris/dsp/data/Band;->X(I)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v14, v3}, Lcom/auris/dsp/data/Band;->y(F)V

    .line 544
    .line 545
    .line 546
    const/high16 v13, 0x3fa00000    # 1.25f

    .line 547
    .line 548
    invoke-virtual {v14, v13}, Lcom/auris/dsp/data/Band;->K(F)V

    .line 549
    .line 550
    .line 551
    const v13, -0xcccd00

    .line 552
    .line 553
    .line 554
    iput v13, v14, Lcom/auris/dsp/data/Band;->у:I

    .line 555
    .line 556
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 557
    .line 558
    move v13, v15

    .line 559
    goto :goto_4

    .line 560
    :cond_8
    iput-object v8, v6, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 561
    .line 562
    const/16 v13, 0x12

    .line 563
    .line 564
    const v14, 0x7f08014b

    .line 565
    .line 566
    .line 567
    move-object/from16 v9, p0

    .line 568
    .line 569
    move-object/from16 v10, p1

    .line 570
    .line 571
    move/from16 v15, p2

    .line 572
    .line 573
    move-object/from16 v16, v6

    .line 574
    .line 575
    invoke-static/range {v9 .. v16}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 576
    .line 577
    .line 578
    new-instance v2, Lׅ/kn;

    .line 579
    .line 580
    const/4 v3, 0x1

    .line 581
    invoke-direct {v2, v3}, Lׅ/kn;-><init>(I)V

    .line 582
    .line 583
    .line 584
    new-instance v3, Lׅ/pr;

    .line 585
    .line 586
    invoke-direct {v3, v0, v1, v1}, Lׅ/pr;-><init>(III)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v3, v4}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 590
    .line 591
    .line 592
    move-result-object v4

    .line 593
    array-length v5, v4

    .line 594
    const/4 v6, 0x0

    .line 595
    const/4 v10, 0x0

    .line 596
    :goto_5
    if-ge v10, v5, :cond_9

    .line 597
    .line 598
    aget-object v8, v4, v10

    .line 599
    .line 600
    add-int/lit8 v9, v6, 0x1

    .line 601
    .line 602
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 603
    .line 604
    .line 605
    move-result-object v6

    .line 606
    invoke-virtual {v2, v8, v6}, Lׅ/kn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    add-int/lit8 v10, v10, 0x1

    .line 610
    .line 611
    move v6, v9

    .line 612
    goto :goto_5

    .line 613
    :cond_9
    iput-object v4, v3, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 614
    .line 615
    const/16 v13, 0xc

    .line 616
    .line 617
    const v14, 0x7f080378

    .line 618
    .line 619
    .line 620
    move-object/from16 v9, p0

    .line 621
    .line 622
    move-object/from16 v10, p1

    .line 623
    .line 624
    move/from16 v15, p2

    .line 625
    .line 626
    move-object/from16 v16, v3

    .line 627
    .line 628
    invoke-static/range {v9 .. v16}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 629
    .line 630
    .line 631
    new-instance v2, Lׅ/kn;

    .line 632
    .line 633
    const/4 v3, 0x2

    .line 634
    invoke-direct {v2, v3}, Lׅ/kn;-><init>(I)V

    .line 635
    .line 636
    .line 637
    new-instance v3, Lׅ/pr;

    .line 638
    .line 639
    invoke-direct {v3, v0, v1, v1}, Lׅ/pr;-><init>(III)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v3, v7}, Lׅ/pr;->A(I)[Lcom/auris/dsp/data/Band;

    .line 643
    .line 644
    .line 645
    move-result-object v1

    .line 646
    array-length v4, v1

    .line 647
    const/4 v10, 0x0

    .line 648
    :goto_6
    if-ge v10, v4, :cond_a

    .line 649
    .line 650
    aget-object v5, v1, v10

    .line 651
    .line 652
    add-int/lit8 v6, v0, 0x1

    .line 653
    .line 654
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    invoke-virtual {v2, v5, v0}, Lׅ/kn;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    add-int/lit8 v10, v10, 0x1

    .line 662
    .line 663
    move v0, v6

    .line 664
    goto :goto_6

    .line 665
    :cond_a
    iput-object v1, v3, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 666
    .line 667
    const/16 v13, 0x16

    .line 668
    .line 669
    const v14, 0x7f0809b1

    .line 670
    .line 671
    .line 672
    move-object/from16 v9, p0

    .line 673
    .line 674
    move-object/from16 v10, p1

    .line 675
    .line 676
    move/from16 v15, p2

    .line 677
    .line 678
    move-object/from16 v16, v3

    .line 679
    .line 680
    invoke-static/range {v9 .. v16}, Lׅ/qq0;->t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V

    .line 681
    .line 682
    .line 683
    return-void
.end method

.method public static U(Ljava/lang/String;Lׅ/oy;Landroid/content/Context;Lׅ/sl1;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "resolveDynamicUrl FAIL !url for path="

    .line 2
    .line 3
    const-string v1, "resolveDynamicUrl FAIL !bundle for path="

    .line 4
    .line 5
    invoke-static {p0}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const-string v3, "PSRnpUtils"

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    const-string p1, "resolveDynamicUrl FAILpath="

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-virtual {p3, p2, p0}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    if-nez p3, :cond_1

    .line 28
    .line 29
    const-string p1, "resolveDynamicUrl FAIL !uri for path="

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_1
    :try_start_0
    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const-string v2, "com.auris.audioplayer:get_url"

    .line 44
    .line 45
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const/4 v5, 0x0

    .line 50
    invoke-virtual {p2, p3, v2, v4, v5}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    if-nez p2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {v3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :catchall_0
    move-exception p2

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const-string p3, "url"

    .line 67
    .line 68
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-static {p3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {v3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_3
    const-string v0, "headers"

    .line 87
    .line 88
    const-string v1, "cookies"

    .line 89
    .line 90
    const-string v2, "method"

    .line 91
    .line 92
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const/4 v1, 0x0

    .line 97
    :goto_0
    const/4 v2, 0x3

    .line 98
    if-ge v1, v2, :cond_5

    .line 99
    .line 100
    aget-object v2, v0, v1

    .line 101
    .line 102
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    if-eqz v4, :cond_4

    .line 107
    .line 108
    invoke-virtual {p1, v2}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v4}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_5
    if-eqz p3, :cond_6

    .line 118
    .line 119
    return-object p3

    .line 120
    :cond_6
    const-string p0, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    .line 122
    return-object p0

    .line 123
    :goto_1
    const-string p3, "path"

    .line 124
    .line 125
    invoke-static {v3, p3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1}, Lׅ/oy;->clear()V

    .line 129
    .line 130
    .line 131
    return-object p0
.end method

.method public static V(Landroid/content/Context;Ljava/lang/String;Ljava/lang/StringBuilder;ZZ)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p4, :cond_0

    .line 3
    .line 4
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    move-object v1, p2

    .line 13
    :goto_0
    new-instance v2, Landroid/content/Intent;

    .line 14
    .line 15
    const-string v3, "android.intent.action.SENDTO"

    .line 16
    .line 17
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v3, "mailto:"

    .line 21
    .line 22
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    invoke-static {p0, v1, v0}, Lׅ/qq0;->Х(Landroid/content/Context;Ljava/lang/StringBuilder;Z)V

    .line 30
    .line 31
    .line 32
    if-eqz p3, :cond_1

    .line 33
    .line 34
    invoke-static {v1}, Lׅ/qq0;->X(Ljava/lang/StringBuilder;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    const-string p3, "android.intent.extra.EMAIL"

    .line 38
    .line 39
    const v3, 0x7f08095c

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    filled-new-array {v3}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v2, p3, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    const-string p3, "android.intent.extra.SUBJECT"

    .line 54
    .line 55
    invoke-virtual {v2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    if-eqz p4, :cond_2

    .line 59
    .line 60
    const-string p1, "\n"

    .line 61
    .line 62
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :cond_2
    const-string p1, "android.intent.extra.TEXT"

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {v2, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    const p1, 0x7f0808b7

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {v2, p1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const/high16 p2, 0x10000000

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :goto_1
    const-string p2, "EmailHelper"

    .line 99
    .line 100
    const-string p3, ""

    .line 101
    .line 102
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 103
    .line 104
    .line 105
    new-instance p2, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    const-string p3, "Failed to open: "

    .line 108
    .line 109
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public static W([I)Ljava/lang/String;
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    const-string p0, "[]"

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    array-length v1, p0

    .line 10
    mul-int/lit8 v1, v1, 0x6

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x5b

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aget v1, p0, v1

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    :goto_0
    array-length v2, p0

    .line 28
    if-ge v1, v2, :cond_1

    .line 29
    .line 30
    const-string v2, ", 0x"

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    aget v2, p0, v1

    .line 36
    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/16 p0, 0x5d

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static X(Ljava/lang/StringBuilder;)V
    .locals 8

    .line 1
    const-string v0, "\n"

    .line 2
    .line 3
    const-string v1, "\n\n"

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    const-string v1, "AurAudio"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " Log ======================\n"

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v4, "logcat -d -t 4096"

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    .line 34
    .line 35
    .line 36
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 37
    :try_start_1
    new-instance v4, Ljava/io/BufferedReader;

    .line 38
    .line 39
    new-instance v5, Ljava/io/InputStreamReader;

    .line 40
    .line 41
    invoke-direct {v5, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 45
    .line 46
    .line 47
    :goto_0
    :try_start_2
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v2

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    :goto_1
    invoke-static {v4}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v3}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :catchall_1
    move-exception v4

    .line 70
    move-object v7, v4

    .line 71
    move-object v4, v2

    .line 72
    move-object v2, v7

    .line 73
    goto :goto_2

    .line 74
    :catchall_2
    move-exception v3

    .line 75
    move-object v4, v2

    .line 76
    move-object v2, v3

    .line 77
    move-object v3, v4

    .line 78
    :goto_2
    :try_start_3
    const-string v5, "EmailHelper"

    .line 79
    .line 80
    const-string v6, ""

    .line 81
    .line 82
    invoke-static {v5, v6, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :goto_3
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    const v3, 0x3d400

    .line 91
    .line 92
    .line 93
    if-le v2, v3, :cond_2

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    sub-int/2addr v2, v3

    .line 100
    add-int/2addr v2, v1

    .line 101
    invoke-virtual {p0, v0, v2}, Ljava/lang/StringBuilder;->indexOf(Ljava/lang/String;I)I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    const/4 v4, -0x1

    .line 106
    if-eq v3, v4, :cond_1

    .line 107
    .line 108
    move v2, v3

    .line 109
    :cond_1
    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v2, "== cut ==\n"

    .line 113
    .line 114
    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    :cond_2
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :catchall_3
    move-exception p0

    .line 122
    invoke-static {v4}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v3}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 126
    .line 127
    .line 128
    throw p0
.end method

.method public static Y(II[B)V
    .locals 3

    .line 1
    add-int/lit8 v0, p0, 0x1

    .line 2
    .line 3
    int-to-byte v1, p1

    .line 4
    aput-byte v1, p2, p0

    .line 5
    .line 6
    add-int/lit8 v1, p0, 0x2

    .line 7
    .line 8
    shr-int/lit8 v2, p1, 0x8

    .line 9
    .line 10
    int-to-byte v2, v2

    .line 11
    aput-byte v2, p2, v0

    .line 12
    .line 13
    add-int/lit8 p0, p0, 0x3

    .line 14
    .line 15
    shr-int/lit8 v0, p1, 0x10

    .line 16
    .line 17
    int-to-byte v0, v0

    .line 18
    aput-byte v0, p2, v1

    .line 19
    .line 20
    shr-int/lit8 p1, p1, 0x18

    .line 21
    .line 22
    int-to-byte p1, p1

    .line 23
    aput-byte p1, p2, p0

    .line 24
    .line 25
    return-void
.end method

.method public static Z(Landroid/os/Parcel;Landroid/os/Parcelable;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, p0, v0}, Landroid/os/Parcelable;->writeToParcel(Landroid/os/Parcel;I)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static a(Landroid/content/Context;Lׅ/ft0;I)Landroid/content/res/ColorStateList;
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/res/TypedArray;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {p0, v0}, Lׅ/v8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    invoke-virtual {p1, p2}, Lׅ/ft0;->c(I)Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static b(Landroid/content/Context;)Ljava/io/File;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    const-string v2, "/"

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v3, "/Android/data/"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v1, "/Android/data/_"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 72
    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    return-object v0

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    const-string v1, "MilkUtils"

    .line 102
    .line 103
    const-string v2, ""

    .line 104
    .line 105
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 106
    .line 107
    .line 108
    new-instance v0, Ljava/io/File;

    .line 109
    .line 110
    const-string v1, "/sdcard/"

    .line 111
    .line 112
    invoke-static {v1, p0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    return-object v0
.end method

.method public static c(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;
    .locals 5

    .line 1
    invoke-static {p0, p1, p2}, Lׅ/qq0;->С(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    new-instance v0, Ljava/lang/AssertionError;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "bad behavior id="

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v2, "0x"

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/4 v3, -0x1

    .line 23
    if-eq p2, v3, :cond_0

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, p2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {p2, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {p2, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const-string v2, "<failed> 0x"

    .line 64
    .line 65
    invoke-static {v2, p2}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {p2, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const-string v2, "<null view> 0x"

    .line 79
    .line 80
    invoke-static {v2, p2}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    :goto_0
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p2, " clazz="

    .line 88
    .line 89
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string p0, " view="

    .line 96
    .line 97
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_2
    return-object v0
.end method

.method public static final d(Landroid/database/sqlite/SQLiteDatabase;)Lׅ/c5;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x9

    .line 3
    .line 4
    :try_start_0
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 5
    .line 6
    const-string v2, "SELECT"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object v2, v1, v3

    .line 10
    .line 11
    const-string v2, "(SELECT COUNT(*) FROM folder_files) + (SELECT COUNT(*) FROM playlist_entries) + (SELECT COUNT(*) FROM queue) AS _cnt1,"

    .line 12
    .line 13
    aput-object v2, v1, v0

    .line 14
    .line 15
    const-string v2, "(SELECT MAX(_id) FROM folder_files) AS _max1,"

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    aput-object v2, v1, v4

    .line 19
    .line 20
    const-string v2, "(SELECT COUNT(*) FROM"

    .line 21
    .line 22
    const/4 v5, 0x3

    .line 23
    aput-object v2, v1, v5

    .line 24
    .line 25
    const-string v2, "lrc_files"

    .line 26
    .line 27
    const/4 v6, 0x4

    .line 28
    aput-object v2, v1, v6

    .line 29
    .line 30
    const-string v7, ") AS _cnt2,"

    .line 31
    .line 32
    const/4 v8, 0x5

    .line 33
    aput-object v7, v1, v8

    .line 34
    .line 35
    const-string v7, "(SELECT MAX(_id) FROM "

    .line 36
    .line 37
    const/4 v8, 0x6

    .line 38
    aput-object v7, v1, v8

    .line 39
    .line 40
    const/4 v7, 0x7

    .line 41
    aput-object v2, v1, v7

    .line 42
    .line 43
    const-string v2, ") AS _max2"

    .line 44
    .line 45
    const/16 v7, 0x8

    .line 46
    .line 47
    aput-object v2, v1, v7

    .line 48
    .line 49
    invoke-static {v1}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {p0, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 55
    .line 56
    .line 57
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 58
    const-wide/16 v1, 0x0

    .line 59
    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    :try_start_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_0

    .line 67
    .line 68
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v7

    .line 76
    invoke-interface {p0, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-interface {p0, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 81
    .line 82
    .line 83
    move-result-wide v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception v1

    .line 86
    goto :goto_1

    .line 87
    :cond_0
    move-wide v7, v1

    .line 88
    move-wide v9, v7

    .line 89
    const/4 v1, 0x0

    .line 90
    const/4 v2, 0x0

    .line 91
    :goto_0
    :try_start_2
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catchall_1
    move-exception p0

    .line 96
    goto :goto_3

    .line 97
    :goto_1
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 98
    :catchall_2
    move-exception v2

    .line 99
    :try_start_4
    invoke-static {p0, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    throw v2

    .line 103
    :cond_1
    move-wide v7, v1

    .line 104
    move-wide v9, v7

    .line 105
    const/4 v1, 0x0

    .line 106
    const/4 v2, 0x0

    .line 107
    :goto_2
    new-instance p0, Lׅ/c5;

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lׅ/c5;-><init>(I)V

    .line 110
    .line 111
    .line 112
    int-to-long v11, v1

    .line 113
    int-to-long v1, v2

    .line 114
    new-array v6, v6, [J

    .line 115
    .line 116
    aput-wide v11, v6, v3

    .line 117
    .line 118
    aput-wide v7, v6, v0

    .line 119
    .line 120
    aput-wide v1, v6, v4

    .line 121
    .line 122
    aput-wide v9, v6, v5

    .line 123
    .line 124
    iput-object v6, p0, Lׅ/c5;->A:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 125
    .line 126
    return-object p0

    .line 127
    :goto_3
    const-string v1, "ScanUtils"

    .line 128
    .line 129
    const-string v2, ""

    .line 130
    .line 131
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 132
    .line 133
    .line 134
    new-instance p0, Lׅ/c5;

    .line 135
    .line 136
    invoke-direct {p0, v0}, Lׅ/c5;-><init>(I)V

    .line 137
    .line 138
    .line 139
    return-object p0
.end method

.method public static e(Landroid/content/Context;Landroid/content/res/TypedArray;II)I
    .locals 3

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    iget v1, v0, Landroid/util/TypedValue;->type:I

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v1, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget p1, v0, Landroid/util/TypedValue;->data:I

    .line 23
    .line 24
    filled-new-array {p1}, [I

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 38
    .line 39
    .line 40
    return p1

    .line 41
    :cond_1
    :goto_0
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method

.method public static f(Landroid/content/Context;Z)Ljava/io/File;
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/qj1;->В:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    :try_start_0
    sget-object p1, Lׅ/b40;->y1:Lׅ/hh;

    .line 8
    .line 9
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lׅ/qq0;->l(Landroid/content/Context;)Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/io/File;->canWrite()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    invoke-virtual {p0, p1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    return-object p1

    .line 34
    :goto_0
    const-string v0, "AppCacheDirs"

    .line 35
    .line 36
    const-string v1, ""

    .line 37
    .line 38
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    :cond_1
    new-instance p1, Ljava/io/File;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "/sdcard/Android/data/"

    .line 48
    .line 49
    invoke-static {v0, p0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_2
    invoke-static {p0}, Lׅ/qq0;->l(Landroid/content/Context;)Ljava/io/File;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public static g(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    invoke-virtual {p2, p0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, p0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, v0}, Lׅ/cy0;->О(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {p2, p0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static h(Landroid/content/Context;)Ljava/lang/String;
    .locals 8

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const v0, 0x7f0f0048

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    array-length v0, p0

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    :goto_0
    if-ge v7, v0, :cond_3

    .line 34
    .line 35
    aget-object v4, p0, v7

    .line 36
    .line 37
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {v1, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v4, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_1
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    const/4 v2, 0x1

    .line 64
    const/4 v3, 0x0

    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {v4, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    return-object p0

    .line 81
    :cond_2
    :goto_1
    add-int/lit8 v7, v7, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    move-object p0, v0

    .line 86
    const-string v0, "SupportHelper"

    .line 87
    .line 88
    const-string v1, ""

    .line 89
    .line 90
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 91
    .line 92
    .line 93
    :cond_3
    const-string p0, "en_us"

    .line 94
    .line 95
    return-object p0
.end method

.method public static i(Landroid/database/Cursor;Lׅ/t81;Ljava/lang/StringBuilder;Landroid/content/Context;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, ""

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v2, v3

    .line 19
    :goto_0
    const/4 v4, 0x1

    .line 20
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const/4 v5, 0x3

    .line 25
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v10

    .line 29
    const/4 v5, 0x2

    .line 30
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const/16 v6, 0xd

    .line 35
    .line 36
    invoke-interface {v0, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v6

    .line 40
    const/16 v8, 0x14

    .line 41
    .line 42
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 43
    .line 44
    .line 45
    move-result-wide v8

    .line 46
    const/16 v11, 0xc

    .line 47
    .line 48
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v14

    .line 52
    const/16 v11, 0x13

    .line 53
    .line 54
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v11

    .line 58
    const v0, 0x7f080987

    .line 59
    .line 60
    .line 61
    move-object/from16 v12, p3

    .line 62
    .line 63
    invoke-virtual {v12, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v12, Lׅ/m30;->с:Lׅ/xu1;

    .line 68
    .line 69
    iget-boolean v12, v12, Lׅ/ih;->А:Z

    .line 70
    .line 71
    const/4 v13, 0x0

    .line 72
    invoke-static {v4, v13, v2, v0, v12}, Lׅ/n12;->Н(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    sget-object v2, Lׅ/m30;->O:Lׅ/xu1;

    .line 80
    .line 81
    iget-boolean v13, v2, Lׅ/ih;->А:Z

    .line 82
    .line 83
    const-string v12, ""

    .line 84
    .line 85
    invoke-static/range {v6 .. v13}, Lׅ/n12;->K(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    const-string v6, " - "

    .line 94
    .line 95
    if-lez v4, :cond_1

    .line 96
    .line 97
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_1
    sget-object v2, Lׅ/m30;->a:Lׅ/xu1;

    .line 104
    .line 105
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 106
    .line 107
    const-wide/16 v7, 0x3e8

    .line 108
    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    cmp-long v2, v14, v7

    .line 112
    .line 113
    if-nez v2, :cond_2

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_2
    cmp-long v2, v14, v7

    .line 117
    .line 118
    if-eqz v2, :cond_3

    .line 119
    .line 120
    if-eqz v5, :cond_3

    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-lez v2, :cond_3

    .line 127
    .line 128
    move-object v3, v5

    .line 129
    goto :goto_1

    .line 130
    :cond_3
    if-nez v0, :cond_4

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    move-object v3, v0

    .line 134
    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-lez v0, :cond_5

    .line 139
    .line 140
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    :cond_5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    move-object/from16 v1, p1

    .line 151
    .line 152
    iput-object v0, v1, Lׅ/t81;->B:Ljava/lang/String;

    .line 153
    .line 154
    return-void
.end method

.method public static j(ILandroid/content/res/Resources;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :pswitch_0
    const p0, 0x7f0803ec

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_1
    const p0, 0x7f0802e4

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_2
    const p0, 0x7f0807be

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_3
    if-eqz p2, :cond_0

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    new-array p0, p0, [Ljava/lang/Object;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    aput-object p2, p0, v0

    .line 40
    .line 41
    const p2, 0x7f0803e8

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2, p0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_0
    const p0, 0x7f0803e9

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_1
    const p0, 0x7f0801dd

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :pswitch_data_0
    .packed-switch -0xb
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static k()[Lׅ/nf1;
    .locals 16

    .line 1
    new-instance v0, Lׅ/nf1;

    .line 2
    .line 3
    const-string v1, "bind_to_speaker"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3, v2}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lׅ/nf1;

    .line 11
    .line 12
    const-string v4, "bind_to_wired"

    .line 13
    .line 14
    invoke-direct {v1, v4, v3, v2, v2}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 15
    .line 16
    .line 17
    new-instance v4, Lׅ/nf1;

    .line 18
    .line 19
    const-string v5, "bind_to_bt"

    .line 20
    .line 21
    const/4 v6, 0x2

    .line 22
    invoke-direct {v4, v5, v6, v2, v2}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 23
    .line 24
    .line 25
    new-instance v5, Lׅ/nf1;

    .line 26
    .line 27
    const-string v7, "bind_to_usb"

    .line 28
    .line 29
    const/4 v8, 0x3

    .line 30
    invoke-direct {v5, v7, v8, v2, v2}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 31
    .line 32
    .line 33
    new-instance v7, Lׅ/nf1;

    .line 34
    .line 35
    const-string v9, "bind_to_cc"

    .line 36
    .line 37
    const/4 v10, 0x5

    .line 38
    invoke-direct {v7, v9, v10, v2, v2}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 39
    .line 40
    .line 41
    new-instance v9, Lׅ/nf1;

    .line 42
    .line 43
    const-string v11, "bind_to_other"

    .line 44
    .line 45
    const/4 v12, 0x4

    .line 46
    invoke-direct {v9, v11, v12, v3, v2}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 47
    .line 48
    .line 49
    new-instance v11, Lׅ/nf1;

    .line 50
    .line 51
    const-string v13, "__bind_to_track"

    .line 52
    .line 53
    const/16 v14, 0xff

    .line 54
    .line 55
    invoke-direct {v11, v13, v14, v3, v3}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 56
    .line 57
    .line 58
    new-instance v13, Lׅ/nf1;

    .line 59
    .line 60
    const-string v15, "__bind_to_cat"

    .line 61
    .line 62
    invoke-direct {v13, v15, v14, v3, v3}, Lׅ/nf1;-><init>(Ljava/lang/String;IZZ)V

    .line 63
    .line 64
    .line 65
    const/16 v14, 0x8

    .line 66
    .line 67
    new-array v14, v14, [Lׅ/nf1;

    .line 68
    .line 69
    aput-object v0, v14, v3

    .line 70
    .line 71
    aput-object v1, v14, v2

    .line 72
    .line 73
    aput-object v4, v14, v6

    .line 74
    .line 75
    aput-object v5, v14, v8

    .line 76
    .line 77
    aput-object v7, v14, v12

    .line 78
    .line 79
    aput-object v9, v14, v10

    .line 80
    .line 81
    const/4 v0, 0x6

    .line 82
    aput-object v11, v14, v0

    .line 83
    .line 84
    const/4 v0, 0x7

    .line 85
    aput-object v13, v14, v0

    .line 86
    .line 87
    return-object v14
.end method

.method public static l(Landroid/content/Context;)Ljava/io/File;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "/Android/data/_"

    .line 6
    .line 7
    const-string v1, "/"

    .line 8
    .line 9
    invoke-static {v0, p0, v1}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    const-string v1, "AppCacheDirs"

    .line 44
    .line 45
    const-string v2, ""

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    new-instance v0, Ljava/io/File;

    .line 51
    .line 52
    const-string v1, "/sdcard/"

    .line 53
    .line 54
    invoke-static {v1, p0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method

.method public static final m(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p1, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq p1, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x7

    .line 12
    if-eq p1, v1, :cond_1

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    const/16 v1, 0x9

    .line 19
    .line 20
    if-eq p1, v1, :cond_3

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    :try_start_0
    const-string p1, "ru.vk.store"

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    const p1, 0x7f020573

    .line 32
    .line 33
    .line 34
    :try_start_1
    invoke-virtual {p0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-string p1, "com.huawei.appmarket"

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/high16 p1, 0x7f120000

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const-string p1, "com.android.vending"

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :goto_0
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 70
    .line 71
    const/high16 v1, 0x42000000    # 32.0f

    .line 72
    .line 73
    mul-float v0, v0, v1

    .line 74
    .line 75
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    new-instance v1, Lׅ/q50;

    .line 80
    .line 81
    invoke-direct {v1, p1, v0, v0}, Lׅ/q50;-><init>(Landroid/graphics/drawable/Drawable;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    .line 83
    .line 84
    return-object v1

    .line 85
    :catchall_0
    :cond_4
    const p1, 0x7f020337

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method

.method public static n(Landroid/database/Cursor;Lׅ/tj1;ZLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 2
    .line 3
    instance-of v0, p1, Lׅ/ui1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const p0, 0x7f0801ed

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    check-cast p1, Lׅ/bh1;

    .line 16
    .line 17
    invoke-interface {p0}, Landroid/database/Cursor;->getPosition()I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    const/4 v0, 0x1

    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-nez p2, :cond_4

    .line 30
    .line 31
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-le p2, v0, :cond_1

    .line 36
    .line 37
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 38
    .line 39
    .line 40
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-nez p2, :cond_4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    invoke-interface {p0, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_2
    :try_start_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToPrevious()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-nez p2, :cond_4

    .line 55
    .line 56
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-le p2, v0, :cond_3

    .line 61
    .line 62
    invoke-interface {p0}, Landroid/database/Cursor;->moveToLast()Z

    .line 63
    .line 64
    .line 65
    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    :cond_3
    invoke-interface {p0, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 69
    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_4
    const/4 p2, 0x0

    .line 73
    :try_start_2
    invoke-interface {p0, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    invoke-interface {p1}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {p1, p4, v2, v3, p2}, Lׅ/ci1;->С(Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    invoke-interface {p0, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 86
    .line 87
    .line 88
    return-object p1

    .line 89
    :catch_0
    move-exception p1

    .line 90
    :try_start_3
    const-string p2, "PSRnpUtils"

    .line 91
    .line 92
    const-string p4, ""

    .line 93
    .line 94
    invoke-static {p2, p4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 95
    .line 96
    .line 97
    invoke-interface {p0, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 98
    .line 99
    .line 100
    return-object v1

    .line 101
    :catch_1
    invoke-interface {p0, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 102
    .line 103
    .line 104
    return-object v1

    .line 105
    :goto_1
    invoke-interface {p0, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 106
    .line 107
    .line 108
    throw p1
.end method

.method public static o(Landroid/content/Context;)[Ljava/io/File;
    .locals 6

    .line 1
    instance-of v0, p0, Landroid/app/Application;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    :goto_0
    const-string v1, "RestLibrary"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/mg1;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, Lׅ/qq0;->q(Landroid/content/Context;)Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Ljava/io/File;

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v2, "selected_aa"

    .line 35
    .line 36
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Ljava/io/File;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string v3, "selected_artist"

    .line 49
    .line 50
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const-string v4, "selected_composer"

    .line 63
    .line 64
    invoke-direct {v3, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, Ljava/io/File;

    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    const-string v5, "selected_playlist"

    .line 77
    .line 78
    invoke-direct {v4, p0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v5, Ljava/io/File;

    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const-string v0, "selected_genre"

    .line 91
    .line 92
    invoke-direct {v5, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x5

    .line 96
    new-array p0, p0, [Ljava/io/File;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    aput-object v1, p0, v0

    .line 100
    .line 101
    const/4 v0, 0x1

    .line 102
    aput-object v2, p0, v0

    .line 103
    .line 104
    const/4 v0, 0x2

    .line 105
    aput-object v3, p0, v0

    .line 106
    .line 107
    const/4 v0, 0x3

    .line 108
    aput-object v4, p0, v0

    .line 109
    .line 110
    const/4 v0, 0x4

    .line 111
    aput-object v5, p0, v0

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 115
    .line 116
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p0
.end method

.method public static final p(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    :try_start_1
    invoke-virtual {p0, p3}, Landroid/database/sqlite/SQLiteProgram;->bindAllArgsAsStrings([Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 9
    .line 10
    .line 11
    move-result-wide p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    :try_start_2
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 13
    .line 14
    .line 15
    return-wide p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    :try_start_3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_1
    move-exception p0

    .line 24
    :try_start_4
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    throw p1
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 28
    :catch_0
    :catchall_2
    return-wide p4
.end method

.method public static q(Landroid/content/Context;)Ljava/io/File;
    .locals 1

    .line 1
    sget-object v0, Lׅ/qq0;->B:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, v0}, Lׅ/qq0;->f(Landroid/content/Context;Z)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sput-object p0, Lׅ/qq0;->B:Ljava/io/File;

    .line 12
    .line 13
    return-object p0
.end method

.method public static r(I)Ljava/lang/String;
    .locals 5

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p0

    .line 4
    const-string v1, ""

    .line 5
    .line 6
    const-string v2, " DESC"

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    move-object v3, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v3, v1

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object v1, v2

    .line 16
    :cond_1
    const v0, -0x40000001    # -1.9999999f

    .line 17
    .line 18
    .line 19
    and-int/2addr p0, v0

    .line 20
    const-string v0, "years.year"

    .line 21
    .line 22
    if-eqz p0, :cond_4

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    const-string v4, ", years.year"

    .line 26
    .line 27
    if-eq p0, v2, :cond_3

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    if-eq p0, v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_2
    const-string p0, "years.num_files"

    .line 38
    .line 39
    :goto_1
    invoke-static {p0, v1, v4, v3}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_3
    const-string p0, "years.created_at"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public static final s(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/kq;->В:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lׅ/y4;

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v1, p1}, Lׅ/y4;->х(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    .line 26
    move-object v2, p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance v2, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    const-string v3, "Exception while trying to handle coroutine exception"

    .line 31
    .line 32
    invoke-direct {v2, v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2, p1}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3, v1, v2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :try_start_1
    new-instance v0, Lׅ/vu;

    .line 51
    .line 52
    invoke-direct {v0, p0}, Lׅ/vu;-><init>(Lkotlin/coroutines/CoroutineContext;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 56
    .line 57
    .line 58
    :catchall_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0, p0, p1}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static t(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;Lׅ/qr;IIZLׅ/pr;)V
    .locals 13

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lׅ/qr;->Х(Lׅ/pr;)Lׅ/v81;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v2, v0, Lׅ/pw0;->B:I

    .line 12
    .line 13
    if-lez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Lׅ/pr;->К()Z

    .line 16
    .line 17
    .line 18
    move-result v8

    .line 19
    const-string v9, ""

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/pw0;->x()[B

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    const/16 v10, 0xa

    .line 26
    .line 27
    move-object v3, p0

    .line 28
    move-object v4, p1

    .line 29
    move-object v5, p2

    .line 30
    move/from16 v6, p4

    .line 31
    .line 32
    move/from16 v7, p5

    .line 33
    .line 34
    move/from16 v12, p6

    .line 35
    .line 36
    invoke-static/range {v3 .. v12}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public static u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J
    .locals 10

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p2, Landroid/content/ContentValues;

    .line 4
    .line 5
    invoke-direct {p2}, Landroid/content/ContentValues;-><init>()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual/range {p6 .. p6}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, ""

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    :cond_1
    move-object/from16 v5, p6

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_2
    if-nez p8, :cond_1

    .line 23
    .line 24
    new-instance v0, Lׅ/pr;

    .line 25
    .line 26
    const/16 v5, 0xa

    .line 27
    .line 28
    const/4 v6, -0x1

    .line 29
    invoke-direct {v0, v5, v6, v6}, Lׅ/pr;-><init>(III)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v5, v6, v6, v4}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    iput-object v5, v0, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 37
    .line 38
    move-object/from16 v5, p6

    .line 39
    .line 40
    invoke-static {v5, v0, v2}, Lׅ/lp1;->a(Ljava/lang/String;Lׅ/pr;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-nez v6, :cond_3

    .line 45
    .line 46
    :goto_0
    move-object v0, v3

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    new-instance v6, Lׅ/qr;

    .line 49
    .line 50
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6, v0}, Lׅ/qr;->Х(Lׅ/pr;)Lׅ/v81;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_4

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_4
    invoke-virtual {v0}, Lׅ/pw0;->x()[B

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :goto_1
    if-eqz v0, :cond_5

    .line 65
    .line 66
    move-object v5, v1

    .line 67
    goto :goto_3

    .line 68
    :goto_2
    move-object/from16 v0, p8

    .line 69
    .line 70
    :cond_5
    :goto_3
    const-string v6, "preset"

    .line 71
    .line 72
    invoke-static {v6}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    invoke-virtual {p2, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 81
    .line 82
    .line 83
    const-string v6, "eq_presets.name"

    .line 84
    .line 85
    invoke-static {v6}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {p0, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p2, v6, p0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string p0, "parametric"

    .line 97
    .line 98
    invoke-static {p0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    const-string v6, "0"

    .line 103
    .line 104
    const-string v7, "1"

    .line 105
    .line 106
    if-eqz p5, :cond_6

    .line 107
    .line 108
    move-object v8, v7

    .line 109
    goto :goto_4

    .line 110
    :cond_6
    move-object v8, v6

    .line 111
    :goto_4
    invoke-virtual {p2, p0, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const-string p0, "eq_presets.updated_at"

    .line 115
    .line 116
    invoke-static {p0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 121
    .line 122
    .line 123
    move-result-wide v8

    .line 124
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    invoke-virtual {p2, p0, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 129
    .line 130
    .line 131
    if-eqz p9, :cond_7

    .line 132
    .line 133
    const-string p0, "eq_presets.data_blob"

    .line 134
    .line 135
    invoke-static {p0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p2, p0}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_7
    move-object v1, v5

    .line 144
    :goto_5
    const-string p0, "eq_presets._data"

    .line 145
    .line 146
    invoke-static {p0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p2, p0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    if-eqz v0, :cond_8

    .line 154
    .line 155
    const-string p0, "eq_presets.default_blob"

    .line 156
    .line 157
    invoke-static {p0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p2, p0, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 162
    .line 163
    .line 164
    :cond_8
    const/high16 p0, -0x80000000

    .line 165
    .line 166
    move/from16 v0, p7

    .line 167
    .line 168
    if-eq v0, p0, :cond_9

    .line 169
    .line 170
    const-string p0, "eq_presets.type"

    .line 171
    .line 172
    invoke-static {p0}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {p2, p0, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 181
    .line 182
    .line 183
    :cond_9
    const/4 p0, 0x2

    .line 184
    new-array p0, p0, [Ljava/lang/String;

    .line 185
    .line 186
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    aput-object v0, p0, v4

    .line 191
    .line 192
    if-eqz p5, :cond_a

    .line 193
    .line 194
    move-object v0, v7

    .line 195
    goto :goto_6

    .line 196
    :cond_a
    move-object v0, v6

    .line 197
    :goto_6
    aput-object v0, p0, v2

    .line 198
    .line 199
    const-string v0, "preset=? AND parametric=?"

    .line 200
    .line 201
    const-string v1, "eq_presets"

    .line 202
    .line 203
    invoke-virtual {p1, v1, p2, v0, p0}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-nez v0, :cond_d

    .line 208
    .line 209
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    aput-object v0, p0, v4

    .line 214
    .line 215
    if-eqz p5, :cond_b

    .line 216
    .line 217
    move-object v6, v7

    .line 218
    :cond_b
    aput-object v6, p0, v2

    .line 219
    .line 220
    const-string v0, "SELECT _id FROM eq_presets WHERE preset=? AND parametric=?"

    .line 221
    .line 222
    invoke-virtual {p1, v0, p0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    if-eqz p0, :cond_c

    .line 227
    .line 228
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_c

    .line 233
    .line 234
    invoke-interface {p0, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 235
    .line 236
    .line 237
    move-result-wide v0

    .line 238
    goto :goto_7

    .line 239
    :catchall_0
    move-exception v0

    .line 240
    move-object p1, v0

    .line 241
    goto :goto_8

    .line 242
    :cond_c
    invoke-virtual {p1, v1, v3, p2}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 243
    .line 244
    .line 245
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 246
    :goto_7
    invoke-static {p0, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 247
    .line 248
    .line 249
    goto :goto_9

    .line 250
    :goto_8
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 251
    :catchall_1
    move-exception v0

    .line 252
    move-object p2, v0

    .line 253
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 254
    .line 255
    .line 256
    throw p2

    .line 257
    :cond_d
    const-wide/16 v0, 0x0

    .line 258
    .line 259
    :goto_9
    invoke-virtual {p2}, Landroid/content/ContentValues;->clear()V

    .line 260
    .line 261
    .line 262
    return-wide v0
.end method

.method public static v(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/content/res/Configuration;->fontScale:F

    .line 10
    .line 11
    const v0, 0x3fa66666    # 1.3f

    .line 12
    .line 13
    .line 14
    cmpl-float p0, p0, v0

    .line 15
    .line 16
    if-ltz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public static final w(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lׅ/qq;->х(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static x(IIII)Ljava/nio/ByteBuffer;
    .locals 2

    .line 1
    const/16 v0, 0x1000

    .line 2
    .line 3
    if-gt p3, v0, :cond_0

    .line 4
    .line 5
    add-int/lit8 v0, p3, 0x20

    .line 6
    .line 7
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    .line 19
    const/16 p0, 0x10

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 22
    .line 23
    .line 24
    const p0, -0xe0d0c0c

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p3}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_0
    new-instance p0, Lׅ/f61;

    .line 41
    .line 42
    const-string p1, "bad desiredDataSizeBytes=4096 MAX_SIZE_BYTES=4096"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method

.method public static y(IIII)[I
    .locals 2

    .line 1
    const/16 v0, 0x400

    .line 2
    .line 3
    if-gt p3, v0, :cond_0

    .line 4
    .line 5
    add-int/lit8 v0, p3, 0x8

    .line 6
    .line 7
    new-array v0, v0, [I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput p0, v0, v1

    .line 11
    .line 12
    const p0, -0xe0d0c0c

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    aput p0, v0, v1

    .line 17
    .line 18
    const/4 p0, 0x5

    .line 19
    aput p1, v0, p0

    .line 20
    .line 21
    const/4 p0, 0x6

    .line 22
    aput p2, v0, p0

    .line 23
    .line 24
    const/4 p0, 0x7

    .line 25
    mul-int/lit8 p3, p3, 0x4

    .line 26
    .line 27
    aput p3, v0, p0

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    new-instance p0, Lׅ/f61;

    .line 31
    .line 32
    const-string p1, "bad desiredDataSizeInts="

    .line 33
    .line 34
    const-string p2, " MAX_SIZE_INTS=1024"

    .line 35
    .line 36
    invoke-static {p3, p1, p2}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0
.end method

.method public static final z(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lׅ/qq0;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-static {p0}, Lׅ/qq0;->w(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "ru.vk.store"

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 24
    .line 25
    .line 26
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    sput-object p0, Lׅ/qq0;->d:Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :catchall_0
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    sput-object p0, Lׅ/qq0;->d:Ljava/lang/Boolean;

    .line 35
    .line 36
    return v1
.end method

.method public static final А(C)I
    .locals 3

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    if-gt v0, p0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x3a

    .line 6
    .line 7
    if-ge p0, v1, :cond_0

    .line 8
    .line 9
    sub-int/2addr p0, v0

    .line 10
    return p0

    .line 11
    :cond_0
    const/16 v0, 0x61

    .line 12
    .line 13
    if-gt v0, p0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x67

    .line 16
    .line 17
    if-ge p0, v0, :cond_1

    .line 18
    .line 19
    add-int/lit8 p0, p0, -0x57

    .line 20
    .line 21
    return p0

    .line 22
    :cond_1
    const/16 v0, 0x41

    .line 23
    .line 24
    if-gt v0, p0, :cond_2

    .line 25
    .line 26
    const/16 v0, 0x47

    .line 27
    .line 28
    if-ge p0, v0, :cond_2

    .line 29
    .line 30
    add-int/lit8 p0, p0, -0x37

    .line 31
    .line 32
    return p0

    .line 33
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v2, "Unexpected hex digit: "

    .line 38
    .line 39
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0
.end method

.method public static К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V
    .locals 28

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v2, "eq_presets.data_blob"

    .line 4
    .line 5
    const-string v3, ""

    .line 6
    .line 7
    const-string v4, "eq_presets._data"

    .line 8
    .line 9
    const-string v5, "1"

    .line 10
    .line 11
    const-string v6, "0"

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    move-object v0, v5

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v6

    .line 18
    :goto_0
    const/16 v7, 0xb

    .line 19
    .line 20
    new-array v7, v7, [Ljava/lang/CharSequence;

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    const-string v9, "SELECT"

    .line 24
    .line 25
    aput-object v9, v7, v8

    .line 26
    .line 27
    const-string v10, "eq_presets._id"

    .line 28
    .line 29
    const/4 v11, 0x1

    .line 30
    aput-object v10, v7, v11

    .line 31
    .line 32
    const/4 v10, 0x2

    .line 33
    const-string v12, "FROM"

    .line 34
    .line 35
    aput-object v12, v7, v10

    .line 36
    .line 37
    const/4 v13, 0x3

    .line 38
    const-string v14, "eq_presets"

    .line 39
    .line 40
    aput-object v14, v7, v13

    .line 41
    .line 42
    const/4 v15, 0x4

    .line 43
    const-string v16, "WHERE"

    .line 44
    .line 45
    aput-object v16, v7, v15

    .line 46
    .line 47
    const-string v17, "preset=0"

    .line 48
    .line 49
    const/16 v18, 0x5

    .line 50
    .line 51
    aput-object v17, v7, v18

    .line 52
    .line 53
    const-string v17, "AND"

    .line 54
    .line 55
    const/16 v19, 0x6

    .line 56
    .line 57
    aput-object v17, v7, v19

    .line 58
    .line 59
    const/16 v17, 0x7

    .line 60
    .line 61
    const/16 v20, 0x2

    .line 62
    .line 63
    const-string v10, "parametric="

    .line 64
    .line 65
    aput-object v10, v7, v17

    .line 66
    .line 67
    const/16 v21, 0x3

    .line 68
    .line 69
    const/16 v13, 0x8

    .line 70
    .line 71
    aput-object v0, v7, v13

    .line 72
    .line 73
    const-string v0, "ORDER BY"

    .line 74
    .line 75
    const/16 v22, 0x9

    .line 76
    .line 77
    aput-object v0, v7, v22

    .line 78
    .line 79
    const-string v0, "_id"

    .line 80
    .line 81
    const/16 v22, 0xa

    .line 82
    .line 83
    aput-object v0, v7, v22

    .line 84
    .line 85
    invoke-static {v7}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v7, "RestEqPresets"

    .line 90
    .line 91
    move-object/from16 v23, v12

    .line 92
    .line 93
    const/16 v22, 0x1

    .line 94
    .line 95
    const-wide/16 v11, 0x0

    .line 96
    .line 97
    move-object/from16 v25, v9

    .line 98
    .line 99
    const/16 v24, 0x0

    .line 100
    .line 101
    invoke-static {v7, v1, v0, v11, v12}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v8

    .line 105
    const v0, 0x7f080258

    .line 106
    .line 107
    .line 108
    const v26, 0x7f080458

    .line 109
    .line 110
    .line 111
    cmp-long v27, v8, v11

    .line 112
    .line 113
    if-nez v27, :cond_2

    .line 114
    .line 115
    if-eqz p2, :cond_1

    .line 116
    .line 117
    const v4, 0x7f080458

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_1
    const v4, 0x7f080258

    .line 122
    .line 123
    .line 124
    :goto_1
    :try_start_0
    const-string v6, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 125
    .line 126
    const/4 v8, 0x0

    .line 127
    const/4 v9, 0x0

    .line 128
    const/4 v2, 0x0

    .line 129
    const/4 v3, 0x0

    .line 130
    move-object v5, v7

    .line 131
    const/4 v7, 0x0

    .line 132
    move-object/from16 v0, p0

    .line 133
    .line 134
    move-object v11, v5

    .line 135
    move/from16 v5, p2

    .line 136
    .line 137
    :try_start_1
    invoke-static/range {v0 .. v9}, Lׅ/qq0;->u(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;IIZLjava/lang/String;I[BZ)J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :catchall_0
    move-exception v0

    .line 142
    move v1, v5

    .line 143
    goto :goto_2

    .line 144
    :catchall_1
    move-exception v0

    .line 145
    move/from16 v1, p2

    .line 146
    .line 147
    move-object v11, v7

    .line 148
    :goto_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-static {v11, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 161
    .line 162
    .line 163
    goto/16 :goto_a

    .line 164
    .line 165
    :cond_2
    move-object v11, v7

    .line 166
    move-object v7, v1

    .line 167
    move/from16 v1, p2

    .line 168
    .line 169
    if-eqz v1, :cond_3

    .line 170
    .line 171
    move-object v10, v5

    .line 172
    goto :goto_3

    .line 173
    :cond_3
    move-object v10, v6

    .line 174
    :goto_3
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    filled-new-array {v10, v12}, [Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    const-string v12, "preset=0 AND parametric=? AND _id!=?"

    .line 183
    .line 184
    invoke-virtual {v7, v14, v12, v10}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    new-instance v10, Landroid/content/ContentValues;

    .line 188
    .line 189
    invoke-direct {v10}, Landroid/content/ContentValues;-><init>()V

    .line 190
    .line 191
    .line 192
    const-string v12, "eq_presets.name"

    .line 193
    .line 194
    invoke-static {v12}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    if-eqz v1, :cond_4

    .line 199
    .line 200
    const v0, 0x7f080458

    .line 201
    .line 202
    .line 203
    :cond_4
    move-object/from16 v15, p0

    .line 204
    .line 205
    const/16 v26, 0x4

    .line 206
    .line 207
    invoke-virtual {v15, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v10, v12, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    :try_start_2
    new-array v0, v13, [Ljava/lang/CharSequence;

    .line 215
    .line 216
    aput-object v25, v0, v24

    .line 217
    .line 218
    const-string v12, "_data"

    .line 219
    .line 220
    aput-object v12, v0, v22

    .line 221
    .line 222
    const-string v12, ","

    .line 223
    .line 224
    aput-object v12, v0, v20

    .line 225
    .line 226
    const-string v12, "data_blob"

    .line 227
    .line 228
    aput-object v12, v0, v21

    .line 229
    .line 230
    aput-object v23, v0, v26

    .line 231
    .line 232
    aput-object v14, v0, v18

    .line 233
    .line 234
    aput-object v16, v0, v19

    .line 235
    .line 236
    const-string v12, "_id=?"

    .line 237
    .line 238
    aput-object v12, v0, v17

    .line 239
    .line 240
    invoke-static {v0}, Lׅ/l2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v12

    .line 248
    filled-new-array {v12}, [Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    invoke-virtual {v7, v0, v12}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 253
    .line 254
    .line 255
    move-result-object v12
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 256
    if-eqz v12, :cond_a

    .line 257
    .line 258
    :try_start_3
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_9

    .line 263
    .line 264
    const/4 v0, 0x0

    .line 265
    invoke-interface {v12, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    const/4 v13, 0x1

    .line 270
    invoke-interface {v12, v13}, Landroid/database/Cursor;->getBlob(I)[B

    .line 271
    .line 272
    .line 273
    move-result-object v13

    .line 274
    if-eqz v13, :cond_7

    .line 275
    .line 276
    array-length v15, v13

    .line 277
    if-nez v15, :cond_5

    .line 278
    .line 279
    goto :goto_4

    .line 280
    :cond_5
    new-instance v0, Lׅ/qr;

    .line 281
    .line 282
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 283
    .line 284
    .line 285
    new-instance v15, Lׅ/v81;

    .line 286
    .line 287
    invoke-direct {v15, v13}, Lׅ/v81;-><init>([B)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0, v15}, Lׅ/qr;->х(Lׅ/v81;)Lׅ/pr;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    if-eqz v0, :cond_6

    .line 295
    .line 296
    invoke-virtual {v0}, Lׅ/pr;->К()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-ne v0, v1, :cond_6

    .line 301
    .line 302
    goto :goto_5

    .line 303
    :catchall_2
    move-exception v0

    .line 304
    move-object v13, v0

    .line 305
    goto :goto_6

    .line 306
    :cond_6
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v10, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {v10, v0}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    goto :goto_5

    .line 321
    :cond_7
    :goto_4
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-nez v0, :cond_8

    .line 326
    .line 327
    goto :goto_5

    .line 328
    :cond_8
    if-eqz v1, :cond_9

    .line 329
    .line 330
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-virtual {v10, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 335
    .line 336
    .line 337
    :cond_9
    :goto_5
    :try_start_4
    invoke-interface {v12}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 338
    .line 339
    .line 340
    goto :goto_8

    .line 341
    :catchall_3
    move-exception v0

    .line 342
    goto :goto_7

    .line 343
    :goto_6
    :try_start_5
    throw v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 344
    :catchall_4
    move-exception v0

    .line 345
    :try_start_6
    invoke-static {v12, v13}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 346
    .line 347
    .line 348
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 349
    :goto_7
    new-instance v12, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    const-string v13, "defaultId="

    .line 352
    .line 353
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v12, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    const-string v8, " parametric="

    .line 360
    .line 361
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v8

    .line 371
    invoke-static {v11, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 372
    .line 373
    .line 374
    invoke-static {v4}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v10, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-static {v2}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-virtual {v10, v0}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    :cond_a
    :goto_8
    if-eqz v1, :cond_b

    .line 389
    .line 390
    goto :goto_9

    .line 391
    :cond_b
    move-object v5, v6

    .line 392
    :goto_9
    filled-new-array {v6, v5}, [Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    const-string v1, "eq_presets.updated_at"

    .line 397
    .line 398
    invoke-static {v1}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 403
    .line 404
    .line 405
    move-result-wide v2

    .line 406
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    invoke-virtual {v10, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 411
    .line 412
    .line 413
    const-string v1, "preset=? AND parametric=?"

    .line 414
    .line 415
    invoke-virtual {v7, v14, v10, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 416
    .line 417
    .line 418
    :goto_a
    return-void
.end method

.method public static Н(Ljava/io/File;)V
    .locals 4

    .line 1
    const-string v0, "failed to create="

    .line 2
    .line 3
    const-string v1, "AppCacheDirs"

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Ljava/io/File;

    .line 18
    .line 19
    const-string v3, ".nomedia"

    .line 20
    .line 21
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    :try_start_1
    invoke-virtual {v2}, Ljava/io/File;->createNewFile()Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    :try_start_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_1
    move-exception v2

    .line 51
    new-instance v3, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {v1, p0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :cond_0
    :goto_0
    return-void
.end method

.method public static final О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    :try_start_0
    array-length p1, p3

    .line 8
    const/4 p2, 0x1

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_1

    .line 11
    .line 12
    aget-object v1, p3, v0

    .line 13
    .line 14
    add-int/lit8 v2, p2, 0x1

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    invoke-virtual {p0, p2, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    move p2, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 32
    .line 33
    .line 34
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 36
    .line 37
    .line 38
    return p1

    .line 39
    :goto_2
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    :catchall_1
    move-exception p2

    .line 41
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw p2
.end method

.method public static Р(Lׅ/pi0;Landroid/view/View;Landroid/view/Window$Callback;Landroid/view/KeyEvent;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_4

    .line 5
    .line 6
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v2, 0x1c

    .line 9
    .line 10
    if-lt v1, v2, :cond_1

    .line 11
    .line 12
    invoke-interface {p0, p3}, Lׅ/pi0;->superDispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_1
    instance-of v1, p2, Landroid/app/Activity;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz v1, :cond_9

    .line 22
    .line 23
    check-cast p2, Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/app/Activity;->onUserInteraction()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/16 p1, 0x8

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/view/Window;->hasFeature(I)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_5

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const/16 v4, 0x52

    .line 49
    .line 50
    if-ne v1, v4, :cond_5

    .line 51
    .line 52
    if-eqz p1, :cond_5

    .line 53
    .line 54
    sget-boolean v1, Lׅ/qq0;->С:Z

    .line 55
    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v4, "onMenuKeyEvent"

    .line 63
    .line 64
    new-array v5, v3, [Ljava/lang/Class;

    .line 65
    .line 66
    const-class v6, Landroid/view/KeyEvent;

    .line 67
    .line 68
    aput-object v6, v5, v0

    .line 69
    .line 70
    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    sput-object v1, Lׅ/qq0;->c:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    :catch_0
    sput-boolean v3, Lׅ/qq0;->С:Z

    .line 77
    .line 78
    :cond_2
    sget-object v1, Lׅ/qq0;->c:Ljava/lang/reflect/Method;

    .line 79
    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    :try_start_1
    new-array v4, v3, [Ljava/lang/Object;

    .line 83
    .line 84
    aput-object p3, v4, v0

    .line 85
    .line 86
    invoke-virtual {v1, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-nez p1, :cond_3

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    check-cast p1, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result v0
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_1

    .line 99
    goto :goto_0

    .line 100
    :catch_1
    nop

    .line 101
    :cond_4
    :goto_0
    if-eqz v0, :cond_5

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    invoke-virtual {p0, p3}, Landroid/view/Window;->superDispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_6

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_6
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-static {p0, p3}, Lׅ/t72;->Х(Landroid/view/View;Landroid/view/KeyEvent;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_7

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_7
    if-eqz p0, :cond_8

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    :cond_8
    invoke-virtual {p3, p2, v2, p2}, Landroid/view/KeyEvent;->dispatch(Landroid/view/KeyEvent$Callback;Landroid/view/KeyEvent$DispatcherState;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    :goto_1
    return v3

    .line 133
    :cond_9
    instance-of v1, p2, Landroid/app/Dialog;

    .line 134
    .line 135
    if-eqz v1, :cond_10

    .line 136
    .line 137
    check-cast p2, Landroid/app/Dialog;

    .line 138
    .line 139
    sget-boolean p0, Lׅ/qq0;->с:Z

    .line 140
    .line 141
    if-nez p0, :cond_a

    .line 142
    .line 143
    :try_start_2
    const-class p0, Landroid/app/Dialog;

    .line 144
    .line 145
    const-string p1, "mOnKeyListener"

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    sput-object p0, Lׅ/qq0;->a:Ljava/lang/reflect/Field;

    .line 152
    .line 153
    invoke-virtual {p0, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_2
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_2

    .line 154
    .line 155
    .line 156
    :catch_2
    sput-boolean v3, Lׅ/qq0;->с:Z

    .line 157
    .line 158
    :cond_a
    sget-object p0, Lׅ/qq0;->a:Ljava/lang/reflect/Field;

    .line 159
    .line 160
    if-eqz p0, :cond_b

    .line 161
    .line 162
    :try_start_3
    invoke-virtual {p0, p2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Landroid/content/DialogInterface$OnKeyListener;
    :try_end_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_3 .. :try_end_3} :catch_3

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :catch_3
    nop

    .line 170
    :cond_b
    move-object p0, v2

    .line 171
    :goto_2
    if-eqz p0, :cond_c

    .line 172
    .line 173
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    invoke-interface {p0, p2, p1, p3}, Landroid/content/DialogInterface$OnKeyListener;->onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    if-eqz p0, :cond_c

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_c
    invoke-virtual {p2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-virtual {p0, p3}, Landroid/view/Window;->superDispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_d

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_d
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-static {p0, p3}, Lׅ/t72;->Х(Landroid/view/View;Landroid/view/KeyEvent;)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_e

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_e
    if-eqz p0, :cond_f

    .line 207
    .line 208
    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    :cond_f
    invoke-virtual {p3, p2, v2, p2}, Landroid/view/KeyEvent;->dispatch(Landroid/view/KeyEvent$Callback;Landroid/view/KeyEvent$DispatcherState;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    :goto_3
    return v3

    .line 217
    :cond_10
    if-eqz p1, :cond_11

    .line 218
    .line 219
    invoke-static {p1, p3}, Lׅ/t72;->Х(Landroid/view/View;Landroid/view/KeyEvent;)Z

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    if-nez p1, :cond_12

    .line 224
    .line 225
    :cond_11
    invoke-interface {p0, p3}, Lׅ/pi0;->superDispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 226
    .line 227
    .line 228
    move-result p0

    .line 229
    if-eqz p0, :cond_13

    .line 230
    .line 231
    :cond_12
    return v3

    .line 232
    :cond_13
    :goto_4
    return v0
.end method

.method public static С(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/jg;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lׅ/jg;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lׅ/jg;->n0(Ljava/lang/Class;)Lׅ/kg;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 p0, -0x1

    .line 16
    if-ne p2, p0, :cond_1

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_1
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lׅ/kg;

    .line 25
    .line 26
    return-object p0
.end method

.method public static Х(Landroid/content/Context;Ljava/lang/StringBuilder;Z)V
    .locals 11

    .line 1
    const-string v0, " "

    .line 2
    .line 3
    const-string v1, "\nVersion Info ======================\n"

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    const-class v2, Lcom/auris/app/base/BaseApplication;

    .line 11
    .line 12
    invoke-static {p0, v2}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/auris/app/base/BaseApplication;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/16 v5, 0x20

    .line 21
    .line 22
    const-string v6, "\n"

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto/16 :goto_9

    .line 27
    .line 28
    :cond_0
    const-string v7, "Build: "

    .line 29
    .line 30
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v7, "AurAudio"

    .line 34
    .line 35
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    const/16 v8, 0xe5

    .line 56
    .line 57
    if-eqz v7, :cond_4

    .line 58
    .line 59
    sget-object v7, Lׅ/aj0;->H:Lׅ/pg0;

    .line 60
    .line 61
    iget v9, v7, Lׅ/qg0;->А:I

    .line 62
    .line 63
    if-lt v9, v8, :cond_3

    .line 64
    .line 65
    new-instance v9, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v10, "full"

    .line 68
    .line 69
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget v7, v7, Lׅ/qg0;->А:I

    .line 73
    .line 74
    const/16 v10, 0x110

    .line 75
    .line 76
    if-ne v7, v10, :cond_1

    .line 77
    .line 78
    const-string v7, " verified"

    .line 79
    .line 80
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    const/16 v10, 0x111

    .line 85
    .line 86
    if-ne v7, v10, :cond_2

    .line 87
    .line 88
    const-string v7, " verified cached"

    .line 89
    .line 90
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_0
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const-string v7, "trial"

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    const-string v7, "null"

    .line 102
    .line 103
    :goto_1
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    :try_start_0
    const-string v7, "AppLSHelper"

    .line 110
    .line 111
    invoke-virtual {v2, v7}, Lcom/auris/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Lׅ/u8;

    .line 116
    .line 117
    sget-object v2, Lׅ/aj0;->H:Lׅ/pg0;

    .line 118
    .line 119
    iget v2, v2, Lׅ/qg0;->А:I

    .line 120
    .line 121
    if-lt v2, v8, :cond_a

    .line 122
    .line 123
    sget-object v2, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 124
    .line 125
    iget v2, v2, Lׅ/qg0;->А:I

    .line 126
    .line 127
    const/4 v7, 0x1

    .line 128
    if-eq v2, v7, :cond_9

    .line 129
    .line 130
    const/4 v7, 0x2

    .line 131
    if-eq v2, v7, :cond_8

    .line 132
    .line 133
    const/4 v7, 0x7

    .line 134
    if-eq v2, v7, :cond_7

    .line 135
    .line 136
    const/16 v7, 0x8

    .line 137
    .line 138
    if-eq v2, v7, :cond_6

    .line 139
    .line 140
    const/16 v7, 0x9

    .line 141
    .line 142
    if-eq v2, v7, :cond_5

    .line 143
    .line 144
    const-string v2, "Unknown"

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    const-string v2, "Play In-App"

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_6
    const-string v2, "RuStore"

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_7
    const-string v2, "AppGallery"

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_8
    const-string v2, "Website"

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_9
    const-string v2, "Play"

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_a
    move-object v2, v1

    .line 163
    :goto_2
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-nez v7, :cond_b

    .line 168
    .line 169
    const-string v7, "Store: "

    .line 170
    .line 171
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    goto :goto_3

    .line 181
    :catchall_0
    move-exception v2

    .line 182
    goto :goto_6

    .line 183
    :cond_b
    :goto_3
    sget-object v2, Lׅ/aj0;->O:Lׅ/ey1;

    .line 184
    .line 185
    iget-object v2, v2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 186
    .line 187
    if-eqz v2, :cond_d

    .line 188
    .line 189
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-nez v2, :cond_c

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_c
    sget-object v2, Lׅ/aj0;->о:Lׅ/ey1;

    .line 197
    .line 198
    iget-object v2, v2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_d
    :goto_4
    move-object v2, v3

    .line 202
    :goto_5
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 203
    .line 204
    .line 205
    move-result v7

    .line 206
    if-nez v7, :cond_e

    .line 207
    .line 208
    const-string v7, "LicError: "

    .line 209
    .line 210
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 217
    .line 218
    .line 219
    goto :goto_7

    .line 220
    :goto_6
    const-string v7, "EmailHelper"

    .line 221
    .line 222
    invoke-static {v7, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 223
    .line 224
    .line 225
    :cond_e
    :goto_7
    if-eqz p2, :cond_f

    .line 226
    .line 227
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    const-string v2, "com.auris.audioplayer.unlock"

    .line 232
    .line 233
    invoke-virtual {v1, v2, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    const-string v2, "Unlocker: "

    .line 238
    .line 239
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    iget-object v1, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 248
    .line 249
    .line 250
    :catchall_1
    :cond_f
    :try_start_2
    const-string v1, "Arch: "

    .line 251
    .line 252
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-static {}, Lׅ/s41;->B()Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_10

    .line 260
    .line 261
    const-string v1, "64"

    .line 262
    .line 263
    goto :goto_8

    .line 264
    :catchall_2
    nop

    .line 265
    goto :goto_9

    .line 266
    :cond_10
    const-string v1, "32"

    .line 267
    .line 268
    :goto_8
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 272
    .line 273
    .line 274
    :goto_9
    if-eqz p2, :cond_11

    .line 275
    .line 276
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    :cond_11
    :try_start_3
    const-string v1, "Skin: "

    .line 281
    .line 282
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    sget-object v1, Lׅ/c40;->H:Lׅ/ti0;

    .line 286
    .line 287
    iget v1, v1, Lׅ/qg0;->А:I

    .line 288
    .line 289
    invoke-static {p0, v1}, Lcom/auris/utils/AUtils;->h(Landroid/content/Context;I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    sget-object v1, Lׅ/c40;->Н:Lׅ/wi0;

    .line 297
    .line 298
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 299
    .line 300
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    if-nez v2, :cond_12

    .line 305
    .line 306
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 310
    .line 311
    .line 312
    if-eqz p2, :cond_12

    .line 313
    .line 314
    if-eqz v3, :cond_12

    .line 315
    .line 316
    :try_start_4
    invoke-virtual {v3, v1, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    if-eqz v1, :cond_12

    .line 321
    .line 322
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    iget-object v0, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 326
    .line 327
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    const-string v0, " ["

    .line 331
    .line 332
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    iget v0, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 336
    .line 337
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    const-string v0, "]"

    .line 341
    .line 342
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 343
    .line 344
    .line 345
    :catchall_3
    :cond_12
    :try_start_5
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 346
    .line 347
    .line 348
    goto :goto_a

    .line 349
    :catchall_4
    nop

    .line 350
    :goto_a
    const-string v0, "Device: "

    .line 351
    .line 352
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 356
    .line 357
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 364
    .line 365
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    sget-object v0, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 372
    .line 373
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    sget-object v0, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    sget-object v0, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 396
    .line 397
    if-eqz v0, :cond_13

    .line 398
    .line 399
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    :cond_13
    const/16 v0, 0xa

    .line 407
    .line 408
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    if-eqz p2, :cond_15

    .line 412
    .line 413
    if-eqz v3, :cond_15

    .line 414
    .line 415
    :try_start_6
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object p0

    .line 419
    invoke-virtual {v3, p0}, Landroid/content/pm/PackageManager;->getInstallerPackageName(Ljava/lang/String;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object p0

    .line 423
    const-string p2, "Installer: "

    .line 424
    .line 425
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    if-eqz p0, :cond_14

    .line 432
    .line 433
    invoke-virtual {v3, p0, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 434
    .line 435
    .line 436
    move-result-object p0

    .line 437
    const-string p2, " ("

    .line 438
    .line 439
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 443
    .line 444
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    const/16 p0, 0x29

    .line 448
    .line 449
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    :cond_14
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 453
    .line 454
    .line 455
    goto :goto_b

    .line 456
    :catchall_5
    const-string p0, "Installer: <failed>"

    .line 457
    .line 458
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    :cond_15
    :goto_b
    const-string p0, "Android: "

    .line 465
    .line 466
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    sget-object p0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 470
    .line 471
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    sget-object p0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 478
    .line 479
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 486
    .line 487
    .line 488
    move-result-object p0

    .line 489
    invoke-virtual {p0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object p0

    .line 493
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    return-void
.end method

.method public static о(Landroid/content/Context;)[Ljava/io/File;
    .locals 6

    .line 1
    instance-of v0, p0, Landroid/app/Application;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    :goto_0
    const-string v1, "RestLibrary"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/mg1;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, Lׅ/qq0;->q(Landroid/content/Context;)Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Ljava/io/File;

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v2, "album_art"

    .line 35
    .line 36
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Ljava/io/File;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string v3, "artist_art"

    .line 49
    .line 50
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const-string v4, "composer_art"

    .line 63
    .line 64
    invoke-direct {v3, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, Ljava/io/File;

    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    const-string v5, "playlist_art"

    .line 77
    .line 78
    invoke-direct {v4, p0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v5, Ljava/io/File;

    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const-string v0, "genre_art"

    .line 91
    .line 92
    invoke-direct {v5, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x5

    .line 96
    new-array p0, p0, [Ljava/io/File;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    aput-object v1, p0, v0

    .line 100
    .line 101
    const/4 v0, 0x1

    .line 102
    aput-object v2, p0, v0

    .line 103
    .line 104
    const/4 v0, 0x2

    .line 105
    aput-object v3, p0, v0

    .line 106
    .line 107
    const/4 v0, 0x3

    .line 108
    aput-object v4, p0, v0

    .line 109
    .line 110
    const/4 v0, 0x4

    .line 111
    aput-object v5, p0, v0

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 115
    .line 116
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p0
.end method

.method public static final р(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)J
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :try_start_0
    array-length p1, p3

    .line 6
    const/4 p2, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-ge v0, p1, :cond_1

    .line 9
    .line 10
    aget-object v1, p3, v0

    .line 11
    .line 12
    add-int/lit8 v2, p2, 0x1

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    invoke-virtual {p0, p2, v1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    move p2, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 30
    .line 31
    .line 32
    move-result-wide p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 34
    .line 35
    .line 36
    return-wide p1

    .line 37
    :goto_2
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    :catchall_1
    move-exception p2

    .line 39
    invoke-static {p0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw p2
.end method

.method public static с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    invoke-virtual {p2, p0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, p0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, v0}, Lׅ/v8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {p2, p0}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final у(Landroid/os/Bundle;Lׅ/hn1;)Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-direct {v0, p0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    :goto_0
    const-string p0, "provider"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "path"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v2, "internal_targeted_tag_followup"

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p1, Lׅ/hn1;->А:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, p0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-boolean p0, p1, Lׅ/hn1;->A:Z

    .line 33
    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object p0, p1, Lׅ/hn1;->В:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p1, p1, Lׅ/hn1;->А:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    add-int/lit8 p1, p1, 0x2

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lׅ/uh;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const/4 p1, 0x0

    .line 60
    const/4 v2, 0x6

    .line 61
    const/16 v3, 0x2f

    .line 62
    .line 63
    invoke-static {p0, v3, p1, v2}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    const/4 v2, -0x1

    .line 68
    if-ne p1, v2, :cond_2

    .line 69
    .line 70
    invoke-static {p0}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-object v0
.end method

.method public static final х(Ljava/lang/String;Ljava/lang/String;)Lׅ/dn1;
    .locals 2

    .line 1
    invoke-static {p0}, Lׅ/uh;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Lׅ/uh;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v1, Lׅ/dn1;->A:Lׅ/dn1;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    invoke-static {p1, p0}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object p0, Lׅ/dn1;->B:Lׅ/dn1;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_2
    sget-object p0, Lׅ/dn1;->X:Lׅ/dn1;

    .line 35
    .line 36
    return-object p0
.end method


# virtual methods
.method public abstract I(I)Landroid/view/View;
.end method

.method public abstract J()Z
.end method
